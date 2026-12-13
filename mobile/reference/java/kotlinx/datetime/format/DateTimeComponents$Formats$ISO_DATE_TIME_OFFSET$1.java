package kotlinx.datetime.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.UtcOffsetJvm;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DateTimeComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
    public static final DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1 INSTANCE = new DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1();

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$1 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93471 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C93471 INSTANCE = new C93471();

        public C93471() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
            DateTimeFormatBuilder3.m41030char(alternativeParsing, 't');
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$2 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93482 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C93482 INSTANCE = new C93482();

        public C93482() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
            DateTimeFormatBuilder3.m41030char(alternativeParsing, 'T');
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$3 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93493 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C93493 INSTANCE = new C93493();

        public C93493() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents optional) {
            Intrinsics3.m34267g(optional, "$this$optional");
            DateTimeFormatBuilder3.m41030char(optional, CoreConstants.DOT);
            optional.secondFraction(1, 9);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$4 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93504 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C93504 INSTANCE = new C93504();

        public C93504() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
            DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetHours$default(alternativeParsing, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1$5 */
    /* JADX INFO: compiled from: DateTimeComponents.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDateTimeComponents;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93515 extends Lambda implements Function1<DateTimeFormatBuilder.WithDateTimeComponents, Unit> {
        public static final C93515 INSTANCE = new C93515();

        public C93515() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
            invoke2(withDateTimeComponents);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents alternativeParsing) {
            Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
            alternativeParsing.offset(UtcOffsetJvm.Formats.INSTANCE.getISO());
        }
    }

    public DateTimeComponents$Formats$ISO_DATE_TIME_OFFSET$1() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithDateTimeComponents withDateTimeComponents) {
        invoke2(withDateTimeComponents);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DateTimeFormatBuilder.WithDateTimeComponents Format) {
        Intrinsics3.m34267g(Format, "$this$Format");
        Format.date(LocalDateFormatKt.getISO_DATE());
        DateTimeFormatBuilder3.alternativeParsing(Format, new Function1[]{C93471.INSTANCE}, C93482.INSTANCE);
        DateTimeFormatBuilder.WithTime.DefaultImpls.hour$default(Format, null, 1, null);
        DateTimeFormatBuilder3.m41030char(Format, CoreConstants.COLON_CHAR);
        DateTimeFormatBuilder.WithTime.DefaultImpls.minute$default(Format, null, 1, null);
        DateTimeFormatBuilder3.m41030char(Format, CoreConstants.COLON_CHAR);
        DateTimeFormatBuilder.WithTime.DefaultImpls.second$default(Format, null, 1, null);
        DateTimeFormatBuilder3.optional$default(Format, null, C93493.INSTANCE, 1, null);
        DateTimeFormatBuilder3.alternativeParsing(Format, new Function1[]{C93504.INSTANCE}, C93515.INSTANCE);
    }
}
