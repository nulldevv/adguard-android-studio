package lowered.M;

/** M.d$a */
public final class d$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.M.d$a) self).$init();
        return;
    }

    /** a(Ljava/lang/String;)LM/d; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o4 = ".zip";
                    i4 = api.V7.o.w(arg1, o4, i2, i1, o3);
                    if (i4 != i0) { block = 3; continue; }
                case 2:
                    o3 = api.M.d.Zip;
                    block = 6; continue;
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    o4 = ".json";
                    iA1 = api.V7.o.w(arg1, o4, i2, i1, o3);
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    o3 = api.M.d.Json;
                case 6:
                    return o3;
            }
        }
    }

    /** b(Ljava/io/File;)LM/d; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.y6.i.m(arg1);
                    o1 = "zip";
                    i0 = api.kotlin.jvm.internal.p.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.M.d.Zip;
                    block = 5; continue;
                case 2:
                    arg1 = api.y6.i.m(arg1);
                    o0 = "json";
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.M.d.Json;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** c(Landroid/net/Uri;)LM/d; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "uri";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                case 1:
                    try {
                        arg1 = api.androidx.core.net.UriKt.toFile(arg1);
                        arg1 = ((api.M.d$a) self).b(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;)LM/d; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Application_Json";
                    i0 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.M.d.Json;
                    block = 5; continue;
                case 2:
                    o0 = "Application_Zip";
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.M.d.Zip;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }
}
