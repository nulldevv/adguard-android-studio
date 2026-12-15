package g3;

import androidx.activity.OnBackPressedCallback;
import u6.e;

/** BaseYoutubeActivity.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"},
    d2 = {"g3/d$e", "Landroidx/activity/OnBackPressedCallback;", "Le7/E;", "handleOnBackPressed", "()V", "adguard_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$e extends OnBackPressedCallback {
    public final d a;

    public d$e(d value) {
        super(false);
        this.a = value;
    }

    public void handleOnBackPressed() {
        e value = d.D(this.a);
        if (value != null) {
            value.d();
        }
    }
}
