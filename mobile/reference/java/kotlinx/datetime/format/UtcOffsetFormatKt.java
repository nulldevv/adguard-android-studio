package kotlinx.datetime.format;

import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: UtcOffsetFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000f\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001b\u0010\u0016\u001a\u00020\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u001b\u0010\u0019\u001a\u00020\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u001b\u0010\u001c\u001a\u00020\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder;", "T", "Lkotlinx/datetime/format/WhenToOutput;", "whenToOutput", "Lkotlin/Function1;", "Le7/E;", "format", "outputIfNeeded", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;Lkotlinx/datetime/format/WhenToOutput;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "", "zOnZero", "useSeparator", "outputMinute", "outputSecond", "isoOffset", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;ZZLkotlinx/datetime/format/WhenToOutput;Lkotlinx/datetime/format/WhenToOutput;)V", "Lkotlinx/datetime/format/UtcOffsetFormat;", "ISO_OFFSET$delegate", "Le7/g;", "getISO_OFFSET", "()Lkotlinx/datetime/format/UtcOffsetFormat;", "ISO_OFFSET", "ISO_OFFSET_BASIC$delegate", "getISO_OFFSET_BASIC", "ISO_OFFSET_BASIC", "FOUR_DIGIT_OFFSET$delegate", "getFOUR_DIGIT_OFFSET", "FOUR_DIGIT_OFFSET", "Lkotlinx/datetime/format/IncompleteUtcOffset;", "emptyIncompleteUtcOffset", "Lkotlinx/datetime/format/IncompleteUtcOffset;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class UtcOffsetFormatKt {
    private static final Lazy5 ISO_OFFSET$delegate = LazyJVM.m27662b(UtcOffsetFormatKt$ISO_OFFSET$2.INSTANCE);
    private static final Lazy5 ISO_OFFSET_BASIC$delegate = LazyJVM.m27662b(UtcOffsetFormatKt$ISO_OFFSET_BASIC$2.INSTANCE);
    private static final Lazy5 FOUR_DIGIT_OFFSET$delegate = LazyJVM.m27662b(UtcOffsetFormatKt$FOUR_DIGIT_OFFSET$2.INSTANCE);
    private static final IncompleteUtcOffset emptyIncompleteUtcOffset = new IncompleteUtcOffset(null, null, null, null, 15, null);

    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WhenToOutput.values().length];
            try {
                iArr[WhenToOutput.NEVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WhenToOutput.IF_NONZERO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WhenToOutput.ALWAYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2 */
    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93692 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
        final /* synthetic */ WhenToOutput $outputMinute;
        final /* synthetic */ WhenToOutput $outputSecond;
        final /* synthetic */ boolean $useSeparator;

        /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: UtcOffsetFormat.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class AnonymousClass1 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
                invoke2(withUtcOffset);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithUtcOffset alternativeParsing) {
                Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
                DateTimeFormatBuilder3.m41030char(alternativeParsing, 'z');
            }
        }

        /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$isoOffset$2$2, reason: invalid class name */
        /* JADX INFO: compiled from: UtcOffsetFormat.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithUtcOffset;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class AnonymousClass2 extends Lambda implements Function1<DateTimeFormatBuilder.WithUtcOffset, Unit> {
            final /* synthetic */ WhenToOutput $outputMinute;
            final /* synthetic */ WhenToOutput $outputSecond;
            final /* synthetic */ boolean $useSeparator;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(WhenToOutput whenToOutput, boolean z9, WhenToOutput whenToOutput2) {
                super(1);
                this.$outputMinute = whenToOutput;
                this.$useSeparator = z9;
                this.$outputSecond = whenToOutput2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
                invoke2(withUtcOffset);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateTimeFormatBuilder.WithUtcOffset alternativeParsing) {
                Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
                UtcOffsetFormatKt.isoOffset$appendIsoOffsetWithoutZOnZero(alternativeParsing, this.$outputMinute, this.$useSeparator, this.$outputSecond);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C93692(WhenToOutput whenToOutput, boolean z9, WhenToOutput whenToOutput2) {
            super(1);
            this.$outputMinute = whenToOutput;
            this.$useSeparator = z9;
            this.$outputSecond = whenToOutput2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder.WithUtcOffset withUtcOffset) {
            invoke2(withUtcOffset);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(DateTimeFormatBuilder.WithUtcOffset optional) {
            Intrinsics3.m34267g(optional, "$this$optional");
            DateTimeFormatBuilder3.alternativeParsing(optional, new Function1[]{AnonymousClass1.INSTANCE}, new AnonymousClass2(this.$outputMinute, this.$useSeparator, this.$outputSecond));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: kotlinx.datetime.format.UtcOffsetFormatKt$outputIfNeeded$1 */
    /* JADX INFO: compiled from: UtcOffsetFormat.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder;", "T", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93711<T> extends Lambda implements Function1<T, Unit> {
        final /* synthetic */ Function1<T, Unit> $format;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C93711(Function1<? super T, Unit> function1) {
            super(1);
            this.$format = function1;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke((DateTimeFormatBuilder) obj);
            return Unit.f31232a;
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)V */
        public final void invoke(DateTimeFormatBuilder optional) {
            Intrinsics3.m34267g(optional, "$this$optional");
            this.$format.invoke(optional);
        }
    }

    public static final UtcOffsetFormat getFOUR_DIGIT_OFFSET() {
        return (UtcOffsetFormat) FOUR_DIGIT_OFFSET$delegate.getValue();
    }

    public static final UtcOffsetFormat getISO_OFFSET() {
        return (UtcOffsetFormat) ISO_OFFSET$delegate.getValue();
    }

    public static final UtcOffsetFormat getISO_OFFSET_BASIC() {
        return (UtcOffsetFormat) ISO_OFFSET_BASIC$delegate.getValue();
    }

    public static final void isoOffset(DateTimeFormatBuilder.WithUtcOffset withUtcOffset, boolean z9, boolean z10, WhenToOutput outputMinute, WhenToOutput outputSecond) {
        Intrinsics3.m34267g(withUtcOffset, "<this>");
        Intrinsics3.m34267g(outputMinute, "outputMinute");
        Intrinsics3.m34267g(outputSecond, "outputSecond");
        if (outputMinute.compareTo(outputSecond) < 0) {
            throw new IllegalArgumentException("Seconds cannot be included without minutes".toString());
        }
        if (z9) {
            DateTimeFormatBuilder3.optional(withUtcOffset, "Z", new C93692(outputMinute, z10, outputSecond));
        } else {
            isoOffset$appendIsoOffsetWithoutZOnZero(withUtcOffset, outputMinute, z10, outputSecond);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void isoOffset$appendIsoOffsetWithoutZOnZero(DateTimeFormatBuilder.WithUtcOffset withUtcOffset, WhenToOutput whenToOutput, boolean z9, WhenToOutput whenToOutput2) {
        DateTimeFormatBuilder.WithUtcOffset.DefaultImpls.offsetHours$default(withUtcOffset, null, 1, null);
        outputIfNeeded(withUtcOffset, whenToOutput, new UtcOffsetFormatKt$isoOffset$appendIsoOffsetWithoutZOnZero$1(z9, whenToOutput2));
    }

    public static final <T extends DateTimeFormatBuilder> void outputIfNeeded(T t10, WhenToOutput whenToOutput, Function1<? super T, Unit> format) {
        Intrinsics3.m34267g(t10, "<this>");
        Intrinsics3.m34267g(whenToOutput, "whenToOutput");
        Intrinsics3.m34267g(format, "format");
        int i10 = WhenMappings.$EnumSwitchMapping$0[whenToOutput.ordinal()];
        if (i10 == 2) {
            DateTimeFormatBuilder3.optional$default(t10, null, new C93711(format), 1, null);
        } else {
            if (i10 != 3) {
                return;
            }
            format.invoke(t10);
        }
    }
}
