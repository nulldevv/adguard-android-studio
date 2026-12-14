package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
public abstract class NamedUnsignedIntFieldFormatDirective implements kotlinx.datetime.internal.format.FieldFormatDirective {
    private final kotlinx.datetime.internal.format.UnsignedFieldSpec field;
    private final String name;
    private final java.util.List values;

    public NamedUnsignedIntFieldFormatDirective(kotlinx.datetime.internal.format.UnsignedFieldSpec field, java.util.List values, String name) {
        kotlin.jvm.internal.p.f((Object) field, "field");
        kotlin.jvm.internal.p.f((Object) values, "values");
        kotlin.jvm.internal.p.f((Object) name, "name");
        this.field = field;
        this.values = values;
        this.name = name;
        int value = values.size();
        int value2 = field.getMaxValue();
        int value3 = field.getMinValue();
        int value4 = (value2 - value3);
        int value5 = (value4 + 1);
        if (value != value5) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The number of values (");
            int value6 = values.size();
            stringBuilder.append(value6);
            stringBuilder.append(") in ");
            stringBuilder.append((Object) values);
            stringBuilder.append(" does not match the range of the field (");
            int value7 = field.getMaxValue();
            int value8 = field.getMinValue();
            int value9 = (value7 - value8);
            int value10 = (value9 + 1);
            stringBuilder.append(value10);
            stringBuilder.append((char) 41);
            String text = stringBuilder.toString();
            String text2 = text.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
    }

    public static final String access$getName$p(kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective) {
        return namedUnsignedIntFieldFormatDirective.name;
    }

    public static final String access$getStringValue(kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective, Object object) {
        return namedUnsignedIntFieldFormatDirective.getStringValue(object);
    }

    public static final java.util.List access$getValues$p(kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective) {
        return namedUnsignedIntFieldFormatDirective.values;
    }

    private final String getStringValue(Object object) {
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = this.field;
        kotlinx.datetime.internal.format.Accessor accessor = unsignedFieldSpec.getAccessor();
        Object object2 = accessor.getterNotNull(object);
        Number number = (Number) object2;
        int value = number.intValue();
        java.util.List list = this.values;
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec2 = this.field;
        int value2 = unsignedFieldSpec2.getMinValue();
        int value3 = (value - value2);
        Object object3 = n6.q.p0(list, value3);
        String text = (String) object3;
        if (text != null) {
            return text;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The value ");
        stringBuilder.append(value);
        stringBuilder.append(" of ");
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec3 = this.field;
        String text2 = unsignedFieldSpec3.getName();
        stringBuilder.append(text2);
        stringBuilder.append(" does not have a corresponding string representation");
        return stringBuilder.toString();
    }

    public kotlinx.datetime.internal.format.formatter.FormatterStructure formatter() {
        kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$formatter$1 item = new kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$formatter$1((Object) this);
        kotlinx.datetime.internal.format.formatter.StringFormatterStructure stringFormatterStructure = new kotlinx.datetime.internal.format.formatter.StringFormatterStructure((kotlin.jvm.functions.Function1) item);
        return stringFormatterStructure;
    }

    public kotlinx.datetime.internal.format.FieldSpec getField() {
        kotlinx.datetime.internal.format.UnsignedFieldSpec unsignedFieldSpec = this.field;
        return unsignedFieldSpec;
    }

    public final kotlinx.datetime.internal.format.UnsignedFieldSpec getFieldTyped() {
        return this.field;
    }

    public kotlinx.datetime.internal.format.parser.ParserStructure parser() {
        java.util.List list = this.values;
        kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString assignableString = new kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective$AssignableString(this);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("one of ");
        java.util.List list2 = this.values;
        stringBuilder.append((Object) list2);
        stringBuilder.append(" for ");
        String text = this.name;
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        kotlinx.datetime.internal.format.parser.StringSetParserOperation stringSetParserOperation = new kotlinx.datetime.internal.format.parser.StringSetParserOperation((java.util.Collection) list, (kotlinx.datetime.internal.format.parser.AssignableField) assignableString, text2);
        java.util.List list3 = n6.q.e((Object) stringSetParserOperation);
        java.util.List list4 = n6.q.m();
        return new kotlinx.datetime.internal.format.parser.ParserStructure(list3, list4);
    }
}
