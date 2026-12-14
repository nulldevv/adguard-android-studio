package lowered.android.support.v4.os;

/** android.support.v4.os.ResultReceiver$c */
public final class ResultReceiver$c {
    public int e;
    /** Landroid/os/Bundle; */
    public Object i;
    /** Landroid/support/v4/os/ResultReceiver; */
    public Object j;

    /** <init>(Landroid/support/v4/os/ResultReceiver;ILandroid/os/Bundle;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.android.support.v4.os.ResultReceiver$c) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.android.support.v4.os.ResultReceiver$c) self).e = arg2;
        ((api.android.support.v4.os.ResultReceiver$c) self).i = arg3;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = ((api.android.support.v4.os.ResultReceiver$c) self).j;
        i1 = ((api.android.support.v4.os.ResultReceiver$c) self).e;
        o2 = ((api.android.support.v4.os.ResultReceiver$c) self).i;
        ((api.android.support.v4.os.ResultReceiver) o0).a(i1, o2);
        return;
    }
}
