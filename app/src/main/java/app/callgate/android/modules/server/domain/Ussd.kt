package app.callgate.android.modules.server.domain

data class PostUssdRequest(
    val code: String,
)

data class PostUssdResponse(
    val code: String,
    val response: String,
)
