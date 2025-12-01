package in.ashokit.api;

import in.ashokit.service.TaskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TaskRestController {
    TaskService taskService;

    public TaskRestController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/counter")
    public String fetchCounter() {
        return "The current counter value : " + taskService.getCounter();
    }
    @GetMapping("/counter2")
    public String fetchCounter2() {
        return "The current counter value : " + taskService.getCounter2();
    }

}
