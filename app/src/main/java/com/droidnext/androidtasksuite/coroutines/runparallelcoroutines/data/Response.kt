package com.droidnext.androidtasksuite.coroutines.runparallelcoroutines.data

data class Response1(
    val data1: String
)

data class Response2(
    val data2: String
)

data class Response3(
    val data3: String
)

data class Response(
    val data1: Response1,
    val data2: Response2,
    val data3: Response3
)
