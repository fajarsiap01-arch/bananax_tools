package com.bananax.tools

import android.content.Context

class RecoilModule(ctx: Context) {
    private val prefs = ctx.getSharedPreferences("bx_recoil", Context.MODE_PRIVATE)

    fun enable(on: Boolean) {
        prefs.edit().putBoolean("on", on).apply()
        if (on) {
            ShellRunner.run("settings put secure bananax_recoil 4")
            ShellRunner.run("settings put secure bananax_spread 4")
        } else {
            ShellRunner.run("settings delete secure bananax_recoil")
            ShellRunner.run("settings delete secure bananax_spread")
        }
    }
}