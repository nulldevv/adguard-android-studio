package p211V0;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogManager;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p081I0.OutboundProxy;
import p288c1.StatisticsManager;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p488t7.InterfaceC10177a;
import p534y.DnsFilteringManager;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V0.a, reason: use source file name */
/* JADX INFO: compiled from: DnsProxyCreator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\r*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001b2\u0006\u0010\u001f\u001a\u00020\t2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010(J)\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b+\u0010,J=\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010-\u001a\u00020\r2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002¢\u0006\u0004\b0\u00101JC\u00103\u001a\b\u0012\u0004\u0012\u00020$0\u001b2\f\u00102\u001a\b\u0012\u0004\u0012\u00020 0\u001b2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\"H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\r*\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\b\u0012\u0004\u0012\u00020 0\u001b*\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b7\u00108J=\u0010<\u001a\b\u0012\u0004\u0012\u00020 0\u001b*\b\u0012\u0004\u0012\u00020 0\u001b2\u0006\u00109\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020 0\u001bH\u0002¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u0004\u0018\u00010>*\u00020\u000bH\u0002¢\u0006\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010B¨\u0006D"}, m34209d2 = {"LV0/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "port", "blockEchListenerPort", "Ly/c$e;", "paramsFromDnsFiltering", "LI0/c;", "outboundProxyConfig", "", "activeIPv6InterfaceExist", "LG/n;", "filteringLogManager", "Lc1/n;", "statisticsManager", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lcom/adguard/dnslibs/proxy/DnsProxy;", "c", "(Landroid/content/Context;IILy/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/dnslibs/proxy/DnsProxy;", "m", "(LI0/c;)Z", "blockEch", "", "Lcom/adguard/dnslibs/proxy/ListenerSettings;", "g", "(IIZ)Ljava/util/List;", "params", "", "fallbackUpstreams", "Landroid/util/SparseArray;", "ids", "Lcom/adguard/dnslibs/proxy/UpstreamSettings;", "f", "(Ly/c$e;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;", "e", "(Ly/c$e;)Ljava/util/List;", "bootstrap", "Lcom/adguard/dnslibs/proxy/OutboundProxySettings;", "h", "(LI0/c;Ljava/util/List;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings;", "needSetUpDns64", "upstreamsForDNS64", "Lcom/adguard/dnslibs/proxy/Dns64Settings;", "b", "(Ly/c$e;ZLjava/util/List;Landroid/util/SparseArray;)Lcom/adguard/dnslibs/proxy/Dns64Settings;", "upstreams", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;Ljava/util/List;Landroid/util/SparseArray;)Ljava/util/List;", "a", "(Ljava/util/List;)Z", "k", "(Ljava/util/List;)Ljava/util/List;", "activeIpv6InterfaceExist", "ipv6FilteringEnabled", "defaultIPv4Upstreams", "n", "(Ljava/util/List;ZZLjava/util/List;)Ljava/util/List;", "Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;", "l", "(LI0/c;)Lcom/adguard/dnslibs/proxy/OutboundProxySettings$Protocol;", "LC3/n;", "LC3/n;", "log", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsProxyCreator {

    /* JADX INFO: renamed from: a */
    public static final DnsProxyCreator f10619a = new DnsProxyCreator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsProxyCreator.class));

    /* JADX INFO: renamed from: V0.a$a */
    /* JADX INFO: compiled from: DnsProxyCreator.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {
        public a(Object obj) {
            super(1, obj, Logger2.class, "debug", "debug(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12097b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).debug(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m12097b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V0.a$b */
    /* JADX INFO: compiled from: DnsProxyCreator.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f10621e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f10622i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f10623j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<String> f10624k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f10625l;

        /* JADX INFO: renamed from: V0.a$b$a */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f10626e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(0);
                this.f10626e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Upstreams", String.valueOf(this.f10626e));
            }
        }

        /* JADX INFO: renamed from: V0.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class C10994b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f10627e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10994b(List<String> list) {
                super(0);
                this.f10627e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Fallback upstreams", String.valueOf(this.f10627e));
            }
        }

        /* JADX INFO: renamed from: V0.a$b$c */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f10628e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(List<String> list) {
                super(0);
                this.f10628e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Boostrap upstreams", String.valueOf(this.f10628e));
            }
        }

        /* JADX INFO: renamed from: V0.a$b$d */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f10629e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(List<String> list) {
                super(0);
                this.f10629e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("DNS64 upstreams", String.valueOf(this.f10629e));
            }
        }

        /* JADX INFO: renamed from: V0.a$b$e */
        /* JADX INFO: compiled from: DnsProxyCreator.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class e extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f10630e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(boolean z9) {
                super(0);
                this.f10630e = z9;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Need set up DNS64", String.valueOf(this.f10630e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<String> list, List<String> list2, List<String> list3, List<String> list4, boolean z9) {
            super(1);
            this.f10621e = list;
            this.f10622i = list2;
            this.f10623j = list3;
            this.f10624k = list4;
            this.f10625l = z9;
        }

        /* JADX INFO: renamed from: a */
        public final void m12098a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("DNSProxy configuration");
            tablePrinter.m11788i(new a(this.f10621e));
            tablePrinter.m11788i(new C10994b(this.f10622i));
            tablePrinter.m11788i(new c(this.f10623j));
            tablePrinter.m11788i(new d(this.f10624k));
            tablePrinter.m11788i(new e(this.f10625l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m12098a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final List<String> m12083d(boolean z9, DnsFilteringManager.ParamsForProtection paramsForProtection, List<String> list) {
        return z9 ? paramsForProtection.m40177y() : list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ List m12084j(DnsProxyCreator dnsProxyCreator, List list, List list2, SparseArray sparseArray, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list2 = Collections4.m28624m();
        }
        return dnsProxyCreator.m12092i(list, list2, sparseArray);
    }

    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x001f A[ORIG_RETURN, RETURN] */
    /* JADX INFO: renamed from: a */
    public final boolean m12085a(List<String> list) {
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
        } while (!NetworkerCommonPart.m3785f(C0661e.f2609n, (String) next, false, 2, null));
        obj = next;
        if (obj == null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final Dns64Settings m12086b(DnsFilteringManager.ParamsForProtection params, boolean needSetUpDns64, List<String> upstreamsForDNS64, SparseArray<String> ids) {
        if (!needSetUpDns64) {
            return null;
        }
        Dns64Settings dns64Settings = new Dns64Settings();
        dns64Settings.setUpstreams(m12084j(f10619a, upstreamsForDNS64, null, ids, 2, null));
        dns64Settings.setWaitTimeMs(params.getWaitTimeForDNS64());
        dns64Settings.setMaxTries(params.getMaxTriesForDNS64());
        return dns64Settings;
    }

    /* JADX INFO: renamed from: c */
    public final DnsProxy m12087c(Context context, int port, int blockEchListenerPort, DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering, OutboundProxy outboundProxyConfig, boolean activeIPv6InterfaceExist, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, RoutingMode routingMode) {
        List<String> listM12083d;
        boolean z9;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(paramsFromDnsFiltering, "paramsFromDnsFiltering");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(routingMode, "routingMode");
        SparseArray<String> sparseArray = new SparseArray<>();
        boolean zM12095m = m12095m(outboundProxyConfig);
        List<String> listM12093k = m12093k(paramsFromDnsFiltering.m40162j());
        List<String> listM40148B = paramsFromDnsFiltering.m40148B();
        List<String> listM40147A = paramsFromDnsFiltering.m40147A();
        if (routingMode == RoutingMode.LocalVpn) {
            listM40147A = listM40148B;
        }
        List<String> listM40150D = paramsFromDnsFiltering.m40150D();
        if (listM40150D == null || listM40150D.isEmpty()) {
            listM12083d = paramsFromDnsFiltering.getAutomaticDns() ? m12083d(zM12095m, paramsFromDnsFiltering, listM40148B) : listM40148B;
        } else {
            listM12083d = paramsFromDnsFiltering.m40150D();
        }
        List<String> listM12096n = m12096n(listM12083d, activeIPv6InterfaceExist, paramsFromDnsFiltering.getIsIPv6Available(), listM12093k);
        List<String> listM40171s = paramsFromDnsFiltering.m40171s();
        List<String> listM12096n2 = m12096n((listM40171s == null || listM40171s.isEmpty()) ? m12083d(zM12095m, paramsFromDnsFiltering, listM40148B) : paramsFromDnsFiltering.m40171s(), activeIPv6InterfaceExist, paramsFromDnsFiltering.getIsIPv6Available(), listM12093k);
        List<String> listM40159g = paramsFromDnsFiltering.m40159g();
        List<String> listM12096n3 = m12096n((listM40159g == null || listM40159g.isEmpty()) ? m12083d(zM12095m, paramsFromDnsFiltering, listM40147A) : paramsFromDnsFiltering.m40159g(), activeIPv6InterfaceExist, paramsFromDnsFiltering.getIsIPv6Available(), listM12093k);
        List<String> listM12083d2 = m12083d(zM12095m, paramsFromDnsFiltering, listM40147A);
        if (!m12085a(listM12083d2) && (!(listM12083d2 instanceof Collection) || !listM12083d2.isEmpty())) {
            Iterator<T> it = listM12083d2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = true;
                    break;
                }
                if (!Intrinsics3.m34262b((String) it.next(), "system://")) {
                    z9 = false;
                    break;
                }
            }
        } else {
            z9 = true;
            break;
        }
        TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), new a(log), new b(listM12096n, listM12096n2, listM12096n3, listM12083d2, z9));
        DnsProxySettings dnsProxySettings = new DnsProxySettings();
        DnsProxyCreator dnsProxyCreator = f10619a;
        dnsProxySettings.setListeners(dnsProxyCreator.m12090g(port, blockEchListenerPort, paramsFromDnsFiltering.getBlockEch()));
        dnsProxySettings.setUpstreams(dnsProxyCreator.m12092i(listM12096n, listM12096n3, sparseArray));
        dnsProxySettings.setFallbacks(dnsProxyCreator.m12089f(paramsFromDnsFiltering, listM12096n2, sparseArray));
        dnsProxySettings.setDns64(dnsProxyCreator.m12086b(paramsFromDnsFiltering, z9, listM12083d2, sparseArray));
        dnsProxySettings.setFilterParams(paramsFromDnsFiltering.m40172t());
        dnsProxySettings.setAdblockRulesBlockingMode(paramsFromDnsFiltering.getAdblockRulesBlockingMode());
        dnsProxySettings.setHostsRulesBlockingMode(paramsFromDnsFiltering.getHostsRulesBlockingMode());
        dnsProxySettings.setFallbackDomains(dnsProxyCreator.m12088e(paramsFromDnsFiltering));
        dnsProxySettings.setDetectSearchDomains(paramsFromDnsFiltering.getDetectSearchDomains());
        dnsProxySettings.setBlockIpv6(paramsFromDnsFiltering.getBlockIPv6());
        dnsProxySettings.setIpv6Available(paramsFromDnsFiltering.getIsIPv6Available() && activeIPv6InterfaceExist);
        dnsProxySettings.setBlockedResponseTtlSecs(paramsFromDnsFiltering.getBlockedResponseTtlSecs());
        dnsProxySettings.setCustomBlockingIpv4(paramsFromDnsFiltering.getCustomBlockingIpv4());
        dnsProxySettings.setCustomBlockingIpv6(paramsFromDnsFiltering.getCustomBlockingIpv6());
        dnsProxySettings.setDnsCacheSize(paramsFromDnsFiltering.getDnsCacheSize());
        dnsProxySettings.setOutboundProxy(dnsProxyCreator.m12091h(outboundProxyConfig, listM12096n3));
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
    public final List<String> m12088e(DnsFilteringManager.ParamsForProtection params) {
        return params.getFallbackDisabled() ? Collections4.m28624m() : params.m40170r();
    }

    /* JADX INFO: renamed from: f */
    public final List<UpstreamSettings> m12089f(DnsFilteringManager.ParamsForProtection params, List<String> fallbackUpstreams, SparseArray<String> ids) {
        return params.getFallbackDisabled() ? Collections4.m28624m() : m12084j(this, fallbackUpstreams, null, ids, 2, null);
    }

    /* JADX INFO: renamed from: g */
    public final List<ListenerSettings> m12090g(int port, int blockEchListenerPort, boolean blockEch) {
        ListenerSettings listenerSettings = new ListenerSettings();
        ListenerSettings.Protocol protocol = ListenerSettings.Protocol.TCP;
        listenerSettings.setProtocol(protocol);
        listenerSettings.setAddress("127.0.0.1");
        listenerSettings.setPort(port);
        listenerSettings.setPersistent(true);
        listenerSettings.setIdleTimeoutMs(CoreConstants.MILLIS_IN_ONE_DAY);
        Unit unit = Unit.f31232a;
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
        return Collections4.m28629r(listenerSettings, listenerSettings2, listenerSettings3, listenerSettings4, listenerSettings5);
    }

    /* JADX INFO: renamed from: h */
    public final OutboundProxySettings m12091h(OutboundProxy outboundProxyConfig, List<String> bootstrap) {
        OutboundProxySettings.Protocol protocolM12094l;
        if (outboundProxyConfig == null || !outboundProxyConfig.getSettings().getFilterDnsRequests() || (protocolM12094l = m12094l(outboundProxyConfig)) == null) {
            return null;
        }
        return new OutboundProxySettings(protocolM12094l, outboundProxyConfig.getSettings().getProxyHost(), outboundProxyConfig.getSettings().getProxyPort(), bootstrap, (outboundProxyConfig.getSettings().getUsername().length() <= 0 || outboundProxyConfig.getSettings().getPassword().length() <= 0) ? null : new OutboundProxySettings.AuthInfo(outboundProxyConfig.getSettings().getUsername(), outboundProxyConfig.getSettings().getPassword()), outboundProxyConfig.getSettings().getTrustAnyCertificate());
    }

    /* JADX INFO: renamed from: i */
    public final List<UpstreamSettings> m12092i(List<String> upstreams, List<String> bootstrap, SparseArray<String> ids) {
        int size = ids.size();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(upstreams, 10));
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
    public final List<String> m12093k(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (NetworkerCommonPart.m3785f(C0661e.f2609n, (String) obj, false, 2, null)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public final OutboundProxySettings.Protocol m12094l(OutboundProxy outboundProxy) {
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
    public final boolean m12095m(OutboundProxy outboundProxy) {
        return outboundProxy != null && outboundProxy.getSettings().getProxyMode() == OutboundProxyMode.SOCKS5 && outboundProxy.getSettings().getUdpThroughSocks5Enabled() && outboundProxy.getSettings().getFilterDnsRequests();
    }

    /* JADX INFO: renamed from: n */
    public final List<String> m12096n(List<String> list, boolean z9, boolean z10, List<String> list2) {
        if ((list instanceof Collection) && list.isEmpty()) {
            if (z10) {
            }
            return list2;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!NetworkerCommonPart.m3787l(C0661e.f2609n, (String) it.next(), false, 2, null)) {
            }
        }
        if (z10 || !z9) {
            return list2;
        }
        return list;
    }
}
