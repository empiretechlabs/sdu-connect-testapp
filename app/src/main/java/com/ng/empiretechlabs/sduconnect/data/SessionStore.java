package com.ng.empiretechlabs.sduconnect.data;

import android.content.Context;
import android.content.SharedPreferences;

/** Persists the demo signed-in student locally. */
public final class SessionStore {
    private static final String PREFS = "sdu_connect_session";
    private static final String KEY_ID = "id";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_DISPLAY = "display";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_FACULTY = "faculty";
    private static final String KEY_DEPT = "dept";
    private static final String KEY_LEVEL = "level";
    private static final String KEY_BIO = "bio";
    private static final String KEY_MOOD = "mood";
    private static final String KEY_VERIFIED = "verified";
    private static final String KEY_SETUP = "setup";
    private static final String KEY_DARK = "dark";
    private static final String KEY_ONBOARDED = "onboarded";

    private final SharedPreferences prefs;

    public SessionStore(Context context) {
        prefs = context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public boolean hasSeenOnboarding() {
        return prefs.getBoolean(KEY_ONBOARDED, false);
    }

    public void setOnboarded(boolean value) {
        prefs.edit().putBoolean(KEY_ONBOARDED, value).apply();
    }

    public boolean isDarkMode() {
        return prefs.getBoolean(KEY_DARK, false);
    }

    public void setDarkMode(boolean dark) {
        prefs.edit().putBoolean(KEY_DARK, dark).apply();
    }

    public Models.SessionUser readUser() {
        String id = prefs.getString(KEY_ID, null);
        if (id == null || id.isEmpty()) return null;
        return new Models.SessionUser(
                id,
                prefs.getString(KEY_EMAIL, ""),
                prefs.getString(KEY_DISPLAY, "Student"),
                prefs.getString(KEY_USERNAME, "student"),
                prefs.getInt(KEY_FACULTY, 0),
                prefs.getInt(KEY_DEPT, 0),
                prefs.getString(KEY_LEVEL, ""),
                prefs.getString(KEY_BIO, ""),
                prefs.getString(KEY_MOOD, ""),
                prefs.getBoolean(KEY_VERIFIED, false),
                prefs.getBoolean(KEY_SETUP, false)
        );
    }

    public void saveUser(Models.SessionUser user) {
        prefs.edit()
                .putString(KEY_ID, user.id)
                .putString(KEY_EMAIL, user.email)
                .putString(KEY_DISPLAY, user.displayName)
                .putString(KEY_USERNAME, user.username)
                .putInt(KEY_FACULTY, user.facultyId)
                .putInt(KEY_DEPT, user.departmentId)
                .putString(KEY_LEVEL, user.levelCode)
                .putString(KEY_BIO, user.bio)
                .putString(KEY_MOOD, user.mood == null ? "" : user.mood)
                .putBoolean(KEY_VERIFIED, user.verified)
                .putBoolean(KEY_SETUP, user.setupComplete)
                .apply();
    }

    public void clearUser() {
        prefs.edit()
                .remove(KEY_ID)
                .remove(KEY_EMAIL)
                .remove(KEY_DISPLAY)
                .remove(KEY_USERNAME)
                .remove(KEY_FACULTY)
                .remove(KEY_DEPT)
                .remove(KEY_LEVEL)
                .remove(KEY_BIO)
                .remove(KEY_MOOD)
                .remove(KEY_VERIFIED)
                .remove(KEY_SETUP)
                .apply();
    }
}
