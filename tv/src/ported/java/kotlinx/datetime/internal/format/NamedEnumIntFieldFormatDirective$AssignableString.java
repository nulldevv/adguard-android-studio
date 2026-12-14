package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
final class NamedEnumIntFieldFormatDirective$AssignableString implements kotlinx.datetime.internal.format.parser.AssignableField {
    final kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective this$0;

    public NamedEnumIntFieldFormatDirective$AssignableString(kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective namedEnumIntFieldFormatDirective) {
        this.this$0 = namedEnumIntFieldFormatDirective;
    }

    public String getName() {
        kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective namedEnumIntFieldFormatDirective = this.this$0;
        return kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective.access$getName$p(namedEnumIntFieldFormatDirective);
    }

    public Object trySetWithoutReassigning(Object object, Object object2) {
        String text = (String) object2;
        String text2 = this.trySetWithoutReassigning(object, text);
        return text2;
    }

    public String trySetWithoutReassigning(Object object, String newValue) {
        kotlin.jvm.internal.p.f((Object) newValue, "newValue");
        kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective namedEnumIntFieldFormatDirective = this.this$0;
        kotlinx.datetime.internal.format.FieldSpec fieldSpec = namedEnumIntFieldFormatDirective.getField();
        kotlinx.datetime.internal.format.Accessor accessor = fieldSpec.getAccessor();
        kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective namedEnumIntFieldFormatDirective2 = this.this$0;
        java.util.Map map = kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective.access$getReverseMapping$p(namedEnumIntFieldFormatDirective2);
        Object object2 = map.get((Object) newValue);
        kotlin.jvm.internal.p.c(object2);
        Object object3 = ((kotlinx.datetime.internal.format.parser.AssignableField) accessor).trySetWithoutReassigning(object, object2);
        if (object3 == null) {
            return null;
        }
        kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective namedEnumIntFieldFormatDirective3 = this.this$0;
        java.util.Map map2 = kotlinx.datetime.internal.format.NamedEnumIntFieldFormatDirective.access$getMapping$p(namedEnumIntFieldFormatDirective3);
        Object object4 = map2.get(object3);
        String text = (String) object4;
        return text;
    }
}
