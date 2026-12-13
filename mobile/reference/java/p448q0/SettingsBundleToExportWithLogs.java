package p448q0;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.location.LocationRequestCompat;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.PromoNotification;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p020C.Extension;
import p042E1.DnsFiltersStorage;
import p042E1.ExtensionsSettingsStorage;
import p042E1.FilteringPermissionsStorage;
import p042E1.FiltersStorage;
import p042E1.OutboundProxySettingsStorage;
import p042E1.PlusSettingsStorage;
import p081I0.OutboundProxy;
import p084I3.DnsServerType;
import p131N0.PlusState;
import p139N8.StringsJVM;
import p234X3.JsonSerializer2;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p427o1.DnsFilterMeta;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p528x3.CharSequenceExtensions3;
import p546z1.CallToBuyLicenseNotification;
import p546z1.LicenseExpirationNotification;
import p546z1.PersistentFilteringPermissionsBundle;
import p546z1.PersistentOutboundProxyPermissionBundle;
import p546z1.StorageKey2;
import p546z1.TrialExpirationNotification;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q0.c, reason: use source file name */
/* JADX INFO: compiled from: SettingsBundleToExportWithLogs.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b/\u0018\u0000 \u00152\u00020\u0001:\u00018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u000e*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u000e*\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0016J\u0013\u0010\u001c\u001a\u00020\u000e*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u000e*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!*\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J1\u0010'\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0006\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b'\u0010(J1\u0010*\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0006\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+J1\u0010-\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0006\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b-\u0010.J1\u00100\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0006\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b0\u00101J5\u00103\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0006\u0010%\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u000102H\u0002¢\u0006\u0004\b3\u00104J5\u00106\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0$2\u0006\u0010%\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u000105H\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R#\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R#\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\b:\u0010@R#\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010@R#\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bG\u0010>\u001a\u0004\bH\u0010@R#\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bG\u0010@R#\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bK\u0010>\u001a\u0004\bL\u0010@R#\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b?\u0010>\u001a\u0004\bN\u0010@R#\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bN\u0010>\u001a\u0004\bP\u0010@R#\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bR\u0010>\u001a\u0004\bS\u0010@R#\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bP\u0010>\u001a\u0004\bU\u0010@R#\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bW\u0010>\u001a\u0004\b8\u0010@R#\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bS\u0010>\u001a\u0004\bY\u0010@R#\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b[\u0010>\u001a\u0004\b[\u0010@R#\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bU\u0010>\u001a\u0004\b=\u0010@R#\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b^\u0010>\u001a\u0004\bB\u0010@R#\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bL\u0010>\u001a\u0004\bD\u0010@R#\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\b^\u0010@R#\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bY\u0010>\u001a\u0004\bK\u0010@R#\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\bc\u0010>\u001a\u0004\bc\u0010@R#\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\bW\u0010@R#\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b\u0012\u0010>\u001a\u0004\bR\u0010@R#\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\bg\u0010@R#\u0010j\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0<8\u0006¢\u0006\f\n\u0004\b\"\u0010>\u001a\u0004\bi\u0010@¨\u0006k"}, m34209d2 = {"Lq0/c;", "", "Lq0/b;", "sections", "LX3/c;", "jsonSerializer", "<init>", "(Lq0/b;LX3/c;)V", "Lz1/p;", Action.KEY_ATTRIBUTE, "Le7/E;", "v", "(Lq0/b;Lz1/p;)V", "LE1/t;", "", "x", "(LE1/t;)Ljava/lang/String;", "LE1/i;", "w", "(LE1/i;)Ljava/lang/String;", "LE1/J;", "z", "(LE1/J;)Ljava/lang/String;", "LE1/p;", "B", "(LE1/p;)Ljava/lang/String;", "C", "LE1/n;", "A", "(LE1/n;)Ljava/lang/String;", "LE1/L;", "D", "(LE1/L;)Ljava/lang/String;", "", "y", "(Ljava/lang/String;)Ljava/util/List;", "", "storageKey", "value", "E", "(Ljava/util/Map;Lz1/p;Ljava/lang/String;)V", "", "F", "(Ljava/util/Map;Lz1/p;Ljava/lang/Boolean;)V", "", "I", "(Ljava/util/Map;Lz1/p;Ljava/lang/Integer;)V", "", "J", "(Ljava/util/Map;Lz1/p;Ljava/lang/Long;)V", "", "H", "(Ljava/util/Map;Lz1/p;Ljava/lang/Enum;)V", "", "G", "(Ljava/util/Map;Lz1/p;Ljava/util/Collection;)V", "a", "Lq0/b;", "b", "LX3/c;", "Ljava/util/TreeMap;", "c", "Ljava/util/TreeMap;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/TreeMap;", "generalSection", DateTokenConverter.CONVERTER_KEY, "devSection", "e", "s", "uiSection", "f", "g", "filtersSection", "filteringSection", "h", "r", "stealthSection", "j", "httpsFilteringInfoSection", "l", "outboundProxySection", "k", "n", "protectionSection", "p", "samsungPayDetectionSection", "m", "conflictsSection", "t", "vpnServiceSection", "o", "providersSection", "dnsFilteringSection", "q", "dnsFiltersSection", "extensionsSection", "statisticsSection", "firewallSection", "u", "widgetSection", "plusSection", "integrationSection", "getPrivateBrowserSection", "privateBrowserSection", "getDistributionSection", "distributionSection", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingsBundleToExportWithLogs {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LogDataSections sections;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final TreeMap<String, String> generalSection;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final TreeMap<String, String> devSection;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TreeMap<String, String> uiSection;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final TreeMap<String, String> filtersSection;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final TreeMap<String, String> filteringSection;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final TreeMap<String, String> stealthSection;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final TreeMap<String, String> httpsFilteringInfoSection;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final TreeMap<String, String> outboundProxySection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final TreeMap<String, String> protectionSection;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final TreeMap<String, String> samsungPayDetectionSection;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final TreeMap<String, String> conflictsSection;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final TreeMap<String, String> vpnServiceSection;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final TreeMap<String, String> providersSection;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final TreeMap<String, String> dnsFilteringSection;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final TreeMap<String, String> dnsFiltersSection;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final TreeMap<String, String> extensionsSection;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final TreeMap<String, String> statisticsSection;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final TreeMap<String, String> firewallSection;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final TreeMap<String, String> widgetSection;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final TreeMap<String, String> plusSection;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final TreeMap<String, String> integrationSection;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final TreeMap<String, String> privateBrowserSection;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final TreeMap<String, String> distributionSection;

    /* JADX INFO: renamed from: q0.c$b */
    /* JADX INFO: compiled from: SettingsBundleToExportWithLogs.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39288a;

        static {
            int[] iArr = new int[StorageKey2.values().length];
            try {
                iArr[StorageKey2.LogLevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StorageKey2.ProxyPort.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StorageKey2.FilteringQuality.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StorageKey2.WebmasterId.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StorageKey2.CouponId.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StorageKey2.PrivacyPolicy.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StorageKey2.AutomaticCrashReporting.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StorageKey2.TechnicalAndInteractionData.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StorageKey2.OnboardingFirstShown.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StorageKey2.OnboardingSecondShown.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StorageKey2.ProtectionHasBeenStartedOnce.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StorageKey2.RoutingMode.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StorageKey2.WritePcap.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[StorageKey2.UserEmail.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[StorageKey2.AutoStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[StorageKey2.LastTimeProtectionEnabled.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[StorageKey2.HighContrastTheme.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[StorageKey2.Theme.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[StorageKey2.TVTheme.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[StorageKey2.AutomationEnabled.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[StorageKey2.AutomationPinCode.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[StorageKey2.WatchdogPeriod.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[StorageKey2.WatchdogEnabled.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[StorageKey2.LanguageCode.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[StorageKey2.AutoUpdatePeriod.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[StorageKey2.AutoUpdateEnabled.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[StorageKey2.UpdateNotificationShowsCount.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[StorageKey2.UpdateBadgeActive.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[StorageKey2.LastSeenUpdateVersion.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[StorageKey2.UpdateViaWiFiOnly.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[StorageKey2.UpdateChannel.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[StorageKey2.EventsSyntheticId.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[StorageKey2.DeviceFallbackId.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[StorageKey2.FirstOpenTimeInMs.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[StorageKey2.PauseProtectionDuration.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[StorageKey2.DeveloperName.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[StorageKey2.ShowToastAfterProtectionRestart.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[StorageKey2.CustomTelemetryUrl.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[StorageKey2.CRLiteRecommendedUpdateTime.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[StorageKey2.DisableYoutubePlayer.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[StorageKey2.DisableIntegration.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[StorageKey2.DisableSecurityRelatedFeatures.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[StorageKey2.DisablePauseProtection.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[StorageKey2.SimplifiedUiMode.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[StorageKey2.SelectedStatisticsDatePeriod.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[StorageKey2.SelectedNetworkTypeForRequestsOnStatisticsScreen.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[StorageKey2.SelectedNetworkTypeForDataUsageOnStatisticsScreen.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[StorageKey2.SelectedStatisticsSortedByForApplications.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr[StorageKey2.SelectedStatisticsSortedByForCompanies.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr[StorageKey2.SelectedNetworkTypeForDnsOnStatisticsScreen.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr[StorageKey2.SelectedSortedByOnAllDomainsStatisticsScreen.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr[StorageKey2.SelectedSortedByOnAllSubdomainsStatisticsScreen.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr[StorageKey2.SelectedSortedByForDomainsOnCompanyStatisticsScreen.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr[StorageKey2.SelectedSortedByForApplicationsOnCompanyStatisticsScreen.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr[StorageKey2.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr[StorageKey2.ForeverDismissedHttpsFilteringCard.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr[StorageKey2.IntegrationDialogWasShown.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr[StorageKey2.ExitDialogShouldBeShown.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr[StorageKey2.PromoNotification.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr[StorageKey2.LicenseExpirationNotification.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr[StorageKey2.TrialExpirationNotification.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr[StorageKey2.CallToBuyLicenseNotification.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr[StorageKey2.WhatsNewDialogShownLastVersion.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr[StorageKey2.ProcessedFiltersUpdatesProblemsSnacks.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr[StorageKey2.BackgroundActivityCardShouldBeShown.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr[StorageKey2.PrivateBrowserOnboardingShouldBeShown.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr[StorageKey2.ShowDeveloperToolsOnHomeScreen.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr[StorageKey2.HiddenHomeCards.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr[StorageKey2.ApplicableHomeCardIds.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr[StorageKey2.ShownHomeStoryCards.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr[StorageKey2.NotificationsDialogShouldBeShown.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr[StorageKey2.MigrationOutcomeSucceeded.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr[StorageKey2.FiltersList.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr[StorageKey2.UserFilterEnabled.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr[StorageKey2.AllUserFilterRules.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr[StorageKey2.DisabledUserFilterRules.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr[StorageKey2.AllowListEnabled.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr[StorageKey2.AllAllowListRules.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr[StorageKey2.DisabledAllowListRules.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr[StorageKey2.AnnoyanceFilterIdsWithConsentApproved.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr[StorageKey2.AdBlockingEnabled.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr[StorageKey2.AnnoyancesEnabled.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr[StorageKey2.BrowsingSecurityEnabled.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr[StorageKey2.LanguageSpecificAdBlockingEnabled.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr[StorageKey2.BrowsingSecurityRecommendedUpdateTime.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr[StorageKey2.FilteringPermissionsList.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr[StorageKey2.WriteHAR.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr[StorageKey2.StealthModeEnabled.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr[StorageKey2.SelfDestructingFirstPartyCookie.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr[StorageKey2.FirstPartyCookieValue.ordinal()] = 90;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr[StorageKey2.SelfDestructingThirdPartyCookie.ordinal()] = 91;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr[StorageKey2.ThirdPartyCookieValue.ordinal()] = 92;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr[StorageKey2.HideUserAgent.ordinal()] = 93;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr[StorageKey2.CustomUserAgent.ordinal()] = 94;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                iArr[StorageKey2.HideIpAddress.ordinal()] = 95;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                iArr[StorageKey2.CustomIpAddress.ordinal()] = 96;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                iArr[StorageKey2.HideRefererFromThirdParties.ordinal()] = 97;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                iArr[StorageKey2.CustomReferer.ordinal()] = 98;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                iArr[StorageKey2.BlockLocation.ordinal()] = 99;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                iArr[StorageKey2.BlockPushApi.ordinal()] = 100;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                iArr[StorageKey2.BlockWebRtc.ordinal()] = 101;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                iArr[StorageKey2.DisableThirdPartyRequestsAuthorization.ordinal()] = 102;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                iArr[StorageKey2.DisableCacheForThirdPartyRequests.ordinal()] = 103;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                iArr[StorageKey2.RemoveXClientDataHeader.ordinal()] = 104;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                iArr[StorageKey2.ProtectFromDpi.ordinal()] = 105;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                iArr[StorageKey2.ClientHelloSplitFragmentEnabled.ordinal()] = 106;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                iArr[StorageKey2.ClientHelloSplitFragmentSize.ordinal()] = 107;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                iArr[StorageKey2.ClientHelloSplitStrategy.ordinal()] = 108;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                iArr[StorageKey2.HttpSplitFragmentEnabled.ordinal()] = 109;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                iArr[StorageKey2.HttpSplitFragmentSize.ordinal()] = 110;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                iArr[StorageKey2.SplitDelayMs.ordinal()] = 111;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                iArr[StorageKey2.HttpSpaceJuggling.ordinal()] = 112;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                iArr[StorageKey2.IncreaseFirstPacketSize.ordinal()] = 113;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                iArr[StorageKey2.SendDoNotTrackSignals.ordinal()] = 114;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                iArr[StorageKey2.HideSearchQuery.ordinal()] = 115;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                iArr[StorageKey2.FilterWithEvCertificate.ordinal()] = 116;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                iArr[StorageKey2.HttpsFilteringMode.ordinal()] = 117;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                iArr[StorageKey2.HttpsAllowlistEnabled.ordinal()] = 118;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                iArr[StorageKey2.HttpsBlocklistEnabled.ordinal()] = 119;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                iArr[StorageKey2.DeletedHttpsAllowlistDefaultRules.ordinal()] = 120;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                iArr[StorageKey2.DisabledHttpsAllowlistDefaultRules.ordinal()] = 121;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                iArr[StorageKey2.DisabledHttpsAllowlistCustomRules.ordinal()] = 122;
            } catch (NoSuchFieldError unused122) {
            }
            try {
                iArr[StorageKey2.HttpsAllowlistCustomRules.ordinal()] = 123;
            } catch (NoSuchFieldError unused123) {
            }
            try {
                iArr[StorageKey2.ExcludedSubdomainsHttpsAllowlistRules.ordinal()] = 124;
            } catch (NoSuchFieldError unused124) {
            }
            try {
                iArr[StorageKey2.HttpsAllowList.ordinal()] = 125;
            } catch (NoSuchFieldError unused125) {
            }
            try {
                iArr[StorageKey2.HttpsBlockList.ordinal()] = 126;
            } catch (NoSuchFieldError unused126) {
            }
            try {
                iArr[StorageKey2.DisabledHttpsBlocklistRules.ordinal()] = 127;
            } catch (NoSuchFieldError unused127) {
            }
            try {
                iArr[StorageKey2.ExcludedSubdomainsHttpsBlocklistRules.ordinal()] = 128;
            } catch (NoSuchFieldError unused128) {
            }
            try {
                iArr[StorageKey2.EnableECH.ordinal()] = 129;
            } catch (NoSuchFieldError unused129) {
            }
            try {
                iArr[StorageKey2.Http3FilteringEnabled.ordinal()] = 130;
            } catch (NoSuchFieldError unused130) {
            }
            try {
                iArr[StorageKey2.EnableOSCP.ordinal()] = 131;
            } catch (NoSuchFieldError unused131) {
            }
            try {
                iArr[StorageKey2.OutboundProxyEnabled.ordinal()] = 132;
            } catch (NoSuchFieldError unused132) {
            }
            try {
                iArr[StorageKey2.Proxies.ordinal()] = 133;
            } catch (NoSuchFieldError unused133) {
            }
            try {
                iArr[StorageKey2.SelectedProxyId.ordinal()] = 134;
            } catch (NoSuchFieldError unused134) {
            }
            try {
                iArr[StorageKey2.OutboundProxyPermissionsList.ordinal()] = 135;
            } catch (NoSuchFieldError unused135) {
            }
            try {
                iArr[StorageKey2.OutboundProxyAllowToFilterDnsRequests.ordinal()] = 136;
            } catch (NoSuchFieldError unused136) {
            }
            try {
                iArr[StorageKey2.PortRanges.ordinal()] = 137;
            } catch (NoSuchFieldError unused137) {
            }
            try {
                iArr[StorageKey2.RemovedHtmlLogEnabled.ordinal()] = 138;
            } catch (NoSuchFieldError unused138) {
            }
            try {
                iArr[StorageKey2.TcpKeepAliveProbes.ordinal()] = 139;
            } catch (NoSuchFieldError unused139) {
            }
            try {
                iArr[StorageKey2.TcpKeepAliveIdleTimeSeconds.ordinal()] = 140;
            } catch (NoSuchFieldError unused140) {
            }
            try {
                iArr[StorageKey2.TcpKeepAliveTimeoutSeconds.ordinal()] = 141;
            } catch (NoSuchFieldError unused141) {
            }
            try {
                iArr[StorageKey2.ScriptletsDebuggingEnabled.ordinal()] = 142;
            } catch (NoSuchFieldError unused142) {
            }
            try {
                iArr[StorageKey2.VpnRevocationRecoveryDelay.ordinal()] = 143;
            } catch (NoSuchFieldError unused143) {
            }
            try {
                iArr[StorageKey2.VpnRevocationRecoveryRescheduleDelay.ordinal()] = 144;
            } catch (NoSuchFieldError unused144) {
            }
            try {
                iArr[StorageKey2.IPv6FilteringEnabled.ordinal()] = 145;
            } catch (NoSuchFieldError unused145) {
            }
            try {
                iArr[StorageKey2.ReconfigureAutoProxyOnNetworkChange.ordinal()] = 146;
            } catch (NoSuchFieldError unused146) {
            }
            try {
                iArr[StorageKey2.QuicBypassPackages.ordinal()] = 147;
            } catch (NoSuchFieldError unused147) {
            }
            try {
                iArr[StorageKey2.ExcludedPackagesAndUids.ordinal()] = 148;
            } catch (NoSuchFieldError unused148) {
            }
            try {
                iArr[StorageKey2.ExcludedIPv4Routes.ordinal()] = 149;
            } catch (NoSuchFieldError unused149) {
            }
            try {
                iArr[StorageKey2.ExcludedIPv6Routes.ordinal()] = 150;
            } catch (NoSuchFieldError unused150) {
            }
            try {
                iArr[StorageKey2.EnableSamsungPayDetection.ordinal()] = 151;
            } catch (NoSuchFieldError unused151) {
            }
            try {
                iArr[StorageKey2.ShownAppConflictNotifications.ordinal()] = 152;
            } catch (NoSuchFieldError unused152) {
            }
            try {
                iArr[StorageKey2.Mtu.ordinal()] = 153;
            } catch (NoSuchFieldError unused153) {
            }
            try {
                iArr[StorageKey2.IPv4Address.ordinal()] = 154;
            } catch (NoSuchFieldError unused154) {
            }
            try {
                iArr[StorageKey2.IncludeGateway.ordinal()] = 155;
            } catch (NoSuchFieldError unused155) {
            }
            try {
                iArr[StorageKey2.ForceIPv4DefaultRoute.ordinal()] = 156;
            } catch (NoSuchFieldError unused156) {
            }
            try {
                iArr[StorageKey2.ForceIPv4ComplexRoute.ordinal()] = 157;
            } catch (NoSuchFieldError unused157) {
            }
            try {
                iArr[StorageKey2.IPv6Address.ordinal()] = 158;
            } catch (NoSuchFieldError unused158) {
            }
            try {
                iArr[StorageKey2.PreferredServersByUser.ordinal()] = 159;
            } catch (NoSuchFieldError unused159) {
            }
            try {
                iArr[StorageKey2.DnsEnabled.ordinal()] = 160;
            } catch (NoSuchFieldError unused160) {
            }
            try {
                iArr[StorageKey2.DnsFilteringEnabled.ordinal()] = 161;
            } catch (NoSuchFieldError unused161) {
            }
            try {
                iArr[StorageKey2.SelectedDnsServerId.ordinal()] = 162;
            } catch (NoSuchFieldError unused162) {
            }
            try {
                iArr[StorageKey2.CustomDnsServers.ordinal()] = 163;
            } catch (NoSuchFieldError unused163) {
            }
            try {
                iArr[StorageKey2.DnsFallbackUpstreamsType.ordinal()] = 164;
            } catch (NoSuchFieldError unused164) {
            }
            try {
                iArr[StorageKey2.DnsFallbackUpstreams.ordinal()] = 165;
            } catch (NoSuchFieldError unused165) {
            }
            try {
                iArr[StorageKey2.DnsBootstrapUpstreams.ordinal()] = 166;
            } catch (NoSuchFieldError unused166) {
            }
            try {
                iArr[StorageKey2.DnsBootstrapUpstreamsType.ordinal()] = 167;
            } catch (NoSuchFieldError unused167) {
            }
            try {
                iArr[StorageKey2.DnsFallbackDomains.ordinal()] = 168;
            } catch (NoSuchFieldError unused168) {
            }
            try {
                iArr[StorageKey2.DnsDetectSearchDomains.ordinal()] = 169;
            } catch (NoSuchFieldError unused169) {
            }
            try {
                iArr[StorageKey2.DnsAdBlockingRulesBlockingType.ordinal()] = 170;
            } catch (NoSuchFieldError unused170) {
            }
            try {
                iArr[StorageKey2.DnsHostsRulesBlockingType.ordinal()] = 171;
            } catch (NoSuchFieldError unused171) {
            }
            try {
                iArr[StorageKey2.DnsRequestTimeout.ordinal()] = 172;
            } catch (NoSuchFieldError unused172) {
            }
            try {
                iArr[StorageKey2.DnsBlockedResponseTtlSecs.ordinal()] = 173;
            } catch (NoSuchFieldError unused173) {
            }
            try {
                iArr[StorageKey2.DnsCustomBlockingIpv4.ordinal()] = 174;
            } catch (NoSuchFieldError unused174) {
            }
            try {
                iArr[StorageKey2.DnsCustomBlockingIpv6.ordinal()] = 175;
            } catch (NoSuchFieldError unused175) {
            }
            try {
                iArr[StorageKey2.DnsCacheSize.ordinal()] = 176;
            } catch (NoSuchFieldError unused176) {
            }
            try {
                iArr[StorageKey2.DnsBlockEch.ordinal()] = 177;
            } catch (NoSuchFieldError unused177) {
            }
            try {
                iArr[StorageKey2.DnsOutboundProxyAutomaticUpstreams.ordinal()] = 178;
            } catch (NoSuchFieldError unused178) {
            }
            try {
                iArr[StorageKey2.TryHttp3ForDoH.ordinal()] = 179;
            } catch (NoSuchFieldError unused179) {
            }
            try {
                iArr[StorageKey2.EnableServfailOnUpstreamsFailure.ordinal()] = 180;
            } catch (NoSuchFieldError unused180) {
            }
            try {
                iArr[StorageKey2.EnableFallbackForNonFallbackDomains.ordinal()] = 181;
            } catch (NoSuchFieldError unused181) {
            }
            try {
                iArr[StorageKey2.EnableUpstreamsValidation.ordinal()] = 182;
            } catch (NoSuchFieldError unused182) {
            }
            try {
                iArr[StorageKey2.FilterSecureDnsEnabled.ordinal()] = 183;
            } catch (NoSuchFieldError unused183) {
            }
            try {
                iArr[StorageKey2.FilterSecureDnsType.ordinal()] = 184;
            } catch (NoSuchFieldError unused184) {
            }
            try {
                iArr[StorageKey2.PostQuantumCryptographyEnabled.ordinal()] = 185;
            } catch (NoSuchFieldError unused185) {
            }
            try {
                iArr[StorageKey2.DnsUseSystemDnsResolverForAutomaticDns.ordinal()] = 186;
            } catch (NoSuchFieldError unused186) {
            }
            try {
                iArr[StorageKey2.DnsFiltersList.ordinal()] = 187;
            } catch (NoSuchFieldError unused187) {
            }
            try {
                iArr[StorageKey2.DnsUserFilterEnabled.ordinal()] = 188;
            } catch (NoSuchFieldError unused188) {
            }
            try {
                iArr[StorageKey2.DnsUserRules.ordinal()] = 189;
            } catch (NoSuchFieldError unused189) {
            }
            try {
                iArr[StorageKey2.DisabledDnsUserRules.ordinal()] = 190;
            } catch (NoSuchFieldError unused190) {
            }
            try {
                iArr[StorageKey2.ExtensionInfos.ordinal()] = 191;
            } catch (NoSuchFieldError unused191) {
            }
            try {
                iArr[StorageKey2.ExtensionsEnabled.ordinal()] = 192;
            } catch (NoSuchFieldError unused192) {
            }
            try {
                iArr[StorageKey2.FilterRequestsTypes.ordinal()] = 193;
            } catch (NoSuchFieldError unused193) {
            }
            try {
                iArr[StorageKey2.FilterRequestsOrigins.ordinal()] = 194;
            } catch (NoSuchFieldError unused194) {
            }
            try {
                iArr[StorageKey2.FilterEventTypes.ordinal()] = 195;
            } catch (NoSuchFieldError unused195) {
            }
            try {
                iArr[StorageKey2.FilterResourceTypes.ordinal()] = 196;
            } catch (NoSuchFieldError unused196) {
            }
            try {
                iArr[StorageKey2.FilterApps.ordinal()] = 197;
            } catch (NoSuchFieldError unused197) {
            }
            try {
                iArr[StorageKey2.FilterCompanies.ordinal()] = 198;
            } catch (NoSuchFieldError unused198) {
            }
            try {
                iArr[StorageKey2.ShowUniqueUrlsOnly.ordinal()] = 199;
            } catch (NoSuchFieldError unused199) {
            }
            try {
                iArr[StorageKey2.FirewallEnabled.ordinal()] = 200;
            } catch (NoSuchFieldError unused200) {
            }
            try {
                iArr[StorageKey2.FirewallGlobalRuleEnabled.ordinal()] = 201;
            } catch (NoSuchFieldError unused201) {
            }
            try {
                iArr[StorageKey2.FirewallCustomRulesEnabled.ordinal()] = 202;
            } catch (NoSuchFieldError unused202) {
            }
            try {
                iArr[StorageKey2.FirewallGlobalRule.ordinal()] = 203;
            } catch (NoSuchFieldError unused203) {
            }
            try {
                iArr[StorageKey2.FirewallCustomRules.ordinal()] = 204;
            } catch (NoSuchFieldError unused204) {
            }
            try {
                iArr[StorageKey2.FirewallNotificationsEnabled.ordinal()] = 205;
            } catch (NoSuchFieldError unused205) {
            }
            try {
                iArr[StorageKey2.FirewallNotificationRules.ordinal()] = 206;
            } catch (NoSuchFieldError unused206) {
            }
            try {
                iArr[StorageKey2.WidgetAlpha.ordinal()] = 207;
            } catch (NoSuchFieldError unused207) {
            }
            try {
                iArr[StorageKey2.PlusCachedState.ordinal()] = 208;
            } catch (NoSuchFieldError unused208) {
            }
            try {
                iArr[StorageKey2.IntegrationEnabled.ordinal()] = 209;
            } catch (NoSuchFieldError unused209) {
            }
            try {
                iArr[StorageKey2.SynchronizationLastTime.ordinal()] = 210;
            } catch (NoSuchFieldError unused210) {
            }
            try {
                iArr[StorageKey2.SearchEngine.ordinal()] = 211;
            } catch (NoSuchFieldError unused211) {
            }
            try {
                iArr[StorageKey2.BrowserDefaultDialogWasShown.ordinal()] = 212;
            } catch (NoSuchFieldError unused212) {
            }
            try {
                iArr[StorageKey2.SearchSuggestionsEnabled.ordinal()] = 213;
            } catch (NoSuchFieldError unused213) {
            }
            try {
                iArr[StorageKey2.EnabledSearchSuggestionsDialogWasShown.ordinal()] = 214;
            } catch (NoSuchFieldError unused214) {
            }
            try {
                iArr[StorageKey2.CreateShortcutDialogWasShown.ordinal()] = 215;
            } catch (NoSuchFieldError unused215) {
            }
            try {
                iArr[StorageKey2.CountOfOpeningPrivateBrowser.ordinal()] = 216;
            } catch (NoSuchFieldError unused216) {
            }
            try {
                iArr[StorageKey2.CanShowCreateShortcutXiaomiDialog.ordinal()] = 217;
            } catch (NoSuchFieldError unused217) {
            }
            try {
                iArr[StorageKey2.FiltersMeta.ordinal()] = 218;
            } catch (NoSuchFieldError unused218) {
            }
            try {
                iArr[StorageKey2.DnsFiltersMeta.ordinal()] = 219;
            } catch (NoSuchFieldError unused219) {
            }
            try {
                iArr[StorageKey2.HttpsFilteringEnabled.ordinal()] = 220;
            } catch (NoSuchFieldError unused220) {
            }
            try {
                iArr[StorageKey2.CertKeyPairInPem.ordinal()] = 221;
            } catch (NoSuchFieldError unused221) {
            }
            try {
                iArr[StorageKey2.SecondaryCertKeyPairInPem.ordinal()] = 222;
            } catch (NoSuchFieldError unused222) {
            }
            try {
                iArr[StorageKey2.BatteryStatistics.ordinal()] = 223;
            } catch (NoSuchFieldError unused223) {
            }
            try {
                iArr[StorageKey2.LocalizationUpdateCounter.ordinal()] = 224;
            } catch (NoSuchFieldError unused224) {
            }
            try {
                iArr[StorageKey2.DnsLocalizationUpdateCounter.ordinal()] = 225;
            } catch (NoSuchFieldError unused225) {
            }
            try {
                iArr[StorageKey2.LanguageAgreedWithSystem.ordinal()] = 226;
            } catch (NoSuchFieldError unused226) {
            }
            f39288a = iArr;
        }
    }

    public SettingsBundleToExportWithLogs(LogDataSections sections, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(sections, "sections");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.sections = sections;
        this.jsonSerializer = jsonSerializer;
        this.generalSection = new TreeMap<>();
        this.devSection = new TreeMap<>();
        this.uiSection = new TreeMap<>();
        this.filtersSection = new TreeMap<>();
        this.filteringSection = new TreeMap<>();
        this.stealthSection = new TreeMap<>();
        this.httpsFilteringInfoSection = new TreeMap<>();
        this.outboundProxySection = new TreeMap<>();
        this.protectionSection = new TreeMap<>();
        this.samsungPayDetectionSection = new TreeMap<>();
        this.conflictsSection = new TreeMap<>();
        this.vpnServiceSection = new TreeMap<>();
        this.providersSection = new TreeMap<>();
        this.dnsFilteringSection = new TreeMap<>();
        this.dnsFiltersSection = new TreeMap<>();
        this.extensionsSection = new TreeMap<>();
        this.statisticsSection = new TreeMap<>();
        this.firewallSection = new TreeMap<>();
        this.widgetSection = new TreeMap<>();
        this.plusSection = new TreeMap<>();
        this.integrationSection = new TreeMap<>();
        this.privateBrowserSection = new TreeMap<>();
        this.distributionSection = new TreeMap<>();
        Iterator<StorageKey2> it = StorageKey2.getEntries().iterator();
        while (it.hasNext()) {
            m37440v(this.sections, it.next());
        }
    }

    /* JADX INFO: renamed from: A */
    public final String m37409A(ExtensionsSettingsStorage extensionsSettingsStorage) {
        List<Extension> listMo2659b = extensionsSettingsStorage.mo2659b();
        if (listMo2659b != null) {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo2659b, 10));
            for (Extension extension : listMo2659b) {
                arrayList.add("name: " + extension.getMeta().getName() + ", url: " + extension.getUrl() + ", enabled: " + extension.getEnabled());
            }
            String string = arrayList.toString();
            if (string != null) {
                return string;
            }
        }
        return "no extensions settings set";
    }

    /* JADX INFO: renamed from: B */
    public final String m37410B(FilteringPermissionsStorage filteringPermissionsStorage) {
        List<PersistentFilteringPermissionsBundle> listMo2673a = filteringPermissionsStorage.mo2673a();
        if (listMo2673a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo2673a, 10));
        for (PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle : listMo2673a) {
            arrayList.add("packageNames: " + _Collections.m28223u0(persistentFilteringPermissionsBundle.m40673d(), ", ", null, null, 0, null, null, 62, null) + " filterTraffic: " + persistentFilteringPermissionsBundle.getFilterTraffic() + " blockAds: " + persistentFilteringPermissionsBundle.getBlockAds() + " filterHttpsTraffic: " + persistentFilteringPermissionsBundle.getFilterHttpsTraffic());
        }
        return arrayList.toString();
    }

    /* JADX INFO: renamed from: C */
    public final String m37411C(OutboundProxySettingsStorage outboundProxySettingsStorage) {
        List<PersistentOutboundProxyPermissionBundle> listMo2326q2 = outboundProxySettingsStorage.mo2326q2();
        if (listMo2326q2 != null) {
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo2326q2, 10));
            for (PersistentOutboundProxyPermissionBundle persistentOutboundProxyPermissionBundle : listMo2326q2) {
                arrayList.add("packageNames: " + _Collections.m28223u0(persistentOutboundProxyPermissionBundle.m40682c(), ", ", null, null, 0, null, null, 62, null) + " processThroughOutboundProxy: " + persistentOutboundProxyPermissionBundle.getProcessThroughOutboundProxy());
            }
            String string = arrayList.toString();
            if (string != null) {
                return string;
            }
        }
        return "no outbound proxy permissions set";
    }

    /* JADX INFO: renamed from: D */
    public final String m37412D(PlusSettingsStorage plusSettingsStorage) {
        PlusState plusStateMo2339b = plusSettingsStorage.mo2339b();
        if (plusStateMo2339b instanceof PlusState.d) {
            return "CachedFree";
        }
        if (plusStateMo2339b instanceof PlusState.CachedPaid) {
            return "CachedPaid";
        }
        if (plusStateMo2339b instanceof PlusState.CachedTrial) {
            return "CachedTrial";
        }
        if (plusStateMo2339b instanceof PlusState.ExpiredLicense) {
            return "ExpiredLicense";
        }
        if (plusStateMo2339b instanceof PlusState.ExpiredTrial) {
            return "ExpiredTrial";
        }
        if (plusStateMo2339b instanceof PlusState.PastDueSubscription) {
            return "PastDueSubscription";
        }
        if (plusStateMo2339b instanceof PlusState.Free) {
            return "Free";
        }
        if (plusStateMo2339b instanceof PlusState.PaidLicense) {
            return "PaidLicense";
        }
        if (plusStateMo2339b instanceof PlusState.PaidSubscription) {
            return "PaidSubscription";
        }
        if (plusStateMo2339b instanceof PlusState.Trial) {
            return "Trial";
        }
        if (plusStateMo2339b instanceof PlusState.t) {
            return "Unknown";
        }
        if (plusStateMo2339b instanceof PlusState.a) {
            return "BlockedApp";
        }
        if (plusStateMo2339b instanceof PlusState.BlockedLicense) {
            return "BlockedLicense";
        }
        if (plusStateMo2339b instanceof PlusState.BlockedTrial) {
            return "BlockedTrial";
        }
        if (plusStateMo2339b == null) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: E */
    public final void m37413E(Map<String, String> map, StorageKey2 storageKey2, String str) {
        String strName = storageKey2.name();
        if (str == null) {
            str = "Undefined value";
        }
        map.put(strName, str);
    }

    /* JADX INFO: renamed from: F */
    public final void m37414F(Map<String, String> map, StorageKey2 storageKey2, Boolean bool) {
        String string;
        String strName = storageKey2.name();
        if (bool == null || (string = bool.toString()) == null) {
            string = "Undefined value";
        }
        map.put(strName, string);
    }

    /* JADX INFO: renamed from: G */
    public final void m37415G(Map<String, String> map, StorageKey2 storageKey2, Collection<?> collection) {
        String strM28223u0;
        String strName = storageKey2.name();
        if (collection == null || (strM28223u0 = _Collections.m28223u0(collection, ", ", "[", "]", 0, null, null, 56, null)) == null) {
            strM28223u0 = "Undefined value";
        }
        map.put(strName, strM28223u0);
    }

    /* JADX INFO: renamed from: H */
    public final void m37416H(Map<String, String> map, StorageKey2 storageKey2, Enum<?> r10) {
        String strName;
        String strName2 = storageKey2.name();
        if (r10 == null || (strName = r10.name()) == null) {
            strName = "Undefined value";
        }
        map.put(strName2, strName);
    }

    /* JADX INFO: renamed from: I */
    public final void m37417I(Map<String, String> map, StorageKey2 storageKey2, Integer num) {
        String string;
        String strName = storageKey2.name();
        if (num == null || (string = num.toString()) == null) {
            string = "Undefined value";
        }
        map.put(strName, string);
    }

    /* JADX INFO: renamed from: J */
    public final void m37418J(Map<String, String> map, StorageKey2 storageKey2, Long l10) {
        String string;
        String strName = storageKey2.name();
        if (l10 == null || (string = l10.toString()) == null) {
            string = "Undefined value";
        }
        map.put(strName, string);
    }

    /* JADX INFO: renamed from: a */
    public final TreeMap<String, String> m37419a() {
        return this.conflictsSection;
    }

    /* JADX INFO: renamed from: b */
    public final TreeMap<String, String> m37420b() {
        return this.devSection;
    }

    /* JADX INFO: renamed from: c */
    public final TreeMap<String, String> m37421c() {
        return this.dnsFilteringSection;
    }

    /* JADX INFO: renamed from: d */
    public final TreeMap<String, String> m37422d() {
        return this.dnsFiltersSection;
    }

    /* JADX INFO: renamed from: e */
    public final TreeMap<String, String> m37423e() {
        return this.extensionsSection;
    }

    /* JADX INFO: renamed from: f */
    public final TreeMap<String, String> m37424f() {
        return this.filteringSection;
    }

    /* JADX INFO: renamed from: g */
    public final TreeMap<String, String> m37425g() {
        return this.filtersSection;
    }

    /* JADX INFO: renamed from: h */
    public final TreeMap<String, String> m37426h() {
        return this.firewallSection;
    }

    /* JADX INFO: renamed from: i */
    public final TreeMap<String, String> m37427i() {
        return this.generalSection;
    }

    /* JADX INFO: renamed from: j */
    public final TreeMap<String, String> m37428j() {
        return this.httpsFilteringInfoSection;
    }

    /* JADX INFO: renamed from: k */
    public final TreeMap<String, String> m37429k() {
        return this.integrationSection;
    }

    /* JADX INFO: renamed from: l */
    public final TreeMap<String, String> m37430l() {
        return this.outboundProxySection;
    }

    /* JADX INFO: renamed from: m */
    public final TreeMap<String, String> m37431m() {
        return this.plusSection;
    }

    /* JADX INFO: renamed from: n */
    public final TreeMap<String, String> m37432n() {
        return this.protectionSection;
    }

    /* JADX INFO: renamed from: o */
    public final TreeMap<String, String> m37433o() {
        return this.providersSection;
    }

    /* JADX INFO: renamed from: p */
    public final TreeMap<String, String> m37434p() {
        return this.samsungPayDetectionSection;
    }

    /* JADX INFO: renamed from: q */
    public final TreeMap<String, String> m37435q() {
        return this.statisticsSection;
    }

    /* JADX INFO: renamed from: r */
    public final TreeMap<String, String> m37436r() {
        return this.stealthSection;
    }

    /* JADX INFO: renamed from: s */
    public final TreeMap<String, String> m37437s() {
        return this.uiSection;
    }

    /* JADX INFO: renamed from: t */
    public final TreeMap<String, String> m37438t() {
        return this.vpnServiceSection;
    }

    /* JADX INFO: renamed from: u */
    public final TreeMap<String, String> m37439u() {
        return this.widgetSection;
    }

    /* JADX INFO: renamed from: v */
    public final void m37440v(LogDataSections logDataSections, StorageKey2 storageKey2) {
        switch (b.f39288a[storageKey2.ordinal()]) {
            case 1:
                m37416H(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2851l1());
                Unit unit = Unit.f31232a;
                return;
            case 2:
                m37417I(this.generalSection, storageKey2, logDataSections.getProtectionSettings().mo2392y0());
                Unit unit2 = Unit.f31232a;
                return;
            case 3:
                m37416H(this.generalSection, storageKey2, logDataSections.getFilteringSettings().getFilteringQuality());
                Unit unit3 = Unit.f31232a;
                return;
            case 4:
                m37413E(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2828W3());
                Unit unit4 = Unit.f31232a;
                return;
            case 5:
                m37417I(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2831Z1());
                Unit unit5 = Unit.f31232a;
                return;
            case 6:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2848h2());
                Unit unit6 = Unit.f31232a;
                return;
            case 7:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2844f());
                Unit unit7 = Unit.f31232a;
                return;
            case 8:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2815N());
                Unit unit8 = Unit.f31232a;
                return;
            case 9:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2859z3());
                Unit unit9 = Unit.f31232a;
                return;
            case 10:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2843e4());
                Unit unit10 = Unit.f31232a;
                return;
            case 11:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2846g2());
                Unit unit11 = Unit.f31232a;
                return;
            case 12:
                m37416H(this.generalSection, storageKey2, logDataSections.getProtectionSettings().mo2389w3());
                Unit unit12 = Unit.f31232a;
                return;
            case 13:
                m37414F(this.generalSection, storageKey2, logDataSections.getVpnServiceSettings().mo2513u2());
                Unit unit13 = Unit.f31232a;
                return;
            case 14:
                m37413E(this.generalSection, storageKey2, "private");
                Unit unit14 = Unit.f31232a;
                return;
            case 15:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2842e3());
                Unit unit15 = Unit.f31232a;
                return;
            case 16:
                m37414F(this.generalSection, storageKey2, logDataSections.getProtectionSettings().mo2381d0());
                Unit unit16 = Unit.f31232a;
                return;
            case 17:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2810J3());
                Unit unit17 = Unit.f31232a;
                return;
            case 18:
                m37416H(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2841e());
                Unit unit18 = Unit.f31232a;
                return;
            case 19:
                m37416H(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2823S3());
                Unit unit19 = Unit.f31232a;
                return;
            case 20:
                m37414F(this.generalSection, storageKey2, logDataSections.getAutomationSettings().mo2521N2());
                Unit unit20 = Unit.f31232a;
                return;
            case 21:
                m37413E(this.generalSection, storageKey2, logDataSections.getAutomationSettings().mo2520J());
                Unit unit21 = Unit.f31232a;
                return;
            case 22:
                m37417I(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2809I1());
                Unit unit22 = Unit.f31232a;
                return;
            case 23:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2819P2());
                Unit unit23 = Unit.f31232a;
                return;
            case 24:
                m37413E(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2803C2());
                Unit unit24 = Unit.f31232a;
                return;
            case 25:
                m37416H(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2854q2());
                Unit unit25 = Unit.f31232a;
                return;
            case 26:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2837c1());
                Unit unit26 = Unit.f31232a;
                return;
            case 27:
                m37417I(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2811K2());
                Unit unit27 = Unit.f31232a;
                return;
            case 28:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2833a0());
                Unit unit28 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                m37413E(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2807I());
                Unit unit29 = Unit.f31232a;
                return;
            case 30:
                m37414F(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2857s3());
                Unit unit30 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                m37416H(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2850k2());
                Unit unit31 = Unit.f31232a;
                return;
            case 32:
                m37413E(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2834a2());
                Unit unit32 = Unit.f31232a;
                return;
            case 33:
                m37413E(this.generalSection, storageKey2, "private");
                Unit unit33 = Unit.f31232a;
                return;
            case 34:
                m37418J(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2816N3());
                Unit unit34 = Unit.f31232a;
                return;
            case 35:
                m37416H(this.generalSection, storageKey2, logDataSections.getGeneralSettings().mo2824T2());
                Unit unit35 = Unit.f31232a;
                return;
            case 36:
                m37413E(this.devSection, storageKey2, logDataSections.getDevSettings().mo2531a());
                Unit unit36 = Unit.f31232a;
                return;
            case 37:
                m37414F(this.devSection, storageKey2, logDataSections.getDevSettings().mo2535e());
                Unit unit37 = Unit.f31232a;
                return;
            case 38:
                m37413E(this.devSection, storageKey2, logDataSections.getDevSettings().mo2533c());
                Unit unit38 = Unit.f31232a;
                return;
            case 39:
                m37418J(this.devSection, storageKey2, logDataSections.getDevSettings().mo2534d());
                Unit unit39 = Unit.f31232a;
                return;
            case 40:
                m37414F(this.distributionSection, storageKey2, logDataSections.getDistributionSettings().mo2543e());
                Unit unit40 = Unit.f31232a;
                return;
            case 41:
                m37414F(this.distributionSection, storageKey2, logDataSections.getDistributionSettings().mo2541c());
                Unit unit41 = Unit.f31232a;
                return;
            case 42:
                m37414F(this.distributionSection, storageKey2, logDataSections.getDistributionSettings().mo2539a());
                Unit unit42 = Unit.f31232a;
                return;
            case 43:
                m37414F(this.distributionSection, storageKey2, logDataSections.getDistributionSettings().mo2542d());
                Unit unit43 = Unit.f31232a;
                return;
            case 44:
                m37414F(this.distributionSection, storageKey2, logDataSections.getDistributionSettings().mo2540b());
                Unit unit44 = Unit.f31232a;
                return;
            case 45:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2426F2());
                Unit unit45 = Unit.f31232a;
                return;
            case 46:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2472n3());
                Unit unit46 = Unit.f31232a;
                return;
            case 47:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2450V1());
                Unit unit47 = Unit.f31232a;
                return;
            case 48:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2479s());
                Unit unit48 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2464d1());
                Unit unit49 = Unit.f31232a;
                return;
            case 50:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2475q0());
                Unit unit50 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2461a1());
                Unit unit51 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2468k3());
                Unit unit52 = Unit.f31232a;
                return;
            case 53:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2470n());
                Unit unit53 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2477r());
                Unit unit54 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                m37416H(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2463c0());
                Unit unit55 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_NEWS /* 56 */:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2466e0());
                Unit unit56 = Unit.f31232a;
                return;
            case 57:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2469l0());
                Unit unit57 = Unit.f31232a;
                return;
            case 58:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2473p3());
                Unit unit58 = Unit.f31232a;
                return;
            case 59:
                TreeMap<String, String> treeMap = this.uiSection;
                PromoNotification promoNotificationMo2435M = logDataSections.getUiSettings().mo2435M();
                m37413E(treeMap, storageKey2, promoNotificationMo2435M != null ? promoNotificationMo2435M.name() : null);
                Unit unit59 = Unit.f31232a;
                return;
            case 60:
                TreeMap<String, String> treeMap2 = this.uiSection;
                TrialExpirationNotification trialExpirationNotificationMo2481t1 = logDataSections.getUiSettings().mo2481t1();
                m37413E(treeMap2, storageKey2, trialExpirationNotificationMo2481t1 != null ? this.jsonSerializer.mo13518c(trialExpirationNotificationMo2481t1) : null);
                Unit unit60 = Unit.f31232a;
                return;
            case 61:
                TreeMap<String, String> treeMap3 = this.uiSection;
                LicenseExpirationNotification licenseExpirationNotificationMo2474q = logDataSections.getUiSettings().mo2474q();
                m37413E(treeMap3, storageKey2, licenseExpirationNotificationMo2474q != null ? this.jsonSerializer.mo13518c(licenseExpirationNotificationMo2474q) : null);
                Unit unit61 = Unit.f31232a;
                return;
            case 62:
                TreeMap<String, String> treeMap4 = this.uiSection;
                CallToBuyLicenseNotification callToBuyLicenseNotificationMo2465d3 = logDataSections.getUiSettings().mo2465d3();
                m37413E(treeMap4, storageKey2, callToBuyLicenseNotificationMo2465d3 != null ? this.jsonSerializer.mo13518c(callToBuyLicenseNotificationMo2465d3) : null);
                Unit unit62 = Unit.f31232a;
                return;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                m37413E(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2438N3());
                Unit unit63 = Unit.f31232a;
                return;
            case 64:
                m37415G(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2453X2());
                Unit unit64 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2478r3());
                Unit unit65 = Unit.f31232a;
                return;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2441Q2());
                Unit unit66 = Unit.f31232a;
                return;
            case 67:
                m37414F(this.devSection, storageKey2, logDataSections.getUiSettings().mo2425E0());
                Unit unit67 = Unit.f31232a;
                return;
            case 68:
                m37415G(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2484z1());
                Unit unit68 = Unit.f31232a;
                return;
            case 69:
                m37415G(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2431K());
                Unit unit69 = Unit.f31232a;
                return;
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                m37415G(this.uiSection, storageKey2, logDataSections.getHomeStoryCardsStorage().mo2188a());
                Unit unit70 = Unit.f31232a;
                return;
            case 71:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2467i());
                Unit unit71 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_CRON /* 72 */:
                m37414F(this.uiSection, storageKey2, logDataSections.getUiSettings().mo2440P3());
                Unit unit72 = Unit.f31232a;
                return;
            case 73:
                m37413E(this.filtersSection, storageKey2, m37442x(logDataSections.getFilters()));
                Unit unit73 = Unit.f31232a;
                return;
            case 74:
                m37414F(this.filtersSection, storageKey2, logDataSections.getFilters().mo2755d());
                Unit unit74 = Unit.f31232a;
                return;
            case 75:
                m37415G(this.filtersSection, storageKey2, logDataSections.getFilters().mo2752a());
                Unit unit75 = Unit.f31232a;
                return;
            case 76:
                m37415G(this.filtersSection, storageKey2, logDataSections.getFilters().mo2754c());
                Unit unit76 = Unit.f31232a;
                return;
            case 77:
                m37414F(this.filtersSection, storageKey2, logDataSections.getFilters().mo2760j());
                Unit unit77 = Unit.f31232a;
                return;
            case 78:
                m37413E(this.filtersSection, storageKey2, logDataSections.getFilters().mo2750C3());
                Unit unit78 = Unit.f31232a;
                return;
            case 79:
                m37413E(this.filtersSection, storageKey2, logDataSections.getFilters().mo2761x3());
                Unit unit79 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                m37415G(this.filtersSection, storageKey2, logDataSections.getFilters().mo2748A3());
                Unit unit80 = Unit.f31232a;
                return;
            case 81:
                m37414F(this.filteringSection, storageKey2, logDataSections.getFilteringSettings().mo2741p0());
                Unit unit81 = Unit.f31232a;
                return;
            case 82:
                m37414F(this.filteringSection, storageKey2, logDataSections.getFilteringSettings().mo2745u());
                Unit unit82 = Unit.f31232a;
                return;
            case 83:
                m37414F(this.filteringSection, storageKey2, logDataSections.getFilteringSettings().mo2728j3());
                Unit unit83 = Unit.f31232a;
                return;
            case 84:
                m37414F(this.filteringSection, storageKey2, logDataSections.getFilteringSettings().mo2703T0());
                Unit unit84 = Unit.f31232a;
                return;
            case 85:
                m37418J(this.filteringSection, storageKey2, logDataSections.getFilteringSettings().mo2712Z2());
                Unit unit85 = Unit.f31232a;
                return;
            case 86:
                m37413E(this.filteringSection, storageKey2, m37410B(logDataSections.getPermissions()));
                Unit unit86 = Unit.f31232a;
                return;
            case 87:
                m37414F(this.filteringSection, storageKey2, logDataSections.getFilteringSettings().mo2731k1());
                Unit unit87 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_FTP /* 88 */:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2688I2());
                Unit unit88 = Unit.f31232a;
                return;
            case 89:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2695O0());
                Unit unit89 = Unit.f31232a;
                return;
            case 90:
                m37417I(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2709X0());
                Unit unit90 = Unit.f31232a;
                return;
            case 91:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2681C());
                Unit unit91 = Unit.f31232a;
                return;
            case 92:
                m37417I(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2684H());
                Unit unit92 = Unit.f31232a;
                return;
            case 93:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2706V2());
                Unit unit93 = Unit.f31232a;
                return;
            case 94:
                m37413E(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2744t3());
                Unit unit94 = Unit.f31232a;
                return;
            case 95:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2724h());
                Unit unit95 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_NTP /* 96 */:
                m37413E(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2743t2());
                Unit unit96 = Unit.f31232a;
                return;
            case 97:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2679A3());
                Unit unit97 = Unit.f31232a;
                return;
            case 98:
                m37413E(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2730k0());
                Unit unit98 = Unit.f31232a;
                return;
            case 99:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2747y1());
                Unit unit99 = Unit.f31232a;
                return;
            case 100:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2735m2());
                Unit unit100 = Unit.f31232a;
                return;
            case TypedValues.TYPE_TARGET /* 101 */:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2678A());
                Unit unit101 = Unit.f31232a;
                return;
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2726i0());
                Unit unit102 = Unit.f31232a;
                return;
            case 103:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2683G3());
                Unit unit103 = Unit.f31232a;
                return;
            case 104:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2680B2());
                Unit unit104 = Unit.f31232a;
                return;
            case 105:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2722g1());
                Unit unit105 = Unit.f31232a;
                return;
            case 106:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2716b0());
                Unit unit106 = Unit.f31232a;
                return;
            case 107:
                m37417I(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2742p1());
                Unit unit107 = Unit.f31232a;
                return;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                m37416H(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2734m1());
                Unit unit108 = Unit.f31232a;
                return;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2701S0());
                Unit unit109 = Unit.f31232a;
                return;
            case 110:
                m37417I(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2698Q0());
                Unit unit110 = Unit.f31232a;
                return;
            case 111:
                m37417I(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2737n1());
                Unit unit111 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_ALERT /* 112 */:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2746x0());
                Unit unit112 = Unit.f31232a;
                return;
            case 113:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2686H2());
                Unit unit113 = Unit.f31232a;
                return;
            case 114:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2685H1());
                Unit unit114 = Unit.f31232a;
                return;
            case 115:
                m37414F(this.stealthSection, storageKey2, logDataSections.getFilteringSettings().mo2739o());
                Unit unit115 = Unit.f31232a;
                return;
            case 116:
                m37414F(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2199F());
                Unit unit116 = Unit.f31232a;
                return;
            case 117:
                m37416H(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2231v1());
                Unit unit117 = Unit.f31232a;
                return;
            case 118:
                m37414F(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2215T3());
                Unit unit118 = Unit.f31232a;
                return;
            case 119:
                m37414F(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2217V3());
                Unit unit119 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_CLOCK /* 120 */:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2232w2());
                Unit unit120 = Unit.f31232a;
                return;
            case 121:
                m37413E(this.httpsFilteringInfoSection, storageKey2, "obsolete");
                Unit unit121 = Unit.f31232a;
                return;
            case 122:
                m37413E(this.httpsFilteringInfoSection, storageKey2, "obsolete");
                Unit unit122 = Unit.f31232a;
                return;
            case 123:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2197E());
                Unit unit123 = Unit.f31232a;
                return;
            case 124:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2206L3());
                Unit unit124 = Unit.f31232a;
                return;
            case 125:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2220Y3());
                Unit unit125 = Unit.f31232a;
                return;
            case 126:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2223b4());
                Unit unit126 = Unit.f31232a;
                return;
            case 127:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2219X3());
                Unit unit127 = Unit.f31232a;
                return;
            case 128:
                m37415G(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2227f4());
                Unit unit128 = Unit.f31232a;
                return;
            case 129:
                m37414F(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2207M1());
                Unit unit129 = Unit.f31232a;
                return;
            case 130:
                m37414F(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2230o2());
                Unit unit130 = Unit.f31232a;
                return;
            case 131:
                m37414F(this.httpsFilteringInfoSection, storageKey2, logDataSections.getHttpsFilteringInfo().mo2196D3());
                Unit unit131 = Unit.f31232a;
                return;
            case 132:
                m37414F(this.outboundProxySection, storageKey2, logDataSections.getOutboundProxySettings().mo2323f0());
                Unit unit132 = Unit.f31232a;
                return;
            case 133:
                m37413E(this.outboundProxySection, storageKey2, m37444z(logDataSections.getOutboundProxySettings()));
                Unit unit133 = Unit.f31232a;
                return;
            case 134:
                m37417I(this.outboundProxySection, storageKey2, logDataSections.getOutboundProxySettings().mo2331v2());
                Unit unit134 = Unit.f31232a;
                return;
            case 135:
                m37413E(this.outboundProxySection, storageKey2, m37411C(logDataSections.getOutboundProxySettings()));
                Unit unit135 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                m37414F(this.outboundProxySection, storageKey2, logDataSections.getOutboundProxySettings().mo2324k());
                Unit unit136 = Unit.f31232a;
                return;
            case 137:
                m37415G(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2390x());
                Unit unit137 = Unit.f31232a;
                return;
            case 138:
                m37414F(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2375Q1());
                Unit unit138 = Unit.f31232a;
                return;
            case 139:
                m37414F(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2374O());
                Unit unit139 = Unit.f31232a;
                return;
            case 140:
                m37417I(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2371K0());
                Unit unit140 = Unit.f31232a;
                return;
            case 141:
                m37417I(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2377V());
                Unit unit141 = Unit.f31232a;
                return;
            case 142:
                m37414F(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2376T1());
                Unit unit142 = Unit.f31232a;
                return;
            case 143:
                m37418J(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2384h3());
                Unit unit143 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
                m37418J(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2383h1());
                Unit unit144 = Unit.f31232a;
                return;
            case 145:
                m37414F(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2365F1());
                Unit unit145 = Unit.f31232a;
                return;
            case 146:
                m37414F(this.protectionSection, storageKey2, logDataSections.getProtectionSettings().mo2386u0());
                Unit unit146 = Unit.f31232a;
                return;
            case 147:
                TreeMap<String, String> treeMap5 = this.protectionSection;
                String strMo2378X = logDataSections.getProtectionSettings().mo2378X();
                m37415G(treeMap5, storageKey2, strMo2378X != null ? m37443y(strMo2378X) : null);
                Unit unit147 = Unit.f31232a;
                return;
            case 148:
                TreeMap<String, String> treeMap6 = this.protectionSection;
                String strMo2373L1 = logDataSections.getProtectionSettings().mo2373L1();
                m37415G(treeMap6, storageKey2, strMo2373L1 != null ? m37443y(strMo2373L1) : null);
                Unit unit148 = Unit.f31232a;
                return;
            case 149:
                TreeMap<String, String> treeMap7 = this.protectionSection;
                String strMo2385s1 = logDataSections.getProtectionSettings().mo2385s1();
                m37415G(treeMap7, storageKey2, strMo2385s1 != null ? m37443y(strMo2385s1) : null);
                Unit unit149 = Unit.f31232a;
                return;
            case 150:
                TreeMap<String, String> treeMap8 = this.protectionSection;
                String strMo2387v0 = logDataSections.getProtectionSettings().mo2387v0();
                m37415G(treeMap8, storageKey2, strMo2387v0 != null ? m37443y(strMo2387v0) : null);
                Unit unit150 = Unit.f31232a;
                return;
            case 151:
                m37414F(this.samsungPayDetectionSection, storageKey2, logDataSections.getSamsungPayDetection().mo2399B0());
                Unit unit151 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
                m37415G(this.conflictsSection, storageKey2, logDataSections.getConflicts().mo2529a());
                Unit unit152 = Unit.f31232a;
                return;
            case 153:
                m37417I(this.vpnServiceSection, storageKey2, logDataSections.getVpnServiceSettings().mo2512m0());
                Unit unit153 = Unit.f31232a;
                return;
            case 154:
                m37413E(this.vpnServiceSection, storageKey2, logDataSections.getVpnServiceSettings().mo2511l2());
                Unit unit154 = Unit.f31232a;
                return;
            case 155:
                m37414F(this.vpnServiceSection, storageKey2, logDataSections.getVpnServiceSettings().mo2509Q());
                Unit unit155 = Unit.f31232a;
                return;
            case 156:
                m37414F(this.vpnServiceSection, storageKey2, logDataSections.getVpnServiceSettings().mo2514v2());
                Unit unit156 = Unit.f31232a;
                return;
            case 157:
                m37414F(this.vpnServiceSection, storageKey2, logDataSections.getVpnServiceSettings().mo2510l());
                Unit unit157 = Unit.f31232a;
                return;
            case 158:
                m37413E(this.vpnServiceSection, storageKey2, logDataSections.getVpnServiceSettings().mo2518z0());
                Unit unit158 = Unit.f31232a;
                return;
            case 159:
                TreeMap<String, String> treeMap9 = this.providersSection;
                Map<Integer, DnsServerType> mapMo2576w3 = logDataSections.getDnsServersStorage().mo2576w3();
                m37415G(treeMap9, storageKey2, mapMo2576w3 != null ? mapMo2576w3.entrySet() : null);
                Unit unit159 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2621d2());
                Unit unit160 = Unit.f31232a;
                return;
            case 161:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2626i3());
                Unit unit161 = Unit.f31232a;
                return;
            case 162:
                m37417I(this.dnsFilteringSection, storageKey2, logDataSections.getDnsServersStorage().mo2578y3());
                Unit unit162 = Unit.f31232a;
                return;
            case 163:
                m37415G(this.dnsFilteringSection, storageKey2, logDataSections.getDnsServersStorage().mo2573N1());
                Unit unit163 = Unit.f31232a;
                return;
            case 164:
                m37416H(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2619X1());
                Unit unit164 = Unit.f31232a;
                return;
            case 165:
                m37415G(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2593J0());
                Unit unit165 = Unit.f31232a;
                return;
            case 166:
                m37415G(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2597L());
                Unit unit166 = Unit.f31232a;
                return;
            case 167:
                m37416H(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2584A0());
                Unit unit167 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL5 /* 168 */:
                m37415G(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2604P());
                Unit unit168 = Unit.f31232a;
                return;
            case 169:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2633x2());
                Unit unit169 = Unit.f31232a;
                return;
            case 170:
                m37416H(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2594J1());
                Unit unit170 = Unit.f31232a;
                return;
            case 171:
                m37416H(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2627m3());
                Unit unit171 = Unit.f31232a;
                return;
            case 172:
                m37418J(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2631t());
                Unit unit172 = Unit.f31232a;
                return;
            case 173:
                m37418J(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2623f1());
                Unit unit173 = Unit.f31232a;
                return;
            case 174:
                m37413E(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2615W());
                Unit unit174 = Unit.f31232a;
                return;
            case 175:
                m37413E(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2585B());
                Unit unit175 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL6 /* 176 */:
                m37418J(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2617W1());
                Unit unit176 = Unit.f31232a;
                return;
            case 177:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2629r0());
                Unit unit177 = Unit.f31232a;
                return;
            case 178:
                m37415G(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2625i2());
                Unit unit178 = Unit.f31232a;
                return;
            case 179:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2611U());
                Unit unit179 = Unit.f31232a;
                return;
            case 180:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2630r1());
                Unit unit180 = Unit.f31232a;
                return;
            case 181:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2589G());
                Unit unit181 = Unit.f31232a;
                return;
            case 182:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2600M2());
                Unit unit182 = Unit.f31232a;
                return;
            case 183:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2598L2());
                Unit unit183 = Unit.f31232a;
                return;
            case SyslogConstants.LOG_LOCAL7 /* 184 */:
                m37416H(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2586B1());
                Unit unit184 = Unit.f31232a;
                return;
            case 185:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2587E3());
                Unit unit185 = Unit.f31232a;
                return;
            case 186:
                m37414F(this.dnsFilteringSection, storageKey2, logDataSections.getDnsSettings().mo2607R());
                Unit unit186 = Unit.f31232a;
                return;
            case 187:
                m37413E(this.dnsFiltersSection, storageKey2, m37441w(logDataSections.getDnsFilters()));
                Unit unit187 = Unit.f31232a;
                return;
            case 188:
                m37414F(this.dnsFiltersSection, storageKey2, logDataSections.getDnsFilters().mo2552d());
                Unit unit188 = Unit.f31232a;
                return;
            case 189:
                m37415G(this.dnsFiltersSection, storageKey2, logDataSections.getDnsFilters().mo2549a());
                Unit unit189 = Unit.f31232a;
                return;
            case 190:
                m37415G(this.dnsFiltersSection, storageKey2, logDataSections.getDnsFilters().mo2551c());
                Unit unit190 = Unit.f31232a;
                return;
            case 191:
                m37413E(this.extensionsSection, storageKey2, m37409A(logDataSections.getExtensionsSettings()));
                Unit unit191 = Unit.f31232a;
                return;
            case 192:
                m37414F(this.extensionsSection, storageKey2, logDataSections.getExtensionsSettings().mo2657V0());
                Unit unit192 = Unit.f31232a;
                return;
            case 193:
                m37415G(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo42W2());
                Unit unit193 = Unit.f31232a;
                return;
            case 194:
                m37415G(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo38T2());
                Unit unit194 = Unit.f31232a;
                return;
            case 195:
                m37415G(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo37S2());
                Unit unit195 = Unit.f31232a;
                return;
            case 196:
                m37415G(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo36R0());
                Unit unit196 = Unit.f31232a;
                return;
            case 197:
                m37415G(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo39U0());
                Unit unit197 = Unit.f31232a;
                return;
            case 198:
                m37415G(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo33K1());
                Unit unit198 = Unit.f31232a;
                return;
            case 199:
                m37414F(this.statisticsSection, storageKey2, logDataSections.getFilteringLog().mo49z());
                Unit unit199 = Unit.f31232a;
                return;
            case 200:
                m37414F(this.firewallSection, storageKey2, logDataSections.getFirewall().mo2783G2());
                Unit unit200 = Unit.f31232a;
                return;
            case 201:
                m37414F(this.firewallSection, storageKey2, logDataSections.getFirewall().mo2784O1());
                Unit unit201 = Unit.f31232a;
                return;
            case 202:
                m37414F(this.firewallSection, storageKey2, logDataSections.getFirewall().mo2785Y2());
                Unit unit202 = Unit.f31232a;
                return;
            case 203:
                m37413E(this.firewallSection, storageKey2, String.valueOf(logDataSections.getFirewall().mo2793g3()));
                Unit unit203 = Unit.f31232a;
                return;
            case 204:
                m37415G(this.firewallSection, storageKey2, logDataSections.getFirewall().mo2790d3());
                Unit unit204 = Unit.f31232a;
                return;
            case 205:
                m37414F(this.firewallSection, storageKey2, logDataSections.getFirewall().mo2782D2());
                Unit unit205 = Unit.f31232a;
                return;
            case 206:
                m37415G(this.firewallSection, storageKey2, logDataSections.getFirewall().mo2787a3());
                Unit unit206 = Unit.f31232a;
                return;
            case 207:
                TreeMap<String, String> treeMap10 = this.widgetSection;
                Map<Integer, Integer> mapMo2524a = logDataSections.getWidgetSettings().mo2524a();
                m37415G(treeMap10, storageKey2, mapMo2524a != null ? mapMo2524a.entrySet() : null);
                Unit unit207 = Unit.f31232a;
                return;
            case 208:
                m37413E(this.plusSection, storageKey2, m37412D(logDataSections.getPlusSettings()));
                Unit unit208 = Unit.f31232a;
                return;
            case 209:
                m37414F(this.integrationSection, storageKey2, logDataSections.getIntegrationSettings().mo2280b());
                Unit unit209 = Unit.f31232a;
                return;
            case 210:
                m37418J(this.integrationSection, storageKey2, logDataSections.getIntegrationSettings().mo2281c());
                Unit unit210 = Unit.f31232a;
                return;
            case 211:
                m37416H(this.privateBrowserSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2357x1());
                Unit unit211 = Unit.f31232a;
                return;
            case 212:
                m37414F(this.protectionSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2355o0());
                Unit unit212 = Unit.f31232a;
                return;
            case 213:
                m37414F(this.protectionSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2353f3());
                Unit unit213 = Unit.f31232a;
                return;
            case 214:
                m37414F(this.protectionSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2354g());
                Unit unit214 = Unit.f31232a;
                return;
            case 215:
                m37414F(this.protectionSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2352S1());
                Unit unit215 = Unit.f31232a;
                return;
            case 216:
                m37417I(this.protectionSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2356v3());
                Unit unit216 = Unit.f31232a;
                return;
            case 217:
                m37414F(this.protectionSection, storageKey2, logDataSections.getPrivateBrowserSettings().mo2344A2());
                break;
            case 218:
            case 219:
            case 220:
            case 221:
            case 222:
            case 223:
            case 224:
            case 225:
            case 226:
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Unit unit217 = Unit.f31232a;
    }

    /* JADX INFO: renamed from: w */
    public final String m37441w(DnsFiltersStorage dnsFiltersStorage) {
        List<DnsFilterMeta> listMo2553e = dnsFiltersStorage.mo2553e();
        if (listMo2553e == null) {
            return "Dns filters meta list is null";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo2553e, 10)), 16));
        for (Object obj : listMo2553e) {
            linkedHashMap.put(Integer.valueOf(((DnsFilterMeta) obj).getId()), obj);
        }
        List<Filter2> listMo2550b = dnsFiltersStorage.mo2550b();
        if (listMo2550b == null) {
            return "Dns filters list is null";
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo2550b, 10));
        for (Filter2 filter2 : listMo2550b) {
            DnsFilterMeta dnsFilterMeta = (DnsFilterMeta) linkedHashMap.get(Integer.valueOf(filter2.getId()));
            arrayList.add(dnsFilterMeta != null ? "dnsFilter: " + filter2 + ", enabled: " + dnsFilterMeta.getEnabled() : null);
        }
        return arrayList.toString();
    }

    /* JADX INFO: renamed from: x */
    public final String m37442x(FiltersStorage filtersStorage) {
        List<FilterMeta> listMo2756e = filtersStorage.mo2756e();
        if (listMo2756e == null) {
            return "Meta list is null";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo2756e, 10)), 16));
        for (Object obj : listMo2756e) {
            linkedHashMap.put(Integer.valueOf(((FilterMeta) obj).getId()), obj);
        }
        List<Filter2> listMo2753b = filtersStorage.mo2753b();
        if (listMo2753b == null) {
            return "Filters is list is null";
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Filter2 filter2 : listMo2753b) {
            FilterMeta filterMeta = (FilterMeta) linkedHashMap.get(Integer.valueOf(filter2.getId()));
            if (filterMeta != null) {
                if (filterMeta.getEnabled()) {
                    arrayList.add(filter2 + ", trusted: " + filterMeta.getTrusted());
                } else {
                    arrayList2.add(filter2 + ", trusted: " + filterMeta.getTrusted());
                }
            }
        }
        return "enabled = [\n" + _Collections.m28223u0(arrayList, "\n", null, null, 0, null, null, 62, null) + "\n], disabled = [\n" + _Collections.m28223u0(arrayList2, "\n", null, null, 0, null, null, 62, null) + "\n]";
    }

    /* JADX INFO: renamed from: y */
    public final List<String> m37443y(String str) {
        List listM39811e = CharSequenceExtensions3.m39811e(str, "\n", false, 2, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM39811e) {
            if (!StringsJVM.m8988K((String) obj, "//", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public final String m37444z(OutboundProxySettingsStorage outboundProxySettingsStorage) {
        List<OutboundProxy> listMo2325p2 = outboundProxySettingsStorage.mo2325p2();
        if (listMo2325p2 != null) {
            ArrayList<OutboundProxy> arrayList = new ArrayList(Iterables2.m28635x(listMo2325p2, 10));
            Iterator<T> it = listMo2325p2.iterator();
            while (it.hasNext()) {
                arrayList.add(OutboundProxy.m4529c((OutboundProxy) it.next(), null, null, null, false, 15, null));
            }
            for (OutboundProxy outboundProxy : arrayList) {
                OutboundProxy.Settings settings = outboundProxy.getSettings();
                outboundProxy.m4539l(settings.m4541b((487 & 1) != 0 ? settings.proxyHost : null, (487 & 2) != 0 ? settings.proxyPort : 0, (487 & 4) != 0 ? settings.proxyMode : null, (487 & 8) != 0 ? settings.username : settings.getUsername().length() > 0 ? "private" : "", (487 & 16) != 0 ? settings.password : settings.getPassword().length() > 0 ? "private" : "", (487 & 32) != 0 ? settings.filterDnsRequests : false, (487 & 64) != 0 ? settings.trustAnyCertificate : false, (487 & 128) != 0 ? settings.udpThroughSocks5Enabled : false, (487 & 256) != 0 ? settings.fakeDnsEnabled : false));
            }
            String string = arrayList.toString();
            if (string != null) {
                return string;
            }
        }
        return "no proxies set up";
    }
}
