package G1;

/** R8$$SyntheticClass */
public final class Y implements android.view.View.OnClickListener {
    public final android.net.Uri e;
    public final com.adguard.android.ui.fragment.tv.TvUpdatesFragment i;
    public final androidx.fragment.app.FragmentActivity j;

    public Y(android.net.Uri uri, com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment, androidx.fragment.app.FragmentActivity fragmentActivity) {
        this.e = uri;
        this.i = tvUpdatesFragment;
        this.j = fragmentActivity;
    }

    public final void onClick(android.view.View view) {
        android.net.Uri uri = this.e;
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment tvUpdatesFragment = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = this.j;
        com.adguard.android.ui.fragment.tv.TvUpdatesFragment$l.b(uri, tvUpdatesFragment, fragmentActivity, view);
    }
}
