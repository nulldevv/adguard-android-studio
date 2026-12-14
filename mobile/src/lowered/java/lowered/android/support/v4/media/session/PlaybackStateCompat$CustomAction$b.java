package lowered.android.support.v4.media.session;

/** android.support.v4.media.session.PlaybackStateCompat$CustomAction$b */
public final class PlaybackStateCompat$CustomAction$b {
    public String a;
    /** Ljava/lang/CharSequence; */
    public Object b;
    public int c;
    /** Landroid/os/Bundle; */
    public Object d;

    /** <init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = api.android.text.TextUtils.isEmpty(arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).a = arg1;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).b = arg2;
                    ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).c = arg3;
                    return;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "You must specify an icon resource id to build a CustomAction";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "You must specify a name to build a CustomAction";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "You must specify an action to build a CustomAction";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** a()Landroid/support/v4/media/session/PlaybackStateCompat$CustomAction; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i3 = 0;
        o0 = api.android.support.v4.media.session.PlaybackStateCompat$CustomAction.$allocate();
        o1 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).a;
        o2 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).b;
        i3 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).c;
        o4 = ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction$b) self).d;
        ((api.android.support.v4.media.session.PlaybackStateCompat$CustomAction) o0).$init(o1, o2, i3, o4);
        return o0;
    }
}
