package lowered.n4;

/** AndroidCleanSlateExecutor.kt (n4.c) */
public final class AndroidCleanSlateExecutor {
    /** Ln4/c$a; */
    public static Object c;
    /** LC3/n; */
    public static Object d;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/util/Set; */
    public Object protectedNames;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.n4.AndroidCleanSlateExecutor$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.n4.AndroidCleanSlateExecutor$a) o0).$init(o1);
        api.n4.AndroidCleanSlateExecutor.c = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.n4.AndroidCleanSlateExecutor.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.n4.AndroidCleanSlateExecutor.d = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/util/Set;)V */
    public static void initialize(Object self, Object context, Object protectedNames) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        o0 = "protectedNames";
        api.kotlin.jvm.internal.Intrinsics.g(protectedNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.n4.AndroidCleanSlateExecutor) self).context = context;
        ((api.n4.AndroidCleanSlateExecutor) self).protectedNames = protectedNames;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/util/Set;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.f7.V.d();
                case 2:
                    ((api.n4.AndroidCleanSlateExecutor) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.AndroidCleanSlateExecutor) self).context;
                    o0 = ((api.android.content.Context) o0).getDataDir();
                    o0 = ((api.java.io.File) o0).listFiles();
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 9; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.n4.AndroidCleanSlateExecutor) self).protectedNames;
                    o5 = ((api.java.io.File) o3).getName();
                    i4 = ((api.java.util.Set) o4).contains(o5);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = api.n4.AndroidCleanSlateExecutor.d;
                    o3 = ((api.java.io.File) o3).getName();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Keeping ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).info(o3);
                    block = 8; continue;
                case 5:
                    o4 = ((api.java.io.File) o3).toPath();
                    i4 = api.java.nio.file.Files.isSymbolicLink(o4);
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o4 = api.n4.AndroidCleanSlateExecutor.d;
                    o3 = ((api.java.io.File) o3).getName();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Leaving the symlink ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = " alone";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).info(o3);
                    block = 8; continue;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    ((api.n4.AndroidCleanSlateExecutor) self).b(o3);
                case 8:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 9:
                    o0 = ((api.n4.AndroidCleanSlateExecutor) self).context;
                    o0 = ((api.android.content.Context) o0).getExternalCacheDir();
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    ((api.n4.AndroidCleanSlateExecutor) self).b(o0);
                case 11:
                    o0 = ((api.n4.AndroidCleanSlateExecutor) self).context;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.content.Context) o0).getExternalFilesDir(o1);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    ((api.n4.AndroidCleanSlateExecutor) self).b(o0);
                case 13:
                    o0 = api.n4.AndroidCleanSlateExecutor.d;
                    o1 = ((api.n4.AndroidCleanSlateExecutor) self).protectedNames;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Clean slate finished, kept: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    return;
            }
        }
    }

    /** b(Ljava/io/File;)V */
    public static void b(Object self, Object entry) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.q7.i.l(entry);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.n4.AndroidCleanSlateExecutor.d;
                    entry = ((api.java.io.File) entry).getAbsolutePath();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to remove ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(entry);
                    entry = " entirely";
                    ((api.java.lang.StringBuilder) o1).append(entry);
                    entry = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(entry);
                case 2:
                    return;
            }
        }
    }
}
