package kotlinx.datetime.format;

import java.time.DayOfWeek;
import java.time.Month;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.DayOfWeek2;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDate3;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.Month2;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.UtcOffsetJvm;
import kotlinx.datetime.internal.dateCalculations;
import kotlinx.datetime.internal.format.Builder2;
import kotlinx.datetime.internal.mathJvm;
import p008A7.KProperty4;
import p323e7.Unit;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.MutablePropertyReference0Impl;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DateTimeComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u0083\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0017¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R/\u00101\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R/\u00105\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R/\u0010:\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010.\"\u0004\b9\u00100R/\u0010>\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b;\u0010,\u001a\u0004\b<\u0010.\"\u0004\b=\u00100R/\u0010B\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010,\u001a\u0004\b@\u0010.\"\u0004\bA\u00100R/\u0010F\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010,\u001a\u0004\bD\u0010.\"\u0004\bE\u00100R/\u0010J\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u0010,\u001a\u0004\bH\u0010.\"\u0004\bI\u00100R/\u0010N\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bK\u0010,\u001a\u0004\bL\u0010.\"\u0004\bM\u00100R/\u0010R\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010,\u001a\u0004\bP\u0010.\"\u0004\bQ\u00100R/\u0010V\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bS\u0010,\u001a\u0004\bT\u0010.\"\u0004\bU\u00100R/\u0010[\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010)8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bW\u0010.\"\u0004\bX\u00100*\u0004\bY\u0010ZR4\u0010c\u001a\n\u0018\u00010\\j\u0004\u0018\u0001`]2\u000e\u0010^\u001a\n\u0018\u00010\\j\u0004\u0018\u0001`]8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR4\u0010j\u001a\n\u0018\u00010dj\u0004\u0018\u0001`e2\u000e\u0010^\u001a\n\u0018\u00010dj\u0004\u0018\u0001`e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR/\u0010q\u001a\u0004\u0018\u00010k2\b\u0010*\u001a\u0004\u0018\u00010k8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o*\u0004\bp\u0010ZR(\u0010t\u001a\u0004\u0018\u00010)2\b\u0010^\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010.\"\u0004\bs\u00100R/\u0010{\u001a\u0004\u0018\u00010u2\b\u0010*\u001a\u0004\u0018\u00010u8F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y*\u0004\bz\u0010ZR2\u0010\u0082\u0001\u001a\u0004\u0018\u00010|2\b\u0010*\u001a\u0004\u0018\u00010|8F@FX\u0086\u008e\u0002¢\u0006\u0014\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001*\u0005\b\u0081\u0001\u0010Z¨\u0006\u0085\u0001"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeComponents;", "", "Lkotlinx/datetime/format/DateTimeComponentsContents;", "contents", "<init>", "(Lkotlinx/datetime/format/DateTimeComponentsContents;)V", "Lkotlinx/datetime/LocalTime;", "localTime", "Le7/E;", "setTime", "(Lkotlinx/datetime/LocalTime;)V", "Lkotlinx/datetime/LocalDate;", "localDate", "setDate", "(Lkotlinx/datetime/LocalDate;)V", "Lkotlinx/datetime/LocalDateTime;", "localDateTime", "setDateTime", "(Lkotlinx/datetime/LocalDateTime;)V", "Lkotlinx/datetime/UtcOffset;", "utcOffset", "setOffset", "(Lkotlinx/datetime/UtcOffset;)V", "Lkotlinx/datetime/Instant;", "instant", "setDateTimeOffset", "(Lkotlinx/datetime/Instant;Lkotlinx/datetime/UtcOffset;)V", "(Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/UtcOffset;)V", "toUtcOffset", "()Lkotlinx/datetime/UtcOffset;", "toLocalDate", "()Lkotlinx/datetime/LocalDate;", "toLocalTime", "()Lkotlinx/datetime/LocalTime;", "toLocalDateTime", "()Lkotlinx/datetime/LocalDateTime;", "toInstantUsingOffset", "()Lkotlinx/datetime/Instant;", "Lkotlinx/datetime/format/DateTimeComponentsContents;", "getContents$kotlinx_datetime", "()Lkotlinx/datetime/format/DateTimeComponentsContents;", "", "<set-?>", "monthNumber$delegate", "Lkotlinx/datetime/format/TwoDigitNumber;", "getMonthNumber", "()Ljava/lang/Integer;", "setMonthNumber", "(Ljava/lang/Integer;)V", "monthNumber", "dayOfMonth$delegate", "getDayOfMonth", "setDayOfMonth", "dayOfMonth", "dayOfYear$delegate", "Lkotlinx/datetime/format/ThreeDigitNumber;", "getDayOfYear", "setDayOfYear", "dayOfYear", "hour$delegate", "getHour", "setHour", "hour", "hourOfAmPm$delegate", "getHourOfAmPm", "setHourOfAmPm", "hourOfAmPm", "minute$delegate", "getMinute", "setMinute", "minute", "second$delegate", "getSecond", "setSecond", "second", "offsetHours$delegate", "getOffsetHours", "setOffsetHours", "offsetHours", "offsetMinutesOfHour$delegate", "getOffsetMinutesOfHour", "setOffsetMinutesOfHour", "offsetMinutesOfHour", "offsetSecondsOfMinute$delegate", "getOffsetSecondsOfMinute", "setOffsetSecondsOfMinute", "offsetSecondsOfMinute", "getYear", "setYear", "getYear$delegate", "(Lkotlinx/datetime/format/DateTimeComponents;)Ljava/lang/Object;", "year", "Ljava/time/Month;", "Lkotlinx/datetime/Month;", "value", "getMonth", "()Ljava/time/Month;", "setMonth", "(Ljava/time/Month;)V", "month", "Ljava/time/DayOfWeek;", "Lkotlinx/datetime/DayOfWeek;", "getDayOfWeek", "()Ljava/time/DayOfWeek;", "setDayOfWeek", "(Ljava/time/DayOfWeek;)V", "dayOfWeek", "Lkotlinx/datetime/format/AmPmMarker;", "getAmPm", "()Lkotlinx/datetime/format/AmPmMarker;", "setAmPm", "(Lkotlinx/datetime/format/AmPmMarker;)V", "getAmPm$delegate", "amPm", "getNanosecond", "setNanosecond", "nanosecond", "", "getOffsetIsNegative", "()Ljava/lang/Boolean;", "setOffsetIsNegative", "(Ljava/lang/Boolean;)V", "getOffsetIsNegative$delegate", "offsetIsNegative", "", "getTimeZoneId", "()Ljava/lang/String;", "setTimeZoneId", "(Ljava/lang/String;)V", "getTimeZoneId$delegate", "timeZoneId", "Companion", "Formats", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DateTimeComponents {
    static final /* synthetic */ KProperty4<Object>[] $$delegatedProperties = {Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "monthNumber", "getMonthNumber()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "dayOfMonth", "getDayOfMonth()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "dayOfYear", "getDayOfYear()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "hour", "getHour()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "hourOfAmPm", "getHourOfAmPm()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "minute", "getMinute()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "second", "getSecond()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetHours", "getOffsetHours()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetMinutesOfHour", "getOffsetMinutesOfHour()Ljava/lang/Integer;", 0)), Reflection.m34220f(new MutablePropertyReference1Impl(DateTimeComponents.class, "offsetSecondsOfMinute", "getOffsetSecondsOfMinute()Ljava/lang/Integer;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final DateTimeComponentsContents contents;

    /* JADX INFO: renamed from: dayOfMonth$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber dayOfMonth;

    /* JADX INFO: renamed from: dayOfYear$delegate, reason: from kotlin metadata */
    private final ThreeDigitNumber dayOfYear;

    /* JADX INFO: renamed from: hour$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber hour;

    /* JADX INFO: renamed from: hourOfAmPm$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber hourOfAmPm;

    /* JADX INFO: renamed from: minute$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber minute;

    /* JADX INFO: renamed from: monthNumber$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber monthNumber;

    /* JADX INFO: renamed from: offsetHours$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber offsetHours;

    /* JADX INFO: renamed from: offsetMinutesOfHour$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber offsetMinutesOfHour;

    /* JADX INFO: renamed from: offsetSecondsOfMinute$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber offsetSecondsOfMinute;

    /* JADX INFO: renamed from: second$delegate, reason: from kotlin metadata */
    private final TwoDigitNumber second;

    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeComponents$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "block", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/format/DateTimeComponents;", "Format", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/DateTimeFormat;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public final DateTimeFormat<DateTimeComponents> Format(Function1<? super DateTimeFormatBuilder.WithDateTimeComponents, Unit> block) {
            Intrinsics3.m34267g(block, "block");
            DateTimeComponentsFormat.Builder builder = new DateTimeComponentsFormat.Builder(new Builder2());
            block.invoke(builder);
            return new DateTimeComponentsFormat(builder.build());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeComponents$Formats;", "", "()V", "ISO_DATE_TIME_OFFSET", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/format/DateTimeComponents;", "getISO_DATE_TIME_OFFSET", "()Lkotlinx/datetime/format/DateTimeFormat;", "RFC_1123", "getRFC_1123", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Formats {
        public static final Formats INSTANCE = new Formats();
        private static final DateTimeFormat<DateTimeComponents> ISO_DATE_TIME_OFFSET;
        private static final DateTimeFormat<DateTimeComponents> RFC_1123;

        static {
            Companion companion = DateTimeComponents.INSTANCE;
            ISO_DATE_TIME_OFFSET = companion.Format(DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1.INSTANCE);
            RFC_1123 = companion.Format(DateTimeComponents$Formats$RFC_1123$1.INSTANCE);
        }

        private Formats() {
        }

        public final DateTimeFormat<DateTimeComponents> getISO_DATE_TIME_OFFSET() {
            return ISO_DATE_TIME_OFFSET;
        }

        public final DateTimeFormat<DateTimeComponents> getRFC_1123() {
            return RFC_1123;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DateTimeComponents() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final AmPmMarker getAmPm() {
        return this.contents.getTime().getAmPm();
    }

    /* JADX INFO: renamed from: getContents$kotlinx_datetime, reason: from getter */
    public final DateTimeComponentsContents getContents() {
        return this.contents;
    }

    public final Integer getDayOfMonth() {
        return this.dayOfMonth.getValue(this, $$delegatedProperties[1]);
    }

    public final DayOfWeek getDayOfWeek() {
        Integer isoDayOfWeek = this.contents.getDate().getIsoDayOfWeek();
        if (isoDayOfWeek != null) {
            return DayOfWeek2.DayOfWeek(isoDayOfWeek.intValue());
        }
        return null;
    }

    public final Integer getDayOfYear() {
        return this.dayOfYear.getValue(this, $$delegatedProperties[2]);
    }

    public final Integer getHour() {
        return this.hour.getValue(this, $$delegatedProperties[3]);
    }

    public final Integer getHourOfAmPm() {
        return this.hourOfAmPm.getValue(this, $$delegatedProperties[4]);
    }

    public final Integer getMinute() {
        return this.minute.getValue(this, $$delegatedProperties[5]);
    }

    public final Month getMonth() {
        Integer monthNumber = getMonthNumber();
        if (monthNumber != null) {
            return Month2.Month(monthNumber.intValue());
        }
        return null;
    }

    public final Integer getMonthNumber() {
        return this.monthNumber.getValue(this, $$delegatedProperties[0]);
    }

    public final Integer getNanosecond() {
        return this.contents.getTime().getNanosecond();
    }

    public final Integer getOffsetHours() {
        return this.offsetHours.getValue(this, $$delegatedProperties[7]);
    }

    public final Boolean getOffsetIsNegative() {
        return this.contents.getOffset().getIsNegative();
    }

    public final Integer getOffsetMinutesOfHour() {
        return this.offsetMinutesOfHour.getValue(this, $$delegatedProperties[8]);
    }

    public final Integer getOffsetSecondsOfMinute() {
        return this.offsetSecondsOfMinute.getValue(this, $$delegatedProperties[9]);
    }

    public final Integer getSecond() {
        return this.second.getValue(this, $$delegatedProperties[6]);
    }

    public final String getTimeZoneId() {
        return this.contents.getTimeZoneId();
    }

    public final Integer getYear() {
        return this.contents.getDate().getYear();
    }

    public final void setAmPm(AmPmMarker amPmMarker) {
        this.contents.getTime().setAmPm(amPmMarker);
    }

    public final void setDate(LocalDate localDate) {
        Intrinsics3.m34267g(localDate, "localDate");
        this.contents.getDate().populateFrom(localDate);
    }

    public final void setDateTime(LocalDateTime localDateTime) {
        Intrinsics3.m34267g(localDateTime, "localDateTime");
        this.contents.getDate().populateFrom(localDateTime.getDate());
        this.contents.getTime().populateFrom(localDateTime.getTime());
    }

    public final void setDateTimeOffset(Instant instant, UtcOffsetJvm utcOffset) {
        Intrinsics3.m34267g(instant, "instant");
        Intrinsics3.m34267g(utcOffset, "utcOffset");
        setDateTime(TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochSeconds(instant.getEpochSeconds() % dateCalculations.SECONDS_PER_10000_YEARS, instant.getNanosecondsOfSecond()), utcOffset));
        setOffset(utcOffset);
        Integer year = getYear();
        Intrinsics3.m34264d(year);
        setYear(Integer.valueOf(year.intValue() + ((int) ((instant.getEpochSeconds() / dateCalculations.SECONDS_PER_10000_YEARS) * ((long) 10000)))));
    }

    public final void setDayOfMonth(Integer num) {
        this.dayOfMonth.setValue(this, $$delegatedProperties[1], num);
    }

    public final void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.contents.getDate().setIsoDayOfWeek(dayOfWeek != null ? Integer.valueOf(DayOfWeek2.getIsoDayNumber(dayOfWeek)) : null);
    }

    public final void setDayOfYear(Integer num) {
        this.dayOfYear.setValue(this, $$delegatedProperties[2], num);
    }

    public final void setHour(Integer num) {
        this.hour.setValue(this, $$delegatedProperties[3], num);
    }

    public final void setHourOfAmPm(Integer num) {
        this.hourOfAmPm.setValue(this, $$delegatedProperties[4], num);
    }

    public final void setMinute(Integer num) {
        this.minute.setValue(this, $$delegatedProperties[5], num);
    }

    public final void setMonth(Month month) {
        setMonthNumber(month != null ? Integer.valueOf(Month2.getNumber(month)) : null);
    }

    public final void setMonthNumber(Integer num) {
        this.monthNumber.setValue(this, $$delegatedProperties[0], num);
    }

    public final void setNanosecond(Integer num) {
        if (num != null && !new PrimitiveRanges2(0, 999999999).m40787h(num.intValue())) {
            throw new IllegalArgumentException("Nanosecond must be in the range [0, 999_999_999].".toString());
        }
        this.contents.getTime().setNanosecond(num);
    }

    public final void setOffset(UtcOffsetJvm utcOffset) {
        Intrinsics3.m34267g(utcOffset, "utcOffset");
        this.contents.getOffset().populateFrom(utcOffset);
    }

    public final void setOffsetHours(Integer num) {
        this.offsetHours.setValue(this, $$delegatedProperties[7], num);
    }

    public final void setOffsetIsNegative(Boolean bool) {
        this.contents.getOffset().setNegative(bool);
    }

    public final void setOffsetMinutesOfHour(Integer num) {
        this.offsetMinutesOfHour.setValue(this, $$delegatedProperties[8], num);
    }

    public final void setOffsetSecondsOfMinute(Integer num) {
        this.offsetSecondsOfMinute.setValue(this, $$delegatedProperties[9], num);
    }

    public final void setSecond(Integer num) {
        this.second.setValue(this, $$delegatedProperties[6], num);
    }

    public final void setTime(LocalTime localTime) {
        Intrinsics3.m34267g(localTime, "localTime");
        this.contents.getTime().populateFrom(localTime);
    }

    public final void setTimeZoneId(String str) {
        this.contents.setTimeZoneId(str);
    }

    public final void setYear(Integer num) {
        this.contents.getDate().setYear(num);
    }

    public final Instant toInstantUsingOffset() {
        UtcOffsetJvm utcOffset = toUtcOffset();
        LocalTime localTime = toLocalTime();
        IncompleteLocalDate incompleteLocalDateCopy2 = this.contents.getDate().copy();
        incompleteLocalDateCopy2.setYear(Integer.valueOf(((Number) LocalDateFormatKt.requireParsedField(incompleteLocalDateCopy2.getYear(), "year")).intValue() % 10000));
        try {
            Integer year = getYear();
            Intrinsics3.m34264d(year);
            long jSafeAdd = mathJvm.safeAdd(mathJvm.safeMultiply(year.intValue() / 10000, dateCalculations.SECONDS_PER_10000_YEARS), ((((long) incompleteLocalDateCopy2.toLocalDate().toEpochDays()) * ((long) dateCalculations.SECONDS_PER_DAY)) + ((long) localTime.toSecondOfDay())) - ((long) utcOffset.getTotalSeconds()));
            Instant.Companion companion = Instant.INSTANCE;
            if (jSafeAdd < companion.getMIN$kotlinx_datetime().getEpochSeconds() || jSafeAdd > companion.getMAX$kotlinx_datetime().getEpochSeconds()) {
                throw new DateTimeFormatException("The parsed date is outside the range representable by Instant");
            }
            Integer nanosecond = getNanosecond();
            return companion.fromEpochSeconds(jSafeAdd, nanosecond != null ? nanosecond.intValue() : 0);
        } catch (ArithmeticException e10) {
            throw new DateTimeFormatException("The parsed date is outside the range representable by Instant", e10);
        }
    }

    public final LocalDate toLocalDate() {
        return this.contents.getDate().toLocalDate();
    }

    public final LocalDateTime toLocalDateTime() {
        return LocalDate3.atTime(toLocalDate(), toLocalTime());
    }

    public final LocalTime toLocalTime() {
        return this.contents.getTime().toLocalTime();
    }

    public final UtcOffsetJvm toUtcOffset() {
        return this.contents.getOffset().toUtcOffset();
    }

    public DateTimeComponents(DateTimeComponentsContents contents) {
        Intrinsics3.m34267g(contents, "contents");
        this.contents = contents;
        contents.getDate();
        final IncompleteLocalDate date = contents.getDate();
        this.monthNumber = new TwoDigitNumber(new MutablePropertyReference0Impl(date) { // from class: kotlinx.datetime.format.DateTimeComponents$monthNumber$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalDate) this.receiver).getMonthNumber();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalDate) this.receiver).setMonthNumber((Integer) obj);
            }
        });
        final IncompleteLocalDate date2 = contents.getDate();
        this.dayOfMonth = new TwoDigitNumber(new MutablePropertyReference0Impl(date2) { // from class: kotlinx.datetime.format.DateTimeComponents$dayOfMonth$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalDate) this.receiver).getDayOfMonth();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalDate) this.receiver).setDayOfMonth((Integer) obj);
            }
        });
        final IncompleteLocalDate date3 = contents.getDate();
        this.dayOfYear = new ThreeDigitNumber(new MutablePropertyReference0Impl(date3) { // from class: kotlinx.datetime.format.DateTimeComponents$dayOfYear$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalDate) this.receiver).getDayOfYear();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalDate) this.receiver).setDayOfYear((Integer) obj);
            }
        });
        final IncompleteLocalTime time = contents.getTime();
        this.hour = new TwoDigitNumber(new MutablePropertyReference0Impl(time) { // from class: kotlinx.datetime.format.DateTimeComponents$hour$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalTime) this.receiver).getHour();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalTime) this.receiver).setHour((Integer) obj);
            }
        });
        final IncompleteLocalTime time2 = contents.getTime();
        this.hourOfAmPm = new TwoDigitNumber(new MutablePropertyReference0Impl(time2) { // from class: kotlinx.datetime.format.DateTimeComponents$hourOfAmPm$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalTime) this.receiver).getHourOfAmPm();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalTime) this.receiver).setHourOfAmPm((Integer) obj);
            }
        });
        contents.getTime();
        final IncompleteLocalTime time3 = contents.getTime();
        this.minute = new TwoDigitNumber(new MutablePropertyReference0Impl(time3) { // from class: kotlinx.datetime.format.DateTimeComponents$minute$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalTime) this.receiver).getMinute();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalTime) this.receiver).setMinute((Integer) obj);
            }
        });
        final IncompleteLocalTime time4 = contents.getTime();
        this.second = new TwoDigitNumber(new MutablePropertyReference0Impl(time4) { // from class: kotlinx.datetime.format.DateTimeComponents$second$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteLocalTime) this.receiver).getSecond();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteLocalTime) this.receiver).setSecond((Integer) obj);
            }
        });
        contents.getOffset();
        final IncompleteUtcOffset offset = contents.getOffset();
        this.offsetHours = new TwoDigitNumber(new MutablePropertyReference0Impl(offset) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetHours$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteUtcOffset) this.receiver).getTotalHoursAbs();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteUtcOffset) this.receiver).setTotalHoursAbs((Integer) obj);
            }
        });
        final IncompleteUtcOffset offset2 = contents.getOffset();
        this.offsetMinutesOfHour = new TwoDigitNumber(new MutablePropertyReference0Impl(offset2) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetMinutesOfHour$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteUtcOffset) this.receiver).getMinutesOfHour();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteUtcOffset) this.receiver).setMinutesOfHour((Integer) obj);
            }
        });
        final IncompleteUtcOffset offset3 = contents.getOffset();
        this.offsetSecondsOfMinute = new TwoDigitNumber(new MutablePropertyReference0Impl(offset3) { // from class: kotlinx.datetime.format.DateTimeComponents$offsetSecondsOfMinute$2
            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty5
            public Object get() {
                return ((IncompleteUtcOffset) this.receiver).getSecondsOfMinute();
            }

            @Override // p568kotlin.jvm.internal.MutablePropertyReference0Impl, p008A7.KProperty2
            public void set(Object obj) {
                ((IncompleteUtcOffset) this.receiver).setSecondsOfMinute((Integer) obj);
            }
        });
    }

    public final void setDateTimeOffset(LocalDateTime localDateTime, UtcOffsetJvm utcOffset) {
        Intrinsics3.m34267g(localDateTime, "localDateTime");
        Intrinsics3.m34267g(utcOffset, "utcOffset");
        setDateTime(localDateTime);
        setOffset(utcOffset);
    }

    public /* synthetic */ DateTimeComponents(DateTimeComponentsContents dateTimeComponentsContents, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            dateTimeComponentsContents = new DateTimeComponentsContents(null, null, null, null, 15, null);
        }
        this(dateTimeComponentsContents);
    }
}
