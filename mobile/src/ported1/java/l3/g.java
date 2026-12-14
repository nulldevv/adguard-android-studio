package l3;

/** KitUncaughtErrorHandler.android.kt */
public final class g {
    private g() {}

    public static final void a(Throwable failure) {
        kotlin.jvm.internal.p.g((Object) failure, "failure");
        boolean flag = m3.G.c(failure);
        if (!flag) {
            l3.c.d(failure);
            return;
        }
        android.os.Looper looper = android.os.Looper.myLooper();
        android.os.Looper looper2 = android.os.Looper.getMainLooper();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) looper, (Object) looper2);
        if (flag2) {
            l3.c.d(failure);
            return;
        }
    }
}
