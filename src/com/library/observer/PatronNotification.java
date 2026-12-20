
package com.library.observer;

public class PatronNotification implements Observer {

    private String patronName;

    public PatronNotification(String patronName) {
        this.patronName = patronName;
    }

    @Override
    public void update(String message) {
        System.out.println(
            "Notification for " + patronName + ": " + message
        );
    }
}
