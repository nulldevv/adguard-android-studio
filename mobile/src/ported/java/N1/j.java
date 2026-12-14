package N1;

/** R8$$SyntheticClass */
public final class j implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity e;
    public final android.widget.Button i;
    public final I2.M$a$a j;

    public j(com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity, android.widget.Button button, I2.M$a$a item) {
        this.e = licenseOrTrialExpiredActivity;
        this.i = button;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity = this.e;
        android.widget.Button button = this.i;
        I2.M$a$a item = this.j;
        com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.I(licenseOrTrialExpiredActivity, button, item, view);
    }
}
