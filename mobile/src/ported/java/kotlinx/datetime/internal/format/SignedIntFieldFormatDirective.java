package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public abstract class SignedIntFieldFormatDirective implements kotlinx.datetime.internal.format.FieldFormatDirective {
    private final kotlinx.datetime.internal.format.FieldSpec field;
    private final Integer maxDigits;
    private final Integer minDigits;
    private final Integer outputPlusOnExceededWidth;
    private final Integer spacePadding;

    public SignedIntFieldFormatDirective(kotlinx.datetime.internal.format.FieldSpec field, Integer integer, Integer integer2, Integer integer3, Integer integer4) {
        kotlin.jvm.internal.p.g((Object) field, "field");
        this.field = field;
        this.minDigits = integer;
        this.maxDigits = integer2;
        this.spacePadding = integer3;
        this.outputPlusOnExceededWidth = integer4;
        if (integer == null) {
            if (integer2 == null) {
                return;
            }
            if (integer == null) {
                return;
            }
            int value = integer2.intValue();
            int value2 = integer.intValue();
            if (value < value2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The maximum number of digits (");
                stringBuilder.append((Object) integer2);
                stringBuilder.append(") is less than the minimum number of digits (");
                stringBuilder.append((Object) integer);
                stringBuilder.append((char) 41);
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                throw illegalArgumentException;
            }
            return;
        }
        int value3 = integer.intValue();
        if (value3 < 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("The minimum number of digits (");
            stringBuilder2.append((Object) integer);
            stringBuilder2.append(") is negative");
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        if (integer2 == null) {
            return;
        }
        if (integer == null) {
            return;
        }
        int value4 = integer2.intValue();
        int value5 = integer.intValue();
        if (value4 < value5) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("The maximum number of digits (");
            stringBuilder3.append((Object) integer2);
            stringBuilder3.append(") is less than the minimum number of digits (");
            stringBuilder3.append((Object) integer);
            stringBuilder3.append((char) 41);
            String text5 = stringBuilder3.toString();
            String text6 = text5.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text6);
            throw illegalArgumentException3;
        }
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.SignedIntFieldFormatDirective$formatter$formatter$1 item = new kotlinx.datetime.internal.format.SignedIntFieldFormatDirective$formatter$formatter$1((Object) accessor);
        Integer integer = this.minDigits;
        if (integer == null) {
            Integer integer2 = this.outputPlusOnExceededWidth;
            kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure signedIntFormatterStructure = new kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure((kotlin.jvm.functions.Function1) item, 0, integer2);
            Integer integer3 = this.spacePadding;
            if (integer3 == null) {
                return signedIntFormatterStructure;
            }
            int value = integer3.intValue();
            kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter spacePaddedFormatter = new kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter((kotlinx.datetime.internal.format.formatter.FormatterStructure) signedIntFormatterStructure, value);
            return spacePaddedFormatter;
        }
        int value2 = integer.intValue();
        Integer integer4 = this.outputPlusOnExceededWidth;
        kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure signedIntFormatterStructure2 = new kotlinx.datetime.internal.format.formatter.SignedIntFormatterStructure((kotlin.jvm.functions.Function1) item, value2, integer4);
        Integer integer5 = this.spacePadding;
        if (integer5 == null) {
            return signedIntFormatterStructure2;
        }
        int value3 = integer5.intValue();
        kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter spacePaddedFormatter2 = new kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter((kotlinx.datetime.internal.format.formatter.FormatterStructure) signedIntFormatterStructure2, value3);
        return spacePaddedFormatter2;
    }

    public final kotlinx.datetime.internal.format.FieldSpec getField() {
        return this.field;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        Integer integer = this.minDigits;
        Integer integer2 = this.maxDigits;
        Integer integer3 = this.spacePadding;
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.FieldSpec fieldSpec2 = this.field;
        String text = fieldSpec2.getName();
        Integer integer4 = this.outputPlusOnExceededWidth;
        return kotlinx.datetime.internal.format.parser.ParserOperationKt.SignedIntParser(integer, integer2, integer3, (kotlinx.datetime.internal.format.parser.AssignableField) accessor, text, integer4);
    }
}
