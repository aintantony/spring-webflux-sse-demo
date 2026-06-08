package co.aintantony.kak.mono.sse;

import lombok.Getter;

@Getter
public class Notification {

    private String message;
    private Long timestamp;

    public Notification(String message) {
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

}
