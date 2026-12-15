package lowered.g3;

/** PlaybackReceiver.kt (g3.f) */
public final class PlaybackReceiver {
    /** Lg3/f$a; */
    public static Object b;
    /** Lg3/d; */
    public Object activity;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.g3.PlaybackReceiver$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.g3.PlaybackReceiver$a) o0).$init(o1);
        api.g3.PlaybackReceiver.b = o0;
        return;
    }

    /** <init>(Lg3/d;)V */
    public static void initialize(Object self, Object activity) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        ((api.android.content.BroadcastReceiver) self).$init();
        ((api.g3.PlaybackReceiver) self).activity = activity;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.android.content.IntentFilter.$allocate();
        o1 = "com.adguard.youtube.TOGGLE_PLAYBACK";
        ((api.android.content.IntentFilter) o0).$init(o1);
        o1 = "com.adguard.youtube.STOP_PLAYBACK";
        ((api.android.content.IntentFilter) o0).addAction(o1);
        o1 = ((api.g3.PlaybackReceiver) self).activity;
        i2 = 0;
        o2 = null;
        api.y3.ReceiverExtensions.a(o1, self, o0, i2);
        return;
    }

    /** b()V */
    public static void b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.g3.PlaybackReceiver) self).activity;
        ((api.android.content.Context) o0).unregisterReceiver(self);
        return;
    }

    /** onReceive(Landroid/content/Context;Landroid/content/Intent;)V */
    public static void onReceive(Object self, Object context, Object intent) throws Throwable {
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (intent == null) { block = 2; continue; }
                case 1:
                    context = ((api.android.content.Intent) intent).getAction();
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    context = null;
                case 3:
                    if (context == null) { block = 12; continue; }
                case 4:
                    iA2 = ((api.java.lang.String) context).$hashCode();
                    i0 = -2038646814;
                    if (iA2 == i0) { block = 10; continue; }
                case 5:
                    i0 = 0x526f69f4;
                    if (iA2 == i0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    intent = "com.adguard.youtube.STOP_PLAYBACK";
                    iA1 = ((api.java.lang.String) context).$equals(intent);
                    if (iA1 != 0) { block = 9; continue; }
                case 8:
                    block = 12; continue;
                case 9:
                    context = ((api.g3.PlaybackReceiver) self).activity;
                    ((api.g3.BaseYoutubeActivity) context).finishAndRemoveTask();
                    block = 12; continue;
                case 10:
                    intent = "com.adguard.youtube.TOGGLE_PLAYBACK";
                    iA1 = ((api.java.lang.String) context).$equals(intent);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    context = ((api.g3.PlaybackReceiver) self).activity;
                    ((api.g3.BaseYoutubeActivity) context).c0();
                case 12:
                    return;
            }
        }
    }
}
