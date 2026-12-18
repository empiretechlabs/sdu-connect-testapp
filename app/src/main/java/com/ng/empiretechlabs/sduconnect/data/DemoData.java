package com.ng.empiretechlabs.sduconnect.data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Seed data mirrored from the sdu-connect web demo. */
public final class DemoData {
    private DemoData() {}

    public static final double SDU_LAT = 5.5175;
    public static final double SDU_LNG = 5.9050;

    public static List<Models.Faculty> faculties() {
        return Arrays.asList(
                new Models.Faculty(1, "Faculty of Agriculture"),
                new Models.Faculty(2, "Faculty of Administration and Management"),
                new Models.Faculty(3, "Faculty of Basic Medical Science"),
                new Models.Faculty(4, "Faculty of Arts"),
                new Models.Faculty(5, "Faculty of Computing"),
                new Models.Faculty(6, "Faculty of Communication and Media Studies"),
                new Models.Faculty(7, "Faculty of Environmental Science"),
                new Models.Faculty(8, "Faculty of Engineering"),
                new Models.Faculty(9, "Faculty of Science"),
                new Models.Faculty(10, "Faculty of Law"),
                new Models.Faculty(11, "Faculty of Education")
        );
    }

    public static List<Models.Department> departments() {
        return Arrays.asList(
                new Models.Department(1, 1, "Crop Science"),
                new Models.Department(2, 1, "Animal Production"),
                new Models.Department(3, 2, "Accounting"),
                new Models.Department(4, 2, "Marketing"),
                new Models.Department(5, 2, "Banking & Finance"),
                new Models.Department(6, 3, "Anatomy"),
                new Models.Department(7, 3, "Physiology"),
                new Models.Department(8, 4, "English & Literary Studies"),
                new Models.Department(9, 4, "Philosophy"),
                new Models.Department(10, 5, "Computer Science"),
                new Models.Department(11, 5, "Software Engineering"),
                new Models.Department(12, 5, "Information Technology"),
                new Models.Department(13, 5, "Cyber Security"),
                new Models.Department(14, 6, "Mass Communication"),
                new Models.Department(15, 7, "Environmental Management & Toxicology"),
                new Models.Department(16, 8, "Civil Engineering"),
                new Models.Department(17, 8, "Electrical & Electronics Engineering"),
                new Models.Department(18, 9, "Mathematics"),
                new Models.Department(19, 9, "Physics"),
                new Models.Department(20, 10, "Law"),
                new Models.Department(21, 11, "Education")
        );
    }

    public static List<Models.Student> students() {
        long now = System.currentTimeMillis();
        return Arrays.asList(
                new Models.Student(
                        "u1", "Ada Okonkwo", "adaokonkwo", true,
                        "Faculty of Computing", "Computer Science", "200",
                        "200L Computer Science. Always down for library sessions and CSC group work.",
                        "📚", now - 2 * 60_000L, SDU_LAT + 0.008, SDU_LNG + 0.012
                ),
                new Models.Student(
                        "u2", "Emeka Nwosu", "emekanwosu", false,
                        "Faculty of Engineering", "Civil Engineering", "300",
                        "Civil Engineering 300L — site visits and concrete tests most weeks.",
                        "💼", now - 3 * 24 * 60 * 60_000L, SDU_LAT + 0.011, SDU_LNG - 0.009
                ),
                new Models.Student(
                        "u3", "Fatima Bello", "fatimabello", true,
                        "Faculty of Computing", "Software Engineering", "200",
                        "Software Engineering student. UI projects and hackathons.",
                        "✨", now - 2 * 60 * 60_000L, SDU_LAT - 0.007, SDU_LNG + 0.006
                ),
                new Models.Student(
                        "u-chidi", "Chidi Okafor", "chidiokafor", true,
                        "Faculty of Computing", "Computer Science", "200",
                        "Library regular. CSC lab slots and study groups.",
                        "☕", now - 5 * 60 * 60_000L, SDU_LAT - 0.005, SDU_LNG - 0.014
                ),
                new Models.Student(
                        "u-amina", "Amina K.", "aminak", false,
                        "Faculty of Arts", "English & Literary Studies", "100",
                        "English & Literary Studies 100L — drama society on weekends.",
                        "🎭", now - 30_000L, SDU_LAT + 0.003, SDU_LNG + 0.018
                )
        );
    }

    public static List<Models.Channel> channels() {
        long now = System.currentTimeMillis();
        return Arrays.asList(
                new Models.Channel("ch-computing", "Faculty of Computing", "faculty", 186,
                        "Group study for CSC 201 this evening at the library. Who’s in?", now - 20 * 60_000L),
                new Models.Channel("ch-cs-200", "Computer Science 200L", "department", 42,
                        "Who has the CSC 201 note from yesterday?", now - 3 * 60 * 60_000L),
                new Models.Channel("ch-eng", "Faculty of Engineering", "faculty", 154,
                        "Lab coats are required for the workshop tomorrow.", now - 6 * 60 * 60_000L),
                new Models.Channel("ch-campus", "Campus Announcements", "campus", 640,
                        "Registration for second semester opens Monday.", now - 26 * 60 * 60_000L)
        );
    }

