package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) */
public final class AlternativesParsingFormatStructure {
    /** Ljava/util/List; */
    public Object formats;
    /** Lkotlinx/datetime/internal/format/FormatStructure; */
    public Object mainFormat;

    /** <init>(Lkotlinx/datetime/internal/format/FormatStructure;Ljava/util/List;)V */
    public static void initialize(Object self, Object mainFormat, Object formats) throws Throwable {
        Object o0 = null;
        o0 = "mainFormat";
        api.kotlin.jvm.internal.Intrinsics.g(mainFormat, o0);
        o0 = "formats";
        api.kotlin.jvm.internal.Intrinsics.g(formats, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).mainFormat = mainFormat;
        ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).formats = formats;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).mainFormat;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure.class);
                    o1 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) other).mainFormat;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).formats;
                    other = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) other).formats;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    other = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** formatter()Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public static Object formatter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).mainFormat;
        o0 = ((api.kotlinx.datetime.internal.format.FormatStructure) o0).formatter();
        return o0;
    }

    /** getFormats()Ljava/util/List; */
    public static Object getFormats(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).formats;
        return o0;
    }

    /** getMainFormat()Lkotlinx/datetime/internal/format/FormatStructure; */
    public static Object getMainFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).mainFormat;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).mainFormat;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).formats;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** parser()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object parser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.q.m();
                    o1 = api.f7.q.c();
                    o2 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).mainFormat;
                    o2 = ((api.kotlinx.datetime.internal.format.FormatStructure) o2).parser();
                    ((api.java.util.List) o1).add(o2);
                    o2 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).formats;
                    o2 = ((api.java.util.List) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.kotlinx.datetime.internal.format.FormatStructure.class);
                    o3 = ((api.kotlinx.datetime.internal.format.FormatStructure) o3).parser();
                    ((api.java.util.List) o1).add(o3);
                    block = 1; continue;
                case 3:
                    o1 = api.f7.q.a(o1);
                    o2 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "AlternativesParsing(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) self).formats;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
