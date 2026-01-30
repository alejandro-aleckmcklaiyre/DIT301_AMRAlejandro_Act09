package com.example.firebasechatapp

import com.google.firebase.firestore.DocumentId
import java.util.Date

data class Message(
    @DocumentId
    val id: String = "",
    val text: String = "",
    val senderEmail: String = "",
    val timestamp: Long = 0L
) {
    constructor() : this("", "", "", 0L)
}
