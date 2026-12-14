package G1;

/** R8$$SyntheticClass */
public final class y implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment e;
    public final com.adguard.android.storage.LogLevel i;

    public y(com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment tvDialogLogLevelFragment, com.adguard.android.storage.LogLevel logLevel) {
        this.e = tvDialogLogLevelFragment;
        this.i = logLevel;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment tvDialogLogLevelFragment = this.e;
        com.adguard.android.storage.LogLevel logLevel = this.i;
        com.adguard.android.ui.fragment.tv.TvDialogLogLevelFragment.r(tvDialogLogLevelFragment, logLevel, view);
    }
}
