package subscribers;

import interfaces.Subscriber;

public class FileSubscriber implements Subscriber {
    private final String filename;

    public FileSubscriber(String filename) {
        this.filename = filename;
    }

    @Override
    public void update(String message) {
        System.out.println("FileSubscriber writing to " + filename + ": " + message);
    }
}
