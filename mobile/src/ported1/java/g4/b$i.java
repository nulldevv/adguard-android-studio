package g4;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$i extends kotlin.jvm.internal.r implements t7.a {
    public final g4.b e;
    public final l4.e i;

    public b$i(g4.b item, l4.e item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        g4.b item = this.e;
        q4.a item2 = ((g4.c) item).z();
        l4.e item3 = this.i;
        boolean flag = ((l4.c) item2).i(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
