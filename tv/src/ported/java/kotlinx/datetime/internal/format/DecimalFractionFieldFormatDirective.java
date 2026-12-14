package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public abstract class DecimalFractionFieldFormatDirective implements kotlinx.datetime.internal.format.FieldFormatDirective {
    private final kotlinx.datetime.internal.format.FieldSpec field;
    private final int maxDigits;
    private final int minDigits;
    private final java.util.List zerosToAdd;

    public DecimalFractionFieldFormatDirective(kotlinx.datetime.internal.format.FieldSpec field, int value, int value2, java.util.List zerosToAdd) {
        kotlin.jvm.internal.p.f((Object) field, "field");
        kotlin.jvm.internal.p.f((Object) zerosToAdd, "zerosToAdd");
        this.field = field;
        this.minDigits = value;
        this.maxDigits = value2;
        this.zerosToAdd = zerosToAdd;
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.DecimalFractionFieldFormatDirective$formatter$1 item = new kotlinx.datetime.internal.format.DecimalFractionFieldFormatDirective$formatter$1((Object) accessor);
        int value = this.minDigits;
        int value2 = this.maxDigits;
        java.util.List list = this.zerosToAdd;
        kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure decimalFractionFormatterStructure = new kotlinx.datetime.internal.format.formatter.DecimalFractionFormatterStructure((kotlin.jvm.functions.Function1) item, value, value2, list);
        return decimalFractionFormatterStructure;
    }

    public final kotlinx.datetime.internal.format.FieldSpec getField() {
        return this.field;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        int value = this.minDigits;
        int value2 = this.maxDigits;
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.FieldSpec fieldSpec2 = this.field;
        String text = fieldSpec2.getName();
        kotlinx.datetime.internal.format.parser.FractionPartConsumer fractionPartConsumer = new kotlinx.datetime.internal.format.parser.FractionPartConsumer(value, value2, (kotlinx.datetime.internal.format.parser.AssignableField) accessor, text);
        java.util.List list = n6.q.e((Object) fractionPartConsumer);
        kotlinx.datetime.internal.format.parser.NumberSpanParserOperation numberSpanParserOperation = new kotlinx.datetime.internal.format.parser.NumberSpanParserOperation(list);
        java.util.List list2 = n6.q.e((Object) numberSpanParserOperation);
        java.util.List list3 = n6.q.m();
        return new kotlinx.datetime.internal.format.parser.ParserStructure(list2, list3);
    }
}
