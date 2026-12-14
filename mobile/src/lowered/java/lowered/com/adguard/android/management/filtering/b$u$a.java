package lowered.com.adguard.android.management.filtering;

/** com.adguard.android.management.filtering.b$u$a */
public final class b$u$a {
    /** Lcom/adguard/android/management/filtering/b$u$a; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.b$u$a.$allocate();
        ((api.com.adguard.android.management.filtering.b$u$a) o0).$init();
        api.com.adguard.android.management.filtering.b$u$a.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.management.filtering.b$u$a) self).invoke(arg1);
        arg1 = api.e7.E.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.z1.m.class);
                    i1 = 0;
                    o1 = null;
                    ((api.z1.m) o0).e(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
