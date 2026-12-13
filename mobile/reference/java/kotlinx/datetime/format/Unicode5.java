package kotlinx.datetime.format;

import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.format.UnicodeKt$byUnicodePattern$rec$3, reason: use source file name */
/* JADX INFO: compiled from: Unicode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormatBuilder;", "Le7/E;", "invoke", "(Lkotlinx/datetime/format/DateTimeFormatBuilder;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
public final class Unicode5 extends Lambda implements Function1<DateTimeFormatBuilder, Unit> {
    final /* synthetic */ Unicode2 $format;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Unicode5(Unicode2 unicode2) {
        super(1);
        this.$format = unicode2;
    }

    @Override // p568kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DateTimeFormatBuilder dateTimeFormatBuilder) {
        invoke2(dateTimeFormatBuilder);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DateTimeFormatBuilder alternativeParsing) {
        Intrinsics3.m34267g(alternativeParsing, "$this$alternativeParsing");
        Unicode3.byUnicodePattern$rec(alternativeParsing, ((Unicode2.OptionalGroup) this.$format).getFormat());
    }
}
