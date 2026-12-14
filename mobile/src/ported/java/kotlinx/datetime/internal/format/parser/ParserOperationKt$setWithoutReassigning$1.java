package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
final class ParserOperationKt$setWithoutReassigning$1 extends kotlin.jvm.internal.r implements t7.a {
    final Object $conflictingValue;
    final kotlinx.datetime.internal.format.parser.AssignableField $this_setWithoutReassigning;
    final Object $value;

    public ParserOperationKt$setWithoutReassigning$1(Object object, Object object2, kotlinx.datetime.internal.format.parser.AssignableField assignableField) {
        super(0);
        this.$conflictingValue = object;
        this.$value = object2;
        this.$this_setWithoutReassigning = assignableField;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Attempting to assign conflicting values \'");
        Object object = this.$conflictingValue;
        stringBuilder.append(object);
        stringBuilder.append("\' and \'");
        Object object2 = this.$value;
        stringBuilder.append(object2);
        stringBuilder.append("\' to field \'");
        kotlinx.datetime.internal.format.parser.AssignableField assignableField = this.$this_setWithoutReassigning;
        String text = assignableField.getName();
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        return stringBuilder.toString();
    }
}
