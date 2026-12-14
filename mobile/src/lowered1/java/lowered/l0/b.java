package lowered.l0;

/** l0.b */
public final class b {

    /** a(Lr4/m;LC3/n;Landroid/net/Uri;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "log";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                case 1:
                    try {
                        o0 = api.kotlin.jvm.internal.G.$allocate();
                        ((api.kotlin.jvm.internal.G) o0).$init();
                        arg3 = api.l0.b.b(arg3);
                        o1 = api.l0.b$a.$allocate();
                        ((api.l0.b$a) o1).$init(o0, arg4);
                        ((api.r4.m) arg1).d(arg3, o1);
                        arg1 = ((api.kotlin.jvm.internal.G) o0).e;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    arg3 = "Error while reading zip until not null";
                    ((api.C3.n) arg2).error(arg3, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Landroid/net/Uri;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.net.Uri) arg1).getScheme();
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o0).$hashCode();
                    i2 = 0x2ff57c;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o1 = "file";
                    i0 = ((api.java.lang.String) o0).$equals(o1);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = ((api.android.net.Uri) arg1).getPath();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.android.net.Uri) arg1).$toString();
                case 6:
                    api.kotlin.jvm.internal.p.d(o0);
                    block = 8; continue;
                case 7:
                    o0 = ((api.android.net.Uri) arg1).$toString();
                    arg1 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(o0, arg1);
                case 8:
                    return o0;
            }
        }
    }
}
