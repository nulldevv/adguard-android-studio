package kotlinx.datetime.format;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.UtcOffsetJvm;
import p568kotlin.Metadata;

/* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder;", "", "", "value", "Le7/E;", "chars", "(Ljava/lang/String;)V", "WithDate", "WithDateTime", "WithDateTimeComponents", "WithTime", "WithUtcOffset", "Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DateTimeFormatBuilder {

    /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0006J\u001d\u0010\u0018\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0001\u0002\u001a\u001b¨\u0006\u001c"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Lkotlinx/datetime/format/DateTimeFormatBuilder;", "Lkotlinx/datetime/format/Padding;", "padding", "Le7/E;", "year", "(Lkotlinx/datetime/format/Padding;)V", "", "baseYear", "yearTwoDigits", "(I)V", "monthNumber", "Lkotlinx/datetime/format/MonthNames;", "names", "monthName", "(Lkotlinx/datetime/format/MonthNames;)V", "dayOfMonth", "Lkotlinx/datetime/format/DayOfWeekNames;", "dayOfWeek", "(Lkotlinx/datetime/format/DayOfWeekNames;)V", "dayOfYear", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "format", "date", "(Lkotlinx/datetime/format/DateTimeFormat;)V", "Lkotlinx/datetime/format/AbstractWithDateBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface WithDate extends DateTimeFormatBuilder {

        /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void dayOfMonth$default(WithDate withDate, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dayOfMonth");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withDate.dayOfMonth(dateTimeFormat5);
            }

            public static /* synthetic */ void dayOfYear$default(WithDate withDate, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dayOfYear");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withDate.dayOfYear(dateTimeFormat5);
            }

            public static /* synthetic */ void monthNumber$default(WithDate withDate, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: monthNumber");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withDate.monthNumber(dateTimeFormat5);
            }

            public static /* synthetic */ void year$default(WithDate withDate, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: year");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withDate.year(dateTimeFormat5);
            }
        }

        void date(DateTimeFormat<LocalDate> format);

        void dayOfMonth(DateTimeFormat5 padding);

        void dayOfWeek(DayOfWeekNames names);

        void dayOfYear(DateTimeFormat5 padding);

        void monthName(MonthNames names);

        void monthNumber(DateTimeFormat5 padding);

        void year(DateTimeFormat5 padding);

        void yearTwoDigits(int baseYear);
    }

    /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u001d\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0002\t\n¨\u0006\u000b"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDateTime;", "format", "Le7/E;", "dateTime", "(Lkotlinx/datetime/format/DateTimeFormat;)V", "Lkotlinx/datetime/format/AbstractWithDateTimeBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface WithDateTime extends WithDate, WithTime {

        /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class DefaultImpls {
            public static void secondFraction(WithDateTime withDateTime, int i10) {
                WithTime.DefaultImpls.secondFraction(withDateTime, i10);
            }
        }

        void dateTime(DateTimeFormat<LocalDateTime> format);
    }

    /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0001\u000b¨\u0006\f"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Le7/E;", "timeZoneId", "()V", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/format/DateTimeComponents;", "format", "dateTimeComponents", "(Lkotlinx/datetime/format/DateTimeFormat;)V", "Lkotlinx/datetime/format/DateTimeComponentsFormat$Builder;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface WithDateTimeComponents extends WithDateTime, WithUtcOffset {

        /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class DefaultImpls {
            public static void secondFraction(WithDateTimeComponents withDateTimeComponents, int i10) {
                WithDateTime.DefaultImpls.secondFraction(withDateTimeComponents, i10);
            }
        }

        void dateTimeComponents(DateTimeFormat<DateTimeComponents> format);

        void timeZoneId();
    }

    /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0006J\u0019\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0006J#\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H&¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lkotlinx/datetime/format/DateTimeFormatBuilder;", "Lkotlinx/datetime/format/Padding;", "padding", "Le7/E;", "hour", "(Lkotlinx/datetime/format/Padding;)V", "amPmHour", "", "am", "pm", "amPmMarker", "(Ljava/lang/String;Ljava/lang/String;)V", "minute", "second", "", "minLength", "maxLength", "secondFraction", "(II)V", "fixedLength", "(I)V", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalTime;", "format", "time", "(Lkotlinx/datetime/format/DateTimeFormat;)V", "Lkotlinx/datetime/format/AbstractWithTimeBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface WithTime extends DateTimeFormatBuilder {

        /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void amPmHour$default(WithTime withTime, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: amPmHour");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withTime.amPmHour(dateTimeFormat5);
            }

            public static /* synthetic */ void hour$default(WithTime withTime, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hour");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withTime.hour(dateTimeFormat5);
            }

            public static /* synthetic */ void minute$default(WithTime withTime, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: minute");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withTime.minute(dateTimeFormat5);
            }

            public static /* synthetic */ void second$default(WithTime withTime, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: second");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withTime.second(dateTimeFormat5);
            }

            public static void secondFraction(WithTime withTime, int i10) {
                withTime.secondFraction(i10, i10);
            }

            public static /* synthetic */ void secondFraction$default(WithTime withTime, int i10, int i11, int i12, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: secondFraction");
                }
                if ((i12 & 1) != 0) {
                    i10 = 1;
                }
                if ((i12 & 2) != 0) {
                    i11 = 9;
                }
                withTime.secondFraction(i10, i11);
            }
        }

        void amPmHour(DateTimeFormat5 padding);

        void amPmMarker(String am, String pm);

        void hour(DateTimeFormat5 padding);

        void minute(DateTimeFormat5 padding);

        void second(DateTimeFormat5 padding);

        void secondFraction(int fixedLength);

        void secondFraction(int minLength, int maxLength);

        void time(DateTimeFormat<LocalTime> format);
    }

    /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u001d\u0010\f\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\f\u0010\r\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Lkotlinx/datetime/format/DateTimeFormatBuilder;", "Lkotlinx/datetime/format/Padding;", "padding", "Le7/E;", "offsetHours", "(Lkotlinx/datetime/format/Padding;)V", "offsetMinutesOfHour", "offsetSecondsOfMinute", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/UtcOffset;", "format", TypedValues.Cycle.S_WAVE_OFFSET, "(Lkotlinx/datetime/format/DateTimeFormat;)V", "Lkotlinx/datetime/format/AbstractWithOffsetBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface WithUtcOffset extends DateTimeFormatBuilder {

        /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void offsetHours$default(WithUtcOffset withUtcOffset, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetHours");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withUtcOffset.offsetHours(dateTimeFormat5);
            }

            public static /* synthetic */ void offsetMinutesOfHour$default(WithUtcOffset withUtcOffset, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetMinutesOfHour");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withUtcOffset.offsetMinutesOfHour(dateTimeFormat5);
            }

            public static /* synthetic */ void offsetSecondsOfMinute$default(WithUtcOffset withUtcOffset, DateTimeFormat5 dateTimeFormat5, int i10, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: offsetSecondsOfMinute");
                }
                if ((i10 & 1) != 0) {
                    dateTimeFormat5 = DateTimeFormat5.ZERO;
                }
                withUtcOffset.offsetSecondsOfMinute(dateTimeFormat5);
            }
        }

        void offset(DateTimeFormat<UtcOffsetJvm> format);

        void offsetHours(DateTimeFormat5 padding);

        void offsetMinutesOfHour(DateTimeFormat5 padding);

        void offsetSecondsOfMinute(DateTimeFormat5 padding);
    }

    void chars(String value);
}
