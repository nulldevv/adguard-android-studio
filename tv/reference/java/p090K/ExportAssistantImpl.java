package p090K;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p000A.Extension;
import p081J.DataKey;
import p081J.DataToImpEx;
import p099L.Manifest_V2;
import p108M.ImpExDataConverter;
import p117N.AutomationSettingsImpexParamsProvider;
import p126O.ConflictCaseImpexParamsProvider;
import p135P.DnsFilterImpExEntry;
import p135P.DnsFilterMetaImpExEntry;
import p135P.DnsSettingsImpExData;
import p135P.DnsSettingsImpexParamsProvider;
import p144Q.ExtensionImpExEntry;
import p144Q.ExtensionsSettingsImpExData;
import p144Q.ExtensionsSettingsImpexParamsProvider;
import p153R.FilterImpExEntry;
import p153R.FilterMetaImpExEntry;
import p153R.FilteringSettingsImpExData;
import p153R.FilteringSettingsImpexParamsProvider;
import p162S.FilteringLogImpexParamsProvider;
import p171T.FirewallSettingsImpexParamsProvider;
import p180U.HttpsFilteringSettingsImpexParamsProvider;
import p189V.IntegrationSettingsImpexParamsProvider;
import p198W.LocalizationSettingsImpexParamsProvider;
import p207X.OutboundProxySettingsImpexParamsProvider;
import p216Y.PlusSettingsImpexParamsProvider;
import p225Z.PrivateBrowserImpexParamsProvider;
import p235a0.ProtectionSettingsImpexParamsProvider;
import p238a3.JsonSerializable2;
import p238a3.JsonSerializer2;
import p249b0.SamsungPaySettingsImpexParamsProvider;
import p259c0.SettingsImpexParamsProvider;
import p263c4.FileValidator;
import p280d0.UiSettingsImpexParamsProvider;
import p290e0.VpnSettingsImpexParamsProvider;
import p300f0.ExportState;
import p303f3.SerializedJsonView;
import p310g0.TimelineTerminal;
import p311g1.DnsFilterWithMeta;
import p321h1.FilterWithMeta;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6._Collections;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p453u3.AndroidZipper;
import p453u3.AndroidZipperFactory;
import p453u3.ZipCompression;
import p484x4.FileType;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: K.d, reason: use source file name */
/* JADX INFO: compiled from: ExportAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 K2\u00020\u0001:\u0002;\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u009f\u0001\u0010;\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020?2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ/\u0010H\u001a\u00020G2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020=H\u0002¢\u0006\u0004\bH\u0010IJ/\u0010K\u001a\u00020G2\u0006\u0010C\u001a\u00020J2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020=H\u0002¢\u0006\u0004\bK\u0010LJ'\u0010N\u001a\u00020G2\u0006\u0010C\u001a\u00020M2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020=H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010V¨\u0006W"}, m19802d2 = {"LK/d;", "LK/c;", "Lo3/a;", "fsAdapter", "LM/b;", "converter", "Lu3/b;", "zipperFactory", "La3/c;", "jsonSerializer", "", "appVersion", "<init>", "(Lo3/a;LM/b;Lu3/b;La3/c;Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "Lg0/b;", "terminal", "LJ/c;", "dataToExport", "Lf0/b;", "b", "(Landroid/net/Uri;Lg0/b;LJ/c;)Lf0/b;", "Lc0/b;", "settingsImpexParamsProvider", "LY/b;", "plusSettingsImpexParamsProvider", "LN/b;", "automationSettingsImpexParamsProvider", "LO/a;", "conflictCaseImpexParamsProvider", "LT/b;", "firewallSettingsImpexParamsProvider", "LU/b;", "httpsFilteringSettingsImpexParamsProvider", "LV/b;", "integrationSettingsImpexParamsProvider", "LW/b;", "localizationSettingsImpexParamsProvider", "LX/b;", "outboundProxySettingsImpexParamsProvider", "La0/b;", "protectionSettingsImpexParamsProvider", "Lb0/b;", "samsungPaySettingsImpexParamsProvider", "LQ/d;", "extensionsSettingsImpexParamsProvider", "LR/d;", "filteringSettingsImpexParamsProvider", "LP/d;", "dnsSettingsImpexParamsProvider", "Ld0/b;", "uiSettingsImpexParamsProvider", "Le0/b;", "vpnSettingsImpexParamsProvider", "LZ/a;", "privateBrowserImpexParamsProvider", "LS/c;", "filteringLogImpexParamsProvider", "a", "(Lc0/b;LY/b;LN/b;LO/a;LT/b;LU/b;LV/b;LW/b;LX/b;La0/b;Lb0/b;LQ/d;LR/d;LP/d;Ld0/b;Le0/b;LZ/a;LS/c;)LJ/c;", "Lo3/c;", "dir", "", "g", "(Landroid/net/Uri;Lo3/c;)Z", "LQ/c;", "settings", "LK/d$b;", "jsonSaver", "rootDir", "Lm6/E;", "e", "(LQ/c;LK/d$b;Lo3/a;Lo3/c;)V", "LR/c;", "f", "(LR/c;LK/d$b;Lo3/a;Lo3/c;)V", "LP/c;", DateTokenConverter.CONVERTER_KEY, "(LP/c;LK/d$b;Lo3/c;)V", "c", "(Lg0/b;)Ljava/lang/String;", "Lo3/a;", "LM/b;", "Lu3/b;", "La3/c;", "Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExportAssistantImpl implements ExportAssistant {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f2498g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ExportAssistantImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ImpExDataConverter converter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String appVersion;

    /* JADX INFO: renamed from: K.d$b */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"LK/d$b;", "", "Lo3/a;", "fsAdapter", "Lo3/c;", "rootDir", "La3/c;", "jsonSerializer", "<init>", "(Lo3/a;Lo3/c;La3/c;)V", "", "fileName", "La3/b;", "data", "Lm6/E;", "a", "(Ljava/lang/String;La3/b;)V", "Lo3/a;", "b", "Lo3/c;", "c", "La3/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC6790a fsAdapter;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final InterfaceC6792c rootDir;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final JsonSerializer2 jsonSerializer;

        public b(InterfaceC6790a fsAdapter, InterfaceC6792c rootDir, JsonSerializer2 jsonSerializer) {
            Intrinsics.m19859f(fsAdapter, "fsAdapter");
            Intrinsics.m19859f(rootDir, "rootDir");
            Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
            this.fsAdapter = fsAdapter;
            this.rootDir = rootDir;
            this.jsonSerializer = jsonSerializer;
        }

        /* JADX INFO: renamed from: a */
        public final void m3213a(String fileName, JsonSerializable2 data) {
            Intrinsics.m19859f(fileName, "fileName");
            if (data == null) {
                return;
            }
            String strMo8708c = this.jsonSerializer.mo8708c(data);
            if (strMo8708c == null) {
                strMo8708c = "";
            }
            InterfaceC6792c interfaceC6792cMo22546b = this.rootDir.mo22546b("json");
            this.fsAdapter.mo18829n(interfaceC6792cMo22546b);
            this.fsAdapter.mo18827l(interfaceC6792cMo22546b.mo22546b(fileName + "." + FileType.Json.getExtension()), strMo8708c);
        }
    }

    /* JADX INFO: renamed from: K.d$c */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"K/d$c", "La3/b;", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<DnsFilterImpExEntry> f2507e;

        /* JADX INFO: renamed from: K.d$c$a */
        /* JADX INFO: compiled from: ExportAssistantImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "LP/a;", "item", "Lm6/E;", "a", "(Lf3/b;LP/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, DnsFilterImpExEntry, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2508e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3214a(SerializedJsonView arrayView, DnsFilterImpExEntry item) {
                Intrinsics.m19859f(arrayView, "arrayView");
                Intrinsics.m19859f(item, "item");
                arrayView.mo10249o(item);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, DnsFilterImpExEntry dnsFilterImpExEntry) {
                m3214a(serializedJsonView, dnsFilterImpExEntry);
                return Unit.f18551a;
            }
        }

        public c(List<DnsFilterImpExEntry> list) {
            this.f2507e = list;
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List<DnsFilterImpExEntry> list = this.f2507e;
            if (list != null) {
                view.mo10239e(DataKey.DnsFilters.getIdentifier(), list, a.f2508e);
            }
        }
    }

    /* JADX INFO: renamed from: K.d$d */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"K/d$d", "La3/b;", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FilterImpExEntry> f2509e;

        /* JADX INFO: renamed from: K.d$d$a */
        /* JADX INFO: compiled from: ExportAssistantImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "LR/a;", "item", "Lm6/E;", "a", "(Lf3/b;LR/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, FilterImpExEntry, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2510e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3215a(SerializedJsonView arrayView, FilterImpExEntry item) {
                Intrinsics.m19859f(arrayView, "arrayView");
                Intrinsics.m19859f(item, "item");
                arrayView.mo10249o(item);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, FilterImpExEntry filterImpExEntry) {
                m3215a(serializedJsonView, filterImpExEntry);
                return Unit.f18551a;
            }
        }

        public d(List<FilterImpExEntry> list) {
            this.f2509e = list;
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List<FilterImpExEntry> list = this.f2509e;
            if (list != null) {
                view.mo10239e(DataKey.Filters.getIdentifier(), list, a.f2510e);
            }
        }
    }

    /* JADX INFO: renamed from: K.d$e */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"K/d$e", "La3/b;", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FilterImpExEntry> f2511e;

        /* JADX INFO: renamed from: K.d$e$a */
        /* JADX INFO: compiled from: ExportAssistantImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lf3/b;", "arrayView", "LR/a;", "item", "Lm6/E;", "a", "(Lf3/b;LR/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, FilterImpExEntry, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f2512e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m3216a(SerializedJsonView arrayView, FilterImpExEntry item) {
                Intrinsics.m19859f(arrayView, "arrayView");
                Intrinsics.m19859f(item, "item");
                arrayView.mo10249o(item);
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(SerializedJsonView serializedJsonView, FilterImpExEntry filterImpExEntry) {
                m3216a(serializedJsonView, filterImpExEntry);
                return Unit.f18551a;
            }
        }

        public e(List<FilterImpExEntry> list) {
            this.f2511e = list;
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            List<FilterImpExEntry> list = this.f2511e;
            if (list != null) {
                view.mo10239e(DataKey.AnnoyancesAndSocialFilters.getIdentifier(), list, a.f2512e);
            }
        }
    }

    public ExportAssistantImpl(InterfaceC6790a fsAdapter, ImpExDataConverter converter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, String appVersion) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(converter, "converter");
        Intrinsics.m19859f(zipperFactory, "zipperFactory");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(appVersion, "appVersion");
        this.fsAdapter = fsAdapter;
        this.converter = converter;
        this.zipperFactory = zipperFactory;
        this.jsonSerializer = jsonSerializer;
        this.appVersion = appVersion;
    }

    @Override // p090K.ExportAssistant
    /* JADX INFO: renamed from: a */
    public DataToImpEx mo3206a(SettingsImpexParamsProvider settingsImpexParamsProvider, PlusSettingsImpexParamsProvider plusSettingsImpexParamsProvider, AutomationSettingsImpexParamsProvider automationSettingsImpexParamsProvider, ConflictCaseImpexParamsProvider conflictCaseImpexParamsProvider, FirewallSettingsImpexParamsProvider firewallSettingsImpexParamsProvider, HttpsFilteringSettingsImpexParamsProvider httpsFilteringSettingsImpexParamsProvider, IntegrationSettingsImpexParamsProvider integrationSettingsImpexParamsProvider, LocalizationSettingsImpexParamsProvider localizationSettingsImpexParamsProvider, OutboundProxySettingsImpexParamsProvider outboundProxySettingsImpexParamsProvider, ProtectionSettingsImpexParamsProvider protectionSettingsImpexParamsProvider, SamsungPaySettingsImpexParamsProvider samsungPaySettingsImpexParamsProvider, ExtensionsSettingsImpexParamsProvider extensionsSettingsImpexParamsProvider, FilteringSettingsImpexParamsProvider filteringSettingsImpexParamsProvider, DnsSettingsImpexParamsProvider dnsSettingsImpexParamsProvider, UiSettingsImpexParamsProvider uiSettingsImpexParamsProvider, VpnSettingsImpexParamsProvider vpnSettingsImpexParamsProvider, PrivateBrowserImpexParamsProvider privateBrowserImpexParamsProvider, FilteringLogImpexParamsProvider filteringLogImpexParamsProvider) {
        Intrinsics.m19859f(settingsImpexParamsProvider, "settingsImpexParamsProvider");
        Intrinsics.m19859f(plusSettingsImpexParamsProvider, "plusSettingsImpexParamsProvider");
        Intrinsics.m19859f(automationSettingsImpexParamsProvider, "automationSettingsImpexParamsProvider");
        Intrinsics.m19859f(conflictCaseImpexParamsProvider, "conflictCaseImpexParamsProvider");
        Intrinsics.m19859f(firewallSettingsImpexParamsProvider, "firewallSettingsImpexParamsProvider");
        Intrinsics.m19859f(httpsFilteringSettingsImpexParamsProvider, "httpsFilteringSettingsImpexParamsProvider");
        Intrinsics.m19859f(integrationSettingsImpexParamsProvider, "integrationSettingsImpexParamsProvider");
        Intrinsics.m19859f(localizationSettingsImpexParamsProvider, "localizationSettingsImpexParamsProvider");
        Intrinsics.m19859f(outboundProxySettingsImpexParamsProvider, "outboundProxySettingsImpexParamsProvider");
        Intrinsics.m19859f(protectionSettingsImpexParamsProvider, "protectionSettingsImpexParamsProvider");
        Intrinsics.m19859f(samsungPaySettingsImpexParamsProvider, "samsungPaySettingsImpexParamsProvider");
        Intrinsics.m19859f(extensionsSettingsImpexParamsProvider, "extensionsSettingsImpexParamsProvider");
        Intrinsics.m19859f(filteringSettingsImpexParamsProvider, "filteringSettingsImpexParamsProvider");
        Intrinsics.m19859f(dnsSettingsImpexParamsProvider, "dnsSettingsImpexParamsProvider");
        Intrinsics.m19859f(uiSettingsImpexParamsProvider, "uiSettingsImpexParamsProvider");
        Intrinsics.m19859f(vpnSettingsImpexParamsProvider, "vpnSettingsImpexParamsProvider");
        Intrinsics.m19859f(privateBrowserImpexParamsProvider, "privateBrowserImpexParamsProvider");
        Intrinsics.m19859f(filteringLogImpexParamsProvider, "filteringLogImpexParamsProvider");
        DataToImpEx dataToImpEx = new DataToImpEx();
        dataToImpEx.m2846H(settingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2872x(filteringSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2869u(dnsSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2874z(httpsFilteringSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2841C(outboundProxySettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2844F(protectionSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2870v(extensionsSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2873y(firewallSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2845G(samsungPaySettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2868t(conflictCaseImpexParamsProvider.mo44P1());
        dataToImpEx.m2867s(automationSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2842D(plusSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2839A(integrationSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2840B(localizationSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2847I(uiSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2848J(vpnSettingsImpexParamsProvider.mo44P1());
        dataToImpEx.m2843E(privateBrowserImpexParamsProvider.mo44P1());
        dataToImpEx.m2871w(filteringLogImpexParamsProvider.mo44P1());
        return dataToImpEx;
    }

    @Override // p090K.ExportAssistant
    /* JADX INFO: renamed from: b */
    public ExportState mo3207b(Uri uri, TimelineTerminal terminal, DataToImpEx dataToExport) {
        Intrinsics.m19859f(uri, "uri");
        Intrinsics.m19859f(terminal, "terminal");
        Intrinsics.m19859f(dataToExport, "dataToExport");
        InterfaceC6792c interfaceC6792cMo22546b = this.fsAdapter.mo18807b().mo22546b("storage_export_" + System.currentTimeMillis());
        if (!this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            this.fsAdapter.mo18829n(interfaceC6792cMo22546b);
        }
        b bVar = new b(this.fsAdapter, interfaceC6792cMo22546b, this.jsonSerializer);
        bVar.m3213a("settings", dataToExport.getSettings());
        bVar.m3213a("plus_settings", dataToExport.getPlusSettings());
        bVar.m3213a("automation_settings", dataToExport.getAutomationSettings());
        bVar.m3213a("conflict_case_settings", dataToExport.getConflictCaseSettings());
        bVar.m3213a("firewall_settings", dataToExport.getFirewallSettings());
        bVar.m3213a("https_filtering_settings", dataToExport.getHttpsFilteringSettings());
        bVar.m3213a("integration_settings", dataToExport.getIntegrationSettings());
        bVar.m3213a("localization_settings", dataToExport.getLocalizationsSettings());
        bVar.m3213a("outbound_proxy_settings", dataToExport.getOutboundProxySettings());
        bVar.m3213a("protection_settings", dataToExport.getProtectionSettings());
        bVar.m3213a("samsung_pay_settings", dataToExport.getSamsungPaySettings());
        m3210e(dataToExport.getExtensionsSettings(), bVar, this.fsAdapter, interfaceC6792cMo22546b);
        m3211f(dataToExport.getFilteringSettings(), bVar, this.fsAdapter, interfaceC6792cMo22546b);
        m3209d(dataToExport.getDnsSettings(), bVar, interfaceC6792cMo22546b);
        bVar.m3213a("ui_settings_settings", dataToExport.getUiSettings());
        bVar.m3213a("vpn_service_settings", dataToExport.getVpnServiceSettings());
        bVar.m3213a("private_browser_settings", dataToExport.getPrivateBrowserSettings());
        bVar.m3213a("filtering_log_settings", dataToExport.getFilteringLogSettings());
        this.fsAdapter.mo18827l(interfaceC6792cMo22546b.mo22546b("Manifest" + FileType.Manifest.getExtensionWithDot()), m3208c(terminal));
        boolean zM3212g = m3212g(uri, interfaceC6792cMo22546b);
        this.fsAdapter.mo18828m(interfaceC6792cMo22546b);
        return zM3212g ? ExportState.c.f13130b : ExportState.a.f13129b;
    }

    /* JADX INFO: renamed from: c */
    public final String m3208c(TimelineTerminal terminal) {
        Manifest_V2 manifest_V2 = new Manifest_V2();
        manifest_V2.m3472e(Integer.valueOf(terminal.getId()));
        manifest_V2.m3474g(this.appVersion);
        manifest_V2.m3471d(new Date());
        manifest_V2.m3473f("Android");
        String strMo8708c = this.jsonSerializer.mo8708c(manifest_V2);
        return strMo8708c == null ? "" : strMo8708c;
    }

    /* JADX INFO: renamed from: d */
    public final void m3209d(DnsSettingsImpExData settings, b jsonSaver, InterfaceC6792c rootDir) {
        Object next;
        String relativePathToFilteringRules;
        jsonSaver.m3213a("dns_settings", settings);
        List<Tuples<DnsFilterWithMeta, String>> listM5033y = settings.m5033y();
        List<DnsFilterImpExEntry> listMo3985a = listM5033y != null ? this.converter.mo3985a(listM5033y) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Tuples<DnsFilterWithMeta, String>> listM5033y2 = settings.m5033y();
        if (listM5033y2 != null) {
            Iterator<T> it = listM5033y2.iterator();
            while (it.hasNext()) {
                Tuples tuples = (Tuples) it.next();
                DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) tuples.m21608a();
                String str = (String) tuples.m21609b();
                if (str == null) {
                    f2498g.error("DNS Filter " + dnsFilterWithMeta.m15034b() + " doesn't have absolute path");
                } else {
                    if (listMo3985a != null) {
                        Iterator<T> it2 = listMo3985a.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            DnsFilterMetaImpExEntry meta = ((DnsFilterImpExEntry) next).getMeta();
                            if (meta != null && meta.getId() == dnsFilterWithMeta.m15034b()) {
                                break;
                            }
                        }
                        DnsFilterImpExEntry dnsFilterImpExEntry = (DnsFilterImpExEntry) next;
                        if (dnsFilterImpExEntry != null && (relativePathToFilteringRules = dnsFilterImpExEntry.getRelativePathToFilteringRules()) != null) {
                            InterfaceC6790a interfaceC6790a = this.fsAdapter;
                            String strMo18824g = interfaceC6790a.mo18824g(interfaceC6790a.mo18826j(str));
                            if (strMo18824g == null) {
                                f2498g.error("DNS Filter " + dnsFilterWithMeta.m15034b() + " has empty content");
                            } else {
                                boolean zMo18827l = this.fsAdapter.mo18827l(rootDir.mo22546b(relativePathToFilteringRules), strMo18824g);
                                if (zMo18827l) {
                                    linkedHashSet.add(Integer.valueOf(dnsFilterWithMeta.m15034b()));
                                } else if (!zMo18827l) {
                                    f2498g.error("Failed to save DNS filters file id " + dnsFilterWithMeta.m15034b() + ", path " + str);
                                }
                            }
                        }
                    }
                    f2498g.error("DNS Filter " + dnsFilterWithMeta.m15034b() + " doesn't have relative path");
                }
            }
        }
        if (listMo3985a != null) {
            for (DnsFilterImpExEntry dnsFilterImpExEntry2 : listMo3985a) {
                DnsFilterMetaImpExEntry meta2 = dnsFilterImpExEntry2.getMeta();
                if (!_Collections.m21905b0(linkedHashSet, meta2 != null ? Integer.valueOf(meta2.getId()) : null)) {
                    dnsFilterImpExEntry2.m4995c(null);
                }
            }
        }
        jsonSaver.m3213a("dns_filters", new c(listMo3985a));
    }

    /* JADX INFO: renamed from: e */
    public final void m3210e(ExtensionsSettingsImpExData settings, b jsonSaver, InterfaceC6790a fsAdapter, InterfaceC6792c rootDir) {
        List<Tuples<ExtensionImpExEntry, Extension>> listM5311b = settings.m5311b();
        if (listM5311b != null) {
            Iterator<T> it = listM5311b.iterator();
            while (it.hasNext()) {
                Tuples tuples = (Tuples) it.next();
                ExtensionImpExEntry extensionImpExEntry = (ExtensionImpExEntry) tuples.m21608a();
                Extension extension = (Extension) tuples.m21609b();
                String pathToJsonMeta = extensionImpExEntry.getPathToJsonMeta();
                if (pathToJsonMeta != null) {
                    InterfaceC6792c interfaceC6792cMo22546b = rootDir.mo22546b(pathToJsonMeta);
                    InterfaceC6792c parent = interfaceC6792cMo22546b.getParent();
                    if (parent != null && !fsAdapter.mo18833r(parent)) {
                        fsAdapter.mo18829n(parent);
                    }
                    fsAdapter.mo18825i(interfaceC6792cMo22546b);
                    fsAdapter.mo18827l(interfaceC6792cMo22546b, extension.getMetaInJson());
                }
                String pathToSource = extensionImpExEntry.getPathToSource();
                if (pathToSource != null) {
                    InterfaceC6792c interfaceC6792cMo22546b2 = rootDir.mo22546b(pathToSource);
                    InterfaceC6792c parent2 = interfaceC6792cMo22546b2.getParent();
                    if (parent2 != null && !fsAdapter.mo18833r(parent2)) {
                        fsAdapter.mo18829n(parent2);
                    }
                    fsAdapter.mo18825i(interfaceC6792cMo22546b2);
                    fsAdapter.mo18827l(interfaceC6792cMo22546b2, extension.getSource());
                }
            }
        }
        jsonSaver.m3213a("extensions_settings", settings);
    }

    /* JADX INFO: renamed from: f */
    public final void m3211f(FilteringSettingsImpExData settings, b jsonSaver, InterfaceC6790a fsAdapter, InterfaceC6792c rootDir) {
        List<FilterImpExEntry> listMo3986b;
        Object next;
        String relativePathToFilteringRules;
        jsonSaver.m3213a("filtering_settings", settings);
        List<Tuples<FilterWithMeta, String>> listM5681x = settings.m5681x();
        List<FilterImpExEntry> listMo3986b2 = listM5681x != null ? this.converter.mo3986b(listM5681x) : null;
        List<FilterWithMeta> listM5664g = settings.m5664g();
        if (listM5664g != null) {
            ImpExDataConverter impExDataConverter = this.converter;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM5664g, 10));
            Iterator<T> it = listM5664g.iterator();
            while (it.hasNext()) {
                arrayList.add(Tuples3.m21624a((FilterWithMeta) it.next(), null));
            }
            listMo3986b = impExDataConverter.mo3986b(arrayList);
        } else {
            listMo3986b = null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Tuples<FilterWithMeta, String>> listM5681x2 = settings.m5681x();
        if (listM5681x2 != null) {
            Iterator<T> it2 = listM5681x2.iterator();
            while (it2.hasNext()) {
                Tuples tuples = (Tuples) it2.next();
                FilterWithMeta filterWithMeta = (FilterWithMeta) tuples.m21608a();
                String str = (String) tuples.m21609b();
                if (str == null) {
                    f2498g.error("Filter " + filterWithMeta.m15353b() + " doesn't have absolute path");
                } else {
                    if (listMo3986b2 != null) {
                        Iterator<T> it3 = listMo3986b2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            FilterMetaImpExEntry meta = ((FilterImpExEntry) next).getMeta();
                            if (meta != null && meta.getId() == filterWithMeta.m15353b()) {
                                break;
                            }
                        }
                        FilterImpExEntry filterImpExEntry = (FilterImpExEntry) next;
                        if (filterImpExEntry != null && (relativePathToFilteringRules = filterImpExEntry.getRelativePathToFilteringRules()) != null) {
                            String strMo18824g = fsAdapter.mo18824g(fsAdapter.mo18826j(str));
                            if (strMo18824g == null) {
                                f2498g.error("Filter " + filterWithMeta.m15353b() + " has empty content");
                            } else {
                                boolean zMo18827l = fsAdapter.mo18827l(rootDir.mo22546b(relativePathToFilteringRules), strMo18824g);
                                if (zMo18827l) {
                                    linkedHashSet.add(Integer.valueOf(filterWithMeta.getFilter().getId()));
                                } else if (!zMo18827l) {
                                    f2498g.error("Failed to save filters file id " + filterWithMeta.m15353b() + ", path " + str);
                                }
                            }
                        }
                    }
                    f2498g.error("Filter " + filterWithMeta.m15353b() + " doesn't have relative path");
                }
            }
        }
        if (listMo3986b2 != null) {
            for (FilterImpExEntry filterImpExEntry2 : listMo3986b2) {
                FilterMetaImpExEntry meta2 = filterImpExEntry2.getMeta();
                if (!_Collections.m21905b0(linkedHashSet, meta2 != null ? Integer.valueOf(meta2.getId()) : null)) {
                    filterImpExEntry2.m5635e(null);
                }
            }
        }
        jsonSaver.m3213a("filters", new d(listMo3986b2));
        jsonSaver.m3213a("annoyances_and_social_filters", new e(listMo3986b));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m3212g(Uri uri, InterfaceC6792c dir) {
        try {
            FileValidator.f8511a.m10253a(this.fsAdapter.mo18811f(uri), FileType.Zip.getExtension());
            if (this.fsAdapter.mo18833r(dir)) {
                return AndroidZipper.a.m25106b(this.zipperFactory.mo25107a(this.fsAdapter), dir.mo22545a(), uri, "", ZipCompression.BestCompression, null, 16, null);
            }
            f2498g.warn("Directory to zip doesn't exist, path: " + dir.mo22545a());
            return false;
        } catch (Throwable th) {
            f2498g.error("The error occurred while zipping a cache dir", th);
            return false;
        }
    }
}
