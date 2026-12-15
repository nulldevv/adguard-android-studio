package lowered.y6;

/** Exceptions.kt (y6.a) */
public final class Exceptions$a {

    /** <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;)V */
    public static void initialize(Object self, Object file, Object other, Object reason) throws Throwable {
        Object o0 = null;
        o0 = "file";
        api.kotlin.jvm.internal.Intrinsics.f(file, o0);
        ((api.y6.Exceptions$f) self).$init(file, other, reason);
        return;
    }

    /** <init>(Ljava/io/File;Ljava/io/File;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.y6.Exceptions$a) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
