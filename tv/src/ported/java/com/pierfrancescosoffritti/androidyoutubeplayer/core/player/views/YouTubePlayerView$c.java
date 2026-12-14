package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

/** YouTubePlayerView.kt */
public final class YouTubePlayerView$c extends E5.a {
    public final String a;
    public final com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView b;
    public final boolean c;

    public YouTubePlayerView$c(String text, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView youTubePlayerView, boolean flag) {
        super();
        this.a = text;
        this.b = youTubePlayerView;
        this.c = flag;
    }

    public void h(D5.e youTubePlayer) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        String text = this.a;
        if (text == null) {
            youTubePlayer.c((E5.d) this);
            return;
        }
        com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView youTubePlayerView = this.b;
        boolean flag = this.c;
        H5.a item = com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.b(youTubePlayerView);
        boolean flag2 = item.e();
        if (!flag2) {
            G5.h.a(youTubePlayer, false, text, 0.0f);
            youTubePlayer.c((E5.d) this);
            return;
        }
        if (!flag) {
            G5.h.a(youTubePlayer, false, text, 0.0f);
            youTubePlayer.c((E5.d) this);
            return;
        }
        G5.h.a(youTubePlayer, true, text, 0.0f);
        youTubePlayer.c((E5.d) this);
    }
}
