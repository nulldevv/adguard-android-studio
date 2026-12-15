package lowered.kotlinx.datetime.internal.format.formatter;

/** Formatter.kt (kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) */
public final class SpacePaddedFormatter {
    /** Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public Object formatter;
    public int padding;

    /** <init>(Lkotlinx/datetime/internal/format/formatter/FormatterStructure;I)V */
    public static void initialize(Object self, Object formatter, int padding) throws Throwable {
        Object o0 = null;
        o0 = "formatter";
        api.kotlin.jvm.internal.Intrinsics.f(formatter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).formatter = formatter;
        ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).padding = padding;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object obj, Object builder, int minusNotRequired) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.Intrinsics.f(builder, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).formatter;
                    ((api.kotlinx.datetime.internal.format.formatter.FormatterStructure) o1).format(obj, o0, minusNotRequired);
                    obj = ((api.java.lang.StringBuilder) o0).$toString();
                    oA3 = "let(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(obj, oA3);
                    minusNotRequired = ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).padding;
                    i0 = ((api.java.lang.String) obj).length();
                    minusNotRequired = minusNotRequired - i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= minusNotRequired) { block = 3; continue; }
                case 2:
                    i1 = 32;
                    ((api.java.lang.Appendable) builder).append(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.lang.Appendable) builder).append(obj);
                    return;
            }
        }
    }
}
