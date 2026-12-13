package kotlinx.datetime.format;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlinx.datetime.LocalTime;
import kotlinx.datetime.internal.format.Builder2;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import kotlinx.datetime.internal.format.FormatStructure;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/LocalTimeFormat;", "Lkotlinx/datetime/format/AbstractDateTimeFormat;", "Lkotlinx/datetime/LocalTime;", "Lkotlinx/datetime/format/IncompleteLocalTime;", "actualFormat", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", "Lkotlinx/datetime/format/TimeFieldContainer;", "(Lkotlinx/datetime/internal/format/CachedFormatStructure;)V", "getActualFormat", "()Lkotlinx/datetime/internal/format/CachedFormatStructure;", "emptyIntermediate", "getEmptyIntermediate", "()Lkotlinx/datetime/format/IncompleteLocalTime;", "intermediateFromValue", "value", "valueFromIntermediate", "intermediate", "Builder", "Companion", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalTimeFormat extends DateTimeFormat2<LocalTime, IncompleteLocalTime> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final CachedFormatStructure<TimeFieldContainer> actualFormat;

    /* JADX INFO: compiled from: LocalTimeFormat.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lkotlinx/datetime/format/LocalTimeFormat$Builder;", "Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/format/AbstractWithTimeBuilder;", "Lkotlinx/datetime/internal/format/AppendableFormatStructure;", "actualBuilder", "<init>", "(Lkotlinx/datetime/internal/format/AppendableFormatStructure;)V", "Lkotlinx/datetime/internal/format/FormatStructure;", "structure", "Le7/E;", "addFormatStructureForTime", "(Lkotlinx/datetime/internal/format/FormatStructure;)V", "createEmpty", "()Lkotlinx/datetime/format/LocalTimeFormat$Builder;", "Lkotlinx/datetime/internal/format/AppendableFormatStructure;", "getActualBuilder", "()Lkotlinx/datetime/internal/format/AppendableFormatStructure;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Builder implements DateTimeFormatBuilder2<TimeFieldContainer, Builder>, AbstractWithTimeBuilder {
        private final Builder2<TimeFieldContainer> actualBuilder;

        public Builder(Builder2<TimeFieldContainer> actualBuilder) {
            Intrinsics3.m34267g(actualBuilder, "actualBuilder");
            this.actualBuilder = actualBuilder;
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder
        public void addFormatStructureForTime(FormatStructure<? super TimeFieldContainer> structure) {
            Intrinsics3.m34267g(structure, "structure");
            getActualBuilder().add(structure);
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void amPmHour(DateTimeFormat5 dateTimeFormat5) {
            AbstractWithTimeBuilder.DefaultImpls.amPmHour(this, dateTimeFormat5);
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void amPmMarker(String str, String str2) {
            AbstractWithTimeBuilder.DefaultImpls.amPmMarker(this, str, str2);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder2
        public void appendAlternativeParsingImpl(Function1<? super Builder, Unit>[] function1Arr, Function1<? super Builder, Unit> function1) {
            DateTimeFormatBuilder2.DefaultImpls.appendAlternativeParsingImpl(this, function1Arr, function1);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder2
        public void appendOptionalImpl(String str, Function1<? super Builder, Unit> function1) {
            DateTimeFormatBuilder2.DefaultImpls.appendOptionalImpl(this, str, function1);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder2
        public CachedFormatStructure<TimeFieldContainer> build() {
            return DateTimeFormatBuilder2.DefaultImpls.build(this);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder2, kotlinx.datetime.format.DateTimeFormatBuilder
        public void chars(String str) {
            DateTimeFormatBuilder2.DefaultImpls.chars(this, str);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder2
        public Builder2<TimeFieldContainer> getActualBuilder() {
            return this.actualBuilder;
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void hour(DateTimeFormat5 dateTimeFormat5) {
            AbstractWithTimeBuilder.DefaultImpls.hour(this, dateTimeFormat5);
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void minute(DateTimeFormat5 dateTimeFormat5) {
            AbstractWithTimeBuilder.DefaultImpls.minute(this, dateTimeFormat5);
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void second(DateTimeFormat5 dateTimeFormat5) {
            AbstractWithTimeBuilder.DefaultImpls.second(this, dateTimeFormat5);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void secondFraction(int i10) {
            AbstractWithTimeBuilder.DefaultImpls.secondFraction(this, i10);
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void time(DateTimeFormat<LocalTime> dateTimeFormat) {
            AbstractWithTimeBuilder.DefaultImpls.time(this, dateTimeFormat);
        }

        @Override // kotlinx.datetime.format.DateTimeFormatBuilder2
        public Builder createEmpty() {
            return new Builder(new Builder2());
        }

        @Override // kotlinx.datetime.format.AbstractWithTimeBuilder, kotlinx.datetime.format.DateTimeFormatBuilder.WithTime
        public void secondFraction(int i10, int i11) {
            AbstractWithTimeBuilder.DefaultImpls.secondFraction(this, i10, i11);
        }
    }

    /* JADX INFO: compiled from: LocalTimeFormat.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lkotlinx/datetime/format/LocalTimeFormat$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Le7/E;", "block", "Lkotlinx/datetime/format/LocalTimeFormat;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "(Lkotlin/jvm/functions/Function1;)Lkotlinx/datetime/format/LocalTimeFormat;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        private Companion() {
        }

        public final LocalTimeFormat build(Function1<? super DateTimeFormatBuilder.WithTime, Unit> block) {
            Intrinsics3.m34267g(block, "block");
            Builder builder = new Builder(new Builder2());
            block.invoke(builder);
            return new LocalTimeFormat(builder.build());
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LocalTimeFormat(CachedFormatStructure<? super TimeFieldContainer> actualFormat) {
        super(null);
        Intrinsics3.m34267g(actualFormat, "actualFormat");
        this.actualFormat = actualFormat;
    }

    @Override // kotlinx.datetime.format.DateTimeFormat2
    public CachedFormatStructure<TimeFieldContainer> getActualFormat() {
        return this.actualFormat;
    }

    @Override // kotlinx.datetime.format.DateTimeFormat2
    public IncompleteLocalTime getEmptyIntermediate() {
        return LocalTimeFormatKt.emptyIncompleteLocalTime;
    }

    @Override // kotlinx.datetime.format.DateTimeFormat2
    public IncompleteLocalTime intermediateFromValue(LocalTime value) {
        Intrinsics3.m34267g(value, "value");
        IncompleteLocalTime incompleteLocalTime = new IncompleteLocalTime(null, null, null, null, null, null, 63, null);
        incompleteLocalTime.populateFrom(value);
        return incompleteLocalTime;
    }

    @Override // kotlinx.datetime.format.DateTimeFormat2
    public LocalTime valueFromIntermediate(IncompleteLocalTime intermediate) {
        Intrinsics3.m34267g(intermediate, "intermediate");
        return intermediate.toLocalTime();
    }
}
