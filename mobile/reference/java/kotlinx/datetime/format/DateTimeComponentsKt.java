package kotlinx.datetime.format;

import kotlinx.datetime.internal.format.FieldSpec5;
import kotlinx.datetime.internal.format.FieldSpec6;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: DateTimeComponents.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u000b\u001a\u00020\u0001*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u000b\u0010\f\"&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0013\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/format/DateTimeComponents;", "Lkotlin/Function1;", "Le7/E;", "block", "", "format", "(Lkotlinx/datetime/format/DateTimeFormat;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lkotlinx/datetime/format/DateTimeComponents$Companion;", "", "input", "parse", "(Lkotlinx/datetime/format/DateTimeComponents$Companion;Ljava/lang/CharSequence;Lkotlinx/datetime/format/DateTimeFormat;)Lkotlinx/datetime/format/DateTimeComponents;", "Lkotlinx/datetime/internal/format/GenericFieldSpec;", "Lkotlinx/datetime/format/DateTimeComponentsContents;", "timeZoneField", "Lkotlinx/datetime/internal/format/GenericFieldSpec;", "getTimeZoneField", "()Lkotlinx/datetime/internal/format/GenericFieldSpec;", "emptyDateTimeComponentsContents", "Lkotlinx/datetime/format/DateTimeComponentsContents;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DateTimeComponentsKt {
    private static final FieldSpec5<DateTimeComponentsContents, String> timeZoneField = new FieldSpec5<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateTimeComponentsKt$timeZoneField$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((DateTimeComponentsContents) obj).getTimeZoneId();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((DateTimeComponentsContents) obj).setTimeZoneId((String) obj2);
        }
    }), null, null, null, 14, null);
    private static final DateTimeComponentsContents emptyDateTimeComponentsContents = new DateTimeComponentsContents(null, null, null, null, 15, null);

    /* JADX WARN: Multi-variable type inference failed */
    public static final String format(DateTimeFormat<DateTimeComponents> dateTimeFormat, Function1<? super DateTimeComponents, Unit> block) {
        Intrinsics3.m34267g(dateTimeFormat, "<this>");
        Intrinsics3.m34267g(block, "block");
        DateTimeComponents dateTimeComponents = new DateTimeComponents(null, 1, 0 == true ? 1 : 0);
        block.invoke(dateTimeComponents);
        return dateTimeFormat.format(dateTimeComponents);
    }

    public static final FieldSpec5<DateTimeComponentsContents, String> getTimeZoneField() {
        return timeZoneField;
    }

    public static final DateTimeComponents parse(DateTimeComponents.Companion companion, CharSequence input, DateTimeFormat<DateTimeComponents> format) {
        Intrinsics3.m34267g(companion, "<this>");
        Intrinsics3.m34267g(input, "input");
        Intrinsics3.m34267g(format, "format");
        return format.parse(input);
    }
}
