package com.ng.empiretechlabs.sduconnect.data;

import java.util.Objects;

/** Shared domain models for the demo store (Java). */
public final class Models {
    private Models() {}

    public static final class Faculty {
        public final int id;
        public final String name;

        public Faculty(int id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    public static final class Department {
        public final int id;
        public final int facultyId;
        public final String name;

        public Department(int id, int facultyId, String name) {
            this.id = id;
            this.facultyId = facultyId;
            this.name = name;
        }
    }

    public static final class Channel {
        public final String id;
        public final String name;
        public final String kind;
        public final int members;
        public final String lastBody;
        public final long lastAtMillis;

        public Channel(String id, String name, String kind, int members, String lastBody, long lastAtMillis) {
            this.id = id;
            this.name = name;
            this.kind = kind;
            this.members = members;
            this.lastBody = lastBody;
            this.lastAtMillis = lastAtMillis;
        }
    }

    public static final class ChatMessage {
        public final String id;
        public final String body;
        public final String displayName;
        public final String username;
        public final String userId;
        public final boolean verified;
        public final long createdAtMillis;

        public ChatMessage(
                String id,
                String body,
                String displayName,
                String username,
                String userId,
                boolean verified,
                long createdAtMillis
        ) {
            this.id = id;
            this.body = body;
            this.displayName = displayName;
            this.username = username;
            this.userId = userId;
            this.verified = verified;
            this.createdAtMillis = createdAtMillis;
        }
    }

    public static final class Student {
        public final String id;
        public final String displayName;
        public final String username;
        public final boolean verified;
        public final String facultyName;
        public final String departmentName;
        public final String levelCode;
        public final String bio;
        public final String mood;
        public final long lastSeenMillis;
        public final double lat;
        public final double lng;

        public Student(
                String id,
                String displayName,
                String username,
                boolean verified,
                String facultyName,
                String departmentName,
                String levelCode,
                String bio,
                String mood,
                long lastSeenMillis,
                double lat,
                double lng
        ) {
            this.id = id;
            this.displayName = displayName;
            this.username = username;
            this.verified = verified;
            this.facultyName = facultyName;
            this.departmentName = departmentName;
            this.levelCode = levelCode;
            this.bio = bio;
            this.mood = mood;
            this.lastSeenMillis = lastSeenMillis;
            this.lat = lat;
            this.lng = lng;
        }

        public String campusLine() {
            StringBuilder sb = new StringBuilder();
            if (facultyName != null && !facultyName.isEmpty()) sb.append(facultyName);
            if (departmentName != null && !departmentName.isEmpty()) {
                if (sb.length() > 0) sb.append(" · ");
                sb.append(departmentName);
            }
            if (levelCode != null && !levelCode.isEmpty()) {
                if (sb.length() > 0) sb.append(" · ");
                sb.append(levelCode).append("L");
            }
            return sb.toString();
        }
    }

    public static final class DmThread {
        public final String id;
        public final String peerId;
        public final String peerName;
        public final String peerUsername;
        public final boolean peerVerified;
        public final String peerMood;
        public final String campusLine;
        public final String lastBody;
        public final long lastAtMillis;
        public final int unreadCount;
        public final long peerLastSeenMillis;

        public DmThread(
                String id,
                String peerId,
                String peerName,
                String peerUsername,
                boolean peerVerified,
                String peerMood,
                String campusLine,
                String lastBody,
                long lastAtMillis,
                int unreadCount,
                long peerLastSeenMillis
        ) {
            this.id = id;
            this.peerId = peerId;
            this.peerName = peerName;
            this.peerUsername = peerUsername;
            this.peerVerified = peerVerified;
            this.peerMood = peerMood;
            this.campusLine = campusLine;
            this.lastBody = lastBody;
            this.lastAtMillis = lastAtMillis;
            this.unreadCount = unreadCount;
            this.peerLastSeenMillis = peerLastSeenMillis;
        }
    }

    public static final class CampusUpdate {
        public final String id;
        public final String title;
        public final String body;
        public final String displayName;
        public final boolean pinned;
        public final String channelName;
        public final long createdAtMillis;

        public CampusUpdate(
                String id,
                String title,
                String body,
                String displayName,
                boolean pinned,
                String channelName,
                long createdAtMillis
        ) {
            this.id = id;
            this.title = title;
            this.body = body;
            this.displayName = displayName;
            this.pinned = pinned;
            this.channelName = channelName;
            this.createdAtMillis = createdAtMillis;
        }
    }

    public static final class SessionUser {
        public final String id;
        public final String email;
        public final String displayName;
        public final String username;
        public final int facultyId;
        public final int departmentId;
        public final String levelCode;
        public final String bio;
        public final String mood;
        public final boolean verified;
        public final boolean setupComplete;

        public SessionUser(
                String id,
                String email,
                String displayName,
                String username,
                int facultyId,
                int departmentId,
                String levelCode,
                String bio,
                String mood,
                boolean verified,
                boolean setupComplete
        ) {
            this.id = id;
            this.email = email;
            this.displayName = displayName;
            this.username = username;
            this.facultyId = facultyId;
            this.departmentId = departmentId;
            this.levelCode = levelCode;
            this.bio = bio;
            this.mood = mood;
            this.verified = verified;
            this.setupComplete = setupComplete;
        }

        public SessionUser withProfile(int facultyId, int departmentId, String levelCode, String displayName, String bio) {
            return new SessionUser(
                    id, email, displayName, username, facultyId, departmentId, levelCode,
                    bio, mood, verified, true
            );
        }

        public SessionUser withMood(String mood) {
            return new SessionUser(
                    id, email, displayName, username, facultyId, departmentId, levelCode,
                    bio, mood, verified, setupComplete
            );
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof SessionUser that)) return false;
            return Objects.equals(id, that.id);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }
}
