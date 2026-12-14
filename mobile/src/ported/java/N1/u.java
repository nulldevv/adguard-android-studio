package N1;

/** R8$$SyntheticClass */
public final class u implements android.view.View.OnClickListener {
    public final com.adguard.android.ui.activity.WidgetSettingsActivity e;
    public final int i;
    public final com.adguard.android.ui.activity.WidgetSettingsActivity$a j;

    public u(com.adguard.android.ui.activity.WidgetSettingsActivity widgetSettingsActivity, int value, com.adguard.android.ui.activity.WidgetSettingsActivity$a item) {
        this.e = widgetSettingsActivity;
        this.i = value;
        this.j = item;
    }

    public final void onClick(android.view.View view) {
        com.adguard.android.ui.activity.WidgetSettingsActivity widgetSettingsActivity = this.e;
        int value = this.i;
        com.adguard.android.ui.activity.WidgetSettingsActivity$a item = this.j;
        com.adguard.android.ui.activity.WidgetSettingsActivity.I(widgetSettingsActivity, value, item, view);
    }
}
