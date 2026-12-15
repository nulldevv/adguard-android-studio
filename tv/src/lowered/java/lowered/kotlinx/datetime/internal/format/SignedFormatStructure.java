package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.SignedFormatStructure) */
public final class SignedFormatStructure {
    /** Ljava/util/Set; */
    public Object fieldSigns;
    /** Lkotlinx/datetime/internal/format/FormatStructure; */
    public Object format;
    public boolean withPlusSign;

    /** <init>(Lkotlinx/datetime/internal/format/FormatStructure;Z)V */
    public static void initialize(Object self, Object arg1, int withPlusSign) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format = arg1;
                    ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).withPlusSign = withPlusSign;
                    arg1 = api.kotlinx.datetime.internal.format.FormatStructureKt.access$basicFormats(arg1);
                    oA2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) oA2).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.FieldFormatDirective.class);
                    o0 = ((api.kotlinx.datetime.internal.format.FieldFormatDirective) o0).getField();
                    o0 = ((api.kotlinx.datetime.internal.format.FieldSpec) o0).getSign();
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) oA2).add(o0);
                    block = 1; continue;
                case 4:
                    arg1 = api.n6.q.d1(oA2);
                    ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).fieldSigns = arg1;
                    iA1 = ((api.java.util.Collection) arg1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "Signed format must contain at least one field with a sign";
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** access$formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z */
    public static int access$formatter$checkIfAllNegative(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.kotlinx.datetime.internal.format.SignedFormatStructure.formatter$checkIfAllNegative(arg1, arg2);
        return iA0;
    }

    /** access$getFieldSigns$p(Lkotlinx/datetime/internal/format/SignedFormatStructure;)Ljava/util/Set; */
    public static Object access$getFieldSigns$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).fieldSigns;
        return arg1;
    }

    /** formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z */
    public static int formatter$checkIfAllNegative(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).fieldSigns;
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.kotlinx.datetime.internal.format.FieldSign.class);
                    o3 = ((api.kotlinx.datetime.internal.format.FieldSign) o2).isNegative();
                    o3 = ((api.kotlinx.datetime.internal.format.Accessor) o3).getter(arg2);
                    o4 = api.java.lang.Boolean.TRUE;
                    i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, o4);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                    block = 1; continue;
                case 4:
                    i2 = ((api.kotlinx.datetime.internal.format.FieldSign) o2).isZero(arg2);
                    if (i2 != 0) { block = 1; continue; }
                case 5:
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.internal.format.SignedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.internal.format.SignedFormatStructure.class);
                    o1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) other).format;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).withPlusSign;
                    iA1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) other).withPlusSign;
                    if (i0 != iA1) { block = 4; continue; }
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
        Object o0 = null, o1 = null, o2 = null;
        int i3 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format;
        o0 = ((api.kotlinx.datetime.internal.format.FormatStructure) o0).formatter();
        o1 = api.kotlinx.datetime.internal.format.formatter.SignedFormatter.$allocate();
        o2 = api.kotlinx.datetime.internal.format.SignedFormatStructure$formatter$1.$allocate();
        ((api.kotlinx.datetime.internal.format.SignedFormatStructure$formatter$1) o2).$init(self);
        i3 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).withPlusSign;
        ((api.kotlinx.datetime.internal.format.formatter.SignedFormatter) o1).$init(o0, o2, i3);
        return o1;
    }

    /** getFormat()Lkotlinx/datetime/internal/format/FormatStructure; */
    public static Object getFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format;
        return o0;
    }

    /** getWithPlusSign()Z */
    public static int getWithPlusSign(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).withPlusSign;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).withPlusSign;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** parser()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object parser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0;
        o0 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
        o1 = api.kotlinx.datetime.internal.format.parser.SignParser.$allocate();
        o2 = api.kotlinx.datetime.internal.format.SignedFormatStructure$parser$1.$allocate();
        ((api.kotlinx.datetime.internal.format.SignedFormatStructure$parser$1) o2).$init(self);
        i3 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).withPlusSign;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "sign for ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        o5 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).fieldSigns;
        ((api.java.lang.StringBuilder) o4).append$2(o5);
        o4 = ((api.java.lang.StringBuilder) o4).$toString();
        ((api.kotlinx.datetime.internal.format.parser.SignParser) o1).$init(o2, i3, o4);
        o1 = api.n6.q.e(o1);
        o2 = api.n6.q.m();
        ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o0).$init(o1, o2);
        o1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format;
        o1 = ((api.kotlinx.datetime.internal.format.FormatStructure) o1).parser();
        o0 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o0, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o1};
        o0 = api.n6.q.p(o0);
        o0 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(o0);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "SignedFormatStructure(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) self).format;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
