package y6;

/** LegacyYouTubePlayerView.kt */
public final class a$e extends kotlin.jvm.internal.r implements t7.a {
    public final y6.a e;
    public final w6.a i;
    public final v6.d j;

    public a$e(y6.a item, w6.a item2, v6.d item3) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        y6.a item = this.e;
        y6.c item2 = item.getWebViewYouTubePlayer$core_release();
        v6.d item3 = this.j;
        y6.a$e$a item4 = new y6.a$e$a(item3);
        w6.a item5 = this.i;
        item2.e((kotlin.jvm.functions.Function1) item4, item5);
    }
}
