package lowered.o1;

/** AssetDescriptionsSource.kt (o1.a$b) */
public final class AssetDescriptionsSource$b {
    /** Lo1/a; */
    public Object e;

    /** <init>(Lo1/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.o1.AssetDescriptionsSource$b) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.AssetDescriptionsSource$b) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t4.AssetsProvider.a;
                    o1 = api.e3.ObjectValueMapDeserializers$b.$allocate();
                    o2 = api.o1.AssetDescriptionsSource$b$a.e;
                    ((api.e3.ObjectValueMapDeserializers$b) o1).$init(o2);
                    o2 = ((api.o1.AssetDescriptionsSource$b) self).e;
                    o2 = api.o1.AssetDescriptionsSource.a(o2);
                    o3 = "/preset/companies_i18n.json";
                    o0 = ((api.t4.AssetsProvider) o0).d(o3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.a3.JsonSerializer) o2).a(o0, o1);
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    if (o0 == null) { block = 14; continue; }
                case 4:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.Map) o0).size();
                    i2 = api.n6.L.d(i2);
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 15; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map.class);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init();
                    o2 = ((api.java.util.Map) o2).entrySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 7:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getValue();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    i6 = ((api.java.lang.CharSequence) o6).length();
                    if (i6 <= 0) { block = 7; continue; }
                case 9:
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.AbstractMap) o4).put(o6, o5);
                    block = 7; continue;
                case 10:
                    o2 = api.java.util.LinkedHashMap.$allocate();
                    i5 = ((api.java.util.Map) o4).size();
                    i5 = api.n6.L.d(i5);
                    ((api.java.util.LinkedHashMap) o2).$init(i5);
                    o4 = ((api.java.util.Map) o4).entrySet();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 11:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o7 = api.java.util.Locale.ROOT;
                    o6 = ((api.java.lang.String) o6).toLowerCase(o7);
                    o7 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o7);
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((api.java.util.Map) o2).put(o6, o5);
                    block = 11; continue;
                case 13:
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 5; continue;
                case 14:
                    o1 = api.n6.L.h();
                case 15:
                    return o1;
            }
        }
    }
}
