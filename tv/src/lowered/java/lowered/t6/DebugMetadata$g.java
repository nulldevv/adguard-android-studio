package lowered.t6;

/** DebugMetadata.kt (t6.g) */
public final class DebugMetadata$g {

    /** a(II)V */
    public static void a(int expected, int actual) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (actual > expected) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Debug metadata version mismatch. Expected: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(expected);
                    oA0 = ", got ";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    ((api.java.lang.StringBuilder) o1).append(actual);
                    oA0 = ". Please update the Kotlin standard library.";
                    ((api.java.lang.StringBuilder) o1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    oA0 = ((api.java.lang.Object) oA0).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Lt6/a;)Lt6/f; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        o0 = api.t6.DebugMetadata$f.class;
        arg1 = ((api.java.lang.Class) arg1).getAnnotation(o0);
        arg1 = bridge.Runtime.cast(arg1, api.t6.DebugMetadata$f.class);
        return arg1;
    }

    /** c(Lt6/a;)I */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) arg1).$getClass();
                        o1 = "label";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                        arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                        i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                        if (i0 == 0) { block = 2; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 1:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 2:
                    try {
                        iA0 = 0;
                        arg1 = null;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 3:
                    try {
                        if (arg1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        iA0 = ((api.java.lang.Integer) arg1).intValue();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    iA0 = iA0 - i1;
                    block = 9; continue;
                case 8:
                    iA0 = -1;
                case 9:
                    return iA0;
            }
        }
    }

    /** d(Lt6/a;)Ljava/lang/StackTraceElement; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.t6.DebugMetadata$g.b(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    i1 = 1;
                    i2 = ((api.t6.DebugMetadata$f) o0).getVersion();
                    api.t6.DebugMetadata$g.a(i1, i2);
                    i1 = api.t6.DebugMetadata$g.c(arg1);
                    if (i1 >= 0) { block = 4; continue; }
                case 3:
                    i1 = -1;
                    block = 5; continue;
                case 4:
                    o2 = ((api.t6.DebugMetadata$f) o0).getLineNumbers();
                    i1 = ((int[]) o2)[i1];
                case 5:
                    o2 = api.t6.DebugMetadata$i.a;
                    arg1 = ((api.t6.DebugMetadata$i) o2).b(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.t6.DebugMetadata$f) o0).getClassName();
                    block = 8; continue;
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    iA0 = 47;
                    ((api.java.lang.StringBuilder) o2).append$2(iA0);
                    arg1 = ((api.t6.DebugMetadata$f) o0).getClassName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 8:
                    o2 = api.java.lang.StackTraceElement.$allocate();
                    o3 = ((api.t6.DebugMetadata$f) o0).getMethodName();
                    o0 = ((api.t6.DebugMetadata$f) o0).getSourceFile();
                    ((api.java.lang.StackTraceElement) o2).$init(arg1, o3, o0, i1);
                    return o2;
            }
        }
    }
}
