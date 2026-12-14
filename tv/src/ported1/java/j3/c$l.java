package j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$l extends kotlin.jvm.internal.r implements B6.a {
    public final j3.c e;
    public final o3.c i;
    public final String j;

    public c$l(j3.c item, o3.c item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final Boolean invokeTyped() {
        j3.c item = this.e;
        t3.a item2 = item.x();
        o3.c item3 = this.i;
        String text = this.j;
        boolean flag = ((o3.a) item2).l(item3, text);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
