package com.bookmari.walkie

/**
 * A photo (camera or gallery) picked to go out with the sender's next voice message -- one shot:
 * WalkieService consumes it when the next [send][WalkieService] happens and clears it immediately,
 * so attaching a photo never silently rides along with a later, unrelated message.
 *
 * Held in memory only, already downscaled and JPEG-compressed by whoever sets [pending] (see
 * MainActivity's camera/gallery handling) -- this object doesn't touch bitmaps or files itself.
 * Not persisted to Talk's conversation-history file: it only needs to survive from "picked" to
 * "sent", never across an app restart.
 */
object Attach {
    data class Pending(val mime: String, val base64: String)

    var pending: Pending? = null
        set(v) { field = v; onChange?.invoke() }

    var onChange: (() -> Unit)? = null
}
