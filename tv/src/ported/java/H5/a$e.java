package H5;

/** LegacyYouTubePlayerView.kt */
public final class a$e extends kotlin.jvm.internal.r implements B6.a {
    public final H5.a e;
    public final F5.a i;
    public final E5.d j;

    public a$e(H5.a item, F5.a item2, E5.d item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        H5.a item = this.e;
        H5.c item2 = item.getWebViewYouTubePlayer$core_release();
        E5.d item3 = this.j;
        H5.a$e$a item4 = new H5.a$e$a(item3);
        F5.a item5 = this.i;
        item2.e((kotlin.jvm.functions.Function1) item4, item5);
    }
}
