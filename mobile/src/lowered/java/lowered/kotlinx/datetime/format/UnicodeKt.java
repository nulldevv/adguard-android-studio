package lowered.kotlinx.datetime.format;

/** Unicode.kt (kotlinx.datetime.format.UnicodeKt) */
public final class UnicodeKt {
    /** Ljava/util/List; */
    public static Object nonPlainCharacters;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.z7.PrimitiveRanges$c.$allocate();
        i1 = 97;
        i2 = 122;
        ((api.z7.PrimitiveRanges$c) o0).$init(i1, i2);
        o1 = api.z7.PrimitiveRanges$c.$allocate();
        i2 = 65;
        i3 = 90;
        ((api.z7.PrimitiveRanges$c) o1).$init(i2, i3);
        o0 = api.f7.q.F0(o0, o1);
        i1 = 91;
        o1 = api.java.lang.Character.valueOf(i1);
        i2 = 93;
        o2 = api.java.lang.Character.valueOf(i2);
        i3 = 39;
        o3 = api.java.lang.Character.valueOf(i3);
        o1 = new api.java.lang.Character[] {(api.java.lang.Character) o1, (api.java.lang.Character) o2, (api.java.lang.Character) o3};
        o1 = api.f7.q.p(o1);
        o0 = api.f7.q.H0(o0, o1);
        api.kotlinx.datetime.format.UnicodeKt.nonPlainCharacters = o0;
        return;
    }

    /** access$byUnicodePattern$rec(Lkotlinx/datetime/format/DateTimeFormatBuilder;Lkotlinx/datetime/format/UnicodeFormat;)V */
    public static void access$byUnicodePattern$rec(Object arg1, Object arg2) throws Throwable {
        api.kotlinx.datetime.format.UnicodeKt.byUnicodePattern$rec(arg1, arg2);
        return;
    }

    /** access$getNonPlainCharacters$p()Ljava/util/List; */
    public static Object access$getNonPlainCharacters$p() throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.format.UnicodeKt.nonPlainCharacters;
        return o0;
    }

    /** access$localizedDirective(Lkotlinx/datetime/format/UnicodeFormat$Directive;Ljava/lang/String;)Ljava/lang/Void; */
    public static Object access$localizedDirective(Object arg1, Object arg2) throws Throwable {
        arg1 = api.kotlinx.datetime.format.UnicodeKt.localizedDirective(arg1, arg2);
        return arg1;
    }

    /** access$unicodeDirective(CI)Lkotlinx/datetime/format/UnicodeFormat; */
    public static Object access$unicodeDirective(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        oA0 = api.kotlinx.datetime.format.UnicodeKt.unicodeDirective(arg1, arg2);
        return oA0;
    }

    /** access$unknownLength(Lkotlinx/datetime/format/UnicodeFormat$Directive;)Ljava/lang/Void; */
    public static Object access$unknownLength(Object arg1) throws Throwable {
        arg1 = api.kotlinx.datetime.format.UnicodeKt.unknownLength(arg1);
        return arg1;
    }

    /** access$unsupportedDirective(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void; */
    public static Object access$unsupportedDirective(Object arg1, Object arg2) throws Throwable {
        arg1 = api.kotlinx.datetime.format.UnicodeKt.unsupportedDirective(arg1, arg2);
        return arg1;
    }

    /** access$unsupportedPadding(Lkotlinx/datetime/format/UnicodeFormat$Directive;I)Ljava/lang/Void; */
    public static Object access$unsupportedPadding(Object arg1, int arg2) throws Throwable {
        arg1 = api.kotlinx.datetime.format.UnicodeKt.unsupportedPadding(arg1, arg2);
        return arg1;
    }

    /** byUnicodePattern(Lkotlinx/datetime/format/DateTimeFormatBuilder;Ljava/lang/String;)V */
    public static void byUnicodePattern(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "pattern";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.kotlinx.datetime.format.UnicodeFormat.Companion;
        arg2 = ((api.kotlinx.datetime.format.UnicodeFormat$Companion) o0).parse(arg2);
        api.kotlinx.datetime.format.UnicodeKt.byUnicodePattern$rec(arg1, arg2);
        return;
    }

    /** byUnicodePattern$rec(Lkotlinx/datetime/format/DateTimeFormatBuilder;Lkotlinx/datetime/format/UnicodeFormat;)V */
    public static void byUnicodePattern$rec(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.kotlinx.datetime.format.UnicodeFormat$StringLiteral ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.format.UnicodeFormat$StringLiteral.class);
                    arg2 = ((api.kotlinx.datetime.format.UnicodeFormat$StringLiteral) arg2).getLiteral();
                    ((api.kotlinx.datetime.format.DateTimeFormatBuilder) arg1).chars(arg2);
                    block = 28; continue;
                case 2:
                    i0 = (arg2 instanceof api.kotlinx.datetime.format.UnicodeFormat$Sequence ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.format.UnicodeFormat$Sequence.class);
                    arg2 = ((api.kotlinx.datetime.format.UnicodeFormat$Sequence) arg2).getFormats();
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 28; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.format.UnicodeFormat.class);
                    api.kotlinx.datetime.format.UnicodeKt.byUnicodePattern$rec(arg1, o0);
                    block = 4; continue;
                case 6:
                    i0 = (arg2 instanceof api.kotlinx.datetime.format.UnicodeFormat$OptionalGroup ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    o0 = new api.kotlin.jvm.functions.Function1[i0];
                    o1 = api.kotlinx.datetime.format.UnicodeKt$byUnicodePattern$rec$2.INSTANCE;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o0)[i2] = o1;
                    o1 = api.kotlinx.datetime.format.UnicodeKt$byUnicodePattern$rec$3.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeKt$byUnicodePattern$rec$3) o1).$init(arg2);
                    api.kotlinx.datetime.format.DateTimeFormatBuilderKt.alternativeParsing(arg1, o0, o1);
                    block = 28; continue;
                case 8:
                    i0 = (arg2 instanceof api.kotlinx.datetime.format.UnicodeFormat$Directive ? 1 : 0);
                    if (i0 == 0) { block = 28; continue; }
                case 9:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.format.UnicodeFormat$Directive.class);
                    i1 = (o0 instanceof api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased.class);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithTime.class);
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased) arg2).addToFormat(arg1);
                    block = 28; continue;
                case 12:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "A time-based directive ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " was used in a format builder that doesn\'t support time components";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 13:
                    i1 = (o0 instanceof api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 14:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate ? 1 : 0);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased.class);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDate.class);
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased) arg2).addToFormat(arg1);
                    block = 28; continue;
                case 16:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "A date-based directive ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " was used in a format builder that doesn\'t support date components";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 17:
                    i1 = (o0 instanceof api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased ? 1 : 0);
                    if (i1 == 0) { block = 21; continue; }
                case 18:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents ? 1 : 0);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased.class);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithDateTimeComponents.class);
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased) arg2).addToFormat(arg1);
                    block = 28; continue;
                case 20:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "A time-zone-based directive ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " was used in a format builder that doesn\'t support time-zone components";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 21:
                    i1 = (o0 instanceof api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased ? 1 : 0);
                    if (i1 == 0) { block = 25; continue; }
                case 22:
                    i0 = (arg1 instanceof api.kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    arg2 = bridge.Runtime.cast(arg2, api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased.class);
                    arg1 = bridge.Runtime.cast(arg1, api.kotlinx.datetime.format.DateTimeFormatBuilder$WithUtcOffset.class);
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased) arg2).addToFormat(arg1);
                    block = 28; continue;
                case 24:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "A UTC-offset-based directive ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = " was used in a format builder that doesn\'t support UTC offset components";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 25:
                    iA0 = (o0 instanceof api.kotlinx.datetime.format.UnknownUnicodeDirective ? 1 : 0);
                    if (iA0 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The meaning of the directive \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    arg2 = "\' is unknown";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 28:
                    return;
            }
        }
    }

    /** localizedDirective(Lkotlinx/datetime/format/UnicodeFormat$Directive;Ljava/lang/String;)Ljava/lang/Void; */
    public static Object localizedDirective(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The directive \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\' is locale-dependent, but locales are not supported in Kotlin";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o2 = ". ";
                    ((api.java.lang.StringBuilder) arg1).append(o2);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 3; continue;
                case 2:
                    arg1 = "";
                case 3:
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** localizedDirective$default(Lkotlinx/datetime/format/UnicodeFormat$Directive;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void; */
    public static Object localizedDirective$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    arg1 = api.kotlinx.datetime.format.UnicodeKt.localizedDirective(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** unicodeDirective(CI)Lkotlinx/datetime/format/UnicodeFormat; */
    public static Object unicodeDirective(int arg1, int formatLength) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 71;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$Era.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$Era) oA0).$init(formatLength);
                    block = 71; continue;
                case 2:
                    i0 = 121;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$YearOfEra.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$YearOfEra) oA0).$init(formatLength);
                    block = 71; continue;
                case 4:
                    i0 = 89;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekBasedYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekBasedYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 6:
                    i0 = 117;
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$Year.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$Year) oA0).$init(formatLength);
                    block = 71; continue;
                case 8:
                    i0 = 85;
                    if (arg1 != i0) { block = 10; continue; }
                case 9:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$CyclicYearName.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$CyclicYearName) oA0).$init(formatLength);
                    block = 71; continue;
                case 10:
                    i0 = 114;
                    if (arg1 != i0) { block = 12; continue; }
                case 11:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$RelatedGregorianYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$RelatedGregorianYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 12:
                    i0 = 81;
                    if (arg1 != i0) { block = 14; continue; }
                case 13:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$QuarterOfYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$QuarterOfYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 14:
                    i0 = 113;
                    if (arg1 != i0) { block = 16; continue; }
                case 15:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneQuarterOfYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 16:
                    i0 = 77;
                    if (arg1 != i0) { block = 18; continue; }
                case 17:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$MonthOfYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$MonthOfYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 18:
                    i0 = 76;
                    if (arg1 != i0) { block = 20; continue; }
                case 19:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneMonthOfYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneMonthOfYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 20:
                    i0 = 119;
                    if (arg1 != i0) { block = 22; continue; }
                case 21:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekOfWeekBasedYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekOfWeekBasedYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 22:
                    i0 = 87;
                    if (arg1 != i0) { block = 24; continue; }
                case 23:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekOfMonth.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$WeekOfMonth) oA0).$init(formatLength);
                    block = 71; continue;
                case 24:
                    i0 = 100;
                    if (arg1 != i0) { block = 26; continue; }
                case 25:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfMonth.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfMonth) oA0).$init(formatLength);
                    block = 71; continue;
                case 26:
                    i0 = 68;
                    if (arg1 != i0) { block = 28; continue; }
                case 27:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfYear.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfYear) oA0).$init(formatLength);
                    block = 71; continue;
                case 28:
                    i0 = 70;
                    if (arg1 != i0) { block = 30; continue; }
                case 29:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfWeekInMonth.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfWeekInMonth) oA0).$init(formatLength);
                    block = 71; continue;
                case 30:
                    i0 = 103;
                    if (arg1 != i0) { block = 32; continue; }
                case 31:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$ModifiedJulianDay.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$ModifiedJulianDay) oA0).$init(formatLength);
                    block = 71; continue;
                case 32:
                    i0 = 69;
                    if (arg1 != i0) { block = 34; continue; }
                case 33:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfWeek.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$DayOfWeek) oA0).$init(formatLength);
                    block = 71; continue;
                case 34:
                    i0 = 101;
                    if (arg1 != i0) { block = 36; continue; }
                case 35:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$LocalizedDayOfWeek.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$LocalizedDayOfWeek) oA0).$init(formatLength);
                    block = 71; continue;
                case 36:
                    i0 = 99;
                    if (arg1 != i0) { block = 38; continue; }
                case 37:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$DateBased$StandaloneLocalizedDayOfWeek) oA0).$init(formatLength);
                    block = 71; continue;
                case 38:
                    i0 = 97;
                    if (arg1 != i0) { block = 40; continue; }
                case 39:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$AmPmMarker.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$AmPmMarker) oA0).$init(formatLength);
                    block = 71; continue;
                case 40:
                    i0 = 104;
                    if (arg1 != i0) { block = 42; continue; }
                case 41:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$AmPmHourOfDay.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$AmPmHourOfDay) oA0).$init(formatLength);
                    block = 71; continue;
                case 42:
                    i0 = 72;
                    if (arg1 != i0) { block = 44; continue; }
                case 43:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$HourOfDay.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$HourOfDay) oA0).$init(formatLength);
                    block = 71; continue;
                case 44:
                    i0 = 109;
                    if (arg1 != i0) { block = 46; continue; }
                case 45:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$MinuteOfHour.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$MinuteOfHour) oA0).$init(formatLength);
                    block = 71; continue;
                case 46:
                    i0 = 115;
                    if (arg1 != i0) { block = 48; continue; }
                case 47:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSecondPrecision$SecondOfMinute) oA0).$init(formatLength);
                    block = 71; continue;
                case 48:
                    i0 = 83;
                    if (arg1 != i0) { block = 50; continue; }
                case 49:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$FractionOfSecond) oA0).$init(formatLength);
                    block = 71; continue;
                case 50:
                    i0 = 65;
                    if (arg1 != i0) { block = 52; continue; }
                case 51:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$MilliOfDay.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$MilliOfDay) oA0).$init(formatLength);
                    block = 71; continue;
                case 52:
                    i0 = 110;
                    if (arg1 != i0) { block = 54; continue; }
                case 53:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfSecond.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfSecond) oA0).$init(formatLength);
                    block = 71; continue;
                case 54:
                    i0 = 78;
                    if (arg1 != i0) { block = 56; continue; }
                case 55:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfDay.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$TimeBased$WithSubsecondPrecision$NanoOfDay) oA0).$init(formatLength);
                    block = 71; continue;
                case 56:
                    i0 = 86;
                    if (arg1 != i0) { block = 58; continue; }
                case 57:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$TimeZoneId.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$TimeZoneId) oA0).$init(formatLength);
                    block = 71; continue;
                case 58:
                    i0 = 118;
                    if (arg1 != i0) { block = 60; continue; }
                case 59:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$GenericTimeZoneName) oA0).$init(formatLength);
                    block = 71; continue;
                case 60:
                    i0 = 122;
                    if (arg1 != i0) { block = 62; continue; }
                case 61:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$TimeZoneName.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$ZoneBased$TimeZoneName) oA0).$init(formatLength);
                    block = 71; continue;
                case 62:
                    i0 = 79;
                    if (arg1 != i0) { block = 64; continue; }
                case 63:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$LocalizedZoneOffset) oA0).$init(formatLength);
                    block = 71; continue;
                case 64:
                    i0 = 88;
                    if (arg1 != i0) { block = 66; continue; }
                case 65:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset1.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset1) oA0).$init(formatLength);
                    block = 71; continue;
                case 66:
                    i0 = 120;
                    if (arg1 != i0) { block = 68; continue; }
                case 67:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset2.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset2) oA0).$init(formatLength);
                    block = 71; continue;
                case 68:
                    i0 = 90;
                    if (arg1 != i0) { block = 70; continue; }
                case 69:
                    oA0 = api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3.$allocate();
                    ((api.kotlinx.datetime.format.UnicodeFormat$Directive$OffsetBased$ZoneOffset3) oA0).$init(formatLength);
                    block = 71; continue;
                case 70:
                    o0 = api.kotlinx.datetime.format.UnknownUnicodeDirective.$allocate();
                    ((api.kotlinx.datetime.format.UnknownUnicodeDirective) o0).$init(arg1, formatLength);
                    oA0 = o0;
                case 71:
                    return oA0;
            }
        }
    }

    /** unknownLength(Lkotlinx/datetime/format/UnicodeFormat$Directive;)Ljava/lang/Void; */
    public static Object unknownLength(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA0 = 0;
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Unknown length ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        i2 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive) arg1).getFormatLength();
        ((api.java.lang.StringBuilder) o1).append(i2);
        o2 = " for the ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        iA0 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive) arg1).getFormatLetter();
        ((api.java.lang.StringBuilder) o1).append$3(iA0);
        arg1 = " directive";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
        throw (Throwable) o0;
    }

    /** unsupportedDirective(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void; */
    public static Object unsupportedDirective(Object fieldName, Object recommendation) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "kotlinx.datetime formatting does not support the ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(fieldName);
                    fieldName = " field. ";
                    ((api.java.lang.StringBuilder) o1).append(fieldName);
                    if (recommendation == null) { block = 2; continue; }
                case 1:
                    fieldName = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) fieldName).$init();
                    ((api.java.lang.StringBuilder) fieldName).append(recommendation);
                    iA1 = 32;
                    ((api.java.lang.StringBuilder) fieldName).append$3(iA1);
                    fieldName = ((api.java.lang.StringBuilder) fieldName).$toString();
                    block = 3; continue;
                case 2:
                    fieldName = "";
                case 3:
                    ((api.java.lang.StringBuilder) o1).append(fieldName);
                    fieldName = "Please report your use case to https://github.com/Kotlin/kotlinx-datetime/issues";
                    ((api.java.lang.StringBuilder) o1).append(fieldName);
                    fieldName = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(fieldName);
                    throw (Throwable) o0;
            }
        }
    }

    /** unsupportedDirective$default(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void; */
    public static Object unsupportedDirective$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    arg1 = api.kotlinx.datetime.format.UnicodeKt.unsupportedDirective(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** unsupportedPadding(Lkotlinx/datetime/format/UnicodeFormat$Directive;I)Ljava/lang/Void; */
    public static Object unsupportedPadding(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int iA0 = 0;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Padding do ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg2);
        oA1 = " digits is not supported for the ";
        ((api.java.lang.StringBuilder) o1).append(oA1);
        iA0 = ((api.kotlinx.datetime.format.UnicodeFormat$Directive) arg1).getFormatLetter();
        ((api.java.lang.StringBuilder) o1).append$3(iA0);
        arg1 = " directive";
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
        throw (Throwable) o0;
    }
}
