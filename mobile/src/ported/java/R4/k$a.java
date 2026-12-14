package R4;

/** SwipeToRemoveItemTouchHelper.kt */
public final class k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final C5.b e;

    public k$a(C5.b item) {
        super(1);
        this.e = item;
    }

    public final void a(R4.f it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        C5.b item = this.e;
        item.e((Object) it);
    }

    public Object invoke(Object object) {
        R4.f item = (R4.f) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
