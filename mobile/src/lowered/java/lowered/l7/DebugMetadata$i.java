package lowered.l7;

/** DebugMetadata.kt (l7.i) */
public final class DebugMetadata$i {
    /** Ll7/i; */
    public static Object a;
    /** Ll7/i$a; */
    public static Object notOnJava9;
    /** Ll7/i$a; */
    public static Object cache;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.l7.DebugMetadata$i.$allocate();
        ((api.l7.DebugMetadata$i) o0).$init();
        api.l7.DebugMetadata$i.a = o0;
        o0 = api.l7.DebugMetadata$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.l7.DebugMetadata$a) o0).$init(o1, o1, o1);
        api.l7.DebugMetadata$i.notOnJava9 = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ll7/a;)Ll7/i$a; */
    public static Object a(Object self, Object continuation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.lang.Class.class;
                        o1 = "getModule";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        o1 = ((api.java.lang.Object) continuation).$getClass();
                        o1 = ((api.java.lang.Class) o1).getClassLoader();
                        o3 = "java.lang.Module";
                        o1 = ((api.java.lang.ClassLoader) o1).loadClass(o3);
                        o3 = "getDescriptor";
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(o3, o2);
                        continuation = ((api.java.lang.Object) continuation).$getClass();
                        continuation = ((api.java.lang.Class) continuation).getClassLoader();
                        o3 = "java.lang.module.ModuleDescriptor";
                        continuation = ((api.java.lang.ClassLoader) continuation).loadClass(o3);
                        o3 = "name";
                        continuation = ((api.java.lang.Class) continuation).getDeclaredMethod(o3, o2);
                        o2 = api.l7.DebugMetadata$a.$allocate();
                        ((api.l7.DebugMetadata$a) o2).$init(o0, o1, continuation);
                        api.l7.DebugMetadata$i.cache = o2;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o2;
                case 2:
                    continuation = api.l7.DebugMetadata$i.notOnJava9;
                    api.l7.DebugMetadata$i.cache = continuation;
                    return continuation;
            }
        }
    }

    /** b(Ll7/a;)Ljava/lang/String; */
    public static Object b(Object self, Object continuation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "continuation";
                    api.kotlin.jvm.internal.Intrinsics.g(continuation, o0);
                    o0 = api.l7.DebugMetadata$i.cache;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.l7.DebugMetadata$i) self).a(continuation);
                case 2:
                    o1 = api.l7.DebugMetadata$i.notOnJava9;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return o2;
                case 4:
                    o1 = ((api.l7.DebugMetadata$a) o0).a;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    continuation = ((api.java.lang.Object) continuation).$getClass();
                    continuation = ((api.java.lang.reflect.Method) o1).invoke(continuation, o2);
                    block = 7; continue;
                case 6:
                    continuation = o2;
                case 7:
                    if (continuation != null) { block = 9; continue; }
                case 8:
                    return o2;
                case 9:
                    o1 = ((api.l7.DebugMetadata$a) o0).b;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    continuation = ((api.java.lang.reflect.Method) o1).invoke(continuation, o2);
                    block = 12; continue;
                case 11:
                    continuation = o2;
                case 12:
                    if (continuation != null) { block = 14; continue; }
                case 13:
                    return o2;
                case 14:
                    o0 = ((api.l7.DebugMetadata$a) o0).c;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    continuation = ((api.java.lang.reflect.Method) o0).invoke(continuation, o2);
                    block = 17; continue;
                case 16:
                    continuation = o2;
                case 17:
                    i0 = (continuation instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o2 = continuation;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                case 19:
                    return o2;
            }
        }
    }
}
