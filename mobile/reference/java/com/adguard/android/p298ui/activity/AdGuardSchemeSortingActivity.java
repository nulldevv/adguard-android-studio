package com.adguard.android.p298ui.activity;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import ch.qos.logback.classic.spi.CallerData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p010B.HomeBasicLevelExperiment;
import p104K3.ExperimentManager;
import p132N1.RoutingActivity;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p262a1.SettingsManager;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p516w2.ActivationStrategy;
import p530x5.Urlizer;
import p537y2.ActivationReturnTarget;
import p537y2.DeepLinkAction;
import p537y2.DeepLinkDispatcher;
import p537y2.DeepLinkHandler;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdGuardSchemeSortingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0013\u0010\u001b\u001a\u00020\u0004*\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u0015\u0010\u001c\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u00101¨\u00065"}, m34209d2 = {"Lcom/adguard/android/ui/activity/AdGuardSchemeSortingActivity;", "LN1/t;", "<init>", "()V", "Le7/E;", "N", "Landroid/net/Uri;", "", "", "P", "(Landroid/net/Uri;)Ljava/util/Map;", "uri", "Lw2/b;", "strategy", "d0", "(Landroid/net/Uri;Lw2/b;)V", "U", "V", "Z", "(Landroid/net/Uri;)V", "Y", "c0", "b0", "a0", "f0", "e0", "W", "X", "O", "(Landroid/net/Uri;)Ljava/lang/String;", "La1/a;", "v", "Le7/g;", "T", "()La1/a;", "settingsManager", "LK3/b;", "w", "R", "()LK3/b;", "experimentManager", "Ly2/f;", "x", "Q", "()Ly2/f;", "deepLinkHandler", "LB/a;", "y", "S", "()LB/a;", "homeBasicLevelExperiment", "z", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardSchemeSortingActivity extends RoutingActivity {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5 experimentManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy5 deepLinkHandler;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Lazy5 homeBasicLevelExperiment;

    /* JADX INFO: renamed from: A */
    public static final Logger2 f16094A = LoggerFactory.f756a.m1215b(Reflection.m34216b(AdGuardSchemeSortingActivity.class));

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4524b extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16100e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4524b(String str) {
            super(0);
            this.f16100e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f16100e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4525c extends Lambda implements InterfaceC10177a<ExperimentManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16101e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4525c(String str) {
            super(0);
            this.f16101e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [K3.b, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ExperimentManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ExperimentManager.class), this.f16101e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4526d extends Lambda implements InterfaceC10177a<DeepLinkHandler> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16102e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4526d(String str) {
            super(0);
            this.f16102e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, y2.f] */
        @Override // p488t7.InterfaceC10177a
        public final DeepLinkHandler invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DeepLinkHandler.class), this.f16102e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4527e extends Lambda implements InterfaceC10177a<HomeBasicLevelExperiment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16103e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4527e(String str) {
            super(0);
            this.f16103e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final HomeBasicLevelExperiment invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(HomeBasicLevelExperiment.class), this.f16103e);
        }
    }

    public AdGuardSchemeSortingActivity() {
        super("scheme-sorting-activity");
        DI di = DI.f41138a;
        this.settingsManager = LazyJVM.m27662b(new C4524b(null));
        this.experimentManager = LazyJVM.m27662b(new C4525c(null));
        this.deepLinkHandler = LazyJVM.m27662b(new C4526d(null));
        this.homeBasicLevelExperiment = LazyJVM.m27662b(new C4527e(null));
    }

    @Override // p474s4.RoutingActivity2
    /* JADX INFO: renamed from: N */
    public void mo17173N() {
        Uri data = getIntent().getData();
        if (data != null) {
            m17183X(data);
        }
        finish();
    }

    /* JADX INFO: renamed from: O */
    public final String m17174O(Uri uri) {
        String string = uri.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        String str = "adguard://";
        if (!StringsJVM.m8988K(string, "adguard://", false, 2, null)) {
            String string2 = uri.toString();
            Intrinsics3.m34266f(string2, "toString(...)");
            str = "adguard:";
            if (!StringsJVM.m8988K(string2, "adguard:", false, 2, null)) {
                return null;
            }
        }
        String string3 = uri.toString();
        Intrinsics3.m34266f(string3, "toString(...)");
        return Strings2.m9021Q0(string3, str, null, 2, null);
    }

    /* JADX INFO: renamed from: P */
    public final Map<String, String> m17175P(Uri uri) {
        Intrinsics3.m34267g(uri, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = uri.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        int iM9044c0 = Strings2.m9044c0(string, CallerData.f14938NA, 0, false, 6, null);
        if (iM9044c0 < 0) {
            return linkedHashMap;
        }
        String strSubstring = string.substring(iM9044c0 + 1);
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        Iterator it = Strings2.m9002D0(strSubstring, new String[]{"&"}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            List listM9002D0 = Strings2.m9002D0((String) it.next(), new String[]{"="}, false, 0, 6, null);
            if (listM9002D0.size() == 2 || (!StringsJVM.m8997y((CharSequence) listM9002D0.get(0)) && !StringsJVM.m8997y((CharSequence) listM9002D0.get(1)))) {
                String strM39967e = Urlizer.f41809a.m39967e((String) listM9002D0.get(1));
                if (strM39967e != null) {
                    linkedHashMap.put(listM9002D0.get(0), strM39967e);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: Q */
    public final DeepLinkHandler m17176Q() {
        return (DeepLinkHandler) this.deepLinkHandler.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final ExperimentManager m17177R() {
        return (ExperimentManager) this.experimentManager.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final HomeBasicLevelExperiment m17178S() {
        return (HomeBasicLevelExperiment) this.homeBasicLevelExperiment.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final SettingsManager m17179T() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m17180U() {
        DeepLinkDispatcher.m40356b(m17176Q(), this, DeepLinkAction.i.f42039a, null, 0, f16094A, 12, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m17181V() {
        DeepLinkDispatcher.m40356b(m17176Q(), this, DeepLinkAction.j.f42040a, null, 0, f16094A, 12, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m17182W() {
        f16094A.warn("Onboarding don't shown, navigate to splash activity");
        Navigation2.m29032x(Navigation2.f32346a, this, SplashActivity.class, null, null, getIntent().getData(), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, 8, null);
    }

    /* JADX INFO: renamed from: X */
    public final void m17183X(Uri uri) {
        Logger2 logger2 = f16094A;
        logger2.info("Start processing uri: " + uri);
        String strM17174O = m17174O(uri);
        if (strM17174O == null) {
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "apply_settings", true)) {
            m17188c0(uri);
            return;
        }
        if (!m17179T().mo14294r7()) {
            m17182W();
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "check_license_activation", true)) {
            m17189d0(uri, ActivationStrategy.License);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "check_trial_activation", true)) {
            m17189d0(uri, ActivationStrategy.Trial);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "apps_management", true)) {
            m17180U();
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "apps_operating_through_proxy", true)) {
            m17181V();
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "add_dns_server", true)) {
            m17185Z(uri);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "subscribe", true)) {
            m17184Y(uri);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "license=", true)) {
            m17187b0(uri);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "license", true)) {
            DeepLinkDispatcher.m40356b(m17176Q(), this, DeepLinkAction.l.f42042a, null, 0, logger2, 12, null);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "firewall_quick_actions", true)) {
            DeepLinkDispatcher.m40356b(m17176Q(), this, DeepLinkAction.k.f42041a, null, 0, logger2, 12, null);
            return;
        }
        if (StringsJVM.m8986I(strM17174O, "userscript", true)) {
            m17186a0(uri);
        } else if (StringsJVM.m8986I(strM17174O, "import_user_configuration", true)) {
            m17191f0(uri);
        } else if (StringsJVM.m8986I(strM17174O, "force_experiment_variant", true)) {
            m17190e0(uri);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m17184Y(Uri uri) {
        String strM39969g = Urlizer.f41809a.m39969g("location=", uri.toString());
        String strDecode = null;
        if (strM39969g != null) {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            }
        }
        if (strDecode == null) {
            f16094A.error("Location field is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f16094A;
        logger2.info("Receive custom filter location to add: " + strDecode);
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.AddCustomFilter(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: Z */
    public final void m17185Z(Uri uri) {
        String strDecode;
        Urlizer urlizer = Urlizer.f41809a;
        String strM39969g = urlizer.m39969g("address=", uri.toString());
        if (strM39969g == null) {
            strDecode = null;
        } else {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            } else {
                strDecode = null;
            }
        }
        if (strDecode == null) {
            f16094A.error("Address field is missing for uri: " + uri);
            return;
        }
        String strM39969g2 = urlizer.m39969g("name=", uri.toString());
        String strDecode2 = strM39969g2 != null ? Uri.decode(strM39969g2) : null;
        Logger2 logger2 = f16094A;
        logger2.info("Receive DNS server address to add: " + strDecode);
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.AddDnsServer(strDecode, strDecode2), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m17186a0(Uri uri) {
        String strM39969g = Urlizer.f41809a.m39969g("location=", uri.toString());
        String strDecode = null;
        if (strM39969g != null) {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            }
        }
        if (strDecode == null) {
            f16094A.error("Location field is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f16094A;
        logger2.info("Receive extension location to add: " + strDecode);
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.AddExtension(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m17187b0(Uri uri) {
        String strM39969g = Urlizer.f41809a.m39969g("license=", uri.toString());
        String strDecode = null;
        if (strM39969g != null) {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            }
        }
        if (strDecode == null) {
            f16094A.error("license missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f16094A;
        logger2.info("Receive license key: " + strDecode);
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.ActivateLicense(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m17188c0(Uri uri) {
        String strM39969g = Urlizer.f41809a.m39969g("json=", uri.toString());
        String strDecode = null;
        if (strM39969g != null) {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            }
        }
        if (strDecode == null) {
            f16094A.error("Settings json is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f16094A;
        logger2.info("Receive settings configuration to apply: " + strDecode);
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.ApplySettings(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m17189d0(Uri uri, ActivationStrategy strategy) {
        ActivationReturnTarget activationReturnTarget;
        String strM39969g = Urlizer.f41809a.m39969g("return_screen=", uri.toString());
        String strDecode = null;
        if (strM39969g != null) {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            }
        }
        if (strDecode == null) {
            f16094A.error("Address field is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f16094A;
        logger2.info("Receive license activation return place: " + strDecode);
        if (Intrinsics3.m34262b(strDecode, "license")) {
            activationReturnTarget = ActivationReturnTarget.License;
        } else {
            if (!Intrinsics3.m34262b(strDecode, NotificationCompat.CATEGORY_PROMO)) {
                logger2.error("Can't use return url, wrong return place: " + strDecode);
                return;
            }
            activationReturnTarget = ActivationReturnTarget.Promo;
        }
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.CheckActivation(strategy, activationReturnTarget), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m17190e0(Uri uri) {
        String strM39969g = Urlizer.f41809a.m39969g("value=", uri.toString());
        String strDecode = null;
        if (strM39969g != null) {
            if (strM39969g.length() <= 0) {
                strM39969g = null;
            }
            if (strM39969g != null) {
                strDecode = Uri.decode(strM39969g);
            }
        }
        if (strDecode == null) {
            f16094A.error("Variant value is missing for uri: " + uri);
            return;
        }
        f16094A.info("Force-pinning home basic-level variant: " + strDecode);
        m17177R().m7160d(m17178S().getExperimentName(), strDecode);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m17191f0(Uri uri) {
        Map<String, String> mapM17175P = m17175P(uri);
        Logger2 logger2 = f16094A;
        logger2.info("Receive settings configuration to import: " + mapM17175P);
        DeepLinkDispatcher.m40356b(m17176Q(), this, new DeepLinkAction.ImportSettings(mapM17175P), null, 0, logger2, 12, null);
    }
}
