package f2;
import e.k;
import e.g;
import e.f;

/** BrowserSplashFragment.kt */
public final class p extends androidx.fragment.app.Fragment {
    public com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView e;

    public p() {
        super();
    }

    public android.view.View onCreateView(android.view.LayoutInflater inflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) inflater, "inflater");
        int value = g.V1;
        return inflater.inflate(value, viewGroup, false);
    }

    public void onResume() {
        super.onResume();
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.H();
    }

    public void onViewCreated(android.view.View view, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = f.u6;
        android.view.View view2 = view.findViewById(value);
        com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView lottieAnimationView = (com.adguard.mobile.multikit.common.ui.view.animation.LottieAnimationView) view2;
        this.e = lottieAnimationView;
        if (lottieAnimationView == null) {
            return;
        }
        int value2 = k.j;
        lottieAnimationView.setAnimation(value2);
    }
}
