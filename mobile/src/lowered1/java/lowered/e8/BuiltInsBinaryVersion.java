package lowered.e8;

/** BuiltInsBinaryVersion.kt (e8.a) */
public final class BuiltInsBinaryVersion {
    /** Le8/a$a; */
    public static Object g;
    /** Le8/a; */
    public static Object h;
    /** Le8/a; */
    public static Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.e8.BuiltInsBinaryVersion$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.e8.BuiltInsBinaryVersion$a) o0).$init(o1);
        api.e8.BuiltInsBinaryVersion.g = o0;
        o0 = api.e8.BuiltInsBinaryVersion.$allocate();
        i1 = 7;
        i2 = 1;
        i3 = 0;
        o3 = null;
        o1 = new int[] {i2, i3, i1};
        ((api.e8.BuiltInsBinaryVersion) o0).$init(o1);
        api.e8.BuiltInsBinaryVersion.h = o0;
        o0 = api.e8.BuiltInsBinaryVersion.$allocate();
        o1 = new int[i3];
        ((api.e8.BuiltInsBinaryVersion) o0).$init(o1);
        api.e8.BuiltInsBinaryVersion.i = o0;
        return;
    }

    /** <init>([I)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "numbers";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$3(arg1, i0);
        ((api.f8.BinaryVersion) self).$init(arg1);
        return;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.e8.BuiltInsBinaryVersion.h;
        i0 = ((api.f8.BinaryVersion) self).f(o0);
        return i0;
    }
}
