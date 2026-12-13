package p042E1;

import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import p320e4.DecodedValue;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.x, reason: use source file name */
/* JADX INFO: compiled from: GeneralSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001e\u0010\"\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001e\u0010%\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001e\u0010(\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR\u001e\u0010+\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR\u001e\u0010.\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R\u001e\u00101\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001e\u00107\u001a\u0004\u0018\u0001028&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010=\u001a\u0004\u0018\u0001088&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010@\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u001e\u0010C\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\u001e\u0010F\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R\u001e\u0010I\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010\n\"\u0004\bH\u0010\fR\u001e\u0010L\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010\n\"\u0004\bK\u0010\fR\u001e\u0010R\u001a\u0004\u0018\u00010M8&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001e\u0010U\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u0010\u0016\"\u0004\bT\u0010\u0018R\u001e\u0010X\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010\u0016\"\u0004\bW\u0010\u0018R\u001e\u0010^\u001a\u0004\u0018\u00010Y8&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R \u0010b\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u000e0_8&X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u001e\u0010e\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bc\u0010\u0010\"\u0004\bd\u0010\u0012R\u001e\u0010h\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010\u0016\"\u0004\bg\u0010\u0018R\u001e\u0010k\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bi\u0010\n\"\u0004\bj\u0010\fR\u001e\u0010n\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010\n\"\u0004\bm\u0010\fR\u001e\u0010t\u001a\u0004\u0018\u00010o8&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001e\u0010z\u001a\u0004\u0018\u00010u8&@&X¦\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y¨\u0006{"}, m34209d2 = {"LE1/x;", "", "Lcom/adguard/android/storage/LogLevel;", "l1", "()Lcom/adguard/android/storage/LogLevel;", "C3", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "", "W3", "()Ljava/lang/String;", "Z3", "(Ljava/lang/String;)V", "webmasterId", "", "Z1", "()Ljava/lang/Integer;", "h4", "(Ljava/lang/Integer;)V", "couponId", "", "h2", "()Ljava/lang/Boolean;", "f4", "(Ljava/lang/Boolean;)V", "privacyPolicy", "f", "g4", "automaticCrashReporting", "N", "Y3", "technicalAndInteractionData", "z3", "V3", "onboardingFirstShown", "e4", "Q3", "onboardingSecondShown", "O3", "c4", "deviceFallbackId", "P1", "L3", "userEmail", "e3", "P3", "autoStart", "J3", "M3", "highContrastTheme", "Lcom/adguard/android/storage/Theme;", "e", "()Lcom/adguard/android/storage/Theme;", "r2", "(Lcom/adguard/android/storage/Theme;)V", "theme", "Lcom/adguard/android/storage/TVTheme;", "S3", "()Lcom/adguard/android/storage/TVTheme;", "setTvTheme", "(Lcom/adguard/android/storage/TVTheme;)V", "tvTheme", "I1", "c3", "watchdogPeriod", "P2", "T3", "watchdogEnabled", "g2", "a4", "protectionHasBeenStartedOnce", "C2", "l3", "languageCode", "y2", "I0", "languageAgreedWithSystem", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "q2", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "E2", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "c1", "K3", "autoUpdateEnabled", "s3", "R3", "updateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "k2", "()Lcom/adguard/android/storage/UpdateChannel;", "q3", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "Le4/a;", "d4", "()Le4/a;", "storedUpdateChannel", "K2", "X3", "updateNotificationShowsCount", "a0", "b4", "updateBadgeActive", "I", "p", "lastSeenUpdateVersion", "a2", "U3", "eventsSyntheticId", "", "N3", "()Ljava/lang/Long;", "setFirstOpenTimeInMs", "(Ljava/lang/Long;)V", "firstOpenTimeInMs", "Lcom/adguard/android/management/protection/PauseDuration;", "T2", "()Lcom/adguard/android/management/protection/PauseDuration;", "F0", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface GeneralSettingsStorage {
    /* JADX INFO: renamed from: C2 */
    String mo2803C2();

    /* JADX INFO: renamed from: C3 */
    void mo2804C3(LogLevel logLevel);

    /* JADX INFO: renamed from: E2 */
    void mo2805E2(AutoUpdatePeriod autoUpdatePeriod);

    /* JADX INFO: renamed from: F0 */
    void mo2806F0(PauseDuration pauseDuration);

    /* JADX INFO: renamed from: I */
    String mo2807I();

    /* JADX INFO: renamed from: I0 */
    void mo2808I0(String str);

    /* JADX INFO: renamed from: I1 */
    Integer mo2809I1();

    /* JADX INFO: renamed from: J3 */
    Boolean mo2810J3();

    /* JADX INFO: renamed from: K2 */
    Integer mo2811K2();

    /* JADX INFO: renamed from: K3 */
    void mo2812K3(Boolean bool);

    /* JADX INFO: renamed from: L3 */
    void mo2813L3(String str);

    /* JADX INFO: renamed from: M3 */
    void mo2814M3(Boolean bool);

    /* JADX INFO: renamed from: N */
    Boolean mo2815N();

    /* JADX INFO: renamed from: N3 */
    Long mo2816N3();

    /* JADX INFO: renamed from: O3 */
    String mo2817O3();

    /* JADX INFO: renamed from: P1 */
    String mo2818P1();

    /* JADX INFO: renamed from: P2 */
    Boolean mo2819P2();

    /* JADX INFO: renamed from: P3 */
    void mo2820P3(Boolean bool);

    /* JADX INFO: renamed from: Q3 */
    void mo2821Q3(Boolean bool);

    /* JADX INFO: renamed from: R3 */
    void mo2822R3(Boolean bool);

    /* JADX INFO: renamed from: S3 */
    Theme2 mo2823S3();

    /* JADX INFO: renamed from: T2 */
    PauseDuration mo2824T2();

    /* JADX INFO: renamed from: T3 */
    void mo2825T3(Boolean bool);

    /* JADX INFO: renamed from: U3 */
    void mo2826U3(String str);

    /* JADX INFO: renamed from: V3 */
    void mo2827V3(Boolean bool);

    /* JADX INFO: renamed from: W3 */
    String mo2828W3();

    /* JADX INFO: renamed from: X3 */
    void mo2829X3(Integer num);

    /* JADX INFO: renamed from: Y3 */
    void mo2830Y3(Boolean bool);

    /* JADX INFO: renamed from: Z1 */
    Integer mo2831Z1();

    /* JADX INFO: renamed from: Z3 */
    void mo2832Z3(String str);

    /* JADX INFO: renamed from: a0 */
    Boolean mo2833a0();

    /* JADX INFO: renamed from: a2 */
    String mo2834a2();

    /* JADX INFO: renamed from: a4 */
    void mo2835a4(Boolean bool);

    /* JADX INFO: renamed from: b4 */
    void mo2836b4(Boolean bool);

    /* JADX INFO: renamed from: c1 */
    Boolean mo2837c1();

    /* JADX INFO: renamed from: c3 */
    void mo2838c3(Integer num);

    /* JADX INFO: renamed from: c4 */
    void mo2839c4(String str);

    /* JADX INFO: renamed from: d4 */
    DecodedValue<UpdateChannel, Integer> mo2840d4();

    /* JADX INFO: renamed from: e */
    Theme mo2841e();

    /* JADX INFO: renamed from: e3 */
    Boolean mo2842e3();

    /* JADX INFO: renamed from: e4 */
    Boolean mo2843e4();

    /* JADX INFO: renamed from: f */
    Boolean mo2844f();

    /* JADX INFO: renamed from: f4 */
    void mo2845f4(Boolean bool);

    /* JADX INFO: renamed from: g2 */
    Boolean mo2846g2();

    /* JADX INFO: renamed from: g4 */
    void mo2847g4(Boolean bool);

    /* JADX INFO: renamed from: h2 */
    Boolean mo2848h2();

    /* JADX INFO: renamed from: h4 */
    void mo2849h4(Integer num);

    /* JADX INFO: renamed from: k2 */
    UpdateChannel mo2850k2();

    /* JADX INFO: renamed from: l1 */
    LogLevel mo2851l1();

    /* JADX INFO: renamed from: l3 */
    void mo2852l3(String str);

    /* JADX INFO: renamed from: p */
    void mo2853p(String str);

    /* JADX INFO: renamed from: q2 */
    AutoUpdatePeriod mo2854q2();

    /* JADX INFO: renamed from: q3 */
    void mo2855q3(UpdateChannel updateChannel);

    /* JADX INFO: renamed from: r2 */
    void mo2856r2(Theme theme);

    /* JADX INFO: renamed from: s3 */
    Boolean mo2857s3();

    /* JADX INFO: renamed from: y2 */
    String mo2858y2();

    /* JADX INFO: renamed from: z3 */
    Boolean mo2859z3();
}
