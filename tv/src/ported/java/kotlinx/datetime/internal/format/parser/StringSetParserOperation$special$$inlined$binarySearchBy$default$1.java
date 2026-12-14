package kotlinx.datetime.internal.format.parser;

/** Collections.kt */
public final class StringSetParserOperation$special$$inlined$binarySearchBy$default$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final Comparable $key;

    public StringSetParserOperation$special$$inlined$binarySearchBy$default$1(Comparable comparable) {
        super(1);
        this.$key = comparable;
    }

    public final Integer invokeTyped(Object object) {
        m6.n item = (m6.n) object;
        Object object2 = item.c();
        String text = (String) object2;
        Comparable comparable = this.$key;
        int value = q6.a.d((Comparable) text, comparable);
        return Integer.valueOf(value);
    }

    public Object invoke(Object object) {
        Integer integer = this.invokeTyped(object);
        return integer;
    }
}
