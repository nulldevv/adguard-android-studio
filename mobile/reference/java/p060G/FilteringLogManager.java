package p060G;

import android.net.Uri;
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
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p002A1.FilteringLogStorage;
import p012B1.PersistentFilteringLogData;
import p016B5.FileType;
import p026C5.OptionalHolder;
import p032D1.Configurations;
import p066G5.C0661e;
import p070H.AbstractC0712w;
import p220W.FilteringLogImpExData;
import p220W.FilteringLogImpexParamsApplier;
import p220W.FilteringLogImpexParamsProvider;
import p234X3.JsonSerializable2;
import p234X3.JsonSerializer2;
import p265a4.ListSerializer;
import p291c4.SerializedJsonView;
import p308d3.ResourceType;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Collections;
import p337g.ConnectionInfoExtensions;
import p348h.ManagedAppsProvider;
import p367i7.Comparisons;
import p407m3.Bus;
import p407m3.Future;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p452q4.InterfaceC9980a;
import p463r4.AndroidZipperFactory;
import p463r4.ZipCompression;
import p463r4.Zippable;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p569l3.Function2;

/* JADX INFO: renamed from: G.n, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 Ã\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\bÄ\u0001suwy{}BO\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010%\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\u0018\u0010$\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0012\u0004\u0012\u00020\u001c0!H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010(J7\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*0\"*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*0\"H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\u0004\u0018\u00010,*\u00020#H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020#*\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*H\u0002¢\u0006\u0004\b1\u00102J%\u00109\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J%\u0010=\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\u0006\u0010<\u001a\u00020;2\u0006\u00106\u001a\u000205¢\u0006\u0004\b=\u0010>J#\u0010D\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020?2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205¢\u0006\u0004\bF\u0010GJ-\u0010J\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u00020+¢\u0006\u0004\bJ\u0010KJ\u001f\u0010O\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020L2\b\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bO\u0010PJ%\u0010U\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020Q2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020B¢\u0006\u0004\bU\u0010VJ%\u0010X\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020W2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020B¢\u0006\u0004\bX\u0010YJ5\u0010Z\u001a\u00020\u001c2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010<\u001a\u00020;2\u0006\u0010H\u001a\u00020+2\u0006\u0010I\u001a\u00020+¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*0\"¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020B¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u0004\u0018\u00010,2\u0006\u0010b\u001a\u00020+¢\u0006\u0004\bc\u0010dJ\r\u0010e\u001a\u00020\u001c¢\u0006\u0004\be\u0010(J\u000f\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020\u001c2\u0006\u0010i\u001a\u00020fH\u0016¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\u001cH\u0016¢\u0006\u0004\bl\u0010(J\u000f\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bn\u0010oJ\u0013\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001c0p¢\u0006\u0004\bq\u0010rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\"\u0010\u0095\u0001\u001a\r \u0092\u0001*\u0005\u0018\u00010\u0091\u00010\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R3\u0010\u009f\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020,0*0\u009a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R!\u0010¤\u0001\u001a\u00030 \u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¡\u0001\u0010\u009c\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R:\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030¦\u00010¥\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030¦\u00010¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R:\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¥\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030\u00ad\u00010¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b®\u0001\u0010©\u0001\"\u0006\b¯\u0001\u0010«\u0001R:\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010¥\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b²\u0001\u0010©\u0001\"\u0006\b³\u0001\u0010«\u0001R:\u0010¸\u0001\u001a\n\u0012\u0005\u0012\u00030µ\u00010¥\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030µ\u00010¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¶\u0001\u0010©\u0001\"\u0006\b·\u0001\u0010«\u0001R8\u0010»\u0001\u001a\t\u0012\u0004\u0012\u00020B0¥\u00012\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020B0¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b¹\u0001\u0010©\u0001\"\u0006\bº\u0001\u0010«\u0001R)\u0010¿\u0001\u001a\u00020m2\u0007\u0010§\u0001\u001a\u00020m8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¼\u0001\u0010o\"\u0006\b½\u0001\u0010¾\u0001R8\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020B0¥\u00012\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020B0¥\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÀ\u0001\u0010©\u0001\"\u0006\bÁ\u0001\u0010«\u0001¨\u0006Å\u0001"}, m34209d2 = {"LG/n;", "LW/c;", "LW/b;", "LG/m;", "LA1/c;", "storage", "Lm3/e;", "bus", "LD1/a;", "configurations", "Lq4/a;", "fsAdapter", "Lr4/b;", "zipperFactory", "Lh/l;", "appsProvider", "LX3/c;", "jsonSerializer", "LG/c;", "filterAppsStore", "Lm3/N;", "threading", "<init>", "(LA1/c;Lm3/e;LD1/a;Lq4/a;Lr4/b;Lh/l;LX3/c;LG/c;Lm3/N;)V", "Landroid/net/Uri;", "uri", "LG/n$g;", "progressHolder", "Le7/E;", "Rb", "(Landroid/net/Uri;LG/n$g;)V", "", "pageSize", "Lkotlin/Function1;", "", "LB1/g;", "process", "ac", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", "jc", "()V", "mc", "Le7/n;", "", "LG/h;", "lc", "(Ljava/util/List;)Ljava/util/List;", "Pb", "(LB1/g;)LG/h;", "kc", "(Le7/n;)LB1/g;", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "connectionInfo", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "LH/w;", "firewallBlockingStrategy", "dc", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;LH/w;)V", "Lcom/adguard/filter/NativeFilterRule;", "rule", "ec", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/filter/NativeFilterRule;Lcom/adguard/corelibs/network/Protocol;)V", "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;", NotificationCompat.CATEGORY_EVENT, "Landroid/util/SparseArray;", "", "upstreams", "Xb", "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;Landroid/util/SparseArray;)V", "Yb", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;)V", "sent", "received", "fc", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;JJ)V", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "tlsInfo", "cc", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V", "Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;", "Lcom/adguard/corelibs/proxy/BeforeRequestEvent;", "requestEvent", "packageName", "Zb", "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent;", "Wb", "(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;Lcom/adguard/corelibs/proxy/BeforeRequestEvent;Ljava/lang/String;)V", "gc", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Lcom/adguard/filter/NativeFilterRule;JJ)V", "ic", "()Ljava/util/List;", "Qb", "(Landroid/net/Uri;)V", "Tb", "()Ljava/lang/String;", "id", "hc", "(J)LG/h;", "Nb", "LW/a;", "Ob", "()LW/a;", "params", "Mb", "(LW/a;)V", "N6", "", "C7", "()Z", "Lm3/s;", "Sb", "()Lm3/s;", "c", "LA1/c;", DateTokenConverter.CONVERTER_KEY, "Lm3/e;", "e", "LD1/a;", "f", "Lq4/a;", "g", "Lr4/b;", "h", "Lh/l;", IntegerTokenConverter.CONVERTER_KEY, "LX3/c;", "j", "LG/c;", "k", "Lm3/N;", "Lm3/L;", "l", "Lm3/L;", "singleThread", "LG/n$b;", "m", "LG/n$b;", "assistant", "Lm3/H;", "n", "Lm3/H;", "updatePersistentFilteringLogTaskId", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "o", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultFilteringSettings", "LG/b;", "p", "LG/b;", "filterAppsHandler", "Ljava/util/ArrayDeque;", "q", "Le7/g;", "Ub", "()Ljava/util/ArrayDeque;", "events", "LG/n$h;", "r", "Vb", "()LG/n$h;", "idFactory", "", "LG/g;", "value", "T9", "()Ljava/util/Set;", "o7", "(Ljava/util/Set;)V", "filterRequestTypes", "LG/f;", "A5", "s6", "filterRequestOrigins", "LG/e;", "S2", "O2", "filterEventTypes", "Ld3/a;", "R0", "e2", "filterResourceTypes", "U0", "D", "filterApps", "z", "fa", "(Z)V", "showUniqueUrlsOnly", "K1", "c2", "filterCompanies", "s", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringLogManager implements FilteringLogImpexParamsProvider, FilteringLogImpexParamsApplier, FilteringLogFilterSettings {

    /* JADX INFO: renamed from: t */
    public static final Logger2 f2319t = LoggerFactory.f756a.m1215b(Reflection.m34216b(FilteringLogManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringLogStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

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
    public final C11765b assistant;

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

    /* JADX INFO: renamed from: G.n$A */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: G.n$A$a */
        /* JADX INFO: compiled from: FilteringLogManager.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringLogManager f2337e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringLogManager filteringLogManager) {
                super(0);
                this.f2337e = filteringLogManager;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f2337e.m3602mc();
            }
        }

        public A() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.singleThread.mo34931d(new a(FilteringLogManager.this));
        }
    }

    /* JADX INFO: renamed from: G.n$B */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d((Long) ((Tuples) t10).m27666c(), (Long) ((Tuples) t11).m27666c());
        }
    }

    /* JADX INFO: renamed from: G.n$C */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LB1/g;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements Function1<List<? extends PersistentFilteringLogData>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<Long> f2338e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilteringLogManager f2339i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ArrayList<Long> f2340j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(Set<Long> set, FilteringLogManager filteringLogManager, ArrayList<Long> arrayList) {
            super(1);
            this.f2338e = set;
            this.f2339i = filteringLogManager;
            this.f2340j = arrayList;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends PersistentFilteringLogData> list) {
            invoke2((List<PersistentFilteringLogData>) list);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(List<PersistentFilteringLogData> it) {
            Intrinsics3.m34267g(it, "it");
            Set<Long> set = this.f2338e;
            FilteringLogManager filteringLogManager = this.f2339i;
            ArrayList<Long> arrayList = this.f2340j;
            for (PersistentFilteringLogData persistentFilteringLogData : it) {
                if (!set.contains(Long.valueOf(persistentFilteringLogData.getId())) || filteringLogManager.jsonSerializer.mo13517b(persistentFilteringLogData.getEvent(), FilteringLogEvents.INSTANCE) == null) {
                    arrayList.add(Long.valueOf(persistentFilteringLogData.getId()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: G.n$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11764a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C11764a f2341e = new C11764a();

        public C11764a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.f2319t.info("Filtering Log manager is initialized");
        }
    }

    /* JADX INFO: renamed from: G.n$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u0013\u0010\tR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\f\u0010\tR\u001a\u0010\u001c\u001a\u00020\u00188\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LG/n$b;", "", "<init>", "()V", "", "LG/g;", "a", "Ljava/util/Set;", "e", "()Ljava/util/Set;", "defaultFilterRequestTypes", "LG/f;", "b", DateTokenConverter.CONVERTER_KEY, "defaultFilterRequestOrigins", "LG/e;", "c", "defaultFilterEventTypes", "Ld3/a;", "f", "defaultFilterResourceTypes", "", "defaultFilterApps", "defaultFilterCompanies", "", "g", "Z", "()Z", "defaultShowUniqueUrlsOnly", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11765b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Set<FilterRequestType> defaultFilterRequestTypes = _Collections.m28202d1(FilterRequestType.getEntries());

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Set<FilterRequestOrigin> defaultFilterRequestOrigins = _Collections.m28202d1(FilterRequestOrigin.getEntries());

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Set<FilterEventType> defaultFilterEventTypes = _Collections.m28202d1(FilterEventType.getEntries());

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Set<ResourceType> defaultFilterResourceTypes;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Set<String> defaultFilterApps;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Set<String> defaultFilterCompanies;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean defaultShowUniqueUrlsOnly;

        public C11765b() {
            EnumSet enumSetAllOf = EnumSet.allOf(ResourceType.class);
            enumSetAllOf.remove(ResourceType.ANY);
            Intrinsics3.m34266f(enumSetAllOf, "apply(...)");
            this.defaultFilterResourceTypes = enumSetAllOf;
            this.defaultFilterApps = Sets2.m28321d();
            this.defaultFilterCompanies = Sets2.m28321d();
        }

        /* JADX INFO: renamed from: a */
        public final Set<String> m3603a() {
            return this.defaultFilterApps;
        }

        /* JADX INFO: renamed from: b */
        public final Set<String> m3604b() {
            return this.defaultFilterCompanies;
        }

        /* JADX INFO: renamed from: c */
        public final Set<FilterEventType> m3605c() {
            return this.defaultFilterEventTypes;
        }

        /* JADX INFO: renamed from: d */
        public final Set<FilterRequestOrigin> m3606d() {
            return this.defaultFilterRequestOrigins;
        }

        /* JADX INFO: renamed from: e */
        public final Set<FilterRequestType> m3607e() {
            return this.defaultFilterRequestTypes;
        }

        /* JADX INFO: renamed from: f */
        public final Set<ResourceType> m3608f() {
            return this.defaultFilterResourceTypes;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getDefaultShowUniqueUrlsOnly() {
            return this.defaultShowUniqueUrlsOnly;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Final' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: G.n$d */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\b\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, m34209d2 = {"LG/n$d;", "", "", "fileName", "Landroid/net/Uri;", "uri", "<init>", "(Ljava/lang/String;ILjava/lang/String;Landroid/net/Uri;)V", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "(Ljava/lang/String;Landroid/net/Uri;)LG/n$d;", "Ljava/lang/String;", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "setUri", "(Landroid/net/Uri;)V", "Success", "Fail", "Final", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d Final;
        private String fileName;
        private Uri uri;
        public static final d Success = new d("Success", 0, null, null, 3, null);
        public static final d Fail = new d("Fail", 1, null, null, 3, null);

        private static final /* synthetic */ d[] $values() {
            return new d[]{Success, Fail, Final};
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Object[] objArr = 0 == true ? 1 : 0;
            Final = new d("Final", 2, objArr, null, 3, null);
            d[] dVarArr$values = $values();
            $VALUES = dVarArr$values;
            $ENTRIES = EnumEntries2.m35125a(dVarArr$values);
        }

        private d(String str, int i10, String str2, Uri uri) {
            super(str, i10);
            this.fileName = str2;
            this.uri = uri;
        }

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final void setFileName(String str) {
            this.fileName = str;
        }

        public final void setUri(Uri uri) {
            this.uri = uri;
        }

        public final d with(String fileName, Uri uri) {
            this.fileName = fileName;
            this.uri = uri;
            return this;
        }

        public /* synthetic */ d(String str, int i10, String str2, Uri uri, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, (i11 & 1) != 0 ? null : str2, (i11 & 2) != 0 ? null : uri);
        }
    }

    /* JADX INFO: renamed from: G.n$e, reason: from toString */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m34209d2 = {"LG/n$e;", "LX3/b;", "", "id", "LG/h;", NotificationCompat.CATEGORY_EVENT, "<init>", "(JLG/h;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "J", "getId", "()J", IntegerTokenConverter.CONVERTER_KEY, "LG/h;", "getEvent", "()LG/h;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ExportItem implements JsonSerializable2 {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final long id;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final FilteringLogEvents event;

        public ExportItem(long j10, FilteringLogEvents event) {
            Intrinsics3.m34267g(event, "event");
            this.id = j10;
            this.event = event;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExportItem)) {
                return false;
            }
            ExportItem exportItem = (ExportItem) other;
            return this.id == exportItem.id && Intrinsics3.m34262b(this.event, exportItem.event);
        }

        public int hashCode() {
            return (Long.hashCode(this.id) * 31) + this.event.hashCode();
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13998f("id", Long.valueOf(this.id));
            view.mo13995c(NotificationCompat.CATEGORY_EVENT, this.event);
        }

        public String toString() {
            return "ExportItem(id=" + this.id + ", event=" + this.event + ")";
        }
    }

    /* JADX INFO: renamed from: G.n$f */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LG/n$f;", "", "", "percentage", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int percentage;

        public f(int i10) {
            this.percentage = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPercentage() {
            return this.percentage;
        }
    }

    /* JADX INFO: renamed from: G.n$g */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LG/n$g;", "", "Lm3/e;", "bus", "<init>", "(Lm3/e;)V", "", "absolutePercentage", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(D)V", "c", "()V", "a", "b", "Lm3/e;", "", "I", "percentage", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Bus bus;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int percentage;

        public g(Bus bus) {
            Intrinsics3.m34267g(bus, "bus");
            this.bus = bus;
        }

        /* JADX INFO: renamed from: a */
        public final void m3611a() {
            this.bus.mo35001a(Reflection.m34216b(f.class), new f(100));
        }

        /* JADX INFO: renamed from: b */
        public final void m3612b() {
            this.bus.mo35001a(Reflection.m34216b(f.class), new f(-1));
        }

        /* JADX INFO: renamed from: c */
        public final void m3613c() {
            this.bus.mo35001a(Reflection.m34216b(f.class), new f(0));
        }

        /* JADX INFO: renamed from: d */
        public final void m3614d(double absolutePercentage) {
            int iMax = Math.max(_Ranges.m40826j((int) absolutePercentage, 0, 100), this.percentage);
            if (iMax != this.percentage) {
                this.percentage = iMax;
                this.bus.mo35001a(Reflection.m34216b(f.class), new f(iMax));
            }
        }
    }

    /* JADX INFO: renamed from: G.n$h */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\r\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LG/n$h;", "", "", "startValue", "", "limit", "<init>", "(JI)V", "a", "()J", "I", "b", "J", "currentValue", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int limit;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long currentValue;

        public h(long j10, int i10) {
            this.limit = i10;
            this.currentValue = j10;
        }

        /* JADX INFO: renamed from: a */
        public final synchronized long m3615a() {
            long j10;
            j10 = this.currentValue;
            long j11 = 1 + j10;
            this.currentValue = j11;
            if (j11 > this.limit) {
                this.currentValue = 0L;
            }
            return j10;
        }
    }

    /* JADX INFO: renamed from: G.n$i */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.f2319t.info("Request 'clear all filtering logs' received");
            FilteringLogManager.this.m3585Ub().clear();
            try {
                FilteringLogManager.this.storage.mo34L1();
                FilteringLogManager.this.updatePersistentFilteringLogTaskId = null;
                FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(""));
            } catch (Throwable th) {
                FilteringLogManager.f2319t.error("Can't clear all filtering logs", th);
            }
        }
    }

    /* JADX INFO: renamed from: G.n$j */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/ArrayDeque;", "Le7/n;", "", "LG/h;", "a", "()Ljava/util/ArrayDeque;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<ArrayDeque<Tuples<? extends Long, ? extends FilteringLogEvents>>> {

        /* JADX INFO: renamed from: G.n$j$a */
        /* JADX INFO: compiled from: FilteringLogManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LB1/g;", "it", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<? extends PersistentFilteringLogData>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ArrayDeque<Tuples<Long, FilteringLogEvents>> f2358e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilteringLogManager f2359i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDeque, FilteringLogManager filteringLogManager) {
                super(1);
                this.f2358e = arrayDeque;
                this.f2359i = filteringLogManager;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends PersistentFilteringLogData> list) {
                invoke2((List<PersistentFilteringLogData>) list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<PersistentFilteringLogData> it) {
                Intrinsics3.m34267g(it, "it");
                ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDeque = this.f2358e;
                FilteringLogManager filteringLogManager = this.f2359i;
                ArrayList arrayList = new ArrayList();
                for (PersistentFilteringLogData persistentFilteringLogData : it) {
                    FilteringLogEvents filteringLogEventsM3580Pb = filteringLogManager.m3580Pb(persistentFilteringLogData);
                    Tuples tuplesM27680a = filteringLogEventsM3580Pb != null ? Tuples3.m27680a(Long.valueOf(persistentFilteringLogData.getId()), filteringLogEventsM3580Pb) : null;
                    if (tuplesM27680a != null) {
                        arrayList.add(tuplesM27680a);
                    }
                }
                arrayDeque.addAll(filteringLogManager.m3601lc(arrayList));
            }
        }

        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ArrayDeque<Tuples<Long, FilteringLogEvents>> invoke() {
            ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDeque = new ArrayDeque<>();
            FilteringLogManager filteringLogManager = FilteringLogManager.this;
            try {
                filteringLogManager.m3591ac(null, new a(arrayDeque, filteringLogManager));
            } catch (Throwable th) {
                FilteringLogManager.f2319t.error("Can't init events, when get filtering log data, return empty list", th);
            }
            return arrayDeque;
        }
    }

    /* JADX INFO: renamed from: G.n$k */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Uri f2361i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Uri uri) {
            super(0);
            this.f2361i = uri;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            g gVar = new g(FilteringLogManager.this.bus);
            try {
                if (this.f2361i == null) {
                    throw new IOException("Unable to export recent activity: uri is null");
                }
                String strMo9408e = FilteringLogManager.this.fsAdapter.mo9408e(this.f2361i);
                FilteringLogManager.this.m3582Rb(this.f2361i, gVar);
                FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(d.class), d.Success.with(strMo9408e, this.f2361i));
            } catch (Throwable th) {
                FilteringLogManager.f2319t.error("Failed to export recent activity", th);
                gVar.m3612b();
                Uri uri = this.f2361i;
                if (uri != null) {
                    FilteringLogManager.this.fsAdapter.mo9415l(uri);
                }
                FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(d.class), d.Fail);
            }
        }
    }

    /* JADX INFO: renamed from: G.n$l */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "progress", "Le7/E;", "a", "(D)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Double, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ g f2362e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(g gVar) {
            super(1);
            this.f2362e = gVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m3617a(double d10) {
            this.f2362e.m3614d(((double) 40) + (((double) 55) * _Ranges.m40824h(d10, 0.0d, 1.0d)));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d10) {
            m3617a(d10.doubleValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: G.n$m */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {
        public m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ScheduledWork scheduledWork;
            if (FilteringLogManager.this.updatePersistentFilteringLogTaskId != null && (scheduledWork = FilteringLogManager.this.updatePersistentFilteringLogTaskId) != null) {
                scheduledWork.cancel();
            }
            FilteringLogManager.this.m3602mc();
        }
    }

    /* JADX INFO: renamed from: G.n$n */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LG/n$h;", "a", "()LG/n$h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<h> {
        public n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final h invoke() {
            Tuples tuples = (Tuples) FilteringLogManager.this.m3585Ub().peekFirst();
            return new h(tuples != null ? ((Number) tuples.m27666c()).longValue() + 1 : 0L, 100000);
        }
    }

    /* JADX INFO: renamed from: G.n$o */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f2366i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CookieModifiedEvent f2367j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BeforeRequestEvent f2368k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, CookieModifiedEvent cookieModifiedEvent, BeforeRequestEvent beforeRequestEvent) {
            super(0);
            this.f2366i = str;
            this.f2367j = cookieModifiedEvent;
            this.f2368k = beforeRequestEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            String str = this.f2366i;
            String value = this.f2367j.original.getValue();
            Intrinsics3.m34266f(value, "getValue(...)");
            String name = this.f2367j.original.getName();
            Intrinsics3.m34266f(name, "getName(...)");
            String value2 = this.f2367j.modified.getValue();
            Intrinsics3.m34266f(value2, "getValue(...)");
            String name2 = this.f2367j.modified.getName();
            Intrinsics3.m34266f(name2, "getName(...)");
            NativeFilterRule[] nativeFilterRuleArr = this.f2367j.appliedRules;
            BeforeRequestEvent beforeRequestEvent = this.f2368k;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.ModifiedCookie(str, null, value, name, value2, name2, nativeFilterRuleArr, beforeRequestEvent.url, beforeRequestEvent.referer, beforeRequestEvent.host, System.currentTimeMillis(), 2, null), this.f2366i);
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str2 = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str2));
        }
    }

    /* JADX INFO: renamed from: G.n$p */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsRequestProcessedEvent f2370i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SparseArray f2371j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(DnsRequestProcessedEvent dnsRequestProcessedEvent, SparseArray sparseArray) {
            super(0);
            this.f2370i = dnsRequestProcessedEvent;
            this.f2371j = sparseArray;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            Tuples tuplesM27680a = Tuples3.m27680a(FilteringLogEventMapping.m3540d(this.f2370i, new q(this.f2371j)), "com.adguard.dns");
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$q */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "id", "", "a", "(I)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements Function1<Integer, String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SparseArray<String> f2372e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(SparseArray<String> sparseArray) {
            super(1);
            this.f2372e = sparseArray;
        }

        /* JADX INFO: renamed from: a */
        public final String m3619a(int i10) {
            return this.f2372e.get(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m3619a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: G.n$r */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f2374i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f2375j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ConnectionInfo connectionInfo, Protocol protocol) {
            super(0);
            this.f2374i = connectionInfo;
            this.f2375j = protocol;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InetAddress address;
            FilteringLogManager.this.m3599jc();
            InetSocketAddress dstAddress = this.f2374i.getDstAddress();
            String strM3783z = dstAddress != null ? C0661e.f2609n.m3783z(dstAddress) : null;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.BlockedGQuicRequest(ConnectionInfoExtensions.m28731a(this.f2374i), (dstAddress == null || (address = dstAddress.getAddress()) == null || address.isLoopbackAddress()) ? null : dstAddress, strM3783z, FilteringLogEventMapping.m3539c(this.f2375j, strM3783z), this.f2374i.getCreationTime(), System.currentTimeMillis() - this.f2374i.getCreationTime()), ConnectionInfoExtensions.m28731a(this.f2374i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$s */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f2377i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HtmlElementRemovedEvent f2378j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ BeforeRequestEvent f2379k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, HtmlElementRemovedEvent htmlElementRemovedEvent, BeforeRequestEvent beforeRequestEvent) {
            super(0);
            this.f2377i = str;
            this.f2378j = htmlElementRemovedEvent;
            this.f2379k = beforeRequestEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            String str = this.f2377i;
            String htmlElementName = this.f2378j.htmlElementName;
            Intrinsics3.m34266f(htmlElementName, "htmlElementName");
            String str2 = this.f2378j.htmlElement;
            if (str2.length() > 1000) {
                Intrinsics3.m34264d(str2);
                String strSubstring = str2.substring(0, 1000);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                str2 = strSubstring + "...";
            }
            String str3 = str2;
            Intrinsics3.m34266f(str3, "let(...)");
            HtmlElementRemovedEvent htmlElementRemovedEvent = this.f2378j;
            NativeFilterRule nativeFilterRule = htmlElementRemovedEvent.filterRule;
            String str4 = htmlElementRemovedEvent.blockedUrl;
            BeforeRequestEvent beforeRequestEvent = this.f2379k;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.RemovedHtmlElement(str, htmlElementName, str3, nativeFilterRule, str4, beforeRequestEvent.url, beforeRequestEvent.referer, beforeRequestEvent.host, System.currentTimeMillis(), this.f2378j.resourceType), this.f2377i);
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str5 = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str5));
        }
    }

    /* JADX INFO: renamed from: G.n$t */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequestProcessedEvent f2381i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TlsInfoEvent f2382j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(RequestProcessedEvent requestProcessedEvent, TlsInfoEvent tlsInfoEvent) {
            super(0);
            this.f2381i = requestProcessedEvent;
            this.f2382j = tlsInfoEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            Tuples tuplesM27680a = Tuples3.m27680a(FilteringLogEventMapping.m3541e(this.f2381i, this.f2382j), this.f2381i.appName);
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$u */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f2384i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f2385j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AbstractC0712w f2386k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(ConnectionInfo connectionInfo, Protocol protocol, AbstractC0712w abstractC0712w) {
            super(0);
            this.f2384i = connectionInfo;
            this.f2385j = protocol;
            this.f2386k = abstractC0712w;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InetAddress address;
            FilteringLogManager.this.m3599jc();
            InetSocketAddress dstAddress = this.f2384i.getDstAddress();
            String strM3783z = dstAddress != null ? C0661e.f2609n.m3783z(dstAddress) : null;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.BlockedByFirewallRequest(ConnectionInfoExtensions.m28731a(this.f2384i), (dstAddress == null || (address = dstAddress.getAddress()) == null || address.isLoopbackAddress()) ? null : dstAddress, strM3783z, FilteringLogEventMapping.m3539c(this.f2385j, strM3783z), this.f2384i.getCreationTime(), System.currentTimeMillis() - this.f2384i.getCreationTime(), this.f2386k), ConnectionInfoExtensions.m28731a(this.f2384i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$v */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f2388i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f2389j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NativeFilterRule f2390k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(ConnectionInfo connectionInfo, Protocol protocol, NativeFilterRule nativeFilterRule) {
            super(0);
            this.f2388i = connectionInfo;
            this.f2389j = protocol;
            this.f2390k = nativeFilterRule;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            InetSocketAddress dstAddress = this.f2388i.getDstAddress();
            String strM3783z = dstAddress != null ? C0661e.f2609n.m3783z(dstAddress) : null;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.BlockedByNetworkRuleRequest(ConnectionInfoExtensions.m28731a(this.f2388i), dstAddress, strM3783z, FilteringLogEventMapping.m3539c(this.f2389j, strM3783z), this.f2388i.getCreationTime(), System.currentTimeMillis() - this.f2388i.getCreationTime(), this.f2390k, EnumSet.of(RequestBlockedReason.NETWORK_RULE)), ConnectionInfoExtensions.m28731a(this.f2388i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$w */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f2392i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f2393j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f2394k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f2395l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(ConnectionInfo connectionInfo, Protocol protocol, long j10, long j11) {
            super(0);
            this.f2392i = connectionInfo;
            this.f2393j = protocol;
            this.f2394k = j10;
            this.f2395l = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            InetSocketAddress dstAddress = this.f2392i.getDstAddress();
            String strM3783z = dstAddress != null ? C0661e.f2609n.m3783z(dstAddress) : null;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.BypassedRequest(ConnectionInfoExtensions.m28731a(this.f2392i), this.f2392i.getCreationTime(), System.currentTimeMillis() - this.f2392i.getCreationTime(), dstAddress, strM3783z, FilteringLogEventMapping.m3539c(this.f2393j, strM3783z), this.f2394k, this.f2395l), ConnectionInfoExtensions.m28731a(this.f2392i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$x */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionInfo f2397i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Protocol f2398j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NativeFilterRule f2399k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ long f2400l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ long f2401m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(ConnectionInfo connectionInfo, Protocol protocol, NativeFilterRule nativeFilterRule, long j10, long j11) {
            super(0);
            this.f2397i = connectionInfo;
            this.f2398j = protocol;
            this.f2399k = nativeFilterRule;
            this.f2400l = j10;
            this.f2401m = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FilteringLogManager.this.m3599jc();
            InetSocketAddress dstAddress = this.f2397i.getDstAddress();
            String strM3783z = dstAddress != null ? C0661e.f2609n.m3783z(dstAddress) : null;
            Tuples tuplesM27680a = Tuples3.m27680a(new FilteringLogEvents.WhitelistedByNetworkRuleRequest(ConnectionInfoExtensions.m28731a(this.f2397i), dstAddress, strM3783z, FilteringLogEventMapping.m3539c(this.f2398j, strM3783z), this.f2397i.getCreationTime(), System.currentTimeMillis() - this.f2397i.getCreationTime(), this.f2399k, this.f2400l, this.f2401m), ConnectionInfoExtensions.m28731a(this.f2397i));
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) tuplesM27680a.m27664a();
            String str = (String) tuplesM27680a.m27665b();
            FilteringLogManager.this.m3585Ub().addFirst(new Tuples(Long.valueOf(FilteringLogManager.this.m3586Vb().m3615a()), filteringLogEvents));
            while (FilteringLogManager.this.m3585Ub().size() > 10000) {
                FilteringLogManager.this.m3585Ub().pollLast();
            }
            FilteringLogManager.this.bus.mo35001a(Reflection.m34216b(FilteringLogUpdatedEvent.class), new FilteringLogUpdatedEvent(str));
        }
    }

    /* JADX INFO: renamed from: G.n$y */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "LG/h;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<OptionalHolder<FilteringLogEvents>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f2403i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(long j10) {
            super(0);
            this.f2403i = j10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<FilteringLogEvents> invoke() {
            Object next;
            ArrayDeque arrayDequeM3585Ub = FilteringLogManager.this.m3585Ub();
            long j10 = this.f2403i;
            Iterator it = arrayDequeM3585Ub.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) ((Tuples) next).m27666c()).longValue() != j10);
            Tuples tuples = (Tuples) next;
            return new OptionalHolder<>(tuples != null ? (FilteringLogEvents) tuples.m27667d() : null);
        }
    }

    /* JADX INFO: renamed from: G.n$z */
    /* JADX INFO: compiled from: FilteringLogManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003 \u0004*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "Le7/n;", "", "LG/h;", "kotlin.jvm.PlatformType", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<List<? extends Tuples<? extends Long, ? extends FilteringLogEvents>>> {
        public z() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends Tuples<? extends Long, ? extends FilteringLogEvents>> invoke() {
            FilteringLogManager.f2319t.debug("Request 'provide filtering log events' received");
            return _Collections.m28194Z0(FilteringLogManager.this.m3585Ub());
        }
    }

    public FilteringLogManager(FilteringLogStorage storage, Bus bus, Configurations configurations, InterfaceC9980a fsAdapter, AndroidZipperFactory zipperFactory, ManagedAppsProvider appsProvider, JsonSerializer2 jsonSerializer, FilterAppsStore filterAppsStore, Threading threading) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(filterAppsStore, "filterAppsStore");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.bus = bus;
        this.configurations = configurations;
        this.fsAdapter = fsAdapter;
        this.zipperFactory = zipperFactory;
        this.appsProvider = appsProvider;
        this.jsonSerializer = jsonSerializer;
        this.filterAppsStore = filterAppsStore;
        this.threading = threading;
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("filtering-log");
        this.singleThread = serialWorkExecutorMo34954b;
        this.assistant = new C11765b();
        this.defaultFilteringSettings = ProxyUtils.getDefaultFilteringSettings();
        this.filterAppsHandler = new FilterAppsHandler(bus, appsProvider, filterAppsStore, threading);
        this.events = LazyJVM.m27662b(new j());
        this.idFactory = LazyJVM.m27662b(new n());
        serialWorkExecutorMo34954b.mo34931d(C11764a.f2341e);
    }

    /* JADX INFO: renamed from: bc */
    public static /* synthetic */ void m3572bc(FilteringLogManager filteringLogManager, Integer num, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = Integer.valueOf(JsonLocation.MAX_CONTENT_SNIPPET);
        }
        filteringLogManager.m3591ac(num, function1);
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: A5 */
    public Set<FilterRequestOrigin> mo3544A5() {
        Set<FilterRequestOrigin> setMo38T2 = this.storage.mo38T2();
        return setMo38T2 == null ? this.assistant.m3606d() : setMo38T2;
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: C7 */
    public boolean mo3545C7() {
        return (Intrinsics3.m34262b(mo3552T9(), this.assistant.m3607e()) && Intrinsics3.m34262b(mo3544A5(), this.assistant.m3606d()) && Intrinsics3.m34262b(mo3551S2(), this.assistant.m3605c()) && Intrinsics3.m34262b(mo3550R0(), this.assistant.m3608f()) && Intrinsics3.m34262b(mo3553U0(), this.assistant.m3603a()) && Intrinsics3.m34262b(mo3547K1(), this.assistant.m3604b()) && mo3559z() == this.assistant.getDefaultShowUniqueUrlsOnly()) ? false : true;
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: D */
    public void mo3546D(Set<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.filterAppsHandler.m3339f(value);
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: K1 */
    public Set<String> mo3547K1() {
        Set<String> setMo33K1 = this.storage.mo33K1();
        return setMo33K1 == null ? this.assistant.m3604b() : setMo33K1;
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: Mb, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(FilteringLogImpExData params) {
        Intrinsics3.m34267g(params, "params");
        Set<FilterRequestType> setM12781g = params.m12781g();
        if (setM12781g != null) {
            this.storage.mo46a3(setM12781g);
        }
        Set<FilterRequestOrigin> setM12780f = params.m12780f();
        if (setM12780f != null) {
            this.storage.mo45Z2(setM12780f);
        }
        Set<FilterEventType> setM12779e = params.m12779e();
        if (setM12779e != null) {
            this.storage.mo35O2(setM12779e);
        }
        Set<ResourceType> setM12782h = params.m12782h();
        if (setM12782h != null) {
            this.storage.mo48e2(setM12782h);
        }
        Set<String> setM12777c = params.m12777c();
        if (setM12777c != null) {
            this.filterAppsHandler.m3339f(setM12777c);
        }
        Set<String> setM12778d = params.m12778d();
        if (setM12778d != null) {
            this.storage.mo47c2(setM12778d);
        }
        Boolean showUniqueUrlsOnly = params.getShowUniqueUrlsOnly();
        if (showUniqueUrlsOnly != null) {
            this.storage.mo40U2(showUniqueUrlsOnly);
        }
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: N6 */
    public void mo3548N6() {
        this.storage.mo46a3(null);
        this.storage.mo45Z2(null);
        this.storage.mo35O2(null);
        this.storage.mo48e2(null);
        this.filterAppsHandler.m3339f(null);
        this.storage.mo47c2(null);
        this.storage.mo40U2(null);
    }

    /* JADX INFO: renamed from: Nb */
    public final void m3578Nb() {
        this.singleThread.mo34931d(new i());
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: O2 */
    public void mo3549O2(Set<? extends FilterEventType> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo35O2(value);
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: Ob, reason: merged with bridge method [inline-methods] */
    public FilteringLogImpExData mo1066sb() {
        FilteringLogImpExData filteringLogImpExData = new FilteringLogImpExData();
        filteringLogImpExData.m12788n(this.storage.mo42W2());
        filteringLogImpExData.m12787m(this.storage.mo38T2());
        filteringLogImpExData.m12786l(this.storage.mo37S2());
        filteringLogImpExData.m12789o(this.storage.mo36R0());
        filteringLogImpExData.m12784j(this.filterAppsHandler.m3335b());
        filteringLogImpExData.m12785k(this.storage.mo33K1());
        filteringLogImpExData.m12790p(this.storage.mo49z());
        return filteringLogImpExData;
    }

    /* JADX INFO: renamed from: Pb */
    public final FilteringLogEvents m3580Pb(PersistentFilteringLogData persistentFilteringLogData) {
        FilteringLogEvents filteringLogEvents = (FilteringLogEvents) this.jsonSerializer.mo13517b(persistentFilteringLogData.getEvent(), FilteringLogEvents.INSTANCE);
        if (filteringLogEvents != null) {
            return filteringLogEvents;
        }
        f2319t.warn("Failed to deserialize event " + persistentFilteringLogData);
        return null;
    }

    /* JADX INFO: renamed from: Qb */
    public final void m3581Qb(Uri uri) {
        this.threading.getBackground().mo34931d(new k(uri));
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: R0 */
    public Set<ResourceType> mo3550R0() {
        Set<ResourceType> setMo36R0 = this.storage.mo36R0();
        return setMo36R0 == null ? this.assistant.m3608f() : setMo36R0;
    }

    /* JADX INFO: renamed from: Rb */
    public final void m3582Rb(Uri uri, g progressHolder) throws IOException {
        Logger2 logger2 = f2319t;
        logger2.info("Recent activity export is starting...");
        progressHolder.m3613c();
        try {
            List<Tuples<Long, FilteringLogEvents>> listM3598ic = m3598ic();
            logger2.info("Request 'provide filtering log events as JSON' received");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM3598ic, 10));
            Iterator<T> it = listM3598ic.iterator();
            while (it.hasNext()) {
                Tuples tuples = (Tuples) it.next();
                arrayList.add(new ExportItem(((Number) tuples.m27664a()).longValue(), (FilteringLogEvents) tuples.m27665b()));
            }
            String strMo13518c = this.jsonSerializer.mo13518c(new ListSerializer(arrayList));
            if (strMo13518c == null) {
                strMo13518c = "[]";
            }
            progressHolder.m3614d(40.0d);
            if (!this.zipperFactory.mo37738a(this.fsAdapter).mo37734b(CollectionsJVM.m28616e(new Zippable.c(strMo13518c, "recent_activity.json")), uri, ZipCompression.BestCompression, new l(progressHolder))) {
                throw new IOException("Failed to create ZIP archive");
            }
            progressHolder.m3614d(95.0d);
            progressHolder.m3611a();
        } catch (Throwable th) {
            Function2.m34361a().mo40893invoke(th, "filtering-log");
            throw th;
        }
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: S2 */
    public Set<FilterEventType> mo3551S2() {
        Set<FilterEventType> setMo37S2 = this.storage.mo37S2();
        return setMo37S2 == null ? this.assistant.m3605c() : setMo37S2;
    }

    /* JADX INFO: renamed from: Sb */
    public final Future<Unit> m3583Sb() {
        return WorkExecutor2.m34992a(this.singleThread, new m());
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: T9 */
    public Set<FilterRequestType> mo3552T9() {
        Set<FilterRequestType> setMo42W2 = this.storage.mo42W2();
        return setMo42W2 == null ? this.assistant.m3607e() : setMo42W2;
    }

    /* JADX INFO: renamed from: Tb */
    public final String m3584Tb() {
        String str = "adguard_recent_activity_" + this.configurations.getAppVersion() + "_" + this.configurations.getVersionCode() + "_" + new SimpleDateFormat("ddMM_HHmmss", Locale.US).format(new Date()) + FileType.Zip.getExtensionWithDot();
        Intrinsics3.m34266f(str, "toString(...)");
        return str;
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: U0 */
    public Set<String> mo3553U0() {
        Set<String> setM3335b = this.filterAppsHandler.m3335b();
        return setM3335b == null ? this.assistant.m3603a() : setM3335b;
    }

    /* JADX INFO: renamed from: Ub */
    public final ArrayDeque<Tuples<Long, FilteringLogEvents>> m3585Ub() {
        return (ArrayDeque) this.events.getValue();
    }

    /* JADX INFO: renamed from: Vb */
    public final h m3586Vb() {
        return (h) this.idFactory.getValue();
    }

    /* JADX INFO: renamed from: Wb */
    public final void m3587Wb(CookieModifiedEvent event, BeforeRequestEvent requestEvent, String packageName) {
        Intrinsics3.m34267g(event, "event");
        Intrinsics3.m34267g(requestEvent, "requestEvent");
        Intrinsics3.m34267g(packageName, "packageName");
        this.singleThread.mo34931d(new o(packageName, event, requestEvent));
    }

    /* JADX INFO: renamed from: Xb */
    public final void m3588Xb(DnsRequestProcessedEvent event, SparseArray<String> upstreams) {
        Intrinsics3.m34267g(event, "event");
        Intrinsics3.m34267g(upstreams, "upstreams");
        this.singleThread.mo34931d(new p(event, upstreams));
    }

    /* JADX INFO: renamed from: Yb */
    public final void m3589Yb(ConnectionInfo connectionInfo, Protocol protocol) {
        Intrinsics3.m34267g(connectionInfo, "connectionInfo");
        Intrinsics3.m34267g(protocol, "protocol");
        this.singleThread.mo34931d(new r(connectionInfo, protocol));
    }

    /* JADX INFO: renamed from: Zb */
    public final void m3590Zb(HtmlElementRemovedEvent event, BeforeRequestEvent requestEvent, String packageName) {
        Intrinsics3.m34267g(event, "event");
        Intrinsics3.m34267g(requestEvent, "requestEvent");
        Intrinsics3.m34267g(packageName, "packageName");
        this.singleThread.mo34931d(new s(packageName, event, requestEvent));
    }

    /* JADX INFO: renamed from: ac */
    public final void m3591ac(Integer pageSize, Function1<? super List<PersistentFilteringLogData>, Unit> process) {
        int iIntValue = pageSize != null ? pageSize.intValue() : -1;
        int i10 = 0;
        while (true) {
            List<PersistentFilteringLogData> listMo43X2 = this.storage.mo43X2(iIntValue, i10);
            if (listMo43X2.isEmpty()) {
                return;
            }
            process.invoke(listMo43X2);
            if (iIntValue == -1) {
                return;
            } else {
                i10 += iIntValue;
            }
        }
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: c2 */
    public void mo3554c2(Set<String> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo47c2(value);
    }

    /* JADX INFO: renamed from: cc */
    public final void m3592cc(RequestProcessedEvent event, TlsInfoEvent tlsInfo) {
        Intrinsics3.m34267g(event, "event");
        if (Intrinsics3.m34262b(event.host, this.defaultFilteringSettings.getInjectionsHost())) {
            return;
        }
        this.singleThread.mo34931d(new t(event, tlsInfo));
    }

    /* JADX INFO: renamed from: dc */
    public final void m3593dc(ConnectionInfo connectionInfo, Protocol protocol, AbstractC0712w firewallBlockingStrategy) {
        Intrinsics3.m34267g(connectionInfo, "connectionInfo");
        Intrinsics3.m34267g(protocol, "protocol");
        Intrinsics3.m34267g(firewallBlockingStrategy, "firewallBlockingStrategy");
        this.singleThread.mo34931d(new u(connectionInfo, protocol, firewallBlockingStrategy));
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: e2 */
    public void mo3555e2(Set<? extends ResourceType> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo48e2(value);
    }

    /* JADX INFO: renamed from: ec */
    public final void m3594ec(ConnectionInfo connectionInfo, NativeFilterRule rule, Protocol protocol) {
        Intrinsics3.m34267g(connectionInfo, "connectionInfo");
        Intrinsics3.m34267g(rule, "rule");
        Intrinsics3.m34267g(protocol, "protocol");
        this.singleThread.mo34931d(new v(connectionInfo, protocol, rule));
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: fa */
    public void mo3556fa(boolean z9) {
        this.storage.mo40U2(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: fc */
    public final void m3595fc(ConnectionInfo connectionInfo, Protocol protocol, long sent, long received) {
        Intrinsics3.m34267g(connectionInfo, "connectionInfo");
        Intrinsics3.m34267g(protocol, "protocol");
        this.singleThread.mo34931d(new w(connectionInfo, protocol, sent, received));
    }

    /* JADX INFO: renamed from: gc */
    public final void m3596gc(ConnectionInfo connectionInfo, Protocol protocol, NativeFilterRule rule, long sent, long received) {
        Intrinsics3.m34267g(connectionInfo, "connectionInfo");
        Intrinsics3.m34267g(protocol, "protocol");
        Intrinsics3.m34267g(rule, "rule");
        this.singleThread.mo34931d(new x(connectionInfo, protocol, rule, sent, received));
    }

    /* JADX INFO: renamed from: hc */
    public final FilteringLogEvents m3597hc(long id) {
        return (FilteringLogEvents) ((OptionalHolder) this.singleThread.mo34949b(new y(id))).m1363a();
    }

    /* JADX INFO: renamed from: ic */
    public final List<Tuples<Long, FilteringLogEvents>> m3598ic() {
        return (List) this.singleThread.mo34949b(new z());
    }

    /* JADX INFO: renamed from: jc */
    public final void m3599jc() {
        if (this.updatePersistentFilteringLogTaskId != null) {
            return;
        }
        ScheduledWork scheduledWorkMo34930a = this.threading.getBackground().mo34930a(PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS, new A());
        this.updatePersistentFilteringLogTaskId = scheduledWorkMo34930a;
        f2319t.debug("Filtering log events saving has been scheduled. TaskID: " + scheduledWorkMo34930a);
    }

    /* JADX INFO: renamed from: kc */
    public final PersistentFilteringLogData m3600kc(Tuples<Long, ? extends FilteringLogEvents> tuples) {
        String strMo13518c;
        FilteringLogEvents filteringLogEventsM27667d = tuples.m27667d();
        FilteringLogEvents filteringLogEvents = filteringLogEventsM27667d instanceof JsonSerializable2 ? filteringLogEventsM27667d : null;
        if (filteringLogEvents == null || (strMo13518c = this.jsonSerializer.mo13518c(filteringLogEvents)) == null) {
            strMo13518c = "";
        }
        PersistentFilteringLogData persistentFilteringLogData = new PersistentFilteringLogData(strMo13518c);
        persistentFilteringLogData.m663c(tuples.m27666c().longValue());
        return persistentFilteringLogData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lc */
    public final List<Tuples<Long, FilteringLogEvents>> m3601lc(List<? extends Tuples<Long, ? extends FilteringLogEvents>> list) {
        Object objM28205f0;
        try {
            if (list.isEmpty()) {
                return list;
            }
            List listM28185S0 = _Collections.m28185S0(list, new B());
            if (((Number) ((Tuples) _Collections.m28225w0(listM28185S0)).m27666c()).longValue() < 100000) {
                return _Collections.m28177K0(listM28185S0);
            }
            Iterator it = listM28185S0.iterator();
            int i10 = 0;
            while (true) {
                objM28205f0 = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (i10 != listM28185S0.size() - 1) {
                    objM28205f0 = _Collections.m28205f0(listM28185S0, i10 + 1);
                }
                Tuples tuples = (Tuples) objM28205f0;
                Tuples tuples2 = (Tuples) next;
                if (tuples != null && ((Number) tuples2.m27666c()).longValue() != ((Number) tuples.m27666c()).longValue() - 1) {
                    objM28205f0 = next;
                    break;
                }
                i10++;
            }
            Tuples tuples3 = (Tuples) objM28205f0;
            if (tuples3 == null) {
                return _Collections.m28177K0(listM28185S0);
            }
            int iIndexOf = listM28185S0.indexOf(tuples3) + 1;
            return _Collections.m28177K0(_Collections.m28174H0(listM28185S0.subList(iIndexOf, listM28185S0.size()), listM28185S0.subList(0, iIndexOf)));
        } catch (Throwable th) {
            f2319t.warn("Failed to sort events with ID", th);
            return list;
        }
    }

    /* JADX INFO: renamed from: mc */
    public final void m3602mc() {
        f2319t.info("Request 'update persistent filtering log' received");
        try {
            ArrayList arrayList = new ArrayList();
            ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDequeM3585Ub = m3585Ub();
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayDequeM3585Ub, 10));
            Iterator<T> it = arrayDequeM3585Ub.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Number) ((Tuples) it.next()).m27666c()).longValue()));
            }
            m3572bc(this, null, new C(_Collections.m28202d1(arrayList2), this, arrayList), 1, null);
            this.storage.mo41V2(arrayList);
            FilteringLogStorage filteringLogStorage = this.storage;
            ArrayDeque<Tuples<Long, FilteringLogEvents>> arrayDequeM3585Ub2 = m3585Ub();
            ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayDequeM3585Ub2, 10));
            Iterator<T> it2 = arrayDequeM3585Ub2.iterator();
            while (it2.hasNext()) {
                Tuples<Long, ? extends FilteringLogEvents> tuples = (Tuples) it2.next();
                Intrinsics3.m34264d(tuples);
                arrayList3.add(m3600kc(tuples));
            }
            filteringLogStorage.mo44Y2(arrayList3);
            this.updatePersistentFilteringLogTaskId = null;
        } catch (Throwable th) {
            f2319t.error("Can't update persistent filtering log", th);
        }
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: o7 */
    public void mo3557o7(Set<? extends FilterRequestType> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo46a3(value);
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: s6 */
    public void mo3558s6(Set<? extends FilterRequestOrigin> value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo45Z2(value);
    }

    @Override // p060G.FilteringLogFilterSettings
    /* JADX INFO: renamed from: z */
    public boolean mo3559z() {
        Boolean boolMo49z = this.storage.mo49z();
        return boolMo49z != null ? boolMo49z.booleanValue() : this.assistant.getDefaultShowUniqueUrlsOnly();
    }
}
