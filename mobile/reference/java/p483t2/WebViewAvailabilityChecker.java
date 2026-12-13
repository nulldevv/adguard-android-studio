package p483t2;

import android.content.Context;
import android.webkit.WebStorage;
import android.webkit.WebView;
import ch.qos.logback.core.CoreConstants;
import kotlin.Logger2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t2.d, reason: use source file name */
/* JADX INFO: compiled from: WebViewAvailabilityChecker.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lt2/d;", "", "<init>", "()V", "LC3/n;", "log", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(LC3/n;Landroid/content/Context;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WebViewAvailabilityChecker {

    /* JADX INFO: renamed from: a */
    public static final WebViewAvailabilityChecker f39851a = new WebViewAvailabilityChecker();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m38049b(WebViewAvailabilityChecker webViewAvailabilityChecker, Logger2 logger2, Context context, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            context = null;
        }
        return webViewAvailabilityChecker.m38050a(logger2, context);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m38050a(Logger2 log, Context context) {
        Intrinsics3.m34267g(log, "log");
        try {
            WebStorage.getInstance();
            if (context != null) {
                new WebView(context);
            }
            return false;
        } catch (Exception e10) {
            log.error("WebView is not available. Possible reason: system WebView app is disabled or stopped", e10);
            return true;
        }
    }
}
