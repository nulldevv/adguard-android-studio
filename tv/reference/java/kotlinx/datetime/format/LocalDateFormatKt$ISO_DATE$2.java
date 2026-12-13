package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.LocalDate;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class LocalDateFormatKt$ISO_DATE$2 extends Lambda implements InterfaceC0107a<DateTimeFormat<LocalDate>> {
    public static final LocalDateFormatKt$ISO_DATE$2 INSTANCE = new LocalDateFormatKt$ISO_DATE$2();

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1 */
    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64601 extends Lambda implements Function1<DateTimeFormatBuilder.WithDate, Unit> {
        public static final C64601 INSTANCE = new C64601();

        public C64601() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDate withDate) {
            invoke2(withDate);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDate build) {
            Intrinsics.m19859f(build, "$this$build");
            DateTimeFormatBuilder.WithDate.DefaultImpls.year$default(build, null, 1, null);
            DateTimeFormatBuilder3.m26555char(build, CoreConstants.DASH_CHAR);
            DateTimeFormatBuilder.WithDate.DefaultImpls.monthNumber$default(build, null, 1, null);
            DateTimeFormatBuilder3.m26555char(build, CoreConstants.DASH_CHAR);
            DateTimeFormatBuilder.WithDate.DefaultImpls.dayOfMonth$default(build, null, 1, null);
        }
    }

    public LocalDateFormatKt$ISO_DATE$2() {
        super(0);
    }

    @Override // p016B6.InterfaceC0107a
    public final DateTimeFormat<LocalDate> invoke() {
        return LocalDateFormat.INSTANCE.build(C64601.INSTANCE);
    }
}
