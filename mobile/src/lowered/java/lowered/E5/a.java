package lowered.E5;

/** E5.a */
public final class a {
    /** LE5/a$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Landroid/content/Context; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.E5.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.E5.a$a) o0).$init(o1);
        api.E5.a.b = o0;
        o0 = api.C3.q.a;
        o1 = api.E5.a.class;
        o1 = api.kotlin.jvm.internal.H.b(o1);
        o0 = ((api.C3.q) o0).b(o1);
        api.E5.a.c = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E5.a) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.E5.a) self).b(arg1);
        return arg1;
    }

    /** b(Ljava/lang/String;)LE5/b; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.E5.a) self).a;
                        o0 = ((api.android.content.Context) o0).getPackageManager();
                        arg1 = ((api.android.content.pm.PackageManager) o0).getApplicationIcon(arg1);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = api.E5.a.c;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Icon not found for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ", fallback to default";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.n) o0).debug(arg1);
                    arg1 = ((api.E5.a) self).a;
                    i0 = 0x1080093;
                    arg1 = api.y3.g.c(arg1, i0);
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.E5.a) self).a;
                    i0 = api.i3.e.a;
                    arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, i0);
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    o0 = api.E5.b.$allocate();
                    ((api.E5.b) o0).$init(arg1);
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
