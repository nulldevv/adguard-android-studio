package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import p323h3.DecodedValue;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.x, reason: use source file name */
/* JADX INFO: compiled from: GeneralSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001e\u0010\"\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001e\u0010%\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001e\u0010(\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR\u001e\u0010+\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\fR\u001e\u0010.\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R\u001e\u00101\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001e\u00107\u001a\u0004\u0018\u0001028&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010=\u001a\u0004\u0018\u0001088&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010@\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u001e\u0010C\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010\u0016\"\u0004\bB\u0010\u0018R\u001e\u0010F\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R\u001e\u0010I\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bG\u0010\n\"\u0004\bH\u0010\fR\u001e\u0010L\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bJ\u0010\n\"\u0004\bK\u0010\fR\u001e\u0010R\u001a\u0004\u0018\u00010M8&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001e\u0010U\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bS\u0010\u0016\"\u0004\bT\u0010\u0018R\u001e\u0010X\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010\u0016\"\u0004\bW\u0010\u0018R\u001e\u0010^\u001a\u0004\u0018\u00010Y8&@&X¦\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R \u0010b\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u000e0_8&X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u001e\u0010e\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\bc\u0010\u0010\"\u0004\bd\u0010\u0012R\u001e\u0010h\u001a\u0004\u0018\u00010\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bf\u0010\u0016\"\u0004\bg\u0010\u0018R\u001e\u0010k\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bi\u0010\n\"\u0004\bj\u0010\fR\u001e\u0010n\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010\n\"\u0004\bm\u0010\fR\u001e\u0010t\u001a\u0004\u0018\u00010o8&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001e\u0010z\u001a\u0004\u0018\u00010u8&@&X¦\u000e¢\u0006\f\u001a\u0004\bv\u0010w\"\u0004\bx\u0010y¨\u0006{"}, m19802d2 = {"Lt1/x;", "", "Lcom/adguard/android/storage/LogLevel;", "F", "()Lcom/adguard/android/storage/LogLevel;", "t0", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "", "n", "()Ljava/lang/String;", "q", "(Ljava/lang/String;)V", "webmasterId", "", "P", "()Ljava/lang/Integer;", "A", "(Ljava/lang/Integer;)V", "couponId", "", "T", "()Ljava/lang/Boolean;", "w", "(Ljava/lang/Boolean;)V", "privacyPolicy", "f", "z", "automaticCrashReporting", "m", "p", "technicalAndInteractionData", "s0", "j", "onboardingFirstShown", "u", "setOnboardingSecondShown", "onboardingSecondShown", DateTokenConverter.CONVERTER_KEY, "s", "deviceFallbackId", "M", "a", "userEmail", "i0", "g", "autoStart", "C", "setHighContrastTheme", "highContrastTheme", "Lcom/adguard/android/storage/Theme;", "e", "()Lcom/adguard/android/storage/Theme;", "setTheme", "(Lcom/adguard/android/storage/Theme;)V", "theme", "Lcom/adguard/android/storage/TVTheme;", "y", "()Lcom/adguard/android/storage/TVTheme;", "setTvTheme", "(Lcom/adguard/android/storage/TVTheme;)V", "tvTheme", "J", "setWatchdogPeriod", "watchdogPeriod", "d0", "setWatchdogEnabled", "watchdogEnabled", "l", "setProtectionHasBeenStartedOnce", "protectionHasBeenStartedOnce", "a0", "n0", "languageCode", "Y", "x", "languageAgreedWithSystem", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "W", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "setAutoUpdatePeriod", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "B", "setAutoUpdateEnabled", "autoUpdateEnabled", "o0", "setUpdateOnlyViaWiFi", "updateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "V", "()Lcom/adguard/android/storage/UpdateChannel;", "v", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "Lh3/a;", "t", "()Lh3/a;", "storedUpdateChannel", "c0", "o", "updateNotificationShowsCount", "c", "r", "updateBadgeActive", "k", "h", "lastSeenUpdateVersion", "Q", IntegerTokenConverter.CONVERTER_KEY, "eventsSyntheticId", "", "b", "()Ljava/lang/Long;", "setFirstOpenTimeInMs", "(Ljava/lang/Long;)V", "firstOpenTimeInMs", "Lcom/adguard/android/management/protection/PauseDuration;", "f0", "()Lcom/adguard/android/management/protection/PauseDuration;", "setPauseProtectionDuration", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface GeneralSettingsStorage {
    /* JADX INFO: renamed from: A */
    void mo24648A(Integer num);

    /* JADX INFO: renamed from: B */
    Boolean mo24649B();

    /* JADX INFO: renamed from: C */
    Boolean mo24650C();

    /* JADX INFO: renamed from: F */
    LogLevel mo24651F();

    /* JADX INFO: renamed from: J */
    Integer mo24652J();

    /* JADX INFO: renamed from: M */
    String mo24653M();

    /* JADX INFO: renamed from: P */
    Integer mo24654P();

    /* JADX INFO: renamed from: Q */
    String mo24655Q();

    /* JADX INFO: renamed from: T */
    Boolean mo24656T();

    /* JADX INFO: renamed from: V */
    UpdateChannel mo24657V();

    /* JADX INFO: renamed from: W */
    AutoUpdatePeriod mo24658W();

    /* JADX INFO: renamed from: Y */
    String mo24659Y();

    /* JADX INFO: renamed from: a */
    void mo24660a(String str);

    /* JADX INFO: renamed from: a0 */
    String mo24661a0();

    /* JADX INFO: renamed from: b */
    Long mo24662b();

    /* JADX INFO: renamed from: c */
    Boolean mo24663c();

    /* JADX INFO: renamed from: c0 */
    Integer mo24664c0();

    /* JADX INFO: renamed from: d */
    String mo24665d();

    /* JADX INFO: renamed from: d0 */
    Boolean mo24666d0();

    /* JADX INFO: renamed from: e */
    Theme mo24667e();

    /* JADX INFO: renamed from: f */
    Boolean mo24668f();

    /* JADX INFO: renamed from: f0 */
    PauseDuration mo24669f0();

    /* JADX INFO: renamed from: g */
    void mo24670g(Boolean bool);

    /* JADX INFO: renamed from: h */
    void mo24671h(String str);

    /* JADX INFO: renamed from: i */
    void mo24672i(String str);

    /* JADX INFO: renamed from: i0 */
    Boolean mo24673i0();

    /* JADX INFO: renamed from: j */
    void mo24674j(Boolean bool);

    /* JADX INFO: renamed from: k */
    String mo24675k();

    /* JADX INFO: renamed from: l */
    Boolean mo24676l();

    /* JADX INFO: renamed from: m */
    Boolean mo24677m();

    /* JADX INFO: renamed from: n */
    String mo24678n();

    /* JADX INFO: renamed from: n0 */
    void mo24679n0(String str);

    /* JADX INFO: renamed from: o */
    void mo24680o(Integer num);

    /* JADX INFO: renamed from: o0 */
    Boolean mo24681o0();

    /* JADX INFO: renamed from: p */
    void mo24682p(Boolean bool);

    /* JADX INFO: renamed from: q */
    void mo24683q(String str);

    /* JADX INFO: renamed from: r */
    void mo24684r(Boolean bool);

    /* JADX INFO: renamed from: s */
    void mo24685s(String str);

    /* JADX INFO: renamed from: s0 */
    Boolean mo24686s0();

    /* JADX INFO: renamed from: t */
    DecodedValue<UpdateChannel, Integer> mo24687t();

    /* JADX INFO: renamed from: t0 */
    void mo24688t0(LogLevel logLevel);

    /* JADX INFO: renamed from: u */
    Boolean mo24689u();

    /* JADX INFO: renamed from: v */
    void mo24690v(UpdateChannel updateChannel);

    /* JADX INFO: renamed from: w */
    void mo24691w(Boolean bool);

    /* JADX INFO: renamed from: x */
    void mo24692x(String str);

    /* JADX INFO: renamed from: y */
    Theme2 mo24693y();

    /* JADX INFO: renamed from: z */
    void mo24694z(Boolean bool);
}
