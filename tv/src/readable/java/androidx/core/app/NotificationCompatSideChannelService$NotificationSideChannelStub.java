package androidx.core.app;

import android.app.Notification;
import android.os.Binder;
import android.support.v4.app.a$a;

/** NotificationCompatSideChannelService.java */
class NotificationCompatSideChannelService$NotificationSideChannelStub extends a$a {
    final NotificationCompatSideChannelService this$0;

    public NotificationCompatSideChannelService$NotificationSideChannelStub(NotificationCompatSideChannelService this$0) {
        this.this$0 = this$0;
    }

    public void cancel(String text, int number, String text2) {
        this.this$0.checkPermission(Binder.getCallingUid(), text);
        long number2 = Binder.clearCallingIdentity();

        try {
            this.this$0.cancel(text, number, text2);
        } finally {
            Binder.restoreCallingIdentity(number2);
        }
    }

    public void cancelAll(String text) {
        this.this$0.checkPermission(Binder.getCallingUid(), text);
        long number = Binder.clearCallingIdentity();

        try {
            this.this$0.cancelAll(text);
        } finally {
            Binder.restoreCallingIdentity(number);
        }
    }

    public void notify(String text, int number, String text2, Notification notification) {
        this.this$0.checkPermission(Binder.getCallingUid(), text);
        long number2 = Binder.clearCallingIdentity();

        try {
            this.this$0.notify(text, number, text2, notification);
        } finally {
            Binder.restoreCallingIdentity(number2);
        }
    }
}
