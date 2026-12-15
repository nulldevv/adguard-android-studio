package lowered.w0;

/** Adaptation_N94.kt (w0.a) */
public final class Adaptation_N94 {
    /** Lw0/a$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.w0.Adaptation_N94$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.w0.Adaptation_N94$a) o0).$init(o1);
        api.w0.Adaptation_N94.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.w0.Adaptation_N94.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.w0.Adaptation_N94.e = o0;
        return;
    }

    /** <init>(Lq3/g;)V */
    public static void initialize(Object self, Object adapterFactory) throws Throwable {
        Object o0 = null;
        o0 = "adapterFactory";
        api.kotlin.jvm.internal.Intrinsics.f(adapterFactory, o0);
        ((api.q3.Adaptation) self).$init(adapterFactory);
        return;
    }

    /** a()Lq3/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.w0.Adaptation_N94.e;
                    o1 = "Applying adaptation N94: cleanup legacy hprof dump directory";
                    ((api.F2.Logger) o0).info(o1);
                    o1 = ((api.q3.Adaptation) self).getAdapterFactory();
                    o1 = ((api.q3.AdapterFactory) o1).d();
                    o2 = ((api.o3.FileSystemAdapter) o1).q();
                    o3 = "dump";
                    o2 = ((api.o3.Url) o2).b(o3);
                    i3 = ((api.o3.FileSystemAdapter) o1).r(o2);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    o1 = "Legacy dump directory does not exist, nothing to clean up";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.q3.AdaptationResult$a.a;
                    return o0;
                case 2:
                    try {
                        ((api.o3.FileSystemAdapter) o1).m(o2);
                        o1 = ((api.o3.Url) o2).a();
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Successfully removed legacy dump directory: ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o0).info(o1);
                        o0 = api.q3.AdaptationResult$a.a;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.w0.Adaptation_N94.e;
                    o2 = "Failed to remove legacy dump directory";
                    ((api.F2.Logger) o1).warn(o2, o0);
                    o1 = api.q3.AdaptationResult$c.$allocate();
                    o0 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to remove legacy dump directory: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.q3.AdaptationResult$c) o1).$init(o0);
                    o0 = o1;
                case 5:
                    return o0;
            }
        }
    }
}
