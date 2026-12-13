package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import p320e4.DecodedValue;
import p323e7.Unit;
import p430o4.PreferencesAdapter;
import p528x3.StringExtensions3;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.y, reason: use source file name */
/* JADX INFO: compiled from: GeneralSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bQ\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\bR.\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R.\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010\"\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010%\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R.\u0010)\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R.\u0010-\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001d\u001a\u0004\b+\u0010\u001f\"\u0004\b,\u0010!R.\u00101\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001f\"\u0004\b0\u0010!R.\u00105\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001f\"\u0004\b4\u0010!R.\u00109\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010\r\u001a\u0004\b7\u0010\u000f\"\u0004\b8\u0010\u0011R.\u0010=\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010\r\u001a\u0004\b;\u0010\u000f\"\u0004\b<\u0010\u0011R.\u0010A\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001d\u001a\u0004\b?\u0010\u001f\"\u0004\b@\u0010!R.\u0010E\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010\u001d\u001a\u0004\bC\u0010\u001f\"\u0004\bD\u0010!R.\u0010I\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bF\u0010\u0015\u001a\u0004\bG\u0010\u0017\"\u0004\bH\u0010\u0019R.\u0010M\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bJ\u0010\u001d\u001a\u0004\bK\u0010\u001f\"\u0004\bL\u0010!R.\u0010Q\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010\r\u001a\u0004\bO\u0010\u000f\"\u0004\bP\u0010\u0011R.\u0010U\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bR\u0010\r\u001a\u0004\bS\u0010\u000f\"\u0004\bT\u0010\u0011R.\u0010Y\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bV\u0010\u001d\u001a\u0004\bW\u0010\u001f\"\u0004\bX\u0010!R.\u0010]\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u00138V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bZ\u0010\u0015\u001a\u0004\b[\u0010\u0017\"\u0004\b\\\u0010\u0019R.\u0010a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b^\u0010\u001d\u001a\u0004\b_\u0010\u001f\"\u0004\b`\u0010!R.\u0010d\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010\r\u001a\u0004\bc\u0010\u000f\"\u0004\bJ\u0010\u0011R.\u0010h\u001a\u0004\u0018\u00010\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010\u001d\u001a\u0004\bf\u0010\u001f\"\u0004\bg\u0010!R.\u0010l\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bi\u0010\r\u001a\u0004\bj\u0010\u000f\"\u0004\bk\u0010\u0011R.\u0010t\u001a\u0004\u0018\u00010m2\b\u0010\u000b\u001a\u0004\u0018\u00010m8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR(\u0010z\u001a\u0004\u0018\u00010u2\b\u0010\u000b\u001a\u0004\u0018\u00010u8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR(\u0010\u007f\u001a\u0004\u0018\u00010{2\b\u0010\u000b\u001a\u0004\u0018\u00010{8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010|\"\u0004\b}\u0010~R/\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0080\u00012\t\u0010\u000b\u001a\u0005\u0018\u00010\u0080\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R/\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0086\u00012\t\u0010\u000b\u001a\u0005\u0018\u00010\u0086\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R/\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008c\u00012\t\u0010\u000b\u001a\u0005\u0018\u00010\u008c\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R%\u0010\u0095\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u008c\u0001\u0012\u0004\u0012\u00020\u00130\u0092\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R/\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010\u000b\u001a\u0005\u0018\u00010\u0096\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009c\u0001"}, m34209d2 = {"LE1/y;", "LE1/x;", "Lo4/b;", "prefsAdapter", "secretsAdapter", "<init>", "(Lo4/b;Lo4/b;)V", "a", "Lo4/b;", "b", "", "value", "c", "Ljava/lang/String;", "W3", "()Ljava/lang/String;", "Z3", "(Ljava/lang/String;)V", "webmasterId", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Integer;", "Z1", "()Ljava/lang/Integer;", "h4", "(Ljava/lang/Integer;)V", "couponId", "", "e", "Ljava/lang/Boolean;", "h2", "()Ljava/lang/Boolean;", "f4", "(Ljava/lang/Boolean;)V", "privacyPolicy", "f", "g4", "automaticCrashReporting", "g", "N", "Y3", "technicalAndInteractionData", "h", "z3", "V3", "onboardingFirstShown", IntegerTokenConverter.CONVERTER_KEY, "e4", "Q3", "onboardingSecondShown", "j", "g2", "a4", "protectionHasBeenStartedOnce", "k", "O3", "c4", "deviceFallbackId", "l", "P1", "L3", "userEmail", "m", "e3", "P3", "autoStart", "n", "J3", "M3", "highContrastTheme", "o", "I1", "c3", "watchdogPeriod", "p", "P2", "T3", "watchdogEnabled", "q", "C2", "l3", "languageCode", "r", "y2", "I0", "languageAgreedWithSystem", "s", "c1", "K3", "autoUpdateEnabled", "t", "K2", "X3", "updateNotificationShowsCount", "u", "a0", "b4", "updateBadgeActive", "v", "I", "lastSeenUpdateVersion", "w", "s3", "R3", "updateOnlyViaWiFi", "x", "a2", "U3", "eventsSyntheticId", "", "y", "Ljava/lang/Long;", "N3", "()Ljava/lang/Long;", "setFirstOpenTimeInMs", "(Ljava/lang/Long;)V", "firstOpenTimeInMs", "Lcom/adguard/android/storage/LogLevel;", "l1", "()Lcom/adguard/android/storage/LogLevel;", "C3", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "Lcom/adguard/android/storage/Theme;", "()Lcom/adguard/android/storage/Theme;", "r2", "(Lcom/adguard/android/storage/Theme;)V", "theme", "Lcom/adguard/android/storage/TVTheme;", "S3", "()Lcom/adguard/android/storage/TVTheme;", "setTvTheme", "(Lcom/adguard/android/storage/TVTheme;)V", "tvTheme", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "q2", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "E2", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "Lcom/adguard/android/storage/UpdateChannel;", "k2", "()Lcom/adguard/android/storage/UpdateChannel;", "q3", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "Le4/a;", "d4", "()Le4/a;", "storedUpdateChannel", "Lcom/adguard/android/management/protection/PauseDuration;", "T2", "()Lcom/adguard/android/management/protection/PauseDuration;", "F0", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        Intrinsics3.m34267g(secretsAdapter, "secretsAdapter");
        this.prefsAdapter = prefsAdapter;
        this.secretsAdapter = secretsAdapter;
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: C2 */
    public String mo2803C2() {
        return this.prefsAdapter.mo9392n(StorageKey2.LanguageCode, this.languageCode);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: C3 */
    public void mo2804C3(LogLevel logLevel) {
        StorageKey2 storageKey2 = StorageKey2.LogLevel;
        synchronized (storageKey2) {
            this.prefsAdapter.mo9382d(storageKey2, logLevel);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: E2 */
    public void mo2805E2(AutoUpdatePeriod autoUpdatePeriod) {
        this.prefsAdapter.mo9382d(StorageKey2.AutoUpdatePeriod, autoUpdatePeriod);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: F0 */
    public void mo2806F0(PauseDuration pauseDuration) {
        this.prefsAdapter.mo9382d(StorageKey2.PauseProtectionDuration, pauseDuration);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: I */
    public String mo2807I() {
        return this.prefsAdapter.mo9392n(StorageKey2.LastSeenUpdateVersion, this.lastSeenUpdateVersion);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: I0 */
    public void mo2808I0(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.LanguageAgreedWithSystem, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: I1 */
    public Integer mo2809I1() {
        return this.prefsAdapter.mo9386h(StorageKey2.WatchdogPeriod, this.watchdogPeriod);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: J3 */
    public Boolean mo2810J3() {
        return this.prefsAdapter.mo9397s(StorageKey2.HighContrastTheme, this.highContrastTheme);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: K2 */
    public Integer mo2811K2() {
        return this.prefsAdapter.mo9386h(StorageKey2.UpdateNotificationShowsCount, this.updateNotificationShowsCount);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: K3 */
    public void mo2812K3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AutoUpdateEnabled, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: L3 */
    public void mo2813L3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.UserEmail, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: M3 */
    public void mo2814M3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.HighContrastTheme, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: N */
    public Boolean mo2815N() {
        return this.prefsAdapter.mo9397s(StorageKey2.TechnicalAndInteractionData, this.technicalAndInteractionData);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: N3 */
    public Long mo2816N3() {
        return this.prefsAdapter.mo9385g(StorageKey2.FirstOpenTimeInMs, this.firstOpenTimeInMs);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: O3 */
    public String mo2817O3() {
        return this.secretsAdapter.mo9392n(StorageKey2.DeviceFallbackId, this.deviceFallbackId);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: P1 */
    public String mo2818P1() {
        return this.prefsAdapter.mo9392n(StorageKey2.UserEmail, this.userEmail);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: P2 */
    public Boolean mo2819P2() {
        return this.prefsAdapter.mo9397s(StorageKey2.WatchdogEnabled, this.watchdogEnabled);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: P3 */
    public void mo2820P3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AutoStart, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: Q3 */
    public void mo2821Q3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.OnboardingSecondShown, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: R3 */
    public void mo2822R3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.UpdateViaWiFiOnly, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: S3 */
    public Theme2 mo2823S3() {
        return (Theme2) this.prefsAdapter.mo9394p(StorageKey2.TVTheme, Theme2.INSTANCE);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: T2 */
    public PauseDuration mo2824T2() {
        return (PauseDuration) this.prefsAdapter.mo9394p(StorageKey2.PauseProtectionDuration, PauseDuration.INSTANCE);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: T3 */
    public void mo2825T3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.WatchdogEnabled, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: U3 */
    public void mo2826U3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.EventsSyntheticId, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: V3 */
    public void mo2827V3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.OnboardingFirstShown, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: W3 */
    public String mo2828W3() {
        return this.prefsAdapter.mo9392n(StorageKey2.WebmasterId, this.webmasterId);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: X3 */
    public void mo2829X3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.UpdateNotificationShowsCount, num);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: Y3 */
    public void mo2830Y3(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.TechnicalAndInteractionData, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: Z1 */
    public Integer mo2831Z1() {
        return this.prefsAdapter.mo9386h(StorageKey2.CouponId, this.couponId);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: Z3 */
    public void mo2832Z3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.WebmasterId, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: a0 */
    public Boolean mo2833a0() {
        return this.prefsAdapter.mo9397s(StorageKey2.UpdateBadgeActive, this.updateBadgeActive);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: a2 */
    public String mo2834a2() {
        String strMo9392n = this.prefsAdapter.mo9392n(StorageKey2.EventsSyntheticId, this.eventsSyntheticId);
        if (strMo9392n != null) {
            return (String) StringExtensions3.m39841e(strMo9392n);
        }
        return null;
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: a4 */
    public void mo2835a4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ProtectionHasBeenStartedOnce, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: b4 */
    public void mo2836b4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.UpdateBadgeActive, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: c1 */
    public Boolean mo2837c1() {
        return this.prefsAdapter.mo9397s(StorageKey2.AutoUpdateEnabled, this.autoUpdateEnabled);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: c3 */
    public void mo2838c3(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.WatchdogPeriod, num);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: c4 */
    public void mo2839c4(String str) {
        this.secretsAdapter.mo9388j(StorageKey2.DeviceFallbackId, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: d4 */
    public DecodedValue<UpdateChannel, Integer> mo2840d4() {
        return this.prefsAdapter.mo9395q(StorageKey2.UpdateChannel, UpdateChannel.INSTANCE);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: e */
    public Theme mo2841e() {
        return (Theme) this.prefsAdapter.mo9394p(StorageKey2.Theme, Theme.INSTANCE);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: e3 */
    public Boolean mo2842e3() {
        return this.prefsAdapter.mo9397s(StorageKey2.AutoStart, this.autoStart);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: e4 */
    public Boolean mo2843e4() {
        return this.prefsAdapter.mo9397s(StorageKey2.OnboardingSecondShown, this.onboardingSecondShown);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: f */
    public Boolean mo2844f() {
        return this.prefsAdapter.mo9397s(StorageKey2.AutomaticCrashReporting, this.automaticCrashReporting);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: f4 */
    public void mo2845f4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.PrivacyPolicy, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: g2 */
    public Boolean mo2846g2() {
        return this.prefsAdapter.mo9397s(StorageKey2.ProtectionHasBeenStartedOnce, this.protectionHasBeenStartedOnce);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: g4 */
    public void mo2847g4(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.AutomaticCrashReporting, bool);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: h2 */
    public Boolean mo2848h2() {
        return this.prefsAdapter.mo9397s(StorageKey2.PrivacyPolicy, this.privacyPolicy);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: h4 */
    public void mo2849h4(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.CouponId, num);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: k2 */
    public UpdateChannel mo2850k2() {
        return mo2840d4().m27608a();
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: l1 */
    public LogLevel mo2851l1() {
        LogLevel logLevel;
        StorageKey2 storageKey2 = StorageKey2.LogLevel;
        synchronized (storageKey2) {
            logLevel = (LogLevel) this.prefsAdapter.mo9394p(storageKey2, LogLevel.INSTANCE);
        }
        return logLevel;
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: l3 */
    public void mo2852l3(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.LanguageCode, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: p */
    public void mo2853p(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.LastSeenUpdateVersion, str);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: q2 */
    public AutoUpdatePeriod mo2854q2() {
        return (AutoUpdatePeriod) this.prefsAdapter.mo9394p(StorageKey2.AutoUpdatePeriod, AutoUpdatePeriod.INSTANCE);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: q3 */
    public void mo2855q3(UpdateChannel updateChannel) {
        this.prefsAdapter.mo9382d(StorageKey2.UpdateChannel, updateChannel);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: r2 */
    public void mo2856r2(Theme theme) {
        this.prefsAdapter.mo9382d(StorageKey2.Theme, theme);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: s3 */
    public Boolean mo2857s3() {
        return this.prefsAdapter.mo9397s(StorageKey2.UpdateViaWiFiOnly, this.updateOnlyViaWiFi);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: y2 */
    public String mo2858y2() {
        return this.prefsAdapter.mo9392n(StorageKey2.LanguageAgreedWithSystem, this.languageAgreedWithSystem);
    }

    @Override // p042E1.GeneralSettingsStorage
    /* JADX INFO: renamed from: z3 */
    public Boolean mo2859z3() {
        return this.prefsAdapter.mo9397s(StorageKey2.OnboardingFirstShown, this.onboardingFirstShown);
    }
}
