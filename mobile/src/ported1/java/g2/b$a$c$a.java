package g2;
import y4.d$b;
import y4.b;
import i5.d;
import g2.c;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$a$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final String i;
    public final android.app.Activity j;

    public b$a$c$a(String text, String text2, android.app.Activity activity) {
        super(1);
        this.e = text;
        this.i = text2;
        this.j = activity;
    }

    public static void a(String text, String text2, android.app.Activity activity, b item, j item2) {
        g2.b$a$c$a.c(text, text2, activity, item, item2);
    }

    public static final void c(String text, String text2, android.app.Activity activity, b dialog, j item) {
        kotlin.jvm.internal.p.g((Object) text, "$url");
        kotlin.jvm.internal.p.g((Object) text2, "$downloadFileName");
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        android.net.Uri uri = android.net.Uri.parse(text);
        android.app.DownloadManager.Request request = new android.app.DownloadManager.Request(uri);
        android.app.DownloadManager.Request request2 = request.setNotificationVisibility(1);
        String text3 = android.os.Environment.DIRECTORY_DOWNLOADS;
        android.app.DownloadManager.Request request3 = request2.setDestinationInExternalPublicDir(text3, text2);
        Class type = android.app.DownloadManager.class;
        Object object = androidx.core.content.ContextCompat.getSystemService((android.content.Context) activity, type);
        android.app.DownloadManager downloadManager = (android.app.DownloadManager) object;
        if (downloadManager == null) {
            ((y4.d) dialog).dismiss();
            return;
        }
        downloadManager.enqueue(request3);
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Vs;
        item2.h(value);
        String text = this.e;
        String text2 = this.i;
        android.app.Activity activity = this.j;
        c item3 = new c(text, text2, activity);
        item.e((d$b) item3);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
