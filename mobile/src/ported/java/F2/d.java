package F2;

/** R8$$SyntheticClass */
public final class d implements android.webkit.DownloadListener {
    public final v2.c$c a;

    public d(v2.c$c item) {
        this.a = item;
    }

    public final void onDownloadStart(String text, String text2, String text3, String text4, long value) {
        v2.c$c item = this.a;
        com.adguard.android.ui.view.BrowserWebView.b(item, text, text2, text3, text4, value);
    }
}
