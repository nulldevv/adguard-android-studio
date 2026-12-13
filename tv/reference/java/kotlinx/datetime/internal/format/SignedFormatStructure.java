package kotlinx.datetime.internal.format;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.Formatter4;
import kotlinx.datetime.internal.format.parser.Parser6;
import kotlinx.datetime.internal.format.parser.Parser7;
import kotlinx.datetime.internal.format.parser.SignParser;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m19802d2 = {"Lkotlinx/datetime/internal/format/SignedFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "format", "Lkotlinx/datetime/internal/format/FormatStructure;", "withPlusSign", "", "(Lkotlinx/datetime/internal/format/FormatStructure;Z)V", "fieldSigns", "", "Lkotlinx/datetime/internal/format/FieldSign;", "getFormat", "()Lkotlinx/datetime/internal/format/FormatStructure;", "getWithPlusSign", "()Z", "equals", "other", "", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "hashCode", "", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "toString", "", "kotlinx-datetime"}, m19803k = 1, m19804mv = {1, 9, 0}, m19806xi = 48)
public final class SignedFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    private final Set<FieldSpec4<T>> fieldSigns;
    private final FormatStructure<T> format;
    private final boolean withPlusSign;

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.SignedFormatStructure$formatter$1 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C64811 extends FunctionReferenceImpl implements Function1<T, Boolean> {
        final /* synthetic */ SignedFormatStructure<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C64811(SignedFormatStructure<? super T> signedFormatStructure) {
            super(1, Intrinsics.a.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
            this.this$0 = signedFormatStructure;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p522kotlin.jvm.functions.Function1
        public final Boolean invoke(T t9) {
            return Boolean.valueOf(SignedFormatStructure.formatter$checkIfAllNegative(this.this$0, t9));
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.SignedFormatStructure$parser$1 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0000 \u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "value", "", "isNegative", "Lm6/E;", "invoke", "(Ljava/lang/Object;Z)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C64821 extends Lambda implements Function2<T, Boolean, Unit> {
        final /* synthetic */ SignedFormatStructure<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C64821(SignedFormatStructure<? super T> signedFormatStructure) {
            super(2);
            this.this$0 = signedFormatStructure;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Boolean bool) {
            invoke(obj, bool.booleanValue());
            return Unit.f18551a;
        }

        public final void invoke(T t9, boolean z9) {
            for (FieldSpec4 fieldSpec4 : ((SignedFormatStructure) this.this$0).fieldSigns) {
                fieldSpec4.isNegative().trySetWithoutReassigning(t9, Boolean.valueOf(z9 != Intrinsics.m19854a(fieldSpec4.isNegative().getter(t9), Boolean.TRUE)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SignedFormatStructure(FormatStructure<? super T> format, boolean z9) {
        Intrinsics.m19859f(format, "format");
        this.format = format;
        this.withPlusSign = z9;
        List listBasicFormats = FormatStructureKt.basicFormats(format);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listBasicFormats.iterator();
        while (it.hasNext()) {
            FieldSpec4 sign = ((FieldFormatDirective) it.next()).getField().getSign();
            if (sign != null) {
                arrayList.add(sign);
            }
        }
        Set<FieldSpec4<T>> setM21910d1 = _Collections.m21910d1(arrayList);
        this.fieldSigns = setM21910d1;
        if (!(!setM21910d1.isEmpty())) {
            throw new IllegalArgumentException("Signed format must contain at least one field with a sign".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean formatter$checkIfAllNegative(SignedFormatStructure<? super T> signedFormatStructure, T t9) {
        boolean z9 = false;
        for (FieldSpec4<? super T> fieldSpec4 : ((SignedFormatStructure) signedFormatStructure).fieldSigns) {
            if (Intrinsics.m19854a(fieldSpec4.isNegative().getter(t9), Boolean.TRUE)) {
                z9 = true;
            } else if (!fieldSpec4.isZero(t9)) {
                return false;
            }
        }
        return z9;
    }

    public boolean equals(Object other) {
        if (other instanceof SignedFormatStructure) {
            SignedFormatStructure signedFormatStructure = (SignedFormatStructure) other;
            if (Intrinsics.m19854a(this.format, signedFormatStructure.format) && this.withPlusSign == signedFormatStructure.withPlusSign) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Formatter3<T> formatter() {
        return new Formatter4(this.format.formatter(), new C64811(this), this.withPlusSign);
    }

    public final FormatStructure<T> getFormat() {
        return this.format;
    }

    public final boolean getWithPlusSign() {
        return this.withPlusSign;
    }

    public int hashCode() {
        return (this.format.hashCode() * 31) + Boolean.hashCode(this.withPlusSign);
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Parser7<T> parser() {
        return Parser6.concat(Collections5.m22328p(new Parser7(CollectionsJVM.m22317e(new SignParser(new C64821(this), this.withPlusSign, "sign for " + this.fieldSigns)), Collections5.m22325m()), this.format.parser()));
    }

    public String toString() {
        return "SignedFormatStructure(" + this.format + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
