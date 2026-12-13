package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.LocalDate;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalDateFormatKt$ISO_DATE$2 extends Lambda implements InterfaceC10177a<DateTimeFormat<LocalDate>> {
    public static final LocalDateFormatKt$ISO_DATE$2 INSTANCE = new LocalDateFormatKt$ISO_DATE$2();

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateFormatKt$ISO_DATE$2$1 */
    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93591 extends Lambda implements Function1<DateTimeFormatBuilder.WithDate, Unit> {
        public static final C93591 INSTANCE = new C93591();

        public C93591() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDate withDate) {
            invoke2(withDate);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDate build) {
            Intrinsics3.m34267g(build, "$this$build");
            DateTimeFormatBuilder.WithDate.DefaultImpls.year$default(build, null, 1, null);
            DateTimeFormatBuilder3.m41030char(build, CoreConstants.DASH_CHAR);
            DateTimeFormatBuilder.WithDate.DefaultImpls.monthNumber$default(build, null, 1, null);
            DateTimeFormatBuilder3.m41030char(build, CoreConstants.DASH_CHAR);
            DateTimeFormatBuilder.WithDate.DefaultImpls.dayOfMonth$default(build, null, 1, null);
        }
    }

    public LocalDateFormatKt$ISO_DATE$2() {
        super(0);
    }

    @Override // p488t7.InterfaceC10177a
    public final DateTimeFormat<LocalDate> invoke() {
        return LocalDateFormat.INSTANCE.build(C93591.INSTANCE);
    }
}
