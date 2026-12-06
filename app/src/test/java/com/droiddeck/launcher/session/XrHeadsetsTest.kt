package com.droiddeck.launcher.session

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class XrHeadsetsTest {
    @Test fun picoSpaceProIsImmersiveButNotQuest() {
        assertTrue(XrHeadsets.immersive("B3110", "swan", "Pico"))
        assertFalse(QuestExperimental.supported("B3110", "swan", "Pico"))
    }

    @Test fun questsRemainImmersive() {
        assertTrue(XrHeadsets.immersive("Quest 3", "eureka", "Oculus"))
        assertTrue(XrHeadsets.immersive("Quest 2", "hollywood", "Oculus"))
    }

    @Test fun otherDevicesAreNot() {
        assertFalse(XrHeadsets.immersive("Phone", "phone", "Other"))
        assertFalse(XrHeadsets.immersive("A9210", "phoenix", "Pico"))
        assertFalse(XrHeadsets.immersive("Phone", "swan", "Other"))
    }
}
