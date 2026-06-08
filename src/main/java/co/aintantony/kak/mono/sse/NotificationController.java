package co.aintantony.kak.mono.sse;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@RestController
@RequestMapping("/notifications")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class NotificationController {

    private final Sinks.Many<Notification> notificationSinks = Sinks.many().multicast().onBackpressureBuffer();

    @GetMapping("/send")
    public String publishNotification(@RequestParam String message) {

        Notification notification = new Notification(message);
        notificationSinks.tryEmitNext(notification);
        return "Notification send " + message;
    }

    @GetMapping (produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<Notification> streamNotification() {
        return  notificationSinks.asFlux();
    }

}
