package kotlinx.datetime.format;

import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.internal.format.FormatStructure;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.format.AbstractWithDateTimeBuilder, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\f0\u0004H\u0016¢\u0006\u0004\b\r\u0010\tJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/AbstractWithDateTimeBuilder;", "Lkotlinx/datetime/format/AbstractWithDateBuilder;", "Lkotlinx/datetime/format/AbstractWithTimeBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "Lkotlinx/datetime/internal/format/FormatStructure;", "Lkotlinx/datetime/format/DateTimeFieldContainer;", "structure", "Le7/E;", "addFormatStructureForDateTime", "(Lkotlinx/datetime/internal/format/FormatStructure;)V", "Lkotlinx/datetime/format/DateFieldContainer;", "addFormatStructureForDate", "Lkotlinx/datetime/format/TimeFieldContainer;", "addFormatStructureForTime", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDateTime;", "format", "dateTime", "(Lkotlinx/datetime/format/DateTimeFormat;)V", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface LocalDateTimeFormat2 extends AbstractWithDateBuilder, AbstractWithTimeBuilder, DateTimeFormatBuilder.WithDateTime {

    /* JADX INFO: renamed from: kotlinx.datetime.format.AbstractWithDateTimeBuilder$DefaultImpls */
    /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static void addFormatStructureForDate(LocalDateTimeFormat2 localDateTimeFormat2, FormatStructure<? super DateFieldContainer> structure) {
            Intrinsics3.m34267g(structure, "structure");
            localDateTimeFormat2.addFormatStructureForDateTime(structure);
        }

        public static void addFormatStructureForTime(LocalDateTimeFormat2 localDateTimeFormat2, FormatStructure<? super TimeFieldContainer> structure) {
            Intrinsics3.m34267g(structure, "structure");
            localDateTimeFormat2.addFormatStructureForDateTime(structure);
        }

        public static void amPmHour(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithTimeBuilder.DefaultImpls.amPmHour(localDateTimeFormat2, padding);
        }

        public static void amPmMarker(LocalDateTimeFormat2 localDateTimeFormat2, String am, String pm) {
            Intrinsics3.m34267g(am, "am");
            Intrinsics3.m34267g(pm, "pm");
            AbstractWithTimeBuilder.DefaultImpls.amPmMarker(localDateTimeFormat2, am, pm);
        }

        public static void date(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat<LocalDate> format) {
            Intrinsics3.m34267g(format, "format");
            AbstractWithDateBuilder.DefaultImpls.date(localDateTimeFormat2, format);
        }

        public static void dateTime(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat<LocalDateTime> format) {
            Intrinsics3.m34267g(format, "format");
            if (format instanceof LocalDateTimeFormat) {
                localDateTimeFormat2.addFormatStructureForDateTime(((LocalDateTimeFormat) format).getActualFormat());
            }
        }

        public static void dayOfMonth(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithDateBuilder.DefaultImpls.dayOfMonth(localDateTimeFormat2, padding);
        }

        public static void dayOfWeek(LocalDateTimeFormat2 localDateTimeFormat2, DayOfWeekNames names) {
            Intrinsics3.m34267g(names, "names");
            AbstractWithDateBuilder.DefaultImpls.dayOfWeek(localDateTimeFormat2, names);
        }

        public static void dayOfYear(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithDateBuilder.DefaultImpls.dayOfYear(localDateTimeFormat2, padding);
        }

        public static void hour(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithTimeBuilder.DefaultImpls.hour(localDateTimeFormat2, padding);
        }

        public static void minute(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithTimeBuilder.DefaultImpls.minute(localDateTimeFormat2, padding);
        }

        public static void monthName(LocalDateTimeFormat2 localDateTimeFormat2, MonthNames names) {
            Intrinsics3.m34267g(names, "names");
            AbstractWithDateBuilder.DefaultImpls.monthName(localDateTimeFormat2, names);
        }

        public static void monthNumber(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithDateBuilder.DefaultImpls.monthNumber(localDateTimeFormat2, padding);
        }

        public static void second(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithTimeBuilder.DefaultImpls.second(localDateTimeFormat2, padding);
        }

        public static void secondFraction(LocalDateTimeFormat2 localDateTimeFormat2, int i10) {
            AbstractWithTimeBuilder.DefaultImpls.secondFraction(localDateTimeFormat2, i10);
        }

        public static void time(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat<LocalTime> format) {
            Intrinsics3.m34267g(format, "format");
            AbstractWithTimeBuilder.DefaultImpls.time(localDateTimeFormat2, format);
        }

        public static void year(LocalDateTimeFormat2 localDateTimeFormat2, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            AbstractWithDateBuilder.DefaultImpls.year(localDateTimeFormat2, padding);
        }

        public static void yearTwoDigits(LocalDateTimeFormat2 localDateTimeFormat2, int i10) {
            AbstractWithDateBuilder.DefaultImpls.yearTwoDigits(localDateTimeFormat2, i10);
        }

        public static void secondFraction(LocalDateTimeFormat2 localDateTimeFormat2, int i10, int i11) {
            AbstractWithTimeBuilder.DefaultImpls.secondFraction(localDateTimeFormat2, i10, i11);
        }
    }

    @Override // kotlinx.datetime.format.AbstractWithDateBuilder
    void addFormatStructureForDate(FormatStructure<? super DateFieldContainer> structure);

    void addFormatStructureForDateTime(FormatStructure<? super LocalDateTimeFormat3> structure);

    @Override // kotlinx.datetime.format.AbstractWithTimeBuilder
    void addFormatStructureForTime(FormatStructure<? super TimeFieldContainer> structure);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithDateTime
    void dateTime(DateTimeFormat<LocalDateTime> format);
}
