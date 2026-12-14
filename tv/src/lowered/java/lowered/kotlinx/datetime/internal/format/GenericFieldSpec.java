package lowered.kotlinx.datetime.internal.format;

/** kotlinx.datetime.internal.format.GenericFieldSpec */
public final class GenericFieldSpec {
    /** Lkotlinx/datetime/internal/format/Accessor; */
    public Object accessor;
    /** Ljava/lang/Object; */
    public Object defaultValue;
    public String name;
    /** Lkotlinx/datetime/internal/format/FieldSign; */
    public Object sign;

    /** <init>(Lkotlinx/datetime/internal/format/Accessor;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/datetime/internal/format/FieldSign;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "accessor";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "name";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.kotlinx.datetime.internal.format.AbstractFieldSpec) self).$init();
        ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).accessor = arg1;
        ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).name = arg2;
        ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).defaultValue = arg3;
        ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).sign = arg4;
        return;
    }

    /** <init>(Lkotlinx/datetime/internal/format/Accessor;Ljava/lang/String;Ljava/lang/Object;Lkotlinx/datetime/internal/format/FieldSign;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.kotlinx.datetime.internal.format.parser.AssignableField) arg1).getName();
                case 2:
                    iA6 = arg5 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = o0;
                case 6:
                    ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** getAccessor()Lkotlinx/datetime/internal/format/Accessor; */
    public static Object getAccessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).accessor;
        return o0;
    }

    /** getDefaultValue()Ljava/lang/Object; */
    public static Object getDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).defaultValue;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).name;
        return o0;
    }

    /** getSign()Lkotlinx/datetime/internal/format/FieldSign; */
    public static Object getSign(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.GenericFieldSpec) self).sign;
        return o0;
    }
}
