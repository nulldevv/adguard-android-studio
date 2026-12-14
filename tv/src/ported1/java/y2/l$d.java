package y2;

/** DIScope.kt */
public final class l$d extends kotlin.jvm.internal.r implements B6.a {
    public final boolean e;
    public final y2.l i;
    public final java.util.HashMap j;

    public l$d(boolean flag, y2.l item, java.util.HashMap hashMap) {
        super(0);
        this.e = flag;
        this.i = item;
        this.j = hashMap;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        boolean flag = this.e;
        if (!flag) {
            y2.l item = this.i;
            java.util.HashMap hashMap = y2.l.b(item);
            java.util.HashMap hashMap2 = this.j;
            y2.l$d$a item2 = y2.l$d$a.e;
            y2.m.a((java.util.Map) hashMap, (java.util.Map) hashMap2, (B6.o) item2);
            return;
        }
        y2.l item3 = this.i;
        java.util.HashMap hashMap3 = y2.l.b(item3);
        java.util.HashMap hashMap4 = this.j;
        y2.m.c((java.util.Map) hashMap3, (java.util.Map) hashMap4, (B6.o) null, 2, (Object) null);
    }
}
