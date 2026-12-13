package p262a1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.Theme2;
import com.adguard.android.storage.UpdateChannel;
import com.google.android.material.color.DynamicColors;
import p032D1.Configurations;
import p042E1.GeneralSettingsStorage;
import p044E3.ResolveApplicationId;
import p056F5.Localization;
import p056F5.LocalizationExtensions;
import p094J3.EventsSyntheticIdGenerator;
import p234X3.JsonSerializer2;
import p277b1.WebmasterIdSupporter;
import p320e4.DecodedValue;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p338g0.SettingsImpExData;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p530x5.AssetsProvider;
import p530x5.BuildAuthenticity;
import p546z1.Webmaster;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a1.b, reason: use source file name */
/* JADX INFO: compiled from: SettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002«\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0018H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\u0018H\u0016¢\u0006\u0004\b%\u0010\"J\u000f\u0010&\u001a\u00020\u0018H\u0016¢\u0006\u0004\b&\u0010\"J\u000f\u0010'\u001a\u00020\u0018H\u0016¢\u0006\u0004\b'\u0010\"J\u000f\u0010(\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010\"J\u000f\u0010)\u001a\u00020\u0018H\u0016¢\u0006\u0004\b)\u0010\"J\u000f\u0010*\u001a\u00020\u0018H\u0016¢\u0006\u0004\b*\u0010\"J\u000f\u0010+\u001a\u00020\u0018H\u0016¢\u0006\u0004\b+\u0010\"J\u000f\u0010,\u001a\u00020\u0018H\u0016¢\u0006\u0004\b,\u0010\"J\u000f\u0010-\u001a\u00020\u0018H\u0016¢\u0006\u0004\b-\u0010\"J\u000f\u0010.\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010\"J\u000f\u0010/\u001a\u00020\u0018H\u0016¢\u0006\u0004\b/\u0010\"J\u000f\u00100\u001a\u00020\u0018H\u0016¢\u0006\u0004\b0\u0010\"J\u0011\u00102\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u0010\u0014J\u000f\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010KR$\u0010Q\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168V@RX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010W\u001a\u00020R2\u0006\u0010\u0017\u001a\u00020R8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0016\u0010Z\u001a\u0004\u0018\u00010\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR$\u0010^\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b[\u0010\u0014\"\u0004\b\\\u0010]R$\u0010`\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010\u0014\"\u0004\b_\u0010]R$\u0010c\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\ba\u0010\u0014\"\u0004\bb\u0010]R$\u0010f\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bd\u0010\u0014\"\u0004\be\u0010]R$\u0010i\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bg\u0010\u0014\"\u0004\bh\u0010]R\u0014\u0010k\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u00103R(\u0010o\u001a\u0004\u0018\u0001012\b\u0010\u0017\u001a\u0004\u0018\u0001018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bl\u00103\"\u0004\bm\u0010nR$\u0010r\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bp\u0010\u0014\"\u0004\bq\u0010]R$\u0010u\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bs\u0010\u0014\"\u0004\bt\u0010]R$\u0010x\u001a\u0002012\u0006\u0010\u0017\u001a\u0002018V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bv\u00103\"\u0004\bw\u0010nR$\u0010}\u001a\u00020y2\u0006\u0010\u0017\u001a\u00020y8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010z\"\u0004\b{\u0010|R%\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b~\u0010\u0014\"\u0004\b\u007f\u0010]R'\u0010\u0083\u0001\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010\u0014\"\u0005\b\u0082\u0001\u0010]R'\u0010\u0086\u0001\u001a\u0002012\u0006\u0010\u0017\u001a\u0002018V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u00103\"\u0005\b\u0085\u0001\u0010nR+\u0010\u0089\u0001\u001a\u0004\u0018\u0001012\b\u0010\u0017\u001a\u0004\u0018\u0001018V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u00103\"\u0005\b\u0088\u0001\u0010nR+\u0010\u008f\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0017\u001a\u00030\u008a\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R'\u0010\u0092\u0001\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0001\u0010\u0014\"\u0005\b\u0091\u0001\u0010]R'\u0010\u0095\u0001\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0001\u0010\u0014\"\u0005\b\u0094\u0001\u0010]R+\u0010\u009b\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0017\u001a\u00030\u0096\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010\u009e\u0001\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010N\"\u0005\b\u009d\u0001\u0010PR'\u0010¡\u0001\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009f\u0001\u0010\u0014\"\u0005\b \u0001\u0010]R+\u0010¤\u0001\u001a\u0004\u0018\u0001012\b\u0010\u0017\u001a\u0004\u0018\u0001018V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b¢\u0001\u00103\"\u0005\b£\u0001\u0010nR+\u0010ª\u0001\u001a\u00030¥\u00012\u0007\u0010\u0017\u001a\u00030¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001¨\u0006¬\u0001"}, m34209d2 = {"La1/b;", "La1/a;", "LE1/x;", "storage", "LD1/a;", "configurations", "Lx/a;", "distributionManager", "LF5/f;", "localization", "LE3/a;", "resolveApplicationId", "Lx5/c;", "buildAuthenticity", "LX3/c;", "jsonSerializer", "<init>", "(LE1/x;LD1/a;Lx/a;LF5/f;LE3/a;Lx5/c;LX3/c;)V", "", "A5", "()Z", "r7", "", "value", "Le7/E;", "c3", "(Ljava/lang/Integer;)V", "Lg0/a;", "c2", "()Lg0/a;", "params", "K1", "(Lg0/a;)V", "z", "()V", "x7", "x4", "t7", "k6", "B9", "T5", "W3", "o5", "L7", "o8", "E9", "la", "l8", "H5", "", "jb", "()Ljava/lang/String;", "P3", "kb", "c", "LE1/x;", DateTokenConverter.CONVERTER_KEY, "Lx/a;", "e", "LF5/f;", "f", "LE3/a;", "g", "Lx5/c;", "h", "LX3/c;", "La1/b$a;", IntegerTokenConverter.CONVERTER_KEY, "Le7/g;", "e2", "()La1/b$a;", "assistant", "Lb1/a;", "j", "S2", "()Lb1/a;", "webmasterIdSupporter", "I1", "()I", "o7", "(I)V", "watchdogPeriod", "Lcom/adguard/android/storage/LogLevel;", "l1", "()Lcom/adguard/android/storage/LogLevel;", "C3", "(Lcom/adguard/android/storage/LogLevel;)V", "logLevel", "Z1", "()Ljava/lang/Integer;", "couponId", "h2", "Y3", "(Z)V", "privacyPolicy", "h7", "automaticCrashReporting", "N", "p6", "technicalAndInteractionData", "z3", "d8", "onboardingFirstShown", "O2", "s6", "onboardingSecondShown", "I4", "applicationId", "P1", "N6", "(Ljava/lang/String;)V", "userEmail", "e3", "Za", "autoStart", "J3", "M4", "highContrastTheme", "a2", "setEventsSyntheticId", "eventsSyntheticId", "Lcom/adguard/android/storage/Theme;", "()Lcom/adguard/android/storage/Theme;", "r2", "(Lcom/adguard/android/storage/Theme;)V", "theme", "P2", "M9", "watchdogEnabled", "g2", "e6", "protectionHasBeenStartedOnce", "C2", "l3", "languageCode", "y2", "I0", "languageAgreedWithSystem", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "q2", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "E2", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)V", "autoUpdatePeriod", "c1", "j5", "autoUpdateEnabled", "s3", "Ja", "updateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "k2", "()Lcom/adguard/android/storage/UpdateChannel;", "q3", "(Lcom/adguard/android/storage/UpdateChannel;)V", "updateChannel", "K2", "v6", "updateNotificationShowsCount", "a0", "Y4", "updateBadgeActive", "I", "p", "lastSeenUpdateVersion", "Lcom/adguard/android/management/protection/PauseDuration;", "T2", "()Lcom/adguard/android/management/protection/PauseDuration;", "F0", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "pauseProtectionDuration", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: a1.b$a */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\nR\u001a\u0010\u0011\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\b\u001a\u0004\b\u0010\u0010\nR\u001a\u0010\u0013\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0016\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u0007\u0010\nR\u001a\u0010 \u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u001f\u0010\b\u001a\u0004\b\u0014\u0010\nR\u0017\u0010%\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0006X\u0086D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b1\u0010\nR\u001a\u00104\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b3\u0010\b\u001a\u0004\b3\u0010\nR\u001a\u00105\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u0018\u0010\u001bR\u0017\u00109\u001a\u0002068\u0006¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\b\u000f\u00108R\u001a\u0010;\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b:\u0010\b\u001a\u0004\b\f\u0010\nR\u001a\u0010>\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b<\u0010\b\u001a\u0004\b=\u0010\nR\u0017\u0010C\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b<\u0010BR\u0017\u0010E\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b=\u0010A\u001a\u0004\bD\u0010BR\u001a\u0010F\u001a\u00020+8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010-\u001a\u0004\b@\u0010/R\u001a\u0010G\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b1\u0010\b\u001a\u0004\b:\u0010\nR\u0019\u0010H\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b.\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010L\u001a\u00020I8\u0006¢\u0006\f\n\u0004\bD\u0010J\u001a\u0004\b\u001f\u0010KR\u0017\u0010Q\u001a\u00020M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b,\u0010P¨\u0006R"}, m34209d2 = {"La1/b$a;", "", "LD1/a;", "configurations", "<init>", "(LD1/a;)V", "", "a", "Z", "l", "()Z", "defaultPrivacyPolicy", "b", DateTokenConverter.CONVERTER_KEY, "defaultAutomaticCrashReporting", "c", "n", "defaultTechnicalAndInteractionData", IntegerTokenConverter.CONVERTER_KEY, "defaultOnboardingFirstShown", "e", "j", "defaultOnboardingSecondShown", "", "f", "Ljava/lang/String;", "t", "()Ljava/lang/String;", "defaultUserEmail", "g", "defaultAutoStart", "h", "defaultHighContrastTheme", "Lcom/adguard/android/storage/Theme;", "Lcom/adguard/android/storage/Theme;", "o", "()Lcom/adguard/android/storage/Theme;", "defaultTheme", "Lcom/adguard/android/storage/TVTheme;", "Lcom/adguard/android/storage/TVTheme;", "getDefaultTvTheme", "()Lcom/adguard/android/storage/TVTheme;", "defaultTvTheme", "", "k", "I", "v", "()I", "defaultWatchdogPeriod", "u", "defaultWatchdogEnabled", "m", "defaultProtectionHasBeenStartedOnce", "defaultLanguageCode", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "defaultAutoUpdatePeriod", "p", "defaultAutoUpdateEnabled", "q", "s", "defaultUpdateOnlyViaWiFi", "Lcom/adguard/android/storage/UpdateChannel;", "r", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "defaultUpdateChannel", "w", "undecodableUpdateChannel", "defaultUpdateNotificationShowsCount", "defaultUpdateBadgeActive", "defaultLastSeenUpdateVersion", "Lcom/adguard/android/storage/LogLevel;", "Lcom/adguard/android/storage/LogLevel;", "()Lcom/adguard/android/storage/LogLevel;", "defaultLogLevel", "Lcom/adguard/android/management/protection/PauseDuration;", "x", "Lcom/adguard/android/management/protection/PauseDuration;", "()Lcom/adguard/android/management/protection/PauseDuration;", "defaultPauseProtectionDuration", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        public final boolean defaultUpdateBadgeActive;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public final String defaultLastSeenUpdateVersion;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public final LogLevel defaultLogLevel;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        public final PauseDuration defaultPauseProtectionDuration;

        public a(Configurations configurations) {
            Intrinsics3.m34267g(configurations, "configurations");
            this.defaultAutoStart = true;
            this.defaultTheme = AndroidVersion.f36465a.m33748e() ? Theme.System : Theme.Light;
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
        public final boolean getDefaultUpdateBadgeActive() {
            return this.defaultUpdateBadgeActive;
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

    /* JADX INFO: renamed from: a1.b$b */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<String> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return SettingsManagerImpl.this.storage.mo2817O3();
        }
    }

    /* JADX INFO: renamed from: a1.b$c */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m14337a(String it) {
            Intrinsics3.m34267g(it, "it");
            SettingsManagerImpl.this.storage.mo2839c4(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m14337a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a1.b$d */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"La1/b$a;", "a", "()La1/b$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Configurations f12843e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Configurations configurations) {
            super(0);
            this.f12843e = configurations;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a(this.f12843e);
        }
    }

    /* JADX INFO: renamed from: a1.b$e */
    /* JADX INFO: compiled from: SettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lb1/a;", "a", "()Lb1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<WebmasterIdSupporter> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final WebmasterIdSupporter invoke() {
            String strMo2828W3 = SettingsManagerImpl.this.storage.mo2828W3();
            if (strMo2828W3 == null) {
                AssetsProvider assetsProvider = AssetsProvider.f41761a;
                Webmaster.Companion companion = Webmaster.INSTANCE;
                JsonSerializer2 jsonSerializer2 = SettingsManagerImpl.this.jsonSerializer;
                String strM39880d = assetsProvider.m39880d("/install.id");
                Webmaster webmaster = (Webmaster) (strM39880d == null ? null : jsonSerializer2.mo13517b(strM39880d, companion));
                if (webmaster == null || (strMo2828W3 = webmaster.getAid()) == null) {
                    strMo2828W3 = null;
                } else {
                    SettingsManagerImpl.this.storage.mo2832Z3(strMo2828W3);
                }
            }
            return new WebmasterIdSupporter(strMo2828W3, SettingsManagerImpl.this.buildAuthenticity);
        }
    }

    public SettingsManagerImpl(GeneralSettingsStorage storage, Configurations configurations, DistributionManager distributionManager, Localization localization, ResolveApplicationId resolveApplicationId, BuildAuthenticity buildAuthenticity, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(resolveApplicationId, "resolveApplicationId");
        Intrinsics3.m34267g(buildAuthenticity, "buildAuthenticity");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.storage = storage;
        this.distributionManager = distributionManager;
        this.localization = localization;
        this.resolveApplicationId = resolveApplicationId;
        this.buildAuthenticity = buildAuthenticity;
        this.jsonSerializer = jsonSerializer;
        this.assistant = LazyJVM.m27662b(new d(configurations));
        this.webmasterIdSupporter = LazyJVM.m27662b(new e());
    }

    /* JADX INFO: renamed from: A5 */
    public final boolean m14305A5() {
        if (!LocalizationExtensions.m3192d(this.localization, mo14239C2())) {
            Localization localization = this.localization;
            if (!LocalizationExtensions.m3192d(localization, localization.m3188b().getLanguage())) {
                return false;
            }
        }
        return true;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: B9 */
    public void mo14238B9() {
        this.storage.mo2805E2(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: C2 */
    public String mo14239C2() {
        String strMo2803C2 = this.storage.mo2803C2();
        return strMo2803C2 == null ? m14311e2().getDefaultLanguageCode() : strMo2803C2;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: C3 */
    public void mo14240C3(LogLevel value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2804C3(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: E2 */
    public void mo14241E2(AutoUpdatePeriod value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2805E2(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: E9 */
    public void mo14242E9() {
        this.storage.mo2804C3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: F0 */
    public void mo14243F0(PauseDuration value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2806F0(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: H5 */
    public void mo14244H5() {
        this.storage.mo2806F0(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: I */
    public String mo14245I() {
        String strMo2807I = this.storage.mo2807I();
        return strMo2807I == null ? m14311e2().getDefaultLastSeenUpdateVersion() : strMo2807I;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: I0 */
    public void mo14246I0(String str) {
        this.storage.mo2808I0(str);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: I1 */
    public int mo14247I1() {
        Integer numMo2809I1 = this.storage.mo2809I1();
        return numMo2809I1 != null ? numMo2809I1.intValue() : m14311e2().getDefaultWatchdogPeriod();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: I4 */
    public String mo14248I4() {
        return this.resolveApplicationId.mo2866a(new b(), new c());
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: J3 */
    public boolean mo14249J3() {
        Boolean boolMo2810J3 = this.storage.mo2810J3();
        return boolMo2810J3 != null ? boolMo2810J3.booleanValue() : m14311e2().getDefaultHighContrastTheme();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: Ja */
    public void mo14250Ja(boolean z9) {
        this.storage.mo2822R3(Boolean.valueOf(z9));
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(SettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        int iIntValue;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        int iIntValue2;
        boolean zBooleanValue5;
        boolean zBooleanValue6;
        boolean zBooleanValue7;
        boolean zBooleanValue8;
        boolean zBooleanValue9;
        boolean zBooleanValue10;
        boolean zBooleanValue11;
        boolean zBooleanValue12;
        Intrinsics3.m34267g(params, "params");
        LogLevel logLevel = params.getLogLevel();
        if (logLevel != null && logLevel != mo14283l1()) {
            mo14240C3(logLevel);
        }
        Boolean privacyPolicy = params.getPrivacyPolicy();
        if (privacyPolicy != null && (zBooleanValue12 = privacyPolicy.booleanValue()) != mo14276h2()) {
            mo14262Y3(zBooleanValue12);
        }
        Boolean automaticCrashReporting = params.getAutomaticCrashReporting();
        if (automaticCrashReporting != null && (zBooleanValue11 = automaticCrashReporting.booleanValue()) != mo14274f()) {
            mo14277h7(zBooleanValue11);
        }
        Boolean technicalAndInteractionData = params.getTechnicalAndInteractionData();
        if (technicalAndInteractionData != null && (zBooleanValue10 = technicalAndInteractionData.booleanValue()) != mo14255N()) {
            mo14290p6(zBooleanValue10);
        }
        Boolean onboardingFirstShown = params.getOnboardingFirstShown();
        if (onboardingFirstShown != null && (zBooleanValue9 = onboardingFirstShown.booleanValue()) != mo14301z3()) {
            mo14270d8(zBooleanValue9);
        }
        Boolean onboardingSecondShown = params.getOnboardingSecondShown();
        if (onboardingSecondShown != null && (zBooleanValue8 = onboardingSecondShown.booleanValue()) != m14308O2()) {
            m14313s6(zBooleanValue8);
        }
        Boolean protectionHasBeenStartedOnce = params.getProtectionHasBeenStartedOnce();
        if (protectionHasBeenStartedOnce != null && (zBooleanValue7 = protectionHasBeenStartedOnce.booleanValue()) != mo14275g2()) {
            mo14273e6(zBooleanValue7);
        }
        String userEmail = params.getUserEmail();
        if (userEmail != null && !Intrinsics3.m34262b(userEmail, mo14256P1())) {
            m14307N6(userEmail);
        }
        Boolean autoStart = params.getAutoStart();
        if (autoStart != null && (zBooleanValue6 = autoStart.booleanValue()) != mo14272e3()) {
            mo14265Za(zBooleanValue6);
        }
        Boolean highContrastTheme = params.getHighContrastTheme();
        if (highContrastTheme != null && (zBooleanValue5 = highContrastTheme.booleanValue()) != mo14249J3()) {
            mo14253M4(zBooleanValue5);
        }
        Theme theme = params.getTheme();
        if (theme != null && theme != mo14271e() && (theme != Theme.SystemDynamic || DynamicColors.isDynamicColorAvailable())) {
            mo14293r2(theme);
        }
        Integer watchdogPeriod = params.getWatchdogPeriod();
        if (watchdogPeriod != null && (iIntValue2 = watchdogPeriod.intValue()) != mo14247I1()) {
            m14312o7(iIntValue2);
        }
        Boolean watchdogEnabled = params.getWatchdogEnabled();
        if (watchdogEnabled != null && (zBooleanValue4 = watchdogEnabled.booleanValue()) != mo14257P2()) {
            mo14254M9(zBooleanValue4);
        }
        String languageCode = params.getLanguageCode();
        if (languageCode != null && !Intrinsics3.m34262b(languageCode, mo14239C2())) {
            mo14284l3(languageCode);
        }
        AutoUpdatePeriod autoUpdatePeriod = params.getAutoUpdatePeriod();
        if (autoUpdatePeriod != null && autoUpdatePeriod != mo14291q2()) {
            mo14241E2(autoUpdatePeriod);
        }
        UpdateChannel updateChannel = params.getUpdateChannel();
        if (updateChannel != null && updateChannel != mo14280k2()) {
            mo14292q3(updateChannel);
        }
        Boolean autoUpdateEnabled = params.getAutoUpdateEnabled();
        if (autoUpdateEnabled != null && (zBooleanValue3 = autoUpdateEnabled.booleanValue()) != mo14268c1()) {
            mo14278j5(zBooleanValue3);
        }
        Integer updateNotificationShowsCount = params.getUpdateNotificationShowsCount();
        if (updateNotificationShowsCount != null && (iIntValue = updateNotificationShowsCount.intValue()) != mo14251K2()) {
            mo14297v6(iIntValue);
        }
        Boolean updateOnlyViaWiFi = params.getUpdateOnlyViaWiFi();
        if (updateOnlyViaWiFi != null && (zBooleanValue2 = updateOnlyViaWiFi.booleanValue()) != mo14295s3()) {
            mo14250Ja(zBooleanValue2);
        }
        Boolean useSimplifiedUiMode = params.getUseSimplifiedUiMode();
        if (useSimplifiedUiMode != null && (zBooleanValue = useSimplifiedUiMode.booleanValue()) != this.distributionManager.mo39726b()) {
            this.distributionManager.mo39731g(zBooleanValue);
        }
        PauseDuration pauseProtectionDuration = params.getPauseProtectionDuration();
        if (pauseProtectionDuration == null || mo14259T2() == pauseProtectionDuration) {
            return;
        }
        mo14243F0(pauseProtectionDuration);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: K2 */
    public int mo14251K2() {
        Integer numMo2811K2 = this.storage.mo2811K2();
        return numMo2811K2 != null ? numMo2811K2.intValue() : m14311e2().getDefaultUpdateNotificationShowsCount();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: L7 */
    public void mo14252L7() {
        this.storage.mo2847g4(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: M4 */
    public void mo14253M4(boolean z9) {
        this.storage.mo2814M3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: M9 */
    public void mo14254M9(boolean z9) {
        this.storage.mo2825T3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: N */
    public boolean mo14255N() {
        Boolean boolMo2815N = this.storage.mo2815N();
        return boolMo2815N != null ? boolMo2815N.booleanValue() : m14311e2().getDefaultTechnicalAndInteractionData();
    }

    /* JADX INFO: renamed from: N6 */
    public void m14307N6(String str) {
        this.storage.mo2813L3(str);
    }

    /* JADX INFO: renamed from: O2 */
    public boolean m14308O2() {
        Boolean boolMo2843e4 = this.storage.mo2843e4();
        return boolMo2843e4 != null ? boolMo2843e4.booleanValue() : m14311e2().getDefaultOnboardingSecondShown();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: P1 */
    public String mo14256P1() {
        String strMo2818P1 = this.storage.mo2818P1();
        return strMo2818P1 == null ? m14311e2().getDefaultUserEmail() : strMo2818P1;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: P2 */
    public boolean mo14257P2() {
        Boolean boolMo2819P2 = this.storage.mo2819P2();
        return boolMo2819P2 != null ? boolMo2819P2.booleanValue() : m14311e2().getDefaultWatchdogEnabled();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: P3 */
    public boolean mo14258P3() {
        return m14309S2().getCryptoPaymentAllowed();
    }

    /* JADX INFO: renamed from: S2 */
    public final WebmasterIdSupporter m14309S2() {
        return (WebmasterIdSupporter) this.webmasterIdSupporter.getValue();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: T2 */
    public PauseDuration mo14259T2() {
        PauseDuration pauseDurationMo2824T2 = this.storage.mo2824T2();
        return pauseDurationMo2824T2 == null ? m14311e2().getDefaultPauseProtectionDuration() : pauseDurationMo2824T2;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: T5 */
    public void mo14260T5() {
        this.storage.mo2812K3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: W3 */
    public void mo14261W3() {
        this.storage.mo2822R3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: Y3 */
    public void mo14262Y3(boolean z9) {
        this.storage.mo2845f4(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: Y4 */
    public void mo14263Y4(boolean z9) {
        this.storage.mo2836b4(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: Z1 */
    public Integer mo14264Z1() {
        Integer cid;
        Integer numMo2831Z1 = this.storage.mo2831Z1();
        if (numMo2831Z1 != null) {
            return numMo2831Z1;
        }
        AssetsProvider assetsProvider = AssetsProvider.f41761a;
        Webmaster.Companion companion = Webmaster.INSTANCE;
        JsonSerializer2 jsonSerializer2 = this.jsonSerializer;
        String strM39880d = assetsProvider.m39880d("/install.id");
        Webmaster webmaster = (Webmaster) (strM39880d == null ? null : jsonSerializer2.mo13517b(strM39880d, companion));
        if (webmaster == null || (cid = webmaster.getCid()) == null) {
            return null;
        }
        this.storage.mo2849h4(Integer.valueOf(cid.intValue()));
        return cid;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: Za */
    public void mo14265Za(boolean z9) {
        this.storage.mo2820P3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: a0 */
    public boolean mo14266a0() {
        Boolean boolMo2833a0 = this.storage.mo2833a0();
        return boolMo2833a0 != null ? boolMo2833a0.booleanValue() : m14311e2().getDefaultUpdateBadgeActive();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: a2 */
    public String mo14267a2() {
        String strMo2834a2 = this.storage.mo2834a2();
        if (strMo2834a2 != null) {
            return strMo2834a2;
        }
        String strM6827a = EventsSyntheticIdGenerator.f5801a.m6827a();
        this.storage.mo2826U3(strM6827a);
        return strM6827a;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: c1 */
    public boolean mo14268c1() {
        Boolean boolMo2837c1 = this.storage.mo2837c1();
        return boolMo2837c1 != null ? boolMo2837c1.booleanValue() : m14311e2().getDefaultAutoUpdateEnabled();
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: c2, reason: merged with bridge method [inline-methods] */
    public SettingsImpExData mo1066sb() {
        return new SettingsImpExData(mo14283l1(), Boolean.valueOf(mo14276h2()), Boolean.valueOf(mo14274f()), Boolean.valueOf(mo14255N()), Boolean.valueOf(mo14301z3()), Boolean.valueOf(m14308O2()), Boolean.valueOf(mo14275g2()), mo14256P1(), Boolean.valueOf(mo14272e3()), Boolean.valueOf(mo14249J3()), mo14271e(), Integer.valueOf(mo14247I1()), Boolean.valueOf(mo14257P2()), mo14239C2(), mo14291q2(), mo14280k2(), Boolean.valueOf(mo14268c1()), Integer.valueOf(mo14251K2()), Boolean.valueOf(mo14295s3()), Boolean.valueOf(this.distributionManager.mo39726b()), mo14259T2());
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: c3 */
    public void mo14269c3(Integer value) {
        GeneralSettingsStorage generalSettingsStorage = this.storage;
        if (value == null) {
            value = Integer.valueOf(m14311e2().getDefaultWatchdogPeriod());
        }
        generalSettingsStorage.mo2838c3(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: d8 */
    public void mo14270d8(boolean z9) {
        this.storage.mo2827V3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: e */
    public Theme mo14271e() {
        Theme themeMo2841e = this.storage.mo2841e();
        return themeMo2841e == null ? m14311e2().getDefaultTheme() : themeMo2841e;
    }

    /* JADX INFO: renamed from: e2 */
    public final a m14311e2() {
        return (a) this.assistant.getValue();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: e3 */
    public boolean mo14272e3() {
        Boolean boolMo2842e3 = this.storage.mo2842e3();
        return boolMo2842e3 != null ? boolMo2842e3.booleanValue() : m14311e2().getDefaultAutoStart();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: e6 */
    public void mo14273e6(boolean z9) {
        this.storage.mo2835a4(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: f */
    public boolean mo14274f() {
        Boolean boolMo2844f = this.storage.mo2844f();
        return boolMo2844f != null ? boolMo2844f.booleanValue() : m14311e2().getDefaultAutomaticCrashReporting();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: g2 */
    public boolean mo14275g2() {
        Boolean boolMo2846g2 = this.storage.mo2846g2();
        return boolMo2846g2 != null ? boolMo2846g2.booleanValue() : m14311e2().getDefaultProtectionHasBeenStartedOnce();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: h2 */
    public boolean mo14276h2() {
        Boolean boolMo2848h2 = this.storage.mo2848h2();
        return boolMo2848h2 != null ? boolMo2848h2.booleanValue() : m14311e2().getDefaultPrivacyPolicy();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: h7 */
    public void mo14277h7(boolean z9) {
        this.storage.mo2847g4(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: j5 */
    public void mo14278j5(boolean z9) {
        this.storage.mo2812K3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: jb */
    public String mo14279jb() {
        return m14309S2().m15240a();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: k2 */
    public UpdateChannel mo14280k2() {
        DecodedValue<UpdateChannel, Integer> decodedValueMo2840d4 = this.storage.mo2840d4();
        if (decodedValueMo2840d4 instanceof DecodedValue.Recognized) {
            return (UpdateChannel) ((DecodedValue.Recognized) decodedValueMo2840d4).m27609b();
        }
        if (decodedValueMo2840d4 instanceof DecodedValue.Unrecognized) {
            return m14311e2().getUndecodableUpdateChannel();
        }
        if (!Intrinsics3.m34262b(decodedValueMo2840d4, DecodedValue.a.f31203a)) {
            throw new NoWhenBranchMatchedException();
        }
        UpdateChannel defaultUpdateChannel = m14311e2().getDefaultUpdateChannel();
        this.storage.mo2855q3(defaultUpdateChannel);
        return defaultUpdateChannel;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: k6 */
    public void mo14281k6() {
        this.storage.mo2852l3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: kb */
    public boolean mo14282kb() {
        return (!m14309S2().getAdGuardVpnPromotionAllowed() || m14305A5() || this.distributionManager.mo39727c()) ? false : true;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: l1 */
    public LogLevel mo14283l1() {
        LogLevel logLevelMo2851l1 = this.storage.mo2851l1();
        return logLevelMo2851l1 == null ? m14311e2().getDefaultLogLevel() : logLevelMo2851l1;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: l3 */
    public void mo14284l3(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2852l3(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: l8 */
    public void mo14285l8() {
        this.storage.mo2825T3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: la */
    public void mo14286la() {
        this.storage.mo2838c3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: o5 */
    public void mo14287o5() {
        this.storage.mo2855q3(null);
    }

    /* JADX INFO: renamed from: o7 */
    public final void m14312o7(int i10) {
        this.storage.mo2838c3(Integer.valueOf(i10));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: o8 */
    public void mo14288o8() {
        this.storage.mo2830Y3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: p */
    public void mo14289p(String str) {
        this.storage.mo2853p(str);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: p6 */
    public void mo14290p6(boolean z9) {
        this.storage.mo2830Y3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: q2 */
    public AutoUpdatePeriod mo14291q2() {
        AutoUpdatePeriod autoUpdatePeriodMo2854q2 = this.storage.mo2854q2();
        return autoUpdatePeriodMo2854q2 == null ? m14311e2().getDefaultAutoUpdatePeriod() : autoUpdatePeriodMo2854q2;
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: q3 */
    public void mo14292q3(UpdateChannel value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2855q3(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: r2 */
    public void mo14293r2(Theme value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2856r2(value);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: r7 */
    public boolean mo14294r7() {
        return mo14301z3();
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: s3 */
    public boolean mo14295s3() {
        Boolean boolMo2857s3 = this.storage.mo2857s3();
        return boolMo2857s3 != null ? boolMo2857s3.booleanValue() : m14311e2().getDefaultUpdateOnlyViaWiFi();
    }

    /* JADX INFO: renamed from: s6 */
    public void m14313s6(boolean z9) {
        this.storage.mo2821Q3(Boolean.valueOf(z9));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: t7 */
    public void mo14296t7() {
        this.storage.mo2856r2(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: v6 */
    public void mo14297v6(int i10) {
        this.storage.mo2829X3(Integer.valueOf(i10));
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: x4 */
    public void mo14298x4() {
        this.storage.mo2814M3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: x7 */
    public void mo14299x7() {
        this.storage.mo2820P3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: y2 */
    public String mo14300y2() {
        return this.storage.mo2858y2();
    }

    @Override // p101K0.PlusManager.d
    /* JADX INFO: renamed from: z */
    public void mo7020z() {
        this.storage.mo2813L3(null);
    }

    @Override // p262a1.SettingsManager
    /* JADX INFO: renamed from: z3 */
    public boolean mo14301z3() {
        Boolean boolMo2859z3 = this.storage.mo2859z3();
        return boolMo2859z3 != null ? boolMo2859z3.booleanValue() : m14311e2().getDefaultOnboardingFirstShown();
    }
}
