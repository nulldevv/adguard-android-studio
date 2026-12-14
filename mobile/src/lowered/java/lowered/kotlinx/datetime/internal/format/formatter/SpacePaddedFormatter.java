package lowered.kotlinx.datetime.internal.format.formatter;

/** kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter */
public final class SpacePaddedFormatter {
    /** Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public Object formatter;
    public int padding;

    /** <init>(Lkotlinx/datetime/internal/format/formatter/FormatterStructure;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "formatter";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).formatter = arg1;
        ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).padding = arg2;
        return;
    }

    /** format(Ljava/lang/Object;Ljava/lang/Appendable;Z)V */
    public static void format(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "builder";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).formatter;
                    ((api.kotlinx.datetime.internal.format.formatter.FormatterStructure) o1).format(arg1, o0, arg3);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    oA3 = "let(...)";
                    api.kotlin.jvm.internal.p.f(arg1, oA3);
                    arg3 = ((api.kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter) self).padding;
                    i0 = ((api.java.lang.String) arg1).length();
                    arg3 = arg3 - i0;
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg3) { block = 3; continue; }
                case 2:
                    i1 = 32;
                    ((api.java.lang.Appendable) arg2).append(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    ((api.java.lang.Appendable) arg2).append(arg1);
                    return;
            }
        }
    }
}
