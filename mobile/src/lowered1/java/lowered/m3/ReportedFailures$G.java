package lowered.m3;

/** ReportedFailures.android.kt (m3.G) */
public final class ReportedFailures$G {

    /** a(Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.m3.ReportedFailures$G.e(arg1);
        return arg1;
    }

    /** b(Ljava/lang/Throwable;)Ljava/lang/Throwable; */
    public static Object b(Object failure) throws Throwable {
        Object o0 = null;
        o0 = "failure";
        api.kotlin.jvm.internal.Intrinsics.g(failure, o0);
        o0 = api.m3.ReportedFailures$E.$allocate();
        ((api.m3.ReportedFailures$E) o0).$init(failure);
        return o0;
    }

    /** c(Ljava/lang/Throwable;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.e7.Result$o.e;
                        o0 = api.java.util.IdentityHashMap.$allocate();
                        ((api.java.util.IdentityHashMap) o0).$init();
                        o0 = api.java.util.Collections.newSetFromMap(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 2:
                    try {
                        i1 = 0;
                        o1 = null;
                        if (arg1 == null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Set) o0).add(arg1);
                        if (i2 == 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.lang.Throwable) arg1).getSuppressed();
                        o3 = "getSuppressed(...)";
                        api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                        i2 = java.lang.reflect.Array.getLength(o2);
                        i3 = 1;
                        if (i2 != 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 5:
                    try {
                        i2 = i3;
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 6:
                    try {
                        i2 = i1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 7:
                    try {
                        i2 = i2 ^ i3;
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 8:
                    try {
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 9:
                    try {
                        i2 = (arg1 instanceof api.m3.ReportedFailures$E ? 1 : 0);
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 10:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.m3.ReportedFailures$E.class);
                        iA0 = ((api.m3.ReportedFailures$E) arg1).a();
                        if (iA0 != 0) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    try {
                        i1 = i3;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 12:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.java.lang.Throwable) arg1).getCause();
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 14:
                    try {
                        arg1 = api.java.lang.Boolean.valueOf(i1);
                        arg1 = api.e7.Result$o.a(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 15:
                    block = 17; continue;
                case 16:
                    o0 = api.e7.Result$o.e;
                    arg1 = api.e7.Result$p.a(arg1);
                    arg1 = api.e7.Result$o.a(arg1);
                case 17:
                    o0 = api.java.lang.Boolean.FALSE;
                    i1 = api.e7.Result$o.c(arg1);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = o0;
                case 19:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
                    return iA0;
            }
        }
    }

    /** d(Ljava/lang/Throwable;)V */
    public static void d(Object failure) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "failure";
                    api.kotlin.jvm.internal.Intrinsics.g(failure, o0);
                    i0 = api.m3.ReportedFailures$G.c(failure);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    api.l3.KitFailureRoute.d(failure);
                case 2:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Throwable;)Ljava/util/List; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.IdentityHashMap.$allocate();
                    ((api.java.util.IdentityHashMap) o0).$init();
                    o0 = api.java.util.Collections.newSetFromMap(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.f7.ArrayDeque.$allocate();
                    ((api.f7.ArrayDeque) o2).$init();
                    ((api.f7.ArrayDeque) o2).add(arg1);
                case 1:
                    iA0 = ((api.java.util.Collection) o2).isEmpty();
                    iA0 = iA0 ^ 1;
                    if (iA0 == 0) { block = 6; continue; }
                case 2:
                    arg1 = ((api.f7.ArrayDeque) o2).removeLast();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
                    i3 = ((api.java.util.Set) o0).add(arg1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    o3 = ((api.java.lang.Throwable) arg1).getSuppressed();
                    i4 = java.lang.reflect.Array.getLength(o3);
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.Collection) o1).add(o4);
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.f7.ArrayDeque) o2).add(arg1);
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    api.f7.q.D(o2, o3);
                    block = 1; continue;
                case 6:
                    return o1;
            }
        }
    }
}
