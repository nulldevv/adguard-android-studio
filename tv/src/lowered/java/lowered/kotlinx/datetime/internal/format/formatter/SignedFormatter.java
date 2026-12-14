package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.SignedFormatter */
public final class SignedFormatter {
    /** Lkotlin/jvm/functions/Function1; */
    public Object allSubFormatsNegative;
    public boolean alwaysOutputSign;
    /** Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public Object formatter;

    /** <init>(Lkotlinx/datetime/internal/format/formatter/FormatterStructure;Lkotlin/jvm/functions/Function1;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = "formatter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "allSubFormatsNegative";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).formatter = arg1;
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).allSubFormatsNegative = arg2;
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).alwaysOutputSign = arg3;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    i0 = 45;
                    if (arg3 != 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).allSubFormatsNegative;
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(arg1);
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
                    ((api.java.lang.Appendable) arg2).append(i2);
                case 8:
                    o2 = ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) self).formatter;
                    if (arg3 != 0) { block = 14; continue; }
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 13; continue;
                case 11:
                    arg3 = ((api.java.lang.Character) o1).charValue();
                    if (arg3 != i0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    arg3 = 0;
                    oA3 = null;
                    block = 15; continue;
                case 14:
                    arg3 = 1;
                case 15:
                    ((api.kotlinx.datetime.internal.format.formatter.FormatterStructure) o2).format(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
