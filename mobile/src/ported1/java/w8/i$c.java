package w8;

/** ClassDeserializer.kt */
public final class i$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final w8.i e;

    public i$c(w8.i item) {
        super(1);
        this.e = item;
    }

    public final J7.e a(w8.i$a key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        w8.i item = this.e;
        return w8.i.a(item, key);
    }

    public Object invoke(Object object) {
        w8.i$a item = (w8.i$a) object;
        J7.e item2 = this.a(item);
        return item2;
    }
}
