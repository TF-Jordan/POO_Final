package Services.Notification;


import java.util.concurrent.CompletableFuture;

public interface NotificationService {
    void envoyerNotification(String dest,String sujet,String msg);

}
