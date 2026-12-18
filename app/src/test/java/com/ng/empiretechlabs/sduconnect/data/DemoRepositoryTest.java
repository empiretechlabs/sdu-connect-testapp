package com.ng.empiretechlabs.sduconnect.data;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class DemoRepositoryTest {
    @Test
    public void registerRequiresGmail() {
        DemoRepository repo = new DemoRepository();
        try {
            repo.register("student@yahoo.com", "secret12", "Ada");
            throw new AssertionError("expected failure");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("gmail"));
        }
    }

    @Test
    public void registerCreatesSession() {
        DemoRepository repo = new DemoRepository();
        Models.SessionUser user = repo.register("ada.okonkwo@gmail.com", "secret12", "Ada Okonkwo");
        assertEquals("adaokonkwo", user.username);
        assertFalse(user.setupComplete);
    }

    @Test
    public void searchFindsStudent() {
        DemoRepository repo = new DemoRepository();
        assertEquals(1, repo.searchStudents("fatima").size());
        assertEquals("Fatima Bello", repo.searchStudents("fatima").get(0).displayName);
    }

    @Test
    public void startDmIsIdempotent() {
        DemoRepository repo = new DemoRepository();
        Models.Student peer = repo.findStudent("u1");
        assertNotNull(peer);
        Models.DmThread a = repo.startDm(peer);
        Models.DmThread b = repo.startDm(peer);
        assertEquals(a.id, b.id);
    }

    @Test
    public void postChannelMessageAppends() {
        DemoRepository repo = new DemoRepository();
        Models.SessionUser user = repo.login("you@gmail.com", "demo");
        int before = repo.messagesForChannel("ch-computing").size();
        repo.postChannelMessage("ch-computing", "Hello campus", user);
        assertEquals(before + 1, repo.messagesForChannel("ch-computing").size());
    }
}
