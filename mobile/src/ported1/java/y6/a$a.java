package y6;

/** LegacyYouTubePlayerView.kt */
public final class a$a extends v6.a {
    public final y6.a a;

    public a$a(y6.a item) {
        super();
        this.a = item;
    }

    public void j(u6.e youTubePlayer, u6.d state) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.g((Object) state, "state");
        u6.d item = u6.d.PLAYING;
        if (state != item) {
            return;
        }
        y6.a item2 = this.a;
        boolean flag = item2.g();
        if (flag) {
            return;
        }
        youTubePlayer.a();
    }
}
