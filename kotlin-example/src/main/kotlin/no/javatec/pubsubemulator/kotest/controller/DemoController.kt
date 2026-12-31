package no.javatec.pubsubemulator.kotest.controller

import io.micronaut.http.MediaType
import io.micronaut.http.annotation.Body
import io.micronaut.http.annotation.Controller
import io.micronaut.http.annotation.Get
import io.micronaut.http.annotation.Post
import io.micronaut.http.annotation.Produces
import io.micronaut.scheduling.TaskExecutors
import io.micronaut.scheduling.annotation.ExecuteOn
import no.javatec.pubsubemulator.kotest.dto.SampleInputMessage
import no.javatec.pubsubemulator.kotest.service.ControllerService

@ExecuteOn(TaskExecutors.IO)
@Controller("/pubsubEmulatorDemo")
class DemoController(
    private val demoService: ControllerService,
) {
    @Produces(MediaType.TEXT_PLAIN)
    @Get
    fun index(): String = "Example Response"

    @Post
    fun postMethod(
        @Body inputMessage: SampleInputMessage,
    ) = demoService.processRequest(inputMessage)
}
