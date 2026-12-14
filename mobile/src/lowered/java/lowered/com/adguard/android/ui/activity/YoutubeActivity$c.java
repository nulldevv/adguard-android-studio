package lowered.com.adguard.android.ui.activity;

/** com.adguard.android.ui.activity.YoutubeActivity$c */
public final class YoutubeActivity$c {
    /** Lcom/adguard/android/ui/activity/YoutubeActivity; */
    public Object f;

    /** <init>(Lcom/adguard/android/ui/activity/YoutubeActivity;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.activity.YoutubeActivity$c) self).f = arg1;
        ((api.android.support.v4.media.session.MediaSessionCompat$b) self).$init();
        return;
    }

    /** e(Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "action";
                    api.kotlin.jvm.internal.p.g(arg1, arg2);
                    arg2 = "com.adguard.youtube.STOP_PLAYBACK";
                    iA1 = api.kotlin.jvm.internal.p.b(arg1, arg2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.activity.YoutubeActivity$c) self).f;
                    ((api.g3.d) arg1).finishAndRemoveTask();
                case 2:
                    return;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$c) self).f;
        ((api.g3.d) o0).c0();
        return;
    }

    /** i()V */
    public static void i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$c) self).f;
        ((api.g3.d) o0).c0();
        return;
    }

    /** s(J)V */
    public static void s(Object self, long arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        o0 = ((api.com.adguard.android.ui.activity.YoutubeActivity$c) self).f;
        iA1 = Float.floatToRawIntBits((float) arg1);
        iA2 = 0x447a0000;
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
        api.com.adguard.android.ui.activity.YoutubeActivity.f0(o0, Float.intBitsToFloat(iA1));
        return;
    }
}
