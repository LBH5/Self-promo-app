package com.brnaime.selfpromoapp

import java.io.Serializable

data class Message(
    val contactName: String,
    val contactNumber: String,
    val displayName: String,
    val includeJunior: Boolean,
    val immediateStart: Boolean,
    val jobTitle: String?,
    val startDate: String?
): Serializable{
    fun getFullJobDesc() = if (includeJunior) "a Junior $jobTitle" else "an $jobTitle"
    fun getAvailability() = if (immediateStart) "immediately" else "from $startDate"
}
