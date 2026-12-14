package j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$h extends kotlin.jvm.internal.r implements B6.a {
    public final j3.c e;
    public final String i;

    public c$h(j3.c item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final o3.c a() {
        j3.c item = this.e;
        t3.a item2 = item.x();
        String text = this.i;
        return ((o3.a) item2).j(text);
    }

    public Object invoke() {
        o3.c item = this.a();
        return item;
    }
}
