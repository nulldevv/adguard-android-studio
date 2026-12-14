package W4;

/** R8$$SyntheticClass */
public final class b implements androidx.core.view.OnReceiveContentListener {
    public final com.adguard.mobile.multikit.common.ui.view.ConstructEditText a;

    public b(com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText) {
        this.a = constructEditText;
    }

    public final androidx.core.view.ContentInfoCompat onReceiveContent(android.view.View view, androidx.core.view.ContentInfoCompat contentInfoCompat) {
        com.adguard.mobile.multikit.common.ui.view.ConstructEditText constructEditText = this.a;
        return W4.c.a(constructEditText, view, contentInfoCompat);
    }
}
