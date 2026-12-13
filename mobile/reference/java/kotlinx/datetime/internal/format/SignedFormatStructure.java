package kotlinx.datetime.internal.format;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.Formatter4;
import kotlinx.datetime.internal.format.parser.ParserKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import kotlinx.datetime.internal.format.parser.SignParser;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: FormatStructure.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, m34209d2 = {"Lkotlinx/datetime/internal/format/SignedFormatStructure;", "T", "Lkotlinx/datetime/internal/format/NonConcatenatedFormatStructure;", "format", "Lkotlinx/datetime/internal/format/FormatStructure;", "withPlusSign", "", "(Lkotlinx/datetime/internal/format/FormatStructure;Z)V", "fieldSigns", "", "Lkotlinx/datetime/internal/format/FieldSign;", "getFormat", "()Lkotlinx/datetime/internal/format/FormatStructure;", "getWithPlusSign", "()Z", "equals", "other", "", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "hashCode", "", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "toString", "", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public final class SignedFormatStructure<T> implements NonConcatenatedFormatStructure<T> {
    private final Set<FieldSpec4<T>> fieldSigns;
    private final FormatStructure<T> format;
    private final boolean withPlusSign;

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.SignedFormatStructure$formatter$1 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C93801 extends FunctionReferenceImpl implements Function1<T, Boolean> {
        final /* synthetic */ SignedFormatStructure<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C93801(SignedFormatStructure<? super T> signedFormatStructure) {
            super(1, Intrinsics3.a.class, "checkIfAllNegative", "formatter$checkIfAllNegative(Lkotlinx/datetime/internal/format/SignedFormatStructure;Ljava/lang/Object;)Z", 0);
            this.this$0 = signedFormatStructure;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(T t10) {
            return Boolean.valueOf(SignedFormatStructure.formatter$checkIfAllNegative(this.this$0, t10));
        }
    }

    /* JADX INFO: renamed from: kotlinx.datetime.internal.format.SignedFormatStructure$parser$1 */
    /* JADX INFO: compiled from: FormatStructure.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0006\b\u0000\u0010\u0000 \u00002\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "value", "", "isNegative", "Le7/E;", "invoke", "(Ljava/lang/Object;Z)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C93811 extends Lambda implements Function2<T, Boolean, Unit> {
        final /* synthetic */ SignedFormatStructure<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C93811(SignedFormatStructure<? super T> signedFormatStructure) {
            super(2);
            this.this$0 = signedFormatStructure;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Boolean bool) {
            invoke(obj, bool.booleanValue());
            return Unit.f31232a;
        }

        public final void invoke(T t10, boolean z9) {
            for (FieldSpec4 fieldSpec4 : ((SignedFormatStructure) this.this$0).fieldSigns) {
                fieldSpec4.isNegative().trySetWithoutReassigning(t10, Boolean.valueOf(z9 != Intrinsics3.m34262b(fieldSpec4.isNegative().getter(t10), Boolean.TRUE)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SignedFormatStructure(FormatStructure<? super T> format, boolean z9) {
        Intrinsics3.m34267g(format, "format");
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
        Set<FieldSpec4<T>> setM28202d1 = _Collections.m28202d1(arrayList);
        this.fieldSigns = setM28202d1;
        if (!(!setM28202d1.isEmpty())) {
            throw new IllegalArgumentException("Signed format must contain at least one field with a sign".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> boolean formatter$checkIfAllNegative(SignedFormatStructure<? super T> signedFormatStructure, T t10) {
        boolean z9 = false;
        for (FieldSpec4<? super T> fieldSpec4 : ((SignedFormatStructure) signedFormatStructure).fieldSigns) {
            if (Intrinsics3.m34262b(fieldSpec4.isNegative().getter(t10), Boolean.TRUE)) {
                z9 = true;
            } else if (!fieldSpec4.isZero(t10)) {
                return false;
            }
        }
        return z9;
    }

    public boolean equals(Object other) {
        if (other instanceof SignedFormatStructure) {
            SignedFormatStructure signedFormatStructure = (SignedFormatStructure) other;
            if (Intrinsics3.m34262b(this.format, signedFormatStructure.format) && this.withPlusSign == signedFormatStructure.withPlusSign) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.datetime.internal.format.FormatStructure
    public Formatter3<T> formatter() {
        return new Formatter4(this.format.formatter(), new C93801(this), this.withPlusSign);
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
    public ParserStructure<T> parser() {
        return ParserKt.concat(Collections4.m28627p(new ParserStructure(CollectionsJVM.m28616e(new SignParser(new C93811(this), this.withPlusSign, "sign for " + this.fieldSigns)), Collections4.m28624m()), this.format.parser()));
    }

    public String toString() {
        return "SignedFormatStructure(" + this.format + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
