package h2;

/** R8$$SyntheticClass */
public final class g implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment e;
    public final int i;
    public final androidx.constraintlayout.widget.ConstraintLayout j;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView k;

    public g(com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, int value, androidx.constraintlayout.widget.ConstraintLayout constraintLayout, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        this.e = dnsCustomServerDetailsFragment;
        this.i = value;
        this.j = constraintLayout;
        this.k = animationView;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.e;
        int value = this.i;
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.j;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.k;
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.C(dnsCustomServerDetailsFragment, value, constraintLayout, animationView, view);
    }
}
