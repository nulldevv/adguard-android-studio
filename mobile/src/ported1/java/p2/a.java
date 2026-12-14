package p2;

/** R8$$SyntheticClass */
public final class a implements androidx.activity.result.ActivityResultCallback {
    public final com.adguard.android.ui.preferences.catalog.flows.FileExportFlow a;

    public a(com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow) {
        this.a = fileExportFlow;
    }

    public final void onActivityResult(Object object) {
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow fileExportFlow = this.a;
        android.net.Uri uri = (android.net.Uri) object;
        com.adguard.android.ui.preferences.catalog.flows.FileExportFlow.a(fileExportFlow, uri);
    }
}
