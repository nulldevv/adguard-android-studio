package Q2;

/** PlusStateViewModel.kt */
public class b extends M5.a {
    public final Q2.a b;
    public final g5.l c;

    public b(K0.a plusManager, J3.t eventsManager, m3.N threading) {
        super(eventsManager);
        kotlin.jvm.internal.p.g((Object) plusManager, "plusManager");
        kotlin.jvm.internal.p.g((Object) eventsManager, "eventsManager");
        kotlin.jvm.internal.p.g((Object) threading, "threading");
        Q2.a item = new Q2.a(plusManager, threading);
        this.b = item;
        g5.l item2 = item.b();
        this.c = item2;
    }

    public g5.l c() {
        return this.c;
    }

    public void d() {
        Q2.a item = this.b;
        item.c();
    }
}
