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
public final class DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
    public static final DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1 INSTANCE = new DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1();

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$1 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64481 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64481 INSTANCE = new C64481();

        public C64481() {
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
            DateTimeFormatBuilder3.m26555char(alternativeParsing, 't');
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$2 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64492 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64492 INSTANCE = new C64492();

        public C64492() {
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
            DateTimeFormatBuilder3.m26555char(alternativeParsing, 'T');
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64503 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64503 INSTANCE = new C64503();

        public C64503() {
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
            DateTimeFormatBuilder3.m26555char(optional, CoreConstants.DOT);
            optional.secondFraction(1, 9);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$4 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64514 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64514 INSTANCE = new C64514();

        public C64514() {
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
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetHours$default(alternativeParsing, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Lm6/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64525 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C64525 INSTANCE = new C64525();

        public C64525() {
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
            alternativeParsing.offset(UtcOffsetJvm.Formats.INSTANCE.getISO());
        }
    }

    public DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1() {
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
        Format.date(LocalDateFormatKt.getISO_DATE());
        DateTimeFormatBuilder3.alternativeParsing(Format, new Function1[]{C64481.INSTANCE}, C64492.INSTANCE);
        DateTimeFormatBuilder.WithTime.DefaultImpls.hour$default(Format, null, 1, null);
        DateTimeFormatBuilder3.m26555char(Format, CoreConstants.COLON_CHAR);
        DateTimeFormatBuilder.WithTime.DefaultImpls.minute$default(Format, null, 1, null);
        DateTimeFormatBuilder3.m26555char(Format, CoreConstants.COLON_CHAR);
        DateTimeFormatBuilder.WithTime.DefaultImpls.second$default(Format, null, 1, null);
        DateTimeFormatBuilder3.optional$default(Format, null, C64503.INSTANCE, 1, null);
        DateTimeFormatBuilder3.alternativeParsing(Format, new Function1[]{C64514.INSTANCE}, C64525.INSTANCE);
    }
}
