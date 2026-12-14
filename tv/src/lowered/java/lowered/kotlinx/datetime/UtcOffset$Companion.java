package lowered.kotlinx.datetime;

/** kotlinx.datetime.UtcOffset$Companion */
public final class UtcOffset$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.UtcOffset$Companion) self).$init();
        return;
    }

    /** parse$default(Lkotlinx/datetime/UtcOffset$Companion;Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;ILjava/lang/Object;)Lkotlinx/datetime/UtcOffset; */
    public static Object parse$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.kotlinx.datetime.UtcOffsetKt.getIsoUtcOffsetFormat();
                case 2:
                    arg1 = ((api.kotlinx.datetime.UtcOffset$Companion) arg1).parse(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** Format(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/DateTimeFormat; */
    public static Object Format(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = api.kotlinx.datetime.format.UtcOffsetFormat.Companion;
        arg1 = ((api.kotlinx.datetime.format.UtcOffsetFormat$Companion) o0).build(arg1);
        return arg1;
    }

    /** getZERO()Lkotlinx/datetime/UtcOffset; */
    public static Object getZERO(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.UtcOffset.access$getZERO$cp();
        return o0;
    }

    /** parse(Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;)Lkotlinx/datetime/UtcOffset; */
    public static Object parse(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "format";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.kotlinx.datetime.UtcOffset$Formats.INSTANCE;
                    o1 = ((api.kotlinx.datetime.UtcOffset$Formats) o0).getISO();
                    if (arg2 != o1) { block = 2; continue; }
                case 1:
                    arg2 = api.kotlinx.datetime.UtcOffsetJvmKt.access$getIsoFormat();
                    o0 = "access$getIsoFormat(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    arg1 = api.kotlinx.datetime.UtcOffsetJvmKt.access$parseWithFormat(arg1, arg2);
                    block = 7; continue;
                case 2:
                    o1 = ((api.kotlinx.datetime.UtcOffset$Formats) o0).getISO_BASIC();
                    if (arg2 != o1) { block = 4; continue; }
                case 3:
                    arg2 = api.kotlinx.datetime.UtcOffsetJvmKt.access$getIsoBasicFormat();
                    o0 = "access$getIsoBasicFormat(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    arg1 = api.kotlinx.datetime.UtcOffsetJvmKt.access$parseWithFormat(arg1, arg2);
                    block = 7; continue;
                case 4:
                    o0 = ((api.kotlinx.datetime.UtcOffset$Formats) o0).getFOUR_DIGITS();
                    if (arg2 != o0) { block = 6; continue; }
                case 5:
                    arg2 = api.kotlinx.datetime.UtcOffsetJvmKt.access$getFourDigitsFormat();
                    o0 = "access$getFourDigitsFormat(...)";
                    api.kotlin.jvm.internal.p.e(arg2, o0);
                    arg1 = api.kotlinx.datetime.UtcOffsetJvmKt.access$parseWithFormat(arg1, arg2);
                    block = 7; continue;
                case 6:
                    arg1 = ((api.kotlinx.datetime.format.DateTimeFormat) arg2).parse(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.UtcOffset.class);
                case 7:
                    return arg1;
            }
        }
    }

    /** parse(Ljava/lang/String;)Lkotlinx/datetime/UtcOffset; */
    public static Object parse$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "offsetString";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 2;
        arg1 = api.kotlinx.datetime.UtcOffset$Companion.parse$default(self, arg1, o0, i1, o0);
        return arg1;
    }

    /** serializer()Lkotlinx/serialization/KSerializer; */
    public static Object serializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.serializers.UtcOffsetSerializer.INSTANCE;
        o0 = bridge.Runtime.cast(o0, api.kotlinx.serialization.KSerializer.class);
        return o0;
    }
}
