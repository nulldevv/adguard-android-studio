package lowered.b4;

/** ObjectValueMapDeserializers.kt (b4.a) */
public final class ObjectValueMapDeserializers$a {
    /** Lt7/a; */
    public Object valueDeserializerFactory;

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object valueDeserializerFactory) throws Throwable {
        Object o0 = null;
        o0 = "valueDeserializerFactory";
        api.kotlin.jvm.internal.Intrinsics.g(valueDeserializerFactory, o0);
        ((api.java.lang.Object) self).$init();
        ((api.b4.ObjectValueMapDeserializers$a) self).valueDeserializerFactory = valueDeserializerFactory;
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.b4.ObjectValueMapDeserializers$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Ljava/util/Map; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.c4.DeserializedJsonView) view).i();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    view = api.f7.L.h();
                    return view;
                case 2:
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.LinkedHashMap) o1).$init(i2);
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.N8.o.m(o2);
                    if (o3 == null) { block = 3; continue; }
                case 5:
                    o4 = ((api.b4.ObjectValueMapDeserializers$a) self).valueDeserializerFactory;
                    o4 = ((api.t7.Functions$a) o4).invoke();
                    o4 = bridge.Runtime.cast(o4, api.X3.JsonDeserializable.class);
                    o2 = ((api.c4.DeserializedJsonView) view).q(o2, o4);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 3; continue;
                case 7:
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 3; continue;
                case 8:
                    return o1;
            }
        }
    }
}
