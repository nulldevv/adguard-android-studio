package kotlinx.datetime.internal.format;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.datetime.internal.format.formatter.Formatter2;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.FormatterOperation;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.UnconditionalModification;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure, reason: from toString */
/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u001aB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0004H\u0016R$\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00028\u0000\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m34209d2 = {"Lkotlinx/datetime/internal/format/OptionalFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "onZero", "", "format", "Lkotlinx/datetime/internal/format/FormatStructure;", "(Ljava/lang/String;Lkotlinx/datetime/internal/format/FormatStructure;)V", "fields", "", "Lkotlinx/datetime/internal/format/OptionalFormatStructure$PropertyWithDefault;", "", "getFormat", "()Lkotlinx/datetime/internal/format/FormatStructure;", "getOnZero", "()Ljava/lang/String;", "equals", "", "other", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "hashCode", "", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "toString", "PropertyWithDefault", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class Optional<T> implements NonConcatenatedFormatStructure<T> {
    private final List<PropertyWithDefault<T, ? extends Object>> fields;
    private final FormatStructure<T> format;
    private final String onZero;

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u0012*\u0006\b\u0001\u0010\u0001 \u0000*\u0004\b\u0002\u0010\u00022\u00020\u0003:\u0001\u0012B%\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00028\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0001H\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\rH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0006\u001a\u00028\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/internal/format/OptionalFormatStructure$PropertyWithDefault;", "T", "E", "", "Lkotlinx/datetime/internal/format/Accessor;", "accessor", "defaultValue", "<init>", "(Lkotlinx/datetime/internal/format/Accessor;Ljava/lang/Object;)V", TypedValues.Attributes.S_TARGET, "Le7/E;", "assignDefault", "(Ljava/lang/Object;)V", "Lkotlinx/datetime/internal/format/ComparisonPredicate;", "isDefaultComparisonPredicate", "()Lkotlinx/datetime/internal/format/ComparisonPredicate;", "Lkotlinx/datetime/internal/format/Accessor;", "Ljava/lang/Object;", "Companion", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class PropertyWithDefault<T, E> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final FieldSpec3<T, E> accessor;
        private final E defaultValue;

        /* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault$Companion, reason: from kotlin metadata */
        /* JADX INFO: compiled from: FormatStructure.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0003\u0010\u0005\"\u0004\b\u0004\u0010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\b¨\u0006\t"}, m34209d2 = {"Lkotlinx/datetime/internal/format/OptionalFormatStructure$PropertyWithDefault$Companion;", "", "()V", "fromField", "Lkotlinx/datetime/internal/format/OptionalFormatStructure$PropertyWithDefault;", "T", "E", "field", "Lkotlinx/datetime/internal/format/FieldSpec;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final <T, E> PropertyWithDefault<T, E> fromField(FieldSpec<? super T, E> field) {
                Intrinsics3.m34267g(field, "field");
                E defaultValue = field.getDefaultValue();
                if (defaultValue != null) {
                    return new PropertyWithDefault<>(field.getAccessor(), defaultValue, null);
                }
                throw new IllegalArgumentException(("The field '" + field.getName() + "' does not define a default value").toString());
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public /* synthetic */ PropertyWithDefault(FieldSpec3 fieldSpec3, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
            this(fieldSpec3, obj);
        }

        public final void assignDefault(T target) {
            this.accessor.trySetWithoutReassigning(target, this.defaultValue);
        }

        public final Predicate3<T, E> isDefaultComparisonPredicate() {
            return new Predicate3<>(this.defaultValue, new C9375x66a7504a(this.accessor));
        }

        /* JADX WARN: Multi-variable type inference failed */
        private PropertyWithDefault(FieldSpec3<? super T, E> fieldSpec3, E e10) {
            this.accessor = fieldSpec3;
            this.defaultValue = e10;
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$formatter$1 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C93761 extends FunctionReferenceImpl implements Function1<T, Boolean> {
        public C93761(Object obj) {
            super(1, obj, Predicate.class, "test", "test(Ljava/lang/Object;)Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(T t10) {
            return Boolean.valueOf(((Predicate) this.receiver).test(t10));
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$formatter$2 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C93772 extends FunctionReferenceImpl implements Function1<Object, Boolean> {
        public C93772(Object obj) {
            super(1, obj, Predicate6.class, "test", "test(Ljava/lang/Object;)Z", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(((Predicate6) this.receiver).test(obj));
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u0006\b\u0000\u0010\u0000 \u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93781 extends Lambda implements Function1<T, Unit> {
        final /* synthetic */ Optional<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C93781(Optional<? super T> optional) {
            super(1);
            this.this$0 = optional;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T t10) {
            for (PropertyWithDefault propertyWithDefault : ((Optional) this.this$0).fields) {
                propertyWithDefault.accessor.trySetWithoutReassigning(t10, propertyWithDefault.defaultValue);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Optional(String onZero, FormatStructure<? super T> format) {
        Intrinsics3.m34267g(onZero, "onZero");
        Intrinsics3.m34267g(format, "format");
        this.onZero = onZero;
        this.format = format;
        List listBasicFormats = FormatStructureKt.basicFormats(format);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listBasicFormats, 10));
        Iterator<T> it = listBasicFormats.iterator();
        while (it.hasNext()) {
            arrayList.add(((FieldFormatDirective) it.next()).getField());
        }
        List listM28199c0 = _Collections.m28199c0(arrayList);
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM28199c0, 10));
        Iterator<T> it2 = listM28199c0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(PropertyWithDefault.INSTANCE.fromField((FieldSpec) it2.next()));
        }
        this.fields = arrayList2;
    }

    public boolean equals(Object other) {
        if (other instanceof Optional) {
            Optional optional = (Optional) other;
            if (Intrinsics3.m34262b(this.onZero, optional.onZero) && Intrinsics3.m34262b(this.format, optional.format)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Formatter3<T> formatter() {
        Formatter3<T> formatter3 = this.format.formatter();
        List<PropertyWithDefault<T, ? extends Object>> list = this.fields;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            PropertyWithDefault propertyWithDefault = (PropertyWithDefault) it.next();
            arrayList.add(new Predicate3(propertyWithDefault.defaultValue, new C9375x66a7504a(propertyWithDefault.accessor)));
        }
        Predicate predicateConjunctionPredicate = Predicate5.conjunctionPredicate(arrayList);
        return predicateConjunctionPredicate instanceof Predicate6 ? new FormatterOperation(this.onZero) : new Formatter2(Collections4.m28627p(Tuples3.m27680a(new C93761(predicateConjunctionPredicate), new FormatterOperation(this.onZero)), Tuples3.m27680a(new C93772(Predicate6.INSTANCE), formatter3)));
    }

    public final FormatStructure<T> getFormat() {
        return this.format;
    }

    public final String getOnZero() {
        return this.onZero;
    }

    public int hashCode() {
        return (this.onZero.hashCode() * 31) + this.format.hashCode();
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public ParserStructure<T> parser() {
        return new ParserStructure<>(Collections4.m28624m(), Collections4.m28627p(this.format.parser(), ParserKt.concat(Collections4.m28627p(new ConstantFormatStructure(this.onZero).parser(), new ParserStructure(this.fields.isEmpty() ? Collections4.m28624m() : CollectionsJVM.m28616e(new UnconditionalModification(new C93781(this))), Collections4.m28624m())))));
    }

    public String toString() {
        return "Optional(" + this.onZero + ", " + this.format + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
