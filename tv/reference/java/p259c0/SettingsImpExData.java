package p259c0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.Theme;
import com.adguard.android.storage.UpdateChannel;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: SettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b.\b\u0086\b\u0018\u0000 Y2\u00020\u0001:\u0001&BÙ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u008c\u0002\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b;\u00104\u001a\u0004\b7\u00106R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b5\u00104\u001a\u0004\b9\u00106R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b<\u00106R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010=\u001a\u0004\b>\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b?\u00104\u001a\u0004\b@\u00106R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u00106R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b?\u0010ER\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bJ\u00104\u001a\u0004\bK\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bL\u0010)R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010M\u001a\u0004\b0\u0010NR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bH\u0010O\u001a\u0004\bA\u0010PR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bQ\u00104\u001a\u0004\bR\u00106R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bS\u0010G\u001a\u0004\bC\u0010IR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bT\u00104\u001a\u0004\bF\u00106R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bU\u00104\u001a\u0004\bJ\u00106R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\b;\u0010X¨\u0006Z"}, m19802d2 = {"Lc0/a;", "La3/b;", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "", "privacyPolicy", "automaticCrashReporting", "technicalAndInteractionData", "onboardingFirstShown", "onboardingSecondShown", "protectionHasBeenStartedOnce", "", "userEmail", "autoStart", "highContrastTheme", "Lcom/adguard/android/storage/Theme;", "theme", "", "watchdogPeriod", "watchdogEnabled", "languageCode", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "autoUpdatePeriod", "Lcom/adguard/android/storage/UpdateChannel;", "updateChannel", "autoUpdateEnabled", "updateNotificationShowsCount", "updateOnlyViaWiFi", "useSimplifiedUiMode", "Lcom/adguard/android/management/protection/PauseDuration;", "pauseProtectionDuration", "<init>", "(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Lcom/adguard/android/storage/LogLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/storage/Theme;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Lcom/adguard/android/storage/AutoUpdatePeriod;Lcom/adguard/android/storage/UpdateChannel;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/adguard/android/management/protection/PauseDuration;)Lc0/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Lcom/adguard/android/storage/LogLevel;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/LogLevel;", "Ljava/lang/Boolean;", "m", "()Ljava/lang/Boolean;", "j", "f", "k", "o", "l", "n", "Ljava/lang/String;", "u", "p", "c", "q", "g", "r", "Lcom/adguard/android/storage/Theme;", "()Lcom/adguard/android/storage/Theme;", "s", "Ljava/lang/Integer;", "w", "()Ljava/lang/Integer;", "t", "v", "h", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "()Lcom/adguard/android/storage/AutoUpdatePeriod;", "Lcom/adguard/android/storage/UpdateChannel;", "()Lcom/adguard/android/storage/UpdateChannel;", "x", DateTokenConverter.CONVERTER_KEY, "y", "z", "A", "B", "Lcom/adguard/android/management/protection/PauseDuration;", "()Lcom/adguard/android/management/protection/PauseDuration;", "C", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: c0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lc0/a$a;", "La3/a;", "Lc0/a;", "<init>", "()V", "c", "()Lc0/a;", "Lf3/a;", "view", "b", "(Lf3/a;)Lc0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<SettingsImpExData> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SettingsImpExData mo7a(DeserializedJsonView view) {
            LogLevel logLevel;
            Theme theme;
            AutoUpdatePeriod autoUpdatePeriod;
            UpdateChannel updateChannel;
            UpdateChannel updateChannel2;
            AutoUpdatePeriod autoUpdatePeriod2;
            Theme theme2;
            LogLevel logLevel2;
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o(DataKey.LogLevel.getIdentifier());
            PauseDuration pauseDuration = null;
            if (strMo10221o != null) {
                LogLevel[] logLevelArrValues = LogLevel.values();
                int length = logLevelArrValues.length;
                int i9 = 0;
                while (true) {
                    if (i9 >= length) {
                        logLevel2 = null;
                        break;
                    }
                    logLevel2 = logLevelArrValues[i9];
                    if (Intrinsics.m19854a(logLevel2.name(), strMo10221o)) {
                        break;
                    }
                    i9++;
                }
                logLevel = logLevel2;
            } else {
                logLevel = null;
            }
            Boolean boolMo10213g = view.mo10213g(DataKey.PrivacyPolicy.getIdentifier());
            Boolean boolMo10213g2 = view.mo10213g(DataKey.AutomaticCrashReporting.getIdentifier());
            Boolean boolMo10213g3 = view.mo10213g(DataKey.TechnicalAndInteractionData.getIdentifier());
            Boolean boolMo10213g4 = view.mo10213g(DataKey.OnboardingFirstShown.getIdentifier());
            Boolean boolMo10213g5 = view.mo10213g(DataKey.OnboardingSecondShown.getIdentifier());
            Boolean boolMo10213g6 = view.mo10213g(DataKey.ProtectionHasBeenStartedOnce.getIdentifier());
            String strMo10221o2 = view.mo10221o(DataKey.UserEmail.getIdentifier());
            Boolean boolMo10213g7 = view.mo10213g(DataKey.AutoStart.getIdentifier());
            Boolean boolMo10213g8 = view.mo10213g(DataKey.HighContrastTheme.getIdentifier());
            String strMo10221o3 = view.mo10221o(DataKey.Theme.getIdentifier());
            if (strMo10221o3 != null) {
                Theme[] themeArrValues = Theme.values();
                int length2 = themeArrValues.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        theme2 = null;
                        break;
                    }
                    theme2 = themeArrValues[i10];
                    if (Intrinsics.m19854a(theme2.name(), strMo10221o3)) {
                        break;
                    }
                    i10++;
                }
                theme = theme2;
            } else {
                theme = null;
            }
            Integer numMo10208b = view.mo10208b(DataKey.WatchdogPeriod.getIdentifier());
            Boolean boolMo10213g9 = view.mo10213g(DataKey.WatchdogEnabled.getIdentifier());
            String strMo10221o4 = view.mo10221o(DataKey.LanguageCode.getIdentifier());
            String strMo10221o5 = view.mo10221o(DataKey.AutoUpdatePeriod.getIdentifier());
            if (strMo10221o5 != null) {
                AutoUpdatePeriod[] autoUpdatePeriodArrValues = AutoUpdatePeriod.values();
                int length3 = autoUpdatePeriodArrValues.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length3) {
                        autoUpdatePeriod2 = null;
                        break;
                    }
                    autoUpdatePeriod2 = autoUpdatePeriodArrValues[i11];
                    if (Intrinsics.m19854a(autoUpdatePeriod2.name(), strMo10221o5)) {
                        break;
                    }
                    i11++;
                }
                autoUpdatePeriod = autoUpdatePeriod2;
            } else {
                autoUpdatePeriod = null;
            }
            String strMo10221o6 = view.mo10221o(DataKey.UpdateChannel.getIdentifier());
            if (strMo10221o6 != null) {
                UpdateChannel[] updateChannelArrValues = UpdateChannel.values();
                int length4 = updateChannelArrValues.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length4) {
                        updateChannel2 = null;
                        break;
                    }
                    updateChannel2 = updateChannelArrValues[i12];
                    if (Intrinsics.m19854a(updateChannel2.name(), strMo10221o6)) {
                        break;
                    }
                    i12++;
                }
                updateChannel = updateChannel2;
            } else {
                updateChannel = null;
            }
            Boolean boolMo10213g10 = view.mo10213g(DataKey.AutoUpdateEnabled.getIdentifier());
            Integer numMo10208b2 = view.mo10208b(DataKey.UpdateNotificationShowsCount.getIdentifier());
            Boolean boolMo10213g11 = view.mo10213g(DataKey.UpdateOnlyViaWiFi.getIdentifier());
            Boolean boolMo10213g12 = view.mo10213g(DataKey.UseSimplifiedUiMode.getIdentifier());
            String strMo10221o7 = view.mo10221o(DataKey.PauseProtectionDuration.getIdentifier());
            if (strMo10221o7 != null) {
                for (PauseDuration pauseDuration2 : PauseDuration.values()) {
                    if (Intrinsics.m19854a(pauseDuration2.name(), strMo10221o7)) {
                        pauseDuration = pauseDuration2;
                        break;
                    }
                }
            }
            return new SettingsImpExData(logLevel, boolMo10213g, boolMo10213g2, boolMo10213g3, boolMo10213g4, boolMo10213g5, boolMo10213g6, strMo10221o2, boolMo10213g7, boolMo10213g8, theme, numMo10208b, boolMo10213g9, strMo10221o4, autoUpdatePeriod, updateChannel, boolMo10213g10, numMo10208b2, boolMo10213g11, boolMo10213g12, pauseDuration);
        }

        /* JADX INFO: renamed from: c */
        public final SettingsImpExData m10126c() {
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
    public final SettingsImpExData m10103a(LogLevel logLevel, Boolean privacyPolicy, Boolean automaticCrashReporting, Boolean technicalAndInteractionData, Boolean onboardingFirstShown, Boolean onboardingSecondShown, Boolean protectionHasBeenStartedOnce, String userEmail, Boolean autoStart, Boolean highContrastTheme, Theme theme, Integer watchdogPeriod, Boolean watchdogEnabled, String languageCode, AutoUpdatePeriod autoUpdatePeriod, UpdateChannel updateChannel, Boolean autoUpdateEnabled, Integer updateNotificationShowsCount, Boolean updateOnlyViaWiFi, Boolean useSimplifiedUiMode, PauseDuration pauseProtectionDuration) {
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
        return this.logLevel == settingsImpExData.logLevel && Intrinsics.m19854a(this.privacyPolicy, settingsImpExData.privacyPolicy) && Intrinsics.m19854a(this.automaticCrashReporting, settingsImpExData.automaticCrashReporting) && Intrinsics.m19854a(this.technicalAndInteractionData, settingsImpExData.technicalAndInteractionData) && Intrinsics.m19854a(this.onboardingFirstShown, settingsImpExData.onboardingFirstShown) && Intrinsics.m19854a(this.onboardingSecondShown, settingsImpExData.onboardingSecondShown) && Intrinsics.m19854a(this.protectionHasBeenStartedOnce, settingsImpExData.protectionHasBeenStartedOnce) && Intrinsics.m19854a(this.userEmail, settingsImpExData.userEmail) && Intrinsics.m19854a(this.autoStart, settingsImpExData.autoStart) && Intrinsics.m19854a(this.highContrastTheme, settingsImpExData.highContrastTheme) && this.theme == settingsImpExData.theme && Intrinsics.m19854a(this.watchdogPeriod, settingsImpExData.watchdogPeriod) && Intrinsics.m19854a(this.watchdogEnabled, settingsImpExData.watchdogEnabled) && Intrinsics.m19854a(this.languageCode, settingsImpExData.languageCode) && this.autoUpdatePeriod == settingsImpExData.autoUpdatePeriod && this.updateChannel == settingsImpExData.updateChannel && Intrinsics.m19854a(this.autoUpdateEnabled, settingsImpExData.autoUpdateEnabled) && Intrinsics.m19854a(this.updateNotificationShowsCount, settingsImpExData.updateNotificationShowsCount) && Intrinsics.m19854a(this.updateOnlyViaWiFi, settingsImpExData.updateOnlyViaWiFi) && Intrinsics.m19854a(this.useSimplifiedUiMode, settingsImpExData.useSimplifiedUiMode) && this.pauseProtectionDuration == settingsImpExData.pauseProtectionDuration;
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

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10246l(DataKey.PrivacyPolicy.getIdentifier(), this.privacyPolicy);
        view.mo10246l(DataKey.AutomaticCrashReporting.getIdentifier(), this.automaticCrashReporting);
        view.mo10246l(DataKey.TechnicalAndInteractionData.getIdentifier(), this.technicalAndInteractionData);
        view.mo10246l(DataKey.OnboardingFirstShown.getIdentifier(), this.onboardingFirstShown);
        view.mo10246l(DataKey.OnboardingSecondShown.getIdentifier(), this.onboardingSecondShown);
        view.mo10246l(DataKey.ProtectionHasBeenStartedOnce.getIdentifier(), this.protectionHasBeenStartedOnce);
        view.mo10236b(DataKey.UserEmail.getIdentifier(), this.userEmail);
        view.mo10246l(DataKey.AutoStart.getIdentifier(), this.autoStart);
        view.mo10246l(DataKey.HighContrastTheme.getIdentifier(), this.highContrastTheme);
        view.mo10241g(DataKey.WatchdogPeriod.getIdentifier(), this.watchdogPeriod);
        view.mo10246l(DataKey.WatchdogEnabled.getIdentifier(), this.watchdogEnabled);
        view.mo10236b(DataKey.LanguageCode.getIdentifier(), this.languageCode);
        view.mo10246l(DataKey.AutoUpdateEnabled.getIdentifier(), this.autoUpdateEnabled);
        view.mo10241g(DataKey.UpdateNotificationShowsCount.getIdentifier(), this.updateNotificationShowsCount);
        view.mo10246l(DataKey.UpdateOnlyViaWiFi.getIdentifier(), this.updateOnlyViaWiFi);
        view.mo10246l(DataKey.UseSimplifiedUiMode.getIdentifier(), this.useSimplifiedUiMode);
        Theme theme = this.theme;
        if (theme != null) {
            view.mo10236b(DataKey.Theme.getIdentifier(), theme.name());
        }
        UpdateChannel updateChannel = this.updateChannel;
        if (updateChannel != null) {
            view.mo10236b(DataKey.UpdateChannel.getIdentifier(), updateChannel.name());
        }
        AutoUpdatePeriod autoUpdatePeriod = this.autoUpdatePeriod;
        if (autoUpdatePeriod != null) {
            view.mo10236b(DataKey.AutoUpdatePeriod.getIdentifier(), autoUpdatePeriod.name());
        }
        LogLevel logLevel = this.logLevel;
        if (logLevel != null) {
            view.mo10236b(DataKey.LogLevel.getIdentifier(), logLevel.name());
        }
        PauseDuration pauseDuration = this.pauseProtectionDuration;
        if (pauseDuration != null) {
            view.mo10236b(DataKey.PauseProtectionDuration.getIdentifier(), pauseDuration.name());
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
