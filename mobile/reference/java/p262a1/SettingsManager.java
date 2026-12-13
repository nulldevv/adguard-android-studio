package p262a1;

import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.UpdateChannel;
import p101K0.PlusManager;
import p338g0.SettingsImpexParamsApplier;
import p338g0.SettingsImpexParamsProvider;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: a1.a, reason: use source file name */
/* JADX INFO: compiled from: SettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH&¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH&¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\tH&¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\tH&¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\tH&¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\tH&¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\tH&¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\tH&¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\rJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H&¢\u0006\u0004\b\u001e\u0010\u0006J\u000f\u0010\u001f\u001a\u00020\u0004H&¢\u0006\u0004\b\u001f\u0010\u0006R\u001c\u0010%\u001a\u00020 8&@&X¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001c\u0010,\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0006\"\u0004\b*\u0010+R\u001c\u0010/\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010\u0006\"\u0004\b.\u0010+R\u001c\u00102\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u0010\u0006\"\u0004\b1\u0010+R\u001c\u00105\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b3\u0010\u0006\"\u0004\b4\u0010+R\u0014\u00107\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u001dR\u001e\u0010;\u001a\u0004\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u0010:R\u001c\u0010>\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010+R\u001c\u0010A\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b?\u0010\u0006\"\u0004\b@\u0010+R\u001c\u0010D\u001a\u00020\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010:R\u001c\u0010J\u001a\u00020E8&@&X¦\u000e¢\u0006\f\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u0014\u0010M\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u001c\u0010P\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0006\"\u0004\bO\u0010+R\u001c\u0010S\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u0006\"\u0004\bR\u0010+R\u001c\u0010V\u001a\u00020\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bT\u0010\u001d\"\u0004\bU\u0010:R\u001e\u0010Y\u001a\u0004\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bW\u0010\u001d\"\u0004\bX\u0010:R\u001c\u0010_\u001a\u00020Z8&@&X¦\u000e¢\u0006\f\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001c\u0010b\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b`\u0010\u0006\"\u0004\ba\u0010+R\u001c\u0010e\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bc\u0010\u0006\"\u0004\bd\u0010+R\u001c\u0010k\u001a\u00020f8&@&X¦\u000e¢\u0006\f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001c\u0010o\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\bl\u0010L\"\u0004\bm\u0010nR\u001c\u0010r\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\bp\u0010\u0006\"\u0004\bq\u0010+R\u001e\u0010u\u001a\u0004\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bs\u0010\u001d\"\u0004\bt\u0010:R\u001c\u0010{\u001a\u00020v8&@&X¦\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010z¨\u0006|"}, m34209d2 = {"La1/a;", "Lg0/c;", "Lg0/b;", "LK0/a$d;", "", "r7", "()Z", "", "value", "Le7/E;", "c3", "(Ljava/lang/Integer;)V", "x7", "()V", "x4", "t7", "k6", "B9", "T5", "W3", "o5", "L7", "o8", "E9", "la", "l8", "H5", "", "jb", "()Ljava/lang/String;", "P3", "kb", "Lcom/adguard/android/storage/LogLevel;", "l1", "()Lcom/adguard/android/storage/LogLevel;", "C3", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "Z1", "()Ljava/lang/Integer;", "couponId", "h2", "Y3", "(Z)V", "privacyPolicy", "f", "h7", "automaticCrashReporting", "N", "p6", "technicalAndInteractionData", "z3", "d8", "onboardingFirstShown", "I4", "applicationId", "P1", "setUserEmail", "(Ljava/lang/String;)V", "userEmail", "e3", "Za", "autoStart", "J3", "M4", "highContrastTheme", "a2", "setEventsSyntheticId", "eventsSyntheticId", "Lcom/adguard/android/storage/Theme;", "e", "()Lcom/adguard/android/storage/Theme;", "r2", "(Lcom/adguard/android/storage/Theme;)V", "theme", "I1", "()I", "watchdogPeriod", "P2", "M9", "watchdogEnabled", "g2", "e6", "protectionHasBeenStartedOnce", "C2", "l3", "languageCode", "y2", "I0", "languageAgreedWithSystem", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "q2", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "E2", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "c1", "j5", "autoUpdateEnabled", "s3", "Ja", "updateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "k2", "()Lcom/adguard/android/storage/UpdateChannel;", "q3", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "K2", "v6", "(I)V", "updateNotificationShowsCount", "a0", "Y4", "updateBadgeActive", "I", "p", "lastSeenUpdateVersion", "Lcom/adguard/android/management/protection/PauseDuration;", "T2", "()Lcom/adguard/android/management/protection/PauseDuration;", "F0", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface SettingsManager extends SettingsImpexParamsProvider, SettingsImpexParamsApplier, PlusManager.d {
    /* JADX INFO: renamed from: B9 */
    void mo14238B9();

    /* JADX INFO: renamed from: C2 */
    String mo14239C2();

    /* JADX INFO: renamed from: C3 */
    void mo14240C3(LogLevel logLevel);

    /* JADX INFO: renamed from: E2 */
    void mo14241E2(AutoUpdatePeriod autoUpdatePeriod);

    /* JADX INFO: renamed from: E9 */
    void mo14242E9();

    /* JADX INFO: renamed from: F0 */
    void mo14243F0(PauseDuration pauseDuration);

    /* JADX INFO: renamed from: H5 */
    void mo14244H5();

    /* JADX INFO: renamed from: I */
    String mo14245I();

    /* JADX INFO: renamed from: I0 */
    void mo14246I0(String str);

    /* JADX INFO: renamed from: I1 */
    int mo14247I1();

    /* JADX INFO: renamed from: I4 */
    String mo14248I4();

    /* JADX INFO: renamed from: J3 */
    boolean mo14249J3();

    /* JADX INFO: renamed from: Ja */
    void mo14250Ja(boolean z9);

    /* JADX INFO: renamed from: K2 */
    int mo14251K2();

    /* JADX INFO: renamed from: L7 */
    void mo14252L7();

    /* JADX INFO: renamed from: M4 */
    void mo14253M4(boolean z9);

    /* JADX INFO: renamed from: M9 */
    void mo14254M9(boolean z9);

    /* JADX INFO: renamed from: N */
    boolean mo14255N();

    /* JADX INFO: renamed from: P1 */
    String mo14256P1();

    /* JADX INFO: renamed from: P2 */
    boolean mo14257P2();

    /* JADX INFO: renamed from: P3 */
    boolean mo14258P3();

    /* JADX INFO: renamed from: T2 */
    PauseDuration mo14259T2();

    /* JADX INFO: renamed from: T5 */
    void mo14260T5();

    /* JADX INFO: renamed from: W3 */
    void mo14261W3();

    /* JADX INFO: renamed from: Y3 */
    void mo14262Y3(boolean z9);

    /* JADX INFO: renamed from: Y4 */
    void mo14263Y4(boolean z9);

    /* JADX INFO: renamed from: Z1 */
    Integer mo14264Z1();

    /* JADX INFO: renamed from: Za */
    void mo14265Za(boolean z9);

    /* JADX INFO: renamed from: a0 */
    boolean mo14266a0();

    /* JADX INFO: renamed from: a2 */
    String mo14267a2();

    /* JADX INFO: renamed from: c1 */
    boolean mo14268c1();

    /* JADX INFO: renamed from: c3 */
    void mo14269c3(Integer value);

    /* JADX INFO: renamed from: d8 */
    void mo14270d8(boolean z9);

    /* JADX INFO: renamed from: e */
    Theme mo14271e();

    /* JADX INFO: renamed from: e3 */
    boolean mo14272e3();

    /* JADX INFO: renamed from: e6 */
    void mo14273e6(boolean z9);

    /* JADX INFO: renamed from: f */
    boolean mo14274f();

    /* JADX INFO: renamed from: g2 */
    boolean mo14275g2();

    /* JADX INFO: renamed from: h2 */
    boolean mo14276h2();

    /* JADX INFO: renamed from: h7 */
    void mo14277h7(boolean z9);

    /* JADX INFO: renamed from: j5 */
    void mo14278j5(boolean z9);

    /* JADX INFO: renamed from: jb */
    String mo14279jb();

    /* JADX INFO: renamed from: k2 */
    UpdateChannel mo14280k2();

    /* JADX INFO: renamed from: k6 */
    void mo14281k6();

    /* JADX INFO: renamed from: kb */
    boolean mo14282kb();

    /* JADX INFO: renamed from: l1 */
    LogLevel mo14283l1();

    /* JADX INFO: renamed from: l3 */
    void mo14284l3(String str);

    /* JADX INFO: renamed from: l8 */
    void mo14285l8();

    /* JADX INFO: renamed from: la */
    void mo14286la();

    /* JADX INFO: renamed from: o5 */
    void mo14287o5();

    /* JADX INFO: renamed from: o8 */
    void mo14288o8();

    /* JADX INFO: renamed from: p */
    void mo14289p(String str);

    /* JADX INFO: renamed from: p6 */
    void mo14290p6(boolean z9);

    /* JADX INFO: renamed from: q2 */
    AutoUpdatePeriod mo14291q2();

    /* JADX INFO: renamed from: q3 */
    void mo14292q3(UpdateChannel updateChannel);

    /* JADX INFO: renamed from: r2 */
    void mo14293r2(Theme theme);

    /* JADX INFO: renamed from: r7 */
    boolean mo14294r7();

    /* JADX INFO: renamed from: s3 */
    boolean mo14295s3();

    /* JADX INFO: renamed from: t7 */
    void mo14296t7();

    /* JADX INFO: renamed from: v6 */
    void mo14297v6(int i10);

    /* JADX INFO: renamed from: x4 */
    void mo14298x4();

    /* JADX INFO: renamed from: x7 */
    void mo14299x7();

    /* JADX INFO: renamed from: y2 */
    String mo14300y2();

    /* JADX INFO: renamed from: z3 */
    boolean mo14301z3();
}
