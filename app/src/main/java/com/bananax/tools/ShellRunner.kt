package com.bananax.tools

import android.app.Activity
import rikka.shizuku.Shizuku

object ShellRunner {
    private const val REQ = 1001

    fun isReady(): Boolean = try {
        Shizuku.pingBinder() && Shizuku.checkSelfPermission() == 0
    } catch (_: Throwable) { false }

    fun request(activity: Activity?) {
        try {
            if (!Shizuku.pingBinder()) return
            if (Shizuku.isPreV11()) { Shizuku.requestPermission(REQ); return }
            if (Shizuku.checkSelfPermission() != 0) Shizuku.requestPermission(REQ)
        } catch (_: Throwable) {}
    }

    fun run(cmd: String): String {
        if (isReady()) {
            return try {
                val m = Shizuku::class.java.getMethod(
                    "newProcess",
                    Array<String>::class.java,
                    Array<String>::class.java,
                    String::class.java
                )
                val p = m.invoke(null, arrayOf("sh", "-c", cmd), null, null) as Process
                p.inputStream.bufferedReader().readText()
            } catch (_: Throwable) { "" }
        }
        return try {
            val p = Runtime.getRuntime().exec(arrayOf("sh", "-c", cmd))
            p.inputStream.bufferedReader().readText()
        } catch (_: Throwable) { "" }
    }
}