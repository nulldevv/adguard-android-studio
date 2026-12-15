package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.OptionalFormatStructure) */
public final class OptionalFormatStructure {
    /** Ljava/util/List; */
    public Object fields;
    /** Lkotlinx/datetime/internal/format/FormatStructure; */
    public Object format;
    public String onZero;

    /** <init>(Ljava/lang/String;Lkotlinx/datetime/internal/format/FormatStructure;)V */
    public static void initialize(Object self, Object onZero, Object format) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "onZero";
                    api.kotlin.jvm.internal.Intrinsics.g(onZero, o0);
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.g(format, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero = onZero;
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format = format;
                    onZero = api.kotlinx.datetime.internal.format.FormatStructureKt.access$basicFormats(format);
                    format = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i1 = api.f7.q.x(onZero, i0);
                    ((api.java.util.ArrayList) format).$init(i1);
                    onZero = ((api.java.lang.Iterable) onZero).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) onZero).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) onZero).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.FieldFormatDirective.class);
                    o1 = ((api.kotlinx.datetime.internal.format.FieldFormatDirective) o1).getField();
                    ((api.java.util.Collection) format).add(o1);
                    block = 1; continue;
                case 3:
                    onZero = api.f7.q.c0(format);
                    format = api.java.util.ArrayList.$allocate();
                    i0 = api.f7.q.x(onZero, i0);
                    ((api.java.util.ArrayList) format).$init(i0);
                    onZero = ((api.java.lang.Iterable) onZero).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) onZero).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) onZero).next();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.FieldSpec.class);
                    o1 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.Companion;
                    o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$Companion) o1).fromField(o0);
                    ((api.java.util.Collection) format).add(o0);
                    block = 4; continue;
                case 6:
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).fields = format;
                    return;
            }
        }
    }

    /** access$getFields$p(Lkotlinx/datetime/internal/format/OptionalFormatStructure;)Ljava/util/List; */
    public static Object access$getFields$p(Object arg1) throws Throwable {
        arg1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) arg1).fields;
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.kotlinx.datetime.internal.format.OptionalFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
                    other = bridge.Runtime.cast(other, api.kotlinx.datetime.internal.format.OptionalFormatStructure.class);
                    o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) other).onZero;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format;
                    other = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) other).format;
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
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format;
                    o0 = ((api.kotlinx.datetime.internal.format.FormatStructure) o0).formatter();
                    o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).fields;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.class);
                    o4 = api.kotlinx.datetime.internal.format.ComparisonPredicate.$allocate();
                    o5 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getDefaultValue$p(o3);
                    o6 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1.$allocate();
                    o3 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getAccessor$p(o3);
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$isDefaultComparisonPredicate$1) o6).$init(o3);
                    ((api.kotlinx.datetime.internal.format.ComparisonPredicate) o4).$init(o5, o6);
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 3:
                    o1 = api.kotlinx.datetime.internal.format.PredicateKt.conjunctionPredicate(o2);
                    i2 = (o1 instanceof api.kotlinx.datetime.internal.format.Truth ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure.$allocate();
                    o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
                    ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) o0).$init(o1);
                    block = 6; continue;
                case 5:
                    o2 = api.kotlinx.datetime.internal.format.formatter.ConditionalFormatter.$allocate();
                    o3 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$formatter$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$formatter$1) o3).$init(o1);
                    o1 = api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure.$allocate();
                    o4 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
                    ((api.kotlinx.datetime.internal.format.formatter.ConstantStringFormatterStructure) o1).$init(o4);
                    o1 = api.e7.Tuples$t.a(o3, o1);
                    o3 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$formatter$2.$allocate();
                    o4 = api.kotlinx.datetime.internal.format.Truth.INSTANCE;
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$formatter$2) o3).$init(o4);
                    o0 = api.e7.Tuples$t.a(o3, o0);
                    o0 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o1, (api.e7.Tuples$n) o0};
                    o0 = api.f7.q.p(o0);
                    ((api.kotlinx.datetime.internal.format.formatter.ConditionalFormatter) o2).$init(o0);
                    o0 = o2;
                case 6:
                    return o0;
            }
        }
    }

    /** getFormat()Lkotlinx/datetime/internal/format/FormatStructure; */
    public static Object getFormat(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format;
        return o0;
    }

    /** getOnZero()Ljava/lang/String; */
    public static Object getOnZero(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** parser()Lkotlinx/datetime/internal/format/parser/ParserStructure; */
    public static Object parser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o1 = api.f7.q.m();
                    o2 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format;
                    o2 = ((api.kotlinx.datetime.internal.format.FormatStructure) o2).parser();
                    o3 = api.kotlinx.datetime.internal.format.ConstantFormatStructure.$allocate();
                    o4 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
                    ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) o3).$init(o4);
                    o3 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) o3).parser();
                    o4 = api.kotlinx.datetime.internal.format.parser.ParserStructure.$allocate();
                    o5 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).fields;
                    i5 = ((api.java.util.List) o5).isEmpty();
                    if (i5 == 0) { block = 2; continue; }
                case 1:
                    o5 = api.f7.q.m();
                    block = 3; continue;
                case 2:
                    o5 = api.kotlinx.datetime.internal.format.parser.UnconditionalModification.$allocate();
                    o6 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1.$allocate();
                    ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1) o6).$init(self);
                    ((api.kotlinx.datetime.internal.format.parser.UnconditionalModification) o5).$init(o6);
                    o5 = api.f7.q.e(o5);
                case 3:
                    o6 = api.f7.q.m();
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o4).$init(o5, o6);
                    o3 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o3, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o4};
                    o3 = api.f7.q.p(o3);
                    o3 = api.kotlinx.datetime.internal.format.parser.ParserKt.concat(o3);
                    o2 = new api.kotlinx.datetime.internal.format.parser.ParserStructure[] {(api.kotlinx.datetime.internal.format.parser.ParserStructure) o2, (api.kotlinx.datetime.internal.format.parser.ParserStructure) o3};
                    o2 = api.f7.q.p(o2);
                    ((api.kotlinx.datetime.internal.format.parser.ParserStructure) o0).$init(o1, o2);
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Optional(";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).onZero;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) self).format;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
