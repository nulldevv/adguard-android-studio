package kotlinx.datetime.format;

import kotlinx.datetime.LocalDate;
import kotlinx.datetime.internal.format.BasicFormatStructure;
import kotlinx.datetime.internal.format.FormatStructure;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u000bJ\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u001d\u0010\u001d\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lkotlinx/datetime/format/AbstractWithDateBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Lkotlinx/datetime/internal/format/FormatStructure;", "Lkotlinx/datetime/format/DateFieldContainer;", "structure", "Le7/E;", "addFormatStructureForDate", "(Lkotlinx/datetime/internal/format/FormatStructure;)V", "Lkotlinx/datetime/format/Padding;", "padding", "year", "(Lkotlinx/datetime/format/Padding;)V", "", "baseYear", "yearTwoDigits", "(I)V", "monthNumber", "Lkotlinx/datetime/format/MonthNames;", "names", "monthName", "(Lkotlinx/datetime/format/MonthNames;)V", "dayOfMonth", "Lkotlinx/datetime/format/DayOfWeekNames;", "dayOfWeek", "(Lkotlinx/datetime/format/DayOfWeekNames;)V", "dayOfYear", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "format", "date", "(Lkotlinx/datetime/format/DateTimeFormat;)V", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface AbstractWithDateBuilder extends DateTimeFormatBuilder.WithDate {

    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static void date(AbstractWithDateBuilder abstractWithDateBuilder, DateTimeFormat<LocalDate> format) {
            Intrinsics3.m34267g(format, "format");
            if (format instanceof LocalDateFormat) {
                abstractWithDateBuilder.addFormatStructureForDate(((LocalDateFormat) format).getActualFormat());
            }
        }

        public static void dayOfMonth(AbstractWithDateBuilder abstractWithDateBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new DayDirective(padding)));
        }

        public static void dayOfWeek(AbstractWithDateBuilder abstractWithDateBuilder, DayOfWeekNames names) {
            Intrinsics3.m34267g(names, "names");
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new DayOfWeekDirective(names)));
        }

        public static void dayOfYear(AbstractWithDateBuilder abstractWithDateBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new DayOfYearDirective(padding)));
        }

        public static void monthName(AbstractWithDateBuilder abstractWithDateBuilder, MonthNames names) {
            Intrinsics3.m34267g(names, "names");
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new MonthNameDirective(names)));
        }

        public static void monthNumber(AbstractWithDateBuilder abstractWithDateBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new MonthDirective(padding)));
        }

        public static void year(AbstractWithDateBuilder abstractWithDateBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new YearDirective(padding, false, 2, null)));
        }

        public static void yearTwoDigits(AbstractWithDateBuilder abstractWithDateBuilder, int i10) {
            abstractWithDateBuilder.addFormatStructureForDate(new BasicFormatStructure(new ReducedYearDirective(i10, false, 2, null)));
        }
    }

    void addFormatStructureForDate(FormatStructure<? super DateFieldContainer> structure);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void date(DateTimeFormat<LocalDate> format);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void dayOfMonth(DateTimeFormat5 padding);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void dayOfWeek(DayOfWeekNames names);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void dayOfYear(DateTimeFormat5 padding);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void monthName(MonthNames names);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void monthNumber(DateTimeFormat5 padding);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void year(DateTimeFormat5 padding);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDate
    void yearTwoDigits(int baseYear);
}
