package tutorial;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import tutorial.service.Assistant;
import tutorial.service.Llama3Service;

@Path("/chat")
public class ChatResource {

    @Inject
    Assistant assistant;

    @Inject
    Llama3Service llama3Service;

    @GET
    public String hello() {
        return assistant.greeting();
    }

    @GET
    @Path("/llama")
    @Produces(MediaType.TEXT_PLAIN)
    public String getChatResponse(@QueryParam("message") String message) {
        if (message == null || message.isBlank()) {
            return "Por favor, envie uma mensagem. Ex: /chat/llama?message=Ola";
        }
        return llama3Service.chat(message);
    }
}
