package lowered.io.sentry.android.core.internal.threaddump;

/** io.sentry.android.core.internal.threaddump.b */
public final class b {
    /** Ljava/util/ArrayList; */
    public Object a;
    public int b;
    public int c;
    public int d;

    /** <init>(Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.core.internal.threaddump.b) self).a = arg1;
        i0 = 0;
        o0 = null;
        ((api.io.sentry.android.core.internal.threaddump.b) self).b = i0;
        iA1 = ((api.java.util.ArrayList) arg1).size();
        ((api.io.sentry.android.core.internal.threaddump.b) self).c = iA1;
        return;
    }

    /** c(Ljava/io/BufferedReader;)Lio/sentry/android/core/internal/threaddump/b; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    o2 = ((api.java.io.BufferedReader) arg1).readLine();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    i1 = i1 + 1;
                    o3 = api.io.sentry.android.core.internal.threaddump.a.$allocate();
                    ((api.io.sentry.android.core.internal.threaddump.a) o3).$init(i1, o2);
                    ((api.java.util.ArrayList) o0).add(o3);
                    block = 1; continue;
                case 3:
                    arg1 = api.io.sentry.android.core.internal.threaddump.b.$allocate();
                    ((api.io.sentry.android.core.internal.threaddump.b) arg1).$init(o0);
                    return arg1;
            }
        }
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.internal.threaddump.b) self).d;
                    i1 = ((api.io.sentry.android.core.internal.threaddump.b) self).c;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** b()Lio/sentry/android/core/internal/threaddump/a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.io.sentry.android.core.internal.threaddump.b) self).d;
                    i1 = ((api.io.sentry.android.core.internal.threaddump.b) self).b;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    i1 = ((api.io.sentry.android.core.internal.threaddump.b) self).c;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.io.sentry.android.core.internal.threaddump.b) self).a;
                    i2 = i0 + 1;
                    ((api.io.sentry.android.core.internal.threaddump.b) self).d = i2;
                    o0 = ((api.java.util.ArrayList) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.io.sentry.android.core.internal.threaddump.a.class);
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.core.internal.threaddump.b) self).d;
        i0 = i0 + -1;
        ((api.io.sentry.android.core.internal.threaddump.b) self).d = i0;
        return;
    }
}
