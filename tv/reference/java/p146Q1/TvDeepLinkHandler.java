package p146Q1;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p269ui.activity.p270tv.TvMainActivity;
import p047F1.AddDnsServerData;
import p047F1.DnsServerNavigationEvents2;
import p376m6.NoWhenBranchMatchedException;
import p402p2.Bus;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q1.j, reason: use source file name */
/* JADX INFO: compiled from: TvDeepLinkHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"LQ1/j;", "LQ1/f;", "Lp2/e;", "bus", "LQ1/d;", "launcher", "<init>", "(Lp2/e;LQ1/d;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LQ1/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "LQ1/g;", "a", "(Landroid/content/Context;LQ1/c;Landroid/net/Uri;I)LQ1/g;", "Lp2/e;", "b", "LQ1/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDeepLinkHandler implements DeepLinkHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeepLinkActivityLauncher launcher;

    public TvDeepLinkHandler(Bus bus, DeepLinkActivityLauncher launcher) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(launcher, "launcher");
        this.bus = bus;
        this.launcher = launcher;
    }

    @Override // p146Q1.DeepLinkHandler
    /* JADX INFO: renamed from: a */
    public DeepLinkHandlingResult mo5367a(Context context, DeepLinkAction action, Uri sourceUri, int flags) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(action, "action");
        if (action instanceof DeepLinkAction.AddDnsServer) {
            DeepLinkAction.AddDnsServer addDnsServer = (DeepLinkAction.AddDnsServer) action;
            this.bus.mo23020b(Reflection.m19809b(AddDnsServerData.class), new AddDnsServerData(addDnsServer.getAddress(), addDnsServer.getName()));
            this.launcher.mo5360a(context, TvMainActivity.class, "navigate to tv dns servers", sourceUri, flags);
            return DeepLinkHandlingResult.a.f4696a;
        }
        if (action instanceof DeepLinkAction.AddDnsServerStamp) {
            this.bus.mo23020b(Reflection.m19809b(DnsServerNavigationEvents2.class), new DnsServerNavigationEvents2(((DeepLinkAction.AddDnsServerStamp) action).getStamp()));
            this.launcher.mo5360a(context, TvMainActivity.class, "navigate to tv dns servers", sourceUri, flags);
            return DeepLinkHandlingResult.a.f4696a;
        }
        if (Intrinsics.m19854a(action, DeepLinkAction.l.f4695a)) {
            this.launcher.mo5360a(context, TvMainActivity.class, "navigate to tv about license", sourceUri, flags);
            return DeepLinkHandlingResult.a.f4696a;
        }
        if (Intrinsics.m19854a(action, DeepLinkAction.i.f4692a) || Intrinsics.m19854a(action, DeepLinkAction.j.f4693a) || (action instanceof DeepLinkAction.AddCustomFilter) || (action instanceof DeepLinkAction.ApplySettings) || (action instanceof DeepLinkAction.ActivateLicense) || (action instanceof DeepLinkAction.CheckActivation) || Intrinsics.m19854a(action, DeepLinkAction.k.f4694a) || (action instanceof DeepLinkAction.AddExtension) || (action instanceof DeepLinkAction.ImportSettings)) {
            return DeepLinkHandlingResult.b.f4697a;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ TvDeepLinkHandler(Bus bus, DeepLinkActivityLauncher deepLinkActivityLauncher, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(bus, (i9 & 2) != 0 ? AndroidDeepLinkActivityLauncher.f4681a : deepLinkActivityLauncher);
    }
}
