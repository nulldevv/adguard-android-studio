package lowered.z4;

/** HprofDumper.kt (z4.c) */
public final class HprofDumper {
    /** Lz4/c$a; */
    public static Object d;
    /** LF2/n; */
    public static Object e;
    /** Lz4/a; */
    public Object dumpDirectoryPathProvider;
    /** Lz4/d; */
    public Object fileRotator;
    /** Lt4/g; */
    public Object dateStringProvider;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z4.HprofDumper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z4.HprofDumper$a) o0).$init(o1);
        api.z4.HprofDumper.d = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.z4.HprofDumper.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.z4.HprofDumper.e = o0;
        return;
    }

    /** <init>(Lz4/a;Lz4/d;Lt4/g;)V */
    public static void initialize(Object self, Object dumpDirectoryPathProvider, Object fileRotator, Object dateStringProvider) throws Throwable {
        Object o0 = null;
        o0 = "dumpDirectoryPathProvider";
        api.kotlin.jvm.internal.Intrinsics.f(dumpDirectoryPathProvider, o0);
        o0 = "fileRotator";
        api.kotlin.jvm.internal.Intrinsics.f(fileRotator, o0);
        o0 = "dateStringProvider";
        api.kotlin.jvm.internal.Intrinsics.f(dateStringProvider, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z4.HprofDumper) self).dumpDirectoryPathProvider = dumpDirectoryPathProvider;
        ((api.z4.HprofDumper) self).fileRotator = fileRotator;
        ((api.z4.HprofDumper) self).dateStringProvider = dateStringProvider;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Environment.getExternalStorageState();
                    o1 = "mounted";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.z4.HprofDumper.e;
                    o1 = "The external storage isn\'t available. Hprof data won\'t be dumped!";
                    ((api.F2.Logger) o0).warn(o1);
                    return;
                case 2:
                    o0 = ((api.z4.HprofDumper) self).dumpDirectoryPathProvider;
                    o0 = ((api.z4.HprofDumpDirectoryPathProvider) o0).a();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.z4.HprofDumper.e;
                    o1 = "External cache dir is not available. Hprof data won\'t be dumped!";
                    ((api.F2.Logger) o0).warn(o1);
                    return;
                case 4:
                    try {
                        o1 = ((api.z4.HprofDumper) self).fileRotator;
                        ((api.z4.HprofFileRotator) o1).a(o0);
                        o0 = ((api.o3.Url) o0).a();
                        o0 = ((api.z4.HprofDumper) self).b(o0);
                        o1 = api.z4.HprofDumper.e;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "Dumping hprof data to ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o2 = ((api.java.lang.StringBuilder) o2).$toString();
                        ((api.F2.Logger) o1).info(o2);
                        api.android.os.Debug.dumpHprofData(o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = api.z4.HprofDumper.e;
                    o2 = "Failed to dump hprof data.";
                    ((api.F2.Logger) o1).error(o2, o0);
                case 7:
                    return;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object self, Object dumpDirectorPath) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.z4.HprofDumper) self).dateStringProvider;
        o1 = "ddMM_HHmmss";
        o0 = ((api.t4.DateStringProvider) o0).a(o1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        ((api.java.lang.StringBuilder) o1).append(dumpDirectorPath);
        dumpDirectorPath = "/adguard_dump_";
        ((api.java.lang.StringBuilder) o1).append(dumpDirectorPath);
        ((api.java.lang.StringBuilder) o1).append(o0);
        dumpDirectorPath = ".hprof";
        ((api.java.lang.StringBuilder) o1).append(dumpDirectorPath);
        dumpDirectorPath = ((api.java.lang.StringBuilder) o1).$toString();
        return dumpDirectorPath;
    }
}
