package kotlinx.datetime.format;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Lkotlinx/datetime/format/UtcOffsetFormat;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2 extends Lambda implements InterfaceC10177a<UtcOffsetFormat> {
    public static final UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2 INSTANCE = new UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2();

    /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2$1 */
    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93661 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
        public static final C93661 INSTANCE = new C93661();

        public C93661() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
            invoke2(withUtcOffset);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithUtcOffset build) {
            Intrinsics3.m34267g(build, "$this$build");
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetHours$default(build, null, 1, null);
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetMinutesOfHour$default(build, null, 1, null);
        }
    }

    public UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2() {
        super(0);
    }

    @Override // p488t7.InterfaceC10177a
    public final UtcOffsetFormat invoke() {
        return UtcOffsetFormat.INSTANCE.build(C93661.INSTANCE);
    }
}
