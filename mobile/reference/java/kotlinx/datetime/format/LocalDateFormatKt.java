package kotlinx.datetime.format;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.internal.format.BasicFormatStructure;
import kotlinx.datetime.internal.toKotlinCode;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0004H\u0002¢\u0006\u0004\b\u0002\u0010\u0005\u001a'\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0015\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u00178@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lkotlinx/datetime/format/MonthNames;", "", "toKotlinCode", "(Lkotlinx/datetime/format/MonthNames;)Ljava/lang/String;", "Lkotlinx/datetime/format/DayOfWeekNames;", "(Lkotlinx/datetime/format/DayOfWeekNames;)Ljava/lang/String;", "T", "field", Action.NAME_ATTRIBUTE, "requireParsedField", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", "Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;", "Lkotlinx/datetime/format/Padding;", "padding", "Le7/E;", "yearOfEra", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;Lkotlinx/datetime/format/Padding;)V", "", "baseYear", "yearOfEraTwoDigits", "(Lkotlinx/datetime/format/DateTimeFormatBuilder$WithDate;I)V", "YEAR_OF_ERA_COMMENT", "Ljava/lang/String;", "Lkotlinx/datetime/format/DateTimeFormat;", "Lkotlinx/datetime/LocalDate;", "ISO_DATE$delegate", "Le7/g;", "getISO_DATE", "()Lkotlinx/datetime/format/DateTimeFormat;", "ISO_DATE", "ISO_DATE_BASIC$delegate", "getISO_DATE_BASIC", "ISO_DATE_BASIC", "Lkotlinx/datetime/format/IncompleteLocalDate;", "emptyIncompleteLocalDate", "Lkotlinx/datetime/format/IncompleteLocalDate;", "kotlinx-datetime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class LocalDateFormatKt {
    private static final String YEAR_OF_ERA_COMMENT = " /** TODO: the original format had an `y` directive, so the behavior is different on years earlier than 1 AD. See the [kotlinx.datetime.format.byUnicodePattern] documentation for details. */";
    private static final Lazy5 ISO_DATE$delegate = LazyJVM.m27662b(LocalDateFormatKt$ISO_DATE$2.INSTANCE);
    private static final Lazy5 ISO_DATE_BASIC$delegate = LazyJVM.m27662b(LocalDateFormatKt$ISO_DATE_BASIC$2.INSTANCE);
    private static final IncompleteLocalDate emptyIncompleteLocalDate = new IncompleteLocalDate(null, null, null, null, null, 31, null);

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$1 */
    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C93611 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final C93611 INSTANCE = new C93611();

        public C93611() {
            super(1, toKotlinCode.class, "toKotlinCode", "toKotlinCode(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final String invoke(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            return toKotlinCode.toKotlinCode(p10);
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.format.LocalDateFormatKt$toKotlinCode$2 */
    /* JADX INFO: compiled from: LocalDateFormat.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C93622 extends FunctionReferenceImpl implements Function1<String, String> {
        public static final C93622 INSTANCE = new C93622();

        public C93622() {
            super(1, toKotlinCode.class, "toKotlinCode", "toKotlinCode(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final String invoke(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            return toKotlinCode.toKotlinCode(p10);
        }
    }

    public static final DateTimeFormat<LocalDate> getISO_DATE() {
        return (DateTimeFormat) ISO_DATE$delegate.getValue();
    }

    public static final DateTimeFormat<LocalDate> getISO_DATE_BASIC() {
        return (DateTimeFormat) ISO_DATE_BASIC$delegate.getValue();
    }

    public static final <T> T requireParsedField(T t10, String name) {
        Intrinsics3.m34267g(name, "name");
        if (t10 != null) {
            return t10;
        }
        throw new DateTimeFormatException("Can not create a " + name + " from the given input: the field " + name + " is missing");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toKotlinCode(MonthNames monthNames) {
        List<String> names = monthNames.getNames();
        MonthNames.Companion companion = MonthNames.INSTANCE;
        if (Intrinsics3.m34262b(names, companion.getENGLISH_FULL().getNames())) {
            return "MonthNames.ENGLISH_FULL";
        }
        if (!Intrinsics3.m34262b(names, companion.getENGLISH_ABBREVIATED().getNames())) {
            return _Collections.m28223u0(monthNames.getNames(), ", ", "MonthNames(", ")", 0, null, C93611.INSTANCE, 24, null);
        }
        return "MonthNames.ENGLISH_ABBREVIATED";
    }

    public static final void yearOfEra(DateTimeFormatBuilder.WithDate withDate, DateTimeFormat5 padding) {
        Intrinsics3.m34267g(withDate, "<this>");
        Intrinsics3.m34267g(padding, "padding");
        if (withDate instanceof AbstractWithDateBuilder) {
            ((AbstractWithDateBuilder) withDate).addFormatStructureForDate(new BasicFormatStructure(new YearDirective(padding, true)));
        }
    }

    public static final void yearOfEraTwoDigits(DateTimeFormatBuilder.WithDate withDate, int i10) {
        Intrinsics3.m34267g(withDate, "<this>");
        if (withDate instanceof AbstractWithDateBuilder) {
            ((AbstractWithDateBuilder) withDate).addFormatStructureForDate(new BasicFormatStructure(new ReducedYearDirective(i10, true)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toKotlinCode(DayOfWeekNames dayOfWeekNames) {
        List<String> names = dayOfWeekNames.getNames();
        DayOfWeekNames.Companion companion = DayOfWeekNames.INSTANCE;
        if (Intrinsics3.m34262b(names, companion.getENGLISH_FULL().getNames())) {
            return "DayOfWeekNames.ENGLISH_FULL";
        }
        if (!Intrinsics3.m34262b(names, companion.getENGLISH_ABBREVIATED().getNames())) {
            return _Collections.m28223u0(dayOfWeekNames.getNames(), ", ", "DayOfWeekNames(", ")", 0, null, C93622.INSTANCE, 24, null);
        }
        return "DayOfWeekNames.ENGLISH_ABBREVIATED";
    }
}
