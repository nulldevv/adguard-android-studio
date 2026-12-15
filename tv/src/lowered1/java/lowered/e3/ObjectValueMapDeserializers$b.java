package lowered.e3;

/** ObjectValueMapDeserializers.kt (e3.b) */
public final class ObjectValueMapDeserializers$b {
    /** LB6/a; */
    public Object valueDeserializerFactory;

    /** <init>(LB6/a;)V */
    public static void initialize(Object self, Object valueDeserializerFactory) throws Throwable {
        Object o0 = null;
        o0 = "valueDeserializerFactory";
        api.kotlin.jvm.internal.Intrinsics.f(valueDeserializerFactory, o0);
        ((api.java.lang.Object) self).$init();
        ((api.e3.ObjectValueMapDeserializers$b) self).valueDeserializerFactory = valueDeserializerFactory;
        return;
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.e3.ObjectValueMapDeserializers$b) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Ljava/util/Map; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = ((api.f3.DeserializedJsonView) view).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    view = api.n6.L.h();
                    return view;
                case 2:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.e3.ObjectValueMapDeserializers$b) self).valueDeserializerFactory;
                    o3 = ((api.B6.Functions$a) o3).invoke();
                    o3 = bridge.Runtime.cast(o3, api.a3.JsonDeserializable.class);
                    o3 = ((api.f3.DeserializedJsonView) view).p(o2, o3);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    ((api.java.util.Map) o1).put(o2, o3);
                    block = 3; continue;
                case 7:
                    return o1;
            }
        }
    }
}
