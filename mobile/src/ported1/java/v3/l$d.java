package v3;

/** DIScope.kt */
public final class l$d extends kotlin.jvm.internal.r implements t7.a {
    public final boolean e;
    public final v3.l i;
    public final java.util.HashMap j;

    public l$d(boolean flag, v3.l item, java.util.HashMap hashMap) {
        super(0);
        this.e = flag;
        this.i = item;
        this.j = hashMap;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        boolean flag = this.e;
        if (!flag) {
            v3.l item = this.i;
            java.util.HashMap hashMap = v3.l.b(item);
            java.util.HashMap hashMap2 = this.j;
            v3.l$d$a item2 = v3.l$d$a.e;
            v3.m.a((java.util.Map) hashMap, (java.util.Map) hashMap2, (t7.o) item2);
            return;
        }
        v3.l item3 = this.i;
        java.util.HashMap hashMap3 = v3.l.b(item3);
        java.util.HashMap hashMap4 = this.j;
        v3.m.c((java.util.Map) hashMap3, (java.util.Map) hashMap4, (t7.o) null, 2, (Object) null);
    }
}
