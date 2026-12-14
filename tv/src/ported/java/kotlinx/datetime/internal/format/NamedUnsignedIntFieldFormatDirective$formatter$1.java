package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
final class NamedUnsignedIntFieldFormatDirective$formatter$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public NamedUnsignedIntFieldFormatDirective$formatter$1(Object object) {
        super(1, object, kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.class, "getStringValue", "getStringValue(Ljava/lang/Object;)Ljava/lang/String;", 0);
    }

    public Object invoke(Object object) {
        String text = this.invokeTyped(object);
        return text;
    }

    public final String invokeTyped(Object object) {
        Object object2 = this.receiver;
        kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective namedUnsignedIntFieldFormatDirective = (kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective) object2;
        return kotlinx.datetime.internal.format.NamedUnsignedIntFieldFormatDirective.access$getStringValue(namedUnsignedIntFieldFormatDirective, object);
    }
}
