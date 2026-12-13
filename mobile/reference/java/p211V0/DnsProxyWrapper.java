package p211V0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.dnslibs.proxy.DnsMessageInfo;
import com.adguard.dnslibs.proxy.DnsProxy;
import java.io.Closeable;
import java.util.function.Consumer;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogManager;
import p081I0.OutboundProxy;
import p134N3.AvailablePortFinder;
import p288c1.StatisticsManager;
import p323e7.Unit;
import p528x3.CloseableExtensions;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V0.d, reason: use source file name */
/* JADX INFO: compiled from: DnsProxyWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 ?2\u00020\u0001:\u0001@BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00160\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010%R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00105\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u00106\u001a\u0002008\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b.\u00104R\u0014\u00109\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010)¨\u0006A"}, m34209d2 = {"LV0/d;", "Ljava/io/Closeable;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ly/c$e;", "paramsFromDnsFiltering", "LI0/c;", "outboundProxyConfig", "", "activeIPv6InterfaceExist", "LG/n;", "filteringLogManager", "Lc1/n;", "statisticsManager", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "<init>", "(Landroid/content/Context;Ly/c$e;LI0/c;ZLG/n;Lc1/n;Lcom/adguard/android/storage/RoutingMode;)V", "N", "()Z", "K", "(Ly/c$e;LI0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z", "Le7/E;", "close", "()V", "", "message", "Lkotlin/Function1;", "payload", "", "v", "([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/adguard/dnslibs/proxy/DnsProxy;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/dnslibs/proxy/DnsProxy;", "e", "Landroid/content/Context;", "Ly/c$e;", "j", "LI0/c;", "k", "Z", "l", "LG/n;", "m", "Lc1/n;", "n", "Lcom/adguard/android/storage/RoutingMode;", "", "o", "I", "p", "()I", "listenPort", "blockEchListenerPort", "q", "Ljava/lang/Object;", "sync", "r", "Lcom/adguard/dnslibs/proxy/DnsProxy;", "dnsProxy", "s", "started", "t", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsProxyWrapper implements Closeable {

    /* JADX INFO: renamed from: u */
    public static final Logger2 f10638u = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsProxyWrapper.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public OutboundProxy outboundProxyConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean activeIPv6InterfaceExist;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RoutingMode routingMode;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int listenPort;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int blockEchListenerPort;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public DnsProxy dnsProxy;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean started;

    public DnsProxyWrapper(Context context, DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering, OutboundProxy outboundProxy, boolean z9, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, RoutingMode routingMode) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(paramsFromDnsFiltering, "paramsFromDnsFiltering");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(routingMode, "routingMode");
        this.context = context;
        this.paramsFromDnsFiltering = paramsFromDnsFiltering;
        this.outboundProxyConfig = outboundProxy;
        this.activeIPv6InterfaceExist = z9;
        this.filteringLogManager = filteringLogManager;
        this.statisticsManager = statisticsManager;
        this.routingMode = routingMode;
        AvailablePortFinder availablePortFinder = AvailablePortFinder.f7368a;
        this.listenPort = availablePortFinder.m8532b();
        this.blockEchListenerPort = availablePortFinder.m8532b();
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: D */
    public static final void m12099D(Function1 payload, byte[] bArr) {
        Intrinsics3.m34267g(payload, "$payload");
        Intrinsics3.m34264d(bArr);
        payload.invoke(bArr);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m12101K(DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering, OutboundProxy outboundProxyConfig, RoutingMode routingMode, boolean activeIPv6InterfaceExist) {
        boolean z9;
        Intrinsics3.m34267g(paramsFromDnsFiltering, "paramsFromDnsFiltering");
        Intrinsics3.m34267g(routingMode, "routingMode");
        synchronized (this.sync) {
            try {
                Logger2 logger2 = f10638u;
                try {
                    logger2.info("Request 'restart a DnsProxy' received");
                    this.paramsFromDnsFiltering = paramsFromDnsFiltering;
                    this.outboundProxyConfig = outboundProxyConfig;
                    this.routingMode = routingMode;
                    this.activeIPv6InterfaceExist = activeIPv6InterfaceExist;
                    z9 = true;
                    if (this.started) {
                        DnsProxy dnsProxy = this.dnsProxy;
                        if (dnsProxy != null) {
                            CloseableExtensions.m39813a(dnsProxy);
                        }
                        this.dnsProxy = null;
                        this.dnsProxy = m12103i();
                        logger2.info("DnsProxy has been restarted");
                    } else {
                        logger2.info("DnsProxy is not started, doing nothing");
                    }
                } catch (Throwable th) {
                    logger2.error("Failed to restart DnsProxy", th);
                    z9 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m12102N() {
        boolean z9;
        synchronized (this.sync) {
            Logger2 logger2 = f10638u;
            logger2.info("Request 'start a DnsProxy' received");
            try {
                z9 = true;
                if (this.started) {
                    logger2.info("DnsProxy is already started, do nothing");
                } else {
                    this.dnsProxy = m12103i();
                    this.started = true;
                    z9 = this.started;
                }
            } catch (Throwable th) {
                f10638u.warn("Failed to start DnsProxy", th);
            }
        }
        return z9;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.sync) {
            try {
                Logger2 logger2 = f10638u;
                logger2.info("Request 'stop a DnsProxy' received");
                if (this.started) {
                    logger2.info("Stopping DnsProxy");
                    this.started = false;
                    DnsProxy dnsProxy = this.dnsProxy;
                    if (dnsProxy != null) {
                        CloseableExtensions.m39813a(dnsProxy);
                    }
                    this.dnsProxy = null;
                    logger2.info("DnsProxy has been stopped");
                } else {
                    logger2.info("DnsProxy is stopped already");
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final DnsProxy m12103i() {
        return DnsProxyCreator.f10619a.m12087c(this.context, this.listenPort, this.blockEchListenerPort, this.paramsFromDnsFiltering, this.outboundProxyConfig, this.activeIPv6InterfaceExist, this.filteringLogManager, this.statisticsManager, this.routingMode);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getBlockEchListenerPort() {
        return this.blockEchListenerPort;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getListenPort() {
        return this.listenPort;
    }

    /* JADX INFO: renamed from: v */
    public final Object m12106v(byte[] message, final Function1<? super byte[], Unit> payload) {
        Object obj;
        Unit unit;
        Intrinsics3.m34267g(message, "message");
        Intrinsics3.m34267g(payload, "payload");
        synchronized (this.sync) {
            obj = Boolean.FALSE;
            Logger2 logger2 = f10638u;
            try {
                DnsProxy dnsProxy = this.dnsProxy;
                if (dnsProxy != null) {
                    DnsMessageInfo dnsMessageInfo = new DnsMessageInfo();
                    dnsMessageInfo.transparent = true;
                    Unit unit2 = Unit.f31232a;
                    dnsProxy.handleMessageAsync(message, dnsMessageInfo, new Consumer() { // from class: V0.c
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            DnsProxyWrapper.m12099D(payload, (byte[]) obj2);
                        }
                    });
                    unit = Unit.f31232a;
                } else {
                    unit = null;
                }
                obj = unit;
            } catch (Throwable th) {
                logger2.error("Failed to handle Dns message", th);
            }
        }
        return obj;
    }
}
