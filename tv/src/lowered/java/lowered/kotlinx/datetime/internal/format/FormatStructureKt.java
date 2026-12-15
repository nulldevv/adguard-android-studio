package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.FormatStructureKt) */
public final class FormatStructureKt {

    /** access$basicFormats(Lkotlinx/datetime/internal/format/FormatStructure;)Ljava/util/List; */
    public static Object access$basicFormats(Object arg1) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats(arg1);
        return arg1;
    }

    /** basicFormats(Lkotlinx/datetime/internal/format/FormatStructure;)Ljava/util/List; */
    public static Object basicFormats(Object format) throws Throwable {
        Object o0 = null;
        o0 = api.n6.q.c();
        api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats$lambda$2$rec(o0, format);
        format = api.n6.q.a(o0);
        return format;
    }

    /** basicFormats$lambda$2$rec(Ljava/util/List;Lkotlinx/datetime/internal/format/FormatStructure;)V */
    public static void basicFormats$lambda$2$rec(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.BasicFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.BasicFormatStructure.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.BasicFormatStructure) arg2).getDirective();
                    ((api.java.util.List) arg1).add(arg2);
                    block = 15; continue;
                case 2:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg2).getFormats();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.NonConcatenatedFormatStructure.class);
                    api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats$lambda$2$rec(arg1, o0);
                    block = 4; continue;
                case 6:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.ConstantFormatStructure ? 1 : 0);
                    if (i0 != 0) { block = 15; continue; }
                case 7:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.SignedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.SignedFormatStructure.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg2).getFormat();
                    api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats$lambda$2$rec(arg1, arg2);
                    block = 15; continue;
                case 9:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 10:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure.class);
                    o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) arg2).getMainFormat();
                    api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats$lambda$2$rec(arg1, o0);
                    arg2 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) arg2).getFormats();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.FormatStructure.class);
                    api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats$lambda$2$rec(arg1, o0);
                    block = 11; continue;
                case 13:
                    i0 = (arg2 instanceof api.kotlinx.datetime.internal.format.OptionalFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.internal.format.OptionalFormatStructure.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) arg2).getFormat();
                    api.kotlinx.datetime.internal.format.FormatStructureKt.basicFormats$lambda$2$rec(arg1, arg2);
                case 15:
                    return;
            }
        }
    }
}
