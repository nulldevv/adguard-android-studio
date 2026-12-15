package lowered.E3;

/** ResolveApplicationIdImpl.kt (E3.b) */
public final class ResolveApplicationIdImpl {
    /** LE3/b$b; */
    public static Object d;
    /** [C */
    public static char[] e;
    /** Lt7/a; */
    public Object readSystemId;
    /** Ljava/lang/Object; */
    public Object sync;
    public volatile String c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E3.ResolveApplicationIdImpl$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E3.ResolveApplicationIdImpl$b) o0).$init(o1);
        api.E3.ResolveApplicationIdImpl.d = o0;
        o0 = "0123456789abcdef";
        o0 = ((api.java.lang.String) o0).toCharArray();
        o1 = "toCharArray(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.E3.ResolveApplicationIdImpl.e = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = api.E3.ResolveApplicationIdImpl$a.$allocate();
        ((api.E3.ResolveApplicationIdImpl$a) o0).$init(context);
        ((api.E3.ResolveApplicationIdImpl) self).$init(o0);
        return;
    }

    /** <init>(Lt7/a;)V */
    public static void initialize$2(Object self, Object readSystemId) throws Throwable {
        Object o0 = null;
        o0 = "readSystemId";
        api.kotlin.jvm.internal.Intrinsics.g(readSystemId, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E3.ResolveApplicationIdImpl) self).readSystemId = readSystemId;
        readSystemId = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) readSystemId).$init();
        ((api.E3.ResolveApplicationIdImpl) self).sync = readSystemId;
        return;
    }

    /** a(Lt7/a;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object a(Object self, Object getFallbackId, Object setFallbackId) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "getFallbackId";
                    api.kotlin.jvm.internal.Intrinsics.g(getFallbackId, o0);
                    o0 = "setFallbackId";
                    api.kotlin.jvm.internal.Intrinsics.g(setFallbackId, o0);
                    o0 = ((api.E3.ResolveApplicationIdImpl) self).cached;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.E3.ResolveApplicationIdImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 3:
                    try {
                        o1 = ((api.E3.ResolveApplicationIdImpl) self).cached;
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
                        o1 = ((api.E3.ResolveApplicationIdImpl) self).readSystemId;
                        o1 = ((api.t7.Functions$a) o1).invoke();
                        o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                        o1 = ((api.E3.ResolveApplicationIdImpl) self).c(o1);
                        if (o1 != null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 6:
                    try {
                        getFallbackId = ((api.t7.Functions$a) getFallbackId).invoke();
                        getFallbackId = bridge.Runtime.cast(getFallbackId, api.java.lang.String.class);
                        if (getFallbackId != null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 7:
                    try {
                        getFallbackId = ((api.E3.ResolveApplicationIdImpl) self).b();
                        ((api.kotlin.jvm.functions.Function1) setFallbackId).invoke(getFallbackId);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    try {
                        o1 = getFallbackId;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    try {
                        getFallbackId = caughtError;
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 10:
                    try {
                        ((api.E3.ResolveApplicationIdImpl) self).cached = o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 11:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 12:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) getFallbackId;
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
                    o3 = api.E3.ResolveApplicationIdImpl.e;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    i4 = ((api.java.util.Random) o0).nextInt(i4);
                    i3 = ((char[]) o3)[i4];
                    ((api.java.lang.StringBuilder) o1).append$3(i3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;)Ljava/lang/String; */
    public static Object c(Object self, Object systemId) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (systemId == null) { block = 7; continue; }
                case 1:
                    i1 = api.N8.o.y(systemId);
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i2 = ((api.java.lang.CharSequence) systemId).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.java.lang.CharSequence) systemId).charAt(i1);
                    i3 = 48;
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    block = 8; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    systemId = o0;
                case 8:
                    return systemId;
            }
        }
    }
}
