package kotlinx.datetime.format;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlinx.datetime.UtcOffsetJvm;
import kotlinx.datetime.internal.format.BasicFormatStructure;
import kotlinx.datetime.internal.format.FormatStructure;
import kotlinx.datetime.internal.format.SignedFormatStructure;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/AbstractWithOffsetBuilder;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Lkotlinx/datetime/internal/format/FormatStructure;", "Lkotlinx/datetime/format/UtcOffsetFieldContainer;", "structure", "Le7/E;", "addFormatStructureForOffset", "(Lkotlinx/datetime/internal/format/FormatStructure;)V", "Lkotlinx/datetime/format/Padding;", "padding", "offsetHours", "(Lkotlinx/datetime/format/Padding;)V", "offsetMinutesOfHour", "offsetSecondsOfMinute", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/UtcOffset;", "format", TypedValues.Cycle.S_WAVE_OFFSET, "(Lkotlinx/datetime/format/DateTimeFormat;)V", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface AbstractWithOffsetBuilder extends DateTimeFormatBuilder.WithUtcOffset {

    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static void offset(AbstractWithOffsetBuilder abstractWithOffsetBuilder, DateTimeFormat<UtcOffsetJvm> format) {
            Intrinsics3.m34267g(format, "format");
            if (format instanceof UtcOffsetFormat) {
                abstractWithOffsetBuilder.addFormatStructureForOffset(((UtcOffsetFormat) format).getActualFormat());
            }
        }

        public static void offsetHours(AbstractWithOffsetBuilder abstractWithOffsetBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithOffsetBuilder.addFormatStructureForOffset(new SignedFormatStructure(new BasicFormatStructure(new UtcOffsetWholeHoursDirective(padding)), true));
        }

        public static void offsetMinutesOfHour(AbstractWithOffsetBuilder abstractWithOffsetBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithOffsetBuilder.addFormatStructureForOffset(new BasicFormatStructure(new UtcOffsetMinuteOfHourDirective(padding)));
        }

        public static void offsetSecondsOfMinute(AbstractWithOffsetBuilder abstractWithOffsetBuilder, DateTimeFormat5 padding) {
            Intrinsics3.m34267g(padding, "padding");
            abstractWithOffsetBuilder.addFormatStructureForOffset(new BasicFormatStructure(new UtcOffsetSecondOfMinuteDirective(padding)));
        }
    }

    void addFormatStructureForOffset(FormatStructure<? super UtcOffsetFieldContainer> structure);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithUtcOffset
    void offset(DateTimeFormat<UtcOffsetJvm> format);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithUtcOffset
    void offsetHours(DateTimeFormat5 padding);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithUtcOffset
    void offsetMinutesOfHour(DateTimeFormat5 padding);

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithUtcOffset
    void offsetSecondsOfMinute(DateTimeFormat5 padding);
}
