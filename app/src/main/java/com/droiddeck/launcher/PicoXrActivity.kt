package com.droiddeck.launcher

/**
 * PICO OS places an activity in the task's spatial window unless it runs in its own task and carries
 * the `pvr.app.type` tag, so the immersive view has its own manifest entry there.
 */
class PicoXrActivity : QuestXrActivity()
