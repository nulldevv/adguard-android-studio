package kotlinx.datetime.format;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import kotlinx.datetime.format.DateTimeFormatBuilder2;
import kotlinx.datetime.internal.format.AlternativesParsing;
import kotlinx.datetime.internal.format.Builder2;
import kotlinx.datetime.internal.format.CachedFormatStructure;
import kotlinx.datetime.internal.format.ConstantFormatStructure;
import kotlinx.datetime.internal.format.Optional;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: kotlinx.datetime.format.AbstractDateTimeFormatBuilder, reason: use source file name */
/* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u00020\u0003J\u000f\u0010\u0004\u001a\u00028\u0001H&¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u000b\u001a\u00020\b2*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u00070\u0006\"\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m34209d2 = {"Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;", "Target", "ActualSelf", "Lkotlinx/datetime/format/DateTimeFormatBuilder;", "createEmpty", "()Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;", "", "Lkotlin/Function1;", "Le7/E;", "otherFormats", "mainFormat", "appendAlternativeParsingImpl", "([Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "onZero", "format", "appendOptionalImpl", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "value", "chars", "(Ljava/lang/String;)V", "Lkotlinx/datetime/internal/format/CachedFormatStructure;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lkotlinx/datetime/internal/format/CachedFormatStructure;", "Lkotlinx/datetime/internal/format/AppendableFormatStructure;", "getActualBuilder", "()Lkotlinx/datetime/internal/format/AppendableFormatStructure;", "actualBuilder", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DateTimeFormatBuilder2<Target, ActualSelf extends DateTimeFormatBuilder2<Target, ActualSelf>> extends DateTimeFormatBuilder {

    /* JADX INFO: renamed from: kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls */
    /* JADX INFO: compiled from: DateTimeFormatBuilder.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class DefaultImpls {
        public static <Target, ActualSelf extends DateTimeFormatBuilder2<Target, ActualSelf>> void appendAlternativeParsingImpl(DateTimeFormatBuilder2<Target, ActualSelf> dateTimeFormatBuilder2, Function1<? super ActualSelf, Unit>[] otherFormats, Function1<? super ActualSelf, Unit> mainFormat) {
            Intrinsics3.m34267g(otherFormats, "otherFormats");
            Intrinsics3.m34267g(mainFormat, "mainFormat");
            ArrayList arrayList = new ArrayList(otherFormats.length);
            for (Function1<? super ActualSelf, Unit> function1 : otherFormats) {
                DateTimeFormatBuilder2 dateTimeFormatBuilder2CreateEmpty = dateTimeFormatBuilder2.createEmpty();
                function1.invoke(dateTimeFormatBuilder2CreateEmpty);
                arrayList.add(dateTimeFormatBuilder2CreateEmpty.getActualBuilder().build());
            }
            DateTimeFormatBuilder2 dateTimeFormatBuilder2CreateEmpty2 = dateTimeFormatBuilder2.createEmpty();
            mainFormat.invoke(dateTimeFormatBuilder2CreateEmpty2);
            dateTimeFormatBuilder2.getActualBuilder().add(new AlternativesParsing(dateTimeFormatBuilder2CreateEmpty2.getActualBuilder().build(), arrayList));
        }

        public static <Target, ActualSelf extends DateTimeFormatBuilder2<Target, ActualSelf>> void appendOptionalImpl(DateTimeFormatBuilder2<Target, ActualSelf> dateTimeFormatBuilder2, String onZero, Function1<? super ActualSelf, Unit> format) {
            Intrinsics3.m34267g(onZero, "onZero");
            Intrinsics3.m34267g(format, "format");
            Builder2<Target> actualBuilder = dateTimeFormatBuilder2.getActualBuilder();
            DateTimeFormatBuilder2 dateTimeFormatBuilder2CreateEmpty = dateTimeFormatBuilder2.createEmpty();
            format.invoke(dateTimeFormatBuilder2CreateEmpty);
            Unit unit = Unit.f31232a;
            actualBuilder.add(new Optional(onZero, dateTimeFormatBuilder2CreateEmpty.getActualBuilder().build()));
        }

        public static <Target, ActualSelf extends DateTimeFormatBuilder2<Target, ActualSelf>> CachedFormatStructure<Target> build(DateTimeFormatBuilder2<Target, ActualSelf> dateTimeFormatBuilder2) {
            return new CachedFormatStructure<>(dateTimeFormatBuilder2.getActualBuilder().build().getFormats());
        }

        public static <Target, ActualSelf extends DateTimeFormatBuilder2<Target, ActualSelf>> void chars(DateTimeFormatBuilder2<Target, ActualSelf> dateTimeFormatBuilder2, String value) {
            Intrinsics3.m34267g(value, "value");
            dateTimeFormatBuilder2.getActualBuilder().add(new ConstantFormatStructure(value));
        }
    }

    void appendAlternativeParsingImpl(Function1<? super ActualSelf, Unit>[] otherFormats, Function1<? super ActualSelf, Unit> mainFormat);

    void appendOptionalImpl(String onZero, Function1<? super ActualSelf, Unit> format);

    CachedFormatStructure<Target> build();

    @Override // kotlinx.datetime.format.DateTimeFormatBuilder
    void chars(String value);

    ActualSelf createEmpty();

    Builder2<Target> getActualBuilder();
}
