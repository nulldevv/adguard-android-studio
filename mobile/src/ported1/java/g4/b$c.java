package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$c extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final String i;

    public b$c(g4.b item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public final l4.a a() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        String text = this.i;
        return ((l4.c) item2).v(text);
    }

    public Object invoke() {
        l4.a item = this.a();
        return item;
    }
}
