package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views;

/** YouTubePlayerView.kt */
public final class YouTubePlayerView$c extends v6.a {
    public final String a;
    public final com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView b;
    public final boolean c;

    public YouTubePlayerView$c(String text, com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView youTubePlayerView, boolean flag) {
        super();
        this.a = text;
        this.b = youTubePlayerView;
        this.c = flag;
    }

    public void i(u6.e youTubePlayer) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        String text = this.a;
        if (text == null) {
            youTubePlayer.g((v6.d) this);
            return;
        }
        com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView youTubePlayerView = this.b;
        boolean flag = this.c;
        y6.a item = com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView.b(youTubePlayerView);
        boolean flag2 = item.g();
        if (!flag2) {
            x6.h.a(youTubePlayer, false, text, 0.0f);
            youTubePlayer.g((v6.d) this);
            return;
        }
        if (!flag) {
            x6.h.a(youTubePlayer, false, text, 0.0f);
            youTubePlayer.g((v6.d) this);
            return;
        }
        x6.h.a(youTubePlayer, true, text, 0.0f);
        youTubePlayer.g((v6.d) this);
    }
}
