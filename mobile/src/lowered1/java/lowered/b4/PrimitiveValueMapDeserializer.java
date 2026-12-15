package lowered.b4;

/** PrimitiveValueMapDeserializer.kt (b4.d) */
public final class PrimitiveValueMapDeserializer {
    /** Lb4/d$a; */
    public static Object j;
    /** Lb4/d$b; */
    public Object keyKind;
    /** Lkotlin/jvm/functions/Function2; */
    public Object valueExtractor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.b4.PrimitiveValueMapDeserializer$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.b4.PrimitiveValueMapDeserializer$a) o0).$init(o1);
        api.b4.PrimitiveValueMapDeserializer.j = o0;
        return;
    }

    /** <init>(Lb4/d$b;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object keyKind, Object valueExtractor) throws Throwable {
        Object o0 = null;
        o0 = "keyKind";
        api.kotlin.jvm.internal.Intrinsics.g(keyKind, o0);
        o0 = "valueExtractor";
        api.kotlin.jvm.internal.Intrinsics.g(valueExtractor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.b4.PrimitiveValueMapDeserializer) self).keyKind = keyKind;
        ((api.b4.PrimitiveValueMapDeserializer) self).valueExtractor = valueExtractor;
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.b4.PrimitiveValueMapDeserializer) self).b(arg1);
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
                    if (i2 == 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.b4.PrimitiveValueMapDeserializer) self).keyKind;
                    o3 = ((api.b4.PrimitiveValueMapDeserializer$b) o3).a();
                    o3 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o2);
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    o4 = ((api.b4.PrimitiveValueMapDeserializer) self).valueExtractor;
                    o2 = ((api.kotlin.jvm.functions.Function2) o4).invoke(view, o2);
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 3; continue;
                case 8:
                    ((api.java.util.Map) o1).put(o3, o2);
                    block = 3; continue;
                case 9:
                    return o1;
            }
        }
    }
}
