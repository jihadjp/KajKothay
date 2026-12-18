package com.jihadjpbd.kajkothay.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@SpringBootApplication
class KajKothayBackendApplication

fun main(args: Array<String>) {
    runApplication<KajKothayBackendApplication>(*args)
}

@RestController
class HomeController {
    @GetMapping("/")
    fun home(): String {
        return "Welcome to KajKothay Backend API"
    }
}
