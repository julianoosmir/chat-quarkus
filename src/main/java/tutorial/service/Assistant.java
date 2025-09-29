package tutorial.service;

import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;
import jakarta.enterprise.context.ApplicationScoped;

@RegisterAiService
public interface Assistant {

    @UserMessage("Say 'hello world' using a 4 line poem.")
    String greeting();
}