package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public abstract class StringFieldFormatDirective implements kotlinx.datetime.internal.format.FieldFormatDirective {
    private final java.util.Set acceptedStrings;
    private final kotlinx.datetime.internal.format.FieldSpec field;

    public StringFieldFormatDirective(kotlinx.datetime.internal.format.FieldSpec field, java.util.Set acceptedStrings) {
        kotlin.jvm.internal.p.g((Object) field, "field");
        kotlin.jvm.internal.p.g((Object) acceptedStrings, "acceptedStrings");
        this.field = field;
        this.acceptedStrings = acceptedStrings;
        boolean flag = ((java.util.Collection) acceptedStrings).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            String text = "The set of accepted strings is empty".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.StringFieldFormatDirective$formatter$1 item = new kotlinx.datetime.internal.format.StringFieldFormatDirective$formatter$1((Object) accessor);
        kotlinx.datetime.internal.format.formatter.StringFormatterStructure stringFormatterStructure = new kotlinx.datetime.internal.format.formatter.StringFormatterStructure((kotlin.jvm.functions.Function1) item);
        return stringFormatterStructure;
    }

    public final kotlinx.datetime.internal.format.FieldSpec getField() {
        return this.field;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        java.util.Set set = this.acceptedStrings;
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.FieldSpec fieldSpec2 = this.field;
        String text = fieldSpec2.getName();
        kotlinx.datetime.internal.format.parser.StringSetParserOperation stringSetParserOperation = new kotlinx.datetime.internal.format.parser.StringSetParserOperation((java.util.Collection) set, (kotlinx.datetime.internal.format.parser.AssignableField) accessor, text);
        java.util.List list = f7.q.e((Object) stringSetParserOperation);
        java.util.List list2 = f7.q.m();
        return new kotlinx.datetime.internal.format.parser.ParserStructure(list, list2);
    }
}
