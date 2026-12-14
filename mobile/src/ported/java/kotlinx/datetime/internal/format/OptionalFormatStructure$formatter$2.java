package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
final class OptionalFormatStructure$formatter$2 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public OptionalFormatStructure$formatter$2(Object object) {
        super(1, object, kotlinx.datetime.internal.format.Truth.class, "test", "test(Ljava/lang/Object;)Z", 0);
    }

    public final Boolean invokeTyped(Object object) {
        Object object2 = this.receiver;
        kotlinx.datetime.internal.format.Truth truth = (kotlinx.datetime.internal.format.Truth) object2;
        boolean flag = truth.test(object);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Boolean item = this.invokeTyped(object);
        return item;
    }
}
