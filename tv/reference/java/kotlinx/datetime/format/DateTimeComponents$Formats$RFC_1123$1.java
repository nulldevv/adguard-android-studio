package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.UtcOffsetJvm;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DateTimeComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
public final class DateTimeComponents$Formats$RFC_1123$1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
    public static final DateTimeComponents$Formats$RFC_1123$1 INSTANCE = new DateTimeComponents$Formats$RFC_1123$1();

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$1 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64531 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64531 INSTANCE = new C64531();

        public C64531() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$2 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64542 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64542 INSTANCE = new C64542();

        public C64542() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
            alternativeParsing.dayOfWeek(DayOfWeekNames.INSTANCE.getENGLISH_ABBREVIATED());
            alternativeParsing.chars(", ");
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$3 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64553 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64553 INSTANCE = new C64553();

        public C64553() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents optional) {
            Intrinsics.m19859f(optional, "$this$optional");
            DateTimeFormatBuilder3.m26555char(optional, CoreConstants.COLON_CHAR);
            DateTimeFormatBuilder.WithTime.DefaultImpls.second$default(optional, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$4 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64564 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64564 INSTANCE = new C64564();

        public C64564() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
            alternativeParsing.chars("UT");
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$5 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64575 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64575 INSTANCE = new C64575();

        public C64575() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
            alternativeParsing.chars("Z");
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64586 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64586 INSTANCE = new C64586();

        /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$RFC_1123$1$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: DateTimeComponents.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
                invoke2(withDateTimeComponents);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents optional) {
                Intrinsics.m19859f(optional, "$this$optional");
                optional.offset(UtcOffsetJvm.Formats.INSTANCE.getFOUR_DIGITS());
            }
        }

        public C64586() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics.m19859f(alternativeParsing, "$this$alternativeParsing");
            DateTimeFormatBuilder3.optional(alternativeParsing, "GMT", AnonymousClass1.INSTANCE);
        }
    }

    public DateTimeComponents$Formats$RFC_1123$1() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
        invoke2(withDateTimeComponents);
        return Unit.f18551a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents Format) {
        Intrinsics.m19859f(Format, "$this$Format");
        DateTimeFormatBuilder3.alternativeParsing(Format, new Function1[]{C64531.INSTANCE}, C64542.INSTANCE);
        Format.dayOfMonth(DateTimeFormat5.NONE);
        DateTimeFormatBuilder3.m26555char(Format, ' ');
        Format.monthName(MonthNames.INSTANCE.getENGLISH_ABBREVIATED());
        DateTimeFormatBuilder3.m26555char(Format, ' ');
        DateTimeFormatBuilder.WithDate.DefaultImpls.year$default(Format, null, 1, null);
        DateTimeFormatBuilder3.m26555char(Format, ' ');
        DateTimeFormatBuilder.WithTime.DefaultImpls.hour$default(Format, null, 1, null);
        DateTimeFormatBuilder3.m26555char(Format, CoreConstants.COLON_CHAR);
        DateTimeFormatBuilder.WithTime.DefaultImpls.minute$default(Format, null, 1, null);
        DateTimeFormatBuilder3.optional$default(Format, null, C64553.INSTANCE, 1, null);
        Format.chars(" ");
        DateTimeFormatBuilder3.alternativeParsing(Format, new Function1[]{C64564.INSTANCE, C64575.INSTANCE}, C64586.INSTANCE);
    }
}
