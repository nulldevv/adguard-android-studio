package y8;

/** DeserializedMemberScope.kt */
public final class h$c$b extends kotlin.jvm.internal.r implements t7.a {
    public final y8.h$c e;
    public final y8.h i;

    public h$c$b(y8.h$c item, y8.h item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final java.util.Set a() {
        y8.h$c item = this.e;
        java.util.Map map = y8.h$c.k(item);
        java.util.Set set = map.keySet();
        y8.h item2 = this.i;
        java.util.Set set2 = item2.t();
        return f7.V.l(set, (Iterable) set2);
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
