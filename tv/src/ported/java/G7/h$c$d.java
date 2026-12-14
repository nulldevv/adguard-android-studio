package G7;

/** DeserializedMemberScope.kt */
public final class h$c$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final G7.h$c e;

    public h$c$d(G7.h$c item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(q7.f it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        G7.h$c item = this.e;
        return G7.h$c.i(item, it);
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
