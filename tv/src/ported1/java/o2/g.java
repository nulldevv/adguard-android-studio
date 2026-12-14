package o2;

/** KitUncaughtErrorHandler.android.kt */
public final class g {
    private g() {}

    public static final void a(Throwable failure) {
        kotlin.jvm.internal.p.f((Object) failure, "failure");
        boolean flag = p2.F.c(failure);
        if (!flag) {
            o2.c.d(failure);
            return;
        }
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Looper looper2 = android.os.Looper.getMainLooper();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) looper, (Object) looper2);
        if (flag2) {
            o2.c.d(failure);
            return;
        }
    }
}
