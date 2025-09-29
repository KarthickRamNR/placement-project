// Behavioral pattern

// 1.Observer pattern

Use Case: Imagine a YouTube Channel where students subscribe to get notified when a new video lecture is uploaded.

import java.util.ArrayList;
import java.util.List;

// Observer Interface
interface Subscriber {
    void update(String videoTitle);
}

// Concrete Observer
class Student implements Subscriber {
    private String name;
    public Student(String name) { this.name = name; }
    @Override
    public void update(String videoTitle) {
        System.out.println(name + " got notified: New video uploaded -> " + videoTitle);
    }
}

// Subject
class YouTubeChannel {
    private List<Subscriber> subscribers = new ArrayList<>();
    public void subscribe(Subscriber s) { subscribers.add(s); }
    public void uploadVideo(String title) {
        System.out.println("Channel uploaded: " + title);
        for (Subscriber s : subscribers) {
            s.update(title);
        }
    }
}

public class ObserverDemo {
    public static void main(String[] args) {
        YouTubeChannel channel = new YouTubeChannel();
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");

        channel.subscribe(s1);
        channel.subscribe(s2);

        channel.uploadVideo("Java Design Patterns - Observer Pattern");
    }
}


