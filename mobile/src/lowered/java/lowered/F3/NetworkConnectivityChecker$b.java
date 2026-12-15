package lowered.F3;

/** NetworkConnectivityChecker.kt (F3.k$b) */
public final class NetworkConnectivityChecker$b {
    /** LF3/k; */
    public Object e;

    /** <init>(LF3/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.F3.NetworkConnectivityChecker$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.F3.NetworkConnectivityChecker$b) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    o0 = api.F3.NetworkConnectivityChecker.b(o0);
                    o1 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    o1 = ((api.F3.NetworkConnectivityChecker) o1).getNetwork();
                    i0 = ((api.F3.InternetChecker) o0).a(o1);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 != i2) { block = 2; continue; }
                case 1:
                    o0 = api.F3.InternetState.Available;
                    o3 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    api.F3.NetworkConnectivityChecker.h(o3, i1);
                    block = 10; continue;
                case 2:
                    if (i0 != 0) { block = 19; continue; }
                case 3:
                    o0 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    i3 = api.F3.NetworkConnectivityChecker.a(o0);
                    i3 = i3 + i2;
                    api.F3.NetworkConnectivityChecker.h(o0, i3);
                    i0 = api.F3.NetworkConnectivityChecker.a(o0);
                    o3 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    i3 = api.F3.NetworkConnectivityChecker.c(o3);
                    if (i0 >= i3) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = i1;
                case 6:
                    if (i0 != i2) { block = 8; continue; }
                case 7:
                    o0 = api.F3.InternetState.Connecting;
                    o3 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    l4 = api.F3.NetworkConnectivityChecker.e(o3);
                    ((api.F3.NetworkConnectivityChecker) o3).q(l4);
                    block = 10; continue;
                case 8:
                    if (i0 != 0) { block = 18; continue; }
                case 9:
                    o0 = api.F3.InternetState.Unavailable;
                    o3 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    api.F3.NetworkConnectivityChecker.h(o3, i1);
                case 10:
                    o3 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    o3 = api.F3.NetworkConnectivityChecker.f(o3);
                    o4 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    bridge.Runtime.lock(o3);
                case 11:
                    try {
                        o4 = api.F3.NetworkConnectivityChecker.g(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 17; continue;
                    }
                case 12:
                    if (o4 == null) { block = 14; continue; }
                case 13:
                    i1 = i2;
                case 14:
                    bridge.Runtime.unlock(o3);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    o1 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    ((api.F3.NetworkConnectivityChecker) o1).setInternetState(o0);
                    o0 = ((api.F3.NetworkConnectivityChecker$b) self).e;
                    o0 = api.F3.NetworkConnectivityChecker.d(o0);
                    ((api.t7.Functions$a) o0).invoke();
                case 16:
                    return;
                case 17:
                    o0 = caughtError;
                    bridge.Runtime.unlock(o3);
                    throw (Throwable) o0;
                case 18:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 19:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
