package l2;

/** R8$$SyntheticClass */
public final class Y implements androidx.activity.result.ActivityResultCallback {
    public final com.adguard.android.ui.fragment.statistics.RecentActivityFragment a;

    public Y(com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment) {
        this.a = recentActivityFragment;
    }

    public final void onActivityResult(Object object) {
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment recentActivityFragment = this.a;
        android.net.Uri uri = (android.net.Uri) object;
        com.adguard.android.ui.fragment.statistics.RecentActivityFragment.D(recentActivityFragment, uri);
    }
}
