package p181U0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p066H2.ResolveApplicationId;
import p111M2.EventsSyntheticIdGenerator;
import p190V0.WebmasterIdSupporter;
import p238a3.JsonSerializer2;
import p259c0.SettingsImpExData;
import p323h3.DecodedValue;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p391o1.Webmaster;
import p431s1.Configurations;
import p441t1.GeneralSettingsStorage;
import p444t4.AssetsProvider;
import p444t4.BuildAuthenticity;
import p459v.DistributionManager;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U0.b, reason: use source file name */
/* JADX INFO: compiled from: SettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u009a\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00105R$\u0010=\u001a\u0002072\u0006\u00108\u001a\u0002078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010A\u001a\u0004\u0018\u00010>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R$\u0010E\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0014\"\u0004\bC\u0010DR$\u0010G\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\u0014\"\u0004\bF\u0010DR$\u0010J\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bH\u0010\u0014\"\u0004\bI\u0010DR$\u0010M\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010\u0014\"\u0004\bL\u0010DR$\u0010P\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0014\"\u0004\bO\u0010DR\u0014\u0010R\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u001eR(\u0010V\u001a\u0004\u0018\u00010\u001c2\b\u00108\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010\u001e\"\u0004\bT\u0010UR$\u0010Y\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bW\u0010\u0014\"\u0004\bX\u0010DR$\u0010\\\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010\u0014\"\u0004\b[\u0010DR$\u0010_\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010\u001e\"\u0004\b^\u0010UR$\u0010d\u001a\u00020`2\u0006\u00108\u001a\u00020`8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010a\"\u0004\bb\u0010cR$\u0010i\u001a\u00020>2\u0006\u00108\u001a\u00020>8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR$\u0010l\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bj\u0010\u0014\"\u0004\bk\u0010DR$\u0010o\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bm\u0010\u0014\"\u0004\bn\u0010DR$\u0010r\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bp\u0010\u001e\"\u0004\bq\u0010UR(\u0010u\u001a\u0004\u0018\u00010\u001c2\b\u00108\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bs\u0010\u001e\"\u0004\bt\u0010UR$\u0010{\u001a\u00020v2\u0006\u00108\u001a\u00020v8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010~\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b|\u0010\u0014\"\u0004\b}\u0010DR&\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010\u0014\"\u0005\b\u0080\u0001\u0010DR+\u0010\u0087\u0001\u001a\u00030\u0082\u00012\u0007\u00108\u001a\u00030\u0082\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R'\u0010\u008a\u0001\u001a\u00020>2\u0006\u00108\u001a\u00020>8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010f\"\u0005\b\u0089\u0001\u0010hR'\u0010\u008d\u0001\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u0010\u0014\"\u0005\b\u008c\u0001\u0010DR*\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u001c2\b\u00108\u001a\u0004\u0018\u00010\u001c8V@VX\u0096\u000e¢\u0006\r\u001a\u0005\b\u008e\u0001\u0010\u001e\"\u0004\b*\u0010UR\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R+\u0010\u0099\u0001\u001a\u00030\u0094\u00012\u0007\u00108\u001a\u00030\u0094\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006\u009b\u0001"}, m19802d2 = {"LU0/b;", "LU0/a;", "Lt1/x;", "storage", "Ls1/a;", "configurations", "Lv/a;", "distributionManager", "LB4/f;", "localization", "LH2/a;", "resolveApplicationId", "Lt4/c;", "buildAuthenticity", "La3/c;", "jsonSerializer", "<init>", "(Lt1/x;Ls1/a;Lv/a;LB4/f;LH2/a;Lt4/c;La3/c;)V", "", "e1", "()Z", "Lc0/a;", "T1", "()Lc0/a;", "Lm6/E;", "z0", "()V", "P0", "", "N1", "()Ljava/lang/String;", "v0", "c", "Lt1/x;", DateTokenConverter.CONVERTER_KEY, "Lv/a;", "e", "LB4/f;", "f", "LH2/a;", "g", "Lt4/c;", "h", "La3/c;", "LU0/b$a;", IntegerTokenConverter.CONVERTER_KEY, "Lm6/g;", "U1", "()LU0/b$a;", "assistant", "LV0/a;", "j", "Y1", "()LV0/a;", "webmasterIdSupporter", "Lcom/adguard/android/storage/LogLevel;", "value", "F", "()Lcom/adguard/android/storage/LogLevel;", "t0", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "", "P", "()Ljava/lang/Integer;", "couponId", "T", "w0", "(Z)V", "privacyPolicy", "b1", "automaticCrashReporting", "m", "Q0", "technicalAndInteractionData", "s0", "o1", "onboardingFirstShown", "W1", "setOnboardingSecondShown", "onboardingSecondShown", "A0", "applicationId", "M", "setUserEmail", "(Ljava/lang/String;)V", "userEmail", "i0", "K1", "autoStart", "V1", "setHighContrastTheme", "highContrastTheme", "Q", "setEventsSyntheticId", "eventsSyntheticId", "Lcom/adguard/android/storage/Theme;", "()Lcom/adguard/android/storage/Theme;", "setTheme", "(Lcom/adguard/android/storage/Theme;)V", "theme", "J", "()I", "setWatchdogPeriod", "(I)V", "watchdogPeriod", "d0", "setWatchdogEnabled", "watchdogEnabled", "X1", "setProtectionHasBeenStartedOnce", "protectionHasBeenStartedOnce", "a0", "n0", "languageCode", "Y", "x", "languageAgreedWithSystem", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "W", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "setAutoUpdatePeriod", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "B", "setAutoUpdateEnabled", "autoUpdateEnabled", "o0", "setUpdateOnlyViaWiFi", "updateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "V", "()Lcom/adguard/android/storage/UpdateChannel;", "setUpdateChannel", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "c0", "S0", "updateNotificationShowsCount", "getUpdateBadgeActive", "C0", "updateBadgeActive", "k", "lastSeenUpdateVersion", "Lcom/adguard/android/storage/TVTheme;", "y", "()Lcom/adguard/android/storage/TVTheme;", "tvTheme", "Lcom/adguard/android/management/protection/PauseDuration;", "f0", "()Lcom/adguard/android/management/protection/PauseDuration;", "setPauseProtectionDuration", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SettingsManagerImpl implements SettingsManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final GeneralSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ResolveApplicationId resolveApplicationId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final BuildAuthenticity buildAuthenticity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 webmasterIdSupporter;

    /* JADX INFO: renamed from: U0.b$a */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0011\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001a\u0010\u0013\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0016\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001a\u0010 \u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\b\u001a\u0004\b\u0014\u0010\nR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0006X\u0086D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b1\u0010\nR\u001a\u00104\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010\b\u001a\u0004\b3\u0010\nR\u001a\u00105\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u00109\u001a\u0002068\u0006¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\b\u000f\u00108R\u001a\u0010:\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010=\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b;\u0010\b\u001a\u0004\b<\u0010\nR\u0017\u0010B\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b;\u0010AR\u0017\u0010D\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b<\u0010@\u001a\u0004\bC\u0010AR\u001a\u0010E\u001a\u00020+8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010-\u001a\u0004\b?\u0010/R\u0019\u0010F\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b1\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010J\u001a\u00020G8\u0006¢\u0006\f\n\u0004\b.\u0010H\u001a\u0004\b\u001f\u0010IR\u0017\u0010N\u001a\u00020K8\u0006¢\u0006\f\n\u0004\bC\u0010L\u001a\u0004\b,\u0010M¨\u0006O"}, m19802d2 = {"LU0/b$a;", "", "Ls1/a;", "configurations", "<init>", "(Ls1/a;)V", "", "a", "Z", "l", "()Z", "defaultPrivacyPolicy", "b", DateTokenConverter.CONVERTER_KEY, "defaultAutomaticCrashReporting", "c", "n", "defaultTechnicalAndInteractionData", IntegerTokenConverter.CONVERTER_KEY, "defaultOnboardingFirstShown", "e", "j", "defaultOnboardingSecondShown", "", "f", "Ljava/lang/String;", "t", "()Ljava/lang/String;", "defaultUserEmail", "g", "defaultAutoStart", "h", "defaultHighContrastTheme", "Lcom/adguard/android/storage/Theme;", "Lcom/adguard/android/storage/Theme;", "o", "()Lcom/adguard/android/storage/Theme;", "defaultTheme", "Lcom/adguard/android/storage/TVTheme;", "Lcom/adguard/android/storage/TVTheme;", "p", "()Lcom/adguard/android/storage/TVTheme;", "defaultTvTheme", "", "k", "I", "v", "()I", "defaultWatchdogPeriod", "u", "defaultWatchdogEnabled", "m", "defaultProtectionHasBeenStartedOnce", "defaultLanguageCode", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "defaultAutoUpdatePeriod", "defaultAutoUpdateEnabled", "q", "s", "defaultUpdateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "r", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "defaultUpdateChannel", "w", "undecodableUpdateChannel", "defaultUpdateNotificationShowsCount", "defaultLastSeenUpdateVersion", "Lcom/adguard/android/storage/LogLevel;", "Lcom/adguard/android/storage/LogLevel;", "()Lcom/adguard/android/storage/LogLevel;", "defaultLogLevel", "Lcom/adguard/android/management/protection/PauseDuration;", "Lcom/adguard/android/management/protection/PauseDuration;", "()Lcom/adguard/android/management/protection/PauseDuration;", "defaultPauseProtectionDuration", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean defaultPrivacyPolicy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean defaultAutomaticCrashReporting;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean defaultTechnicalAndInteractionData;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean defaultOnboardingFirstShown;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean defaultOnboardingSecondShown;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final String defaultUserEmail;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean defaultAutoStart;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean defaultHighContrastTheme;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Theme defaultTheme;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Theme2 defaultTvTheme;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int defaultWatchdogPeriod;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean defaultWatchdogEnabled;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final boolean defaultProtectionHasBeenStartedOnce;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final String defaultLanguageCode;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final AutoUpdatePeriod defaultAutoUpdatePeriod;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final boolean defaultAutoUpdateEnabled;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final boolean defaultUpdateOnlyViaWiFi;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final UpdateChannel defaultUpdateChannel;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public final UpdateChannel undecodableUpdateChannel;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public final int defaultUpdateNotificationShowsCount;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public final String defaultLastSeenUpdateVersion;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public final LogLevel defaultLogLevel;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public final PauseDuration defaultPauseProtectionDuration;

        public a(Configurations configurations) {
            Intrinsics.m19859f(configurations, "configurations");
            this.defaultAutoStart = true;
            this.defaultTheme = AndroidVersion.f18740a.m21832e() ? Theme.System : Theme.Light;
            this.defaultTvTheme = Theme2.Dark;
            this.defaultWatchdogPeriod = 15;
            this.defaultLanguageCode = "system";
            this.defaultAutoUpdatePeriod = AutoUpdatePeriod.Day;
            this.defaultAutoUpdateEnabled = true;
            this.defaultUpdateChannel = configurations.getDefaultUpdateChannel();
            this.undecodableUpdateChannel = UpdateChannel.Release;
            this.defaultLogLevel = LogLevel.Default;
            this.defaultPauseProtectionDuration = PauseDuration.Minutes_2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDefaultAutoStart() {
            return this.defaultAutoStart;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDefaultAutoUpdateEnabled() {
            return this.defaultAutoUpdateEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AutoUpdatePeriod getDefaultAutoUpdatePeriod() {
            return this.defaultAutoUpdatePeriod;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDefaultAutomaticCrashReporting() {
            return this.defaultAutomaticCrashReporting;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getDefaultHighContrastTheme() {
            return this.defaultHighContrastTheme;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getDefaultLanguageCode() {
            return this.defaultLanguageCode;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getDefaultLastSeenUpdateVersion() {
            return this.defaultLastSeenUpdateVersion;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final LogLevel getDefaultLogLevel() {
            return this.defaultLogLevel;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getDefaultOnboardingFirstShown() {
            return this.defaultOnboardingFirstShown;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getDefaultOnboardingSecondShown() {
            return this.defaultOnboardingSecondShown;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final PauseDuration getDefaultPauseProtectionDuration() {
            return this.defaultPauseProtectionDuration;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getDefaultPrivacyPolicy() {
            return this.defaultPrivacyPolicy;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getDefaultProtectionHasBeenStartedOnce() {
            return this.defaultProtectionHasBeenStartedOnce;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getDefaultTechnicalAndInteractionData() {
            return this.defaultTechnicalAndInteractionData;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final Theme getDefaultTheme() {
            return this.defaultTheme;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final Theme2 getDefaultTvTheme() {
            return this.defaultTvTheme;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final UpdateChannel getDefaultUpdateChannel() {
            return this.defaultUpdateChannel;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final int getDefaultUpdateNotificationShowsCount() {
            return this.defaultUpdateNotificationShowsCount;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final boolean getDefaultUpdateOnlyViaWiFi() {
            return this.defaultUpdateOnlyViaWiFi;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final String getDefaultUserEmail() {
            return this.defaultUserEmail;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final boolean getDefaultWatchdogEnabled() {
            return this.defaultWatchdogEnabled;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final int getDefaultWatchdogPeriod() {
            return this.defaultWatchdogPeriod;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final UpdateChannel getUndecodableUpdateChannel() {
            return this.undecodableUpdateChannel;
        }
    }

    /* JADX INFO: renamed from: U0.b$b */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<String> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return SettingsManagerImpl.this.storage.mo24665d();
        }
    }

    /* JADX INFO: renamed from: U0.b$c */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m6497a(String it) {
            Intrinsics.m19859f(it, "it");
            SettingsManagerImpl.this.storage.mo24685s(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m6497a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: U0.b$d */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LU0/b$a;", "a", "()LU0/b$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Configurations f5586e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Configurations configurations) {
            super(0);
            this.f5586e = configurations;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(this.f5586e);
        }
    }

    /* JADX INFO: renamed from: U0.b$e */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LV0/a;", "a", "()LV0/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<WebmasterIdSupporter> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WebmasterIdSupporter invoke() {
            String strMo24678n = SettingsManagerImpl.this.storage.mo24678n();
            if (strMo24678n == null) {
                AssetsProvider assetsProvider = AssetsProvider.f20767a;
                Webmaster.Companion companion = Webmaster.INSTANCE;
                JsonSerializer2 jsonSerializer2 = SettingsManagerImpl.this.jsonSerializer;
                String strM24704d = assetsProvider.m24704d("/install.id");
                Webmaster webmaster = (Webmaster) (strM24704d == null ? null : jsonSerializer2.mo8706a(strM24704d, companion));
                if (webmaster == null || (strMo24678n = webmaster.getAid()) == null) {
                    strMo24678n = null;
                } else {
                    SettingsManagerImpl.this.storage.mo24683q(strMo24678n);
                }
            }
            return new WebmasterIdSupporter(strMo24678n, SettingsManagerImpl.this.buildAuthenticity);
        }
    }

    public SettingsManagerImpl(GeneralSettingsStorage storage, Configurations configurations, DistributionManager distributionManager, Localization localization, ResolveApplicationId resolveApplicationId, BuildAuthenticity buildAuthenticity, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(distributionManager, "distributionManager");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(resolveApplicationId, "resolveApplicationId");
        Intrinsics.m19859f(buildAuthenticity, "buildAuthenticity");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.storage = storage;
        this.distributionManager = distributionManager;
        this.localization = localization;
        this.resolveApplicationId = resolveApplicationId;
        this.buildAuthenticity = buildAuthenticity;
        this.jsonSerializer = jsonSerializer;
        this.assistant = LazyJVM.m21605a(new d(configurations));
        this.webmasterIdSupporter = LazyJVM.m21605a(new e());
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: A0 */
    public String mo6427A0() {
        return this.resolveApplicationId.mo2189a(new b(), new c());
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: B */
    public boolean mo6428B() {
        Boolean boolMo24649B = this.storage.mo24649B();
        return boolMo24649B != null ? boolMo24649B.booleanValue() : m6469U1().getDefaultAutoUpdateEnabled();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: C0 */
    public void mo6429C0(boolean z9) {
        this.storage.mo24684r(Boolean.valueOf(z9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: F */
    public LogLevel mo6430F() {
        LogLevel logLevelMo24651F = this.storage.mo24651F();
        return logLevelMo24651F == null ? m6469U1().getDefaultLogLevel() : logLevelMo24651F;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: J */
    public int mo6431J() {
        Integer numMo24652J = this.storage.mo24652J();
        return numMo24652J != null ? numMo24652J.intValue() : m6469U1().getDefaultWatchdogPeriod();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: K1 */
    public void mo6432K1(boolean z9) {
        this.storage.mo24670g(Boolean.valueOf(z9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: M */
    public String mo6433M() {
        String strMo24653M = this.storage.mo24653M();
        return strMo24653M == null ? m6469U1().getDefaultUserEmail() : strMo24653M;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: N1 */
    public String mo6434N1() {
        return m6473Y1().m6941a();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: P */
    public Integer mo6435P() {
        Integer cid;
        Integer numMo24654P = this.storage.mo24654P();
        if (numMo24654P != null) {
            return numMo24654P;
        }
        AssetsProvider assetsProvider = AssetsProvider.f20767a;
        Webmaster.Companion companion = Webmaster.INSTANCE;
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM24704d = assetsProvider.m24704d("/install.id");
        Webmaster webmaster = (Webmaster) (strM24704d == null ? null : jsonSerializer2.mo8706a(strM24704d, companion));
        if (webmaster == null || (cid = webmaster.getCid()) == null) {
            return null;
        }
        this.storage.mo24648A(Integer.valueOf(cid.intValue()));
        return cid;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: P0 */
    public void mo6436P0() {
        this.storage.mo24679n0(null);
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: Q */
    public String mo6437Q() {
        String strMo24655Q = this.storage.mo24655Q();
        if (strMo24655Q != null) {
            return strMo24655Q;
        }
        String strM4075a = EventsSyntheticIdGenerator.f3361a.m4075a();
        this.storage.mo24672i(strM4075a);
        return strM4075a;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: Q0 */
    public void mo6438Q0(boolean z9) {
        this.storage.mo24682p(Boolean.valueOf(z9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: S0 */
    public void mo6439S0(int i9) {
        this.storage.mo24680o(Integer.valueOf(i9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: T */
    public boolean mo6440T() {
        Boolean boolMo24656T = this.storage.mo24656T();
        return boolMo24656T != null ? boolMo24656T.booleanValue() : m6469U1().getDefaultPrivacyPolicy();
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public SettingsImpExData mo44P1() {
        return new SettingsImpExData(mo6430F(), Boolean.valueOf(mo6440T()), Boolean.valueOf(mo6450f()), Boolean.valueOf(mo6455m()), Boolean.valueOf(mo6459s0()), Boolean.valueOf(m6471W1()), Boolean.valueOf(m6472X1()), mo6433M(), Boolean.valueOf(mo6453i0()), Boolean.valueOf(m6470V1()), mo6448e(), Integer.valueOf(mo6431J()), Boolean.valueOf(mo6447d0()), mo6444a0(), mo6442W(), mo6441V(), Boolean.valueOf(mo6428B()), Integer.valueOf(mo6446c0()), Boolean.valueOf(mo6457o0()), Boolean.valueOf(this.distributionManager.mo25414a()), mo6451f0());
    }

    /* JADX INFO: renamed from: U1 */
    public final a m6469U1() {
        return (a) this.assistant.getValue();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: V */
    public UpdateChannel mo6441V() {
        DecodedValue<UpdateChannel, Integer> decodedValueMo24687t = this.storage.mo24687t();
        if (decodedValueMo24687t instanceof DecodedValue.Recognized) {
            return (UpdateChannel) ((DecodedValue.Recognized) decodedValueMo24687t).m15356b();
        }
        if (decodedValueMo24687t instanceof DecodedValue.Unrecognized) {
            return m6469U1().getUndecodableUpdateChannel();
        }
        if (!Intrinsics.m19854a(decodedValueMo24687t, DecodedValue.a.f13730a)) {
            throw new NoWhenBranchMatchedException();
        }
        UpdateChannel defaultUpdateChannel = m6469U1().getDefaultUpdateChannel();
        this.storage.mo24690v(defaultUpdateChannel);
        return defaultUpdateChannel;
    }

    /* JADX INFO: renamed from: V1 */
    public boolean m6470V1() {
        Boolean boolMo24650C = this.storage.mo24650C();
        return boolMo24650C != null ? boolMo24650C.booleanValue() : m6469U1().getDefaultHighContrastTheme();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: W */
    public AutoUpdatePeriod mo6442W() {
        AutoUpdatePeriod autoUpdatePeriodMo24658W = this.storage.mo24658W();
        return autoUpdatePeriodMo24658W == null ? m6469U1().getDefaultAutoUpdatePeriod() : autoUpdatePeriodMo24658W;
    }

    /* JADX INFO: renamed from: W1 */
    public boolean m6471W1() {
        Boolean boolMo24689u = this.storage.mo24689u();
        return boolMo24689u != null ? boolMo24689u.booleanValue() : m6469U1().getDefaultOnboardingSecondShown();
    }

    /* JADX INFO: renamed from: X1 */
    public boolean m6472X1() {
        Boolean boolMo24676l = this.storage.mo24676l();
        return boolMo24676l != null ? boolMo24676l.booleanValue() : m6469U1().getDefaultProtectionHasBeenStartedOnce();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: Y */
    public String mo6443Y() {
        return this.storage.mo24659Y();
    }

    /* JADX INFO: renamed from: Y1 */
    public final WebmasterIdSupporter m6473Y1() {
        return (WebmasterIdSupporter) this.webmasterIdSupporter.getValue();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: a0 */
    public String mo6444a0() {
        String strMo24661a0 = this.storage.mo24661a0();
        return strMo24661a0 == null ? m6469U1().getDefaultLanguageCode() : strMo24661a0;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: b1 */
    public void mo6445b1(boolean z9) {
        this.storage.mo24694z(Boolean.valueOf(z9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: c0 */
    public int mo6446c0() {
        Integer numMo24664c0 = this.storage.mo24664c0();
        return numMo24664c0 != null ? numMo24664c0.intValue() : m6469U1().getDefaultUpdateNotificationShowsCount();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: d0 */
    public boolean mo6447d0() {
        Boolean boolMo24666d0 = this.storage.mo24666d0();
        return boolMo24666d0 != null ? boolMo24666d0.booleanValue() : m6469U1().getDefaultWatchdogEnabled();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: e */
    public Theme mo6448e() {
        Theme themeMo24667e = this.storage.mo24667e();
        return themeMo24667e == null ? m6469U1().getDefaultTheme() : themeMo24667e;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: e1 */
    public boolean mo6449e1() {
        return mo6459s0();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: f */
    public boolean mo6450f() {
        Boolean boolMo24668f = this.storage.mo24668f();
        return boolMo24668f != null ? boolMo24668f.booleanValue() : m6469U1().getDefaultAutomaticCrashReporting();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: f0 */
    public PauseDuration mo6451f0() {
        PauseDuration pauseDurationMo24669f0 = this.storage.mo24669f0();
        return pauseDurationMo24669f0 == null ? m6469U1().getDefaultPauseProtectionDuration() : pauseDurationMo24669f0;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: h */
    public void mo6452h(String str) {
        this.storage.mo24671h(str);
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: i0 */
    public boolean mo6453i0() {
        Boolean boolMo24673i0 = this.storage.mo24673i0();
        return boolMo24673i0 != null ? boolMo24673i0.booleanValue() : m6469U1().getDefaultAutoStart();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: k */
    public String mo6454k() {
        String strMo24675k = this.storage.mo24675k();
        return strMo24675k == null ? m6469U1().getDefaultLastSeenUpdateVersion() : strMo24675k;
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: m */
    public boolean mo6455m() {
        Boolean boolMo24677m = this.storage.mo24677m();
        return boolMo24677m != null ? boolMo24677m.booleanValue() : m6469U1().getDefaultTechnicalAndInteractionData();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: n0 */
    public void mo6456n0(String value) {
        Intrinsics.m19859f(value, "value");
        this.storage.mo24679n0(value);
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: o0 */
    public boolean mo6457o0() {
        Boolean boolMo24681o0 = this.storage.mo24681o0();
        return boolMo24681o0 != null ? boolMo24681o0.booleanValue() : m6469U1().getDefaultUpdateOnlyViaWiFi();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: o1 */
    public void mo6458o1(boolean z9) {
        this.storage.mo24674j(Boolean.valueOf(z9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: s0 */
    public boolean mo6459s0() {
        Boolean boolMo24686s0 = this.storage.mo24686s0();
        return boolMo24686s0 != null ? boolMo24686s0.booleanValue() : m6469U1().getDefaultOnboardingFirstShown();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: t0 */
    public void mo6460t0(LogLevel value) {
        Intrinsics.m19859f(value, "value");
        this.storage.mo24688t0(value);
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: v0 */
    public boolean mo6461v0() {
        return m6473Y1().getCryptoPaymentAllowed();
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: w0 */
    public void mo6462w0(boolean z9) {
        this.storage.mo24691w(Boolean.valueOf(z9));
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: x */
    public void mo6463x(String str) {
        this.storage.mo24692x(str);
    }

    @Override // p181U0.SettingsManager
    /* JADX INFO: renamed from: y */
    public Theme2 mo6464y() {
        Theme2 theme2Mo24693y = this.storage.mo24693y();
        return theme2Mo24693y == null ? m6469U1().getDefaultTvTheme() : theme2Mo24693y;
    }

    @Override // p037E0.PlusManager.d
    /* JADX INFO: renamed from: z0 */
    public void mo1114z0() {
        this.storage.mo24660a(null);
    }
}
