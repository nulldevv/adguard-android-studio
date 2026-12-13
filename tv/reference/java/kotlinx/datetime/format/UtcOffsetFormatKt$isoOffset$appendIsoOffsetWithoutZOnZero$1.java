package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
    final /* synthetic */ WhenToOutput $outputSecond;
    final /* synthetic */ boolean $useSeparator;

    /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1$1 */
    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64711 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
        final /* synthetic */ boolean $useSeparator;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C64711(boolean z9) {
            super(1);
            this.$useSeparator = z9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
            invoke2(withUtcOffset);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithUtcOffset outputIfNeeded) {
            Intrinsics.m19859f(outputIfNeeded, "$this$outputIfNeeded");
            if (this.$useSeparator) {
                DateTimeFormatBuilder3.m26555char(outputIfNeeded, CoreConstants.COLON_CHAR);
            }
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetSecondsOfMinute$default(outputIfNeeded, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1(boolean z9, WhenToOutput whenToOutput) {
        super(1);
        this.$useSeparator = z9;
        this.$outputSecond = whenToOutput;
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
        invoke2(withUtcOffset);
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DateTimeFormatBuilder.WithUtcOffset outputIfNeeded) {
        Intrinsics.m19859f(outputIfNeeded, "$this$outputIfNeeded");
        if (this.$useSeparator) {
            DateTimeFormatBuilder3.m26555char(outputIfNeeded, CoreConstants.COLON_CHAR);
        }
        DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetMinutesOfHour$default(outputIfNeeded, null, 1, null);
        UtcOffsetFormatKt.outputIfNeeded(outputIfNeeded, this.$outputSecond, new C64711(this.$useSeparator));
    }
}
