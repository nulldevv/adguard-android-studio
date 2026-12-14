package lowered.G3;

/** G3.a */
public final class a {
    /** LG3/a$c; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    public volatile boolean a;
    public long b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.G3.a$c.$allocate();
        i1 = 0;
        o1 = null;
        ((api.G3.a$c) o0).$init(o1);
        api.G3.a.c = o0;
        o0 = api.C3.q.a;
        o1 = api.G3.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.G3.a.d = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lm3/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "bus";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.G3.a.d;
                    o1 = "Device screen manager is initializing\u2026";
                    ((api.C3.n) o0).debug(o1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "power";
                        arg1 = ((api.android.content.Context) arg1).getSystemService(o1);
                        i1 = (arg1 instanceof api.android.os.PowerManager ? 1 : 0);
                        if (i1 == 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.android.os.PowerManager.class);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    o1 = api.G3.a.d;
                    o2 = "Error getting PowerManager";
                    ((api.C3.n) o1).warn(o2, arg1);
                case 5:
                    arg1 = o0;
                case 6:
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    iA1 = ((api.android.os.PowerManager) arg1).isInteractive();
                    o0 = api.java.lang.Boolean.valueOf(iA1);
                case 8:
                    arg1 = api.java.lang.Boolean.TRUE;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                    block = 14; continue;
                case 10:
                    arg1 = api.java.lang.Boolean.FALSE;
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg1);
                    i1 = 0;
                    o1 = null;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    iA1 = i1;
                    block = 14; continue;
                case 12:
                    if (o0 != null) { block = 15; continue; }
                case 13:
                    arg1 = api.G3.a.d;
                    o0 = api.G3.a$a.e;
                    ((api.C3.n) arg1).d(o0);
                    block = 11; continue;
                case 14:
                    ((api.G3.a) self).a = iA1;
                    o5 = api.G3.a$b.$allocate();
                    ((api.G3.a$b) o5).$init(self);
                    arg1 = api.V3.a$b.class;
                    o1 = api.kotlin.jvm.internal.H.b(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o0 = arg2;
                    ((api.m3.e) o0).b(o1, i2, i3, i4, o5);
                    arg1 = api.G3.a.d;
                    arg2 = "Device Screen manager is initialized";
                    ((api.C3.n) arg1).info(arg2);
                    return;
                case 15:
                    arg1 = api.e7.l.$allocate();
                    ((api.e7.l) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** a(LG3/a;LV3/a$b;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.G3.a) arg1).e(arg2);
        return;
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.G3.a) self).a;
        return i0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.G3.a) self).a;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.G3.a) self).d();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** d()Z */
    public static int d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    l2 = ((api.G3.a) self).b;
                    l0 = l0 - l2;
                    l2 = 60000L;
                    i0 = Long.compare(l0, l2);
                    if (i0 <= 0) { block = 2; continue; }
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

    /** e(LV3/a$b;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.V3.a$b) arg1).a();
                    i0 = ((api.G3.a) self).a;
                    if (i0 != iA1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.G3.a.d;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Device screen state changed to ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).info(o1);
                    ((api.G3.a) self).a = iA1;
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.G3.a) self).b = l0;
                    return;
            }
        }
    }
}
