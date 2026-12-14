package g4;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$h extends kotlin.jvm.internal.r implements t7.a {
    public final g4.c e;
    public final String i;

    public c$h(g4.c item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final l4.e a() {
        g4.c item = this.e;
        q4.a item2 = item.z();
        String text = this.i;
        return ((l4.c) item2).k(text);
    }

    public Object invoke() {
        l4.e item = this.a();
        return item;
    }
}
