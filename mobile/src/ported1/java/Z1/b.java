package Z1;

/** R8$$SyntheticClass */
public final class b implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final com.adguard.android.management.https.HttpsFilteringMode i;

    public b(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode) {
        this.e = httpsExclusionsFragment;
        this.i = httpsFilteringMode;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        com.adguard.android.management.https.HttpsFilteringMode httpsFilteringMode = this.i;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$a.a(httpsExclusionsFragment, httpsFilteringMode, view);
    }
}
