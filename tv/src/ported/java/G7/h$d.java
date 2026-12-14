package G7;

/** DeserializedMemberScope.kt */
public final class h$d extends kotlin.jvm.internal.r implements B6.a {
    public final B6.a e;

    public h$d(B6.a item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        B6.a item = this.e;
        Object object = item.invoke();
        Iterable iterable = (Iterable) object;
        return n6.q.d1(iterable);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
