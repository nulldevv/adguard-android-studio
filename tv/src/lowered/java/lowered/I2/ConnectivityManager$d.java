package lowered.I2;

/** ConnectivityManager.kt (I2.e$d) */
public final class ConnectivityManager$d {
    /** LI2/e; */
    public Object e;

    /** <init>(LI2/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.I2.ConnectivityManager$d) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.I2.ConnectivityManager$d) self).invoke();
        o0 = api.m6.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o0 = ((api.I2.ConnectivityManager$d) o1).e;
                    o2 = api.I2.ConnectivityManager.d(o0);
                    o0 = ((api.I2.ConnectivityManager$d) o1).e;
                    bridge.Runtime.lock(o2);
                case 1:
                    try {
                        o3 = api.I2.ConnectivityManager.c();
                        o4 = api.I2.ConnectivityManager.d(o0);
                        i4 = ((api.java.util.ArrayList) o4).size();
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "Let\'s configure the new Connectivity state, the current networks size: ";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(i4);
                        o4 = ((api.java.lang.StringBuilder) o5).$toString();
                        ((api.F2.Logger) o3).debug(o4);
                        o3 = api.I2.ConnectivityManager.d(o0);
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        i5 = 0;
                        o5 = null;
                        if (i4 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o6 = o4;
                        o6 = bridge.Runtime.cast(o6, api.I2.NetworkConnectivityChecker.class);
                        o6 = ((api.I2.NetworkConnectivityChecker) o6).getInternetState();
                        o7 = api.I2.InternetState.Available;
                        if (o6 != o7) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 48; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o4 = o5;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o4 = bridge.Runtime.cast(o4, api.I2.NetworkConnectivityChecker.class);
                        if (o4 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o3 = ((api.I2.NetworkConnectivityChecker) o4).getInternetState();
                        if (o3 != null) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o3 = api.I2.ConnectivityManager.d(o0);
                        o3 = ((api.java.lang.Iterable) o3).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        i4 = ((api.java.util.Iterator) o3).hasNext();
                        if (i4 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        o4 = ((api.java.util.Iterator) o3).next();
                        o6 = o4;
                        o6 = bridge.Runtime.cast(o6, api.I2.NetworkConnectivityChecker.class);
                        o6 = ((api.I2.NetworkConnectivityChecker) o6).getInternetState();
                        o7 = api.I2.InternetState.Connecting;
                        if (o6 != o7) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o5 = o4;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        o5 = bridge.Runtime.cast(o5, api.I2.NetworkConnectivityChecker.class);
                        if (o5 == null) { block = 15; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    try {
                        o3 = ((api.I2.NetworkConnectivityChecker) o5).getInternetState();
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 15:
                    try {
                        o3 = api.I2.InternetState.Unavailable;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 16:
                    try {
                        o4 = api.kotlin.jvm.internal.Ref$D.$allocate();
                        ((api.kotlin.jvm.internal.Ref$D) o4).$init();
                        o5 = api.I2.ConnectivityManager.d(o0);
                        o6 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o6).$init();
                        o5 = ((api.java.lang.Iterable) o5).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 17:
                    try {
                        i7 = ((api.java.util.Iterator) o5).hasNext();
                        if (i7 == 0) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 18:
                    try {
                        o7 = ((api.java.util.Iterator) o5).next();
                        o8 = o7;
                        o8 = bridge.Runtime.cast(o8, api.I2.NetworkConnectivityChecker.class);
                        o9 = ((api.I2.NetworkConnectivityChecker) o8).getInternetState();
                        o10 = api.I2.InternetState.Available;
                        o11 = api.I2.InternetState.Connecting;
                        o10 = new api.I2.InternetState[] {(api.I2.InternetState) o10, (api.I2.InternetState) o11};
                        i9 = api.A2.EnumExtensions.a(o9, o10);
                        if (i9 == 0) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 19:
                    try {
                        o8 = ((api.I2.NetworkConnectivityChecker) o8).getInternetState();
                        if (o8 != o3) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 20:
                    try {
                        ((api.java.util.Collection) o6).add(o7);
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 21:
                    try {
                        o5 = api.I2.ConnectivityManager.c();
                        o7 = api.java.util.ArrayList.$allocate();
                        i15 = 10;
                        i8 = api.n6.q.x(o6, i15);
                        ((api.java.util.ArrayList) o7).$init(i8);
                        o8 = ((api.java.lang.Iterable) o6).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 22:
                    try {
                        i9 = ((api.java.util.Iterator) o8).hasNext();
                        if (i9 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 23:
                    try {
                        o9 = ((api.java.util.Iterator) o8).next();
                        o9 = bridge.Runtime.cast(o9, api.I2.NetworkConnectivityChecker.class);
                        o10 = ((api.I2.NetworkConnectivityChecker) o9).getNetworkType();
                        o9 = ((api.I2.NetworkConnectivityChecker) o9).getInternetState();
                        o11 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o11).$init();
                        ((api.java.lang.StringBuilder) o11).append$2(o10);
                        o10 = ": ";
                        ((api.java.lang.StringBuilder) o11).append(o10);
                        ((api.java.lang.StringBuilder) o11).append$2(o9);
                        o9 = ((api.java.lang.StringBuilder) o11).$toString();
                        ((api.java.util.Collection) o7).add(o9);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 24:
                    try {
                        o8 = ",";
                        o9 = "[";
                        o10 = "]";
                        i14 = 56;
                        i16 = 0;
                        o16 = null;
                        i11 = 0;
                        o11 = null;
                        i12 = 0;
                        o12 = null;
                        i13 = 0;
                        o13 = null;
                        i1 = i15;
                        o15 = o16;
                        o7 = api.n6.q.v0(o7, o8, o9, o10, i11, o12, o13, i14, o15);
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Using the following checkers for state aggregation: ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append(o7);
                        o7 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.F2.Logger) o5).debug(o7);
                        o5 = api.java.util.ArrayList.$allocate();
                        i7 = api.n6.q.x(o6, i1);
                        ((api.java.util.ArrayList) o5).$init(i7);
                        o7 = ((api.java.lang.Iterable) o6).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 25:
                    try {
                        i8 = ((api.java.util.Iterator) o7).hasNext();
                        if (i8 == 0) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 26:
                    try {
                        o8 = ((api.java.util.Iterator) o7).next();
                        o8 = bridge.Runtime.cast(o8, api.I2.NetworkConnectivityChecker.class);
                        i8 = ((api.I2.NetworkConnectivityChecker) o8).getRoaming();
                        o8 = api.java.lang.Boolean.valueOf(i8);
                        ((api.java.util.Collection) o5).add(o8);
                        block = 25; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 27:
                    try {
                        o7 = api.java.lang.Boolean.TRUE;
                        i5 = ((api.java.util.List) o5).contains(o7);
                        ((api.kotlin.jvm.internal.Ref$D) o4).e = i5;
                        o5 = api.java.util.ArrayList.$allocate();
                        i1 = api.n6.q.x(o6, i1);
                        ((api.java.util.ArrayList) o5).$init(i1);
                        o1 = ((api.java.lang.Iterable) o6).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 28:
                    try {
                        i6 = ((api.java.util.Iterator) o1).hasNext();
                        if (i6 == 0) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 29:
                    try {
                        o6 = ((api.java.util.Iterator) o1).next();
                        o6 = bridge.Runtime.cast(o6, api.I2.NetworkConnectivityChecker.class);
                        o6 = ((api.I2.NetworkConnectivityChecker) o6).getNetworkType();
                        ((api.java.util.Collection) o5).add(o6);
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 30:
                    try {
                        i1 = ((api.java.util.List) o5).isEmpty();
                        i6 = 1;
                        if (i1 == 0) { block = 34; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 31:
                    try {
                        o1 = api.I2.ConnectivityManager.d(o0);
                        i1 = ((api.java.util.ArrayList) o1).isEmpty();
                        if (i1 == 0) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 32:
                    try {
                        o1 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.None;
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 33:
                    try {
                        o1 = api.I2.ConnectivityManager.d(o0);
                        o1 = api.n6.q.x0(o1);
                        o1 = bridge.Runtime.cast(o1, api.I2.NetworkConnectivityChecker.class);
                        o1 = ((api.I2.NetworkConnectivityChecker) o1).getNetworkType();
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 34:
                    try {
                        o1 = api.n6.q.d1(o5);
                        i1 = ((api.java.util.Set) o1).size();
                        if (i1 != i6) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 35:
                    try {
                        i1 = 0;
                        o1 = null;
                        o1 = ((api.java.util.List) o5).get(i1);
                        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.class);
                        block = 37; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 36:
                    try {
                        o1 = ((api.I2.ConnectivityManager) o0).getConnectivityState();
                        o1 = ((api.I2.ConnectivityState$f) o1).b();
                        o1 = api.I2.ConnectivityManager.g(o0, o5, o1);
                        o7 = api.I2.ConnectivityManager.c();
                        o8 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o8).$init();
                        o9 = "Multiple network types detected: ";
                        ((api.java.lang.StringBuilder) o8).append(o9);
                        ((api.java.lang.StringBuilder) o8).append$2(o5);
                        o5 = ", keeping current: ";
                        ((api.java.lang.StringBuilder) o8).append(o5);
                        ((api.java.lang.StringBuilder) o8).append$2(o1);
                        o5 = ((api.java.lang.StringBuilder) o8).$toString();
                        ((api.F2.Logger) o7).debug(o5);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 37:
                    try {
                        o5 = api.I2.ConnectivityManager$d$a.a;
                        i1 = ((api.java.lang.Enum) o1).ordinal();
                        i1 = ((int[]) o5)[i1];
                        if (i1 == i6) { block = 45; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 38:
                    try {
                        i5 = 2;
                        if (i1 == i5) { block = 44; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 39:
                    try {
                        i5 = 3;
                        if (i1 == i5) { block = 43; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 40:
                    try {
                        i4 = 4;
                        if (i1 != i4) { block = 42; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 41:
                    try {
                        o1 = api.I2.ConnectivityState$m.$allocate();
                        o4 = ((api.I2.ConnectivityManager) o0).k();
                        ((api.I2.ConnectivityState$m) o1).$init(o3, o4);
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 42:
                    try {
                        o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                        ((api.m6.NoWhenBranchMatchedException) o0).$init();
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 43:
                    try {
                        o1 = api.I2.ConnectivityState$c.$allocate();
                        o5 = ((api.I2.ConnectivityManager) o0).k();
                        i4 = ((api.kotlin.jvm.internal.Ref$D) o4).e;
                        ((api.I2.ConnectivityState$c) o1).$init(o3, o5, i4);
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 44:
                    try {
                        o1 = api.I2.ConnectivityState$d.$allocate();
                        i4 = ((api.kotlin.jvm.internal.Ref$D) o4).e;
                        ((api.I2.ConnectivityState$d) o1).$init(o3, i4);
                        block = 46; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 45:
                    try {
                        o1 = api.I2.ConnectivityState$l.$allocate();
                        ((api.I2.ConnectivityState$l) o1).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 46:
                    try {
                        api.I2.ConnectivityManager.i(o0, o1);
                        o0 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 47:
                    bridge.Runtime.unlock(o2);
                    return;
                case 48:
                    bridge.Runtime.unlock(o2);
                    throw (Throwable) o0;
            }
        }
    }
}
