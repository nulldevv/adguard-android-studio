package g3;

/** BaseYoutubeActivity.kt */
public final class d$f implements v6.c {
    public final g3.d a;

    public d$f(g3.d item) {
        this.a = item;
    }

    public void a(u6.e youTubePlayer) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        g3.d item = this.a;
        g3.d.I(item, youTubePlayer);
        g3.d item2 = this.a;
        String text = item2.P();
        if (text == null) {
            return;
        }
        g3.d item3 = this.a;
        float value = g3.d.u(item3);
        youTubePlayer.h(text, value);
    }
}
