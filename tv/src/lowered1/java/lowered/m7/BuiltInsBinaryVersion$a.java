package lowered.m7;

/** BuiltInsBinaryVersion.kt (m7.a$a) */
public final class BuiltInsBinaryVersion$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.m7.BuiltInsBinaryVersion$a) self).$init();
        return;
    }

    /** a(Ljava/io/InputStream;)Lm7/a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "stream";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.io.DataInputStream.$allocate();
                    ((api.java.io.DataInputStream) o0).$init(arg1);
                    arg1 = api.H6.PrimitiveRanges$h.$allocate();
                    i1 = 1;
                    i2 = ((api.java.io.DataInputStream) o0).readInt();
                    ((api.H6.PrimitiveRanges$h) arg1).$init(i1, i2);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.n6.PrimitiveIterators$I.class);
                    ((api.n6.PrimitiveIterators$I) o2).nextInt();
                    i2 = ((api.java.io.DataInputStream) o0).readInt();
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    arg1 = api.n6.q.Y0(o1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    arg1 = api.java.util.Arrays.copyOf$4(arg1, i0);
                    o0 = api.m7.BuiltInsBinaryVersion.$allocate();
                    ((api.m7.BuiltInsBinaryVersion) o0).$init(arg1);
                    return o0;
            }
        }
    }
}
