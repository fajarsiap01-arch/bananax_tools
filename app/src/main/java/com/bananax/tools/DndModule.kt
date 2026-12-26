lpackage com.bananax.tools

import android.app.NotificationManager
import android.content.Context

class DndModule(private val ctx: Context) {
    fun enable() {
        val nm = ctx.getSystemService(Context.N