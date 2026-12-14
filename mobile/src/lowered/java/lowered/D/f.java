package lowered.D;

/** D.f */
public final class f {
    /** LD/f; */
    public static Object a;
    /** Ljava/util/List; */
    public static Object b;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.D.f.$allocate();
        ((api.D.f) o0).$init();
        api.D.f.a = o0;
        i0 = 1;
        o0 = api.java.lang.Integer.valueOf(i0);
        o0 = api.f7.q.e(o0);
        api.D.f.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroid/content/Context;)Ljava/util/Set; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = api.androidx.core.app.LocaleManagerCompat.getSystemLocales(arg1);
                    o0 = "getSystemLocales(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    i0 = ((api.androidx.core.os.LocaleListCompat) arg1).size();
                    i1 = 0;
                    o1 = null;
                    o0 = api.z7.l.q(i1, i0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 2:
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.f7.I.class);
                    i2 = ((api.f7.I) o2).nextInt();
                    o2 = ((api.androidx.core.os.LocaleListCompat) arg1).get(i2);
                    i3 = 0;
                    o3 = null;
                    if (o2 == null) { block = 6; continue; }
                case 3:
                    o2 = ((api.java.util.Locale) o2).getLanguage();
                    if (o2 == null) { block = 6; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.d(o2);
                    i4 = ((api.java.lang.CharSequence) o2).length();
                    if (i4 <= 0) { block = 6; continue; }
                case 5:
                    o3 = o2;
                case 6:
                    if (o3 == null) { block = 1; continue; }
                case 7:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 8:
                    arg1 = api.f7.q.d1(o1);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = api.java.util.Locale.getDefault();
                    arg1 = ((api.java.util.Locale) arg1).getLanguage();
                    arg1 = api.f7.V.c(arg1);
                case 10:
                    return arg1;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.D.f.b;
        return o0;
    }
}
