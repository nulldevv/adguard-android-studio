package lowered.kotlinx.datetime.format;

/** UtcOffsetFormat.kt (kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) */
public final class UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1 {
    /** Lkotlinx/datetime/format/WhenToOutput; */
    public Object $outputSecond;
    public boolean $useSeparator;

    /** <init>(ZLkotlinx/datetime/format/WhenToOutput;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) self).$useSeparator = arg1;
        ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) self).$outputSecond = arg2;
        arg1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset.class);
        ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$outputIfNeeded";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) self).$useSeparator;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 58;
                    api.kotlinx.datetime.format.DateTimeFormatBuilderKt.$char(arg1, i0);
                case 2:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    api.kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset$DefaultImpls.offsetMinutesOfHour$default(arg1, o1, i0, o1);
                    o0 = ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) self).$outputSecond;
                    o1 = api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1$1.$allocate();
                    i2 = ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1) self).$useSeparator;
                    ((api.kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1$1) o1).$init(i2);
                    api.kotlinx.datetime.format.UtcOffsetFormatKt.outputIfNeeded(arg1, o0, o1);
                    return;
            }
        }
    }
}