    public static Map<String, List<Models.ChatMessage>> channelMessages() {
        long now = System.currentTimeMillis();
        Map<String, List<Models.ChatMessage>> map = new HashMap<>();
        map.put("ch-computing", new ArrayList<>(Arrays.asList(
                new Models.ChatMessage("m1",
                        "Registration for second semester opens Monday — check the pinned post.",
                        "Faculty Rep", "facultyrep", "u-rep", true, now - 50 * 60_000L),
                new Models.ChatMessage("m2",
                        "Group study for CSC 201 this evening at the library. Who’s in?",
                        "Ada Okonkwo", "adaokonkwo", "u1", true, now - 20 * 60_000L),
                new Models.ChatMessage("m3",
                        "I can make the evening slot.",
                        "Emeka Nwosu", "emekanwosu", "u2", false, now - 8 * 60_000L)
        )));
        map.put("ch-cs-200", new ArrayList<>(Arrays.asList(
                new Models.ChatMessage("cs1", "Who has the CSC 201 note from yesterday?",
                        "Fatima Bello", "fatimabello", "u3", true, now - 3 * 60 * 60_000L),
                new Models.ChatMessage("cs2", "I do. I’ll drop it here after class.",
                        "Ada Okonkwo", "adaokonkwo", "u1", true, now - 2 * 60 * 60_000L)
        )));
        map.put("ch-eng", new ArrayList<>(Collections.singletonList(
                new Models.ChatMessage("en1", "Lab coats are required for the workshop tomorrow.",
                        "Faculty Rep", "facultyrep", "u-rep", true, now - 6 * 60 * 60_000L)
        )));
        map.put("ch-campus", new ArrayList<>(Collections.singletonList(
                new Models.ChatMessage("ca1", "Registration for second semester opens Monday.",
                        "SDU Admin", "sduadmin", "u-admin", true, now - 26 * 60 * 60_000L)
        )));
        return map;
    }

    public static List<Models.DmThread> dmThreads() {
        long now = System.currentTimeMillis();
        List<Models.Student> s = students();
        Models.Student ada = s.get(0);
        Models.Student fatima = s.get(2);
        return new ArrayList<>(Arrays.asList(
                new Models.DmThread(
                        "dm-ada", ada.id, ada.displayName, ada.username, ada.verified, ada.mood,
                        ada.campusLine(), "Library at 5?", now - 12 * 60_000L, 1, ada.lastSeenMillis
                ),
                new Models.DmThread(
                        "dm-fatima", fatima.id, fatima.displayName, fatima.username, fatima.verified, fatima.mood,
                        fatima.campusLine(), "Sending the CSC notes now.", now - 2 * 60 * 60_000L, 0, fatima.lastSeenMillis
                )
        ));
    }

    public static Map<String, List<Models.ChatMessage>> dmMessages() {
        long now = System.currentTimeMillis();
        Map<String, List<Models.ChatMessage>> map = new HashMap<>();
        map.put("dm-ada", new ArrayList<>(Arrays.asList(
                new Models.ChatMessage("d1", "Hey — you free for CSC 201 tonight?",
                        "You", "you", "demo-user", false, now - 30 * 60_000L),
                new Models.ChatMessage("d2", "Library at 5?",
                        "Ada Okonkwo", "adaokonkwo", "u1", true, now - 12 * 60_000L)
        )));
        map.put("dm-fatima", new ArrayList<>(Arrays.asList(
                new Models.ChatMessage("d3", "Can you share yesterday’s note?",
                        "You", "you", "demo-user", false, now - 3 * 60 * 60_000L),
                new Models.ChatMessage("d4", "Sending the CSC notes now.",
                        "Fatima Bello", "fatimabello", "u3", true, now - 2 * 60 * 60_000L)
        )));
        return map;
    }

    public static List<Models.CampusUpdate> updates() {
        long now = System.currentTimeMillis();
        return Arrays.asList(
                new Models.CampusUpdate(
                        "up-1", "Second semester registration",
                        "Portal opens Monday at 8:00. Clear your fees before you pick courses.",
                        "SDU Admin", true, "Campus Announcements", now
                ),
                new Models.CampusUpdate(
                        "up-2", "CSC 201 evening study",
                        "Library, 5pm. Bring your notes for the last assignment.",
                        "Faculty Rep", false, "Computer Science 200L", now - 3_600_000L
                )
        );
    }

    public static final String[] LEVELS = {"100", "200", "300", "400", "500"};
}
