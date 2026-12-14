package E7;

/** ClassDeserializer.kt */
public final class i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final E7.i e;

    public i$c(E7.i item) {
        super(1);
        this.e = item;
    }

    public final R6.e a(E7.i$a key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        E7.i item = this.e;
        return E7.i.a(item, key);
    }

    public Object invoke(Object object) {
        E7.i$a item = (E7.i$a) object;
        R6.e item2 = this.a(item);
        return item2;
    }
}
