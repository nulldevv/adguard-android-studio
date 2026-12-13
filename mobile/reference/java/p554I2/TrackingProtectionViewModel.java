package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.filtering.StealthModeLevel;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.b0, reason: use source file name */
/* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001JB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0010J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0010J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0010J\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u0010J\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u0010J\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b \u0010\u0010J\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b!\u0010\u0010J\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u0010J\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b#\u0010\u0010J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b'\u0010\u0010J\u0017\u0010(\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010$¢\u0006\u0004\b(\u0010&J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b)\u0010\u0010J\u0017\u0010*\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010$¢\u0006\u0004\b*\u0010&J\u0015\u0010+\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b+\u0010\u0010J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b,\u0010\u0010J\u001d\u00100\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u000e¢\u0006\u0004\b2\u00103J)\u00106\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e04H\u0002¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b8\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R#\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0=8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010ER\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010H¨\u0006K"}, m34209d2 = {"LI2/b0;", "LM5/a;", "LK0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LK0/a;Lcom/adguard/android/management/filtering/a;LJ3/t;Lm3/N;)V", "", "stealthModeEnabled", "Le7/E;", "A", "(Z)V", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "stealthModeLevel", "B", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)V", "value", "t", "z", "y", "", "C", "(I)V", "x", "q", "o", "p", "k", "j", IntegerTokenConverter.CONVERTER_KEY, "s", "", "m", "(Ljava/lang/String;)V", "u", "n", "r", "l", "w", "v", "Lp1/d;", "filterWithMeta", "state", "D", "(Lp1/d;Z)V", "g", "()V", "Lkotlin/Function0;", "block", "e", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Lt7/a;)V", "h", "b", "LK0/a;", "c", "Lcom/adguard/android/management/filtering/a;", "Lg5/l;", "LC5/b;", "LI2/b0$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "f", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.b0$a */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b,\u0018\u00002\u00020\u0001Bã\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010&\u001a\u0004\b0\u0010(R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010(R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b4\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010&\u001a\u0004\b:\u0010(R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b;\u00106\u001a\u0004\b<\u00108R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010&\u001a\u0004\b;\u0010(R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b=\u0010(R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b1\u0010(R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010&\u001a\u0004\b/\u0010(R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010&\u001a\u0004\b+\u0010(R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010&\u001a\u0004\b?\u0010(R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b5\u0010BR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010&\u001a\u0004\b@\u0010(R\u0017\u0010\u0017\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bD\u0010A\u001a\u0004\b9\u0010BR\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010&\u001a\u0004\b>\u0010(R\u0017\u0010\u0019\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\b3\u0010BR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\bF\u0010(R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010&\u001a\u0004\bD\u0010(R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b4\u0010G\u001a\u0004\b%\u0010HR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b2\u0010G\u001a\u0004\b)\u0010HR\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\b7\u0010I\u001a\u0004\bC\u0010JR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b*\u0010K\u001a\u0004\bE\u0010L¨\u0006M"}, m34209d2 = {"LI2/b0$a;", "", "", "fullFunctionalityAvailable", "trackingProtectionEnabled", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "selectedStealthModeLevel", "hideSearchQuery", "sendDoNotTrackSignals", "selfDestructingThirdPartyCookie", "", "thirdPartyCookieValue", "selfDestructingFirstPartyCookie", "firstPartyCookieValue", "disableCacheForThirdPartyRequests", "disableThirdPartyRequestsAuthorization", "blockWebRtc", "blockPushApi", "blockLocation", "hideRefererFromThirdParties", "", "customReferer", "hideUserAgent", "customUserAgent", "hideIpAddress", "customIpAddress", "removeXClientDataHeader", "protectFromDpi", "Lp1/d;", "adGuardTrackingFilterWithMeta", "adGuardUrlTrackingFilterWithMeta", "", "otherPrivacyFilters", "LX4/a;", "radioButtonColorStrategy", "<init>", "(ZZLcom/adguard/android/management/filtering/StealthModeLevel;ZZZIZIZZZZZZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ZZLp1/d;Lp1/d;Ljava/util/List;LX4/a;)V", "a", "Z", "l", "()Z", "b", "z", "c", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "u", "()Lcom/adguard/android/management/filtering/StealthModeLevel;", DateTokenConverter.CONVERTER_KEY, "o", "e", "x", "f", "w", "g", "I", "y", "()I", "h", "v", IntegerTokenConverter.CONVERTER_KEY, "k", "j", "m", "n", "p", "Ljava/lang/String;", "()Ljava/lang/String;", "q", "r", "s", "t", "Lp1/d;", "()Lp1/d;", "Ljava/util/List;", "()Ljava/util/List;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean trackingProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final StealthModeLevel selectedStealthModeLevel;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean hideSearchQuery;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean sendDoNotTrackSignals;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean selfDestructingThirdPartyCookie;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int thirdPartyCookieValue;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean selfDestructingFirstPartyCookie;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int firstPartyCookieValue;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean disableCacheForThirdPartyRequests;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean disableThirdPartyRequestsAuthorization;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean blockWebRtc;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final boolean blockPushApi;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final boolean blockLocation;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final boolean hideRefererFromThirdParties;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final String customReferer;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final boolean hideUserAgent;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final String customUserAgent;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public final boolean hideIpAddress;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        public final String customIpAddress;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        public final boolean removeXClientDataHeader;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        public final boolean protectFromDpi;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        public final FilterWithMeta adGuardTrackingFilterWithMeta;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        public final FilterWithMeta adGuardUrlTrackingFilterWithMeta;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        public final List<FilterWithMeta> otherPrivacyFilters;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        public final ColorStrategy radioButtonColorStrategy;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z9, boolean z10, StealthModeLevel selectedStealthModeLevel, boolean z11, boolean z12, boolean z13, int i10, boolean z14, int i11, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, String customReferer, boolean z21, String customUserAgent, boolean z22, String customIpAddress, boolean z23, boolean z24, FilterWithMeta filterWithMeta, FilterWithMeta filterWithMeta2, List<? extends FilterWithMeta> list, ColorStrategy radioButtonColorStrategy) {
            Intrinsics3.m34267g(selectedStealthModeLevel, "selectedStealthModeLevel");
            Intrinsics3.m34267g(customReferer, "customReferer");
            Intrinsics3.m34267g(customUserAgent, "customUserAgent");
            Intrinsics3.m34267g(customIpAddress, "customIpAddress");
            Intrinsics3.m34267g(radioButtonColorStrategy, "radioButtonColorStrategy");
            this.fullFunctionalityAvailable = z9;
            this.trackingProtectionEnabled = z10;
            this.selectedStealthModeLevel = selectedStealthModeLevel;
            this.hideSearchQuery = z11;
            this.sendDoNotTrackSignals = z12;
            this.selfDestructingThirdPartyCookie = z13;
            this.thirdPartyCookieValue = i10;
            this.selfDestructingFirstPartyCookie = z14;
            this.firstPartyCookieValue = i11;
            this.disableCacheForThirdPartyRequests = z15;
            this.disableThirdPartyRequestsAuthorization = z16;
            this.blockWebRtc = z17;
            this.blockPushApi = z18;
            this.blockLocation = z19;
            this.hideRefererFromThirdParties = z20;
            this.customReferer = customReferer;
            this.hideUserAgent = z21;
            this.customUserAgent = customUserAgent;
            this.hideIpAddress = z22;
            this.customIpAddress = customIpAddress;
            this.removeXClientDataHeader = z23;
            this.protectFromDpi = z24;
            this.adGuardTrackingFilterWithMeta = filterWithMeta;
            this.adGuardUrlTrackingFilterWithMeta = filterWithMeta2;
            this.otherPrivacyFilters = list;
            this.radioButtonColorStrategy = radioButtonColorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final FilterWithMeta getAdGuardTrackingFilterWithMeta() {
            return this.adGuardTrackingFilterWithMeta;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final FilterWithMeta getAdGuardUrlTrackingFilterWithMeta() {
            return this.adGuardUrlTrackingFilterWithMeta;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBlockLocation() {
            return this.blockLocation;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getBlockPushApi() {
            return this.blockPushApi;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getBlockWebRtc() {
            return this.blockWebRtc;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getCustomIpAddress() {
            return this.customIpAddress;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getCustomReferer() {
            return this.customReferer;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getCustomUserAgent() {
            return this.customUserAgent;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getDisableCacheForThirdPartyRequests() {
            return this.disableCacheForThirdPartyRequests;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getDisableThirdPartyRequestsAuthorization() {
            return this.disableThirdPartyRequestsAuthorization;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getFirstPartyCookieValue() {
            return this.firstPartyCookieValue;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getHideIpAddress() {
            return this.hideIpAddress;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getHideRefererFromThirdParties() {
            return this.hideRefererFromThirdParties;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getHideSearchQuery() {
            return this.hideSearchQuery;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getHideUserAgent() {
            return this.hideUserAgent;
        }

        /* JADX INFO: renamed from: q */
        public final List<FilterWithMeta> m5525q() {
            return this.otherPrivacyFilters;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getProtectFromDpi() {
            return this.protectFromDpi;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final ColorStrategy getRadioButtonColorStrategy() {
            return this.radioButtonColorStrategy;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final boolean getRemoveXClientDataHeader() {
            return this.removeXClientDataHeader;
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final StealthModeLevel getSelectedStealthModeLevel() {
            return this.selectedStealthModeLevel;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final boolean getSelfDestructingFirstPartyCookie() {
            return this.selfDestructingFirstPartyCookie;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final boolean getSelfDestructingThirdPartyCookie() {
            return this.selfDestructingThirdPartyCookie;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final boolean getSendDoNotTrackSignals() {
            return this.sendDoNotTrackSignals;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final int getThirdPartyCookieValue() {
            return this.thirdPartyCookieValue;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final boolean getTrackingProtectionEnabled() {
            return this.trackingProtectionEnabled;
        }
    }

    /* JADX INFO: renamed from: I2.b0$b */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f4447e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionViewModel f4448i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StealthModeLevel f4449j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a, TrackingProtectionViewModel trackingProtectionViewModel, StealthModeLevel stealthModeLevel) {
            super(0);
            this.f4447e = interfaceC10177a;
            this.f4448i = trackingProtectionViewModel;
            this.f4449j = stealthModeLevel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f4447e.invoke();
            this.f4448i.m5490h(this.f4449j);
        }
    }

    /* JADX INFO: renamed from: I2.b0$c */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.m5490h(null);
        }
    }

    /* JADX INFO: renamed from: I2.b0$d */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4452i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f4452i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16466B7(this.f4452i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$e */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4454i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f4454i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16509W5(this.f4454i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$f */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4456i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f4456i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16497Q3(this.f4456i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$g */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4458i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f4458i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics3.m34262b(TrackingProtectionViewModel.this.filteringManager.mo16580t2(), this.f4458i)) {
                return;
            }
            TrackingProtectionViewModel.this.filteringManager.mo16592x5(this.f4458i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$h */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4460i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f4460i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics3.m34262b(TrackingProtectionViewModel.this.filteringManager.mo16553k0(), this.f4460i)) {
                return;
            }
            TrackingProtectionViewModel.this.filteringManager.mo16516a3(this.f4460i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$i */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4462i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f4462i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (Intrinsics3.m34262b(TrackingProtectionViewModel.this.filteringManager.mo16581t3(), this.f4462i)) {
                return;
            }
            TrackingProtectionViewModel.this.filteringManager.mo16521b4(this.f4462i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$j */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4464i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z9) {
            super(0);
            this.f4464i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16556l6(this.f4464i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$k */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4466i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z9) {
            super(0);
            this.f4466i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16576s5(this.f4466i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$l */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f4468i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i10) {
            super(0);
            this.f4468i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TrackingProtectionViewModel.this.filteringManager.mo16510X0() == this.f4468i) {
                return;
            }
            TrackingProtectionViewModel.this.filteringManager.mo16522b7(Integer.valueOf(this.f4468i));
        }
    }

    /* JADX INFO: renamed from: I2.b0$m */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4470i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z9) {
            super(0);
            this.f4470i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16589w9(this.f4470i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$n */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4472i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z9) {
            super(0);
            this.f4472i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16551j7(this.f4472i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$o */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4474i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z9) {
            super(0);
            this.f4474i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16573r4(this.f4474i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$p */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4476i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(boolean z9) {
            super(0);
            this.f4476i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16523ba(this.f4476i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$q */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4478i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(boolean z9) {
            super(0);
            this.f4478i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16529c9(this.f4478i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$r */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4480i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(boolean z9) {
            super(0);
            this.f4480i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16491N8(this.f4480i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$s */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4482i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(boolean z9) {
            super(0);
            this.f4482i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16474E6(this.f4482i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$t */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4484i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(boolean z9) {
            super(0);
            this.f4484i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16462A4(this.f4484i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$u */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4486i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(boolean z9) {
            super(0);
            this.f4486i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16557l9(this.f4486i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$v */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4488i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(boolean z9) {
            super(0);
            this.f4488i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16585ub(this.f4488i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$w */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StealthModeLevel f4490i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(StealthModeLevel stealthModeLevel) {
            super(0);
            this.f4490i = stealthModeLevel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16561m6(this.f4490i);
        }
    }

    /* JADX INFO: renamed from: I2.b0$x */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f4492i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(int i10) {
            super(0);
            this.f4492i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (TrackingProtectionViewModel.this.filteringManager.mo16481H() == this.f4492i) {
                return;
            }
            TrackingProtectionViewModel.this.filteringManager.mo16527c5(Integer.valueOf(this.f4492i));
        }
    }

    /* JADX INFO: renamed from: I2.b0$y */
    /* JADX INFO: compiled from: TrackingProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f4494i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f4495j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(FilterWithMeta filterWithMeta, boolean z9) {
            super(0);
            this.f4494i = filterWithMeta;
            this.f4495j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionViewModel.this.filteringManager.mo16513Y9(this.f4494i, this.f4495j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingProtectionViewModel(PlusManager plusManager, FilteringManager filteringManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.filteringManager = filteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("tracking-protection-vm");
    }

    /* JADX INFO: renamed from: A */
    public final void m5483A(boolean stealthModeEnabled) {
        a aVarM1363a = this.configurationHolder.m1363a();
        m5487e(aVarM1363a != null ? aVarM1363a.getSelectedStealthModeLevel() : null, new v(stealthModeEnabled));
    }

    /* JADX INFO: renamed from: B */
    public final void m5484B(StealthModeLevel stealthModeLevel) {
        Intrinsics3.m34267g(stealthModeLevel, "stealthModeLevel");
        m5487e(stealthModeLevel, new w(stealthModeLevel));
    }

    /* JADX INFO: renamed from: C */
    public final void m5485C(int value) {
        m5487e(StealthModeLevel.Custom, new x(value));
    }

    /* JADX INFO: renamed from: D */
    public final void m5486D(FilterWithMeta filterWithMeta, boolean state) {
        Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
        m5487e(StealthModeLevel.Custom, new y(filterWithMeta, state));
    }

    /* JADX INFO: renamed from: e */
    public final void m5487e(StealthModeLevel stealthModeLevel, InterfaceC10177a<Unit> block) {
        this.singleThread.mo34931d(new b(block, this, stealthModeLevel));
    }

    /* JADX INFO: renamed from: f */
    public final RealTimeLiveData<OptionalHolder<a>> m5488f() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: g */
    public final void m5489g() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: h */
    public final void m5490h(StealthModeLevel stealthModeLevel) {
        char c10;
        ArrayList arrayList = null;
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, PlusManager.a.C10938a.f5926a, null, 2, null));
        boolean zMo16485I2 = this.filteringManager.mo16485I2();
        boolean zMo16536g1 = this.filteringManager.mo16536g1();
        StealthModeLevel stealthModeLevelMo16487J5 = stealthModeLevel == null ? this.filteringManager.mo16487J5() : stealthModeLevel;
        boolean zMo16563o = this.filteringManager.mo16563o();
        boolean zMo16482H1 = this.filteringManager.mo16482H1();
        boolean zMo16467C = this.filteringManager.mo16467C();
        int iMo16481H = this.filteringManager.mo16481H();
        boolean zMo16492O0 = this.filteringManager.mo16492O0();
        int iMo16510X0 = this.filteringManager.mo16510X0();
        boolean zMo16478G3 = this.filteringManager.mo16478G3();
        boolean zMo16543i0 = this.filteringManager.mo16543i0();
        boolean zMo16460A = this.filteringManager.mo16460A();
        boolean zMo16560m2 = this.filteringManager.mo16560m2();
        boolean zMo16593y1 = this.filteringManager.mo16593y1();
        boolean zMo16461A3 = this.filteringManager.mo16461A3();
        String strMo16553k0 = this.filteringManager.mo16553k0();
        boolean zMo16507V2 = this.filteringManager.mo16507V2();
        String strMo16581t3 = this.filteringManager.mo16581t3();
        boolean zMo16540h = this.filteringManager.mo16540h();
        String strMo16580t2 = this.filteringManager.mo16580t2();
        boolean zMo16464B2 = this.filteringManager.mo16464B2();
        int i10 = 3;
        FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(3);
        char c11 = 17;
        FilterWithMeta filterWithMetaMo16488L4 = this.filteringManager.mo16488L3(17);
        List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(FilterGroup.Privacy);
        if (!zM7806a) {
            listMo16512X5 = null;
        }
        if (listMo16512X5 != null) {
            arrayList = new ArrayList();
            for (Object obj : listMo16512X5) {
                FilterWithMeta filterWithMeta = (FilterWithMeta) obj;
                if (!filterWithMeta.getMeta().getEnabled()) {
                    c10 = c11;
                } else if (filterWithMeta.m37226b() != i10) {
                    c10 = 17;
                    if (filterWithMeta.m37226b() != 17) {
                        arrayList.add(obj);
                    }
                } else {
                    c10 = 17;
                }
                c11 = c10;
                i10 = 3;
            }
        }
        this.configurationHolder.m1367e(new a(zM7806a, zMo16485I2, stealthModeLevelMo16487J5, zMo16563o, zMo16482H1, zMo16467C, iMo16481H, zMo16492O0, iMo16510X0, zMo16478G3, zMo16543i0, zMo16460A, zMo16560m2, zMo16593y1, zMo16461A3, strMo16553k0, zMo16507V2, strMo16581t3, zMo16540h, strMo16580t2, zMo16464B2, zMo16536g1, filterWithMetaMo16488L3, filterWithMetaMo16488L4, (List) CollectionExtensions.m39815b(arrayList), ViewColorStrategyExtensions.m13529j(zMo16485I2)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: i */
    public final void m5491i(boolean value) {
        m5487e(StealthModeLevel.Custom, new d(value));
    }

    /* JADX INFO: renamed from: j */
    public final void m5492j(boolean value) {
        m5487e(StealthModeLevel.Custom, new e(value));
    }

    /* JADX INFO: renamed from: k */
    public final void m5493k(boolean value) {
        m5487e(StealthModeLevel.Custom, new f(value));
    }

    /* JADX INFO: renamed from: l */
    public final void m5494l(String value) {
        m5487e(StealthModeLevel.Custom, new g(value));
    }

    /* JADX INFO: renamed from: m */
    public final void m5495m(String value) {
        Intrinsics3.m34267g(value, "value");
        m5487e(StealthModeLevel.Custom, new h(value));
    }

    /* JADX INFO: renamed from: n */
    public final void m5496n(String value) {
        m5487e(StealthModeLevel.Custom, new i(value));
    }

    /* JADX INFO: renamed from: o */
    public final void m5497o(boolean value) {
        m5487e(StealthModeLevel.Custom, new j(value));
    }

    /* JADX INFO: renamed from: p */
    public final void m5498p(boolean value) {
        m5487e(StealthModeLevel.Custom, new k(value));
    }

    /* JADX INFO: renamed from: q */
    public final void m5499q(int value) {
        m5487e(StealthModeLevel.Custom, new l(value));
    }

    /* JADX INFO: renamed from: r */
    public final void m5500r(boolean value) {
        m5487e(StealthModeLevel.Custom, new m(value));
    }

    /* JADX INFO: renamed from: s */
    public final void m5501s(boolean value) {
        m5487e(StealthModeLevel.Custom, new n(value));
    }

    /* JADX INFO: renamed from: t */
    public final void m5502t(boolean value) {
        m5487e(StealthModeLevel.Custom, new o(value));
    }

    /* JADX INFO: renamed from: u */
    public final void m5503u(boolean value) {
        m5487e(StealthModeLevel.Custom, new p(value));
    }

    /* JADX INFO: renamed from: v */
    public final void m5504v(boolean value) {
        m5487e(StealthModeLevel.Custom, new q(value));
    }

    /* JADX INFO: renamed from: w */
    public final void m5505w(boolean value) {
        m5487e(StealthModeLevel.Custom, new r(value));
    }

    /* JADX INFO: renamed from: x */
    public final void m5506x(boolean value) {
        m5487e(StealthModeLevel.Custom, new s(value));
    }

    /* JADX INFO: renamed from: y */
    public final void m5507y(boolean value) {
        m5487e(StealthModeLevel.Custom, new t(value));
    }

    /* JADX INFO: renamed from: z */
    public final void m5508z(boolean value) {
        m5487e(StealthModeLevel.Custom, new u(value));
    }
}
