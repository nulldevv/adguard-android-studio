package kotlinx.datetime.internal.format;

/** FormatStructure.kt */
final class OptionalFormatStructure$formatter$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public OptionalFormatStructure$formatter$1(Object object) {
        super(1, object, kotlinx.datetime.internal.format.Predicate.class, "test", "test(Ljava/lang/Object;)Z", 0);
    }

    public final Boolean invokeTyped(Object object) {
        Object object2 = this.receiver;
        kotlinx.datetime.internal.format.Predicate predicate = (kotlinx.datetime.internal.format.Predicate) object2;
        boolean flag = predicate.test(object);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        Boolean item = this.invokeTyped(object);
        return item;
    }
}
