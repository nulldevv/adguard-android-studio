package com.adguard.android.ui.fragment.https_ca_installation;
import e.g;
import e.f;
import R1.l;
import R1.e;

/** HttpsTrustFragment.kt */
public final class HttpsTrustFragment extends e {
    public HttpsTrustFragment() {
        super();
    }

    public static void C(com.adguard.android.ui.fragment.https_ca_installation.HttpsTrustFragment httpsTrustFragment, android.view.View view) {
        com.adguard.android.ui.fragment.https_ca_installation.HttpsTrustFragment.D(httpsTrustFragment, view);
    }

    public static final void D(com.adguard.android.ui.fragment.https_ca_installation.HttpsTrustFragment httpsTrustFragment, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) httpsTrustFragment, "this$0");
        ((com.adguard.android.ui.fragment.a) httpsTrustFragment).y();
    }

    public android.view.View onCreateView(android.view.LayoutInflater inflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) inflater, "inflater");
        int value = g.Y0;
        return inflater.inflate(value, viewGroup, false);
    }

    public void onViewCreated(android.view.View view, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        super.onViewCreated(view, bundle);
        int value = f.W6;
        android.view.View view2 = view.findViewById(value);
        l item = new l(this);
        view2.setOnClickListener((android.view.View.OnClickListener) item);
    }
}
