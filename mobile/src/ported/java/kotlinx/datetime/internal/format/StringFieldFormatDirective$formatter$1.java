package kotlinx.datetime.internal.format;

/** FieldFormatDirective.kt */
final class StringFieldFormatDirective$formatter$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public StringFieldFormatDirective$formatter$1(Object object) {
        super(1, object, kotlinx.datetime.internal.format.Accessor.class, "getterNotNull", "getterNotNull(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    public Object invoke(Object object) {
        String text = this.invokeTyped(object);
        return text;
    }

    public final String invokeTyped(Object object) {
        Object object2 = this.receiver;
        kotlinx.datetime.internal.format.Accessor accessor = (kotlinx.datetime.internal.format.Accessor) object2;
        Object object3 = accessor.getterNotNull(object);
        return (String) object3;
    }
}
