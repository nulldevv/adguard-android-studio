package G5;

/** PlaybackResumer.kt */
public final class e extends E5.a {
    public boolean a;
    public D5.c b;
    public String c;
    public float d;

    public e() {
        super();
    }

    public void f(D5.e youTubePlayer, D5.c error) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.f((Object) error, "error");
        D5.c item = D5.c.HTML_5_PLAYER;
        if (error != item) {
            return;
        }
        this.b = error;
    }

    public void g(D5.e youTubePlayer, String videoId) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.f((Object) videoId, "videoId");
        this.c = videoId;
    }

    public void i(D5.e youTubePlayer, float value) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        this.d = value;
    }

    public void k(D5.e youTubePlayer, D5.d state) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        kotlin.jvm.internal.p.f((Object) state, "state");
        int[] array = G5.e$a.a;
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

    public final void l(boolean flag, D5.e youTubePlayer) {
        kotlin.jvm.internal.p.f((Object) youTubePlayer, "youTubePlayer");
        String text = this.c;
        if (text != null) {
            boolean flag2 = this.a;
            if (!flag2) {
                if (flag2) {
                    this.b = null;
                    return;
                }
                D5.c item = this.b;
                D5.c item2 = D5.c.HTML_5_PLAYER;
                if (item != item2) {
                    this.b = null;
                    return;
                }
                float value = this.d;
                youTubePlayer.b(text, value);
                this.b = null;
                return;
            }
            D5.c item3 = this.b;
            D5.c item4 = D5.c.HTML_5_PLAYER;
            if (item3 != item4) {
                if (flag2) {
                    this.b = null;
                    return;
                }
                D5.c item5 = this.b;
                D5.c item6 = D5.c.HTML_5_PLAYER;
                if (item5 != item6) {
                    this.b = null;
                    return;
                }
                float value2 = this.d;
                youTubePlayer.b(text, value2);
                this.b = null;
                return;
            }
            float value3 = this.d;
            G5.h.a(youTubePlayer, flag, text, value3);
            this.b = null;
            return;
        }
    }
}
