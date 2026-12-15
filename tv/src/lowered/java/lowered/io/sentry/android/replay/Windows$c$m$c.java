package lowered.io.sentry.android.replay;

/** Windows.kt (io.sentry.android.replay.m$c) */
public final class Windows$c$m$c {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.concurrent.CopyOnWriteArrayList) self).$init();
        return;
    }

    /** a(Lio/sentry/android/replay/d;)Z */
    public static int a(Object self, Object element) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.io.sentry.android.replay.Windows$m.b();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    if (element == null) { block = 1; continue; }
                case 3:
                    i2 = 1;
                    ((api.io.sentry.android.replay.Windows$d) element).f(o1, i2);
                    block = 1; continue;
                case 4:
                    iA1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).$parent$add(element);
                    return iA1;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.Windows$d.class);
        iA1 = ((api.io.sentry.android.replay.Windows$c$m$c) self).a(arg1);
        return iA1;
    }

    /** b(Lio/sentry/android/replay/d;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).$parent$contains(arg1);
        return iA1;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).$parent$size();
        return i0;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.android.replay.Windows$d ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.Windows$d.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$c$m$c) self).b(arg1);
                    return iA1;
            }
        }
    }

    /** d(Lio/sentry/android/replay/d;)I */
    public static int d(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).$parent$indexOf(arg1);
        return iA1;
    }

    /** e(Lio/sentry/android/replay/d;)I */
    public static int e(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).$parent$lastIndexOf(arg1);
        return iA1;
    }

    /** g(Lio/sentry/android/replay/d;)Z */
    public static int g(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.util.concurrent.CopyOnWriteArrayList) self).$parent$remove(arg1);
        return iA1;
    }

    /** indexOf(Ljava/lang/Object;)I */
    public static int indexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.android.replay.Windows$d ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.Windows$d.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$c$m$c) self).d(arg1);
                    return iA1;
            }
        }
    }

    /** lastIndexOf(Ljava/lang/Object;)I */
    public static int lastIndexOf(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.android.replay.Windows$d ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = -1;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.Windows$d.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$c$m$c) self).e(arg1);
                    return iA1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.io.sentry.android.replay.Windows$d ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.io.sentry.android.replay.Windows$d.class);
                    iA1 = ((api.io.sentry.android.replay.Windows$c$m$c) self).g(arg1);
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.io.sentry.android.replay.Windows$c$m$c) self).c();
        return i0;
    }
}
