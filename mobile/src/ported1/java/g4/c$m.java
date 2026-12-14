package g4;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$m extends kotlin.jvm.internal.r implements t7.a {
    public final g4.c e;
    public final l4.e i;
    public final byte[] j;

    public c$m(g4.c item, l4.e item2, byte[] array) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = array;
    }

    public final Boolean invokeTyped() {
        g4.c item = this.e;
        q4.a item2 = item.z();
        l4.e item3 = this.i;
        byte[] array = this.j;
        boolean flag = ((l4.c) item2).h(item3, array);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
