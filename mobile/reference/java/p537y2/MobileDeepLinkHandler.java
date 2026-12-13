package p537y2;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.activity.PromoActivity;
import p152P1.ApplySettingsEvent;
import p152P1.ImportSettingsByLinkEvent;
import p222W1.AddExtensionEvent;
import p232X1.AddCustomFilterEvent;
import p323e7.NoWhenBranchMatchedException;
import p351h2.AddDnsServerData;
import p351h2.DnsServerNavigationEvents2;
import p407m3.Bus;
import p516w2.ActivateLicenseEvent;
import p516w2.CheckActivationEvent;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y2.h, reason: use source file name */
/* JADX INFO: compiled from: MobileDeepLinkHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Ly2/h;", "Ly2/f;", "Lm3/e;", "bus", "Ly2/d;", "launcher", "<init>", "(Lm3/e;Ly2/d;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ly2/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "Ly2/g;", "a", "(Landroid/content/Context;Ly2/c;Landroid/net/Uri;I)Ly2/g;", "Lm3/e;", "b", "Ly2/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MobileDeepLinkHandler implements DeepLinkHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeepLinkActivityLauncher launcher;

    /* JADX INFO: renamed from: y2.h$a */
    /* JADX INFO: compiled from: MobileDeepLinkHandler.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42047a;

        static {
            int[] iArr = new int[ActivationReturnTarget.values().length];
            try {
                iArr[ActivationReturnTarget.License.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActivationReturnTarget.Promo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42047a = iArr;
        }
    }

    public MobileDeepLinkHandler(Bus bus, DeepLinkActivityLauncher launcher) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(launcher, "launcher");
        this.bus = bus;
        this.launcher = launcher;
    }

    @Override // p537y2.DeepLinkHandler
    /* JADX INFO: renamed from: a */
    public DeepLinkHandlingResult mo40358a(Context context, DeepLinkAction action, Uri sourceUri, int flags) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(action, "action");
        if (Intrinsics3.m34262b(action, DeepLinkAction.i.f42039a)) {
            this.launcher.mo40344a(context, MainActivity.class, "navigate to apps management", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (Intrinsics3.m34262b(action, DeepLinkAction.j.f42040a)) {
            this.launcher.mo40344a(context, MainActivity.class, "navigate to apps operating through proxy", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.AddDnsServer) {
            DeepLinkAction.AddDnsServer addDnsServer = (DeepLinkAction.AddDnsServer) action;
            this.bus.mo35001a(Reflection.m34216b(AddDnsServerData.class), new AddDnsServerData(addDnsServer.getAddress(), addDnsServer.getName()));
            this.launcher.mo40344a(context, MainActivity.class, "navigate to dns servers", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.AddDnsServerStamp) {
            this.bus.mo35001a(Reflection.m34216b(DnsServerNavigationEvents2.class), new DnsServerNavigationEvents2(((DeepLinkAction.AddDnsServerStamp) action).getStamp()));
            this.launcher.mo40344a(context, MainActivity.class, "navigate to dns servers", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.AddCustomFilter) {
            this.bus.mo35001a(Reflection.m34216b(AddCustomFilterEvent.class), new AddCustomFilterEvent(((DeepLinkAction.AddCustomFilter) action).getUrl()));
            this.launcher.mo40344a(context, MainActivity.class, "navigate to custom filter group", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.ApplySettings) {
            this.bus.mo35001a(Reflection.m34216b(ApplySettingsEvent.class), new ApplySettingsEvent(((DeepLinkAction.ApplySettings) action).getJson()));
            this.launcher.mo40344a(context, MainActivity.class, "navigate to apply settings fragment", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (Intrinsics3.m34262b(action, DeepLinkAction.l.f42042a)) {
            this.launcher.mo40344a(context, MainActivity.class, "navigate to about license", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.ActivateLicense) {
            this.bus.mo35001a(Reflection.m34216b(ActivateLicenseEvent.class), new ActivateLicenseEvent(((DeepLinkAction.ActivateLicense) action).getLicenseKey()));
            this.launcher.mo40344a(context, MainActivity.class, "navigate to about license", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.CheckActivation) {
            DeepLinkAction.CheckActivation checkActivation = (DeepLinkAction.CheckActivation) action;
            int i10 = a.f42047a[checkActivation.getReturnTarget().ordinal()];
            if (i10 == 1) {
                this.bus.mo35001a(Reflection.m34216b(CheckActivationEvent.class), new CheckActivationEvent(checkActivation.getStrategy()));
                this.launcher.mo40344a(context, MainActivity.class, "navigate to about license", sourceUri, flags);
                return DeepLinkHandlingResult.a.f42043a;
            }
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.bus.mo35001a(Reflection.m34216b(CheckActivationEvent.class), new CheckActivationEvent(checkActivation.getStrategy()));
            this.launcher.mo40344a(context, PromoActivity.class, null, sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (Intrinsics3.m34262b(action, DeepLinkAction.k.f42041a)) {
            this.launcher.mo40344a(context, MainActivity.class, "navigate to firewall quick actions", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (action instanceof DeepLinkAction.AddExtension) {
            this.bus.mo35001a(Reflection.m34216b(AddExtensionEvent.class), new AddExtensionEvent(((DeepLinkAction.AddExtension) action).getUri()));
            this.launcher.mo40344a(context, MainActivity.class, "navigate to extensions", sourceUri, flags);
            return DeepLinkHandlingResult.a.f42043a;
        }
        if (!(action instanceof DeepLinkAction.ImportSettings)) {
            throw new NoWhenBranchMatchedException();
        }
        this.bus.mo35001a(Reflection.m34216b(ImportSettingsByLinkEvent.class), new ImportSettingsByLinkEvent(((DeepLinkAction.ImportSettings) action).m40354a()));
        this.launcher.mo40344a(context, MainActivity.class, "navigate to import settings by link", sourceUri, flags);
        return DeepLinkHandlingResult.a.f42043a;
    }

    public /* synthetic */ MobileDeepLinkHandler(Bus bus, DeepLinkActivityLauncher deepLinkActivityLauncher, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bus, (i10 & 2) != 0 ? AndroidDeepLinkActivityLauncher.f42028a : deepLinkActivityLauncher);
    }
}
