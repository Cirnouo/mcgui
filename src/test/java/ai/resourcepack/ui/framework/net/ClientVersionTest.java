package ai.resourcepack.ui.framework.net;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClientVersionTest {

    @Test
    void anOlderGameIsNotSentAPackItCannotLoad() {
        assertFalse(ClientVersion.loadsPack(773), "1.21.10");
        assertTrue(ClientVersion.loadsPack(774), "1.21.11");
        assertTrue(ClientVersion.loadsPack(779), "26.4.1");
        assertTrue(ClientVersion.loadsPack(900), "a version not out yet is tried");
        assertTrue(ClientVersion.loadsPack(-1), "nobody said");
    }
}
