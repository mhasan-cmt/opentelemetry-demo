package dev.shafin.demo;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/main")
public class MainController {
    private static final Logger log = LoggerFactory.getLogger(MainController.class);

    @GetMapping
    public String home() {
        log.info("Hello endpoint was called");
        return "Hello, World!";
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name) {
        log.info("Greet endpoint was called with name: {}", name);
        simulateAction();
        return "Hello, " + name + "!";
    }

    @GetMapping("/slow")
    public String slow() {
        try {
            log.info("Slow endpoint was called, simulating delay");
            Thread.sleep(500);
            log.info("Delay finished");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Done";
    }

    private void simulateAction() {
        log.info("Simulating an action...");
        try {
            Thread.sleep(50);
            log.info("Action simulation complete.");
        } catch (InterruptedException e) {
            log.error("Simulation interrupted", e);
        }
    }
}
