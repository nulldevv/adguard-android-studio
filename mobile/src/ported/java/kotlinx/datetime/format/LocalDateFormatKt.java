package kotlinx.datetime.format;

/** LocalDateFormat.kt */
public final class LocalDateFormatKt {
    private static final e7.g ISO_DATE$delegate;
    private static final e7.g ISO_DATE_BASIC$delegate;
    private static final String YEAR_OF_ERA_COMMENT = " /** TODO: the original format had an `y` directive, so the behavior is different on years earlier than 1 AD. See the [kotlinx.datetime.format.byUnicodePattern] documentation for details. */";
    private static final kotlinx.datetime.format.IncompleteLocalDate emptyIncompleteLocalDate;

    private LocalDateFormatKt() {}

    static {
        kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2 item = kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2.INSTANCE;
        e7.g item2 = e7.h.b((t7.a) item);
        ISO_DATE$delegate = item2;
        kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2 item3 = kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE_BASIC$2.INSTANCE;
        e7.g item4 = e7.h.b((t7.a) item3);
        ISO_DATE_BASIC$delegate = item4;
        kotlinx.datetime.format.IncompleteLocalDate incompleteLocalDate = new kotlinx.datetime.format.IncompleteLocalDate((Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 31, (kotlin.jvm.internal.h) null);
        emptyIncompleteLocalDate = incompleteLocalDate;
    }

    public static final kotlinx.datetime.format.IncompleteLocalDate access$getEmptyIncompleteLocalDate$p() {
        return kotlinx.datetime.format.LocalDateFormatKt.emptyIncompleteLocalDate;
    }

    public static final String access$toKotlinCode(kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames) {
        return kotlinx.datetime.format.LocalDateFormatKt.toKotlinCode(dayOfWeekNames);
    }

    public static final String access$toKotlinCode(kotlinx.datetime.format.MonthNames monthNames) {
        return kotlinx.datetime.format.LocalDateFormatKt.toKotlinCode(monthNames);
    }

    public static final kotlinx.datetime.format.DateTimeFormat getISO_DATE() {
        e7.g item = kotlinx.datetime.format.LocalDateFormatKt.ISO_DATE$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.DateTimeFormat) object;
    }

    public static final kotlinx.datetime.format.DateTimeFormat getISO_DATE_BASIC() {
        e7.g item = kotlinx.datetime.format.LocalDateFormatKt.ISO_DATE_BASIC$delegate;
        Object object = item.getValue();
        return (kotlinx.datetime.format.DateTimeFormat) object;
    }

    public static final Object requireParsedField(Object object, String name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        if (object == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can not create a ");
            stringBuilder.append(name);
            stringBuilder.append(" from the given input: the field ");
            stringBuilder.append(name);
            stringBuilder.append(" is missing");
            String text = stringBuilder.toString();
            kotlinx.datetime.DateTimeFormatException dateTimeFormatException = new kotlinx.datetime.DateTimeFormatException(text);
            throw dateTimeFormatException;
        }
        return object;
    }

    private static final String toKotlinCode(kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames) {
        java.util.List list = dayOfWeekNames.getNames();
        kotlinx.datetime.format.DayOfWeekNames$Companion companion = kotlinx.datetime.format.DayOfWeekNames.Companion;
        kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames2 = companion.getENGLISH_FULL();
        java.util.List list2 = dayOfWeekNames2.getNames();
        boolean flag = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
        if (!flag) {
            kotlinx.datetime.format.DayOfWeekNames dayOfWeekNames3 = companion.getENGLISH_ABBREVIATED();
            java.util.List list3 = dayOfWeekNames3.getNames();
            boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list3);
            if (!flag2) {
                java.util.List list4 = dayOfWeekNames.getNames();
                kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$2 item = kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$2.INSTANCE;
                return f7.q.u0((Iterable) list4, (CharSequence) ", ", (CharSequence) "DayOfWeekNames(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DayOfWeekNames.");
            stringBuilder.append("ENGLISH_ABBREVIATED");
            String text = stringBuilder.toString();
            return text;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("DayOfWeekNames.");
        stringBuilder2.append("ENGLISH_FULL");
        String text2 = stringBuilder2.toString();
        return text2;
    }

    private static final String toKotlinCode(kotlinx.datetime.format.MonthNames monthNames) {
        java.util.List list = monthNames.getNames();
        kotlinx.datetime.format.MonthNames$Companion companion = kotlinx.datetime.format.MonthNames.Companion;
        kotlinx.datetime.format.MonthNames monthNames2 = companion.getENGLISH_FULL();
        java.util.List list2 = monthNames2.getNames();
        boolean flag = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
        if (!flag) {
            kotlinx.datetime.format.MonthNames monthNames3 = companion.getENGLISH_ABBREVIATED();
            java.util.List list3 = monthNames3.getNames();
            boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list3);
            if (!flag2) {
                java.util.List list4 = monthNames.getNames();
                kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$1 item = kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$1.INSTANCE;
                return f7.q.u0((Iterable) list4, (CharSequence) ", ", (CharSequence) "MonthNames(", (CharSequence) ")", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) item, 24, (Object) null);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MonthNames.");
            stringBuilder.append("ENGLISH_ABBREVIATED");
            String text = stringBuilder.toString();
            return text;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("MonthNames.");
        stringBuilder2.append("ENGLISH_FULL");
        String text2 = stringBuilder2.toString();
        return text2;
    }

    public static final void yearOfEra(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate, kotlinx.datetime.format.Padding padding) {
        kotlin.jvm.internal.p.g((Object) withDate, "<this>");
        kotlin.jvm.internal.p.g((Object) padding, "padding");
        boolean flag = withDate instanceof kotlinx.datetime.format.AbstractWithDateBuilder;
        if (!flag) {
            return;
        }
        kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder = (kotlinx.datetime.format.AbstractWithDateBuilder) withDate;
        kotlinx.datetime.format.YearDirective yearDirective = new kotlinx.datetime.format.YearDirective(padding, true);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) yearDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }

    public static final void yearOfEraTwoDigits(kotlinx.datetime.format.DateTimeFormatBuilder$WithDate withDate, int value) {
        kotlin.jvm.internal.p.g((Object) withDate, "<this>");
        boolean flag = withDate instanceof kotlinx.datetime.format.AbstractWithDateBuilder;
        if (!flag) {
            return;
        }
        kotlinx.datetime.format.AbstractWithDateBuilder abstractWithDateBuilder = (kotlinx.datetime.format.AbstractWithDateBuilder) withDate;
        kotlinx.datetime.format.ReducedYearDirective reducedYearDirective = new kotlinx.datetime.format.ReducedYearDirective(value, true);
        kotlinx.datetime.internal.format.BasicFormatStructure basicFormatStructure = new kotlinx.datetime.internal.format.BasicFormatStructure((kotlinx.datetime.internal.format.FieldFormatDirective) reducedYearDirective);
        abstractWithDateBuilder.addFormatStructureForDate((kotlinx.datetime.internal.format.FormatStructure) basicFormatStructure);
    }
}
