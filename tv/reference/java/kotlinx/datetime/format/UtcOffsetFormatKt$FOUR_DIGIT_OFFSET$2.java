package kotlinx.datetime.format;

import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Lkotlinx/datetime/format/UtcOffsetFormat;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2 extends Lambda implements InterfaceC0107a<UtcOffsetFormat> {
    public static final UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2 INSTANCE = new UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2();

    /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1 */
    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64671 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
        public static final C64671 INSTANCE = new C64671();

        public C64671() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
            invoke2(withUtcOffset);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithUtcOffset build) {
            Intrinsics.m19859f(build, "$this$build");
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetHours$default(build, null, 1, null);
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetMinutesOfHour$default(build, null, 1, null);
        }
    }

    public UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2() {
        super(0);
    }

    @Override // p016B6.InterfaceC0107a
    public final UtcOffsetFormat invoke() {
        return UtcOffsetFormat.INSTANCE.build(C64671.INSTANCE);
    }
}
