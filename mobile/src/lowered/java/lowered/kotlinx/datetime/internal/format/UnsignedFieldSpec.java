package lowered.kotlinx.datetime.internal.format;

/** kotlinx.datetime.internal.format.UnsignedFieldSpec */
public final class UnsignedFieldSpec {
    /** Lkotlinx/datetime/internal/format/Accessor; */
    public Object accessor;
    /** Ljava/lang/Integer; */
    public Object defaultValue;
    public int maxDigits;
    public int maxValue;
    public int minValue;
    public String name;
    /** Lkotlinx/datetime/internal/format/FieldSign; */
    public Object sign;

    /** <init>(Lkotlinx/datetime/internal/format/Accessor;IILjava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/FieldSign;)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "accessor";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "name";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    ((api.kotlinx.datetime.internal.format.AbstractFieldSpec) self).$init();
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).accessor = arg1;
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).minValue = arg2;
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).maxValue = arg3;
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).name = arg4;
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).defaultValue = arg5;
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).sign = arg6;
                    iA1 = 10;
                    if (arg3 >= iA1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 6; continue;
                case 2:
                    iA1 = 100;
                    if (arg3 >= iA1) { block = 4; continue; }
                case 3:
                    iA1 = 2;
                    block = 6; continue;
                case 4:
                    iA1 = 1000;
                    if (arg3 >= iA1) { block = 7; continue; }
                case 5:
                    iA1 = 3;
                case 6:
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).maxDigits = iA1;
                    return;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    arg4 = "Max value ";
                    ((api.java.lang.StringBuilder) oA2).append(arg4);
                    ((api.java.lang.StringBuilder) oA2).append(arg3);
                    oA3 = " is too large";
                    ((api.java.lang.StringBuilder) oA2).append(oA3);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** <init>(Lkotlinx/datetime/internal/format/Accessor;IILjava/lang/String;Ljava/lang/Integer;Lkotlinx/datetime/internal/format/FieldSign;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, iA4 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 8;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg4 = ((api.kotlinx.datetime.internal.format.parser.AssignableField) arg1).getName();
                case 2:
                    o4 = arg4;
                    iA4 = arg7 & 16;
                    iA8 = 0;
                    arg8 = null;
                    if (iA4 == 0) { block = 4; continue; }
                case 3:
                    o5 = arg8;
                    block = 5; continue;
                case 4:
                    o5 = arg5;
                case 5:
                    iA4 = arg7 & 32;
                    if (iA4 == 0) { block = 7; continue; }
                case 6:
                    o6 = arg8;
                    block = 8; continue;
                case 7:
                    o6 = arg6;
                case 8:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg2;
                    i3 = arg3;
                    ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) o0).$init(o1, i2, i3, o4, o5, o6);
                    return;
            }
        }
    }

    /** getAccessor()Lkotlinx/datetime/internal/format/Accessor; */
    public static Object getAccessor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).accessor;
        return o0;
    }

    /** getDefaultValue()Ljava/lang/Integer; */
    public static Object getDefaultValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).defaultValue;
        return o0;
    }

    /** getDefaultValue()Ljava/lang/Object; */
    public static Object getDefaultValue$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).getDefaultValue();
        return o0;
    }

    /** getMaxDigits()I */
    public static int getMaxDigits(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).maxDigits;
        return i0;
    }

    /** getMaxValue()I */
    public static int getMaxValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).maxValue;
        return i0;
    }

    /** getMinValue()I */
    public static int getMinValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).minValue;
        return i0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).name;
        return o0;
    }

    /** getSign()Lkotlinx/datetime/internal/format/FieldSign; */
    public static Object getSign(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.UnsignedFieldSpec) self).sign;
        return o0;
    }
}
