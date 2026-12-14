package y8;

/** DeserializedMemberScope.kt */
public final class h$d extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;

    public h$d(t7.a item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        t7.a item = this.e;
        Object object = item.invoke();
        Iterable iterable = (Iterable) object;
        return f7.q.d1(iterable);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
