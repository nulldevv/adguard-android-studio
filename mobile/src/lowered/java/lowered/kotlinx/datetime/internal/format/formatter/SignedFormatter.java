package lowered.kotlinx.datetime.internal.format.formatter;

/** Formatter.kt (kotlinx.datetime.internal.format.formatter.SignedFormatter) */
public final class SignedFormatter {
    /** Lkotlin/jvm/functions/Function1; */
    public Object allSubFormatsNegative;
    public boolean alwaysOutputSign;
    /** Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public Object formatter;

    /** <init>(Lkotlinx/datetime/internal/format/formatter/FormatterStructure;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object formatter, Object allSubFormatsNegative, int alwaysOutputSign) throws Throwable {
        Object o0 = null;
        o0 = "formatter";
        api.kotlin.jvm.internal.Intrinsics.g(formatter, o0);
        o0 = "allSubFormatsNegative";
        api.kotlin.jvm.internal.Intrinsics.g(allSubFormatsNegative, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).formatter = formatter;
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).allSubFormatsNegative = allSubFormatsNegative;
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).alwaysOutputSign = alwaysOutputSign;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.g(builder, o0);
                    i0 = 45;
                    if (minusNotRequired != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).allSubFormatsNegative;
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(obj);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Boolean.class);
                    i1 = ((api.java.lang.Boolean) o1).booleanValue();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = api.java.lang.Character.valueOf(i0);
                    block = 6; continue;
                case 3:
                    i1 = ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).alwaysOutputSign;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    i1 = 43;
                    o1 = api.java.lang.Character.valueOf(i1);
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Character) o1).charValue();
                    ((api.java.lang.Appendable) builder).append(i2);
                case 8:
                    o2 = ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).formatter;
                    if (minusNotRequired != 0) { block = 14; continue; }
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    minusNotRequired = ((api.java.lang.Character) o1).charValue();
                    if (minusNotRequired != i0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    minusNotRequired = 0;
                    oA3 = null;
                    block = 15; continue;
                case 14:
                    minusNotRequired = 1;
                case 15:
                    ((api.kotlinx.datetime.internal.format.formatter.FormatterStructure) o2).format(obj, builder, minusNotRequired);
                    return;
            }
        }
    }
}
