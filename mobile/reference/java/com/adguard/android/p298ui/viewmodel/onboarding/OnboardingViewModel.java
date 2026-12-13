package com.adguard.android.p298ui.viewmodel.onboarding;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.filtering.StealthModeLevel;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.service.vpn.LocalVpnService;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p032D1.Links;
import p084I3.DnsProvider;
import p084I3.FeaturedDnsServer;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p343g5.RealTimeLiveData;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p530x5.Countable;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a, reason: use source file name */
/* JADX INFO: compiled from: OnboardingViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0004\u008c\u00018:B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020!2\u0006\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b'\u0010&J\u0015\u0010*\u001a\u00020!2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020!2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020!¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020/2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020!¢\u0006\u0004\b2\u0010.J\r\u00103\u001a\u00020!¢\u0006\u0004\b3\u0010.J\r\u00104\u001a\u00020!¢\u0006\u0004\b4\u0010.J\r\u00105\u001a\u00020!¢\u0006\u0004\b5\u0010.J\r\u00106\u001a\u00020!¢\u0006\u0004\b6\u0010.J\r\u00107\u001a\u00020!¢\u0006\u0004\b7\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010FR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010GR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010HR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010IR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010#R\"\u0010U\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010Y\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u0010R\"\u0004\bX\u0010TR\"\u0010]\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010P\u001a\u0004\b[\u0010R\"\u0004\b\\\u0010TR\"\u0010a\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010P\u001a\u0004\b_\u0010R\"\u0004\b`\u0010TR$\u0010d\u001a\u00020/2\u0006\u0010b\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bc\u0010P\u001a\u0004\b^\u0010RR\u001f\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010f0e8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010jR\u001f\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010f0e8\u0006¢\u0006\f\n\u0004\bl\u0010h\u001a\u0004\bm\u0010jR\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020o0e8\u0006¢\u0006\f\n\u0004\bp\u0010h\u001a\u0004\bJ\u0010jR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020/0e8\u0006¢\u0006\f\n\u0004\br\u0010h\u001a\u0004\bc\u0010jR$\u0010w\u001a\u00020\u001c2\u0006\u0010b\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bt\u0010vR\"\u0010z\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bx\u0010P\u001a\u0004\bg\u0010R\"\u0004\by\u0010TR\u0017\u0010{\u001a\u00020/8\u0006¢\u0006\f\n\u0004\bm\u0010P\u001a\u0004\bV\u0010RR\u0017\u0010\u007f\u001a\u00020|8\u0006¢\u0006\f\n\u0004\bi\u0010}\u001a\u0004\bZ\u0010~R\u0018\u0010\u0080\u0001\u001a\u00020|8\u0006¢\u0006\f\n\u0004\b0\u0010}\u001a\u0004\bp\u0010~R\u0017\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010\u0082\u0001R\u0012\u0010\u0084\u0001\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\br\u0010RR'\u0010\u0087\u0001\u001a\u00020/2\u0007\u0010\u0085\u0001\u001a\u00020/8F@FX\u0086\u000e¢\u0006\r\u001a\u0004\bl\u0010R\"\u0005\b\u0086\u0001\u0010TR'\u0010\u0089\u0001\u001a\u00020/2\u0007\u0010\u0085\u0001\u001a\u00020/8F@FX\u0086\u000e¢\u0006\r\u001a\u0004\bO\u0010R\"\u0005\b\u0088\u0001\u0010TR'\u0010\u008b\u0001\u001a\u00020/2\u0007\u0010\u0085\u0001\u001a\u00020/8F@FX\u0086\u000e¢\u0006\r\u001a\u0004\bx\u0010R\"\u0005\b\u008a\u0001\u0010T¨\u0006\u008d\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a;", "LM5/a;", "LD1/h;", "links", "La1/a;", "settingsManager", "Lj1/c;", "uiSettingsManager", "LJ/i;", "httpsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LY0/c;", "protectionSettingsManager", "LK0/a;", "plusManager", "Lx/a;", "distributionManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LD1/h;La1/a;Lj1/c;LJ/i;Lcom/adguard/android/management/filtering/a;Ly/c;LY0/c;LK0/a;Lx/a;LJ3/t;Lm3/N;)V", "", "code", "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", "H", "(I)Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "privacyLevel", "Le7/E;", "k", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V", "id", "l", "(I)V", "S", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "E", "(Landroid/content/Context;)V", "D", "I", "()V", "", "A", "(Landroid/content/Context;)Z", "G", "F", "j", "C", "B", IntegerTokenConverter.CONVERTER_KEY, "b", "LD1/h;", "c", "La1/a;", DateTokenConverter.CONVERTER_KEY, "Lj1/c;", "e", "LJ/i;", "f", "Lcom/adguard/android/management/filtering/a;", "g", "Ly/c;", "h", "LY0/c;", "LK0/a;", "Lx/a;", "LJ3/t;", "Lm3/N;", "m", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "getPrivacyLevel", "()Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "O", "n", "Z", "getSocialProtection", "()Z", "Q", "(Z)V", "socialProtection", "o", "getFilterSearchAds", "M", "filterSearchAds", "p", "getBlockAnnoyances", "J", "blockAnnoyances", "q", "getBrowsingSecurity", "K", "browsingSecurity", "<set-?>", "r", "functionalityAvailable", "Lg5/l;", "Lcom/adguard/android/ui/viewmodel/onboarding/a$b;", "s", "Lg5/l;", "z", "()Lg5/l;", "welcomeLiveData", "t", "y", "vpnLiveData", "Lcom/adguard/android/ui/viewmodel/onboarding/a$a;", "u", "annoyancesLiveData", "v", "functionalityAvailableLiveData", "w", "Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", "()Lcom/adguard/android/ui/viewmodel/onboarding/OnboardingDisplayStrategy;", "strategy", "x", "N", "navigatedFromGeneralSettings", "disableYoutubePlayer", "", "Ljava/lang/String;", "()Ljava/lang/String;", "eulaLink", "privacyPolicyLink", "Lm3/L;", "Lm3/L;", "singleThread", "promoScreenShown", "value", "P", "privacyPolicy", "L", "crashReporting", "R", "technicalAndInteractionData", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final String privacyPolicyLink;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public c privacyLevel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean socialProtection;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean filterSearchAds;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean blockAnnoyances;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean browsingSecurity;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public boolean functionalityAvailable;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final RealTimeLiveData<b> welcomeLiveData;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final RealTimeLiveData<b> vpnLiveData;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final RealTimeLiveData<a> annoyancesLiveData;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final RealTimeLiveData<Boolean> functionalityAvailableLiveData;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public OnboardingDisplayStrategy strategy;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean navigatedFromGeneralSettings;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final boolean disableYoutubePlayer;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final String eulaLink;

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$a */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$a;", "", "", "Lp1/d;", "list", "", "filterPolicy", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "Ljava/lang/String;", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<FilterWithMeta> list;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String filterPolicy;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends FilterWithMeta> list, String filterPolicy) {
            Intrinsics3.m34267g(list, "list");
            Intrinsics3.m34267g(filterPolicy, "filterPolicy");
            this.list = list;
            this.filterPolicy = filterPolicy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getFilterPolicy() {
            return this.filterPolicy;
        }

        /* JADX INFO: renamed from: b */
        public final List<FilterWithMeta> m23668b() {
            return this.list;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$b */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\t\u001a\u0004\b\f\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\n¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$b;", "", "", "httpsCaInstalled", "vpnPrepared", "vpnMode", "<init>", "(ZZZ)V", "a", "Z", "()Z", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean httpsCaInstalled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean vpnPrepared;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean vpnMode;

        public b(boolean z9, boolean z10, boolean z11) {
            this.httpsCaInstalled = z9;
            this.vpnPrepared = z10;
            this.vpnMode = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getHttpsCaInstalled() {
            return this.httpsCaInstalled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getVpnMode() {
            return this.vpnMode;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getVpnPrepared() {
            return this.vpnPrepared;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$c */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "", "<init>", "(Ljava/lang/String;I)V", "Standard", "High", "None", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        Standard,
        High,
        None;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$d */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24955a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.Standard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24955a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$e */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Set<Integer> setMo16568p7 = OnboardingViewModel.this.filteringManager.mo16568p7();
            List<Integer> listM16597d = FilteringManager.INSTANCE.m16597d();
            OnboardingViewModel onboardingViewModel = OnboardingViewModel.this;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM16597d.iterator();
            while (it.hasNext()) {
                FilterWithMeta filterWithMetaMo16488L3 = onboardingViewModel.filteringManager.mo16488L3(((Number) it.next()).intValue());
                if (filterWithMetaMo16488L3 != null) {
                    arrayList.add(filterWithMetaMo16488L3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj).m37226b()))) {
                    arrayList2.add(obj);
                }
            }
            OnboardingViewModel.this.m23653m().postValue(new a(arrayList2, OnboardingViewModel.this.links.mo1652i()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$f */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingViewModel onboardingViewModel = OnboardingViewModel.this;
            onboardingViewModel.functionalityAvailable = PlusStateExtensions.m7806a(PlusManager.b.m7019a(onboardingViewModel.plusManager, null, null, 3, null));
            OnboardingViewModel.this.m23658r().postValue(Boolean.valueOf(OnboardingViewModel.this.getFunctionalityAvailable()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$g */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f24959i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.f24959i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingViewModel.this.m23665y().postValue(new b(OnboardingViewModel.this.httpsFilteringManager.mo6546B4().m6683d(), LocalVpnService.INSTANCE.m17072o(this.f24959i), OnboardingViewModel.this.protectionSettingsManager.mo13726w3() == RoutingMode.LocalVpn));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.viewmodel.onboarding.a$h */
    /* JADX INFO: compiled from: OnboardingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f24961i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.f24961i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingViewModel.this.m23666z().postValue(new b(OnboardingViewModel.this.httpsFilteringManager.mo6546B4().m6683d(), LocalVpnService.INSTANCE.m17072o(this.f24961i), OnboardingViewModel.this.protectionSettingsManager.mo13726w3() == RoutingMode.LocalVpn));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnboardingViewModel(Links links, SettingsManager settingsManager, UiSettingsManager uiSettingsManager, HttpsFilteringManager httpsFilteringManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, ProtectionSettingsManager protectionSettingsManager, PlusManager plusManager, DistributionManager distributionManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.links = links;
        this.settingsManager = settingsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.plusManager = plusManager;
        this.distributionManager = distributionManager;
        this.eventsManager = eventsManager;
        this.threading = threading;
        this.privacyLevel = c.Standard;
        this.socialProtection = true;
        this.filterSearchAds = true;
        this.welcomeLiveData = new RealTimeLiveData<>();
        this.vpnLiveData = new RealTimeLiveData<>();
        this.annoyancesLiveData = new RealTimeLiveData<>();
        this.functionalityAvailableLiveData = new RealTimeLiveData<>();
        this.strategy = OnboardingDisplayStrategy.Base;
        this.disableYoutubePlayer = distributionManager.mo39729e();
        this.eulaLink = links.mo1648f0("onboarding");
        this.privacyPolicyLink = links.mo1656m("onboarding");
        this.singleThread = threading.mo34954b("onboarding-view-model");
    }

    /* JADX INFO: renamed from: A */
    public final boolean m23630A(Context context) {
        Intrinsics3.m34267g(context, "context");
        return LocalVpnService.INSTANCE.m17072o(context);
    }

    /* JADX INFO: renamed from: B */
    public final void m23631B() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: C */
    public final void m23632C() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: D */
    public final void m23633D(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.threading.getBackground().mo34931d(new g(context));
    }

    /* JADX INFO: renamed from: E */
    public final void m23634E(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.threading.getBackground().mo34931d(new h(context));
    }

    /* JADX INFO: renamed from: F */
    public final void m23635F() {
        this.vpnLiveData.setValue(null);
    }

    /* JADX INFO: renamed from: G */
    public final void m23636G() {
        this.welcomeLiveData.setValue(null);
    }

    /* JADX INFO: renamed from: H */
    public final OnboardingDisplayStrategy m23637H(int code) {
        OnboardingDisplayStrategy onboardingDisplayStrategy = (OnboardingDisplayStrategy) Countable.a.ofOrNull$default(OnboardingDisplayStrategy.INSTANCE, code, null, 2, null);
        return onboardingDisplayStrategy == null ? OnboardingDisplayStrategy.Base : onboardingDisplayStrategy;
    }

    /* JADX INFO: renamed from: I */
    public final void m23638I() {
        this.settingsManager.mo14270d8(true);
    }

    /* JADX INFO: renamed from: J */
    public final void m23639J(boolean z9) {
        this.blockAnnoyances = z9;
    }

    /* JADX INFO: renamed from: K */
    public final void m23640K(boolean z9) {
        this.browsingSecurity = z9;
    }

    /* JADX INFO: renamed from: L */
    public final void m23641L(boolean z9) {
        this.settingsManager.mo14277h7(z9);
    }

    /* JADX INFO: renamed from: M */
    public final void m23642M(boolean z9) {
        this.filterSearchAds = z9;
    }

    /* JADX INFO: renamed from: N */
    public final void m23643N(boolean z9) {
        this.navigatedFromGeneralSettings = z9;
    }

    /* JADX INFO: renamed from: O */
    public final void m23644O(c cVar) {
        Intrinsics3.m34267g(cVar, "<set-?>");
        this.privacyLevel = cVar;
    }

    /* JADX INFO: renamed from: P */
    public final void m23645P(boolean z9) {
        this.settingsManager.mo14262Y3(z9);
    }

    /* JADX INFO: renamed from: Q */
    public final void m23646Q(boolean z9) {
        this.socialProtection = z9;
    }

    /* JADX INFO: renamed from: R */
    public final void m23647R(boolean z9) {
        this.settingsManager.mo14290p6(z9);
        if (z9) {
            this.eventsManager.mo6792a();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m23648S(int code) {
        this.strategy = m23637H(code);
    }

    /* JADX INFO: renamed from: i */
    public final void m23649i() {
        this.filteringManager.mo16490L9(FilteringManager.INSTANCE.m16597d());
    }

    /* JADX INFO: renamed from: j */
    public final void m23650j() {
        this.filteringManager.mo16475F5(!this.filterSearchAds);
        this.filteringManager.mo16484H7(this.socialProtection || this.blockAnnoyances);
        Iterator<T> it = FilteringManager.INSTANCE.m16596c().iterator();
        while (it.hasNext()) {
            this.filteringManager.mo16552ja((FilterGroup) it.next());
        }
        boolean z9 = this.blockAnnoyances;
        boolean z10 = this.socialProtection;
        if (z9 == z10) {
            Iterator<T> it2 = FilteringManager.INSTANCE.m16597d().iterator();
            while (it2.hasNext()) {
                m23652l(((Number) it2.next()).intValue());
            }
            Iterator<T> it3 = FilteringManager.INSTANCE.m16598e().iterator();
            while (it3.hasNext()) {
                m23652l(((Number) it3.next()).intValue());
            }
        } else if (z9) {
            Iterator<T> it4 = FilteringManager.INSTANCE.m16597d().iterator();
            while (it4.hasNext()) {
                m23652l(((Number) it4.next()).intValue());
            }
        } else if (z10) {
            Iterator<T> it5 = FilteringManager.INSTANCE.m16598e().iterator();
            while (it5.hasNext()) {
                m23652l(((Number) it5.next()).intValue());
            }
        }
        if (this.browsingSecurity) {
            this.filteringManager.mo16544i5(true);
            this.filteringManager.mo16498Q4(FilterGroup.Security);
        } else {
            this.filteringManager.mo16544i5(false);
            this.filteringManager.mo16552ja(FilterGroup.Security);
        }
        int i10 = d.f24955a[this.privacyLevel.ordinal()];
        if (i10 == 1) {
            this.filteringManager.mo16585ub(false);
            this.filteringManager.mo16552ja(FilterGroup.Privacy);
        } else if (i10 == 2) {
            this.filteringManager.mo16498Q4(FilterGroup.Privacy);
            this.filteringManager.mo16561m6(StealthModeLevel.Standard);
            this.filteringManager.mo16585ub(true);
        } else if (i10 == 3) {
            this.filteringManager.mo16498Q4(FilterGroup.Privacy);
            this.filteringManager.mo16561m6(StealthModeLevel.High);
            this.filteringManager.mo16585ub(true);
        }
        m23651k(this.privacyLevel);
    }

    /* JADX INFO: renamed from: k */
    public final void m23651k(c privacyLevel) {
        Object next;
        List<String> listM6263d;
        if (privacyLevel == c.None || privacyLevel == c.Standard) {
            return;
        }
        this.dnsFilteringManager.mo40053L6(true);
        this.dnsFilteringManager.mo40113m5(true);
        List<DnsProvider> listMo40135u3 = this.dnsFilteringManager.mo40135u3();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo40135u3.iterator();
        while (it.hasNext()) {
            List<FeaturedDnsServer> listM6259g = ((DnsProvider) it.next()).m6259g();
            if (listM6259g == null) {
                listM6259g = Collections4.m28624m();
            }
            MutableCollections.m28640C(arrayList, listM6259g);
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            } else {
                next = it2.next();
                listM6263d = ((FeaturedDnsServer) next).m6263d();
            }
        } while (!(!(listM6263d == null || listM6263d.isEmpty())));
        FeaturedDnsServer featuredDnsServer = (FeaturedDnsServer) next;
        if (featuredDnsServer != null) {
            this.dnsFilteringManager.mo40080Z9(featuredDnsServer);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m23652l(int id) {
        FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(id);
        if (filterWithMetaMo16488L3 != null) {
            this.filteringManager.mo16513Y9(filterWithMetaMo16488L3, true);
        }
    }

    /* JADX INFO: renamed from: m */
    public final RealTimeLiveData<a> m23653m() {
        return this.annoyancesLiveData;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m23654n() {
        return this.settingsManager.mo14274f();
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getDisableYoutubePlayer() {
        return this.disableYoutubePlayer;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getEulaLink() {
        return this.eulaLink;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getFunctionalityAvailable() {
        return this.functionalityAvailable;
    }

    /* JADX INFO: renamed from: r */
    public final RealTimeLiveData<Boolean> m23658r() {
        return this.functionalityAvailableLiveData;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getNavigatedFromGeneralSettings() {
        return this.navigatedFromGeneralSettings;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m23660t() {
        return this.settingsManager.mo14276h2();
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getPrivacyPolicyLink() {
        return this.privacyPolicyLink;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m23662v() {
        return this.uiSettingsManager.mo32988Y0();
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final OnboardingDisplayStrategy getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m23664x() {
        return this.settingsManager.mo14255N();
    }

    /* JADX INFO: renamed from: y */
    public final RealTimeLiveData<b> m23665y() {
        return this.vpnLiveData;
    }

    /* JADX INFO: renamed from: z */
    public final RealTimeLiveData<b> m23666z() {
        return this.welcomeLiveData;
    }
}
