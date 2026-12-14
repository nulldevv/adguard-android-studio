package G7;

/** DeserializedMemberScope.kt */
public final class h$c$f extends kotlin.jvm.internal.r implements B6.a {
    public final G7.h$c e;
    public final G7.h i;

    public h$c$f(G7.h$c item, G7.h item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Set a() {
        G7.h$c item = this.e;
        java.util.Map map = G7.h$c.l(item);
        java.util.Set set = map.keySet();
        G7.h item2 = this.i;
        java.util.Set set2 = item2.u();
        return n6.V.l(set, (Iterable) set2);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
