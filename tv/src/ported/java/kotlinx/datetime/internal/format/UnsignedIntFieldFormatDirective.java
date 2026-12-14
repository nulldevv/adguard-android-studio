package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public abstract class UnsignedIntFieldFormatDirective implements kotlinx.datetime.internal.format.FieldFormatDirective {
    private final kotlinx.datetime.internal.format.UnsignedFieldSpec field;
    private final int maxDigits;
    private final int minDigits;
    private final Integer spacePadding;

    public UnsignedIntFieldFormatDirective(kotlinx.datetime.internal.format.UnsignedFieldSpec field, int value, Integer integer) {
        kotlin.jvm.internal.p.f((Object) field, "field");
        this.field = field;
        this.minDigits = value;
        this.spacePadding = integer;
        int value2 = field.getMaxDigits();
        this.maxDigits = value2;
        if (value < 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The minimum number of digits (");
            stringBuilder.append(value);
            stringBuilder.append(") is negative");
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        if (value2 < value) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("The maximum number of digits (");
            stringBuilder2.append(value2);
            stringBuilder2.append(") is less than the minimum number of digits (");
            stringBuilder2.append(value);
            stringBuilder2.append((char) 41);
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        if (integer == null) {
            return;
        }
        int value3 = integer.intValue();
        if (value3 <= value) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("The space padding (");
            stringBuilder3.append((Object) integer);
            stringBuilder3.append(") should be more than the minimum number of digits (");
            stringBuilder3.append(value);
            stringBuilder3.append((char) 41);
            String text5 = stringBuilder3.toString();
            String text6 = text5.toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text6);
            throw illegalArgumentException3;
        }
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = unsignedFieldSpec.getAccessor();
        kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective$formatter$formatter$1 item = new kotlinx.datetime.internal.format.UnsignedIntFieldFormatDirective$formatter$formatter$1((Object) accessor);
        int value = this.minDigits;
        kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure unsignedIntFormatterStructure = new kotlinx.datetime.internal.format.formatter.UnsignedIntFormatterStructure((kotlin.jvm.functions.Function1) item, value);
        Integer integer = this.spacePadding;
        if (integer == null) {
            return unsignedIntFormatterStructure;
        }
        int value2 = integer.intValue();
        kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter spacePaddedFormatter = new kotlinx.datetime.internal.format.formatter.SpacePaddedFormatter((kotlinx.datetime.internal.format.formatter.FormatterStructure) unsignedIntFormatterStructure, value2);
        return spacePaddedFormatter;
    }

    public kotlinx.datetime.internal.format.FieldSpec getField() {
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = this.field;
        return unsignedFieldSpec;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getFieldTyped() {
        return this.field;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        int value = this.minDigits;
        Integer integer = Integer.valueOf(value);
        int value2 = this.maxDigits;
        Integer integer2 = Integer.valueOf(value2);
        Integer integer3 = this.spacePadding;
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = unsignedFieldSpec.getAccessor();
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec2 = this.field;
        String text = unsignedFieldSpec2.getName();
        return kotlinx.datetime.internal.format.parser.ParserOperationKt.spaceAndZeroPaddedUnsignedInt$default(integer, integer2, integer3, (kotlinx.datetime.internal.format.parser.AssignableField) accessor, text, false, 32, (Object) null);
    }
}
