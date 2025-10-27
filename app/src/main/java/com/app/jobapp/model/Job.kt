package com.app.jobapp.model

data class Job(
    val id: String,
    val companyLogoResId: Int,
    val jobTitle: String,
    val companyName: String,
    val location: String,
    val salary: String,
    val isFullTime: Boolean,
    val isSaved: Boolean = false
)
