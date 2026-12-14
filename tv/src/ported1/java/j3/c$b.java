package j3;

/** UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt */
public final class c$b extends kotlin.jvm.internal.r implements B6.a {
    public final i3.a e;
    public final j3.c i;

    public c$b(i3.a item, j3.c item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.n item = j3.c.u();
        item.info("Initializing user file system adapter decorator...");
        i3.a item2 = this.e;
        item2.a();
        j3.c item3 = this.i;
        p2.j item4 = j3.c.v(item3);
        item4.c();
    }
}
