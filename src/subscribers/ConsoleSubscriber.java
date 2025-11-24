package subscribers;

import interfaces.Subscriber;

public class ConsoleSubscriber implements Subscriber {
    @Override
    public void update(String message) {
        System.out.println("ConsoleSubscriber received: " + message);
    }
}
