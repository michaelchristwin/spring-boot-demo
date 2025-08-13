package com.example.demo

import java.util.concurrent.atomic.AtomicLong

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

data class IndexGreeting(val message: String, val author: String)
data class Greeting(val id: Long, val content: String)

@SpringBootApplication
@RestController
class DemoApplication {
    companion object {
        private const val TEMPLATE = "Hello, %s!"
    }
    private val counter = AtomicLong()

    @GetMapping("/")
    fun index(): IndexGreeting {
        return IndexGreeting("Hello World","Spring Boot X Kotlin")
    }
	@GetMapping("/hello")
	fun hello(@RequestParam(value = "name", defaultValue = "World") name: String): String {
    	return "Hello $name!"
}

     @GetMapping("/greeting")
    fun greeting(@RequestParam name: String = "World") =
        Greeting(counter.incrementAndGet(), String.format(TEMPLATE,name))
}



fun main(args: Array<String>) {
	runApplication<DemoApplication>(*args)
}
