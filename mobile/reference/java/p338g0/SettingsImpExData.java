package p338g0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.UpdateChannel;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: SettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b.\b\u0086\b\u0018\u0000 Y2\u00020\u0001:\u0001&BÙ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u008c\u0002\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b7\u00106R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b9\u00106R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b<\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010=\u001a\u0004\b>\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00106R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u00106R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b?\u0010ER\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bL\u0010)R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010M\u001a\u0004\b0\u0010NR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bH\u0010O\u001a\u0004\bA\u0010PR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bQ\u00104\u001a\u0004\bR\u00106R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bS\u0010G\u001a\u0004\bC\u0010IR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bT\u00104\u001a\u0004\bF\u00106R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bU\u00104\u001a\u0004\bJ\u00106R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\b;\u0010X¨\u0006Z"}, m34209d2 = {"Lg0/a;", "LX3/b;", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "", "privacyPolicy", "automaticCrashReporting", "technicalAndInteractionData", "onboardingFirstShown", "onboardingSecondShown", "protectionHasBeenStartedOnce", "", "userEmail", "autoStart", "highContrastTheme", "Lcom/adguard/android/storage/Theme;", "theme", "", "watchdogPeriod", "watchdogEnabled", "languageCode", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "autoUpdatePeriod", "Lcom/adguard/android/storage/UpdateChannel;", "updateChannel", "autoUpdateEnabled", "updateNotificationShowsCount", "updateOnlyViaWiFi", "useSimplifiedUiMode", "Lcom/adguard/android/management/protection/PauseDuration;", "pauseProtectionDuration", "<init>", "(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)Lg0/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/storage/LogLevel;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/LogLevel;", "Ljava/lang/Boolean;", "m", "()Ljava/lang/Boolean;", "j", "f", "k", "o", "l", "n", "Ljava/lang/String;", "u", "p", "c", "q", "g", "r", "Lcom/adguard/android/storage/Theme;", "()Lcom/adguard/android/storage/Theme;", "s", "Ljava/lang/Integer;", "w", "()Ljava/lang/Integer;", "t", "v", "h", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "x", DateTokenConverter.CONVERTER_KEY, "y", "z", "A", "B", "Lcom/adguard/android/management/protection/PauseDuration;", "()Lcom/adguard/android/management/protection/PauseDuration;", "C", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final Boolean useSimplifiedUiMode;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final PauseDuration pauseProtectionDuration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final LogLevel logLevel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean privacyPolicy;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean automaticCrashReporting;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean technicalAndInteractionData;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean onboardingFirstShown;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final Boolean onboardingSecondShown;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean protectionHasBeenStartedOnce;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final String userEmail;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Boolean autoStart;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Boolean highContrastTheme;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Theme theme;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final Integer watchdogPeriod;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Boolean watchdogEnabled;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final String languageCode;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final AutoUpdatePeriod autoUpdatePeriod;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final UpdateChannel updateChannel;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Boolean autoUpdateEnabled;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Integer updateNotificationShowsCount;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final Boolean updateOnlyViaWiFi;

    /* JADX INFO: renamed from: g0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lg0/a$a;", "LX3/a;", "Lg0/a;", "<init>", "()V", "c", "()Lg0/a;", "Lc4/a;", "view", "b", "(Lc4/a;)Lg0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<SettingsImpExData> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SettingsImpExData mo0a(DeserializedJsonView view) {
            LogLevel logLevel;
            Theme theme;
            AutoUpdatePeriod autoUpdatePeriod;
            UpdateChannel updateChannel;
            UpdateChannel updateChannel2;
            AutoUpdatePeriod autoUpdatePeriod2;
            Theme theme2;
            LogLevel logLevel2;
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p(DataKey.LogLevel.getIdentifier());
            PauseDuration pauseDuration = null;
            if (strMo13978p != null) {
                LogLevel[] logLevelArrValues = LogLevel.values();
                int length = logLevelArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        logLevel2 = null;
                        break;
                    }
                    logLevel2 = logLevelArrValues[i10];
                    if (Intrinsics3.m34262b(logLevel2.name(), strMo13978p)) {
                        break;
                    }
                    i10++;
                }
                logLevel = logLevel2;
            } else {
                logLevel = null;
            }
            Boolean boolMo13969g = view.mo13969g(DataKey.PrivacyPolicy.getIdentifier());
            Boolean boolMo13969g2 = view.mo13969g(DataKey.AutomaticCrashReporting.getIdentifier());
            Boolean boolMo13969g3 = view.mo13969g(DataKey.TechnicalAndInteractionData.getIdentifier());
            Boolean boolMo13969g4 = view.mo13969g(DataKey.OnboardingFirstShown.getIdentifier());
            Boolean boolMo13969g5 = view.mo13969g(DataKey.OnboardingSecondShown.getIdentifier());
            Boolean boolMo13969g6 = view.mo13969g(DataKey.ProtectionHasBeenStartedOnce.getIdentifier());
            String strMo13978p2 = view.mo13978p(DataKey.UserEmail.getIdentifier());
            Boolean boolMo13969g7 = view.mo13969g(DataKey.AutoStart.getIdentifier());
            Boolean boolMo13969g8 = view.mo13969g(DataKey.HighContrastTheme.getIdentifier());
            String strMo13978p3 = view.mo13978p(DataKey.Theme.getIdentifier());
            if (strMo13978p3 != null) {
                Theme[] themeArrValues = Theme.values();
                int length2 = themeArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        theme2 = null;
                        break;
                    }
                    theme2 = themeArrValues[i11];
                    if (Intrinsics3.m34262b(theme2.name(), strMo13978p3)) {
                        break;
                    }
                    i11++;
                }
                theme = theme2;
            } else {
                theme = null;
            }
            Integer numMo13964b = view.mo13964b(DataKey.WatchdogPeriod.getIdentifier());
            Boolean boolMo13969g9 = view.mo13969g(DataKey.WatchdogEnabled.getIdentifier());
            String strMo13978p4 = view.mo13978p(DataKey.LanguageCode.getIdentifier());
            String strMo13978p5 = view.mo13978p(DataKey.AutoUpdatePeriod.getIdentifier());
            if (strMo13978p5 != null) {
                AutoUpdatePeriod[] autoUpdatePeriodArrValues = AutoUpdatePeriod.values();
                int length3 = autoUpdatePeriodArrValues.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length3) {
                        autoUpdatePeriod2 = null;
                        break;
                    }
                    autoUpdatePeriod2 = autoUpdatePeriodArrValues[i12];
                    if (Intrinsics3.m34262b(autoUpdatePeriod2.name(), strMo13978p5)) {
                        break;
                    }
                    i12++;
                }
                autoUpdatePeriod = autoUpdatePeriod2;
            } else {
                autoUpdatePeriod = null;
            }
            String strMo13978p6 = view.mo13978p(DataKey.UpdateChannel.getIdentifier());
            if (strMo13978p6 != null) {
                UpdateChannel[] updateChannelArrValues = UpdateChannel.values();
                int length4 = updateChannelArrValues.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length4) {
                        updateChannel2 = null;
                        break;
                    }
                    updateChannel2 = updateChannelArrValues[i13];
                    if (Intrinsics3.m34262b(updateChannel2.name(), strMo13978p6)) {
                        break;
                    }
                    i13++;
                }
                updateChannel = updateChannel2;
            } else {
                updateChannel = null;
            }
            Boolean boolMo13969g10 = view.mo13969g(DataKey.AutoUpdateEnabled.getIdentifier());
            Integer numMo13964b2 = view.mo13964b(DataKey.UpdateNotificationShowsCount.getIdentifier());
            Boolean boolMo13969g11 = view.mo13969g(DataKey.UpdateOnlyViaWiFi.getIdentifier());
            Boolean boolMo13969g12 = view.mo13969g(DataKey.UseSimplifiedUiMode.getIdentifier());
            String strMo13978p7 = view.mo13978p(DataKey.PauseProtectionDuration.getIdentifier());
            if (strMo13978p7 != null) {
                for (PauseDuration pauseDuration2 : PauseDuration.values()) {
                    if (Intrinsics3.m34262b(pauseDuration2.name(), strMo13978p7)) {
                        pauseDuration = pauseDuration2;
                        break;
                    }
                }
            }
            return new SettingsImpExData(logLevel, boolMo13969g, boolMo13969g2, boolMo13969g3, boolMo13969g4, boolMo13969g5, boolMo13969g6, strMo13978p2, boolMo13969g7, boolMo13969g8, theme, numMo13964b, boolMo13969g9, strMo13978p4, autoUpdatePeriod, updateChannel, boolMo13969g10, numMo13964b2, boolMo13969g11, boolMo13969g12, pauseDuration);
        }

        /* JADX INFO: renamed from: c */
        public final SettingsImpExData m28795c() {
            return new SettingsImpExData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SettingsImpExData(LogLevel logLevel, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str, Boolean bool7, Boolean bool8, Theme theme, Integer num, Boolean bool9, String str2, AutoUpdatePeriod autoUpdatePeriod, UpdateChannel updateChannel, Boolean bool10, Integer num2, Boolean bool11, Boolean bool12, PauseDuration pauseDuration) {
        this.logLevel = logLevel;
        this.privacyPolicy = bool;
        this.automaticCrashReporting = bool2;
        this.technicalAndInteractionData = bool3;
        this.onboardingFirstShown = bool4;
        this.onboardingSecondShown = bool5;
        this.protectionHasBeenStartedOnce = bool6;
        this.userEmail = str;
        this.autoStart = bool7;
        this.highContrastTheme = bool8;
        this.theme = theme;
        this.watchdogPeriod = num;
        this.watchdogEnabled = bool9;
        this.languageCode = str2;
        this.autoUpdatePeriod = autoUpdatePeriod;
        this.updateChannel = updateChannel;
        this.autoUpdateEnabled = bool10;
        this.updateNotificationShowsCount = num2;
        this.updateOnlyViaWiFi = bool11;
        this.useSimplifiedUiMode = bool12;
        this.pauseProtectionDuration = pauseDuration;
    }

    /* JADX INFO: renamed from: a */
    public final SettingsImpExData m28772a(LogLevel logLevel, Boolean privacyPolicy, Boolean automaticCrashReporting, Boolean technicalAndInteractionData, Boolean onboardingFirstShown, Boolean onboardingSecondShown, Boolean protectionHasBeenStartedOnce, String userEmail, Boolean autoStart, Boolean highContrastTheme, Theme theme, Integer watchdogPeriod, Boolean watchdogEnabled, String languageCode, AutoUpdatePeriod autoUpdatePeriod, UpdateChannel updateChannel, Boolean autoUpdateEnabled, Integer updateNotificationShowsCount, Boolean updateOnlyViaWiFi, Boolean useSimplifiedUiMode, PauseDuration pauseProtectionDuration) {
        return new SettingsImpExData(logLevel, privacyPolicy, automaticCrashReporting, technicalAndInteractionData, onboardingFirstShown, onboardingSecondShown, protectionHasBeenStartedOnce, userEmail, autoStart, highContrastTheme, theme, watchdogPeriod, watchdogEnabled, languageCode, autoUpdatePeriod, updateChannel, autoUpdateEnabled, updateNotificationShowsCount, updateOnlyViaWiFi, useSimplifiedUiMode, pauseProtectionDuration);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getAutoStart() {
        return this.autoStart;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getAutoUpdateEnabled() {
        return this.autoUpdateEnabled;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final AutoUpdatePeriod getAutoUpdatePeriod() {
        return this.autoUpdatePeriod;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingsImpExData)) {
            return false;
        }
        SettingsImpExData settingsImpExData = (SettingsImpExData) other;
        return this.logLevel == settingsImpExData.logLevel && Intrinsics3.m34262b(this.privacyPolicy, settingsImpExData.privacyPolicy) && Intrinsics3.m34262b(this.automaticCrashReporting, settingsImpExData.automaticCrashReporting) && Intrinsics3.m34262b(this.technicalAndInteractionData, settingsImpExData.technicalAndInteractionData) && Intrinsics3.m34262b(this.onboardingFirstShown, settingsImpExData.onboardingFirstShown) && Intrinsics3.m34262b(this.onboardingSecondShown, settingsImpExData.onboardingSecondShown) && Intrinsics3.m34262b(this.protectionHasBeenStartedOnce, settingsImpExData.protectionHasBeenStartedOnce) && Intrinsics3.m34262b(this.userEmail, settingsImpExData.userEmail) && Intrinsics3.m34262b(this.autoStart, settingsImpExData.autoStart) && Intrinsics3.m34262b(this.highContrastTheme, settingsImpExData.highContrastTheme) && this.theme == settingsImpExData.theme && Intrinsics3.m34262b(this.watchdogPeriod, settingsImpExData.watchdogPeriod) && Intrinsics3.m34262b(this.watchdogEnabled, settingsImpExData.watchdogEnabled) && Intrinsics3.m34262b(this.languageCode, settingsImpExData.languageCode) && this.autoUpdatePeriod == settingsImpExData.autoUpdatePeriod && this.updateChannel == settingsImpExData.updateChannel && Intrinsics3.m34262b(this.autoUpdateEnabled, settingsImpExData.autoUpdateEnabled) && Intrinsics3.m34262b(this.updateNotificationShowsCount, settingsImpExData.updateNotificationShowsCount) && Intrinsics3.m34262b(this.updateOnlyViaWiFi, settingsImpExData.updateOnlyViaWiFi) && Intrinsics3.m34262b(this.useSimplifiedUiMode, settingsImpExData.useSimplifiedUiMode) && this.pauseProtectionDuration == settingsImpExData.pauseProtectionDuration;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getAutomaticCrashReporting() {
        return this.automaticCrashReporting;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getHighContrastTheme() {
        return this.highContrastTheme;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    public int hashCode() {
        LogLevel logLevel = this.logLevel;
        int iHashCode = (logLevel == null ? 0 : logLevel.hashCode()) * 31;
        Boolean bool = this.privacyPolicy;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.automaticCrashReporting;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.technicalAndInteractionData;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.onboardingFirstShown;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.onboardingSecondShown;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.protectionHasBeenStartedOnce;
        int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str = this.userEmail;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool7 = this.autoStart;
        int iHashCode9 = (iHashCode8 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.highContrastTheme;
        int iHashCode10 = (iHashCode9 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Theme theme = this.theme;
        int iHashCode11 = (iHashCode10 + (theme == null ? 0 : theme.hashCode())) * 31;
        Integer num = this.watchdogPeriod;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool9 = this.watchdogEnabled;
        int iHashCode13 = (iHashCode12 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str2 = this.languageCode;
        int iHashCode14 = (iHashCode13 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AutoUpdatePeriod autoUpdatePeriod = this.autoUpdatePeriod;
        int iHashCode15 = (iHashCode14 + (autoUpdatePeriod == null ? 0 : autoUpdatePeriod.hashCode())) * 31;
        UpdateChannel updateChannel = this.updateChannel;
        int iHashCode16 = (iHashCode15 + (updateChannel == null ? 0 : updateChannel.hashCode())) * 31;
        Boolean bool10 = this.autoUpdateEnabled;
        int iHashCode17 = (iHashCode16 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Integer num2 = this.updateNotificationShowsCount;
        int iHashCode18 = (iHashCode17 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool11 = this.updateOnlyViaWiFi;
        int iHashCode19 = (iHashCode18 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.useSimplifiedUiMode;
        int iHashCode20 = (iHashCode19 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        PauseDuration pauseDuration = this.pauseProtectionDuration;
        return iHashCode20 + (pauseDuration != null ? pauseDuration.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final LogLevel getLogLevel() {
        return this.logLevel;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Boolean getOnboardingFirstShown() {
        return this.onboardingFirstShown;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Boolean getOnboardingSecondShown() {
        return this.onboardingSecondShown;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PauseDuration getPauseProtectionDuration() {
        return this.pauseProtectionDuration;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Boolean getPrivacyPolicy() {
        return this.privacyPolicy;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Boolean getProtectionHasBeenStartedOnce() {
        return this.protectionHasBeenStartedOnce;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Boolean getTechnicalAndInteractionData() {
        return this.technicalAndInteractionData;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Theme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final UpdateChannel getUpdateChannel() {
        return this.updateChannel;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Integer getUpdateNotificationShowsCount() {
        return this.updateNotificationShowsCount;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Boolean getUpdateOnlyViaWiFi() {
        return this.updateOnlyViaWiFi;
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14007o(DataKey.PrivacyPolicy.getIdentifier(), this.privacyPolicy);
        view.mo14007o(DataKey.AutomaticCrashReporting.getIdentifier(), this.automaticCrashReporting);
        view.mo14007o(DataKey.TechnicalAndInteractionData.getIdentifier(), this.technicalAndInteractionData);
        view.mo14007o(DataKey.OnboardingFirstShown.getIdentifier(), this.onboardingFirstShown);
        view.mo14007o(DataKey.OnboardingSecondShown.getIdentifier(), this.onboardingSecondShown);
        view.mo14007o(DataKey.ProtectionHasBeenStartedOnce.getIdentifier(), this.protectionHasBeenStartedOnce);
        view.mo13997e(DataKey.UserEmail.getIdentifier(), this.userEmail);
        view.mo14007o(DataKey.AutoStart.getIdentifier(), this.autoStart);
        view.mo14007o(DataKey.HighContrastTheme.getIdentifier(), this.highContrastTheme);
        view.mo14002j(DataKey.WatchdogPeriod.getIdentifier(), this.watchdogPeriod);
        view.mo14007o(DataKey.WatchdogEnabled.getIdentifier(), this.watchdogEnabled);
        view.mo13997e(DataKey.LanguageCode.getIdentifier(), this.languageCode);
        view.mo14007o(DataKey.AutoUpdateEnabled.getIdentifier(), this.autoUpdateEnabled);
        view.mo14002j(DataKey.UpdateNotificationShowsCount.getIdentifier(), this.updateNotificationShowsCount);
        view.mo14007o(DataKey.UpdateOnlyViaWiFi.getIdentifier(), this.updateOnlyViaWiFi);
        view.mo14007o(DataKey.UseSimplifiedUiMode.getIdentifier(), this.useSimplifiedUiMode);
        Theme theme = this.theme;
        if (theme != null) {
            view.mo13997e(DataKey.Theme.getIdentifier(), theme.name());
        }
        UpdateChannel updateChannel = this.updateChannel;
        if (updateChannel != null) {
            view.mo13997e(DataKey.UpdateChannel.getIdentifier(), updateChannel.name());
        }
        AutoUpdatePeriod autoUpdatePeriod = this.autoUpdatePeriod;
        if (autoUpdatePeriod != null) {
            view.mo13997e(DataKey.AutoUpdatePeriod.getIdentifier(), autoUpdatePeriod.name());
        }
        LogLevel logLevel = this.logLevel;
        if (logLevel != null) {
            view.mo13997e(DataKey.LogLevel.getIdentifier(), logLevel.name());
        }
        PauseDuration pauseDuration = this.pauseProtectionDuration;
        if (pauseDuration != null) {
            view.mo13997e(DataKey.PauseProtectionDuration.getIdentifier(), pauseDuration.name());
        }
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Boolean getUseSimplifiedUiMode() {
        return this.useSimplifiedUiMode;
    }

    public String toString() {
        return "SettingsImpExData(logLevel=" + this.logLevel + ", privacyPolicy=" + this.privacyPolicy + ", automaticCrashReporting=" + this.automaticCrashReporting + ", technicalAndInteractionData=" + this.technicalAndInteractionData + ", onboardingFirstShown=" + this.onboardingFirstShown + ", onboardingSecondShown=" + this.onboardingSecondShown + ", protectionHasBeenStartedOnce=" + this.protectionHasBeenStartedOnce + ", userEmail=" + this.userEmail + ", autoStart=" + this.autoStart + ", highContrastTheme=" + this.highContrastTheme + ", theme=" + this.theme + ", watchdogPeriod=" + this.watchdogPeriod + ", watchdogEnabled=" + this.watchdogEnabled + ", languageCode=" + this.languageCode + ", autoUpdatePeriod=" + this.autoUpdatePeriod + ", updateChannel=" + this.updateChannel + ", autoUpdateEnabled=" + this.autoUpdateEnabled + ", updateNotificationShowsCount=" + this.updateNotificationShowsCount + ", updateOnlyViaWiFi=" + this.updateOnlyViaWiFi + ", useSimplifiedUiMode=" + this.useSimplifiedUiMode + ", pauseProtectionDuration=" + this.pauseProtectionDuration + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final Boolean getWatchdogEnabled() {
        return this.watchdogEnabled;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Integer getWatchdogPeriod() {
        return this.watchdogPeriod;
    }
}
