package H5;

/** LegacyYouTubePlayerView.kt */
public final class a$a extends E5.a {
    public final H5.a a;

    public a$a(H5.a item) {
        super();
        this.a = item;
    }

    public void k(D5.e youTubePlayer, D5.d state) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.f((Object) state, "state");
        D5.d item = D5.d.PLAYING;
        if (state != item) {
            return;
        }
        H5.a item2 = this.a;
        boolean flag = item2.e();
        if (flag) {
            return;
        }
        youTubePlayer.a();
    }
}
