package g3;

import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle$State;
import kotlin.jvm.internal.p;
import u6.c;
import u6.e;
import v6.a;

/** BaseYoutubeActivity.kt */
@kotlin.Metadata(
    d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\b\u0017\u0010\u0018\u00a8\u0006\u0019"},
    d2 = {"Lg3/d$c;", "Lv6/a;", "<init>", "(Lg3/d;)V", "Lu6/e;", "youTubePlayer", "Lu6/c;", "error", "Le7/E;", "e", "(Lu6/e;Lu6/c;)V", "Lu6/d;", "state", "j", "(Lu6/e;Lu6/d;)V", "", "second", "k", "(Lu6/e;F)V", "duration", "g", "", "videoId", "h", "(Lu6/e;Ljava/lang/String;)V", "adguard_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$c extends a {
    public final d a;

    public d$c(d value) {
        this.a = value;
    }

    public void e(e youTubePlayer, c error) {
        p.g(youTubePlayer, "youTubePlayer");
        p.g(error, "error");
        C3.a value = d.O();
        String text = this.a.P();
        StringBuilder builder = new StringBuilder();
        builder.append("Error playing video ");
        builder.append(text);
        builder.append(": ");
        builder.append(error);
        value.warn(builder.toString());
        this.a.a0();
    }

    public void g(e youTubePlayer, float duration) {
        p.g(youTubePlayer, "youTubePlayer");
        super.g(youTubePlayer, duration);
        d.H(this.a, duration);
    }

    public void h(e youTubePlayer, String videoId) {
        p.g(youTubePlayer, "youTubePlayer");
        p.g(videoId, "videoId");
        C3.a value = d.O();
        StringBuilder builder = new StringBuilder();
        builder.append("Opened recommended video: ");
        builder.append(videoId);
        value.info(builder.toString());
        h.a.e(videoId, (String)this.a.N().b().invoke(), this.a);
    }

    public void j(e youTubePlayer, u6.d state) {
        p.g(youTubePlayer, "youTubePlayer");
        p.g(state, "state");
        if (state == u6.d.PAUSED && d.t(this.a) == u6.d.PLAYING && !this.a.getLifecycle().getCurrentState().isAtLeast(Lifecycle$State.STARTED)) {
            youTubePlayer.c();
        } else {
            d.E(this.a, state);
            if (state == u6.d.ENDED) {
                this.a.M();
            } else {
                d value = this.a;
                String text = d.C(value);
                String text2 = d.z(this.a);
                Bitmap bitmap = d.B(this.a);
                boolean flag = state == u6.d.PLAYING;

                value.b0(text, text2, bitmap, flag, d.u(this.a), d.A(this.a));
            }

            this.a.invalidateOptionsMenu();
        }
    }

    public void k(e youTubePlayer, float second) {
        p.g(youTubePlayer, "youTubePlayer");
        super.k(youTubePlayer, second);
        d.F(this.a, second);
        if (d.t(this.a) == u6.d.PLAYING) {
            d value = this.a;
            value.b0(d.C(value), d.z(this.a), d.B(this.a), true, d.u(this.a), d.A(this.a));
        }
    }
}
