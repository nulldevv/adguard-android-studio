package lowered.kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt (kotlinx.datetime.format.DateTimeFormatBuilderKt) */
public final class DateTimeFormatBuilderKt {
    public static final String CODE_INDENT = "    ";

    /** alternativeParsing(Lkotlinx/datetime/format/DateTimeFormatBuilder;[Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void alternativeParsing(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "alternativeFormats";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "primaryFormat";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder.class);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    arg2 = api.java.util.Arrays.copyOf(arg2, i0);
                    arg2 = bridge.Runtime.cast(arg2, api.kotlin.jvm.functions.Function1[].class);
                    i0 = 1;
                    arg3 = api.kotlin.jvm.internal.TypeIntrinsics.f(arg3, i0);
                    arg3 = bridge.Runtime.cast(arg3, api.kotlin.jvm.functions.Function1.class);
                    ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).appendAlternativeParsingImpl(arg2, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "impossible";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** builderString(Lkotlinx/datetime/internal/format/FormatStructure;Ljava/util/List;)Ljava/lang/String; */
    public static Object builderString(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "constants";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = (arg1 instanceof api.kotlinx.datetime.internal.format.BasicFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.BasicFormatStructure.class);
                    arg1 = ((api.kotlinx.datetime.internal.format.BasicFormatStructure) arg1).getDirective();
                    arg1 = ((api.kotlinx.datetime.internal.format.FieldFormatDirective) arg1).getBuilderRepresentation();
                    block = 50; continue;
                case 2:
                    i0 = (arg1 instanceof api.kotlinx.datetime.internal.format.ConstantFormatStructure ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.ConstantFormatStructure.class);
                    arg2 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) arg1).getString();
                    iA1 = ((api.java.lang.String) arg2).length();
                    i0 = 41;
                    if (iA1 != i2) { block = 5; continue; }
                case 4:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o2 = "char(";
                    ((api.java.lang.StringBuilder) arg2).append(o2);
                    arg1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) arg1).getString();
                    iA0 = ((api.java.lang.String) arg1).charAt(i1);
                    arg1 = api.kotlinx.datetime.internal.ToKotlinCodeKt.toKotlinCode(iA0);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    ((api.java.lang.StringBuilder) arg2).append$3(i0);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 50; continue;
                case 5:
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "chars(";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    arg1 = ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) arg1).getString();
                    arg1 = api.kotlinx.datetime.internal.ToKotlinCodeKt.toKotlinCode(arg1);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    ((api.java.lang.StringBuilder) arg2).append$3(i0);
                    arg1 = ((api.java.lang.StringBuilder) arg2).$toString();
                    block = 50; continue;
                case 6:
                    i0 = (arg1 instanceof api.kotlinx.datetime.internal.format.SignedFormatStructure ? 1 : 0);
                    o3 = "}";
                    o4 = "toString(...)";
                    o5 = "    ";
                    i6 = 10;
                    o7 = "append(...)";
                    if (i0 == 0) { block = 14; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.SignedFormatStructure.class);
                    o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).getFormat();
                    i0 = (o0 instanceof api.kotlinx.datetime.internal.format.BasicFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).getFormat();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.BasicFormatStructure.class);
                    o0 = ((api.kotlinx.datetime.internal.format.BasicFormatStructure) o0).getDirective();
                    i0 = (o0 instanceof api.kotlinx.datetime.format.UtcOffsetWholeHoursDirective ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).getFormat();
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.BasicFormatStructure.class);
                    arg1 = ((api.kotlinx.datetime.internal.format.BasicFormatStructure) arg1).getDirective();
                    arg1 = ((api.kotlinx.datetime.internal.format.FieldFormatDirective) arg1).getBuilderRepresentation();
                    block = 50; continue;
                case 10:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).getWithPlusSign();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = "withSharedSign(outputPlus = true) {";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    block = 13; continue;
                case 12:
                    o1 = "withSharedSign {";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                case 13:
                    arg1 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure) arg1).getFormat();
                    arg1 = api.kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString(arg1, arg2);
                    arg1 = api.N8.o.e(arg1, o5);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                    block = 50; continue;
                case 14:
                    i0 = (arg1 instanceof api.kotlinx.datetime.internal.format.OptionalFormatStructure ? 1 : 0);
                    o8 = ") {";
                    if (i0 == 0) { block = 21; continue; }
                case 15:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.OptionalFormatStructure.class);
                    o1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) arg1).getOnZero();
                    o2 = "";
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    o1 = "optional {";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    block = 18; continue;
                case 17:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "optional(";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) arg1).getOnZero();
                    o2 = api.kotlinx.datetime.internal.ToKotlinCodeKt.toKotlinCode(o2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(o8);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                case 18:
                    arg1 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) arg1).getFormat();
                    arg1 = api.kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString(arg1, arg2);
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA1 <= 0) { block = 20; continue; }
                case 19:
                    arg1 = api.N8.o.e(arg1, o5);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                case 20:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                    block = 50; continue;
                case 21:
                    i0 = (arg1 instanceof api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 22:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o9 = "alternativeParsing(";
                    ((api.java.lang.StringBuilder) o0).append(o9);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure.class);
                    o9 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) arg1).getFormats();
                    o9 = ((api.java.util.List) o9).iterator();
                case 23:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 27; continue; }
                case 24:
                    o10 = ((api.java.util.Iterator) o9).next();
                    o10 = bridge.Runtime.cast(o10, api.kotlinx.datetime.internal.format.FormatStructure.class);
                    o11 = "{";
                    ((api.java.lang.StringBuilder) o0).append(o11);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    o10 = api.kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString(o10, arg2);
                    i11 = ((api.java.lang.CharSequence) o10).length();
                    if (i11 <= 0) { block = 26; continue; }
                case 25:
                    o10 = api.N8.o.e(o10, o5);
                    ((api.java.lang.StringBuilder) o0).append(o10);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                case 26:
                    o10 = "}, ";
                    ((api.java.lang.StringBuilder) o0).append(o10);
                    block = 23; continue;
                case 27:
                    i9 = ((api.java.lang.StringBuilder) o0).length();
                    i10 = 2;
                    i9 = i9 - i10;
                    i9 = ((api.java.lang.StringBuilder) o0).charAt(i9);
                    i11 = 44;
                    if (i9 != i11) { block = 30; continue; }
                case 28:
                    if (i1 >= i10) { block = 30; continue; }
                case 29:
                    i9 = ((api.java.lang.StringBuilder) o0).length();
                    i9 = i9 - i2;
                    o9 = ((api.java.lang.StringBuilder) o0).deleteCharAt(i9);
                    o11 = "deleteCharAt(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o11);
                    i1 = i1 + 1;
                    block = 28; continue;
                case 30:
                    ((api.java.lang.StringBuilder) o0).append(o8);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    arg1 = ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) arg1).getMainFormat();
                    arg1 = api.kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString(arg1, arg2);
                    arg1 = api.N8.o.e(arg1, o5);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                    block = 50; continue;
                case 31:
                    i0 = (arg1 instanceof api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 51; continue; }
                case 32:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure.class);
                    o3 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    i3 = ((api.java.util.Collection) o3).isEmpty();
                    i3 = i3 ^ i2;
                    if (i3 == 0) { block = 49; continue; }
                case 33:
                    i3 = i1;
                case 34:
                    o5 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    i5 = ((api.java.util.List) o5).size();
                    if (i3 >= i5) { block = 49; continue; }
                case 35:
                    o5 = ((api.java.util.List) arg2).iterator();
                case 36:
                    i8 = ((api.java.util.Iterator) o5).hasNext();
                    if (i8 == 0) { block = 45; continue; }
                case 37:
                    o8 = ((api.java.util.Iterator) o5).next();
                    o8 = bridge.Runtime.cast(o8, api.e7.Tuples$n.class);
                    o9 = ((api.e7.Tuples$n) o8).d();
                    o9 = bridge.Runtime.cast(o9, api.kotlinx.datetime.internal.format.CachedFormatStructure.class);
                    o9 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) o9).getFormats();
                    o10 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    i10 = ((api.java.util.List) o10).size();
                    i10 = i10 - i3;
                    i11 = ((api.java.util.List) o9).size();
                    if (i10 < i11) { block = 36; continue; }
                case 38:
                    i10 = ((api.java.util.List) o9).size();
                    i11 = i1;
                case 39:
                    if (i11 >= i10) { block = 43; continue; }
                case 40:
                    o12 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    i13 = i3 + i11;
                    o12 = ((api.java.util.List) o12).get(i13);
                    o13 = ((api.java.util.List) o9).get(i11);
                    i12 = api.kotlin.jvm.internal.Intrinsics.b(o12, o13);
                    if (i12 != 0) { block = 42; continue; }
                case 41:
                    block = 36; continue;
                case 42:
                    i11 = i11 + 1;
                    block = 39; continue;
                case 43:
                    o5 = ((api.e7.Tuples$n) o8).c();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    i5 = ((api.java.util.List) o9).size();
                    i3 = i3 + i5;
                    o5 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    i5 = ((api.java.util.List) o5).size();
                    if (i3 >= i5) { block = 34; continue; }
                case 44:
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    block = 34; continue;
                case 45:
                    o5 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    i5 = ((api.java.util.List) o5).size();
                    i5 = i5 - i2;
                    if (i3 != i5) { block = 47; continue; }
                case 46:
                    o5 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    o5 = api.f7.q.w0(o5);
                    o5 = bridge.Runtime.cast(o5, api.kotlinx.datetime.internal.format.FormatStructure.class);
                    o5 = api.kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString(o5, arg2);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    block = 48; continue;
                case 47:
                    o5 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
                    o5 = ((api.java.util.List) o5).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.kotlinx.datetime.internal.format.FormatStructure.class);
                    o5 = api.kotlinx.datetime.format.DateTimeFormatBuilderKt.builderString(o5, arg2);
                    ((api.java.lang.StringBuilder) o0).append(o5);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                    ((api.java.lang.StringBuilder) o0).append$3(i6);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o7);
                case 48:
                    i3 = i3 + 1;
                    block = 34; continue;
                case 49:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                case 50:
                    return arg1;
                case 51:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** char(Lkotlinx/datetime/format/DateTimeFormatBuilder;C)V */
    public static void $char(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        oA1 = api.java.lang.String.valueOf$2(arg2);
        ((api.kotlinx.datetime.format.DateTimeFormatBuilder) arg1).chars(oA1);
        return;
    }

    /** optional(Lkotlinx/datetime/format/DateTimeFormatBuilder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void optional(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "ifZero";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder.class);
                    i0 = 1;
                    arg3 = api.kotlin.jvm.internal.TypeIntrinsics.f(arg3, i0);
                    arg3 = bridge.Runtime.cast(arg3, api.kotlin.jvm.functions.Function1.class);
                    ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).appendOptionalImpl(arg2, arg3);
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "impossible";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** optional$default(Lkotlinx/datetime/format/DateTimeFormatBuilder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void optional$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 1;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "";
                case 2:
                    api.kotlinx.datetime.format.DateTimeFormatBuilderKt.optional(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** secondFractionInternal(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;IILjava/util/List;)V */
    public static void secondFractionInternal(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "grouping";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.AbstractWithTimeBuilder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.AbstractWithTimeBuilder.class);
                    o0 = api.kotlinx.datetime.internal.format.BasicFormatStructure.$allocate();
                    o1 = api.kotlinx.datetime.format.FractionalSecondDirective.$allocate();
                    ((api.kotlinx.datetime.format.FractionalSecondDirective) o1).$init(arg2, arg3, arg4);
                    ((api.kotlinx.datetime.internal.format.BasicFormatStructure) o0).$init(o1);
                    ((api.kotlinx.datetime.format.AbstractWithTimeBuilder) arg1).addFormatStructureForTime(o0);
                case 2:
                    return;
            }
        }
    }
}
