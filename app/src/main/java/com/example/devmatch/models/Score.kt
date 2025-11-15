package com.example.devmatch.models

data class Score(
    var backend: Int = 0,
    var frontend: Int = 0,
    var data: Int = 0,
    var mobile: Int = 0,
    var devops: Int = 0,
    var security: Int = 0,
    var fullstack: Int = 0,
    var gamedev: Int = 0
) {
    fun getWinningProfile(): String {
        val scores = mapOf(
            "Arquiteto de Soluções" to backend,
            "Mago do Frontend" to frontend,
            "Cientista de Dados" to data,
            "Ninja Mobile" to mobile,
            "DevOps Master" to devops,
            "Guardian da Segurança" to security,
            "Dev Full Stack" to fullstack,
            "Game Developer" to gamedev
        )
        return scores.maxByOrNull { it.value }?.key ?: "Dev Full Stack"
    }
}
