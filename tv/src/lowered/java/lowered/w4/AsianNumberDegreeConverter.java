package lowered.w4;

/** AsianNumberDegreeConverter.kt (w4.a) */
public final class AsianNumberDegreeConverter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 4;
        o0 = new api.w4.NumberDegreeSchema[i0];
        o1 = api.w4.NumberDegreeSchema$l.b;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.w4.NumberDegreeSchema$j.b;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.w4.NumberDegreeSchema$d.b;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o1 = api.w4.NumberDegreeSchema$b.b;
        i2 = 3;
        ((Object[]) o0)[i2] = o1;
        o0 = api.n6.q.p(o0);
        o1 = api.w4.NumberDegreeUnit.Units;
        ((api.w4.AsianNumberDegreeConverter) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/util/List;Lw4/e;)V */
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
