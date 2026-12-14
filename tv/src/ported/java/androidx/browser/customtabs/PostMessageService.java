package androidx.browser.customtabs;

/** PostMessageService.java */
public class PostMessageService extends android.app.Service {
    private android.support.customtabs.c$a mBinder;

    public PostMessageService() {
        super();
        androidx.browser.customtabs.PostMessageService$1 item = new androidx.browser.customtabs.PostMessageService$1(this);
        this.mBinder = item;
    }

    public android.os.IBinder onBind(android.content.Intent intent) {
        android.support.customtabs.c$a item = this.mBinder;
        return item;
    }
}
