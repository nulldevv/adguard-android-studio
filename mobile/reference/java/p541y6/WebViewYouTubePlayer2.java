package p541y6;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import p334f7._Collections;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y6.d, reason: use source file name */
/* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Ljava/io/InputStream;", "inputStream", "", "b", "(Ljava/io/InputStream;)Ljava/lang/String;", "Landroid/view/View;", "view", "", "text", "Le7/E;", "a", "(Landroid/view/View;Ljava/lang/CharSequence;)V", "core_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class WebViewYouTubePlayer2 {
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    public static final void m40441a(View view, CharSequence charSequence) {
        Intrinsics3.m34267g(view, "view");
        Object systemService = view.getContext().getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, charSequence));
        }
    }

    @VisibleForTesting
    /* JADX INFO: renamed from: b */
    public static final String m40442b(InputStream inputStream) throws IOException {
        Intrinsics3.m34267g(inputStream, "inputStream");
        try {
            try {
                String strM28223u0 = _Collections.m28223u0(ReadWrite2.m37625e(new BufferedReader(new InputStreamReader(inputStream, "utf-8"))), "\n", null, null, 0, null, null, 62, null);
                Closeable.m37581a(inputStream, null);
                return strM28223u0;
            } catch (Exception unused) {
                throw new RuntimeException("Can't parse HTML file.");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Closeable.m37581a(inputStream, th);
                throw th2;
            }
        }
    }
}
