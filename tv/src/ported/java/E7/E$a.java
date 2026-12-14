package E7;

/** TypeDeserializer.kt */
public final class E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E7.E e;

    public E$a(E7.E item) {
        super(1);
        this.e = item;
    }

    public final R6.h a(int value) {
        E7.E item = this.e;
        return E7.E.a(item, value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        R6.h item = this.a(value);
        return item;
    }
}
