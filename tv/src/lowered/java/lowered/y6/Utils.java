package lowered.y6;

/** Utils.kt (y6.m) */
public final class Utils {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.y6.FileTreeWalk$l) self).$init();
        return;
    }

    /** l(Ljava/io/File;)Z */
    public static int l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.y6.FileTreeWalk$l.k(arg1);
                    arg1 = ((api.U7.Sequence) arg1).iterator();
                    i0 = 1;
                case 1:
                    i1 = i0;
                case 2:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.io.File.class);
                    i3 = ((api.java.io.File) o2).delete();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.io.File) o2).exists();
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 1; continue;
                case 7:
                    i1 = 0;
                    o1 = null;
                    block = 2; continue;
                case 8:
                    return i1;
            }
        }
    }

    /** m(Ljava/io/File;)Ljava/lang/String; */
    public static Object getExtension(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.java.io.File) arg1).getName();
        o0 = "getName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        i0 = 46;
        o1 = "";
        arg1 = api.V7.o.R0(arg1, i0, o1);
        return arg1;
    }

    /** n(Ljava/io/File;)Ljava/lang/String; */
    public static Object getNameWithoutExtension(Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.java.io.File) arg1).getName();
        o0 = "getName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        o2 = ".";
        arg1 = api.V7.o.a1(arg1, o2, o0, i1, o0);
        return arg1;
    }
}
