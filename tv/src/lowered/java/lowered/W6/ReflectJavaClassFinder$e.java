package lowered.W6;

/** ReflectJavaClassFinder.kt (W6.e) */
public final class ReflectJavaClassFinder$e {

    /** a(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = api.java.lang.Class.forName(arg2, i0, arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
