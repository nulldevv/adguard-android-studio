package lowered.H2;

/** H2.b */
public final class b {
    /** LH2/b$b; */
    public static Object d;
    /** [C */
    public static char[] e;
    /** LB6/a; */
    public Object a;
    /** Ljava/lang/Object; */
    public Object b;
    public volatile String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H2.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H2.b$b) o0).$init(o1);
        api.H2.b.d = o0;
        o0 = "0123456789abcdef";
        o0 = ((api.java.lang.String) o0).toCharArray();
        o1 = "toCharArray(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        api.H2.b.e = o0;
        return;
    }

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "readSystemId";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.H2.b) self).a = arg1;
        arg1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) arg1).$init();
        ((api.H2.b) self).b = arg1;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.H2.b$a.$allocate();
        ((api.H2.b$a) o0).$init(arg1);
        ((api.H2.b) self).$init(o0);
        return;
    }

    /** a(LB6/a;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "getFallbackId";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "setFallbackId";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.H2.b) self).c;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.H2.b) self).b;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.H2.b) self).c;
                        if (o1 == null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 4:
                    try {
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.H2.b) self).a;
                        o1 = ((api.B6.a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        o1 = ((api.H2.b) self).c(o1);
                        if (o1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.B6.a) arg1).invoke();
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                        if (arg1 != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.H2.b) self).b();
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o1 = arg1;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        arg1 = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        ((api.H2.b) self).c = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.security.SecureRandom.$allocate();
                    ((api.java.security.SecureRandom) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = 18;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "mi";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 16;
                    if (i2 >= i3) { block = 3; continue; }
                case 2:
                    o3 = api.H2.b.e;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i4 = ((api.java.util.Random) o0).nextInt(i4);
                    i3 = ((char[]) o3)[i4];
                    ((api.java.lang.StringBuilder) o1).append$2(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i1 = api.V7.o.y(arg1);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = 48;
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    arg1 = o0;
                case 8:
                    return arg1;
            }
        }
    }
}
