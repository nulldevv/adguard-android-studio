package lowered.A5;

/** HindiNumberDegreeConverter.kt (A5.b) */
public final class HindiNumberDegreeConverter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        i0 = 6;
        o0 = new api.A5.NumberDegreeSchema[i0];
        o1 = api.A5.NumberDegreeSchema$l.b;
        i2 = 0;
        o2 = null;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.NumberDegreeSchema$k.b;
        i2 = 1;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.NumberDegreeSchema$e.b;
        i2 = 2;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.NumberDegreeSchema$i.b;
        i2 = 3;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.NumberDegreeSchema$h.b;
        i2 = 4;
        ((Object[]) o0)[i2] = o1;
        o1 = api.A5.NumberDegreeSchema$b.b;
        i2 = 5;
        ((Object[]) o0)[i2] = o1;
        o0 = api.f7.q.p(o0);
        o1 = api.A5.NumberDegreeUnit.Units;
        ((api.A5.HindiNumberDegreeConverter) self).$init(o0, o1);
        return;
    }

    /** <init>(Ljava/util/List;LA5/e;)V */
    public static void initialize$2(Object self, Object convertSchemas, Object defaultDataUnit) throws Throwable {
        Object o0 = null;
        o0 = "convertSchemas";
        api.kotlin.jvm.internal.Intrinsics.g(convertSchemas, o0);
        o0 = "defaultDataUnit";
        api.kotlin.jvm.internal.Intrinsics.g(defaultDataUnit, o0);
        ((api.y5.DataConverter) self).$init(convertSchemas, defaultDataUnit);
        return;
    }
}
