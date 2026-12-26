package com.bananax.tools

import android.content.Context

class BoostModule(private val ctx: Context) {
    fun lockRhz() {
        ShellRunner.run("cmd power set-fixed-performance-mode-enabled true")
        ShellRunner.run("settings put global window_animation_scale 0.5")
        ShellRunner.run("settings put global transition_animation_scale 0.5")
        ShellRunner.run("settings put global animator_duration_scale 0.5")
    }

    fun unlock() {
        ShellRunner.run("cmd power set-fixed-performance-mode-enabled false")
        ShellRunner.run("settings put global window_animation_scale 1.0")
        ShellRunner.run("settings put global transition_animation_scale 1.0")
        ShellRunner.run("settings put global animator_duration_scale 1.0")
    }
}