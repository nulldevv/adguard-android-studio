package s;

/** ConflictCaseManagerImpl.kt */
public final class c$h extends kotlin.jvm.internal.r implements t7.a {
    public final s.c e;
    public final G.o i;

    public c$h(s.c item, G.o item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        s.c item = this.e;
        s.e item2 = s.c.O2(item);
        s.e item3 = s.e.Standby;
        if (item2 != item3) {
            s.c item4 = this.e;
            G.o item5 = this.i;
            String text = item5.a();
            s.c item6 = this.e;
            Y0.c item7 = s.c.K1(item6);
            com.adguard.android.storage.RoutingMode routingMode = item7.w3();
            s.a item8 = s.c.N6(item4, text, routingMode);
            if (item8 == null) {
                return;
            }
            s.c item9 = this.e;
            s.a[] array = new s.a[] {item8};
            s.c.C7(item9, array);
            return;
        }
    }
}
