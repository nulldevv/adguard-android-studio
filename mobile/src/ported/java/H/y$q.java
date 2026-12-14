package H;

/** FirewallManagerImpl.kt */
public final class y$q extends kotlin.jvm.internal.r implements t7.a {
    public final H.y e;
    public final int i;
    public final kotlin.jvm.functions.Function1 j;

    public y$q(H.y item, int value, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = function1;
    }

    public final C5.b a() {
        H.y item = this.e;
        j3.a item2 = H.y.K1(item);
        Object object = item2.b();
        java.util.Map map = (java.util.Map) object;
        if (map == null) {
            return new C5.b((Object) null);
        }
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        Object object2 = map.get((Object) integer);
        H.u item3 = (H.u) object2;
        if (item3 == null) {
            return new C5.b((Object) null);
        }
        kotlin.jvm.functions.Function1 function1 = this.j;
        Object object3 = function1.invoke((Object) item3);
        Boolean item4 = (Boolean) object3;
        return new C5.b((Object) item4);
    }

    public Object invoke() {
        C5.b item = this.a();
        return item;
    }
}
