package in.ashokit.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class TaskService {

    private AtomicInteger counter = new AtomicInteger(0);
    private AtomicInteger counter2 = new AtomicInteger(0);

    @Scheduled(fixedRate = 5000)
    @Async
    public void increment() {
        counter.incrementAndGet();
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter some number");
        int number = scanner.nextInt();
    }

    @Scheduled(fixedRate = 5000)
    @Async
    public void increment2() {
        counter2.incrementAndGet();
    }

    public int getCounter() {
        return counter.get();
    }
    public int getCounter2() {
        return counter2.get();
    }
}
