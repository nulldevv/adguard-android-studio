package kotlinx.datetime.format;

import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2, reason: use source file name */
/* JADX INFO: compiled from: LocalDateTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Lkotlinx/datetime/format/LocalDateTimeFormat;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalDateTimeFormat6 extends Lambda implements InterfaceC10177a<LocalDateTimeFormat> {
    public static final LocalDateTimeFormat6 INSTANCE = new LocalDateTimeFormat6();

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1 */
    /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93631 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
        public static final C93631 INSTANCE = new C93631();

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTime withDateTime) {
                invoke2(withDateTime);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithDateTime alternativeParsing) {
                Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
                DateTimeFormatBuilder3.m41030char(alternativeParsing, 't');
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateTimeFormatKt$ISO_DATETIME$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: LocalDateTimeFormat.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTime, Unit> {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            public AnonymousClass2() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTime withDateTime) {
                invoke2(withDateTime);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithDateTime alternativeParsing) {
                Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
                DateTimeFormatBuilder3.m41030char(alternativeParsing, 'T');
            }
        }

        public C93631() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTime withDateTime) {
            invoke2(withDateTime);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTime build) {
            Intrinsics3.m34267g(build, "$this$build");
            build.date(LocalDateFormatKt.getISO_DATE());
            DateTimeFormatBuilder3.alternativeParsing(build, new Function1[]{AnonymousClass1.INSTANCE}, AnonymousClass2.INSTANCE);
            build.time(LocalTimeFormatKt.getISO_TIME());
        }
    }

    public LocalDateTimeFormat6() {
        super(0);
    }

    @Override // p488t7.InterfaceC10177a
    public final LocalDateTimeFormat invoke() {
        return LocalDateTimeFormat.INSTANCE.build(C93631.INSTANCE);
    }
}
