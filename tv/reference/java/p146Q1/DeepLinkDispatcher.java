package p146Q1;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import p376m6.NoWhenBranchMatchedException;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q1.e, reason: use source file name */
/* JADX INFO: compiled from: DeepLinkDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aA\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LQ1/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LQ1/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "LF2/n;", "log", "Lm6/E;", "a", "(LQ1/f;Landroid/content/Context;LQ1/c;Landroid/net/Uri;ILF2/n;)V", "", "c", "(LQ1/c;)Ljava/lang/String;", "logName", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DeepLinkDispatcher {
    /* JADX INFO: renamed from: a */
    public static final void m5364a(DeepLinkHandler deepLinkHandler, Context context, DeepLinkAction action, Uri uri, int i9, Logger2 log) {
        Intrinsics.m19859f(deepLinkHandler, "<this>");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(action, "action");
        Intrinsics.m19859f(log, "log");
        DeepLinkHandlingResult deepLinkHandlingResultMo5367a = deepLinkHandler.mo5367a(context, action, uri, i9);
        if (Intrinsics.m19854a(deepLinkHandlingResultMo5367a, DeepLinkHandlingResult.a.f4696a) || !Intrinsics.m19854a(deepLinkHandlingResultMo5367a, DeepLinkHandlingResult.b.f4697a)) {
            return;
        }
        log.warn("Deep-link action is unsupported by the current product flavor: " + m5366c(action));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m5365b(DeepLinkHandler deepLinkHandler, Context context, DeepLinkAction deepLinkAction, Uri uri, int i9, Logger2 logger2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            uri = null;
        }
        Uri uri2 = uri;
        if ((i10 & 8) != 0) {
            i9 = 131072;
        }
        m5364a(deepLinkHandler, context, deepLinkAction, uri2, i9, logger2);
    }

    /* JADX INFO: renamed from: c */
    public static final String m5366c(DeepLinkAction deepLinkAction) {
        if (Intrinsics.m19854a(deepLinkAction, DeepLinkAction.i.f4692a)) {
            return "open_apps_management";
        }
        if (Intrinsics.m19854a(deepLinkAction, DeepLinkAction.j.f4693a)) {
            return "open_apps_operating_through_proxy";
        }
        if (deepLinkAction instanceof DeepLinkAction.AddDnsServer) {
            return "add_dns_server";
        }
        if (deepLinkAction instanceof DeepLinkAction.AddDnsServerStamp) {
            return "add_dns_server_stamp";
        }
        if (deepLinkAction instanceof DeepLinkAction.AddCustomFilter) {
            return "add_custom_filter";
        }
        if (deepLinkAction instanceof DeepLinkAction.ApplySettings) {
            return "apply_settings";
        }
        if (Intrinsics.m19854a(deepLinkAction, DeepLinkAction.l.f4695a)) {
            return "open_license";
        }
        if (deepLinkAction instanceof DeepLinkAction.ActivateLicense) {
            return "activate_license";
        }
        if (deepLinkAction instanceof DeepLinkAction.CheckActivation) {
            return "check_activation";
        }
        if (Intrinsics.m19854a(deepLinkAction, DeepLinkAction.k.f4694a)) {
            return "open_firewall_quick_actions";
        }
        if (deepLinkAction instanceof DeepLinkAction.AddExtension) {
            return "add_extension";
        }
        if (deepLinkAction instanceof DeepLinkAction.ImportSettings) {
            return "import_settings";
        }
        throw new NoWhenBranchMatchedException();
    }
}
