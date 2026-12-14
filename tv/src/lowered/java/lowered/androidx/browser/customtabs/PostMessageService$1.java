package lowered.androidx.browser.customtabs;

/** androidx.browser.customtabs.PostMessageService$1 */
public final class PostMessageService$1 {
    /** Landroidx/browser/customtabs/PostMessageService; */
    public Object this$0;

    /** <init>(Landroidx/browser/customtabs/PostMessageService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.browser.customtabs.PostMessageService$1) self).this$0 = arg1;
        ((api.android.support.customtabs.c$a) self).$init();
        return;
    }

    /** onMessageChannelReady(Landroid/support/customtabs/a;Landroid/os/Bundle;)V */
    public static void onMessageChannelReady(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.support.customtabs.a) arg1).onMessageChannelReady(arg2);
        return;
    }

    /** onPostMessage(Landroid/support/customtabs/a;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void onPostMessage(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.android.support.customtabs.a) arg1).onPostMessage(arg2, arg3);
        return;
    }
}
