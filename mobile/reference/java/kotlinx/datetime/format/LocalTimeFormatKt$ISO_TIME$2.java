package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "Lkotlinx/datetime/format/LocalTimeFormat;", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class LocalTimeFormatKt$ISO_TIME$2 extends Lambda implements InterfaceC10177a<LocalTimeFormat> {
    public static final LocalTimeFormatKt$ISO_TIME$2 INSTANCE = new LocalTimeFormatKt$ISO_TIME$2();

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1 */
    /* JADX INFO: compiled from: LocalTimeFormat.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93641 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
        public static final C93641 INSTANCE = new C93641();

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocalTimeFormat.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithTime alternativeParsing) {
                Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                invoke2(withTime);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: LocalTimeFormat.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: LocalTimeFormat.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                    invoke2(withTime);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DateTimeFormatBuilder.WithTime optional) {
                    Intrinsics3.m34267g(optional, "$this$optional");
                    DateTimeFormatBuilder3.m41030char(optional, CoreConstants.DOT);
                    optional.secondFraction(1, 9);
                }
            }

            public AnonymousClass2() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                invoke2(withTime);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithTime alternativeParsing) {
                Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
                DateTimeFormatBuilder3.m41030char(alternativeParsing, CoreConstants.COLON_CHAR);
                DateTimeFormatBuilder.WithTime.DefaultImpls.second$default(alternativeParsing, null, 1, null);
                DateTimeFormatBuilder3.optional$default(alternativeParsing, null, AnonymousClass1.INSTANCE, 1, null);
            }
        }

        public C93641() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
            invoke2(withTime);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithTime build) {
            Intrinsics3.m34267g(build, "$this$build");
            DateTimeFormatBuilder.WithTime.DefaultImpls.hour$default(build, null, 1, null);
            DateTimeFormatBuilder3.m41030char(build, CoreConstants.COLON_CHAR);
            DateTimeFormatBuilder.WithTime.DefaultImpls.minute$default(build, null, 1, null);
            DateTimeFormatBuilder3.alternativeParsing(build, new Function1[]{AnonymousClass1.INSTANCE}, AnonymousClass2.INSTANCE);
        }
    }

    public LocalTimeFormatKt$ISO_TIME$2() {
        super(0);
    }

    @Override // p488t7.InterfaceC10177a
    public final LocalTimeFormat invoke() {
        return LocalTimeFormat.INSTANCE.build(C93641.INSTANCE);
    }
}
