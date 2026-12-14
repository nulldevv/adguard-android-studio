package lowered.android.support.v4.os;

/** android.support.v4.os.ResultReceiver$b */
public final class ResultReceiver$b {
    /** Landroid/support/v4/os/ResultReceiver; */
    public Object c;

    /** <init>(Landroid/support/v4/os/ResultReceiver;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.support.v4.os.ResultReceiver$b) self).c = arg1;
        ((api.android.support.v4.os.a$a) self).$init();
        return;
    }

    /** l0(ILandroid/os/Bundle;)V */
    public static void l0(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.support.v4.os.ResultReceiver$b) self).c;
                    o1 = ((api.android.support.v4.os.ResultReceiver) o0).i;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = api.android.support.v4.os.ResultReceiver$c.$allocate();
                    ((api.android.support.v4.os.ResultReceiver$c) o2).$init(o0, arg1, arg2);
                    ((api.android.os.Handler) o1).post(o2);
                    block = 3; continue;
                case 2:
                    ((api.android.support.v4.os.ResultReceiver) o0).a(arg1, arg2);
                case 3:
                    return;
            }
        }
    }
}
