package y8;

/** DeserializedMemberScope.kt */
public final class h$e extends kotlin.jvm.internal.r implements t7.a {
    public final y8.h e;

    public h$e(y8.h item) {
        super(0);
        this.e = item;
    }

    public final java.util.Set a() {
        y8.h item = this.e;
        java.util.Set set = item.s();
        if (set != null) {
            y8.h item2 = this.e;
            java.util.Set set2 = item2.q();
            y8.h item3 = this.e;
            y8.h$a item4 = y8.h.h(item3);
            java.util.Set set3 = item4.g();
            java.util.Set set4 = f7.V.l(set2, (Iterable) set3);
            return f7.V.l(set4, (Iterable) set);
        }
        return null;
    }

    public Object invoke() {
        java.util.Set set = this.a();
        return set;
    }
}
