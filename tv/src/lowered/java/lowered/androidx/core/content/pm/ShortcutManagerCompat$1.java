package lowered.androidx.core.content.pm;

/** androidx.core.content.pm.ShortcutManagerCompat$1 */
public final class ShortcutManagerCompat$1 {
    /** Landroid/content/IntentSender; */
    public Object val$callback;

    /** <init>(Landroid/content/IntentSender;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.content.pm.ShortcutManagerCompat$1) self).val$callback = arg1;
        ((api.android.content.BroadcastReceiver) self).$init();
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.core.content.pm.ShortcutManagerCompat$1) self).val$callback;
                        i4 = 0;
                        o4 = null;
                        i5 = 0;
                        o5 = null;
                        i2 = 0;
                        o2 = null;
                        i3 = 0;
                        o3 = null;
                        o1 = arg1;
                        ((api.android.content.IntentSender) o0).sendIntent(o1, i2, o3, o4, o5);
                    } catch (caught.api.android.content.IntentSender$SendIntentException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return;
            }
        }
    }
}
