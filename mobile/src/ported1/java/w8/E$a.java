package w8;

/** TypeDeserializer.kt */
public final class E$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w8.E e;

    public E$a(w8.E item) {
        super(1);
        this.e = item;
    }

    public final J7.h a(int value) {
        w8.E item = this.e;
        return w8.E.a(item, value);
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        J7.h item = this.a(value);
        return item;
    }
}
