package x6;

/** PlaybackResumer.kt */
public final class e extends v6.a {
    public boolean a;
    public u6.c b;
    public String c;
    public float d;

    public e() {
        super();
    }

    public void a(u6.e youTubePlayer, String videoId) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.g((Object) videoId, "videoId");
        this.c = videoId;
    }

    public void e(u6.e youTubePlayer, u6.c error) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.g((Object) error, "error");
        u6.c item = u6.c.HTML_5_PLAYER;
        if (error != item) {
            return;
        }
        this.b = error;
    }

    public void j(u6.e youTubePlayer, u6.d state) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.g((Object) state, "state");
        int[] array = x6.e$a.a;
        int value = ((Enum) state).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            this.a = false;
            return;
        }
        if (value2 == 2) {
            this.a = false;
            return;
        }
        if (value2 == 3) {
            this.a = true;
            return;
        }
    }

    public void k(u6.e youTubePlayer, float value) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        this.d = value;
    }

    public final void l(boolean flag, u6.e youTubePlayer) {
        kotlin.jvm.internal.p.g((Object) youTubePlayer, "youTubePlayer");
        String text = this.c;
        if (text != null) {
            boolean flag2 = this.a;
            if (!flag2) {
                if (flag2) {
                    this.b = null;
                    return;
                }
                u6.c item = this.b;
                u6.c item2 = u6.c.HTML_5_PLAYER;
                if (item != item2) {
                    this.b = null;
                    return;
                }
                float value = this.d;
                youTubePlayer.e(text, value);
                this.b = null;
                return;
            }
            u6.c item3 = this.b;
            u6.c item4 = u6.c.HTML_5_PLAYER;
            if (item3 != item4) {
                if (flag2) {
                    this.b = null;
                    return;
                }
                u6.c item5 = this.b;
                u6.c item6 = u6.c.HTML_5_PLAYER;
                if (item5 != item6) {
                    this.b = null;
                    return;
                }
                float value2 = this.d;
                youTubePlayer.e(text, value2);
                this.b = null;
                return;
            }
            float value3 = this.d;
            x6.h.a(youTubePlayer, flag, text, value3);
            this.b = null;
            return;
        }
    }
}
