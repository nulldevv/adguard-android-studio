package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public abstract class ReducedIntFieldDirective implements kotlinx.datetime.internal.format.FieldFormatDirective {
    private final int base;
    private final int digits;
    private final kotlinx.datetime.internal.format.FieldSpec field;

    public ReducedIntFieldDirective(kotlinx.datetime.internal.format.FieldSpec field, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) field, "field");
        this.field = field;
        this.digits = value;
        this.base = value2;
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.ReducedIntFieldDirective$formatter$1 item = new kotlinx.datetime.internal.format.ReducedIntFieldDirective$formatter$1((Object) accessor);
        int value = this.digits;
        int value2 = this.base;
        kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure reducedIntFormatterStructure = new kotlinx.datetime.internal.format.formatter.ReducedIntFormatterStructure((kotlin.jvm.functions.Function1) item, value, value2);
        return reducedIntFormatterStructure;
    }

    public final kotlinx.datetime.internal.format.FieldSpec getField() {
        return this.field;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        int value = this.digits;
        int value2 = this.base;
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.FieldSpec fieldSpec2 = this.field;
        String text = fieldSpec2.getName();
        return kotlinx.datetime.internal.format.parser.ParserOperationKt.ReducedIntParser(value, value2, (kotlinx.datetime.internal.format.parser.AssignableField) accessor, text);
    }
}
