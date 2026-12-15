package lowered.z1;

/** CompaniesDataProvider.kt (z1.d$c) */
public final class CompaniesDataProvider$c {
    /** Lz1/d; */
    public Object e;

    /** <init>(Lz1/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.z1.CompaniesDataProvider$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/HashMap; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z1.CompaniesDataProvider$c) self).e;
                    o0 = ((api.z1.CompaniesDataProvider) o0).c();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.t1.Company.class);
                    o3 = ((api.t1.Company) o2).d();
                    o3 = ((api.java.lang.Iterable) o3).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 1; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    ((api.java.util.HashMap) o1).putIfAbsent(o4, o2);
                    block = 3; continue;
                case 5:
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.CompaniesDataProvider$c) self).a();
        return o0;
    }
}
