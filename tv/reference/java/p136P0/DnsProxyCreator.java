package p136P0;

import android.content.Context;
import android.util.SparseArray;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.dnslibs.proxy.Dns64Settings;
import com.adguard.dnslibs.proxy.DnsProxy;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import com.adguard.dnslibs.proxy.ListenerSettings;
import com.adguard.dnslibs.proxy.OutboundProxySettings;
import com.adguard.dnslibs.proxy.ProxySettingsOverrides;
import com.adguard.dnslibs.proxy.UpstreamSettings;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p019C0.OutboundProxy;
import p023C4.C0173e;
import p023C4.NetworkerCommonPart;
import p036E.FilteringLogManager;
import p199W0.StatisticsManager;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p469w.DnsFilteringManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p513X2.TablePrinterPackager;
import p513X2.TablePrinterPackager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P0.a, reason: use source file name */
/* JADX INFO: compiled from: DnsProxyCreator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001b2\u0006\u0010\u001f\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010(J)\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b+\u0010,J=\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010-\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002¢\u0006\u0004\b0\u00101JC\u00103\u001a\b\u0012\u0004\u0012\u00020$0\u001b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\r*\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\b\u0012\u0004\u0012\u00020 0\u001b*\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b7\u00108J=\u0010<\u001a\b\u0012\u0004\u0012\u00020 0\u001b*\b\u0012\u0004\u0012\u00020 0\u001b2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u0004\u0018\u00010>*\u00020\u000bH\u0002¢\u0006\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010B¨\u0006D"}, m19802d2 = {"LP0/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "port", "blockEchListenerPort", "Lw/b$d;", "paramsFromDnsFiltering", "LC0/c;", "outboundProxyConfig", "", "activeIPv6InterfaceExist", "LE/l;", "filteringLogManager", "LW0/d;", "statisticsManager", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lcom/adguard/dnslibs/proxy/DnsProxy;", "c", "(Landroid/content/Context;IILw/b$d;LC0/c;ZLE/l;LW0/d;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy;", "m", "(LC0/c;)Z", "blockEch", "", "Lcom/adguard/dnslibs/proxy/ListenerSettings;", "g", "(IIZ)Ljava/util/List;", "params", "", "fallbackUpstreams", "Landroid/util/SparseArray;", "ids", "Lcom/adguard/dnslibs/proxy/UpstreamSettings;", "f", "(Lw/b$d;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;", "e", "(Lw/b$d;)Ljava/util/List;", "bootstrap", "Lcom/adguard/dnslibs/proxy/OutboundProxySettings;", "h", "(LC0/c;Ljava/util/List;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings;", "needSetUpDns64", "upstreamsForDNS64", "Lcom/adguard/dnslibs/proxy/Dns64Settings;", "b", "(Lw/b$d;ZLjava/util/List;Landroid/util/SparseArray;)Lcom/adguard/dnslibs/proxy/Dns64Settings;", "upstreams", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;", "a", "(Ljava/util/List;)Z", "k", "(Ljava/util/List;)Ljava/util/List;", "activeIpv6InterfaceExist", "ipv6FilteringEnabled", "defaultIPv4Upstreams", "n", "(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;", "Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;", "l", "(LC0/c;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;", "LF2/n;", "LF2/n;", "log", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsProxyCreator {

    /* JADX INFO: renamed from: a */
    public static final DnsProxyCreator f4249a = new DnsProxyCreator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DnsProxyCreator.class));

    /* JADX INFO: renamed from: P0.a$a */
    /* JADX INFO: compiled from: DnsProxyCreator.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        public a(Object obj) {
            super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m5056t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m5056t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((Logger2) this.receiver).debug(p9);
        }
    }

    /* JADX INFO: renamed from: P0.a$b */
    /* JADX INFO: compiled from: DnsProxyCreator.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f4251e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f4252i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f4253j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<String> f4254k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f4255l;

        /* JADX INFO: renamed from: P0.a$b$a */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f4256e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(0);
                this.f4256e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Upstreams", String.valueOf(this.f4256e));
            }
        }

        /* JADX INFO: renamed from: P0.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class C7706b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f4257e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7706b(List<String> list) {
                super(0);
                this.f4257e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Fallback upstreams", String.valueOf(this.f4257e));
            }
        }

        /* JADX INFO: renamed from: P0.a$b$c */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f4258e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List<String> list) {
                super(0);
                this.f4258e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Boostrap upstreams", String.valueOf(this.f4258e));
            }
        }

        /* JADX INFO: renamed from: P0.a$b$d */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class d extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f4259e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List<String> list) {
                super(0);
                this.f4259e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("DNS64 upstreams", String.valueOf(this.f4259e));
            }
        }

        /* JADX INFO: renamed from: P0.a$b$e */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class e extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f4260e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(boolean z9) {
                super(0);
                this.f4260e = z9;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Need set up DNS64", String.valueOf(this.f4260e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, List<String> list2, List<String> list3, List<String> list4, boolean z9) {
            super(1);
            this.f4251e = list;
            this.f4252i = list2;
            this.f4253j = list3;
            this.f4254k = list4;
            this.f4255l = z9;
        }

        /* JADX INFO: renamed from: a */
        public final void m5057a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h("DNSProxy configuration");
            tablePrinter.m7508i(new a(this.f4251e));
            tablePrinter.m7508i(new C7706b(this.f4252i));
            tablePrinter.m7508i(new c(this.f4253j));
            tablePrinter.m7508i(new d(this.f4254k));
            tablePrinter.m7508i(new e(this.f4255l));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m5057a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final List<String> m5042d(boolean z9, DnsFilteringManager.ParamsForProtection paramsForProtection, List<String> list) {
        return z9 ? paramsForProtection.m25541y() : list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ List m5043j(DnsProxyCreator dnsProxyCreator, List list, List list2, SparseArray sparseArray, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            list2 = Collections5.m22325m();
        }
        return dnsProxyCreator.m5051i(list, list2, sparseArray);
    }

    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001f A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: a */
    public final boolean m5044a(List<String> list) {
        Object obj;
        Object next;
        Iterator<T> it = list.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
            }
            if (obj == null) {
                return true;
            }
            return false;
        } while (!NetworkerCommonPart.m659f(C0173e.f493n, (String) next, false, 2, null));
        obj = next;
        if (obj == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final Dns64Settings m5045b(DnsFilteringManager.ParamsForProtection params, boolean needSetUpDns64, List<String> upstreamsForDNS64, SparseArray<String> ids) {
        if (!needSetUpDns64) {
            return null;
        }
        Dns64Settings dns64Settings = new Dns64Settings();
        dns64Settings.setUpstreams(m5043j(f4249a, upstreamsForDNS64, null, ids, 2, null));
        dns64Settings.setWaitTimeMs(params.getWaitTimeForDNS64());
        dns64Settings.setMaxTries(params.getMaxTriesForDNS64());
        return dns64Settings;
    }

    /* JADX INFO: renamed from: c */
    public final DnsProxy m5046c(Context context, int port, int blockEchListenerPort, DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering, OutboundProxy outboundProxyConfig, boolean activeIPv6InterfaceExist, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, RoutingMode routingMode) {
        List<String> listM5042d;
        boolean z9;
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(paramsFromDnsFiltering, "paramsFromDnsFiltering");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(routingMode, "routingMode");
        SparseArray<String> sparseArray = new SparseArray<>();
        boolean zM5054m = m5054m(outboundProxyConfig);
        List<String> listM5052k = m5052k(paramsFromDnsFiltering.m25526j());
        List<String> listM25512B = paramsFromDnsFiltering.m25512B();
        List<String> listM25511A = paramsFromDnsFiltering.m25511A();
        if (routingMode == RoutingMode.LocalVpn) {
            listM25511A = listM25512B;
        }
        List<String> listM25514D = paramsFromDnsFiltering.m25514D();
        if (listM25514D == null || listM25514D.isEmpty()) {
            listM5042d = paramsFromDnsFiltering.getAutomaticDns() ? m5042d(zM5054m, paramsFromDnsFiltering, listM25512B) : listM25512B;
        } else {
            listM5042d = paramsFromDnsFiltering.m25514D();
        }
        List<String> listM5055n = m5055n(listM5042d, activeIPv6InterfaceExist, paramsFromDnsFiltering.getIsIPv6Available(), listM5052k);
        List<String> listM25535s = paramsFromDnsFiltering.m25535s();
        List<String> listM5055n2 = m5055n((listM25535s == null || listM25535s.isEmpty()) ? m5042d(zM5054m, paramsFromDnsFiltering, listM25512B) : paramsFromDnsFiltering.m25535s(), activeIPv6InterfaceExist, paramsFromDnsFiltering.getIsIPv6Available(), listM5052k);
        List<String> listM25523g = paramsFromDnsFiltering.m25523g();
        List<String> listM5055n3 = m5055n((listM25523g == null || listM25523g.isEmpty()) ? m5042d(zM5054m, paramsFromDnsFiltering, listM25511A) : paramsFromDnsFiltering.m25523g(), activeIPv6InterfaceExist, paramsFromDnsFiltering.getIsIPv6Available(), listM5052k);
        List<String> listM5042d2 = m5042d(zM5054m, paramsFromDnsFiltering, listM25511A);
        if (!m5044a(listM5042d2) && (!(listM5042d2 instanceof Collection) || !listM5042d2.isEmpty())) {
            Iterator<T> it = listM5042d2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = true;
                    break;
                }
                if (!Intrinsics.m19854a((String) it.next(), "system://")) {
                    z9 = false;
                    break;
                }
            }
        } else {
            z9 = true;
            break;
        }
        TablePrinterPackager2.m7509a(Collections5.m22328p("Name", "Value"), new a(log), new b(listM5055n, listM5055n2, listM5055n3, listM5042d2, z9));
        DnsProxySettings dnsProxySettings = new DnsProxySettings();
        DnsProxyCreator dnsProxyCreator = f4249a;
        dnsProxySettings.setListeners(dnsProxyCreator.m5049g(port, blockEchListenerPort, paramsFromDnsFiltering.getBlockEch()));
        dnsProxySettings.setUpstreams(dnsProxyCreator.m5051i(listM5055n, listM5055n3, sparseArray));
        dnsProxySettings.setFallbacks(dnsProxyCreator.m5048f(paramsFromDnsFiltering, listM5055n2, sparseArray));
        dnsProxySettings.setDns64(dnsProxyCreator.m5045b(paramsFromDnsFiltering, z9, listM5042d2, sparseArray));
        dnsProxySettings.setFilterParams(paramsFromDnsFiltering.m25536t());
        dnsProxySettings.setAdblockRulesBlockingMode(paramsFromDnsFiltering.getAdblockRulesBlockingMode());
        dnsProxySettings.setHostsRulesBlockingMode(paramsFromDnsFiltering.getHostsRulesBlockingMode());
        dnsProxySettings.setFallbackDomains(dnsProxyCreator.m5047e(paramsFromDnsFiltering));
        dnsProxySettings.setDetectSearchDomains(paramsFromDnsFiltering.getDetectSearchDomains());
        dnsProxySettings.setBlockIpv6(paramsFromDnsFiltering.getBlockIPv6());
        dnsProxySettings.setIpv6Available(paramsFromDnsFiltering.getIsIPv6Available() && activeIPv6InterfaceExist);
        dnsProxySettings.setBlockedResponseTtlSecs(paramsFromDnsFiltering.getBlockedResponseTtlSecs());
        dnsProxySettings.setCustomBlockingIpv4(paramsFromDnsFiltering.getCustomBlockingIpv4());
        dnsProxySettings.setCustomBlockingIpv6(paramsFromDnsFiltering.getCustomBlockingIpv6());
        dnsProxySettings.setDnsCacheSize(paramsFromDnsFiltering.getDnsCacheSize());
        dnsProxySettings.setOutboundProxy(dnsProxyCreator.m5050h(outboundProxyConfig, listM5055n3));
        dnsProxySettings.setBlockEch(paramsFromDnsFiltering.getBlockEch());
        dnsProxySettings.setEnableHttp3(paramsFromDnsFiltering.getTryHttp3ForDoH());
        dnsProxySettings.setEnableServfailOnUpstreamsFailure(paramsFromDnsFiltering.getEnableServfailOnUpstreamsFailure());
        dnsProxySettings.setEnableFallbackOnUpstreamsFailure(paramsFromDnsFiltering.getEnableFallbackForNonFallbackDomains());
        dnsProxySettings.setEnableParallelUpstreamQueries(paramsFromDnsFiltering.getEnableParallelUpstreamQueries());
        dnsProxySettings.setUpstreamTimeoutMs(paramsFromDnsFiltering.getRequestTimeout());
        dnsProxySettings.setEnablePostQuantumCryptography(paramsFromDnsFiltering.getEnablePostQuantumCryptography());
        dnsProxySettings.setBlockH3Alpn(paramsFromDnsFiltering.getBlockH3Alpn());
        return new DnsProxy(context, dnsProxySettings, new DnsProxyEventsListener(sparseArray, filteringLogManager, statisticsManager));
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m5047e(DnsFilteringManager.ParamsForProtection params) {
        return params.getFallbackDisabled() ? Collections5.m22325m() : params.m25534r();
    }

    /* JADX INFO: renamed from: f */
    public final List<UpstreamSettings> m5048f(DnsFilteringManager.ParamsForProtection params, List<String> fallbackUpstreams, SparseArray<String> ids) {
        return params.getFallbackDisabled() ? Collections5.m22325m() : m5043j(this, fallbackUpstreams, null, ids, 2, null);
    }

    /* JADX INFO: renamed from: g */
    public final List<ListenerSettings> m5049g(int port, int blockEchListenerPort, boolean blockEch) {
        ListenerSettings listenerSettings = new ListenerSettings();
        ListenerSettings.Protocol protocol = ListenerSettings.Protocol.TCP;
        listenerSettings.setProtocol(protocol);
        listenerSettings.setAddress("127.0.0.1");
        listenerSettings.setPort(port);
        listenerSettings.setPersistent(true);
        listenerSettings.setIdleTimeoutMs(CoreConstants.MILLIS_IN_ONE_DAY);
        Unit unit = Unit.f18551a;
        ListenerSettings listenerSettings2 = new ListenerSettings();
        ListenerSettings.Protocol protocol2 = ListenerSettings.Protocol.UDP;
        listenerSettings2.setProtocol(protocol2);
        listenerSettings2.setAddress("127.0.0.1");
        listenerSettings2.setPort(port);
        ListenerSettings listenerSettings3 = new ListenerSettings();
        listenerSettings3.setProtocol(protocol);
        listenerSettings3.setAddress("::1");
        listenerSettings3.setPort(port);
        listenerSettings3.setPersistent(true);
        listenerSettings3.setIdleTimeoutMs(CoreConstants.MILLIS_IN_ONE_DAY);
        ListenerSettings listenerSettings4 = new ListenerSettings();
        listenerSettings4.setProtocol(protocol2);
        listenerSettings4.setAddress("::1");
        listenerSettings4.setPort(port);
        ListenerSettings listenerSettings5 = new ListenerSettings();
        listenerSettings5.setProtocol(protocol);
        listenerSettings5.setAddress("127.0.0.1");
        listenerSettings5.setPort(blockEchListenerPort);
        listenerSettings5.setPersistent(true);
        listenerSettings5.setIdleTimeoutMs(CoreConstants.MILLIS_IN_ONE_DAY);
        ProxySettingsOverrides proxySettingsOverrides = new ProxySettingsOverrides();
        proxySettingsOverrides.setBlockEch(Boolean.FALSE);
        listenerSettings5.setSettingsOverrides(proxySettingsOverrides);
        if (!blockEch) {
            listenerSettings5 = null;
        }
        return Collections5.m22330r(listenerSettings, listenerSettings2, listenerSettings3, listenerSettings4, listenerSettings5);
    }

    /* JADX INFO: renamed from: h */
    public final OutboundProxySettings m5050h(OutboundProxy outboundProxyConfig, List<String> bootstrap) {
        OutboundProxySettings.Protocol protocolM5053l;
        if (outboundProxyConfig == null || !outboundProxyConfig.getSettings().getFilterDnsRequests() || (protocolM5053l = m5053l(outboundProxyConfig)) == null) {
            return null;
        }
        return new OutboundProxySettings(protocolM5053l, outboundProxyConfig.getSettings().getProxyHost(), outboundProxyConfig.getSettings().getProxyPort(), bootstrap, (outboundProxyConfig.getSettings().getUsername().length() <= 0 || outboundProxyConfig.getSettings().getPassword().length() <= 0) ? null : new OutboundProxySettings.AuthInfo(outboundProxyConfig.getSettings().getUsername(), outboundProxyConfig.getSettings().getPassword()), outboundProxyConfig.getSettings().getTrustAnyCertificate());
    }

    /* JADX INFO: renamed from: i */
    public final List<UpstreamSettings> m5051i(List<String> upstreams, List<String> bootstrap, SparseArray<String> ids) {
        int size = ids.size();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(upstreams, 10));
        for (String str : upstreams) {
            size++;
            UpstreamSettings upstreamSettings = new UpstreamSettings(str, bootstrap, null, size);
            log.debug("Upstream " + str + " has been added to UpstreamSettings with id " + upstreamSettings.getId());
            ids.append(upstreamSettings.getId(), str);
            arrayList.add(upstreamSettings);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<String> m5052k(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (NetworkerCommonPart.m659f(C0173e.f493n, (String) obj, false, 2, null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final OutboundProxySettings.Protocol m5053l(OutboundProxy outboundProxy) {
        if (outboundProxy.getSettings().getProxyMode() == OutboundProxyMode.DIRECT) {
            return null;
        }
        if (outboundProxy.getSettings().getProxyMode() == OutboundProxyMode.HTTPS_CONNECT) {
            return OutboundProxySettings.Protocol.HTTPS_CONNECT;
        }
        if (outboundProxy.getSettings().getProxyMode() == OutboundProxyMode.HTTP_CONNECT) {
            return OutboundProxySettings.Protocol.HTTP_CONNECT;
        }
        if (outboundProxy.getSettings().getProxyMode() == OutboundProxyMode.SOCKS4) {
            return OutboundProxySettings.Protocol.SOCKS4;
        }
        OutboundProxyMode proxyMode = outboundProxy.getSettings().getProxyMode();
        OutboundProxyMode outboundProxyMode = OutboundProxyMode.SOCKS5;
        if (proxyMode == outboundProxyMode && !outboundProxy.getSettings().getUdpThroughSocks5Enabled()) {
            return OutboundProxySettings.Protocol.SOCKS5;
        }
        if (outboundProxy.getSettings().getProxyMode() == outboundProxyMode && outboundProxy.getSettings().getUdpThroughSocks5Enabled()) {
            return OutboundProxySettings.Protocol.SOCKS5_UDP;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5054m(OutboundProxy outboundProxy) {
        return outboundProxy != null && outboundProxy.getSettings().getProxyMode() == OutboundProxyMode.SOCKS5 && outboundProxy.getSettings().getUdpThroughSocks5Enabled() && outboundProxy.getSettings().getFilterDnsRequests();
    }

    /* JADX INFO: renamed from: n */
    public final List<String> m5055n(List<String> list, boolean z9, boolean z10, List<String> list2) {
        if ((list instanceof Collection) && list.isEmpty()) {
            if (z10) {
            }
            return list2;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!NetworkerCommonPart.m660i(C0173e.f493n, (String) it.next(), false, 2, null)) {
            }
        }
        if (z10 || !z9) {
            return list2;
        }
        return list;
    }
}
