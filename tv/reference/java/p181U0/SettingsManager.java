package p181U0;

import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import p037E0.PlusManager;
import p259c0.SettingsImpexParamsProvider;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: U0.a, reason: use source file name */
/* JADX INFO: compiled from: SettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\u0006R\u001c\u0010\u0013\u001a\u00020\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u001b\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001e\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\u001aR\u001c\u0010!\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\u001aR\u001c\u0010$\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\u001aR\u0014\u0010&\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\fR\u001e\u0010*\u001a\u0004\u0018\u00010\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010)R\u001c\u0010-\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\u001aR\u001c\u00100\u001a\u00020\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010)R\u001c\u00106\u001a\u0002018&@&X¦\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u00109\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001c\u0010<\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\u001aR\u001c\u0010?\u001a\u00020\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b=\u0010\f\"\u0004\b>\u0010)R\u001e\u0010B\u001a\u0004\u0018\u00010\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b@\u0010\f\"\u0004\bA\u0010)R\u001c\u0010H\u001a\u00020C8&@&X¦\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010K\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bI\u0010\u0006\"\u0004\bJ\u0010\u001aR\u001c\u0010N\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bL\u0010\u0006\"\u0004\bM\u0010\u001aR\u001c\u0010T\u001a\u00020O8&@&X¦\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010X\u001a\u00020\u00148&@&X¦\u000e¢\u0006\f\u001a\u0004\bU\u00108\"\u0004\bV\u0010WR\u001c\u0010[\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bY\u0010\u0006\"\u0004\bZ\u0010\u001aR\u001e\u0010^\u001a\u0004\u0018\u00010\n8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\\\u0010\f\"\u0004\b]\u0010)R\u0014\u0010b\u001a\u00020_8&X¦\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u001c\u0010h\u001a\u00020c8&@&X¦\u000e¢\u0006\f\u001a\u0004\bd\u0010e\"\u0004\bf\u0010g¨\u0006i"}, m19802d2 = {"LU0/a;", "Lc0/b;", "", "LE0/a$d;", "", "e1", "()Z", "Lm6/E;", "P0", "()V", "", "N1", "()Ljava/lang/String;", "v0", "Lcom/adguard/android/storage/LogLevel;", "F", "()Lcom/adguard/android/storage/LogLevel;", "t0", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "", "P", "()Ljava/lang/Integer;", "couponId", "T", "w0", "(Z)V", "privacyPolicy", "f", "b1", "automaticCrashReporting", "m", "Q0", "technicalAndInteractionData", "s0", "o1", "onboardingFirstShown", "A0", "applicationId", "M", "setUserEmail", "(Ljava/lang/String;)V", "userEmail", "i0", "K1", "autoStart", "Q", "setEventsSyntheticId", "eventsSyntheticId", "Lcom/adguard/android/storage/Theme;", "e", "()Lcom/adguard/android/storage/Theme;", "setTheme", "(Lcom/adguard/android/storage/Theme;)V", "theme", "J", "()I", "watchdogPeriod", "d0", "setWatchdogEnabled", "watchdogEnabled", "a0", "n0", "languageCode", "Y", "x", "languageAgreedWithSystem", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "W", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "setAutoUpdatePeriod", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "B", "setAutoUpdateEnabled", "autoUpdateEnabled", "o0", "setUpdateOnlyViaWiFi", "updateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "V", "()Lcom/adguard/android/storage/UpdateChannel;", "setUpdateChannel", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "c0", "S0", "(I)V", "updateNotificationShowsCount", "getUpdateBadgeActive", "C0", "updateBadgeActive", "k", "h", "lastSeenUpdateVersion", "Lcom/adguard/android/storage/TVTheme;", "y", "()Lcom/adguard/android/storage/TVTheme;", "tvTheme", "Lcom/adguard/android/management/protection/PauseDuration;", "f0", "()Lcom/adguard/android/management/protection/PauseDuration;", "setPauseProtectionDuration", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface SettingsManager extends SettingsImpexParamsProvider, PlusManager.d {
    /* JADX INFO: renamed from: A0 */
    String mo6427A0();

    /* JADX INFO: renamed from: B */
    boolean mo6428B();

    /* JADX INFO: renamed from: C0 */
    void mo6429C0(boolean z9);

    /* JADX INFO: renamed from: F */
    LogLevel mo6430F();

    /* JADX INFO: renamed from: J */
    int mo6431J();

    /* JADX INFO: renamed from: K1 */
    void mo6432K1(boolean z9);

    /* JADX INFO: renamed from: M */
    String mo6433M();

    /* JADX INFO: renamed from: N1 */
    String mo6434N1();

    /* JADX INFO: renamed from: P */
    Integer mo6435P();

    /* JADX INFO: renamed from: P0 */
    void mo6436P0();

    /* JADX INFO: renamed from: Q */
    String mo6437Q();

    /* JADX INFO: renamed from: Q0 */
    void mo6438Q0(boolean z9);

    /* JADX INFO: renamed from: S0 */
    void mo6439S0(int i9);

    /* JADX INFO: renamed from: T */
    boolean mo6440T();

    /* JADX INFO: renamed from: V */
    UpdateChannel mo6441V();

    /* JADX INFO: renamed from: W */
    AutoUpdatePeriod mo6442W();

    /* JADX INFO: renamed from: Y */
    String mo6443Y();

    /* JADX INFO: renamed from: a0 */
    String mo6444a0();

    /* JADX INFO: renamed from: b1 */
    void mo6445b1(boolean z9);

    /* JADX INFO: renamed from: c0 */
    int mo6446c0();

    /* JADX INFO: renamed from: d0 */
    boolean mo6447d0();

    /* JADX INFO: renamed from: e */
    Theme mo6448e();

    /* JADX INFO: renamed from: e1 */
    boolean mo6449e1();

    /* JADX INFO: renamed from: f */
    boolean mo6450f();

    /* JADX INFO: renamed from: f0 */
    PauseDuration mo6451f0();

    /* JADX INFO: renamed from: h */
    void mo6452h(String str);

    /* JADX INFO: renamed from: i0 */
    boolean mo6453i0();

    /* JADX INFO: renamed from: k */
    String mo6454k();

    /* JADX INFO: renamed from: m */
    boolean mo6455m();

    /* JADX INFO: renamed from: n0 */
    void mo6456n0(String str);

    /* JADX INFO: renamed from: o0 */
    boolean mo6457o0();

    /* JADX INFO: renamed from: o1 */
    void mo6458o1(boolean z9);

    /* JADX INFO: renamed from: s0 */
    boolean mo6459s0();

    /* JADX INFO: renamed from: t0 */
    void mo6460t0(LogLevel logLevel);

    /* JADX INFO: renamed from: v0 */
    boolean mo6461v0();

    /* JADX INFO: renamed from: w0 */
    void mo6462w0(boolean z9);

    /* JADX INFO: renamed from: x */
    void mo6463x(String str);

    /* JADX INFO: renamed from: y */
    Theme2 mo6464y();
}
