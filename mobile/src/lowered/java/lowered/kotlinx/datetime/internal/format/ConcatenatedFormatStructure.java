package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.ConcatenatedFormatStructure) */
public final class ConcatenatedFormatStructure {
    /** Ljava/util/List; */
    public Object formats;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object formats) throws Throwable {
        Object o0 = null;
        o0 = "formats";
        api.kotlin.jvm.internal.Intrinsics.g(formats, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats = formats;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure.class);
                    other = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) other).formats;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, other);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    other = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** formatter()Lkotlinx/datetime/internal/format/formatter/FormatterStructure; */
    public static Object formatter(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.NonConcatenatedFormatStructure.class);
                    o2 = ((api.kotlinx.datetime.internal.format.FormatStructure) o2).formatter();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    i0 = ((api.java.util.List) o1).size();
                    i2 = 1;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    o0 = api.f7.q.M0(o1);
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.formatter.FormatterStructure.class);
                    block = 6; continue;
                case 5:
                    o0 = api.kotlinx.datetime.internal.format.formatter.ConcatenatedFormatter.$allocate();
                    ((api.kotlinx.datetime.internal.format.formatter.ConcatenatedFormatter) o0).$init(o1);
                case 6:
                    return o0;
            }
        }
    }

    /** getFormats()Ljava/util/List; */
    public static Object getFormats(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** parser()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object parser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.NonConcatenatedFormatStructure.class);
                    o2 = ((api.kotlinx.datetime.internal.format.FormatStructure) o2).parser();
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(o1);
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ConcatenatedFormatStructure(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) self).formats;
        i9 = 62;
        i10 = 0;
        o10 = null;
        o3 = ", ";
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o1 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
