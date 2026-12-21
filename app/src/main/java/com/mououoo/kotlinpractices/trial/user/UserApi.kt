package com.mououoo.kotlinpractices.trial.user

class UserApi {
    fun getPosts(): List<Post> {
        return listOf(
            Post("content"),
            Post("post")
        )
    }

    fun getUser(): User {
        return User(
            username = "mulyani",
            email = "mulyanimu@gmail.com"
        )
    }
}