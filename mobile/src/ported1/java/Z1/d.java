package Z1;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment e;
    public final android.widget.ImageView i;
    public final android.widget.TextView j;

    public d(com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment, android.widget.ImageView imageView, android.widget.TextView textView) {
        this.e = httpsExclusionsFragment;
        this.i = imageView;
        this.j = textView;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment httpsExclusionsFragment = this.e;
        android.widget.ImageView imageView = this.i;
        android.widget.TextView textView = this.j;
        com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$h.a(httpsExclusionsFragment, imageView, textView, view);
    }
}
