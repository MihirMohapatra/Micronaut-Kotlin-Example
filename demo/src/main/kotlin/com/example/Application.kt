package com.example

import io.micronaut.runtime.Micronaut
import io.micronaut.runtime.Micronaut.run
fun main(args: Array<String>) {
	//run(*args)

	Micronaut.build().args(*args)
		.packages("com.example")
		.start()
}
