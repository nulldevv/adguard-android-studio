package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "Lkotlinx/datetime/format/LocalTimeFormat;", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class LocalTimeFormatKt$ISO_TIME$2 extends Lambda implements InterfaceC0107a<LocalTimeFormat> {
    public static final LocalTimeFormatKt$ISO_TIME$2 INSTANCE = new LocalTimeFormatKt$ISO_TIME$2();

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1 */
    /* JADX INFO: compiled from: LocalTimeFormat.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64651 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
        public static final C64651 INSTANCE = new C64651();

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: LocalTimeFormat.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithTime alternativeParsing) {
                Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                invoke2(withTime);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: LocalTimeFormat.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
            public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

            /* JADX INFO: renamed from: kotlinx.datetime.format.LocalTimeFormatKt$ISO_TIME$2$1$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: LocalTimeFormat.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithTime;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithTime, Unit> {
                public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

                public AnonymousClass1() {
                    super(1);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                    invoke2(withTime);
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(DateTimeFormatBuilder.WithTime optional) {
                    Intrinsics.m19859f(optional, "$this$optional");
                    DateTimeFormatBuilder3.m26555char(optional, CoreConstants.DOT);
                    optional.secondFraction(1, 9);
                }
            }

            public AnonymousClass2() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
                invoke2(withTime);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithTime alternativeParsing) {
                Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
                DateTimeFormatBuilder3.m26555char(alternativeParsing, CoreConstants.COLON_CHAR);
                DateTimeFormatBuilder.WithTime.DefaultImpls.second$default(alternativeParsing, null, 1, null);
                DateTimeFormatBuilder3.optional$default(alternativeParsing, null, AnonymousClass1.INSTANCE, 1, null);
            }
        }

        public C64651() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithTime withTime) {
            invoke2(withTime);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithTime build) {
            Intrinsics.m19859f(build, "$this$build");
            DateTimeFormatBuilder.WithTime.DefaultImpls.hour$default(build, null, 1, null);
            DateTimeFormatBuilder3.m26555char(build, CoreConstants.COLON_CHAR);
            DateTimeFormatBuilder.WithTime.DefaultImpls.minute$default(build, null, 1, null);
            DateTimeFormatBuilder3.alternativeParsing(build, new Function1[]{AnonymousClass1.INSTANCE}, AnonymousClass2.INSTANCE);
        }
    }

    public LocalTimeFormatKt$ISO_TIME$2() {
        super(0);
    }

    @Override // p016B6.InterfaceC0107a
    public final LocalTimeFormat invoke() {
        return LocalTimeFormat.INSTANCE.build(C64651.INSTANCE);
    }
}
