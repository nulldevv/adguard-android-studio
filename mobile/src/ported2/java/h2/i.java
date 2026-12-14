package h2;

/** R8$$SyntheticClass */
public final class i implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment e;
    public final I3.b i;
    public final androidx.constraintlayout.widget.ConstraintLayout j;
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView k;

    public i(com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment, I3.b item, androidx.constraintlayout.widget.ConstraintLayout constraintLayout, com.adguard.mobile.multikit.common.ui.view.AnimationView animationView) {
        this.e = dnsCustomServerDetailsFragment;
        this.i = item;
        this.j = constraintLayout;
        this.k = animationView;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment dnsCustomServerDetailsFragment = this.e;
        I3.b item = this.i;
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = this.j;
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.k;
        com.adguard.android.ui.fragment.protection.dns.DnsCustomServerDetailsFragment.B(dnsCustomServerDetailsFragment, item, constraintLayout, animationView, view);
    }
}
