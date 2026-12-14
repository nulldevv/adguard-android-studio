package y6;

/** LegacyYouTubePlayerView.kt */
public final class a$c implements x6.b$a {
    public final y6.a a;

    public a$c(y6.a item) {
        this.a = item;
    }

    public void a() {
        y6.a item = this.a;
        boolean flag = item.h();
        if (flag) {
            y6.a item2 = this.a;
            x6.e item3 = y6.a.b(item2);
            y6.a item4 = this.a;
            boolean flag2 = item4.g();
            y6.a item5 = this.a;
            y6.c item6 = item5.getWebViewYouTubePlayer$core_release();
            u6.e item7 = item6.getYoutubePlayer$core_release();
            item3.l(flag2, item7);
            return;
        }
        y6.a item8 = this.a;
        t7.a item9 = y6.a.a(item8);
        item9.invoke();
    }

    public void b() {

    }
}
