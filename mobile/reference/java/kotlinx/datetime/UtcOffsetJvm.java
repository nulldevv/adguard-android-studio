package kotlinx.datetime;

import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import kotlinx.datetime.descriptors.TimeZoneSerializers3;
import kotlinx.datetime.format.DateTimeFormat;
import kotlinx.datetime.format.DateTimeFormatBuilder;
import kotlinx.datetime.format.UtcOffsetFormat;
import kotlinx.datetime.format.UtcOffsetFormatKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.UtcOffset, reason: use source file name */
/* JADX INFO: compiled from: UtcOffsetJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/UtcOffset;", "", "zoneOffset", "Ljava/time/ZoneOffset;", "(Ljava/time/ZoneOffset;)V", "totalSeconds", "", "getTotalSeconds", "()I", "getZoneOffset$kotlinx_datetime", "()Ljava/time/ZoneOffset;", "equals", "", "other", "hashCode", "toString", "", "Companion", "Formats", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
@Serializable(with = TimeZoneSerializers3.class)
public final class UtcOffsetJvm {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final UtcOffsetJvm ZERO;
    private final ZoneOffset zoneOffset;

    /* JADX INFO: renamed from: kotlinx.datetime.UtcOffset$Companion, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UtcOffsetJvm.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\t\u0010\rJ'\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lkotlinx/datetime/UtcOffset$Companion;", "", "<init>", "()V", "", "input", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/UtcOffset;", "format", "parse", "(Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;)Lkotlinx/datetime/UtcOffset;", "", "offsetString", "(Ljava/lang/String;)Lkotlinx/datetime/UtcOffset;", "Lkotlin/Function1;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Le7/E;", "block", "Format", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/serialization/KSerializer;", "serializer", "()Lkotlinx/serialization/KSerializer;", "ZERO", "Lkotlinx/datetime/UtcOffset;", "getZERO", "()Lkotlinx/datetime/UtcOffset;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UtcOffsetJvm parse$default(Companion companion, CharSequence charSequence, DateTimeFormat dateTimeFormat, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                dateTimeFormat = UtcOffset2.getIsoUtcOffsetFormat();
            }
            return companion.parse(charSequence, dateTimeFormat);
        }

        public final DateTimeFormat<UtcOffsetJvm> Format(Function1<? super DateTimeFormatBuilder.WithUtcOffset, Unit> block) {
            Intrinsics3.m34267g(block, "block");
            return UtcOffsetFormat.INSTANCE.build(block);
        }

        public final UtcOffsetJvm getZERO() {
            return UtcOffsetJvm.ZERO;
        }

        public final UtcOffsetJvm parse(CharSequence input, DateTimeFormat<UtcOffsetJvm> format) {
            Intrinsics3.m34267g(input, "input");
            Intrinsics3.m34267g(format, "format");
            Formats formats = Formats.INSTANCE;
            if (format == formats.getISO()) {
                DateTimeFormatter isoFormat = UtcOffsetJvm2.getIsoFormat();
                Intrinsics3.m34266f(isoFormat, "access$getIsoFormat(...)");
                return UtcOffsetJvm2.parseWithFormat(input, isoFormat);
            }
            if (format == formats.getISO_BASIC()) {
                DateTimeFormatter isoBasicFormat = UtcOffsetJvm2.getIsoBasicFormat();
                Intrinsics3.m34266f(isoBasicFormat, "access$getIsoBasicFormat(...)");
                return UtcOffsetJvm2.parseWithFormat(input, isoBasicFormat);
            }
            if (format != formats.getFOUR_DIGITS()) {
                return format.parse(input);
            }
            DateTimeFormatter fourDigitsFormat = UtcOffsetJvm2.getFourDigitsFormat();
            Intrinsics3.m34266f(fourDigitsFormat, "access$getFourDigitsFormat(...)");
            return UtcOffsetJvm2.parseWithFormat(input, fourDigitsFormat);
        }

        public final KSerializer<UtcOffsetJvm> serializer() {
            return TimeZoneSerializers3.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ UtcOffsetJvm parse(String offsetString) {
            Intrinsics3.m34267g(offsetString, "offsetString");
            return parse$default(this, offsetString, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.UtcOffset$Formats */
    /* JADX INFO: compiled from: UtcOffsetJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, m34209d2 = {"Lkotlinx/datetime/UtcOffset$Formats;", "", "()V", "FOUR_DIGITS", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/UtcOffset;", "getFOUR_DIGITS", "()Lkotlinx/datetime/format/DateTimeFormat;", "ISO", "getISO", "ISO_BASIC", "getISO_BASIC", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Formats {
        public static final Formats INSTANCE = new Formats();

        private Formats() {
        }

        public final DateTimeFormat<UtcOffsetJvm> getFOUR_DIGITS() {
            return UtcOffsetFormatKt.getFOUR_DIGIT_OFFSET();
        }

        public final DateTimeFormat<UtcOffsetJvm> getISO() {
            return UtcOffsetFormatKt.getISO_OFFSET();
        }

        public final DateTimeFormat<UtcOffsetJvm> getISO_BASIC() {
            return UtcOffsetFormatKt.getISO_OFFSET_BASIC();
        }
    }

    static {
        ZoneOffset UTC = ZoneOffset.UTC;
        Intrinsics3.m34266f(UTC, "UTC");
        ZERO = new UtcOffsetJvm(UTC);
    }

    public UtcOffsetJvm(ZoneOffset zoneOffset) {
        Intrinsics3.m34267g(zoneOffset, "zoneOffset");
        this.zoneOffset = zoneOffset;
    }

    public boolean equals(Object other) {
        return (other instanceof UtcOffsetJvm) && Intrinsics3.m34262b(this.zoneOffset, ((UtcOffsetJvm) other).zoneOffset);
    }

    public final int getTotalSeconds() {
        return this.zoneOffset.getTotalSeconds();
    }

    /* JADX INFO: renamed from: getZoneOffset$kotlinx_datetime, reason: from getter */
    public final ZoneOffset getZoneOffset() {
        return this.zoneOffset;
    }

    public int hashCode() {
        return this.zoneOffset.hashCode();
    }

    public String toString() {
        String string = this.zoneOffset.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
