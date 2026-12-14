package j3;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$h extends kotlin.jvm.internal.r implements B6.a {
    public final j3.b e;
    public final o3.c i;

    public b$h(j3.b item, o3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Boolean invokeTyped() {
        j3.b item = this.e;
        t3.a item2 = ((j3.c) item).x();
        o3.c item3 = this.i;
        boolean flag = ((o3.a) item2).t(item3);
        return Boolean.valueOf(flag);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
