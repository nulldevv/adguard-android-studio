package p036E;

import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import androidx.work.PeriodicWorkRequest;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.BeforeRequestEvent;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.proxy.CookieModifiedEvent;
import com.adguard.corelibs.proxy.DefaultFilteringSettings;
import com.adguard.corelibs.proxy.HtmlElementRemovedEvent;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.corelibs.proxy.RequestBlockedReason;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.TlsInfoEvent;
import com.adguard.dnslibs.proxy.DnsRequestProcessedEvent;
import com.adguard.filter.NativeFilterRule;
import com.fasterxml.jackson.core.JsonLocation;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p023C4.C0173e;
import p045F.AbstractC0338w;
import p162S.FilteringLogImpExData;
import p162S.FilteringLogImpexParamsApplier;
import p162S.FilteringLogImpexParamsProvider;
import p238a3.JsonSerializable2;
import p238a3.JsonSerializer2;
import p309g.ConnectionInfoExtensions;
import p319h.ManagedAppsProvider;
import p332i2.ResourceType;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6.Sets2;
import p386n6._Collections;
import p401p1.FilteringLogStorage;
import p402p2.Bus;
import p402p2.Future;
import p402p2.ScheduledWork;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p411q1.PersistentFilteringLogData;
import p416q6.Comparisons3;
import p431s1.Configurations;
import p443t3.InterfaceC7168a;
import p453u3.AndroidZipperFactory;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: E.l, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u008f\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u0090\u0001]_BO\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001f\u001a\u00020\u001d2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0018\u0010\u001e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u0004\u0012\u00020\u001d0\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001dH\u0002¢\u0006\u0004\b#\u0010\"J7\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u001b*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u001bH\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u0004\u0018\u00010&*\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u001c*\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$H\u0002¢\u0006\u0004\b+\u0010,J%\u00103\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J%\u00107\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u00106\u001a\u0002052\u0006\u00100\u001a\u00020/¢\u0006\u0004\b7\u00108J#\u0010>\u001a\u00020\u001d2\u0006\u0010:\u001a\u0002092\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b@\u0010AJ-\u0010D\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020%¢\u0006\u0004\bD\u0010EJ\u001f\u0010I\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020F2\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bI\u0010JJ%\u0010O\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020K2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020<¢\u0006\u0004\bO\u0010PJ%\u0010R\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020Q2\u0006\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020<¢\u0006\u0004\bR\u0010SJ5\u0010T\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00106\u001a\u0002052\u0006\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020%¢\u0006\u0004\bT\u0010UJ\r\u0010V\u001a\u00020\u001d¢\u0006\u0004\bV\u0010\"J\u000f\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bX\u0010YJ\u0013\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001d0Z¢\u0006\u0004\b[\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u001c\u0010\u007f\u001a\n |*\u0004\u0018\u00010{0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R3\u0010\u0089\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$0\u0084\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R!\u0010\u008e\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0086\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001¨\u0006\u0091\u0001"}, m19802d2 = {"LE/l;", "LS/c;", "LS/b;", "LE/k;", "Lp1/c;", "storage", "Lp2/e;", "bus", "Ls1/a;", "configurations", "Lt3/a;", "fsAdapter", "Lu3/b;", "zipperFactory", "Lh/l;", "appsProvider", "La3/c;", "jsonSerializer", "LE/c;", "filterAppsStore", "Lp2/M;", "threading", "<init>", "(Lp1/c;Lp2/e;Ls1/a;Lt3/a;Lu3/b;Lh/l;La3/c;LE/c;Lp2/M;)V", "", "pageSize", "Lkotlin/Function1;", "", "Lq1/g;", "Lm6/E;", "process", "n2", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "u2", "()V", "x2", "Lm6/n;", "", "LE/h;", "w2", "(Ljava/util/List;)Ljava/util/List;", "f2", "(Lq1/g;)LE/h;", "v2", "(Lm6/n;)Lq1/g;", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "connectionInfo", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "LF/w;", "firewallBlockingStrategy", "q2", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LF/w;)V", "Lcom/adguard/filter/NativeFilterRule;", "rule", "r2", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/network/Protocol;)V", "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;", NotificationCompat.CATEGORY_EVENT, "Landroid/util/SparseArray;", "", "upstreams", "k2", "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V", "l2", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V", "sent", "received", "s2", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "tlsInfo", "p2", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V", "Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;", "Lcom/adguard/corelibs/proxy/BeforeRequestEvent;", "requestEvent", "packageName", "m2", "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent;", "j2", "(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V", "t2", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V", "d2", "LS/a;", "e2", "()LS/a;", "Lp2/r;", "g2", "()Lp2/r;", "c", "Lp1/c;", DateTokenConverter.CONVERTER_KEY, "Lp2/e;", "e", "Ls1/a;", "f", "Lt3/a;", "g", "Lu3/b;", "h", "Lh/l;", IntegerTokenConverter.CONVERTER_KEY, "La3/c;", "j", "LE/c;", "k", "Lp2/M;", "Lp2/K;", "l", "Lp2/K;", "singleThread", "LE/l$b;", "m", "LE/l$b;", "assistant", "Lp2/G;", "n", "Lp2/G;", "updatePersistentFilteringLogTaskId", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "o", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultFilteringSettings", "LE/b;", "p", "LE/b;", "filterAppsHandler", "Ljava/util/ArrayDeque;", "q", "Lm6/g;", "h2", "()Ljava/util/ArrayDeque;", "events", "LE/l$d;", "r", "i2", "()LE/l$d;", "idFactory", "s", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringLogManager implements FilteringLogImpexParamsProvider, FilteringLogImpexParamsApplier, FilteringLogFilterSettings {

    /* JADX INFO: renamed from: t */
    public static final Logger2 f817t = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FilteringLogManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringLogStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AndroidZipperFactory zipperFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ManagedAppsProvider appsProvider;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final FilterAppsStore filterAppsStore;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final b assistant;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ScheduledWork updatePersistentFilteringLogTaskId;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final DefaultFilteringSettings defaultFilteringSettings;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final FilterAppsHandler filterAppsHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 events;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 idFactory;

    /* JADX INFO: renamed from: E.l$a */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f834e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.f817t.info("Filtering Log manager is initialized");
        }
    }

    /* JADX INFO: renamed from: E.l$b */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\t¨\u0006\u001e"}, m19802d2 = {"LE/l$b;", "", "<init>", "()V", "", "LE/g;", "a", "Ljava/util/Set;", "getDefaultFilterRequestTypes", "()Ljava/util/Set;", "defaultFilterRequestTypes", "LE/f;", "b", "getDefaultFilterRequestOrigins", "defaultFilterRequestOrigins", "LE/e;", "c", "getDefaultFilterEventTypes", "defaultFilterEventTypes", "Li2/a;", DateTokenConverter.CONVERTER_KEY, "getDefaultFilterResourceTypes", "defaultFilterResourceTypes", "", "e", "getDefaultFilterApps", "defaultFilterApps", "f", "getDefaultFilterCompanies", "defaultFilterCompanies", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Set<FilterRequestType> defaultFilterRequestTypes = _Collections.m21910d1(FilterRequestType.getEntries());

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Set<FilterRequestOrigin> defaultFilterRequestOrigins = _Collections.m21910d1(FilterRequestOrigin.getEntries());

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Set<FilterEventType> defaultFilterEventTypes = _Collections.m21910d1(FilterEventType.getEntries());

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Set<ResourceType> defaultFilterResourceTypes;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Set<String> defaultFilterApps;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Set<String> defaultFilterCompanies;

        public b() {
            EnumSet enumSetAllOf = EnumSet.allOf(ResourceType.class);
            enumSetAllOf.remove(ResourceType.ANY);
            Intrinsics.m19858e(enumSetAllOf, "apply(...)");
            this.defaultFilterResourceTypes = enumSetAllOf;
            this.defaultFilterApps = Sets2.m22029d();
            this.defaultFilterCompanies = Sets2.m22029d();
        }
    }

    /* JADX INFO: renamed from: E.l$d */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"LE/l$d;", "", "", "startValue", "", "limit", "<init>", "(JI)V", "a", "()J", "I", "b", "J", "currentValue", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int limit;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long currentValue;

        public d(long j9, int i9) {
            this.limit = i9;
            this.currentValue = j9;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized long m1069a() {
            long j9;
            j9 = this.currentValue;
            long j10 = 1 + j9;
            this.currentValue = j10;
            if (j10 > this.limit) {
                this.currentValue = 0L;
            }
            return j9;
        }
    }

    /* JADX INFO: renamed from: E.l$e */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.f817t.info("Request 'clear all filtering logs' received");
            FilteringLogManager.this.m1053h2().clear();
            try {
                FilteringLogManager.this.storage.mo22908a();
                FilteringLogManager.this.updatePersistentFilteringLogTaskId = null;
                FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(""));
            } catch (Throwable th) {
                FilteringLogManager.f817t.error("Can't clear all filtering logs", th);
            }
        }
    }

    /* JADX INFO: renamed from: E.l$f */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ljava/util/ArrayDeque;", "Lm6/n;", "", "LE/h;", "a", "()Ljava/util/ArrayDeque;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<ArrayDeque<Tuples<? extends Long, ? extends FilteringLogEvents>>> {

        /* JADX INFO: renamed from: E.l$f$a */
        /* JADX INFO: compiled from: FilteringLogManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lq1/g;", "it", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends PersistentFilteringLogData>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ArrayDeque<Tuples<Long, FilteringLogEvents>> f845e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilteringLogManager f846i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDeque, FilteringLogManager filteringLogManager) {
                super(1);
                this.f845e = arrayDeque;
                this.f846i = filteringLogManager;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends PersistentFilteringLogData> list) {
                invoke2((List<PersistentFilteringLogData>) list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringLogData> it) {
                Intrinsics.m19859f(it, "it");
                ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDeque = this.f845e;
                FilteringLogManager filteringLogManager = this.f846i;
                ArrayList arrayList = new ArrayList();
                for (PersistentFilteringLogData persistentFilteringLogData : it) {
                    FilteringLogEvents filteringLogEventsM1051f2 = filteringLogManager.m1051f2(persistentFilteringLogData);
                    Tuples tuplesM21624a = filteringLogEventsM1051f2 != null ? Tuples3.m21624a(Long.valueOf(persistentFilteringLogData.getId()), filteringLogEventsM1051f2) : null;
                    if (tuplesM21624a != null) {
                        arrayList.add(tuplesM21624a);
                    }
                }
                arrayDeque.addAll(filteringLogManager.m1067w2(arrayList));
            }
        }

        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayDeque<Tuples<Long, FilteringLogEvents>> invoke() {
            ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDeque = new ArrayDeque<>();
            FilteringLogManager filteringLogManager = FilteringLogManager.this;
            try {
                filteringLogManager.m1059n2(null, new a(arrayDeque, filteringLogManager));
            } catch (Throwable th) {
                FilteringLogManager.f817t.error("Can't init events, when get filtering log data, return empty list", th);
            }
            return arrayDeque;
        }
    }

    /* JADX INFO: renamed from: E.l$g */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ScheduledWork scheduledWork;
            if (FilteringLogManager.this.updatePersistentFilteringLogTaskId != null && (scheduledWork = FilteringLogManager.this.updatePersistentFilteringLogTaskId) != null) {
                scheduledWork.cancel();
            }
            FilteringLogManager.this.m1068x2();
        }
    }

    /* JADX INFO: renamed from: E.l$h */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LE/l$d;", "a", "()LE/l$d;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<d> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final d invoke() {
            Tuples tuples = (Tuples) FilteringLogManager.this.m1053h2().peekFirst();
            return new d(tuples != null ? ((Number) tuples.m21610c()).longValue() + 1 : 0L, 100000);
        }
    }

    /* JADX INFO: renamed from: E.l$i */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f850i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CookieModifiedEvent f851j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BeforeRequestEvent f852k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, CookieModifiedEvent cookieModifiedEvent, BeforeRequestEvent beforeRequestEvent) {
            super(0);
            this.f850i = str;
            this.f851j = cookieModifiedEvent;
            this.f852k = beforeRequestEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            String str = this.f850i;
            String value = this.f851j.original.getValue();
            Intrinsics.m19858e(value, "getValue(...)");
            String name = this.f851j.original.getName();
            Intrinsics.m19858e(name, "getName(...)");
            String value2 = this.f851j.modified.getValue();
            Intrinsics.m19858e(value2, "getValue(...)");
            String name2 = this.f851j.modified.getName();
            Intrinsics.m19858e(name2, "getName(...)");
            NativeFilterRule[] nativeFilterRuleArr = this.f851j.appliedRules;
            BeforeRequestEvent beforeRequestEvent = this.f852k;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.ModifiedCookie(str, null, value, name, value2, name2, nativeFilterRuleArr, beforeRequestEvent.url, beforeRequestEvent.referer, beforeRequestEvent.host, System.currentTimeMillis(), 2, null), this.f850i);
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str2 = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str2));
        }
    }

    /* JADX INFO: renamed from: E.l$j */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsRequestProcessedEvent f854i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SparseArray f855j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DnsRequestProcessedEvent dnsRequestProcessedEvent, SparseArray sparseArray) {
            super(0);
            this.f854i = dnsRequestProcessedEvent;
            this.f855j = sparseArray;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            Tuples tuplesM21624a = Tuples3.m21624a(FilteringLogEventMapping.m1030d(this.f854i, new k(this.f855j)), "com.adguard.dns");
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$k */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "id", "", "a", "(I)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SparseArray<String> f856e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(SparseArray<String> sparseArray) {
            super(1);
            this.f856e = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public final String m1072a(int i9) {
            return this.f856e.get(i9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m1072a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: E.l$l */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f858i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f859j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConnectionInfo connectionInfo, Protocol protocol) {
            super(0);
            this.f858i = connectionInfo;
            this.f859j = protocol;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InetAddress address;
            FilteringLogManager.this.m1065u2();
            InetSocketAddress dstAddress = this.f858i.getDstAddress();
            String strM651t = dstAddress != null ? C0173e.f493n.m651t(dstAddress) : null;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.BlockedGQuicRequest(ConnectionInfoExtensions.m14994a(this.f858i), (dstAddress == null || (address = dstAddress.getAddress()) == null || address.isLoopbackAddress()) ? null : dstAddress, strM651t, FilteringLogEventMapping.m1029c(this.f859j, strM651t), this.f858i.getCreationTime(), System.currentTimeMillis() - this.f858i.getCreationTime()), ConnectionInfoExtensions.m14994a(this.f858i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$m */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f861i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HtmlElementRemovedEvent f862j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BeforeRequestEvent f863k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, HtmlElementRemovedEvent htmlElementRemovedEvent, BeforeRequestEvent beforeRequestEvent) {
            super(0);
            this.f861i = str;
            this.f862j = htmlElementRemovedEvent;
            this.f863k = beforeRequestEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            String str = this.f861i;
            String htmlElementName = this.f862j.htmlElementName;
            Intrinsics.m19858e(htmlElementName, "htmlElementName");
            String str2 = this.f862j.htmlElement;
            if (str2.length() > 1000) {
                Intrinsics.m19856c(str2);
                String strSubstring = str2.substring(0, 1000);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                str2 = strSubstring + "...";
            }
            String str3 = str2;
            Intrinsics.m19858e(str3, "let(...)");
            HtmlElementRemovedEvent htmlElementRemovedEvent = this.f862j;
            NativeFilterRule nativeFilterRule = htmlElementRemovedEvent.filterRule;
            String str4 = htmlElementRemovedEvent.blockedUrl;
            BeforeRequestEvent beforeRequestEvent = this.f863k;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.RemovedHtmlElement(str, htmlElementName, str3, nativeFilterRule, str4, beforeRequestEvent.url, beforeRequestEvent.referer, beforeRequestEvent.host, System.currentTimeMillis(), this.f862j.resourceType), this.f861i);
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str5 = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str5));
        }
    }

    /* JADX INFO: renamed from: E.l$n */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequestProcessedEvent f865i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TlsInfoEvent f866j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(RequestProcessedEvent requestProcessedEvent, TlsInfoEvent tlsInfoEvent) {
            super(0);
            this.f865i = requestProcessedEvent;
            this.f866j = tlsInfoEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            Tuples tuplesM21624a = Tuples3.m21624a(FilteringLogEventMapping.m1031e(this.f865i, this.f866j), this.f865i.appName);
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$o */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f868i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f869j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AbstractC0338w f870k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(ConnectionInfo connectionInfo, Protocol protocol, AbstractC0338w abstractC0338w) {
            super(0);
            this.f868i = connectionInfo;
            this.f869j = protocol;
            this.f870k = abstractC0338w;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InetAddress address;
            FilteringLogManager.this.m1065u2();
            InetSocketAddress dstAddress = this.f868i.getDstAddress();
            String strM651t = dstAddress != null ? C0173e.f493n.m651t(dstAddress) : null;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.BlockedByFirewallRequest(ConnectionInfoExtensions.m14994a(this.f868i), (dstAddress == null || (address = dstAddress.getAddress()) == null || address.isLoopbackAddress()) ? null : dstAddress, strM651t, FilteringLogEventMapping.m1029c(this.f869j, strM651t), this.f868i.getCreationTime(), System.currentTimeMillis() - this.f868i.getCreationTime(), this.f870k), ConnectionInfoExtensions.m14994a(this.f868i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$p */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f872i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f873j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NativeFilterRule f874k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(ConnectionInfo connectionInfo, Protocol protocol, NativeFilterRule nativeFilterRule) {
            super(0);
            this.f872i = connectionInfo;
            this.f873j = protocol;
            this.f874k = nativeFilterRule;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            InetSocketAddress dstAddress = this.f872i.getDstAddress();
            String strM651t = dstAddress != null ? C0173e.f493n.m651t(dstAddress) : null;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.BlockedByNetworkRuleRequest(ConnectionInfoExtensions.m14994a(this.f872i), dstAddress, strM651t, FilteringLogEventMapping.m1029c(this.f873j, strM651t), this.f872i.getCreationTime(), System.currentTimeMillis() - this.f872i.getCreationTime(), this.f874k, EnumSet.of(RequestBlockedReason.NETWORK_RULE)), ConnectionInfoExtensions.m14994a(this.f872i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$q */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f876i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f877j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f878k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f879l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(ConnectionInfo connectionInfo, Protocol protocol, long j9, long j10) {
            super(0);
            this.f876i = connectionInfo;
            this.f877j = protocol;
            this.f878k = j9;
            this.f879l = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            InetSocketAddress dstAddress = this.f876i.getDstAddress();
            String strM651t = dstAddress != null ? C0173e.f493n.m651t(dstAddress) : null;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.BypassedRequest(ConnectionInfoExtensions.m14994a(this.f876i), this.f876i.getCreationTime(), System.currentTimeMillis() - this.f876i.getCreationTime(), dstAddress, strM651t, FilteringLogEventMapping.m1029c(this.f877j, strM651t), this.f878k, this.f879l), ConnectionInfoExtensions.m14994a(this.f876i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$r */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f881i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f882j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NativeFilterRule f883k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f884l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ long f885m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ConnectionInfo connectionInfo, Protocol protocol, NativeFilterRule nativeFilterRule, long j9, long j10) {
            super(0);
            this.f881i = connectionInfo;
            this.f882j = protocol;
            this.f883k = nativeFilterRule;
            this.f884l = j9;
            this.f885m = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m1065u2();
            InetSocketAddress dstAddress = this.f881i.getDstAddress();
            String strM651t = dstAddress != null ? C0173e.f493n.m651t(dstAddress) : null;
            Tuples tuplesM21624a = Tuples3.m21624a(new FilteringLogEvents.WhitelistedByNetworkRuleRequest(ConnectionInfoExtensions.m14994a(this.f881i), dstAddress, strM651t, FilteringLogEventMapping.m1029c(this.f882j, strM651t), this.f881i.getCreationTime(), System.currentTimeMillis() - this.f881i.getCreationTime(), this.f883k, this.f884l, this.f885m), ConnectionInfoExtensions.m14994a(this.f881i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM21624a.m21608a();
            String str = (String) tuplesM21624a.m21609b();
            FilteringLogManager.this.m1053h2().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m1054i2().m1069a()), filteringLogEvents));
            while (FilteringLogManager.this.m1053h2().size() > 10000) {
                FilteringLogManager.this.m1053h2().pollLast();
            }
            FilteringLogManager.this.bus.mo23020b(Reflection.m19809b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: E.l$s */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: E.l$s$a */
        /* JADX INFO: compiled from: FilteringLogManager.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringLogManager f887e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringLogManager filteringLogManager) {
                super(0);
                this.f887e = filteringLogManager;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f887e.m1068x2();
            }
        }

        public s() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.singleThread.mo22949a(new a(FilteringLogManager.this));
        }
    }

    /* JADX INFO: renamed from: E.l$t */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class t<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return Comparisons3.m23542d((Long) ((Tuples) t9).m21610c(), (Long) ((Tuples) t10).m21610c());
        }
    }

    /* JADX INFO: renamed from: E.l$u */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "Lq1/g;", "it", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class u extends Lambda implements Function1<List<? extends PersistentFilteringLogData>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<Long> f888e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogManager f889i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ArrayList<Long> f890j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(Set<Long> set, FilteringLogManager filteringLogManager, ArrayList<Long> arrayList) {
            super(1);
            this.f888e = set;
            this.f889i = filteringLogManager;
            this.f890j = arrayList;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends PersistentFilteringLogData> list) {
            invoke2((List<PersistentFilteringLogData>) list);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<PersistentFilteringLogData> it) {
            Intrinsics.m19859f(it, "it");
            Set<Long> set = this.f888e;
            FilteringLogManager filteringLogManager = this.f889i;
            ArrayList<Long> arrayList = this.f890j;
            for (PersistentFilteringLogData persistentFilteringLogData : it) {
                if (!set.contains(Long.valueOf(persistentFilteringLogData.getId())) || filteringLogManager.jsonSerializer.mo8706a(persistentFilteringLogData.getEvent(), FilteringLogEvents.INSTANCE) == null) {
                    arrayList.add(Long.valueOf(persistentFilteringLogData.getId()));
                }
            }
        }
    }

    public FilteringLogManager(FilteringLogStorage storage, Bus bus, Configurations configurations, InterfaceC7168a fsAdapter, AndroidZipperFactory zipperFactory, ManagedAppsProvider appsProvider, JsonSerializer2 jsonSerializer, FilterAppsStore filterAppsStore, Threading threading) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(zipperFactory, "zipperFactory");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(filterAppsStore, "filterAppsStore");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.bus = bus;
        this.configurations = configurations;
        this.fsAdapter = fsAdapter;
        this.zipperFactory = zipperFactory;
        this.appsProvider = appsProvider;
        this.jsonSerializer = jsonSerializer;
        this.filterAppsStore = filterAppsStore;
        this.threading = threading;
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("filtering-log");
        this.singleThread = serialWorkExecutorMo22973b;
        this.assistant = new b();
        this.defaultFilteringSettings = ProxyUtils.getDefaultFilteringSettings();
        this.filterAppsHandler = new FilterAppsHandler(bus, appsProvider, filterAppsStore, threading);
        this.events = LazyJVM.m21605a(new f());
        this.idFactory = LazyJVM.m21605a(new h());
        serialWorkExecutorMo22973b.mo22949a(a.f834e);
    }

    /* JADX INFO: renamed from: o2 */
    public static /* synthetic */ void m1047o2(FilteringLogManager filteringLogManager, Integer num, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            num = Integer.valueOf(JsonLocation.MAX_CONTENT_SNIPPET);
        }
        filteringLogManager.m1059n2(num, function1);
    }

    /* JADX INFO: renamed from: d2 */
    public final void m1049d2() {
        this.singleThread.mo22949a(new e());
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: e2, reason: merged with bridge method [inline-methods] */
    public FilteringLogImpExData mo44P1() {
        FilteringLogImpExData filteringLogImpExData = new FilteringLogImpExData();
        filteringLogImpExData.m5891n(this.storage.mo22916i());
        filteringLogImpExData.m5890m(this.storage.mo22911d());
        filteringLogImpExData.m5889l(this.storage.mo22919l());
        filteringLogImpExData.m5892o(this.storage.mo22912e());
        filteringLogImpExData.m5887j(this.filterAppsHandler.m842b());
        filteringLogImpExData.m5888k(this.storage.mo22914g());
        filteringLogImpExData.m5893p(this.storage.mo22909b());
        return filteringLogImpExData;
    }

    /* JADX INFO: renamed from: f2 */
    public final FilteringLogEvents m1051f2(PersistentFilteringLogData persistentFilteringLogData) {
        FilteringLogEvents filteringLogEvents = (FilteringLogEvents) this.jsonSerializer.mo8706a(persistentFilteringLogData.getEvent(), FilteringLogEvents.INSTANCE);
        if (filteringLogEvents != null) {
            return filteringLogEvents;
        }
        f817t.warn("Failed to deserialize event " + persistentFilteringLogData);
        return null;
    }

    /* JADX INFO: renamed from: g2 */
    public final Future<Unit> m1052g2() {
        return WorkExecutor2.m23010a(this.singleThread, new g());
    }

    /* JADX INFO: renamed from: h2 */
    public final ArrayDeque<Tuples<Long, FilteringLogEvents>> m1053h2() {
        return (ArrayDeque) this.events.getValue();
    }

    /* JADX INFO: renamed from: i2 */
    public final d m1054i2() {
        return (d) this.idFactory.getValue();
    }

    /* JADX INFO: renamed from: j2 */
    public final void m1055j2(CookieModifiedEvent event, BeforeRequestEvent requestEvent, String packageName) {
        Intrinsics.m19859f(event, "event");
        Intrinsics.m19859f(requestEvent, "requestEvent");
        Intrinsics.m19859f(packageName, "packageName");
        this.singleThread.mo22949a(new i(packageName, event, requestEvent));
    }

    /* JADX INFO: renamed from: k2 */
    public final void m1056k2(DnsRequestProcessedEvent event, SparseArray<String> upstreams) {
        Intrinsics.m19859f(event, "event");
        Intrinsics.m19859f(upstreams, "upstreams");
        this.singleThread.mo22949a(new j(event, upstreams));
    }

    /* JADX INFO: renamed from: l2 */
    public final void m1057l2(ConnectionInfo connectionInfo, Protocol protocol) {
        Intrinsics.m19859f(connectionInfo, "connectionInfo");
        Intrinsics.m19859f(protocol, "protocol");
        this.singleThread.mo22949a(new l(connectionInfo, protocol));
    }

    /* JADX INFO: renamed from: m2 */
    public final void m1058m2(HtmlElementRemovedEvent event, BeforeRequestEvent requestEvent, String packageName) {
        Intrinsics.m19859f(event, "event");
        Intrinsics.m19859f(requestEvent, "requestEvent");
        Intrinsics.m19859f(packageName, "packageName");
        this.singleThread.mo22949a(new m(packageName, event, requestEvent));
    }

    /* JADX INFO: renamed from: n2 */
    public final void m1059n2(Integer pageSize, Function1<? super List<PersistentFilteringLogData>, Unit> process) {
        int iIntValue = pageSize != null ? pageSize.intValue() : -1;
        int i9 = 0;
        while (true) {
            List<PersistentFilteringLogData> listMo22917j = this.storage.mo22917j(iIntValue, i9);
            if (listMo22917j.isEmpty()) {
                return;
            }
            process.invoke(listMo22917j);
            if (iIntValue == -1) {
                return;
            } else {
                i9 += iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: p2 */
    public final void m1060p2(RequestProcessedEvent event, TlsInfoEvent tlsInfo) {
        Intrinsics.m19859f(event, "event");
        if (Intrinsics.m19854a(event.host, this.defaultFilteringSettings.getInjectionsHost())) {
            return;
        }
        this.singleThread.mo22949a(new n(event, tlsInfo));
    }

    /* JADX INFO: renamed from: q2 */
    public final void m1061q2(ConnectionInfo connectionInfo, Protocol protocol, AbstractC0338w firewallBlockingStrategy) {
        Intrinsics.m19859f(connectionInfo, "connectionInfo");
        Intrinsics.m19859f(protocol, "protocol");
        Intrinsics.m19859f(firewallBlockingStrategy, "firewallBlockingStrategy");
        this.singleThread.mo22949a(new o(connectionInfo, protocol, firewallBlockingStrategy));
    }

    /* JADX INFO: renamed from: r2 */
    public final void m1062r2(ConnectionInfo connectionInfo, NativeFilterRule rule, Protocol protocol) {
        Intrinsics.m19859f(connectionInfo, "connectionInfo");
        Intrinsics.m19859f(rule, "rule");
        Intrinsics.m19859f(protocol, "protocol");
        this.singleThread.mo22949a(new p(connectionInfo, protocol, rule));
    }

    /* JADX INFO: renamed from: s2 */
    public final void m1063s2(ConnectionInfo connectionInfo, Protocol protocol, long sent, long received) {
        Intrinsics.m19859f(connectionInfo, "connectionInfo");
        Intrinsics.m19859f(protocol, "protocol");
        this.singleThread.mo22949a(new q(connectionInfo, protocol, sent, received));
    }

    /* JADX INFO: renamed from: t2 */
    public final void m1064t2(ConnectionInfo connectionInfo, Protocol protocol, NativeFilterRule rule, long sent, long received) {
        Intrinsics.m19859f(connectionInfo, "connectionInfo");
        Intrinsics.m19859f(protocol, "protocol");
        Intrinsics.m19859f(rule, "rule");
        this.singleThread.mo22949a(new r(connectionInfo, protocol, rule, sent, received));
    }

    /* JADX INFO: renamed from: u2 */
    public final void m1065u2() {
        if (this.updatePersistentFilteringLogTaskId != null) {
            return;
        }
        ScheduledWork scheduledWorkMo22950d = this.threading.getBackground().mo22950d(PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS, new s());
        this.updatePersistentFilteringLogTaskId = scheduledWorkMo22950d;
        f817t.debug("Filtering log events saving has been scheduled. TaskID: " + scheduledWorkMo22950d);
    }

    /* JADX INFO: renamed from: v2 */
    public final PersistentFilteringLogData m1066v2(Tuples<Long, ? extends FilteringLogEvents> tuples) {
        String strMo8708c;
        FilteringLogEvents filteringLogEventsM21611d = tuples.m21611d();
        FilteringLogEvents filteringLogEvents = filteringLogEventsM21611d instanceof JsonSerializable2 ? filteringLogEventsM21611d : null;
        if (filteringLogEvents == null || (strMo8708c = this.jsonSerializer.mo8708c(filteringLogEvents)) == null) {
            strMo8708c = "";
        }
        PersistentFilteringLogData persistentFilteringLogData = new PersistentFilteringLogData(strMo8708c);
        persistentFilteringLogData.m23319c(tuples.m21610c().longValue());
        return persistentFilteringLogData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w2 */
    public final List<Tuples<Long, FilteringLogEvents>> m1067w2(List<? extends Tuples<Long, ? extends FilteringLogEvents>> list) {
        Object objM21913f0;
        try {
            if (list.isEmpty()) {
                return list;
            }
            List listM21893S0 = _Collections.m21893S0(list, new t());
            if (((Number) ((Tuples) _Collections.m21934x0(listM21893S0)).m21610c()).longValue() < 100000) {
                return _Collections.m21885K0(listM21893S0);
            }
            Iterator it = listM21893S0.iterator();
            int i9 = 0;
            while (true) {
                objM21913f0 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (i9 != listM21893S0.size() - 1) {
                    objM21913f0 = _Collections.m21913f0(listM21893S0, i9 + 1);
                }
                Tuples tuples = (Tuples) objM21913f0;
                Tuples tuples2 = (Tuples) next;
                if (tuples != null && ((Number) tuples2.m21610c()).longValue() != ((Number) tuples.m21610c()).longValue() - 1) {
                    objM21913f0 = next;
                    break;
                }
                i9++;
            }
            Tuples tuples3 = (Tuples) objM21913f0;
            if (tuples3 == null) {
                return _Collections.m21885K0(listM21893S0);
            }
            int iIndexOf = listM21893S0.indexOf(tuples3) + 1;
            return _Collections.m21885K0(_Collections.m21882H0(listM21893S0.subList(iIndexOf, listM21893S0.size()), listM21893S0.subList(0, iIndexOf)));
        } catch (Throwable th) {
            f817t.warn("Failed to sort events with ID", th);
            return list;
        }
    }

    /* JADX INFO: renamed from: x2 */
    public final void m1068x2() {
        f817t.info("Request 'update persistent filtering log' received");
        try {
            ArrayList arrayList = new ArrayList();
            ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDequeM1053h2 = m1053h2();
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayDequeM1053h2, 10));
            Iterator<T> it = arrayDequeM1053h2.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Number) ((Tuples) it.next()).m21610c()).longValue()));
            }
            m1047o2(this, null, new u(_Collections.m21910d1(arrayList2), this, arrayList), 1, null);
            this.storage.mo22915h(arrayList);
            FilteringLogStorage filteringLogStorage = this.storage;
            ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDequeM1053h3 = m1053h2();
            ArrayList arrayList3 = new ArrayList(Iterables2.m22336x(arrayDequeM1053h3, 10));
            Iterator<T> it2 = arrayDequeM1053h3.iterator();
            while (it2.hasNext()) {
                Tuples<Long, ? extends FilteringLogEvents> tuples = (Tuples) it2.next();
                Intrinsics.m19856c(tuples);
                arrayList3.add(m1066v2(tuples));
            }
            filteringLogStorage.mo22918k(arrayList3);
            this.updatePersistentFilteringLogTaskId = null;
        } catch (Throwable th) {
            f817t.error("Can't update persistent filtering log", th);
        }
    }
}
