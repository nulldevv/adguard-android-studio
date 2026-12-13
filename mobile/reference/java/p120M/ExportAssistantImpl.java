package p120M;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p016B5.FileType;
import p020C.Extension;
import p110L.DataKey;
import p110L.DataToImpEx;
import p130N.Manifest_V2;
import p160Q.ImpExDataConverter;
import p170R.AutomationSettingsImpexParamsProvider;
import p180S.ConflictCaseImpexParamsProvider;
import p190T.DnsFilterImpExEntry;
import p190T.DnsFilterMetaImpExEntry;
import p190T.DnsSettingsImpExData;
import p190T.DnsSettingsImpexParamsProvider;
import p200U.ExtensionImpExEntry;
import p200U.ExtensionsSettingsImpExData;
import p200U.ExtensionsSettingsImpexParamsProvider;
import p210V.FilterImpExEntry;
import p210V.FilterMetaImpExEntry;
import p210V.FilteringSettingsImpExData;
import p210V.FilteringSettingsImpexParamsProvider;
import p220W.FilteringLogImpexParamsProvider;
import p230X.FirewallSettingsImpexParamsProvider;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p240Y.HttpsFilteringSettingsImpexParamsProvider;
import p250Z.IntegrationSettingsImpexParamsProvider;
import p261a0.LocalizationSettingsImpexParamsProvider;
import p276b0.OutboundProxySettingsImpexParamsProvider;
import p287c0.PlusSettingsImpexParamsProvider;
import p291c4.SerializedJsonView;
import p305d0.PrivateBrowserImpexParamsProvider;
import p316e0.ProtectionSettingsImpexParamsProvider;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p327f0.SamsungPaySettingsImpexParamsProvider;
import p334f7.Iterables2;
import p334f7._Collections;
import p338g0.SettingsImpexParamsProvider;
import p343g5.FileValidator;
import p349h0.UiSettingsImpexParamsProvider;
import p360i0.VpnSettingsImpexParamsProvider;
import p371j0.ExportState;
import p382k0.TimelineTerminal;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p427o1.DnsFilterWithMeta;
import p438p1.FilterWithMeta;
import p463r4.AndroidZipper;
import p463r4.AndroidZipperFactory;
import p463r4.ZipCompression;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M.d, reason: use source file name */
/* JADX INFO: compiled from: ExportAssistantImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 K2\u00020\u0001:\u0002\u0015;B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u009f\u0001\u0010;\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020?2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b@\u0010AJ/\u0010H\u001a\u00020G2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020=H\u0002¢\u0006\u0004\bH\u0010IJ/\u0010K\u001a\u00020G2\u0006\u0010C\u001a\u00020J2\u0006\u0010E\u001a\u00020D2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010F\u001a\u00020=H\u0002¢\u0006\u0004\bK\u0010LJ'\u0010N\u001a\u00020G2\u0006\u0010C\u001a\u00020M2\u0006\u0010E\u001a\u00020D2\u0006\u0010F\u001a\u00020=H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010UR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010V¨\u0006W"}, m34209d2 = {"LM/d;", "LM/c;", "Ll4/c;", "fsAdapter", "LQ/b;", "converter", "Lr4/b;", "zipperFactory", "LX3/c;", "jsonSerializer", "", "appVersion", "<init>", "(Ll4/c;LQ/b;Lr4/b;LX3/c;Ljava/lang/String;)V", "Landroid/net/Uri;", "uri", "Lk0/b;", "terminal", "LL/d;", "dataToExport", "Lj0/c;", "a", "(Landroid/net/Uri;Lk0/b;LL/d;)Lj0/c;", "Lg0/c;", "settingsImpexParamsProvider", "Lc0/c;", "plusSettingsImpexParamsProvider", "LR/c;", "automationSettingsImpexParamsProvider", "LS/b;", "conflictCaseImpexParamsProvider", "LX/c;", "firewallSettingsImpexParamsProvider", "LY/c;", "httpsFilteringSettingsImpexParamsProvider", "LZ/c;", "integrationSettingsImpexParamsProvider", "La0/c;", "localizationSettingsImpexParamsProvider", "Lb0/c;", "outboundProxySettingsImpexParamsProvider", "Le0/c;", "protectionSettingsImpexParamsProvider", "Lf0/c;", "samsungPaySettingsImpexParamsProvider", "LU/e;", "extensionsSettingsImpexParamsProvider", "LV/e;", "filteringSettingsImpexParamsProvider", "LT/e;", "dnsSettingsImpexParamsProvider", "Lh0/c;", "uiSettingsImpexParamsProvider", "Li0/c;", "vpnSettingsImpexParamsProvider", "Ld0/b;", "privateBrowserImpexParamsProvider", "LW/c;", "filteringLogImpexParamsProvider", "b", "(Lg0/c;Lc0/c;LR/c;LS/b;LX/c;LY/c;LZ/c;La0/c;Lb0/c;Le0/c;Lf0/c;LU/e;LV/e;LT/e;Lh0/c;Li0/c;Ld0/b;LW/c;)LL/d;", "Ll4/e;", "dir", "", "g", "(Landroid/net/Uri;Ll4/e;)Z", "LU/c;", "settings", "LM/d$b;", "jsonSaver", "rootDir", "Le7/E;", "e", "(LU/c;LM/d$b;Ll4/c;Ll4/e;)V", "LV/c;", "f", "(LV/c;LM/d$b;Ll4/c;Ll4/e;)V", "LT/c;", DateTokenConverter.CONVERTER_KEY, "(LT/c;LM/d$b;Ll4/e;)V", "c", "(Lk0/b;)Ljava/lang/String;", "Ll4/c;", "LQ/b;", "Lr4/b;", "LX3/c;", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExportAssistantImpl implements ExportAssistant {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f6694g = LoggerFactory.f756a.m1215b(Reflection.m34216b(ExportAssistantImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ImpExDataConverter converter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String appVersion;

    /* JADX INFO: renamed from: M.d$b */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LM/d$b;", "", "Ll4/c;", "fsAdapter", "Ll4/e;", "rootDir", "LX3/c;", "jsonSerializer", "<init>", "(Ll4/c;Ll4/e;LX3/c;)V", "", "fileName", "LX3/b;", "data", "Le7/E;", "a", "(Ljava/lang/String;LX3/b;)V", "Ll4/c;", "b", "Ll4/e;", "c", "LX3/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC9494c fsAdapter;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final InterfaceC9496e rootDir;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final JsonSerializer2 jsonSerializer;

        public b(InterfaceC9494c fsAdapter, InterfaceC9496e rootDir, JsonSerializer2 jsonSerializer) {
            Intrinsics3.m34267g(fsAdapter, "fsAdapter");
            Intrinsics3.m34267g(rootDir, "rootDir");
            Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
            this.fsAdapter = fsAdapter;
            this.rootDir = rootDir;
            this.jsonSerializer = jsonSerializer;
        }

        /* JADX INFO: renamed from: a */
        public final void m7768a(String fileName, JsonSerializable2 data) {
            Intrinsics3.m34267g(fileName, "fileName");
            if (data == null) {
                return;
            }
            String strMo13518c = this.jsonSerializer.mo13518c(data);
            if (strMo13518c == null) {
                strMo13518c = "";
            }
            InterfaceC9496e interfaceC9496eMo34367b = this.rootDir.mo34367b("json");
            this.fsAdapter.mo9409f(interfaceC9496eMo34367b);
            this.fsAdapter.mo9413j(interfaceC9496eMo34367b.mo34367b(fileName + "." + FileType.Json.getExtension()), strMo13518c);
        }
    }

    /* JADX INFO: renamed from: M.d$c */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"M/d$c", "LX3/b;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<DnsFilterImpExEntry> f6703e;

        /* JADX INFO: renamed from: M.d$c$a */
        /* JADX INFO: compiled from: ExportAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "LT/a;", "item", "Le7/E;", "a", "(Lc4/b;LT/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, DnsFilterImpExEntry, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f6704e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m7769a(SerializedJsonView arrayView, DnsFilterImpExEntry item) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                Intrinsics3.m34267g(item, "item");
                arrayView.mo13993a(item);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, DnsFilterImpExEntry dnsFilterImpExEntry) {
                m7769a(serializedJsonView, dnsFilterImpExEntry);
                return Unit.f31232a;
            }
        }

        public c(List<DnsFilterImpExEntry> list) {
            this.f6703e = list;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<DnsFilterImpExEntry> list = this.f6703e;
            if (list != null) {
                view.mo14000h(DataKey.DnsFilters.getIdentifier(), list, a.f6704e);
            }
        }
    }

    /* JADX INFO: renamed from: M.d$d */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"M/d$d", "LX3/b;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FilterImpExEntry> f6705e;

        /* JADX INFO: renamed from: M.d$d$a */
        /* JADX INFO: compiled from: ExportAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "LV/a;", "item", "Le7/E;", "a", "(Lc4/b;LV/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, FilterImpExEntry, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f6706e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m7770a(SerializedJsonView arrayView, FilterImpExEntry item) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                Intrinsics3.m34267g(item, "item");
                arrayView.mo13993a(item);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterImpExEntry filterImpExEntry) {
                m7770a(serializedJsonView, filterImpExEntry);
                return Unit.f31232a;
            }
        }

        public d(List<FilterImpExEntry> list) {
            this.f6705e = list;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<FilterImpExEntry> list = this.f6705e;
            if (list != null) {
                view.mo14000h(DataKey.Filters.getIdentifier(), list, a.f6706e);
            }
        }
    }

    /* JADX INFO: renamed from: M.d$e */
    /* JADX INFO: compiled from: ExportAssistantImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"M/d$e", "LX3/b;", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e implements JsonSerializable2 {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FilterImpExEntry> f6707e;

        /* JADX INFO: renamed from: M.d$e$a */
        /* JADX INFO: compiled from: ExportAssistantImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lc4/b;", "arrayView", "LV/a;", "item", "Le7/E;", "a", "(Lc4/b;LV/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function2<SerializedJsonView, FilterImpExEntry, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f6708e = new a();

            public a() {
                super(2);
            }

            /* JADX INFO: renamed from: a */
            public final void m7771a(SerializedJsonView arrayView, FilterImpExEntry item) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                Intrinsics3.m34267g(item, "item");
                arrayView.mo13993a(item);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(SerializedJsonView serializedJsonView, FilterImpExEntry filterImpExEntry) {
                m7771a(serializedJsonView, filterImpExEntry);
                return Unit.f31232a;
            }
        }

        public e(List<FilterImpExEntry> list) {
            this.f6707e = list;
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            List<FilterImpExEntry> list = this.f6707e;
            if (list != null) {
                view.mo14000h(DataKey.AnnoyancesAndSocialFilters.getIdentifier(), list, a.f6708e);
            }
        }
    }

    public ExportAssistantImpl(InterfaceC9494c fsAdapter, ImpExDataConverter converter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, String appVersion) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(converter, "converter");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(appVersion, "appVersion");
        this.fsAdapter = fsAdapter;
        this.converter = converter;
        this.zipperFactory = zipperFactory;
        this.jsonSerializer = jsonSerializer;
        this.appVersion = appVersion;
    }

    @Override // p120M.ExportAssistant
    /* JADX INFO: renamed from: a */
    public ExportState mo7761a(Uri uri, TimelineTerminal terminal, DataToImpEx dataToExport) {
        Intrinsics3.m34267g(uri, "uri");
        Intrinsics3.m34267g(terminal, "terminal");
        Intrinsics3.m34267g(dataToExport, "dataToExport");
        InterfaceC9496e interfaceC9496eMo34367b = this.fsAdapter.mo9405b().mo34367b("storage_export_" + System.currentTimeMillis());
        if (!this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            this.fsAdapter.mo9409f(interfaceC9496eMo34367b);
        }
        b bVar = new b(this.fsAdapter, interfaceC9496eMo34367b, this.jsonSerializer);
        bVar.m7768a("settings", dataToExport.getSettings());
        bVar.m7768a("plus_settings", dataToExport.getPlusSettings());
        bVar.m7768a("automation_settings", dataToExport.getAutomationSettings());
        bVar.m7768a("conflict_case_settings", dataToExport.getConflictCaseSettings());
        bVar.m7768a("firewall_settings", dataToExport.getFirewallSettings());
        bVar.m7768a("https_filtering_settings", dataToExport.getHttpsFilteringSettings());
        bVar.m7768a("integration_settings", dataToExport.getIntegrationSettings());
        bVar.m7768a("localization_settings", dataToExport.getLocalizationsSettings());
        bVar.m7768a("outbound_proxy_settings", dataToExport.getOutboundProxySettings());
        bVar.m7768a("protection_settings", dataToExport.getProtectionSettings());
        bVar.m7768a("samsung_pay_settings", dataToExport.getSamsungPaySettings());
        m7765e(dataToExport.getExtensionsSettings(), bVar, this.fsAdapter, interfaceC9496eMo34367b);
        m7766f(dataToExport.getFilteringSettings(), bVar, this.fsAdapter, interfaceC9496eMo34367b);
        m7764d(dataToExport.getDnsSettings(), bVar, interfaceC9496eMo34367b);
        bVar.m7768a("ui_settings_settings", dataToExport.getUiSettings());
        bVar.m7768a("vpn_service_settings", dataToExport.getVpnServiceSettings());
        bVar.m7768a("private_browser_settings", dataToExport.getPrivateBrowserSettings());
        bVar.m7768a("filtering_log_settings", dataToExport.getFilteringLogSettings());
        this.fsAdapter.mo9413j(interfaceC9496eMo34367b.mo34367b("Manifest" + FileType.Manifest.getExtensionWithDot()), m7763c(terminal));
        boolean zM7767g = m7767g(uri, interfaceC9496eMo34367b);
        this.fsAdapter.mo9416m(interfaceC9496eMo34367b);
        return zM7767g ? ExportState.c.f35987b : ExportState.a.f35986b;
    }

    @Override // p120M.ExportAssistant
    /* JADX INFO: renamed from: b */
    public DataToImpEx mo7762b(SettingsImpexParamsProvider settingsImpexParamsProvider, PlusSettingsImpexParamsProvider plusSettingsImpexParamsProvider, AutomationSettingsImpexParamsProvider automationSettingsImpexParamsProvider, ConflictCaseImpexParamsProvider conflictCaseImpexParamsProvider, FirewallSettingsImpexParamsProvider firewallSettingsImpexParamsProvider, HttpsFilteringSettingsImpexParamsProvider httpsFilteringSettingsImpexParamsProvider, IntegrationSettingsImpexParamsProvider integrationSettingsImpexParamsProvider, LocalizationSettingsImpexParamsProvider localizationSettingsImpexParamsProvider, OutboundProxySettingsImpexParamsProvider outboundProxySettingsImpexParamsProvider, ProtectionSettingsImpexParamsProvider protectionSettingsImpexParamsProvider, SamsungPaySettingsImpexParamsProvider samsungPaySettingsImpexParamsProvider, ExtensionsSettingsImpexParamsProvider extensionsSettingsImpexParamsProvider, FilteringSettingsImpexParamsProvider filteringSettingsImpexParamsProvider, DnsSettingsImpexParamsProvider dnsSettingsImpexParamsProvider, UiSettingsImpexParamsProvider uiSettingsImpexParamsProvider, VpnSettingsImpexParamsProvider vpnSettingsImpexParamsProvider, PrivateBrowserImpexParamsProvider privateBrowserImpexParamsProvider, FilteringLogImpexParamsProvider filteringLogImpexParamsProvider) {
        Intrinsics3.m34267g(settingsImpexParamsProvider, "settingsImpexParamsProvider");
        Intrinsics3.m34267g(plusSettingsImpexParamsProvider, "plusSettingsImpexParamsProvider");
        Intrinsics3.m34267g(automationSettingsImpexParamsProvider, "automationSettingsImpexParamsProvider");
        Intrinsics3.m34267g(conflictCaseImpexParamsProvider, "conflictCaseImpexParamsProvider");
        Intrinsics3.m34267g(firewallSettingsImpexParamsProvider, "firewallSettingsImpexParamsProvider");
        Intrinsics3.m34267g(httpsFilteringSettingsImpexParamsProvider, "httpsFilteringSettingsImpexParamsProvider");
        Intrinsics3.m34267g(integrationSettingsImpexParamsProvider, "integrationSettingsImpexParamsProvider");
        Intrinsics3.m34267g(localizationSettingsImpexParamsProvider, "localizationSettingsImpexParamsProvider");
        Intrinsics3.m34267g(outboundProxySettingsImpexParamsProvider, "outboundProxySettingsImpexParamsProvider");
        Intrinsics3.m34267g(protectionSettingsImpexParamsProvider, "protectionSettingsImpexParamsProvider");
        Intrinsics3.m34267g(samsungPaySettingsImpexParamsProvider, "samsungPaySettingsImpexParamsProvider");
        Intrinsics3.m34267g(extensionsSettingsImpexParamsProvider, "extensionsSettingsImpexParamsProvider");
        Intrinsics3.m34267g(filteringSettingsImpexParamsProvider, "filteringSettingsImpexParamsProvider");
        Intrinsics3.m34267g(dnsSettingsImpexParamsProvider, "dnsSettingsImpexParamsProvider");
        Intrinsics3.m34267g(uiSettingsImpexParamsProvider, "uiSettingsImpexParamsProvider");
        Intrinsics3.m34267g(vpnSettingsImpexParamsProvider, "vpnSettingsImpexParamsProvider");
        Intrinsics3.m34267g(privateBrowserImpexParamsProvider, "privateBrowserImpexParamsProvider");
        Intrinsics3.m34267g(filteringLogImpexParamsProvider, "filteringLogImpexParamsProvider");
        DataToImpEx dataToImpEx = new DataToImpEx();
        dataToImpEx.m7287H(settingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7313x(filteringSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7310u(dnsSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7315z(httpsFilteringSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7282C(outboundProxySettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7285F(protectionSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7311v(extensionsSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7314y(firewallSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7286G(samsungPaySettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7309t(conflictCaseImpexParamsProvider.mo1066sb());
        dataToImpEx.m7308s(automationSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7283D(plusSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7280A(integrationSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7281B(localizationSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7288I(uiSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7289J(vpnSettingsImpexParamsProvider.mo1066sb());
        dataToImpEx.m7284E(privateBrowserImpexParamsProvider.mo1066sb());
        dataToImpEx.m7312w(filteringLogImpexParamsProvider.mo1066sb());
        return dataToImpEx;
    }

    /* JADX INFO: renamed from: c */
    public final String m7763c(TimelineTerminal terminal) {
        Manifest_V2 manifest_V2 = new Manifest_V2();
        manifest_V2.m8263i(Integer.valueOf(terminal.getId()));
        manifest_V2.m8265k(this.appVersion);
        manifest_V2.m8262h(new Date());
        manifest_V2.m8264j("Android");
        String strMo13518c = this.jsonSerializer.mo13518c(manifest_V2);
        return strMo13518c == null ? "" : strMo13518c;
    }

    /* JADX INFO: renamed from: d */
    public final void m7764d(DnsSettingsImpExData settings, b jsonSaver, InterfaceC9496e rootDir) {
        Object next;
        String relativePathToFilteringRules;
        jsonSaver.m7768a("dns_settings", settings);
        List<Tuples<DnsFilterWithMeta, String>> listM11162y = settings.m11162y();
        List<DnsFilterImpExEntry> listMo10109a = listM11162y != null ? this.converter.mo10109a(listM11162y) : null;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Tuples<DnsFilterWithMeta, String>> listM11162y2 = settings.m11162y();
        if (listM11162y2 != null) {
            Iterator<T> it = listM11162y2.iterator();
            while (it.hasNext()) {
                Tuples tuples = (Tuples) it.next();
                DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) tuples.m27664a();
                String str = (String) tuples.m27665b();
                if (str == null) {
                    f6694g.error("DNS Filter " + dnsFilterWithMeta.m35470b() + " doesn't have absolute path");
                } else {
                    if (listMo10109a != null) {
                        Iterator<T> it2 = listMo10109a.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            DnsFilterMetaImpExEntry meta = ((DnsFilterImpExEntry) next).getMeta();
                            if (meta != null && meta.getId() == dnsFilterWithMeta.m35470b()) {
                                break;
                            }
                        }
                        DnsFilterImpExEntry dnsFilterImpExEntry = (DnsFilterImpExEntry) next;
                        if (dnsFilterImpExEntry != null && (relativePathToFilteringRules = dnsFilterImpExEntry.getRelativePathToFilteringRules()) != null) {
                            InterfaceC9494c interfaceC9494c = this.fsAdapter;
                            String strMo9419p = interfaceC9494c.mo9419p(interfaceC9494c.mo9414k(str));
                            if (strMo9419p == null) {
                                f6694g.error("DNS Filter " + dnsFilterWithMeta.m35470b() + " has empty content");
                            } else {
                                boolean zMo9413j = this.fsAdapter.mo9413j(rootDir.mo34367b(relativePathToFilteringRules), strMo9419p);
                                if (zMo9413j) {
                                    linkedHashSet.add(Integer.valueOf(dnsFilterWithMeta.m35470b()));
                                } else if (!zMo9413j) {
                                    f6694g.error("Failed to save DNS filters file id " + dnsFilterWithMeta.m35470b() + ", path " + str);
                                }
                            }
                        }
                    }
                    f6694g.error("DNS Filter " + dnsFilterWithMeta.m35470b() + " doesn't have relative path");
                }
            }
        }
        if (listMo10109a != null) {
            for (DnsFilterImpExEntry dnsFilterImpExEntry2 : listMo10109a) {
                DnsFilterMetaImpExEntry meta2 = dnsFilterImpExEntry2.getMeta();
                if (!_Collections.m28197b0(linkedHashSet, meta2 != null ? Integer.valueOf(meta2.getId()) : null)) {
                    dnsFilterImpExEntry2.m11124c(null);
                }
            }
        }
        jsonSaver.m7768a("dns_filters", new c(listMo10109a));
    }

    /* JADX INFO: renamed from: e */
    public final void m7765e(ExtensionsSettingsImpExData settings, b jsonSaver, InterfaceC9494c fsAdapter, InterfaceC9496e rootDir) {
        List<Tuples<ExtensionImpExEntry, Extension>> listM11713b = settings.m11713b();
        if (listM11713b != null) {
            Iterator<T> it = listM11713b.iterator();
            while (it.hasNext()) {
                Tuples tuples = (Tuples) it.next();
                ExtensionImpExEntry extensionImpExEntry = (ExtensionImpExEntry) tuples.m27664a();
                Extension extension = (Extension) tuples.m27665b();
                String pathToJsonMeta = extensionImpExEntry.getPathToJsonMeta();
                if (pathToJsonMeta != null) {
                    InterfaceC9496e interfaceC9496eMo34367b = rootDir.mo34367b(pathToJsonMeta);
                    InterfaceC9496e parent = interfaceC9496eMo34367b.getParent();
                    if (parent != null && !fsAdapter.mo9418o(parent)) {
                        fsAdapter.mo9409f(parent);
                    }
                    fsAdapter.mo9410g(interfaceC9496eMo34367b);
                    fsAdapter.mo9413j(interfaceC9496eMo34367b, extension.getMetaInJson());
                }
                String pathToSource = extensionImpExEntry.getPathToSource();
                if (pathToSource != null) {
                    InterfaceC9496e interfaceC9496eMo34367b2 = rootDir.mo34367b(pathToSource);
                    InterfaceC9496e parent2 = interfaceC9496eMo34367b2.getParent();
                    if (parent2 != null && !fsAdapter.mo9418o(parent2)) {
                        fsAdapter.mo9409f(parent2);
                    }
                    fsAdapter.mo9410g(interfaceC9496eMo34367b2);
                    fsAdapter.mo9413j(interfaceC9496eMo34367b2, extension.getSource());
                }
            }
        }
        jsonSaver.m7768a("extensions_settings", settings);
    }

    /* JADX INFO: renamed from: f */
    public final void m7766f(FilteringSettingsImpExData settings, b jsonSaver, InterfaceC9494c fsAdapter, InterfaceC9496e rootDir) {
        List<FilterImpExEntry> listMo10111c;
        Object next;
        String relativePathToFilteringRules;
        jsonSaver.m7768a("filtering_settings", settings);
        List<Tuples<FilterWithMeta, String>> listM12072x = settings.m12072x();
        List<FilterImpExEntry> listMo10111c2 = listM12072x != null ? this.converter.mo10111c(listM12072x) : null;
        List<FilterWithMeta> listM12055g = settings.m12055g();
        if (listM12055g != null) {
            ImpExDataConverter impExDataConverter = this.converter;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM12055g, 10));
            Iterator<T> it = listM12055g.iterator();
            while (it.hasNext()) {
                arrayList.add(Tuples3.m27680a((FilterWithMeta) it.next(), null));
            }
            listMo10111c = impExDataConverter.mo10111c(arrayList);
        } else {
            listMo10111c = null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<Tuples<FilterWithMeta, String>> listM12072x2 = settings.m12072x();
        if (listM12072x2 != null) {
            Iterator<T> it2 = listM12072x2.iterator();
            while (it2.hasNext()) {
                Tuples tuples = (Tuples) it2.next();
                FilterWithMeta filterWithMeta = (FilterWithMeta) tuples.m27664a();
                String str = (String) tuples.m27665b();
                if (str == null) {
                    f6694g.error("Filter " + filterWithMeta.m37226b() + " doesn't have absolute path");
                } else {
                    if (listMo10111c2 != null) {
                        Iterator<T> it3 = listMo10111c2.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it3.next();
                            FilterMetaImpExEntry meta = ((FilterImpExEntry) next).getMeta();
                            if (meta != null && meta.getId() == filterWithMeta.m37226b()) {
                                break;
                            }
                        }
                        FilterImpExEntry filterImpExEntry = (FilterImpExEntry) next;
                        if (filterImpExEntry != null && (relativePathToFilteringRules = filterImpExEntry.getRelativePathToFilteringRules()) != null) {
                            String strMo9419p = fsAdapter.mo9419p(fsAdapter.mo9414k(str));
                            if (strMo9419p == null) {
                                f6694g.error("Filter " + filterWithMeta.m37226b() + " has empty content");
                            } else {
                                boolean zMo9413j = fsAdapter.mo9413j(rootDir.mo34367b(relativePathToFilteringRules), strMo9419p);
                                if (zMo9413j) {
                                    linkedHashSet.add(Integer.valueOf(filterWithMeta.getFilter().getId()));
                                } else if (!zMo9413j) {
                                    f6694g.error("Failed to save filters file id " + filterWithMeta.m37226b() + ", path " + str);
                                }
                            }
                        }
                    }
                    f6694g.error("Filter " + filterWithMeta.m37226b() + " doesn't have relative path");
                }
            }
        }
        if (listMo10111c2 != null) {
            for (FilterImpExEntry filterImpExEntry2 : listMo10111c2) {
                FilterMetaImpExEntry meta2 = filterImpExEntry2.getMeta();
                if (!_Collections.m28197b0(linkedHashSet, meta2 != null ? Integer.valueOf(meta2.getId()) : null)) {
                    filterImpExEntry2.m12026e(null);
                }
            }
        }
        jsonSaver.m7768a("filters", new d(listMo10111c2));
        jsonSaver.m7768a("annoyances_and_social_filters", new e(listMo10111c));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7767g(Uri uri, InterfaceC9496e dir) {
        try {
            FileValidator.f32340a.m29013a(this.fsAdapter.mo9408e(uri), FileType.Zip.getExtension());
            if (this.fsAdapter.mo9418o(dir)) {
                return AndroidZipper.a.m37737b(this.zipperFactory.mo37738a(this.fsAdapter), dir.mo34366a(), uri, "", ZipCompression.BestCompression, null, 16, null);
            }
            f6694g.warn("Directory to zip doesn't exist, path: " + dir.mo34366a());
            return false;
        } catch (Throwable th) {
            f6694g.error("The error occurred while zipping a cache dir", th);
            return false;
        }
    }
}
