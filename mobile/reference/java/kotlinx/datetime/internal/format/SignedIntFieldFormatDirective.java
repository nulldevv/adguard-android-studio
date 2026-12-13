package kotlinx.datetime.internal.format;

import ch.qos.logback.core.CoreConstants;
import kotlinx.datetime.internal.format.formatter.Formatter3;
import kotlinx.datetime.internal.format.formatter.Formatter5;
import kotlinx.datetime.internal.format.formatter.FormatterOperation4;
import kotlinx.datetime.internal.format.parser.ParserOperationKt;
import kotlinx.datetime.internal.format.parser.ParserStructure;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: FieldFormatDirective.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002BA\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0012"}, m34209d2 = {"Lkotlinx/datetime/internal/format/SignedIntFieldFormatDirective;", "Target", "Lkotlinx/datetime/internal/format/FieldFormatDirective;", "field", "Lkotlinx/datetime/internal/format/FieldSpec;", "", "minDigits", "maxDigits", "spacePadding", "outputPlusOnExceededWidth", "(Lkotlinx/datetime/internal/format/FieldSpec;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getField", "()Lkotlinx/datetime/internal/format/FieldSpec;", "Ljava/lang/Integer;", "formatter", "Lkotlinx/datetime/internal/format/formatter/FormatterStructure;", "parser", "Lkotlinx/datetime/internal/format/parser/ParserStructure;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
public abstract class SignedIntFieldFormatDirective<Target> implements FieldFormatDirective<Target> {
    private final FieldSpec<Target, Integer> field;
    private final Integer maxDigits;
    private final Integer minDigits;
    private final Integer outputPlusOnExceededWidth;
    private final Integer spacePadding;

    /* JADX WARN: Multi-variable type inference failed */
    public SignedIntFieldFormatDirective(FieldSpec<? super Target, Integer> field, Integer num, Integer num2, Integer num3, Integer num4) {
        Intrinsics3.m34267g(field, "field");
        this.field = field;
        this.minDigits = num;
        this.maxDigits = num2;
        this.spacePadding = num3;
        this.outputPlusOnExceededWidth = num4;
        if (num != null && num.intValue() < 0) {
            throw new IllegalArgumentException(("The minimum number of digits (" + num + ") is negative").toString());
        }
        if (num2 == null || num == null || num2.intValue() >= num.intValue()) {
            return;
        }
        throw new IllegalArgumentException(("The maximum number of digits (" + num2 + ") is less than the minimum number of digits (" + num + CoreConstants.RIGHT_PARENTHESIS_CHAR).toString());
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public Formatter3<Target> formatter() {
        SignedIntFieldFormatDirective$formatter$formatter$1 signedIntFieldFormatDirective$formatter$formatter$1 = new SignedIntFieldFormatDirective$formatter$formatter$1(this.field.getAccessor());
        Integer num = this.minDigits;
        FormatterOperation4 formatterOperation4 = new FormatterOperation4(signedIntFieldFormatDirective$formatter$formatter$1, num != null ? num.intValue() : 0, this.outputPlusOnExceededWidth);
        Integer num2 = this.spacePadding;
        return num2 != null ? new Formatter5(formatterOperation4, num2.intValue()) : formatterOperation4;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public final FieldSpec<Target, Integer> getField() {
        return this.field;
    }

    @Override // kotlinx.datetime.internal.format.FieldFormatDirective
    public ParserStructure<Target> parser() {
        return ParserOperationKt.SignedIntParser(this.minDigits, this.maxDigits, this.spacePadding, this.field.getAccessor(), this.field.getName(), this.outputPlusOnExceededWidth);
    }
}
