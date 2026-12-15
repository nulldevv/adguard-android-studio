package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.ConstantFormatStructure) */
public final class ConstantFormatStructure {
    public String string;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object string) throws Throwable {
        Object o0 = null;
        o0 = "string";
        api.kotlin.jvm.internal.Intrinsics.g(string, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string = string;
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
                    i0 = (other instanceof api.kotlinx.datetime.internal.format.ConstantFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.internal.format.ConstantFormatStructure.class);
                    other = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) other).string;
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
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure.$allocate();
        o1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
        ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) o0).$init(o1);
        return o0;
    }

    /** getString()Ljava/lang/String; */
    public static Object getString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
        i0 = ((api.java.lang.String) o0).$hashCode();
        return i0;
    }

    /** parser()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object parser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.f7.q.m();
                    block = 30; continue;
                case 2:
                    o0 = api.f7.q.c();
                    o1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.java.lang.String) o1).charAt(i2);
                    i1 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i1);
                    o3 = "";
                    o4 = "substring(...)";
                    if (i1 == 0) { block = 14; continue; }
                case 3:
                    o1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
                    i5 = ((api.java.lang.String) o1).length();
                    i6 = i2;
                case 4:
                    if (i6 >= i5) { block = 8; continue; }
                case 5:
                    i7 = ((api.java.lang.String) o1).charAt(i6);
                    i7 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i7);
                    if (i7 != 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.lang.String) o1).substring(i2, i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    block = 8; continue;
                case 7:
                    i6 = i6 + 1;
                    block = 4; continue;
                case 8:
                    o5 = api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) o5).$init(o1);
                    o1 = api.f7.q.e(o5);
                    o5 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o5).$init(o1);
                    ((api.java.util.List) o0).add(o5);
                    o1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
                    i5 = ((api.java.lang.String) o1).length();
                    i6 = i2;
                case 9:
                    if (i6 >= i5) { block = 13; continue; }
                case 10:
                    i7 = ((api.java.lang.String) o1).charAt(i6);
                    i7 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i7);
                    if (i7 != 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.lang.String) o1).substring(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    block = 15; continue;
                case 12:
                    i6 = i6 + 1;
                    block = 9; continue;
                case 13:
                    o1 = o3;
                    block = 15; continue;
                case 14:
                    o1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
                case 15:
                    i5 = ((api.java.lang.CharSequence) o1).length();
                    if (i5 <= 0) { block = 29; continue; }
                case 16:
                    i5 = ((api.java.lang.String) o1).length();
                    i5 = i5 + -1;
                    i5 = ((api.java.lang.String) o1).charAt(i5);
                    i5 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i5);
                    if (i5 == 0) { block = 28; continue; }
                case 17:
                    i5 = api.N8.o.W(o1);
                case 18:
                    i6 = -1;
                    if (i6 >= i5) { block = 22; continue; }
                case 19:
                    i7 = ((api.java.lang.String) o1).charAt(i5);
                    i7 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i7);
                    if (i7 != 0) { block = 21; continue; }
                case 20:
                    i5 = i5 + 1;
                    o3 = ((api.java.lang.String) o1).substring(i2, i5);
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    block = 22; continue;
                case 21:
                    i5 = i5 + -1;
                    block = 18; continue;
                case 22:
                    o2 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o2).$init(o3);
                    ((api.java.util.List) o0).add(o2);
                    i2 = api.N8.o.W(o1);
                case 23:
                    if (i6 >= i2) { block = 27; continue; }
                case 24:
                    i3 = ((api.java.lang.String) o1).charAt(i2);
                    i3 = api.kotlinx.datetime.internal.UtilKt.isAsciiDigit(i3);
                    if (i3 != 0) { block = 26; continue; }
                case 25:
                    i2 = i2 + 1;
                    o1 = ((api.java.lang.String) o1).substring(i2);
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o4);
                    block = 27; continue;
                case 26:
                    i2 = i2 + -1;
                    block = 23; continue;
                case 27:
                    o2 = api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.ConstantNumberConsumer) o2).$init(o1);
                    o1 = api.f7.q.e(o2);
                    o2 = api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.NumberSpanParserOperation) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                    block = 29; continue;
                case 28:
                    o2 = api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation.$allocate();
                    ((api.kotlinx.datetime.internal.format.parser.PlainStringParserOperation) o2).$init(o1);
                    ((api.java.util.List) o0).add(o2);
                case 29:
                    o0 = api.f7.q.a(o0);
                case 30:
                    o1 = api.f7.q.m();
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
        o1 = "ConstantFormatStructure(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) self).string;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
