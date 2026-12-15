package lowered.v4;

/** InformationQuantityConverter.kt (v4.a) */
public final class InformationQuantityConverter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 7;
        o0 = new api.v4.InformationQuantitySchema[i0];
        o1 = api.v4.InformationQuantitySchema$g.b;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.InformationQuantitySchema$c.b;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.InformationQuantitySchema$d.b;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.InformationQuantitySchema$b.b;
        i2 = 3;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.InformationQuantitySchema$f.b;
        i2 = 4;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.InformationQuantitySchema$e.b;
        i2 = 5;
        ((Object[]) o0)[i2] = o1;
        o1 = api.v4.InformationQuantitySchema$a.b;
        i2 = 6;
        ((Object[]) o0)[i2] = o1;
        o0 = api.n6.q.p(o0);
        o1 = api.v4.InformationQuantityUnit.Bytes;
        ((api.v4.InformationQuantityConverter) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/util/List;Lv4/c;)V */
    public static void initialize$2(Object self, Object convertSchemas, Object defaultDataUnit) throws Throwable {
        Object o0 = null;
        o0 = "convertSchemas";
        api.kotlin.jvm.internal.Intrinsics.f(convertSchemas, o0);
        o0 = "defaultDataUnit";
        api.kotlin.jvm.internal.Intrinsics.f(defaultDataUnit, o0);
        ((api.u4.DataConverter) self).$init(convertSchemas, defaultDataUnit);
        return;
    }
}
