package I0;

/** OutboundProxyManagerImpl.kt */
public final class f$i extends kotlin.jvm.internal.r implements t7.a {
    public final I0.f e;
    public final int i;

    public f$i(I0.f item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public final Boolean invokeTyped() {
        I0.f item = this.e;
        j3.a item2 = I0.f.S2(item);
        Object object = item2.b();
        java.util.Map map = (java.util.Map) object;
        if (map == null) {
            return Boolean.valueOf(true);
        }
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        Object object2 = map.get((Object) integer);
        I0.g item3 = (I0.g) object2;
        if (item3 == null) {
            return Boolean.valueOf(true);
        }
        boolean flag = item3.g();
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
