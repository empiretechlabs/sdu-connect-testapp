package com.ng.empiretechlabs.sduconnect.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * In-memory demo backend (Java). Mirrors web VITE_DEMO_MODE behaviour.
 */
public final class DemoRepository {
    private final List<Models.Faculty> faculties = new ArrayList<>(DemoData.faculties());
    private final List<Models.Department> departments = new ArrayList<>(DemoData.departments());
    private final List<Models.Student> students = new ArrayList<>(DemoData.students());
    private final List<Models.Channel> channels = new ArrayList<>(DemoData.channels());
    private final Map<String, List<Models.ChatMessage>> channelMessages = DemoData.channelMessages();
    private final List<Models.DmThread> dmThreads = new CopyOnWriteArrayList<>(DemoData.dmThreads());
    private final Map<String, List<Models.ChatMessage>> dmMessages = DemoData.dmMessages();
    private final List<Models.CampusUpdate> updates = new ArrayList<>(DemoData.updates());

    public List<Models.Faculty> getFaculties() {
        return new ArrayList<>(faculties);
    }

    public List<Models.Department> getDepartments() {
        return new ArrayList<>(departments);
    }

    public List<Models.Department> departmentsForFaculty(int facultyId) {
        List<Models.Department> out = new ArrayList<>();
        for (Models.Department d : departments) {
            if (d.facultyId == facultyId) out.add(d);
        }
        return out;
    }

    public String facultyName(int id) {
        for (Models.Faculty f : faculties) {
            if (f.id == id) return f.name;
        }
        return "";
    }

    public String departmentName(int id) {
        for (Models.Department d : departments) {
            if (d.id == id) return d.name;
        }
        return "";
    }

    public List<Models.Student> getStudents() {
        return new ArrayList<>(students);
    }

    public Models.Student findStudent(String id) {
        for (Models.Student s : students) {
            if (s.id.equals(id)) return s;
        }
        return null;
    }

    public List<Models.Student> searchStudents(String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.US).replace("@", "");
        List<Models.Student> out = new ArrayList<>();
        for (Models.Student s : students) {
            if (q.isEmpty()
                    || s.displayName.toLowerCase(Locale.US).contains(q)
                    || s.username.toLowerCase(Locale.US).contains(q)) {
                out.add(s);
            }
        }
        return out;
    }

    public List<Models.Channel> getChannels() {
        return new ArrayList<>(channels);
    }

    public Models.Channel findChannel(String id) {
        for (Models.Channel c : channels) {
            if (c.id.equals(id)) return c;
        }
        return null;
    }

    public List<Models.ChatMessage> messagesForChannel(String channelId) {
        List<Models.ChatMessage> list = channelMessages.get(channelId);
        return list == null ? new ArrayList<>() : new ArrayList<>(list);
    }

    public Models.ChatMessage postChannelMessage(String channelId, String body, Models.SessionUser user) {
        Models.ChatMessage msg = new Models.ChatMessage(
                UUID.randomUUID().toString(),
                body.trim(),
                user.displayName,
                user.username,
                user.id,
                user.verified,
                System.currentTimeMillis()
        );
        channelMessages.computeIfAbsent(channelId, k -> new ArrayList<>()).add(msg);
        return msg;
    }

    public List<Models.DmThread> getDmThreads() {
        return new ArrayList<>(dmThreads);
    }

    public List<Models.ChatMessage> messagesForDm(String threadId) {
        List<Models.ChatMessage> list = dmMessages.get(threadId);
        return list == null ? new ArrayList<>() : new ArrayList<>(list);
    }

    public Models.DmThread startDm(Models.Student peer) {
        for (Models.DmThread t : dmThreads) {
            if (t.peerId.equals(peer.id)) return t;
        }
        Models.DmThread thread = new Models.DmThread(
                "dm-" + peer.id,
                peer.id,
                peer.displayName,
                peer.username,
                peer.verified,
                peer.mood,
                peer.campusLine(),
                "Say hello",
                System.currentTimeMillis(),
                0,
                peer.lastSeenMillis
        );
        dmThreads.add(0, thread);
        dmMessages.put(thread.id, new ArrayList<>());
        return thread;
    }

    public Models.ChatMessage postDm(String threadId, String body, Models.SessionUser user) {
        Models.ChatMessage msg = new Models.ChatMessage(
                UUID.randomUUID().toString(),
                body.trim(),
                "You",
                user.username,
                user.id,
                user.verified,
                System.currentTimeMillis()
        );
        dmMessages.computeIfAbsent(threadId, k -> new ArrayList<>()).add(msg);
        for (int i = 0; i < dmThreads.size(); i++) {
            Models.DmThread t = dmThreads.get(i);
            if (t.id.equals(threadId)) {
                dmThreads.set(i, new Models.DmThread(
                        t.id, t.peerId, t.peerName, t.peerUsername, t.peerVerified, t.peerMood,
                        t.campusLine, body.trim(), msg.createdAtMillis, 0, t.peerLastSeenMillis
                ));
                break;
            }
        }
        return msg;
    }

    public List<Models.CampusUpdate> getUpdates() {
        return new ArrayList<>(updates);
    }

    public Models.SessionUser register(String email, String password, String displayName) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters");
        }
        String clean = email == null ? "" : email.trim().toLowerCase(Locale.US);
        if (!clean.endsWith("@gmail.com")) {
            throw new IllegalArgumentException("Use a @gmail.com address");
        }
        String base = clean.substring(0, clean.indexOf('@')).replaceAll("[^a-z0-9]", "");
        if (base.isEmpty()) base = "student";
        String name = displayName == null || displayName.trim().isEmpty()
                ? Character.toUpperCase(base.charAt(0)) + base.substring(1)
                : displayName.trim();
        return new Models.SessionUser(
                "demo-user",
                clean,
                name,
                base,
                0,
                0,
                "",
                "",
                "",
                false,
                false
        );
    }

    public Models.SessionUser login(String email, String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Enter your password");
        }
        String clean = email == null ? "" : email.trim().toLowerCase(Locale.US);
        if (!clean.contains("@")) {
            throw new IllegalArgumentException("Enter a valid email");
        }
        String base = clean.substring(0, clean.indexOf('@')).replaceAll("[^a-z0-9]", "");
        if (base.isEmpty()) base = "student";
        return new Models.SessionUser(
                "demo-user",
                clean,
                Character.toUpperCase(base.charAt(0)) + base.substring(1),
                base,
                5,
                10,
                "200",
                "Demo student on SDU Connect Android.",
                "📚",
                false,
                true
        );
    }
}
