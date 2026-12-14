package q;

/** ConflictCaseManagerImpl.kt */
public final class c$h extends kotlin.jvm.internal.r implements B6.a {
    public final q.c e;
    public final E.m i;

    public c$h(q.c item, E.m item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        q.c item = this.e;
        q.e item2 = q.c.W1(item);
        q.e item3 = q.e.Standby;
        if (item2 != item3) {
            q.c item4 = this.e;
            E.m item5 = this.i;
            String text = item5.a();
            q.c item6 = this.e;
            S0.a item7 = q.c.T1(item6);
            com.adguard.android.storage.RoutingMode routingMode = item7.q0();
            q.a item8 = q.c.a2(item4, text, routingMode);
            if (item8 == null) {
                return;
            }
            q.c item9 = this.e;
            q.a[] array = new q.a[] {item8};
            q.c.c2(item9, array);
            return;
        }
    }
}
