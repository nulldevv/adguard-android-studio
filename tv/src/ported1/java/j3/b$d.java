package j3;

/** UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt */
public final class b$d extends kotlin.jvm.internal.r implements B6.a {
    public final j3.b e;
    public final o3.c i;

    public b$d(j3.b item, o3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final Long a() {
        j3.b item = this.e;
        t3.a item2 = ((j3.c) item).x();
        o3.c item3 = this.i;
        long value = ((o3.a) item2).k(item3);
        return Long.valueOf(value);
    }

    public Object invoke() {
        Long item = this.a();
        return item;
    }
}
