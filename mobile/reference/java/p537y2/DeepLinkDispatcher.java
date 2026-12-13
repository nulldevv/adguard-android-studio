package p537y2;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import kotlin.Logger2;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y2.e, reason: use source file name */
/* JADX INFO: compiled from: DeepLinkDispatcher.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aA\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0011\u001a\u00020\u000e*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Ly2/f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ly2/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "LC3/n;", "log", "Le7/E;", "a", "(Ly2/f;Landroid/content/Context;Ly2/c;Landroid/net/Uri;ILC3/n;)V", "", "c", "(Ly2/c;)Ljava/lang/String;", "logName", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DeepLinkDispatcher {
    /* JADX INFO: renamed from: a */
    public static final void m40355a(DeepLinkHandler deepLinkHandler, Context context, DeepLinkAction action, Uri uri, int i10, Logger2 log) {
        Intrinsics3.m34267g(deepLinkHandler, "<this>");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(action, "action");
        Intrinsics3.m34267g(log, "log");
        DeepLinkHandlingResult deepLinkHandlingResultMo40358a = deepLinkHandler.mo40358a(context, action, uri, i10);
        if (Intrinsics3.m34262b(deepLinkHandlingResultMo40358a, DeepLinkHandlingResult.a.f42043a) || !Intrinsics3.m34262b(deepLinkHandlingResultMo40358a, DeepLinkHandlingResult.b.f42044a)) {
            return;
        }
        log.warn("Deep-link action is unsupported by the current product flavor: " + m40357c(action));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m40356b(DeepLinkHandler deepLinkHandler, Context context, DeepLinkAction deepLinkAction, Uri uri, int i10, Logger2 logger2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            uri = null;
        }
        Uri uri2 = uri;
        if ((i11 & 8) != 0) {
            i10 = 131072;
        }
        m40355a(deepLinkHandler, context, deepLinkAction, uri2, i10, logger2);
    }

    /* JADX INFO: renamed from: c */
    public static final String m40357c(DeepLinkAction deepLinkAction) {
        if (Intrinsics3.m34262b(deepLinkAction, DeepLinkAction.i.f42039a)) {
            return "open_apps_management";
        }
        if (Intrinsics3.m34262b(deepLinkAction, DeepLinkAction.j.f42040a)) {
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
        if (Intrinsics3.m34262b(deepLinkAction, DeepLinkAction.l.f42042a)) {
            return "open_license";
        }
        if (deepLinkAction instanceof DeepLinkAction.ActivateLicense) {
            return "activate_license";
        }
        if (deepLinkAction instanceof DeepLinkAction.CheckActivation) {
            return "check_activation";
        }
        if (Intrinsics3.m34262b(deepLinkAction, DeepLinkAction.k.f42041a)) {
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
