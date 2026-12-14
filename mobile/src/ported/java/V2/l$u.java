package V2;

/** RecentActivityViewModel.kt */
public final class l$u extends kotlin.jvm.internal.r implements t7.a {
    public final V2.l e;
    public final java.util.List i;

    public l$u(V2.l item, java.util.List list) {
        super(0);
        this.e = item;
        this.i = list;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        V2.l item = this.e;
        C5.a item2 = V2.l.p(item);
        Object object = item2.a();
        java.util.HashMap hashMap = (java.util.HashMap) object;
        boolean flag = hashMap.isEmpty();
        V2.l item3 = this.e;
        C5.a item4 = V2.l.p(item3);
        V2.l item5 = this.e;
        java.util.List list = this.i;
        java.util.HashMap hashMap2 = V2.l.G(item5, list);
        item4.b((Object) hashMap2);
        if (!flag) {
            return;
        }
        V2.l item6 = this.e;
        V2.l.J(item6);
    }
}
