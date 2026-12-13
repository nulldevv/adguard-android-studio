package p120M;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.management.https.HttpsFilteringMode;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.android.storage.DatePeriod;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p020C.Extension;
import p030D.FilteringDataResolver;
import p042E1.AutomationSettingsStorage;
import p042E1.ConflictCaseSettingsStorage;
import p042E1.DistributionSettingsStorage;
import p042E1.DnsFiltersStorage;
import p042E1.DnsSettingsStorage;
import p042E1.ExtensionsSettingsStorage;
import p042E1.FilteringPermissionsStorage;
import p042E1.FilteringSettingsStorage;
import p042E1.FiltersStorage;
import p042E1.FirewallSettingsStorage;
import p042E1.GeneralSettingsStorage;
import p042E1.HttpsFilteringSettingsStorage;
import p042E1.IntegrationSettingsStorage;
import p042E1.LocalizationSettingsStorage;
import p042E1.OutboundProxySettingsStorage;
import p042E1.PlusSettingsStorage;
import p042E1.PrivateBrowserSettingsStorage;
import p042E1.ProtectionSettingsStorage;
import p042E1.SamsungPaySettingsStorage;
import p042E1.StorageFactory;
import p042E1.UiSettingsStorage;
import p042E1.VpnServiceSettingsStorage;
import p060G.FilterEventType;
import p060G.FilterRequestOrigin;
import p060G.FilterRequestType;
import p074H3.DnsServersStorage;
import p110L.CurrentImpExMigrationFileLayout;
import p110L.DataToImpEx;
import p110L.ImpExMigrationStorage;
import p110L.LegacyImpExStoragePaths;
import p131N0.PlusState;
import p160Q.ImpExDataConverter;
import p170R.AutomationSettingsImpExData;
import p170R.AutomationSettingsImpexParamsApplier;
import p180S.ConflictCaseImpexParamsApplier;
import p180S.ConflictCaseSettingsImpExData;
import p190T.DnsSettingsImpExData;
import p190T.DnsSettingsImpexParamsApplier;
import p200U.ExtensionsSettingsImpExData;
import p200U.ExtensionsSettingsImpexParamsApplier;
import p210V.FilteringSettingsImpExData;
import p210V.FilteringSettingsImpexParamsApplier;
import p220W.FilteringLogImpExData;
import p220W.FilteringLogImpexParamsApplier;
import p230X.FirewallSettingsImpExData;
import p230X.FirewallSettingsImpexParamsApplier;
import p234X3.JsonSerializer2;
import p240Y.HttpsFilteringSettingsImpExData;
import p240Y.HttpsFilteringSettingsImpexParamsApplier;
import p250Z.IntegrationSettingsImpExData;
import p250Z.IntegrationSettingsImpexParamsApplier;
import p261a0.LocalizationSettingsImpExData;
import p261a0.LocalizationSettingsImpexParamsApplier;
import p276b0.OutboundProxySettingsImpExData;
import p276b0.OutboundProxySettingsImpexParamsApplier;
import p287c0.PlusSettingsImpExData;
import p287c0.PlusSettingsImpexParamsApplier;
import p291c4.DeserializedJsonView;
import p305d0.PrivateBrowserImpexParamsApplier;
import p305d0.PrivateBrowserSettingsImpExData;
import p308d3.ResourceType;
import p316e0.ProtectionSettingsImpExData;
import p316e0.ProtectionSettingsImpexParamsApplier;
import p323e7.Tuples;
import p323e7.Tuples3;
import p327f0.SamsungPaySettingsImpExData;
import p327f0.SamsungPaySettingsImpexParamsApplier;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p334f7._Collections;
import p338g0.SettingsImpExData;
import p338g0.SettingsImpexParamsApplier;
import p349h0.UiSettingsImpExData;
import p349h0.UiSettingsImpexParamsApplier;
import p360i0.VpnSettingsImpExData;
import p360i0.VpnSettingsImpexParamsApplier;
import p372j1.UiSettingsDataResolver;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p427o1.DnsFilterMeta;
import p427o1.DnsFilterWithMeta;
import p430o4.PreferencesAdapter;
import p430o4.PreferencesInfoFactory;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p459r0.AppMigrationAdapterFactory;
import p546z1.ExtensionInfo;
import p546z1.PersistentFilteringPermissionsBundle;
import p546z1.StorageKey2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M.f, reason: use source file name */
/* JADX INFO: compiled from: ImportAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000ö\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 q2\u00020\u0001:\u0001\u0013B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J§\u0001\u0010;\u001a\u00020:2\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<J#\u0010A\u001a\u00020:*\u00020\u00122\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0002¢\u0006\u0004\bA\u0010BJ\u001b\u0010E\u001a\u00020:*\u00020\u00122\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u001b\u0010I\u001a\u00020:*\u00020\u00122\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ\u001b\u0010M\u001a\u00020:*\u00020\u00122\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bM\u0010NJ\u001b\u0010Q\u001a\u00020:*\u00020\u00122\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ#\u0010W\u001a\u00020:*\u00020\u00122\u0006\u0010T\u001a\u00020S2\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bW\u0010XJ\u001b\u0010[\u001a\u00020:*\u00020\u00122\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b[\u0010\\J\u001b\u0010_\u001a\u00020:*\u00020\u00122\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u001b\u0010c\u001a\u00020:*\u00020\u00122\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u001b\u0010g\u001a\u00020:*\u00020\u00122\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bg\u0010hJ\u001b\u0010k\u001a\u00020:*\u00020\u00122\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ#\u0010q\u001a\u00020:*\u00020\u00122\u0006\u0010n\u001a\u00020m2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0004\bq\u0010rJ3\u0010w\u001a\u00020:*\u00020\u00122\u0006\u0010t\u001a\u00020s2\u0006\u0010v\u001a\u00020u2\u0006\u0010p\u001a\u00020o2\u0006\u0010V\u001a\u00020UH\u0002¢\u0006\u0004\bw\u0010xJ4\u0010\u007f\u001a\u00020:*\u00020\u00122\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{2\u0006\u0010~\u001a\u00020}2\u0006\u0010p\u001a\u00020oH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J \u0010\u0083\u0001\u001a\u00020:*\u00020\u00122\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J \u0010\u0087\u0001\u001a\u00020:*\u00020\u00122\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J \u0010\u008b\u0001\u001a\u00020:*\u00020\u00122\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J+\u0010\u0091\u0001\u001a\f\u0012\u0005\u0012\u00030\u0090\u0001\u0018\u00010\u008f\u0001*\u00030\u0089\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J \u0010\u0095\u0001\u001a\u00020:*\u00020\u00122\b\u0010\u0094\u0001\u001a\u00030\u0093\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0097\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b;\u0010\u0098\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u009b\u0001R\u0015\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010\u009c\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u009d\u0001¨\u0006\u009e\u0001"}, m34209d2 = {"LM/f;", "LM/e;", "Lo4/d;", "preferencesInfoFactory", "LQ/b;", "converter", "LE1/U;", "storageFactory", "LD/d;", "filteringDataResolver", "Lj1/a;", "uiSettingsDataResolver", "LX3/c;", "jsonSerializer", "<init>", "(Lo4/d;LQ/b;LE1/U;LD/d;Lj1/a;LX3/c;)V", "LL/j;", "impexStorage", "LL/d;", "a", "(LL/j;)LL/d;", "data", "Lg0/b;", "settingsImpexParamsApplier", "Lc0/b;", "plusSettingsImpexParamsApplier", "LR/b;", "automationSettingsImpexParamsApplier", "LS/a;", "conflictCaseImpexParamsApplier", "LX/b;", "firewallSettingsImpexParamsApplier", "LY/b;", "httpsFilteringSettingsImpexParamsApplier", "LZ/b;", "integrationSettingsImpexParamsApplier", "La0/b;", "localizationSettingsImpexParamsApplier", "Lb0/b;", "outboundProxySettingsImpexParamsApplier", "Le0/b;", "protectionSettingsImpexParamsApplier", "Lf0/b;", "samsungPaySettingsImpexParamsApplier", "LU/d;", "extensionsSettingsImpexParamsApplier", "LV/d;", "filteringSettingsImpexParamsApplier", "LT/d;", "dnsSettingsImpexParamsApplier", "Li0/b;", "vpnSettingsImpexParamsApplier", "Lh0/b;", "uiSettingsImpexParamsApplier", "Ld0/a;", "privateBrowserImpexParamsApplier", "LW/b;", "filteringLogImpexParamsApplier", "Le7/E;", "b", "(LL/d;Lg0/b;Lc0/b;LR/b;LS/a;LX/b;LY/b;LZ/b;La0/b;Lb0/b;Le0/b;Lf0/b;LU/d;LV/d;LT/d;Li0/b;Lh0/b;Ld0/a;LW/b;)V", "LE1/x;", "generalSettings", "LE1/g;", "distributionSettings", "s", "(LL/d;LE1/x;LE1/g;)V", "LE1/L;", "plusSettingsStorage", "o", "(LL/d;LE1/L;)V", "LE1/a;", "automationSettingsStorage", DateTokenConverter.CONVERTER_KEY, "(LL/d;LE1/a;)V", "LE1/c;", "conflictCaseSettingsStorage", "e", "(LL/d;LE1/c;)V", "LE1/v;", "firewallSettingsStorage", "j", "(LL/d;LE1/v;)V", "LE1/B;", "httpsFilteringSettingsStorage", "LE1/p;", "filteringPermissionsStorage", "k", "(LL/d;LE1/B;LE1/p;)V", "LE1/D;", "integrationSettingsStorage", "l", "(LL/d;LE1/D;)V", "LE1/F;", "localizationSettingsStorage", "m", "(LL/d;LE1/F;)V", "LE1/J;", "outboundProxySettingsStorage", "n", "(LL/d;LE1/J;)V", "LE1/P;", "protectionSettingsStorage", "q", "(LL/d;LE1/P;)V", "LE1/S;", "samsungPaySettingsStorage", "r", "(LL/d;LE1/S;)V", "LE1/n;", "extensionsSettingsStorage", "Ll4/c;", "fsAdapter", "g", "(LL/d;LE1/n;Ll4/c;)V", "LE1/r;", "filteringSettingsStorage", "LE1/t;", "filtersStorage", IntegerTokenConverter.CONVERTER_KEY, "(LL/d;LE1/r;LE1/t;Ll4/c;LE1/p;)V", "LE1/l;", "dnsSettingsStorage", "LE1/i;", "dnsFiltersStorage", "LH3/f;", "dnsServersStorage", "f", "(LL/d;LE1/l;LE1/i;LH3/f;Ll4/c;)V", "LE1/Y;", "vpnServiceSettingsStorage", "u", "(LL/d;LE1/Y;)V", "LE1/W;", "uiSettingsStorage", "t", "(LL/d;LE1/W;)V", "Lo4/b;", "prefsAdapter", "h", "(LL/d;Lo4/b;)V", "Lz1/p;", Action.KEY_ATTRIBUTE, "", "", "v", "(Lo4/b;Lz1/p;)Ljava/util/List;", "LE1/N;", "privateBrowserSettingsStorage", "p", "(LL/d;LE1/N;)V", "Lo4/d;", "LQ/b;", "c", "LE1/U;", "LD/d;", "Lj1/a;", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImportAssistantImpl implements ImportAssistant {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f6710h = LoggerFactory.f756a.m1215b(Reflection.m34216b(ImportAssistant.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesInfoFactory preferencesInfoFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ImpExDataConverter converter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StorageFactory storageFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringDataResolver filteringDataResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final UiSettingsDataResolver uiSettingsDataResolver;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: M.f$b */
    /* JADX INFO: compiled from: ImportAssistantImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ EnumEntries<ResourceType> f6717a = EnumEntries2.m35125a(ResourceType.values());
    }

    /* JADX INFO: renamed from: M.f$c */
    /* JADX INFO: compiled from: ImportAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "json", "", "a", "(Ljava/lang/String;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<String, List<? extends String>> {

        /* JADX INFO: renamed from: M.f$c$a */
        /* JADX INFO: compiled from: ImportAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lc4/a;", "view", "", "", "a", "(Lc4/a;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DeserializedJsonView, List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final a f6719e = new a();

            /* JADX INFO: renamed from: M.f$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportAssistantImpl.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "it", "", "a", "(Lc4/a;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10954a extends Lambda implements Function1<DeserializedJsonView, String> {

                /* JADX INFO: renamed from: e */
                public static final C10954a f6720e = new C10954a();

                public C10954a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(DeserializedJsonView it) {
                    Intrinsics3.m34267g(it, "it");
                    return it.mo13967e();
                }
            }

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final List<String> invoke(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                List listMo13970h = view.mo13970h(C10954a.f6720e);
                if (listMo13970h != null) {
                    return _Collections.m28211i0(listMo13970h);
                }
                return null;
            }
        }

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<String> invoke(String json) {
            Intrinsics3.m34267g(json, "json");
            return (List) ImportAssistantImpl.this.jsonSerializer.mo13516a(json, a.f6719e);
        }
    }

    public ImportAssistantImpl(PreferencesInfoFactory preferencesInfoFactory, ImpExDataConverter converter, StorageFactory storageFactory, FilteringDataResolver filteringDataResolver, UiSettingsDataResolver uiSettingsDataResolver, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(preferencesInfoFactory, "preferencesInfoFactory");
        Intrinsics3.m34267g(converter, "converter");
        Intrinsics3.m34267g(storageFactory, "storageFactory");
        Intrinsics3.m34267g(filteringDataResolver, "filteringDataResolver");
        Intrinsics3.m34267g(uiSettingsDataResolver, "uiSettingsDataResolver");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.preferencesInfoFactory = preferencesInfoFactory;
        this.converter = converter;
        this.storageFactory = storageFactory;
        this.filteringDataResolver = filteringDataResolver;
        this.uiSettingsDataResolver = uiSettingsDataResolver;
        this.jsonSerializer = jsonSerializer;
    }

    @Override // p120M.ImportAssistant
    /* JADX INFO: renamed from: a */
    public DataToImpEx mo7772a(ImpExMigrationStorage impexStorage) {
        Intrinsics3.m34267g(impexStorage, "impexStorage");
        DataToImpEx dataToImpEx = new DataToImpEx();
        AppMigrationAdapterFactory appMigrationAdapterFactoryMo7323b = impexStorage.mo7323b();
        PreferencesAdapter preferencesAdapterMo9080e = appMigrationAdapterFactoryMo7323b.mo9080e(this.preferencesInfoFactory.mo36310a("base"));
        PreferencesAdapter preferencesAdapterMo9080e2 = appMigrationAdapterFactoryMo7323b.mo9080e(this.preferencesInfoFactory.mo36310a("localizations"));
        InterfaceC9494c fsAdapter = appMigrationAdapterFactoryMo7323b.getFsAdapter();
        FilteringPermissionsStorage filteringPermissionsStorageMo2408h = this.storageFactory.mo2408h(preferencesAdapterMo9080e);
        m7790s(dataToImpEx, this.storageFactory.mo2402b(preferencesAdapterMo9080e), this.storageFactory.mo2418r(preferencesAdapterMo9080e));
        m7786o(dataToImpEx, this.storageFactory.mo2406f(preferencesAdapterMo9080e));
        m7775d(dataToImpEx, this.storageFactory.mo2417q(preferencesAdapterMo9080e));
        m7776e(dataToImpEx, this.storageFactory.mo2419s(preferencesAdapterMo9080e));
        m7781j(dataToImpEx, this.storageFactory.mo2409i(preferencesAdapterMo9080e));
        m7782k(dataToImpEx, this.storageFactory.mo2414n(preferencesAdapterMo9080e), filteringPermissionsStorageMo2408h);
        m7783l(dataToImpEx, this.storageFactory.mo2410j(preferencesAdapterMo9080e));
        m7784m(dataToImpEx, this.storageFactory.mo2416p(preferencesAdapterMo9080e2));
        m7785n(dataToImpEx, this.storageFactory.mo2415o(preferencesAdapterMo9080e));
        m7788q(dataToImpEx, this.storageFactory.mo2404d(preferencesAdapterMo9080e, fsAdapter));
        m7789r(dataToImpEx, this.storageFactory.mo2403c(preferencesAdapterMo9080e));
        m7778g(dataToImpEx, this.storageFactory.mo2413m(preferencesAdapterMo9080e, fsAdapter), fsAdapter);
        m7780i(dataToImpEx, this.storageFactory.mo2407g(preferencesAdapterMo9080e), this.storageFactory.mo2401a(preferencesAdapterMo9080e), fsAdapter, filteringPermissionsStorageMo2408h);
        m7777f(dataToImpEx, this.storageFactory.mo2411k(preferencesAdapterMo9080e), this.storageFactory.mo2420t(preferencesAdapterMo9080e), this.storageFactory.mo2422v(preferencesAdapterMo9080e), fsAdapter);
        m7792u(dataToImpEx, this.storageFactory.mo2421u(preferencesAdapterMo9080e));
        m7791t(dataToImpEx, this.storageFactory.mo2405e(preferencesAdapterMo9080e));
        m7787p(dataToImpEx, this.storageFactory.mo2412l(preferencesAdapterMo9080e));
        m7779h(dataToImpEx, preferencesAdapterMo9080e);
        return dataToImpEx;
    }

    @Override // p120M.ImportAssistant
    /* JADX INFO: renamed from: b */
    public void mo7773b(DataToImpEx data, SettingsImpexParamsApplier settingsImpexParamsApplier, PlusSettingsImpexParamsApplier plusSettingsImpexParamsApplier, AutomationSettingsImpexParamsApplier automationSettingsImpexParamsApplier, ConflictCaseImpexParamsApplier conflictCaseImpexParamsApplier, FirewallSettingsImpexParamsApplier firewallSettingsImpexParamsApplier, HttpsFilteringSettingsImpexParamsApplier httpsFilteringSettingsImpexParamsApplier, IntegrationSettingsImpexParamsApplier integrationSettingsImpexParamsApplier, LocalizationSettingsImpexParamsApplier localizationSettingsImpexParamsApplier, OutboundProxySettingsImpexParamsApplier outboundProxySettingsImpexParamsApplier, ProtectionSettingsImpexParamsApplier protectionSettingsImpexParamsApplier, SamsungPaySettingsImpexParamsApplier samsungPaySettingsImpexParamsApplier, ExtensionsSettingsImpexParamsApplier extensionsSettingsImpexParamsApplier, FilteringSettingsImpexParamsApplier filteringSettingsImpexParamsApplier, DnsSettingsImpexParamsApplier dnsSettingsImpexParamsApplier, VpnSettingsImpexParamsApplier vpnSettingsImpexParamsApplier, UiSettingsImpexParamsApplier uiSettingsImpexParamsApplier, PrivateBrowserImpexParamsApplier privateBrowserImpexParamsApplier, FilteringLogImpexParamsApplier filteringLogImpexParamsApplier) {
        Intrinsics3.m34267g(data, "data");
        Intrinsics3.m34267g(settingsImpexParamsApplier, "settingsImpexParamsApplier");
        Intrinsics3.m34267g(plusSettingsImpexParamsApplier, "plusSettingsImpexParamsApplier");
        Intrinsics3.m34267g(automationSettingsImpexParamsApplier, "automationSettingsImpexParamsApplier");
        Intrinsics3.m34267g(conflictCaseImpexParamsApplier, "conflictCaseImpexParamsApplier");
        Intrinsics3.m34267g(firewallSettingsImpexParamsApplier, "firewallSettingsImpexParamsApplier");
        Intrinsics3.m34267g(httpsFilteringSettingsImpexParamsApplier, "httpsFilteringSettingsImpexParamsApplier");
        Intrinsics3.m34267g(integrationSettingsImpexParamsApplier, "integrationSettingsImpexParamsApplier");
        Intrinsics3.m34267g(localizationSettingsImpexParamsApplier, "localizationSettingsImpexParamsApplier");
        Intrinsics3.m34267g(outboundProxySettingsImpexParamsApplier, "outboundProxySettingsImpexParamsApplier");
        Intrinsics3.m34267g(protectionSettingsImpexParamsApplier, "protectionSettingsImpexParamsApplier");
        Intrinsics3.m34267g(samsungPaySettingsImpexParamsApplier, "samsungPaySettingsImpexParamsApplier");
        Intrinsics3.m34267g(extensionsSettingsImpexParamsApplier, "extensionsSettingsImpexParamsApplier");
        Intrinsics3.m34267g(filteringSettingsImpexParamsApplier, "filteringSettingsImpexParamsApplier");
        Intrinsics3.m34267g(dnsSettingsImpexParamsApplier, "dnsSettingsImpexParamsApplier");
        Intrinsics3.m34267g(vpnSettingsImpexParamsApplier, "vpnSettingsImpexParamsApplier");
        Intrinsics3.m34267g(uiSettingsImpexParamsApplier, "uiSettingsImpexParamsApplier");
        Intrinsics3.m34267g(privateBrowserImpexParamsApplier, "privateBrowserImpexParamsApplier");
        Intrinsics3.m34267g(filteringLogImpexParamsApplier, "filteringLogImpexParamsApplier");
        settingsImpexParamsApplier.mo1063nb(data.getSettings());
        plusSettingsImpexParamsApplier.mo1063nb(data.getPlusSettings());
        automationSettingsImpexParamsApplier.mo1063nb(data.getAutomationSettings());
        conflictCaseImpexParamsApplier.mo1063nb(data.getConflictCaseSettings());
        firewallSettingsImpexParamsApplier.mo1063nb(data.getFirewallSettings());
        httpsFilteringSettingsImpexParamsApplier.mo1063nb(data.getHttpsFilteringSettings());
        integrationSettingsImpexParamsApplier.mo1063nb(data.getIntegrationSettings());
        localizationSettingsImpexParamsApplier.mo1063nb(data.getLocalizationsSettings());
        outboundProxySettingsImpexParamsApplier.mo1063nb(data.getOutboundProxySettings());
        protectionSettingsImpexParamsApplier.mo1063nb(data.getProtectionSettings());
        samsungPaySettingsImpexParamsApplier.mo1063nb(data.getSamsungPaySettings());
        extensionsSettingsImpexParamsApplier.mo1063nb(data.getExtensionsSettings());
        filteringSettingsImpexParamsApplier.mo1063nb(data.getFilteringSettings());
        dnsSettingsImpexParamsApplier.mo1063nb(data.getDnsSettings());
        vpnSettingsImpexParamsApplier.mo1063nb(data.getVpnServiceSettings());
        uiSettingsImpexParamsApplier.mo1063nb(data.getUiSettings());
        privateBrowserImpexParamsApplier.mo1063nb(data.getPrivateBrowserSettings());
        filteringLogImpexParamsApplier.mo1063nb(data.getFilteringLogSettings());
    }

    /* JADX INFO: renamed from: d */
    public final void m7775d(DataToImpEx dataToImpEx, AutomationSettingsStorage automationSettingsStorage) {
        dataToImpEx.m7308s(new AutomationSettingsImpExData(automationSettingsStorage.mo2521N2(), automationSettingsStorage.mo2520J()));
    }

    /* JADX INFO: renamed from: e */
    public final void m7776e(DataToImpEx dataToImpEx, ConflictCaseSettingsStorage conflictCaseSettingsStorage) {
        dataToImpEx.m7309t(new ConflictCaseSettingsImpExData(conflictCaseSettingsStorage.mo2529a()));
    }

    /* JADX INFO: renamed from: f */
    public final void m7777f(DataToImpEx dataToImpEx, DnsSettingsStorage dnsSettingsStorage, DnsFiltersStorage dnsFiltersStorage, DnsServersStorage dnsServersStorage, InterfaceC9494c interfaceC9494c) {
        LinkedHashMap linkedHashMap;
        DnsFilterWithMeta dnsFilterWithMeta;
        DnsFilterMeta dnsFilterMeta;
        List<DnsFilterMeta> listMo2553e = dnsFiltersStorage.mo2553e();
        ArrayList arrayList = null;
        if (listMo2553e != null) {
            linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo2553e, 10)), 16));
            for (Object obj : listMo2553e) {
                linkedHashMap.put(Integer.valueOf(((DnsFilterMeta) obj).getId()), obj);
            }
        } else {
            f6710h.error("Failed to get filters meta");
            linkedHashMap = null;
        }
        List<Filter2> listMo2550b = dnsFiltersStorage.mo2550b();
        if (listMo2550b != null) {
            for (Filter2 filter2 : listMo2550b) {
                filter2.m37211o(this.filteringDataResolver.mo1501a(filter2.getGroup()));
            }
            ArrayList<DnsFilterWithMeta> arrayList2 = new ArrayList();
            for (Filter2 filter3 : listMo2550b) {
                if (linkedHashMap == null || (dnsFilterMeta = (DnsFilterMeta) linkedHashMap.get(Integer.valueOf(filter3.getId()))) == null) {
                    f6710h.error("Failed to get DNS filter meta with id " + filter3.getId());
                    dnsFilterWithMeta = null;
                } else {
                    dnsFilterWithMeta = new DnsFilterWithMeta(filter3, dnsFilterMeta);
                }
                if (dnsFilterWithMeta != null) {
                    arrayList2.add(dnsFilterWithMeta);
                }
            }
            arrayList = new ArrayList(Iterables2.m28635x(arrayList2, 10));
            for (DnsFilterWithMeta dnsFilterWithMeta2 : arrayList2) {
                arrayList.add(Tuples3.m27680a(dnsFilterWithMeta2, interfaceC9494c.getVirtualRootDir().mo34367b(CurrentImpExMigrationFileLayout.f6178a.m7276a(dnsFilterWithMeta2.m35470b())).mo34366a()));
            }
        } else {
            f6710h.error("Failed to get DNS filters with paths");
        }
        dataToImpEx.m7310u(new DnsSettingsImpExData(dnsSettingsStorage.mo2621d2(), dnsSettingsStorage.mo2626i3(), dnsServersStorage.mo2578y3(), null, dnsServersStorage.mo2573N1(), dnsServersStorage.mo2576w3(), dnsSettingsStorage.mo2619X1(), dnsSettingsStorage.mo2593J0(), dnsSettingsStorage.mo2597L(), dnsSettingsStorage.mo2604P(), dnsSettingsStorage.mo2633x2(), dnsSettingsStorage.mo2594J1(), dnsSettingsStorage.mo2627m3(), dnsSettingsStorage.mo2631t(), dnsSettingsStorage.mo2623f1(), dnsSettingsStorage.mo2615W(), dnsSettingsStorage.mo2585B(), dnsSettingsStorage.mo2617W1(), dnsFiltersStorage.mo2552d(), dnsFiltersStorage.mo2549a(), dnsFiltersStorage.mo2551c(), dnsSettingsStorage.mo2584A0(), arrayList, dnsSettingsStorage.mo2629r0(), dnsSettingsStorage.mo2611U(), dnsSettingsStorage.mo2630r1(), dnsSettingsStorage.mo2589G(), dnsSettingsStorage.mo2600M2(), dnsSettingsStorage.mo2625i2(), dnsSettingsStorage.mo2598L2(), dnsSettingsStorage.mo2586B1(), dnsSettingsStorage.mo2587E3(), dnsSettingsStorage.mo2607R()));
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0010 A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public final void m7778g(DataToImpEx dataToImpEx, ExtensionsSettingsStorage extensionsSettingsStorage, InterfaceC9494c interfaceC9494c) {
        Tuples tuples;
        List<ExtensionInfo> listMo2661d = extensionsSettingsStorage.mo2661d();
        ArrayList arrayList = null;
        if (listMo2661d != null) {
            ArrayList arrayList2 = new ArrayList();
            for (ExtensionInfo extensionInfo : listMo2661d) {
                CurrentImpExMigrationFileLayout currentImpExMigrationFileLayout = CurrentImpExMigrationFileLayout.f6178a;
                String strM7278c = currentImpExMigrationFileLayout.m7278c(extensionInfo.getMetaPath());
                String strM7279d = currentImpExMigrationFileLayout.m7279d(extensionInfo.getSourcePath());
                LegacyImpExStoragePaths legacyImpExStoragePaths = LegacyImpExStoragePaths.f6215a;
                String strM7328a = legacyImpExStoragePaths.m7328a(extensionInfo.getMetaPath(), extensionInfo.getName());
                String strM7330c = legacyImpExStoragePaths.m7330c(extensionInfo.getSourcePath(), extensionInfo.getName());
                InterfaceC9496e interfaceC9496eMo34367b = interfaceC9494c.getVirtualRootDir().mo34367b(strM7278c);
                InterfaceC9496e interfaceC9496eMo34367b2 = interfaceC9494c.getVirtualRootDir().mo34367b(strM7279d);
                InterfaceC9496e interfaceC9496eMo34367b3 = interfaceC9494c.getVirtualRootDir().mo34367b(strM7328a);
                InterfaceC9496e interfaceC9496eMo34367b4 = interfaceC9494c.getVirtualRootDir().mo34367b(strM7330c);
                String strMo9419p = interfaceC9494c.mo9419p(interfaceC9496eMo34367b);
                if (strMo9419p == null && (strMo9419p = interfaceC9494c.mo9419p(interfaceC9496eMo34367b3)) == null) {
                    f6710h.error("Failed to get meta content " + extensionInfo.getName());
                } else {
                    String strMo9419p2 = interfaceC9494c.mo9419p(interfaceC9496eMo34367b2);
                    if (strMo9419p2 == null && (strMo9419p2 = interfaceC9494c.mo9419p(interfaceC9496eMo34367b4)) == null) {
                        f6710h.error("Failed to get source content " + extensionInfo.getName());
                    } else {
                        Extension extensionMo10110b = this.converter.mo10110b(extensionInfo, strMo9419p2, strMo9419p);
                        if (extensionMo10110b == null) {
                            f6710h.error("Failed to convert userscript " + extensionInfo.getName());
                        } else {
                            tuples = (Tuples) _Collections.m28214l0(this.converter.mo10112d(CollectionsJVM.m28616e(Tuples3.m27680a(extensionMo10110b, extensionInfo.getName()))));
                        }
                        if (tuples != null) {
                            arrayList2.add(tuples);
                        }
                    }
                }
                tuples = null;
                if (tuples != null) {
                    arrayList2.add(tuples);
                }
            }
            arrayList = arrayList2;
        }
        dataToImpEx.m7311v(new ExtensionsSettingsImpExData(extensionsSettingsStorage.mo2657V0(), arrayList));
    }

    /* JADX INFO: renamed from: h */
    public final void m7779h(DataToImpEx dataToImpEx, PreferencesAdapter preferencesAdapter) {
        Set<? extends FilterRequestType> setM28202d1;
        Set<? extends FilterRequestOrigin> setM28202d2;
        Set<? extends FilterEventType> setM28202d3;
        Set<? extends ResourceType> setM28202d4;
        ResourceType next;
        FilteringLogImpExData filteringLogSettings = dataToImpEx.getFilteringLogSettings();
        List<String> listM7793v = m7793v(preferencesAdapter, StorageKey2.FilterRequestsTypes);
        if (listM7793v != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listM7793v.iterator();
            while (it.hasNext()) {
                FilterRequestType filterRequestTypeM3348a = FilterRequestType.INSTANCE.m3348a((String) it.next());
                if (filterRequestTypeM3348a != null) {
                    arrayList.add(filterRequestTypeM3348a);
                }
            }
            setM28202d1 = _Collections.m28202d1(arrayList);
        } else {
            setM28202d1 = null;
        }
        filteringLogSettings.m12788n(setM28202d1);
        FilteringLogImpExData filteringLogSettings2 = dataToImpEx.getFilteringLogSettings();
        List<String> listM7793v2 = m7793v(preferencesAdapter, StorageKey2.FilterRequestsOrigins);
        if (listM7793v2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = listM7793v2.iterator();
            while (it2.hasNext()) {
                FilterRequestOrigin filterRequestOriginM3347a = FilterRequestOrigin.INSTANCE.m3347a((String) it2.next());
                if (filterRequestOriginM3347a != null) {
                    arrayList2.add(filterRequestOriginM3347a);
                }
            }
            setM28202d2 = _Collections.m28202d1(arrayList2);
        } else {
            setM28202d2 = null;
        }
        filteringLogSettings2.m12787m(setM28202d2);
        FilteringLogImpExData filteringLogSettings3 = dataToImpEx.getFilteringLogSettings();
        List<String> listM7793v3 = m7793v(preferencesAdapter, StorageKey2.FilterEventTypes);
        if (listM7793v3 != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it3 = listM7793v3.iterator();
            while (it3.hasNext()) {
                FilterEventType filterEventTypeM3346a = FilterEventType.INSTANCE.m3346a((String) it3.next());
                if (filterEventTypeM3346a != null) {
                    arrayList3.add(filterEventTypeM3346a);
                }
            }
            setM28202d3 = _Collections.m28202d1(arrayList3);
        } else {
            setM28202d3 = null;
        }
        filteringLogSettings3.m12786l(setM28202d3);
        FilteringLogImpExData filteringLogSettings4 = dataToImpEx.getFilteringLogSettings();
        List<String> listM7793v4 = m7793v(preferencesAdapter, StorageKey2.FilterResourceTypes);
        if (listM7793v4 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (String str : listM7793v4) {
                Iterator<ResourceType> it4 = b.f6717a.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!Intrinsics3.m34262b(next.name(), str));
                ResourceType resourceType = next;
                if (resourceType != null) {
                    arrayList4.add(resourceType);
                }
            }
            setM28202d4 = _Collections.m28202d1(arrayList4);
        } else {
            setM28202d4 = null;
        }
        filteringLogSettings4.m12789o(setM28202d4);
        FilteringLogImpExData filteringLogSettings5 = dataToImpEx.getFilteringLogSettings();
        List<String> listM7793v5 = m7793v(preferencesAdapter, StorageKey2.FilterApps);
        filteringLogSettings5.m12784j(listM7793v5 != null ? _Collections.m28202d1(listM7793v5) : null);
        FilteringLogImpExData filteringLogSettings6 = dataToImpEx.getFilteringLogSettings();
        List<String> listM7793v6 = m7793v(preferencesAdapter, StorageKey2.FilterCompanies);
        filteringLogSettings6.m12785k(listM7793v6 != null ? _Collections.m28202d1(listM7793v6) : null);
        dataToImpEx.getFilteringLogSettings().m12790p(preferencesAdapter.mo9397s(StorageKey2.ShowUniqueUrlsOnly, null));
    }

    /* JADX INFO: renamed from: i */
    public final void m7780i(DataToImpEx dataToImpEx, FilteringSettingsStorage filteringSettingsStorage, FiltersStorage filtersStorage, InterfaceC9494c interfaceC9494c, FilteringPermissionsStorage filteringPermissionsStorage) {
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        FilterWithMeta filterWithMeta;
        FilterMeta filterMeta;
        Map mapM28289s;
        FilterWithMeta filterWithMeta2;
        FilterMeta filterMeta2;
        List<PersistentFilteringPermissionsBundle> listMo2673a = filteringPermissionsStorage.mo2673a();
        List<FilterMeta> listMo2756e = filtersStorage.mo2756e();
        Map mapM28289s2 = null;
        if (listMo2756e != null) {
            linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listMo2756e, 10)), 16));
            for (Object obj : listMo2756e) {
                linkedHashMap.put(Integer.valueOf(((FilterMeta) obj).getId()), obj);
            }
        } else {
            f6710h.error("Failed to get filters meta");
            linkedHashMap = null;
        }
        List<Filter2> listMo2753b = filtersStorage.mo2753b();
        if (listMo2753b != null) {
            for (Filter2 filter2 : listMo2753b) {
                filter2.m37211o(this.filteringDataResolver.mo1501a(filter2.getGroup()));
            }
        } else {
            listMo2753b = null;
        }
        boolean z9 = false;
        if (listMo2753b != null && (!listMo2753b.isEmpty())) {
            if (listMo2753b.isEmpty()) {
                z9 = true;
                break;
            }
            Iterator<T> it = listMo2753b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = true;
                    break;
                }
                Filter2 filter3 = (Filter2) it.next();
                if (filter3.getGroup() != FilterGroup.Annoyances && filter3.getGroup() != FilterGroup.Social) {
                    break;
                }
            }
        }
        if (!z9 || listMo2753b == null) {
            arrayList = null;
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Filter2 filter4 : listMo2753b) {
                if (linkedHashMap == null || (filterMeta2 = (FilterMeta) linkedHashMap.get(Integer.valueOf(filter4.getId()))) == null) {
                    f6710h.error("Failed to get annoyances or social filter with meta with id " + filter4.getId());
                    filterWithMeta2 = null;
                } else {
                    filterWithMeta2 = new FilterWithMeta(filter4, filterMeta2);
                }
                if (filterWithMeta2 != null) {
                    arrayList3.add(filterWithMeta2);
                }
            }
            arrayList = arrayList3;
        }
        if (z9) {
            arrayList2 = null;
        } else if (listMo2753b != null) {
            ArrayList<FilterWithMeta> arrayList4 = new ArrayList();
            for (Filter2 filter5 : listMo2753b) {
                if (linkedHashMap == null || (filterMeta = (FilterMeta) linkedHashMap.get(Integer.valueOf(filter5.getId()))) == null) {
                    f6710h.error("Failed to get filter with meta with id " + filter5.getId());
                    filterWithMeta = null;
                } else {
                    filterWithMeta = new FilterWithMeta(filter5, filterMeta);
                }
                if (filterWithMeta != null) {
                    arrayList4.add(filterWithMeta);
                }
            }
            ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(arrayList4, 10));
            for (FilterWithMeta filterWithMeta3 : arrayList4) {
                arrayList5.add(Tuples3.m27680a(filterWithMeta3, interfaceC9494c.getVirtualRootDir().mo34367b(CurrentImpExMigrationFileLayout.f6178a.m7277b(filterWithMeta3.m37226b())).mo34366a()));
            }
            arrayList2 = arrayList5;
        } else {
            f6710h.error("Failed to get filters with paths");
            arrayList2 = null;
        }
        Boolean boolMo2741p0 = filteringSettingsStorage.mo2741p0();
        Boolean boolMo2745u = filteringSettingsStorage.mo2745u();
        Boolean boolMo2728j3 = filteringSettingsStorage.mo2728j3();
        Boolean boolMo2703T0 = filteringSettingsStorage.mo2703T0();
        Boolean boolMo2688I2 = filteringSettingsStorage.mo2688I2();
        Boolean boolMo2695O0 = filteringSettingsStorage.mo2695O0();
        Integer numMo2709X0 = filteringSettingsStorage.mo2709X0();
        Boolean boolMo2681C = filteringSettingsStorage.mo2681C();
        Integer numMo2684H = filteringSettingsStorage.mo2684H();
        Boolean boolMo2706V2 = filteringSettingsStorage.mo2706V2();
        String strMo2744t3 = filteringSettingsStorage.mo2744t3();
        Boolean boolMo2724h = filteringSettingsStorage.mo2724h();
        String strMo2743t2 = filteringSettingsStorage.mo2743t2();
        Boolean boolMo2679A3 = filteringSettingsStorage.mo2679A3();
        String strMo2730k0 = filteringSettingsStorage.mo2730k0();
        Boolean boolMo2747y1 = filteringSettingsStorage.mo2747y1();
        Boolean boolMo2735m2 = filteringSettingsStorage.mo2735m2();
        Boolean boolMo2678A = filteringSettingsStorage.mo2678A();
        Boolean boolMo2726i0 = filteringSettingsStorage.mo2726i0();
        Boolean boolMo2683G3 = filteringSettingsStorage.mo2683G3();
        Boolean boolMo2680B2 = filteringSettingsStorage.mo2680B2();
        Boolean boolMo2722g1 = filteringSettingsStorage.mo2722g1();
        Boolean boolMo2716b0 = filteringSettingsStorage.mo2716b0();
        Integer numMo2742p1 = filteringSettingsStorage.mo2742p1();
        ClientHelloSplitStrategy clientHelloSplitStrategyMo2734m1 = filteringSettingsStorage.mo2734m1();
        Boolean boolMo2701S0 = filteringSettingsStorage.mo2701S0();
        Integer numMo2698Q0 = filteringSettingsStorage.mo2698Q0();
        Integer numMo2737n1 = filteringSettingsStorage.mo2737n1();
        Boolean boolMo2746x0 = filteringSettingsStorage.mo2746x0();
        Boolean boolMo2686H2 = filteringSettingsStorage.mo2686H2();
        Boolean boolMo2685H1 = filteringSettingsStorage.mo2685H1();
        Boolean boolMo2739o = filteringSettingsStorage.mo2739o();
        Boolean boolMo2731k1 = filteringSettingsStorage.mo2731k1();
        if (listMo2673a != null) {
            ArrayList arrayList6 = new ArrayList();
            for (PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle : listMo2673a) {
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                ArrayList arrayList7 = new ArrayList(Iterables2.m28635x(listM40673d, 10));
                Iterator<T> it2 = listM40673d.iterator();
                while (it2.hasNext()) {
                    arrayList7.add(Tuples3.m27680a((String) it2.next(), persistentFilteringPermissionsBundle.getBlockAds()));
                }
                MutableCollections.m28640C(arrayList6, arrayList7);
            }
            mapM28289s = Maps2.m28289s(arrayList6);
        } else {
            mapM28289s = null;
        }
        if (listMo2673a != null) {
            ArrayList arrayList8 = new ArrayList();
            for (PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle2 : listMo2673a) {
                List<String> listM40673d2 = persistentFilteringPermissionsBundle2.m40673d();
                ArrayList arrayList9 = new ArrayList(Iterables2.m28635x(listM40673d2, 10));
                Iterator<T> it3 = listM40673d2.iterator();
                while (it3.hasNext()) {
                    arrayList9.add(Tuples3.m27680a((String) it3.next(), persistentFilteringPermissionsBundle2.getFilterTraffic()));
                }
                MutableCollections.m28640C(arrayList8, arrayList9);
            }
            mapM28289s2 = Maps2.m28289s(arrayList8);
        }
        dataToImpEx.m7313x(new FilteringSettingsImpExData(boolMo2741p0, boolMo2745u, boolMo2728j3, boolMo2703T0, boolMo2688I2, boolMo2695O0, numMo2709X0, boolMo2681C, numMo2684H, boolMo2706V2, strMo2744t3, boolMo2724h, strMo2743t2, boolMo2679A3, strMo2730k0, boolMo2747y1, boolMo2735m2, boolMo2678A, boolMo2726i0, boolMo2683G3, boolMo2680B2, boolMo2722g1, boolMo2716b0, numMo2742p1, clientHelloSplitStrategyMo2734m1, boolMo2701S0, numMo2698Q0, numMo2737n1, boolMo2746x0, boolMo2686H2, boolMo2685H1, boolMo2739o, boolMo2731k1, mapM28289s, mapM28289s2, filtersStorage.mo2755d(), filtersStorage.mo2752a(), filtersStorage.mo2754c(), filtersStorage.mo2760j(), filtersStorage.mo2750C3(), filtersStorage.mo2761x3(), arrayList2, arrayList));
    }

    /* JADX INFO: renamed from: j */
    public final void m7781j(DataToImpEx dataToImpEx, FirewallSettingsStorage firewallSettingsStorage) {
        dataToImpEx.m7314y(new FirewallSettingsImpExData(firewallSettingsStorage.mo2783G2(), firewallSettingsStorage.mo2784O1(), firewallSettingsStorage.mo2785Y2(), firewallSettingsStorage.mo2793g3(), firewallSettingsStorage.mo2790d3(), firewallSettingsStorage.mo2782D2(), firewallSettingsStorage.mo2787a3()));
    }

    /* JADX INFO: renamed from: k */
    public final void m7782k(DataToImpEx dataToImpEx, HttpsFilteringSettingsStorage httpsFilteringSettingsStorage, FilteringPermissionsStorage filteringPermissionsStorage) {
        List<String> list;
        List<String> list2;
        Boolean bool;
        Boolean boolMo2218W3 = httpsFilteringSettingsStorage.mo2218W3();
        Boolean boolMo2199F = httpsFilteringSettingsStorage.mo2199F();
        HttpsFilteringMode httpsFilteringModeMo2231v1 = httpsFilteringSettingsStorage.mo2231v1();
        Boolean boolMo2215T3 = httpsFilteringSettingsStorage.mo2215T3();
        Boolean boolMo2217V3 = httpsFilteringSettingsStorage.mo2217V3();
        List<String> listMo2220Y3 = httpsFilteringSettingsStorage.mo2220Y3();
        List<String> listMo2223b4 = httpsFilteringSettingsStorage.mo2223b4();
        List<String> listMo2232w2 = httpsFilteringSettingsStorage.mo2232w2();
        List<String> listMo2212Q3 = httpsFilteringSettingsStorage.mo2212Q3();
        List<String> listMo2197E = httpsFilteringSettingsStorage.mo2197E();
        List<String> listMo2209N3 = httpsFilteringSettingsStorage.mo2209N3();
        List<String> listMo2219X3 = httpsFilteringSettingsStorage.mo2219X3();
        List<String> listMo2206L3 = httpsFilteringSettingsStorage.mo2206L3();
        List<String> listMo2227f4 = httpsFilteringSettingsStorage.mo2227f4();
        Boolean boolMo2207M1 = httpsFilteringSettingsStorage.mo2207M1();
        Boolean boolMo2230o2 = httpsFilteringSettingsStorage.mo2230o2();
        Boolean boolMo2196D3 = httpsFilteringSettingsStorage.mo2196D3();
        List<PersistentFilteringPermissionsBundle> listMo2673a = filteringPermissionsStorage.mo2673a();
        Map map = null;
        if (listMo2673a != null) {
            bool = boolMo2207M1;
            ArrayList arrayList = new ArrayList();
            Iterator it = listMo2673a.iterator();
            while (it.hasNext()) {
                PersistentFilteringPermissionsBundle persistentFilteringPermissionsBundle = (PersistentFilteringPermissionsBundle) it.next();
                Iterator it2 = it;
                List<String> listM40673d = persistentFilteringPermissionsBundle.m40673d();
                List<String> list3 = listMo2227f4;
                List<String> list4 = listMo2206L3;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM40673d, 10));
                for (Iterator it3 = listM40673d.iterator(); it3.hasNext(); it3 = it3) {
                    arrayList2.add(Tuples3.m27680a((String) it3.next(), persistentFilteringPermissionsBundle.getFilterHttpsTraffic()));
                }
                MutableCollections.m28640C(arrayList, arrayList2);
                it = it2;
                listMo2227f4 = list3;
                listMo2206L3 = list4;
            }
            list = listMo2206L3;
            list2 = listMo2227f4;
            Map mapM28289s = Maps2.m28289s(arrayList);
            if (mapM28289s != null) {
                Set setM28202d1 = _Collections.m28202d1(mapM28289s.values());
                if ((!mapM28289s.isEmpty()) && (!(setM28202d1 instanceof Collection) || !setM28202d1.isEmpty())) {
                    Iterator it4 = setM28202d1.iterator();
                    while (it4.hasNext()) {
                        if (((Boolean) it4.next()) != null) {
                            map = mapM28289s;
                            break;
                        }
                    }
                }
            }
        } else {
            list = listMo2206L3;
            list2 = listMo2227f4;
            bool = boolMo2207M1;
        }
        dataToImpEx.m7315z(new HttpsFilteringSettingsImpExData(boolMo2218W3, boolMo2199F, httpsFilteringModeMo2231v1, boolMo2215T3, boolMo2217V3, listMo2220Y3, listMo2223b4, listMo2232w2, listMo2212Q3, listMo2197E, listMo2209N3, listMo2219X3, list, list2, bool, boolMo2230o2, boolMo2196D3, map));
    }

    /* JADX INFO: renamed from: l */
    public final void m7783l(DataToImpEx dataToImpEx, IntegrationSettingsStorage integrationSettingsStorage) {
        dataToImpEx.m7280A(new IntegrationSettingsImpExData(integrationSettingsStorage.mo2280b()));
    }

    /* JADX INFO: renamed from: m */
    public final void m7784m(DataToImpEx dataToImpEx, LocalizationSettingsStorage localizationSettingsStorage) {
        dataToImpEx.m7281B(new LocalizationSettingsImpExData(localizationSettingsStorage.mo2285X2(), localizationSettingsStorage.mo2289b3()));
    }

    /* JADX INFO: renamed from: n */
    public final void m7785n(DataToImpEx dataToImpEx, OutboundProxySettingsStorage outboundProxySettingsStorage) {
        dataToImpEx.m7282C(new OutboundProxySettingsImpExData(outboundProxySettingsStorage.mo2323f0(), outboundProxySettingsStorage.mo2325p2(), outboundProxySettingsStorage.mo2331v2(), outboundProxySettingsStorage.mo2324k(), outboundProxySettingsStorage.mo2326q2()));
    }

    /* JADX INFO: renamed from: o */
    public final void m7786o(DataToImpEx dataToImpEx, PlusSettingsStorage plusSettingsStorage) {
        PlusState plusStateMo2339b = plusSettingsStorage.mo2339b();
        PlusState.CachedPaid cachedPaid = plusStateMo2339b instanceof PlusState.CachedPaid ? (PlusState.CachedPaid) plusStateMo2339b : null;
        dataToImpEx.m7283D(new PlusSettingsImpExData(cachedPaid != null ? cachedPaid.getLicenseKey() : null));
    }

    /* JADX INFO: renamed from: p */
    public final void m7787p(DataToImpEx dataToImpEx, PrivateBrowserSettingsStorage privateBrowserSettingsStorage) {
        dataToImpEx.m7284E(new PrivateBrowserSettingsImpExData(privateBrowserSettingsStorage.mo2357x1(), privateBrowserSettingsStorage.mo2355o0(), privateBrowserSettingsStorage.mo2353f3(), privateBrowserSettingsStorage.mo2354g(), privateBrowserSettingsStorage.mo2352S1(), privateBrowserSettingsStorage.mo2356v3(), privateBrowserSettingsStorage.mo2344A2()));
    }

    /* JADX INFO: renamed from: q */
    public final void m7788q(DataToImpEx dataToImpEx, ProtectionSettingsStorage protectionSettingsStorage) {
        dataToImpEx.m7285F(new ProtectionSettingsImpExData(protectionSettingsStorage.mo2390x(), protectionSettingsStorage.mo2375Q1(), protectionSettingsStorage.mo2376T1(), protectionSettingsStorage.mo2373L1(), protectionSettingsStorage.mo2385s1(), protectionSettingsStorage.mo2387v0(), protectionSettingsStorage.mo2365F1(), protectionSettingsStorage.mo2386u0(), protectionSettingsStorage.mo2392y0(), protectionSettingsStorage.mo2389w3(), protectionSettingsStorage.mo2384h3(), protectionSettingsStorage.mo2383h1(), protectionSettingsStorage.mo2378X(), protectionSettingsStorage.mo2374O(), protectionSettingsStorage.mo2371K0(), protectionSettingsStorage.mo2377V()));
    }

    /* JADX INFO: renamed from: r */
    public final void m7789r(DataToImpEx dataToImpEx, SamsungPaySettingsStorage samsungPaySettingsStorage) {
        dataToImpEx.m7286G(new SamsungPaySettingsImpExData(samsungPaySettingsStorage.mo2399B0()));
    }

    /* JADX INFO: renamed from: s */
    public final void m7790s(DataToImpEx dataToImpEx, GeneralSettingsStorage generalSettingsStorage, DistributionSettingsStorage distributionSettingsStorage) {
        dataToImpEx.m7287H(new SettingsImpExData(generalSettingsStorage.mo2851l1(), generalSettingsStorage.mo2848h2(), generalSettingsStorage.mo2844f(), generalSettingsStorage.mo2815N(), generalSettingsStorage.mo2859z3(), generalSettingsStorage.mo2843e4(), generalSettingsStorage.mo2846g2(), generalSettingsStorage.mo2818P1(), generalSettingsStorage.mo2842e3(), generalSettingsStorage.mo2810J3(), generalSettingsStorage.mo2841e(), generalSettingsStorage.mo2809I1(), generalSettingsStorage.mo2819P2(), generalSettingsStorage.mo2803C2(), generalSettingsStorage.mo2854q2(), generalSettingsStorage.mo2850k2(), generalSettingsStorage.mo2837c1(), generalSettingsStorage.mo2811K2(), generalSettingsStorage.mo2857s3(), distributionSettingsStorage.mo2540b(), generalSettingsStorage.mo2824T2()));
    }

    /* JADX INFO: renamed from: t */
    public final void m7791t(DataToImpEx dataToImpEx, UiSettingsStorage uiSettingsStorage) {
        ArrayList arrayList;
        DatePeriod datePeriodMo2426F2 = uiSettingsStorage.mo2426F2();
        NetworkTypeForUI networkTypeForUIMo2472n3 = uiSettingsStorage.mo2472n3();
        NetworkTypeForUI networkTypeForUIMo2450V1 = uiSettingsStorage.mo2450V1();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2479s = uiSettingsStorage.mo2479s();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2464d1 = uiSettingsStorage.mo2464d1();
        NetworkTypeForUI networkTypeForUIMo2475q0 = uiSettingsStorage.mo2475q0();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2461a1 = uiSettingsStorage.mo2461a1();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2468k3 = uiSettingsStorage.mo2468k3();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2470n = uiSettingsStorage.mo2470n();
        GroupedStatisticsSortedBy groupedStatisticsSortedByMo2477r = uiSettingsStorage.mo2477r();
        NetworkTypeForUI networkTypeForUIMo2463c0 = uiSettingsStorage.mo2463c0();
        Boolean boolMo2466e0 = uiSettingsStorage.mo2466e0();
        Boolean boolMo2469l0 = uiSettingsStorage.mo2469l0();
        Boolean boolMo2473p3 = uiSettingsStorage.mo2473p3();
        String strMo2438N3 = uiSettingsStorage.mo2438N3();
        Boolean boolMo2441Q2 = uiSettingsStorage.mo2441Q2();
        List<String> listMo2443R3 = uiSettingsStorage.mo2443R3();
        if (listMo2443R3 != null) {
            UiSettingsDataResolver uiSettingsDataResolver = this.uiSettingsDataResolver;
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listMo2443R3, 10));
            Iterator<T> it = listMo2443R3.iterator();
            while (it.hasNext()) {
                arrayList2.add(uiSettingsDataResolver.mo32954a((String) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        dataToImpEx.m7288I(new UiSettingsImpExData(datePeriodMo2426F2, networkTypeForUIMo2472n3, networkTypeForUIMo2450V1, groupedStatisticsSortedByMo2479s, groupedStatisticsSortedByMo2464d1, networkTypeForUIMo2475q0, groupedStatisticsSortedByMo2461a1, groupedStatisticsSortedByMo2468k3, groupedStatisticsSortedByMo2470n, groupedStatisticsSortedByMo2477r, networkTypeForUIMo2463c0, boolMo2466e0, boolMo2469l0, boolMo2473p3, strMo2438N3, boolMo2441Q2, arrayList, uiSettingsStorage.mo2425E0()));
    }

    /* JADX INFO: renamed from: u */
    public final void m7792u(DataToImpEx dataToImpEx, VpnServiceSettingsStorage vpnServiceSettingsStorage) {
        dataToImpEx.m7289J(new VpnSettingsImpExData(vpnServiceSettingsStorage.mo2512m0(), vpnServiceSettingsStorage.mo2511l2(), vpnServiceSettingsStorage.mo2509Q(), vpnServiceSettingsStorage.mo2514v2(), vpnServiceSettingsStorage.mo2510l(), vpnServiceSettingsStorage.mo2518z0(), vpnServiceSettingsStorage.mo2513u2()));
    }

    /* JADX INFO: renamed from: v */
    public final List<String> m7793v(PreferencesAdapter preferencesAdapter, StorageKey2 storageKey2) {
        return (List) preferencesAdapter.mo9381c(storageKey2, null, new c());
    }
}
