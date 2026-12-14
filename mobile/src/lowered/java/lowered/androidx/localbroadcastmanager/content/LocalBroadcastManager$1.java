package lowered.androidx.localbroadcastmanager.content;

/** androidx.localbroadcastmanager.content.LocalBroadcastManager$1 */
public final class LocalBroadcastManager$1 {
    /** Landroidx/localbroadcastmanager/content/LocalBroadcastManager; */
    public Object this$0;

    /** <init>(Landroidx/localbroadcastmanager/content/LocalBroadcastManager;Landroid/os/Looper;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$1) self).this$0 = arg1;
        ((api.android.os.Handler) self).$init(arg2);
        return;
    }

    /** handleMessage(Landroid/os/Message;)V */
    public static void handleMessage(Object self, Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.os.Message) arg1).what;
                    i1 = 1;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    ((api.android.os.Handler) self).$parent$handleMessage(arg1);
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager$1) self).this$0;
                    ((api.androidx.localbroadcastmanager.content.LocalBroadcastManager) arg1).executePendingBroadcasts();
                case 3:
                    return;
            }
        }
    }
}
