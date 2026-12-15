package lowered.E1;

/** DnsServersSettingsStorageImpl.kt (E1.k$e) */
public final class DnsServersSettingsStorageImpl$e {
    /** LE1/k; */
    public Object e;

    /** <init>(LE1/k;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.E1.DnsServersSettingsStorageImpl$e) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/util/Map;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "baseMap";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    i1 = ((api.java.util.Map) arg1).size();
                    i1 = api.f7.L.d(i1);
                    ((api.java.util.LinkedHashMap) o0).$init(i1);
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.I3.DnsServerType.class);
                    o1 = ((api.java.lang.Enum) o1).name();
                    ((api.java.util.Map) o0).put(o2, o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.E1.DnsServersSettingsStorageImpl$e) self).e;
                    arg1 = api.E1.DnsServersSettingsStorageImpl.b(arg1);
                    o1 = api.b4.PrimitiveValueMapSerializer.$allocate();
                    ((api.b4.PrimitiveValueMapSerializer) o1).$init(o0);
                    arg1 = ((api.X3.JsonSerializer) arg1).c(o1);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map.class);
        arg1 = ((api.E1.DnsServersSettingsStorageImpl$e) self).a(arg1);
        return arg1;
    }
}
