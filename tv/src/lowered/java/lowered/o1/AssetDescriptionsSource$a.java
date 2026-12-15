package lowered.o1;

/** AssetDescriptionsSource.kt (o1.a$a) */
public final class AssetDescriptionsSource$a {
    /** Lo1/a; */
    public Object e;

    /** <init>(Lo1/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o1.AssetDescriptionsSource$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.AssetDescriptionsSource$a) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = api.k1.CompaniesDescriptionsJson.i;
                    o2 = ((api.o1.AssetDescriptionsSource$a) self).e;
                    o2 = api.o1.AssetDescriptionsSource.a(o2);
                    o3 = "/preset/companies.json";
                    o0 = ((api.t4.AssetsProvider) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.a3.JsonSerializer) o2).a(o0, o1);
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.k1.CompaniesDescriptionsJson.class);
                    if (o0 == null) { block = 12; continue; }
                case 4:
                    o0 = ((api.k1.CompaniesDescriptionsJson) o0).a();
                    if (o0 == null) { block = 12; continue; }
                case 5:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.k1.CompaniesDescriptionsJson$b.class);
                    o2 = ((api.k1.CompaniesDescriptionsJson$b) o2).a();
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 6; continue;
                case 8:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getValue();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 <= 0) { block = 9; continue; }
                case 11:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.AbstractMap) o0).put(o3, o2);
                    block = 9; continue;
                case 12:
                    o0 = api.n6.L.h();
                case 13:
                    return o0;
            }
        }
    }
}
