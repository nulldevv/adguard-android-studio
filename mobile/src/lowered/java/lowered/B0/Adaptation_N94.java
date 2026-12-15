package lowered.B0;

/** Adaptation_N94.kt (B0.a) */
public final class Adaptation_N94 {
    /** LB0/a$a; */
    public static Object d;
    /** LC3/n; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.B0.Adaptation_N94$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.B0.Adaptation_N94$a) o0).$init(o1);
        api.B0.Adaptation_N94.d = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.B0.Adaptation_N94.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.B0.Adaptation_N94.e = o0;
        return;
    }

    /** <init>(Ln4/g;)V */
    public static void initialize(Object self, Object adapterFactory) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.g(adapterFactory, o0);
        ((api.n4.Adaptation) self).$init(adapterFactory);
        return;
    }

    /** a()Ln4/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.B0.Adaptation_N94.e;
                    o1 = "Applying adaptation N94: cleanup legacy hprof dump directory";
                    ((api.C3.Logger) o0).info(o1);
                    o1 = ((api.n4.Adaptation) self).getAdapterFactory();
                    o1 = ((api.n4.AdapterFactory) o1).d();
                    o2 = ((api.l4.FileSystemAdapter) o1).s();
                    o3 = "dump";
                    o2 = ((api.l4.Url) o2).b(o3);
                    i3 = ((api.l4.FileSystemAdapter) o1).o(o2);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o1 = "Legacy dump directory does not exist, nothing to clean up";
                    ((api.C3.Logger) o0).info(o1);
                    o0 = api.n4.AdaptationResult$a.a;
                    return o0;
                case 2:
                    try {
                        ((api.l4.FileSystemAdapter) o1).m(o2);
                        o1 = ((api.l4.Url) o2).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Successfully removed legacy dump directory: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.C3.Logger) o0).info(o1);
                        o0 = api.n4.AdaptationResult$a.a;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.B0.Adaptation_N94.e;
                    o2 = "Failed to remove legacy dump directory";
                    ((api.C3.Logger) o1).warn(o2, o0);
                    o1 = api.n4.AdaptationResult$c.$allocate();
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to remove legacy dump directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.n4.AdaptationResult$c) o1).$init(o0);
                    o0 = o1;
                case 5:
                    return o0;
            }
        }
    }
}
