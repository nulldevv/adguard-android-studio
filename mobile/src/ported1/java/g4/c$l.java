package g4;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$l extends kotlin.jvm.internal.r implements t7.a {
    public final g4.c e;
    public final l4.e i;
    public final String j;

    public c$l(g4.c item, l4.e item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        g4.c item = this.e;
        q4.a item2 = item.z();
        l4.e item3 = this.i;
        String text = this.j;
        boolean flag = ((l4.c) item2).j(item3, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
