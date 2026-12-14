package lowered.kotlinx.datetime.format;

/** kotlinx.datetime.format.TimeZoneIdDirective */
public final class TimeZoneIdDirective {
    /** Ljava/util/Set; */
    public Object knownZones;

    /** <init>(Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "knownZones";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.kotlinx.datetime.format.DateTimeComponentsKt.getTimeZoneField();
        ((api.kotlinx.datetime.internal.format.StringFieldFormatDirective) self).$init(o0, arg1);
        ((api.kotlinx.datetime.format.TimeZoneIdDirective) self).knownZones = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.TimeZoneIdDirective ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.TimeZoneIdDirective.class);
                    arg1 = ((api.kotlinx.datetime.format.TimeZoneIdDirective) arg1).knownZones;
                    o0 = ((api.kotlinx.datetime.format.TimeZoneIdDirective) self).knownZones;
                    iA1 = api.kotlin.jvm.internal.p.a(arg1, o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** getBuilderRepresentation()Ljava/lang/String; */
    public static Object getBuilderRepresentation(Object self) throws Throwable {
        Object o0 = null;
        o0 = "timeZoneId()";
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.format.TimeZoneIdDirective) self).knownZones;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }
}
