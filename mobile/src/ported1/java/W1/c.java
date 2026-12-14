package W1;

/** R8$$SyntheticClass */
public final class c implements android.view.View.OnTouchListener {
    public final android.widget.LinearLayout e;
    public final String i;
    public final android.widget.TextView j;
    public final com.adguard.android.ui.fragment.preferences.AboutLicenseFragment k;

    public c(android.widget.LinearLayout linearLayout, String text, android.widget.TextView textView, com.adguard.android.ui.fragment.preferences.AboutLicenseFragment aboutLicenseFragment) {
        this.e = linearLayout;
        this.i = text;
        this.j = textView;
        this.k = aboutLicenseFragment;
    }

    public final boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        android.widget.LinearLayout linearLayout = this.e;
        String text = this.i;
        android.widget.TextView textView = this.j;
        com.adguard.android.ui.fragment.preferences.AboutLicenseFragment aboutLicenseFragment = this.k;
        return com.adguard.android.ui.fragment.preferences.AboutLicenseFragment.H(linearLayout, text, textView, aboutLicenseFragment, view, motionEvent);
    }
}
