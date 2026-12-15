package lowered.E5;

/** DefaultIconProvider.android.kt (E5.a) */
public final class DefaultIconProvider {
    /** LE5/a$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Landroid/content/Context; */
    public Object context;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E5.DefaultIconProvider$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E5.DefaultIconProvider$a) o0).$init(o1);
        api.E5.DefaultIconProvider.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.E5.DefaultIconProvider.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.E5.DefaultIconProvider.c = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object context) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E5.DefaultIconProvider) self).context = context;
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.E5.DefaultIconProvider) self).b(arg1);
        return arg1;
    }

    /** b(Ljava/lang/String;)LE5/b; */
    public static Object b(Object self, Object name) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                case 1:
                    try {
                        o0 = ((api.E5.DefaultIconProvider) self).context;
                        o0 = ((api.android.content.Context) o0).getPackageManager();
                        name = ((api.android.content.pm.PackageManager) o0).getApplicationIcon(name);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = api.E5.DefaultIconProvider.c;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Icon not found for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(name);
                    name = ", fallback to default";
                    ((api.java.lang.StringBuilder) o1).append(name);
                    name = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(name);
                    name = ((api.E5.DefaultIconProvider) self).context;
                    i0 = 0x1080093;
                    name = api.y3.DrawableExtensions.c(name, i0);
                    if (name != null) { block = 5; continue; }
                case 4:
                    name = ((api.E5.DefaultIconProvider) self).context;
                    i0 = api.i3.e.a;
                    name = api.androidx.core.content.ContextCompat.getDrawable(name, i0);
                case 5:
                    if (name == null) { block = 7; continue; }
                case 6:
                    o0 = api.E5.Icon.$allocate();
                    ((api.E5.Icon) o0).$init(name);
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    return o0;
            }
        }
    }
}
