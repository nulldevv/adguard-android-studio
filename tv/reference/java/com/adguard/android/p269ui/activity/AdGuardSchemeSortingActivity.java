package com.adguard.android.p269ui.activity;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import ch.qos.logback.classic.spi.CallerData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p020C1.RoutingActivity;
import p120N2.ExperimentManager;
import p137P1.ActivationStrategy;
import p146Q1.ActivationReturnTarget;
import p146Q1.DeepLinkAction;
import p146Q1.DeepLinkDispatcher;
import p146Q1.DeepLinkHandler;
import p181U0.SettingsManager;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p263c4.Navigation2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p444t4.Urlizer;
import p492y2.DI;
import p499z.HomeBasicLevelExperiment;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdGuardSchemeSortingActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0013\u0010\u001b\u001a\u00020\u0004*\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\u0015\u0010\u001c\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010 \u001a\u0004\b0\u00101¨\u00065"}, m19802d2 = {"Lcom/adguard/android/ui/activity/AdGuardSchemeSortingActivity;", "LC1/g;", "<init>", "()V", "Lm6/E;", "F", "Landroid/net/Uri;", "", "", "H", "(Landroid/net/Uri;)Ljava/util/Map;", "uri", "LP1/a;", "strategy", "V", "(Landroid/net/Uri;LP1/a;)V", "M", "N", "R", "(Landroid/net/Uri;)V", "Q", "U", "T", "S", "X", "W", "O", "P", "G", "(Landroid/net/Uri;)Ljava/lang/String;", "LU0/a;", "v", "Lm6/g;", "L", "()LU0/a;", "settingsManager", "LN2/b;", "w", "J", "()LN2/b;", "experimentManager", "LQ1/f;", "x", "I", "()LQ1/f;", "deepLinkHandler", "Lz/a;", "y", "K", "()Lz/a;", "homeBasicLevelExperiment", "z", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public static final Logger2 f9613A = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AdGuardSchemeSortingActivity.class));

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3686b extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9619e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3686b(String str) {
            super(0);
            this.f9619e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9619e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3687c extends Lambda implements InterfaceC0107a<ExperimentManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9620e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3687c(String str) {
            super(0);
            this.f9620e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N2.b, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ExperimentManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ExperimentManager.class), this.f9620e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3688d extends Lambda implements InterfaceC0107a<DeepLinkHandler> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9621e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3688d(String str) {
            super(0);
            this.f9621e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Q1.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final DeepLinkHandler invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DeepLinkHandler.class), this.f9621e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.AdGuardSchemeSortingActivity$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3689e extends Lambda implements InterfaceC0107a<HomeBasicLevelExperiment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9622e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3689e(String str) {
            super(0);
            this.f9622e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, z.a] */
        @Override // p016B6.InterfaceC0107a
        public final HomeBasicLevelExperiment invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(HomeBasicLevelExperiment.class), this.f9622e);
        }
    }

    public AdGuardSchemeSortingActivity() {
        super("scheme-sorting-activity");
        DI di = DI.f21784a;
        this.settingsManager = LazyJVM.m21605a(new C3686b(null));
        this.experimentManager = LazyJVM.m21605a(new C3687c(null));
        this.deepLinkHandler = LazyJVM.m21605a(new C3688d(null));
        this.homeBasicLevelExperiment = LazyJVM.m21605a(new C3689e(null));
    }

    @Override // p463v3.RoutingActivity2
    /* JADX INFO: renamed from: F */
    public void mo10976F() {
        Uri data = getIntent().getData();
        if (data != null) {
            m10986P(data);
        }
        finish();
    }

    /* JADX INFO: renamed from: G */
    public final String m10977G(Uri uri) {
        String string = uri.toString();
        Intrinsics.m19858e(string, "toString(...)");
        String str = "adguard://";
        if (!StringsJVM.m7134K(string, "adguard://", false, 2, null)) {
            String string2 = uri.toString();
            Intrinsics.m19858e(string2, "toString(...)");
            str = "adguard:";
            if (!StringsJVM.m7134K(string2, "adguard:", false, 2, null)) {
                return null;
            }
        }
        String string3 = uri.toString();
        Intrinsics.m19858e(string3, "toString(...)");
        return Strings2.m7167Q0(string3, str, null, 2, null);
    }

    /* JADX INFO: renamed from: H */
    public final Map<String, String> m10978H(Uri uri) {
        Intrinsics.m19859f(uri, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = uri.toString();
        Intrinsics.m19858e(string, "toString(...)");
        int iM7190c0 = Strings2.m7190c0(string, CallerData.f8635NA, 0, false, 6, null);
        if (iM7190c0 < 0) {
            return linkedHashMap;
        }
        String strSubstring = string.substring(iM7190c0 + 1);
        Intrinsics.m19858e(strSubstring, "substring(...)");
        Iterator it = Strings2.m7148D0(strSubstring, new String[]{"&"}, false, 0, 6, null).iterator();
        while (it.hasNext()) {
            List listM7148D0 = Strings2.m7148D0((String) it.next(), new String[]{"="}, false, 0, 6, null);
            if (listM7148D0.size() == 2 || (!StringsJVM.m7143y((CharSequence) listM7148D0.get(0)) && !StringsJVM.m7143y((CharSequence) listM7148D0.get(1)))) {
                String strM24772e = Urlizer.f20800a.m24772e((String) listM7148D0.get(1));
                if (strM24772e != null) {
                    linkedHashMap.put(listM7148D0.get(0), strM24772e);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: I */
    public final DeepLinkHandler m10979I() {
        return (DeepLinkHandler) this.deepLinkHandler.getValue();
    }

    /* JADX INFO: renamed from: J */
    public final ExperimentManager m10980J() {
        return (ExperimentManager) this.experimentManager.getValue();
    }

    /* JADX INFO: renamed from: K */
    public final HomeBasicLevelExperiment m10981K() {
        return (HomeBasicLevelExperiment) this.homeBasicLevelExperiment.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final SettingsManager m10982L() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m10983M() {
        DeepLinkDispatcher.m5365b(m10979I(), this, DeepLinkAction.i.f4692a, null, 0, f9613A, 12, null);
    }

    /* JADX INFO: renamed from: N */
    public final void m10984N() {
        DeepLinkDispatcher.m5365b(m10979I(), this, DeepLinkAction.j.f4693a, null, 0, f9613A, 12, null);
    }

    /* JADX INFO: renamed from: O */
    public final void m10985O() {
        f9613A.warn("Onboarding don't shown, navigate to splash activity");
        Navigation2.m10260i(Navigation2.f8517a, this, SplashActivity.class, null, null, getIntent().getData(), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL, 8, null);
    }

    /* JADX INFO: renamed from: P */
    public final void m10986P(Uri uri) {
        Logger2 logger2 = f9613A;
        logger2.info("Start processing uri: " + uri);
        String strM10977G = m10977G(uri);
        if (strM10977G == null) {
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "apply_settings", true)) {
            m10991U(uri);
            return;
        }
        if (!m10982L().mo6449e1()) {
            m10985O();
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "check_license_activation", true)) {
            m10992V(uri, ActivationStrategy.License);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "check_trial_activation", true)) {
            m10992V(uri, ActivationStrategy.Trial);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "apps_management", true)) {
            m10983M();
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "apps_operating_through_proxy", true)) {
            m10984N();
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "add_dns_server", true)) {
            m10988R(uri);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "subscribe", true)) {
            m10987Q(uri);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "license=", true)) {
            m10990T(uri);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "license", true)) {
            DeepLinkDispatcher.m5365b(m10979I(), this, DeepLinkAction.l.f4695a, null, 0, logger2, 12, null);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "firewall_quick_actions", true)) {
            DeepLinkDispatcher.m5365b(m10979I(), this, DeepLinkAction.k.f4694a, null, 0, logger2, 12, null);
            return;
        }
        if (StringsJVM.m7132I(strM10977G, "userscript", true)) {
            m10989S(uri);
        } else if (StringsJVM.m7132I(strM10977G, "import_user_configuration", true)) {
            m10994X(uri);
        } else if (StringsJVM.m7132I(strM10977G, "force_experiment_variant", true)) {
            m10993W(uri);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m10987Q(Uri uri) {
        String strM24774g = Urlizer.f20800a.m24774g("location=", uri.toString());
        String strDecode = null;
        if (strM24774g != null) {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            }
        }
        if (strDecode == null) {
            f9613A.error("Location field is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f9613A;
        logger2.info("Receive custom filter location to add: " + strDecode);
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.AddCustomFilter(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX INFO: renamed from: R */
    public final void m10988R(Uri uri) {
        String strDecode;
        Urlizer urlizer = Urlizer.f20800a;
        String strM24774g = urlizer.m24774g("address=", uri.toString());
        if (strM24774g == null) {
            strDecode = null;
        } else {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            } else {
                strDecode = null;
            }
        }
        if (strDecode == null) {
            f9613A.error("Address field is missing for uri: " + uri);
            return;
        }
        String strM24774g2 = urlizer.m24774g("name=", uri.toString());
        String strDecode2 = strM24774g2 != null ? Uri.decode(strM24774g2) : null;
        Logger2 logger2 = f9613A;
        logger2.info("Receive DNS server address to add: " + strDecode);
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.AddDnsServer(strDecode, strDecode2), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: S */
    public final void m10989S(Uri uri) {
        String strM24774g = Urlizer.f20800a.m24774g("location=", uri.toString());
        String strDecode = null;
        if (strM24774g != null) {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            }
        }
        if (strDecode == null) {
            f9613A.error("Location field is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f9613A;
        logger2.info("Receive extension location to add: " + strDecode);
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.AddExtension(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: T */
    public final void m10990T(Uri uri) {
        String strM24774g = Urlizer.f20800a.m24774g("license=", uri.toString());
        String strDecode = null;
        if (strM24774g != null) {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            }
        }
        if (strDecode == null) {
            f9613A.error("license missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f9613A;
        logger2.info("Receive license key: " + strDecode);
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.ActivateLicense(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: U */
    public final void m10991U(Uri uri) {
        String strM24774g = Urlizer.f20800a.m24774g("json=", uri.toString());
        String strDecode = null;
        if (strM24774g != null) {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            }
        }
        if (strDecode == null) {
            f9613A.error("Settings json is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f9613A;
        logger2.info("Receive settings configuration to apply: " + strDecode);
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.ApplySettings(strDecode), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m10992V(Uri uri, ActivationStrategy strategy) {
        ActivationReturnTarget activationReturnTarget;
        String strM24774g = Urlizer.f20800a.m24774g("return_screen=", uri.toString());
        String strDecode = null;
        if (strM24774g != null) {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            }
        }
        if (strDecode == null) {
            f9613A.error("Address field is missing for uri: " + uri);
            return;
        }
        Logger2 logger2 = f9613A;
        logger2.info("Receive license activation return place: " + strDecode);
        if (Intrinsics.m19854a(strDecode, "license")) {
            activationReturnTarget = ActivationReturnTarget.License;
        } else {
            if (!Intrinsics.m19854a(strDecode, NotificationCompat.CATEGORY_PROMO)) {
                logger2.error("Can't use return url, wrong return place: " + strDecode);
                return;
            }
            activationReturnTarget = ActivationReturnTarget.Promo;
        }
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.CheckActivation(strategy, activationReturnTarget), null, 0, logger2, 12, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m10993W(Uri uri) {
        String strM24774g = Urlizer.f20800a.m24774g("value=", uri.toString());
        String strDecode = null;
        if (strM24774g != null) {
            if (strM24774g.length() <= 0) {
                strM24774g = null;
            }
            if (strM24774g != null) {
                strDecode = Uri.decode(strM24774g);
            }
        }
        if (strDecode == null) {
            f9613A.error("Variant value is missing for uri: " + uri);
            return;
        }
        f9613A.info("Force-pinning home basic-level variant: " + strDecode);
        m10980J().m4515d(m10981K().getExperimentName(), strDecode);
    }

    /* JADX INFO: renamed from: X */
    public final void m10994X(Uri uri) {
        Map<String, String> mapM10978H = m10978H(uri);
        Logger2 logger2 = f9613A;
        logger2.info("Receive settings configuration to import: " + mapM10978H);
        DeepLinkDispatcher.m5365b(m10979I(), this, new DeepLinkAction.ImportSettings(mapM10978H), null, 0, logger2, 12, null);
    }
}
