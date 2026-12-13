package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import p003A2.StringExtensions;
import p323h3.DecodedValue;
import p376m6.Unit;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.y, reason: use source file name */
/* JADX INFO: compiled from: GeneralSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b?\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bR.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\"\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010%\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R.\u0010)\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R.\u0010-\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010!R.\u00101\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!R.\u00104\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001d\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R.\u00107\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b5\u0010\r\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b6\u0010\u0011R.\u00109\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\r\u001a\u0004\b8\u0010\u000f\"\u0004\b\u0007\u0010\u0011R.\u0010;\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001d\u001a\u0004\b:\u0010\u001f\"\u0004\b&\u0010!R.\u0010>\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R.\u0010B\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010\u0015\u001a\u0004\b@\u0010\u0017\"\u0004\bA\u0010\u0019R.\u0010E\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001d\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u0010!R.\u0010H\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\r\u001a\u0004\bF\u0010\u000f\"\u0004\bG\u0010\u0011R.\u0010L\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010\r\u001a\u0004\bJ\u0010\u000f\"\u0004\bK\u0010\u0011R.\u0010O\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010\u001d\u001a\u0004\bM\u0010\u001f\"\u0004\bN\u0010!R.\u0010R\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010\u0015\u001a\u0004\bQ\u0010\u0017\"\u0004\b?\u0010\u0019R.\u0010S\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001d\u001a\u0004\b\f\u0010\u001f\"\u0004\bI\u0010!R.\u0010U\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bT\u0010\r\u001a\u0004\b5\u0010\u000f\"\u0004\b*\u0010\u0011R.\u0010X\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u001d\u001a\u0004\bV\u0010\u001f\"\u0004\bW\u0010!R.\u0010Z\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010\r\u001a\u0004\bY\u0010\u000f\"\u0004\b.\u0010\u0011R.\u0010a\u001a\u0004\u0018\u00010[2\b\u0010\u000b\u001a\u0004\u0018\u00010[8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b\t\u0010^\"\u0004\b_\u0010`R(\u0010g\u001a\u0004\u0018\u00010b2\b\u0010\u000b\u001a\u0004\u0018\u00010b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR(\u0010l\u001a\u0004\u0018\u00010h2\b\u0010\u000b\u001a\u0004\u0018\u00010h8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010i\"\u0004\bj\u0010kR(\u0010q\u001a\u0004\u0018\u00010m2\b\u0010\u000b\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\\\u0010n\"\u0004\bo\u0010pR(\u0010w\u001a\u0004\u0018\u00010r2\b\u0010\u000b\u001a\u0004\u0018\u00010r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR(\u0010|\u001a\u0004\u0018\u00010x2\b\u0010\u000b\u001a\u0004\u0018\u00010x8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\by\u0010z\"\u0004\bT\u0010{R \u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020\u00130}8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u0010~R/\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0080\u00012\t\u0010\u000b\u001a\u0005\u0018\u00010\u0080\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0086\u0001"}, m19802d2 = {"Lt1/y;", "Lt1/x;", "Lr3/b;", "prefsAdapter", "secretsAdapter", "<init>", "(Lr3/b;Lr3/b;)V", "a", "Lr3/b;", "b", "", "value", "c", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "q", "(Ljava/lang/String;)V", "webmasterId", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "P", "()Ljava/lang/Integer;", "A", "(Ljava/lang/Integer;)V", "couponId", "", "e", "Ljava/lang/Boolean;", "T", "()Ljava/lang/Boolean;", "w", "(Ljava/lang/Boolean;)V", "privacyPolicy", "f", "z", "automaticCrashReporting", "g", "m", "p", "technicalAndInteractionData", "h", "s0", "j", "onboardingFirstShown", IntegerTokenConverter.CONVERTER_KEY, "u", "setOnboardingSecondShown", "onboardingSecondShown", "l", "setProtectionHasBeenStartedOnce", "protectionHasBeenStartedOnce", "k", "s", "deviceFallbackId", "M", "userEmail", "i0", "autoStart", "C", "setHighContrastTheme", "highContrastTheme", "o", "J", "setWatchdogPeriod", "watchdogPeriod", "d0", "setWatchdogEnabled", "watchdogEnabled", "a0", "n0", "languageCode", "r", "Y", "x", "languageAgreedWithSystem", "B", "setAutoUpdateEnabled", "autoUpdateEnabled", "t", "c0", "updateNotificationShowsCount", "updateBadgeActive", "v", "lastSeenUpdateVersion", "o0", "setUpdateOnlyViaWiFi", "updateOnlyViaWiFi", "Q", "eventsSyntheticId", "", "y", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setFirstOpenTimeInMs", "(Ljava/lang/Long;)V", "firstOpenTimeInMs", "Lcom/adguard/android/storage/LogLevel;", "F", "()Lcom/adguard/android/storage/LogLevel;", "t0", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "Lcom/adguard/android/storage/Theme;", "()Lcom/adguard/android/storage/Theme;", "setTheme", "(Lcom/adguard/android/storage/Theme;)V", "theme", "Lcom/adguard/android/storage/TVTheme;", "()Lcom/adguard/android/storage/TVTheme;", "setTvTheme", "(Lcom/adguard/android/storage/TVTheme;)V", "tvTheme", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "W", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "setAutoUpdatePeriod", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "Lcom/adguard/android/storage/UpdateChannel;", "V", "()Lcom/adguard/android/storage/UpdateChannel;", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "Lh3/a;", "()Lh3/a;", "storedUpdateChannel", "Lcom/adguard/android/management/protection/PauseDuration;", "f0", "()Lcom/adguard/android/management/protection/PauseDuration;", "setPauseProtectionDuration", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class GeneralSettingsStorageImpl implements GeneralSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PreferencesAdapter secretsAdapter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String webmasterId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Integer couponId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean privacyPolicy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean automaticCrashReporting;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Boolean technicalAndInteractionData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean onboardingFirstShown;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Boolean onboardingSecondShown;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Boolean protectionHasBeenStartedOnce;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public String deviceFallbackId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public String userEmail;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Boolean autoStart;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Boolean highContrastTheme;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Integer watchdogPeriod;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Boolean watchdogEnabled;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public String languageCode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public String languageAgreedWithSystem;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Boolean autoUpdateEnabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Integer updateNotificationShowsCount;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Boolean updateBadgeActive;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public String lastSeenUpdateVersion;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Boolean updateOnlyViaWiFi;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public String eventsSyntheticId;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Long firstOpenTimeInMs;

    public GeneralSettingsStorageImpl(PreferencesAdapter prefsAdapter, PreferencesAdapter secretsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(secretsAdapter, "secretsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.secretsAdapter = secretsAdapter;
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: A */
    public void mo24648A(Integer num) {
        this.prefsAdapter.mo18793n(StorageKey2.CouponId, num);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: B */
    public Boolean mo24649B() {
        return this.prefsAdapter.mo18780a(StorageKey2.AutoUpdateEnabled, this.autoUpdateEnabled);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: C */
    public Boolean mo24650C() {
        return this.prefsAdapter.mo18780a(StorageKey2.HighContrastTheme, this.highContrastTheme);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: F */
    public LogLevel mo24651F() {
        LogLevel logLevel;
        StorageKey2 storageKey2 = StorageKey2.LogLevel;
        synchronized (storageKey2) {
            logLevel = (LogLevel) this.prefsAdapter.mo18789j(storageKey2, LogLevel.INSTANCE);
        }
        return logLevel;
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: J */
    public Integer mo24652J() {
        return this.prefsAdapter.mo18795p(StorageKey2.WatchdogPeriod, this.watchdogPeriod);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: M */
    public String mo24653M() {
        return this.prefsAdapter.mo18782c(StorageKey2.UserEmail, this.userEmail);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: P */
    public Integer mo24654P() {
        return this.prefsAdapter.mo18795p(StorageKey2.CouponId, this.couponId);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: Q */
    public String mo24655Q() {
        String strMo18782c = this.prefsAdapter.mo18782c(StorageKey2.EventsSyntheticId, this.eventsSyntheticId);
        if (strMo18782c != null) {
            return (String) StringExtensions.m110e(strMo18782c);
        }
        return null;
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: T */
    public Boolean mo24656T() {
        return this.prefsAdapter.mo18780a(StorageKey2.PrivacyPolicy, this.privacyPolicy);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: V */
    public UpdateChannel mo24657V() {
        return mo24687t().m15355a();
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: W */
    public AutoUpdatePeriod mo24658W() {
        return (AutoUpdatePeriod) this.prefsAdapter.mo18789j(StorageKey2.AutoUpdatePeriod, AutoUpdatePeriod.INSTANCE);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: Y */
    public String mo24659Y() {
        return this.prefsAdapter.mo18782c(StorageKey2.LanguageAgreedWithSystem, this.languageAgreedWithSystem);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: a */
    public void mo24660a(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.UserEmail, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: a0 */
    public String mo24661a0() {
        return this.prefsAdapter.mo18782c(StorageKey2.LanguageCode, this.languageCode);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: b */
    public Long mo24662b() {
        return this.prefsAdapter.mo18784e(StorageKey2.FirstOpenTimeInMs, this.firstOpenTimeInMs);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: c */
    public Boolean mo24663c() {
        return this.prefsAdapter.mo18780a(StorageKey2.UpdateBadgeActive, this.updateBadgeActive);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: c0 */
    public Integer mo24664c0() {
        return this.prefsAdapter.mo18795p(StorageKey2.UpdateNotificationShowsCount, this.updateNotificationShowsCount);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: d */
    public String mo24665d() {
        return this.secretsAdapter.mo18782c(StorageKey2.DeviceFallbackId, this.deviceFallbackId);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: d0 */
    public Boolean mo24666d0() {
        return this.prefsAdapter.mo18780a(StorageKey2.WatchdogEnabled, this.watchdogEnabled);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: e */
    public Theme mo24667e() {
        return (Theme) this.prefsAdapter.mo18789j(StorageKey2.Theme, Theme.INSTANCE);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: f */
    public Boolean mo24668f() {
        return this.prefsAdapter.mo18780a(StorageKey2.AutomaticCrashReporting, this.automaticCrashReporting);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: f0 */
    public PauseDuration mo24669f0() {
        return (PauseDuration) this.prefsAdapter.mo18789j(StorageKey2.PauseProtectionDuration, PauseDuration.INSTANCE);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: g */
    public void mo24670g(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.AutoStart, bool);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: h */
    public void mo24671h(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.LastSeenUpdateVersion, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: i */
    public void mo24672i(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.EventsSyntheticId, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: i0 */
    public Boolean mo24673i0() {
        return this.prefsAdapter.mo18780a(StorageKey2.AutoStart, this.autoStart);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: j */
    public void mo24674j(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.OnboardingFirstShown, bool);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: k */
    public String mo24675k() {
        return this.prefsAdapter.mo18782c(StorageKey2.LastSeenUpdateVersion, this.lastSeenUpdateVersion);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: l */
    public Boolean mo24676l() {
        return this.prefsAdapter.mo18780a(StorageKey2.ProtectionHasBeenStartedOnce, this.protectionHasBeenStartedOnce);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: m */
    public Boolean mo24677m() {
        return this.prefsAdapter.mo18780a(StorageKey2.TechnicalAndInteractionData, this.technicalAndInteractionData);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: n */
    public String mo24678n() {
        return this.prefsAdapter.mo18782c(StorageKey2.WebmasterId, this.webmasterId);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: n0 */
    public void mo24679n0(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.LanguageCode, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: o */
    public void mo24680o(Integer num) {
        this.prefsAdapter.mo18793n(StorageKey2.UpdateNotificationShowsCount, num);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: o0 */
    public Boolean mo24681o0() {
        return this.prefsAdapter.mo18780a(StorageKey2.UpdateViaWiFiOnly, this.updateOnlyViaWiFi);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: p */
    public void mo24682p(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.TechnicalAndInteractionData, bool);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: q */
    public void mo24683q(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.WebmasterId, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: r */
    public void mo24684r(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.UpdateBadgeActive, bool);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: s */
    public void mo24685s(String str) {
        this.secretsAdapter.mo18797r(StorageKey2.DeviceFallbackId, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: s0 */
    public Boolean mo24686s0() {
        return this.prefsAdapter.mo18780a(StorageKey2.OnboardingFirstShown, this.onboardingFirstShown);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: t */
    public DecodedValue<UpdateChannel, Integer> mo24687t() {
        return this.prefsAdapter.mo18790k(StorageKey2.UpdateChannel, UpdateChannel.INSTANCE);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: t0 */
    public void mo24688t0(LogLevel logLevel) {
        StorageKey2 storageKey2 = StorageKey2.LogLevel;
        synchronized (storageKey2) {
            this.prefsAdapter.mo18799t(storageKey2, logLevel);
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: u */
    public Boolean mo24689u() {
        return this.prefsAdapter.mo18780a(StorageKey2.OnboardingSecondShown, this.onboardingSecondShown);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: v */
    public void mo24690v(UpdateChannel updateChannel) {
        this.prefsAdapter.mo18799t(StorageKey2.UpdateChannel, updateChannel);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: w */
    public void mo24691w(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.PrivacyPolicy, bool);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: x */
    public void mo24692x(String str) {
        this.prefsAdapter.mo18797r(StorageKey2.LanguageAgreedWithSystem, str);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: y */
    public Theme2 mo24693y() {
        return (Theme2) this.prefsAdapter.mo18789j(StorageKey2.TVTheme, Theme2.INSTANCE);
    }

    @Override // p441t1.GeneralSettingsStorage
    /* JADX INFO: renamed from: z */
    public void mo24694z(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.AutomaticCrashReporting, bool);
    }
}
