package p191T0;

import android.content.Context;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.core.text.HtmlCompat;
import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.https.HttpsFilteringMode;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.service.vpn.LocalVpnService;
import com.adguard.android.service.vpn.SupportClasses;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.network.FakeDns;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ProxyServerConfig;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.dnslibs.proxy.FilterParams;
import com.adguard.filter.NativeNetworkFilter;
import com.adguard.kit.integration.WorkState;
import com.adguard.mobile.multikit.common.p300ui.activity.VpnPrepareActivity;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p020C.ExtensionsManager;
import p026C5.C0280c;
import p032D1.Configurations;
import p050F.FilteringPermissionsBundle;
import p054F3.ConnectivityStateChanged;
import p056F5.Localization;
import p060G.FilteringLogManager;
import p061G0.NotificationManager;
import p066G5.C0661e;
import p070H.FirewallManager;
import p081I0.C0810a;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p086I5.RootState;
import p086I5.Scp343;
import p090J.CertKeyPair;
import p090J.CertificateInfo;
import p090J.CertificateState;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p090J.HttpsFilteringStateChangedEvent;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p194T3.ExcludedApps;
import p194T3.PackageManagerWrapper;
import p201U0.FilteringConfigProvider;
import p201U0.OutboundProxyConfigProvider;
import p211V0.DnsProxyWrapper;
import p215V4.VpnNotPreparedException;
import p221W0.ProxyServerWrapper;
import p234X3.JsonSerializer2;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p288c1.StatisticsManager;
import p315e.C7996l;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7._Arrays;
import p334f7._Collections;
import p337g.TablePrinterPackagerExtensions;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p361i1.IPv6RoutingStrategy;
import p361i1.RoutingManager;
import p385k3.AndroidVersion;
import p394l1.VpnSettingsManager;
import p403m.AutomatableModule;
import p403m.AutomationManager;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.ScheduledWork;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p415n0.ProtectionFunctionalityState;
import p426o0.ProcessInfoProvider;
import p436p.BatteryManager;
import p452q4.InterfaceC9980a;
import p458r.BrowsersManager;
import p480t.ConnectionsManager;
import p488t7.InterfaceC10177a;
import p502v.DevSettingsManager;
import p517w3.DnsProtectionStateProvider;
import p528x3.CharSequenceExtensions3;
import p528x3.CloseableExtensions;
import p528x3.StringListExtensions;
import p534y.DnsFilteringManager;
import p536y1.ConnectionFilter;
import p536y1.ConnectionIdFinderHolder;
import p536y1.SupportClasses2;
import p536y1.SupportClasses3;
import p536y1.SupportClasses4;
import p536y1.VpnSocketProtectorHolder;
import p546z1.PortRange;
import p546z1.StorageKey2;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;
import p571o3.FlowKeeper;
import p571o3.FlowOperationStatus;

/* JADX INFO: renamed from: T0.g, reason: use source file name */
/* JADX INFO: compiled from: ProtectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000°\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 Ò\u00022\u00020\u00012\u00020\u0002:\u0004î\u0001ð\u0001Bÿ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020E2\u0006\u0010D\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020E2\u0006\u0010D\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020E2\u0006\u0010D\u001a\u00020NH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020EH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020EH\u0002¢\u0006\u0004\bS\u0010RJ\u0017\u0010V\u001a\u00020E2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020EH\u0002¢\u0006\u0004\bX\u0010RJ\u000f\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bZ\u0010[J#\u0010`\u001a\u00020_2\b\u0010]\u001a\u0004\u0018\u00010\\2\b\b\u0002\u0010^\u001a\u00020YH\u0002¢\u0006\u0004\b`\u0010aJ)\u0010e\u001a\u00020T2\u0006\u0010b\u001a\u00020_2\u0010\b\u0002\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010cH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020T2\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010k\u001a\u00020Y2\u0006\u0010b\u001a\u00020_2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ\u001b\u0010p\u001a\u0004\u0018\u00010o2\b\u0010n\u001a\u0004\u0018\u00010mH\u0002¢\u0006\u0004\bp\u0010qJ!\u0010s\u001a\u00020r2\u0010\b\u0002\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010cH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020E2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bu\u0010WJ\u000f\u0010v\u001a\u00020EH\u0002¢\u0006\u0004\bv\u0010RJ\u001f\u0010y\u001a\u00020Y2\u0006\u0010b\u001a\u00020_2\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020Y2\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0004\b{\u0010|J\u0011\u0010~\u001a\u0004\u0018\u00010}H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020YH\u0002¢\u0006\u0005\b\u0080\u0001\u0010[J\u0015\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00012\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008c\u0001\u001a\u00020E2\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J*\u0010\u0091\u0001\u001a\u00020Y2\u0016\u0010\u0090\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u008f\u00010\u008e\u0001\"\u00030\u008f\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J*\u0010\u0093\u0001\u001a\u00020Y2\u0016\u0010\u0090\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u008f\u00010\u008e\u0001\"\u00030\u008f\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001J)\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J$\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J$\u0010¢\u0001\u001a\u00030¡\u00012\u000f\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u0001H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J4\u0010¨\u0001\u001a\u00030¡\u00012\u0016\u0010¦\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0096\u0001\u0012\u0005\u0012\u00030¥\u00010¤\u00012\u0007\u0010§\u0001\u001a\u00020YH\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020EH\u0002¢\u0006\u0005\bª\u0001\u0010RJ\u0011\u0010«\u0001\u001a\u00020YH\u0002¢\u0006\u0005\b«\u0001\u0010[J\u0019\u0010¬\u0001\u001a\u00020E2\u0006\u0010D\u001a\u00020HH\u0002¢\u0006\u0005\b¬\u0001\u0010JJ\u001c\u0010¯\u0001\u001a\u00020E2\b\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0016\u0010±\u0001\u001a\u00020E*\u00020_H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0016\u0010³\u0001\u001a\u00020Y*\u00020TH\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0018\u0010·\u0001\u001a\u00030¶\u0001*\u00030µ\u0001H\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001f\u0010¹\u0001\u001a\u00030\u009f\u0001*\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0016\u0010»\u0001\u001a\u00020E*\u00020_H\u0002¢\u0006\u0006\b»\u0001\u0010²\u0001J#\u0010¿\u0001\u001a\u00020E*\u00030¼\u00012\n\u0010¾\u0001\u001a\u0005\u0018\u00010½\u0001H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J\"\u0010Â\u0001\u001a\u00020E*\u00030¼\u00012\t\u0010Á\u0001\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J!\u0010Ä\u0001\u001a\u00020E*\u00030¼\u00012\b\u0010x\u001a\u0004\u0018\u00010wH\u0002¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001a\u0010Ç\u0001\u001a\u00030\u009f\u0001*\u0005\u0018\u00010Æ\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0018\u0010Ê\u0001\u001a\u00030\u009f\u0001*\u00030É\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001f\u0010Ì\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u0001*\u00030¡\u0001H\u0002¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\"\u0010Î\u0001\u001a\u00020E2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010cH\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001a\u0010Ò\u0001\u001a\u00020E2\b\u0010Ñ\u0001\u001a\u00030Ð\u0001¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u000f\u0010Ô\u0001\u001a\u00020E¢\u0006\u0005\bÔ\u0001\u0010RJ\u000f\u0010Õ\u0001\u001a\u00020E¢\u0006\u0005\bÕ\u0001\u0010RJ\u000f\u0010Ö\u0001\u001a\u00020E¢\u0006\u0005\bÖ\u0001\u0010RJ\u001b\u0010Ø\u0001\u001a\u00020E2\t\b\u0002\u0010×\u0001\u001a\u00020Y¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u000f\u0010Ú\u0001\u001a\u00020Y¢\u0006\u0005\bÚ\u0001\u0010[J\u000f\u0010Û\u0001\u001a\u00020Y¢\u0006\u0005\bÛ\u0001\u0010[J\u000f\u0010Ü\u0001\u001a\u00020Y¢\u0006\u0005\bÜ\u0001\u0010[J\u0012\u0010Ý\u0001\u001a\u0004\u0018\u00010\\¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0011\u0010ß\u0001\u001a\u00030\u00ad\u0001¢\u0006\u0006\bß\u0001\u0010à\u0001J.\u0010æ\u0001\u001a\u00020E2\b\u0010á\u0001\u001a\u00030\u008a\u00012\b\u0010ã\u0001\u001a\u00030â\u00012\b\u0010å\u0001\u001a\u00030ä\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u000f\u0010è\u0001\u001a\u00020E¢\u0006\u0005\bè\u0001\u0010RR\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010é\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010ì\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010í\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0016\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0016\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0016\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0016\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0016\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0016\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0016\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0016\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0016\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0016\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0016\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0016\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0016\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010 \u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010§\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001c\u0010«\u0002\u001a\u0005\u0018\u00010¨\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u0018\u0010¯\u0002\u001a\u00030¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u001c\u0010³\u0002\u001a\u00070°\u0002R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u0018\u0010·\u0002\u001a\u00030´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R\u0018\u0010»\u0002\u001a\u00030¸\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u0017\u0010¾\u0002\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0002\u0010½\u0002R4\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010¿\u0002\u001a\u00030\u00ad\u00018B@BX\u0082\u000e¢\u0006\u0018\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010à\u0001\"\u0006\bÃ\u0002\u0010°\u0001R\u001a\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001c\u0010É\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u001c\u0010Ë\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010È\u0002R\u0018\u0010Í\u0002\u001a\u00030\u008a\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bÌ\u0002\u0010¹\u0002R)\u0010Ð\u0002\u001a\u00020Y2\u0007\u0010¿\u0002\u001a\u00020Y8B@BX\u0082\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0002\u0010[\"\u0006\bÏ\u0002\u0010Ù\u0001R\u0016\u0010Ñ\u0002\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bê\u0001\u0010[¨\u0006Ó\u0002"}, m34209d2 = {"LT0/g;", "Lw3/a;", "LT0/h;", "LF5/f;", "localization", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LD1/a;", "configurations", "Lo0/a;", "processInfoProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ/i;", "httpsFilteringManager", "Ly/c;", "dnsFilteringManager", "Lv/a;", "devSettingsManager", "LI0/d;", "outboundProxyManager", "Lh/d;", "appsProvider", "LG0/c;", "notificationManager", "LG/n;", "filteringLogManager", "Lc1/n;", "statisticsManager", "LH/x;", "firewallManager", "LC/d;", "extensionsManager", "La1/a;", "settingsManager", "LY0/c;", "protectionSettingsManager", "Ll1/a;", "vpnSettingsManager", "LK0/a;", "plusManager", "Lm/b;", "automationManager", "Ln0/b;", "integrationManager", "Li1/h;", "routingManager", "Lp/a;", "batteryManager", "Lr/a;", "browsersManager", "Lm3/e;", "bus", "LT0/c;", "pauseAutoResumeTrigger", "Ly1/l;", "vpnSocketProtectorHolder", "Lq4/a;", "fsAdapter", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "Ly1/c;", "connectionIdFinderHolder", "<init>", "(LF5/f;Landroid/content/Context;LD1/a;Lo0/a;Lcom/adguard/android/management/filtering/a;LJ/i;Ly/c;Lv/a;LI0/d;Lh/d;LG0/c;LG/n;Lc1/n;LH/x;LC/d;La1/a;LY0/c;Ll1/a;LK0/a;Lm/b;Ln0/b;Li1/h;Lp/a;Lr/a;Lm3/e;LT0/c;Ly1/l;Lq4/a;LX3/c;Lm3/N;Ly1/c;)V", "Lcom/adguard/android/service/vpn/b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "H0", "(Lcom/adguard/android/service/vpn/b;)V", "Le4/b;", "G0", "(Le4/b;)V", "LJ/m;", "E0", "(LJ/m;)V", "LF3/g;", "F0", "(LF3/g;)V", "e0", "()V", "Q0", "LT0/i$b;", "cause", "J0", "(LT0/i$b;)V", "U0", "", "w0", "()Z", "Ln0/d;", "functionalityState", "populateRules", "LT0/a;", "l0", "(Ln0/d;Z)LT0/a;", "configuration", "LC5/c;", "startContextHolder", "L0", "(LT0/a;LC5/c;)LT0/i$b;", "R0", "(LT0/a;)LT0/i$b;", "Ll1/a$a;", "vpnServiceSettings", "X0", "(LT0/a;Ll1/a$a;)Z", "LI0/d$b$a;", "outboundProxyParams", "LI0/c;", "m1", "(LI0/d$b$a;)LI0/c;", "LT0/j;", "N0", "(LC5/c;)LT0/j;", "c", "e1", "Ly/c$e;", "paramsFromDnsFiltering", "a1", "(LT0/a;Ly/c$e;)Z", "c1", "(LT0/a;)Z", "", "b1", "()Ljava/lang/Object;", "f1", "Lcom/adguard/android/service/vpn/b$b;", "d0", "()Lcom/adguard/android/service/vpn/b$b;", "Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "o0", "(LT0/a;)Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;", "n0", "(LT0/a;)Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;", "", "delay", "W0", "(J)V", "", "LT0/i$d;", "states", "g0", "([LT0/i$d;)Z", "h0", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "", "proxyPort", "Ljava/net/InetSocketAddress;", "q0", "(Lcom/adguard/android/storage/RoutingMode;I)Ljava/net/InetSocketAddress;", "", "LT0/b;", "k0", "(Lcom/adguard/android/storage/RoutingMode;)Ljava/util/List;", "", "installedPackageNames", "LT3/a;", "i0", "(Ljava/util/List;)LT3/a;", "", "LF/a;", "filteringPermissions", "collectiveWorkInIntegration", "j0", "(Ljava/util/Map;Z)LT3/a;", "D0", "f0", "P0", "LT0/i;", "stateInfo", "Y0", "(LT0/i;)V", "p0", "(LT0/a;)V", DateTokenConverter.CONVERTER_KEY, "(LT0/i$b;)Z", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;", "i1", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;", "h1", "(Ljava/util/List;)Ljava/lang/String;", "O0", "LU3/e;", "LJ/i$e;", "paramsFromHttpsFiltering", "A0", "(LU3/e;LJ/i$e;)V", "paramsFromVpnSettings", "B0", "(LU3/e;Ll1/a$a;)V", "C0", "(LU3/e;Ly/c$e;)V", "LJ/l;", "k1", "(LJ/l;)Ljava/lang/String;", "Lcom/adguard/dnslibs/proxy/FilterParams;", "l1", "(Lcom/adguard/dnslibs/proxy/FilterParams;)Ljava/lang/String;", "j1", "(LT3/a;)Ljava/util/List;", "a", "(LC5/c;)V", "LT0/i$c;", "reason", "I0", "(LT0/i$c;)V", "K0", "d1", "g1", "notifySettingsApplied", "S0", "(Z)V", "z0", "y0", "x0", "r0", "()Ln0/d;", "s0", "()LT0/i;", "sessionId", "", "requestId", "", "message", "v0", "(JS[B)V", "V0", "Landroid/content/Context;", "b", "LD1/a;", "Lo0/a;", "Lcom/adguard/android/management/filtering/a;", "e", "LJ/i;", "f", "Ly/c;", "g", "Lv/a;", "h", "LI0/d;", IntegerTokenConverter.CONVERTER_KEY, "Lh/d;", "j", "LG0/c;", "k", "LG/n;", "l", "Lc1/n;", "m", "LH/x;", "n", "LC/d;", "o", "La1/a;", "p", "LY0/c;", "q", "Ll1/a;", "r", "LK0/a;", "s", "Lm/b;", "t", "Ln0/b;", "u", "Li1/h;", "v", "Lp/a;", "w", "Lr/a;", "x", "Lm3/e;", "y", "LT0/c;", "z", "Ly1/l;", "A", "LX3/c;", "B", "Lm3/N;", "C", "Ly1/c;", "LW0/c;", "D", "LW0/c;", "proxyServerWrapper", "LV0/d;", "E", "LV0/d;", "dnsProxyWrapper", "Lcom/adguard/corelibs/network/FakeDns;", "F", "Lcom/adguard/corelibs/network/FakeDns;", "fakeDns", "Lo3/f;", "G", "Lo3/f;", "flowKeeper", "LT0/g$f;", "H", "LT0/g$f;", "protectionAutomatableModuleAssistant", "LU0/a;", "I", "LU0/a;", "filteringConfigProvider", "LU0/b;", "J", "LU0/b;", "outboundProxyConfigProvider", "K", "Ljava/lang/Object;", "stateInfoSync", "value", "L", "LT0/i;", "u0", "Z0", "M", "LT0/a;", "Lm3/H;", "N", "Lm3/H;", "checkVpnStateTaskId", "O", "checkToRestartTaskId", "P", "checkToRestartDelay", "t0", "setShowToastAfterProtectionRestart", "showToastAfterProtectionRestart", "dnsProtectionRunning", "Q", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionManager implements DnsProtectionStateProvider, ProtectionStarter {

    /* JADX INFO: renamed from: R */
    public static final AsyncLoggerDecorator f9730R = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(ProtectionManager.class)));

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final ConnectionIdFinderHolder connectionIdFinderHolder;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public ProxyServerWrapper proxyServerWrapper;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public DnsProxyWrapper dnsProxyWrapper;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public FakeDns fakeDns;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final FlowKeeper flowKeeper;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final C11823f protectionAutomatableModuleAssistant;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final FilteringConfigProvider filteringConfigProvider;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final OutboundProxyConfigProvider outboundProxyConfigProvider;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Object stateInfoSync;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public StateInfo stateInfo;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public Configuration2 configuration;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public ScheduledWork checkVpnStateTaskId;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public ScheduledWork checkToRestartTaskId;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final long checkToRestartDelay;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProcessInfoProvider processInfoProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final DevSettingsManager devSettingsManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final RoutingManager routingManager;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final BatteryManager batteryManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final PauseAutoResumeTrigger pauseAutoResumeTrigger;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final VpnSocketProtectorHolder vpnSocketProtectorHolder;

    /* JADX INFO: renamed from: T0.g$A */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class A extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9773e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9773e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Wait time for DNS64", String.valueOf(this.f9773e.getWaitTimeForDNS64()));
        }
    }

    /* JADX INFO: renamed from: T0.g$A0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A0 extends Lambda implements InterfaceC10177a<Unit> {
        public A0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionManager.this.m11290Q0();
        }
    }

    /* JADX INFO: renamed from: T0.g$B */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class B extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9775e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9775e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Max tries for DNS64", String.valueOf(this.f9775e.getMaxTriesForDNS64()));
        }
    }

    /* JADX INFO: renamed from: T0.g$B0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B0 extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Configuration2 f9777i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ProxyServerWrapper f9778j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9779k;

        /* JADX INFO: renamed from: T0.g$B0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<ConnectionFilter> {
            public a(Object obj) {
                super(0, obj, ConnectionFilter.a.class, "create", "create()Lcom/adguard/android/service/vpn/ConnectionFilter;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ConnectionFilter invoke() {
                return ((ConnectionFilter.a) this.receiver).m40279a();
            }
        }

        /* JADX INFO: renamed from: T0.g$B0$b */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements InterfaceC10177a<NativeNetworkFilter> {
            public b(Object obj) {
                super(0, obj, ProxyServerWrapper.class, "cloneNetworkFilter", "cloneNetworkFilter$base_mobileRelease()Lcom/adguard/filter/NativeNetworkFilter;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NativeNetworkFilter invoke() {
                return ((ProxyServerWrapper) this.receiver).m12821n();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B0(Configuration2 configuration2, ProxyServerWrapper proxyServerWrapper, VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9777i = configuration2;
            this.f9778j = proxyServerWrapper;
            this.f9779k = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams;
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            Bus bus = ProtectionManager.this.bus;
            boolean zM11171a = this.f9777i.getActiveIPv6InterfaceExists();
            List<NetworkRule> listM11180j = this.f9777i.m11180j();
            ExcludedApps excludedAppsM11174d = this.f9777i.getExcludedApps();
            ExcludedApps excludedAppsM11172b = this.f9777i.getBypassQuicPackageExclusions();
            boolean z9 = (this.f9777i.getParamsFromDnsFiltering() == null && ((outboundProxyParams = this.f9777i.getParamsFromOutboundProxy().getOutboundProxyParams()) == null || (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) == null || (settings = selectedOutboundProxy.getSettings()) == null || !settings.getFakeDnsEnabled())) ? false : true;
            PermissionsChecker permissionsCheckerM11190t = this.f9777i.getPermissionsChecker();
            FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams = this.f9777i.getParamsFromFiltering().getStealthModeParams();
            boolean z10 = stealthModeParams != null && stealthModeParams.getBlockWebRtc();
            ConnectionsManager connectionsManagerM11173c = this.f9777i.getConnectionsManager();
            a aVar = new a(new ConnectionFilter.a(new b(this.f9778j)));
            int mtu = this.f9779k.getMtu();
            boolean writePcap = this.f9779k.getWritePcap();
            String ipv4Address = this.f9779k.getIpv4Address();
            boolean includeGateway = this.f9779k.getIncludeGateway();
            boolean forceIPv4DefaultRoute = this.f9779k.getForceIPv4DefaultRoute();
            boolean forceIPv4ComplexRoute = this.f9779k.getForceIPv4ComplexRoute();
            List<String> listM13733a = this.f9777i.getParamsFromProtectionSettings().m13733a();
            String ipv6Address = this.f9779k.getIpv6Address();
            boolean ipv6FilteringEnabled = this.f9777i.getParamsFromProtectionSettings().getIpv6FilteringEnabled();
            List<String> listM13734b = this.f9777i.getParamsFromProtectionSettings().m13734b();
            OutboundProxy outboundProxyM11181k = this.f9777i.getOutboundProxyConfiguration();
            bus.mo35001a(Reflection.m34216b(SupportClasses3.class), new SupportClasses3(zM11171a, listM11180j, excludedAppsM11174d, excludedAppsM11172b, z9, permissionsCheckerM11190t, z10, connectionsManagerM11173c, aVar, mtu, writePcap, ipv4Address, includeGateway, forceIPv4DefaultRoute, forceIPv4ComplexRoute, listM13733a, ipv6Address, ipv6FilteringEnabled, listM13734b, outboundProxyM11181k != null ? C0810a.m4507a(outboundProxyM11181k) : null));
        }
    }

    /* JADX INFO: renamed from: T0.g$C */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9780e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9780e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Adblock rules blocking mode", String.valueOf(this.f9780e.getAdblockRulesBlockingMode()));
        }
    }

    /* JADX INFO: renamed from: T0.g$C0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11312g0 = ProtectionManager.this.m11312g0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11312g0) {
                ProtectionManager.f9730R.info("Can't process the 'start' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11312g0);
        }
    }

    /* JADX INFO: renamed from: T0.g$D */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class D extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9782e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9782e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Hosts rules blocking mode", String.valueOf(this.f9782e.getHostsRulesBlockingMode()));
        }
    }

    /* JADX INFO: renamed from: T0.g$D0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public D0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11341a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m11206d();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11341a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$E */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class E extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9785i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9785i = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            ProtectionManager protectionManager = ProtectionManager.this;
            HttpsFilteringManager.ParamsForProtection paramsForProtection = this.f9785i;
            return Collections4.m28627p("HTTPS filtering state", protectionManager.m11321k1(paramsForProtection != null ? paramsForProtection.getHttpsFilteringState() : null));
        }
    }

    /* JADX INFO: renamed from: T0.g$E0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref4<ProtectionFunctionalityState> f9787i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E0(Ref4<ProtectionFunctionalityState> ref4) {
            super(1);
            this.f9787i = ref4;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, n0.d] */
        /* JADX INFO: renamed from: a */
        public final void m11342a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11298Z0(new StateInfo(StateInfo.d.Starting));
            this.f9787i.f36707e = ProtectionManager.this.integrationManager.mo35325u8();
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.m11298Z0(protectionManager.m11332u0().m11397a().m11406j(this.f9787i.f36707e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11342a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$F */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class F extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9788e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9788e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Detect search domains", String.valueOf(this.f9788e.getDetectSearchDomains()));
        }
    }

    /* JADX INFO: renamed from: T0.g$F0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref4<ProtectionFunctionalityState> f9790i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F0(Ref4<ProtectionFunctionalityState> ref4) {
            super(1);
            this.f9790i = ref4;
        }

        /* JADX INFO: renamed from: a */
        public final void m11343a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.configuration = protectionManager.m11322l0(this.f9790i.f36707e, true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11343a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$G */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class G extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9791e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9791e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Block IPv6", String.valueOf(this.f9791e.getBlockIPv6()));
        }
    }

    /* JADX INFO: renamed from: T0.g$G0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: T0.g$G0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9793a;

            static {
                int[] iArr = new int[FilterSecureDnsType.values().length];
                try {
                    iArr[FilterSecureDnsType.FilterOnTheFly.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FilterSecureDnsType.RedirectToDnsProxy.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f9793a = iArr;
            }
        }

        public G0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            int iValueOf;
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m11303c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = configuration2.getParamsFromOutboundProxy().getOutboundProxyParams();
            Boolean boolValueOf = (outboundProxyParams == null || (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) == null || (settings = selectedOutboundProxy.getSettings()) == null) ? null : Boolean.valueOf(settings.getFakeDnsEnabled());
            Boolean bool = Boolean.TRUE;
            if (Intrinsics3.m34262b(boolValueOf, bool)) {
                ProtectionManager.this.fakeDns = new FakeDns(0);
                ProxyUtils.setFakeDnsForOutboundProxy(ProtectionManager.this.fakeDns);
                return bool;
            }
            DnsFilteringManager.ParamsForProtection paramsForProtectionM11182l = configuration2.getParamsFromDnsFiltering();
            if (paramsForProtectionM11182l == null) {
                return bool;
            }
            if (!ProtectionManager.this.m11300a1(configuration2, paramsForProtectionM11182l)) {
                ProtectionManager.this.m11303c(StateInfo.b.DnsProxyNotStarted);
                return Boolean.FALSE;
            }
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM11185o = configuration2.getParamsFromHttpsFiltering();
            if (paramsForProtectionM11185o == null) {
                return bool;
            }
            DnsProxyWrapper dnsProxyWrapper = ProtectionManager.this.dnsProxyWrapper;
            if (dnsProxyWrapper == null) {
                ProtectionManager.this.m11303c(StateInfo.b.DnsProxyIsNull);
                return Boolean.FALSE;
            }
            configuration2.m11192v(Integer.valueOf(dnsProxyWrapper.getListenPort()));
            if (paramsForProtectionM11182l.getFilterSecureDnsEnabled()) {
                int i10 = a.f9793a[paramsForProtectionM11182l.getFilterSecureDnsType().ordinal()];
                if (i10 == 1) {
                    iValueOf = 0;
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iValueOf = Integer.valueOf(dnsProxyWrapper.getListenPort());
                }
                configuration2.m11194x(iValueOf);
            }
            if (paramsForProtectionM11185o.getEchEnabled()) {
                configuration2.m11193w(Integer.valueOf(paramsForProtectionM11182l.getBlockEch() ? dnsProxyWrapper.getBlockEchListenerPort() : dnsProxyWrapper.getListenPort()));
            }
            return bool;
        }
    }

    /* JADX INFO: renamed from: T0.g$H */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class H extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9794e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9794e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Is IPv6 available", String.valueOf(this.f9794e.getIsIPv6Available()));
        }
    }

    /* JADX INFO: renamed from: T0.g$H0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public H0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m11303c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            boolean zM11304c1 = ProtectionManager.this.m11304c1(configuration2);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11304c1) {
                protectionManager.m11303c(StateInfo.b.ProxyServerNotStarted);
            }
            return Boolean.valueOf(zM11304c1);
        }
    }

    /* JADX INFO: renamed from: T0.g$I */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class I extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9796e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9796e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Block ECH", String.valueOf(this.f9796e.getBlockEch()));
        }
    }

    /* JADX INFO: renamed from: T0.g$I0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public I0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11346a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 != null) {
                ProtectionManager.this.m11327p0(configuration2);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11346a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$J */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class J extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9798e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9798e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Try HTTP3 for DNS-over-HTTPS", String.valueOf(this.f9798e.getTryHttp3ForDoH()));
        }
    }

    /* JADX INFO: renamed from: T0.g$J0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C0280c<Context> f9800i;

        /* JADX INFO: renamed from: T0.g$J0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9801a;

            static {
                int[] iArr = new int[RoutingMode.values().length];
                try {
                    iArr[RoutingMode.LocalVpn.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RoutingMode.ManualProxy.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RoutingMode.AutoProxy.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9801a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J0(C0280c<Context> c0280c) {
            super(1);
            this.f9800i = c0280c;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m11303c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            ProtectionManager.this.m11288O0(configuration2);
            RoutingMode routingMode = configuration2.getParamsFromProtectionSettings().getRoutingMode();
            boolean zM11305d = true;
            boolean z9 = !Intrinsics3.m34262b(Scp343.f5406a.m6357f(), RootState.a.f5401a);
            boolean z10 = routingMode == RoutingMode.AutoProxy && !z9;
            if ((routingMode == RoutingMode.ManualProxy && !z9 && AndroidVersion.f36465a.m33748e()) || z10) {
                ProtectionManager.this.m11303c(StateInfo.b.InappropriateRoutingMode);
                return Boolean.FALSE;
            }
            int i10 = a.f9801a[routingMode.ordinal()];
            if (i10 == 1) {
                ProtectionManager protectionManager = ProtectionManager.this;
                zM11305d = protectionManager.m11305d(protectionManager.m11286L0(configuration2, this.f9800i));
            } else if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ProtectionManager protectionManager2 = ProtectionManager.this;
                zM11305d = protectionManager2.m11305d(protectionManager2.m11291R0(configuration2));
            }
            return Boolean.valueOf(zM11305d);
        }
    }

    /* JADX INFO: renamed from: T0.g$K */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class K extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9802e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9802e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enable SERVFAIL response on failure", String.valueOf(this.f9802e.getEnableServfailOnUpstreamsFailure()));
        }
    }

    /* JADX INFO: renamed from: T0.g$K0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public K0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11348a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11298Z0(new StateInfo(StateInfo.d.Started).m11406j(ProtectionManager.this.m11332u0().getFunctionalityState()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11348a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$L */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class L extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9804e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9804e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enable fallback upstreams for non-fallback domains", String.valueOf(this.f9804e.getEnableFallbackForNonFallbackDomains()));
        }
    }

    /* JADX INFO: renamed from: T0.g$L0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class L0 extends Lambda implements InterfaceC10177a<Unit> {
        public L0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocalVpnService.INSTANCE.m26383e(ProtectionManager.this.context);
        }
    }

    /* JADX INFO: renamed from: T0.g$M */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class M extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9806e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enable parallel upstream queries", String.valueOf(this.f9806e.getEnableParallelUpstreamQueries()));
        }
    }

    /* JADX INFO: renamed from: T0.g$M0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class M0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public M0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11314h0 = ProtectionManager.this.m11314h0(StateInfo.d.Stopped);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11314h0) {
                ProtectionManager.f9730R.info("Can't process the 'stop' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11314h0);
        }
    }

    /* JADX INFO: renamed from: T0.g$N */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class N extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9808e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9808e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("HTTPS filtering mode", String.valueOf(this.f9808e.getHttpsFilteringMode()));
        }
    }

    /* JADX INFO: renamed from: T0.g$N0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class N0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public N0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11350a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m11206d();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11350a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$O */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class O extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9810e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9810e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Filter EV certificates", String.valueOf(this.f9810e.getFilterWithEvCertificate()));
        }
    }

    /* JADX INFO: renamed from: T0.g$O0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class O0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public O0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11351a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11303c(StateInfo.b.NoCause);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11351a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$P */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class P extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9812e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public P(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9812e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            List<String> listM6604f = this.f9812e.m6604f();
            return Collections4.m28627p("HTTPS filtering exceptions list", "count=[" + listM6604f.size() + ", hash=[" + listM6604f.hashCode() + "]]");
        }
    }

    /* JADX INFO: renamed from: T0.g$P0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class P0 extends Lambda implements InterfaceC10177a<Unit> {
        public P0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocalVpnService.INSTANCE.mo16904k(ProtectionManager.this.context);
        }
    }

    /* JADX INFO: renamed from: T0.g$Q */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class Q extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9814e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9814e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enable ECH", String.valueOf(this.f9814e.getEchEnabled()));
        }
    }

    /* JADX INFO: renamed from: T0.g$Q0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Q0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f9816i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q0(CountDownLatch countDownLatch) {
            super(1);
            this.f9816i = countDownLatch;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11314h0 = ProtectionManager.this.m11314h0(StateInfo.d.Stopped);
            ProtectionManager protectionManager = ProtectionManager.this;
            CountDownLatch countDownLatch = this.f9816i;
            if (!zM11314h0) {
                ProtectionManager.f9730R.info("Can't process the 'stop' request, current state: " + protectionManager.m11332u0());
                countDownLatch.countDown();
            }
            return Boolean.valueOf(zM11314h0);
        }
    }

    /* JADX INFO: renamed from: T0.g$R */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class R extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9817e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public R(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9817e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("HTTP/3 filtering enabled", String.valueOf(this.f9817e.getHttp3FilteringEnabled()));
        }
    }

    /* JADX INFO: renamed from: T0.g$R0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class R0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public R0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11353a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m11206d();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11353a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$S */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class S extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9819e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public S(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9819e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enable OCSP check", String.valueOf(this.f9819e.getOcspCheckEnabled()));
        }
    }

    /* JADX INFO: renamed from: T0.g$S0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class S0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f9821i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public S0(CountDownLatch countDownLatch) {
            super(1);
            this.f9821i = countDownLatch;
        }

        /* JADX INFO: renamed from: a */
        public final void m11354a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11303c(StateInfo.b.NoCause);
            this.f9821i.countDown();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11354a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$T */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class T extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9822e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public T(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9822e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enforce certificate transparency", String.valueOf(this.f9822e.getEnforceCertificateTransparency()));
        }
    }

    /* JADX INFO: renamed from: T0.g$U */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class U extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public U() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11312g0 = ProtectionManager.this.m11312g0(StateInfo.d.Started);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11312g0) {
                ProtectionManager.f9730R.info("Can't process the 'check settings after the connectivity changed' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11312g0);
        }
    }

    /* JADX INFO: renamed from: T0.g$V */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class V extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectivityStateChanged f9825i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public V(ConnectivityStateChanged connectivityStateChanged) {
            super(1);
            this.f9825i = connectivityStateChanged;
        }

        /* JADX INFO: renamed from: a */
        public final void m11356a(FlowOperationStatus it) {
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            HttpsFilteringState httpsFilteringState;
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.f9730R.warn("Configuration is null during the settings check, do nothing");
                return;
            }
            boolean zM3765C = C0661e.f2609n.m3765C(ProtectionManager.this.context);
            boolean ipv6FilteringEnabled = configuration2.getParamsFromProtectionSettings().getIpv6FilteringEnabled();
            RoutingManager.ParamsForProtection paramsForProtectionM29759g = ProtectionManager.this.routingManager.m29759g(zM3765C, ipv6FilteringEnabled, configuration2.getParamsFromProtectionSettings().getRoutingMode());
            boolean z9 = false;
            boolean z10 = ProtectionManager.this.protectionSettingsManager.mo13722u0() && this.f9825i.getOldConnectivityState().getNetworkType() != this.f9825i.getNewConnectivityState().getNetworkType() && configuration2.getParamsFromProtectionSettings().getRoutingMode() == RoutingMode.AutoProxy;
            boolean z11 = !Intrinsics3.m34262b(configuration2.getParamsFromRouting(), paramsForProtectionM29759g);
            if (z11 || z10) {
                ProtectionManager.f9730R.info("Restart protection. Routing parameters is changed=" + z11 + ", need to reconfigure automatic proxy=" + z10);
                ProtectionManager.this.m11292S0(true);
                return;
            }
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM11185o = configuration2.getParamsFromHttpsFiltering();
            boolean httpsFilteringEnabled = (paramsForProtectionM11185o == null || (httpsFilteringState = paramsForProtectionM11185o.getHttpsFilteringState()) == null) ? false : httpsFilteringState.getHttpsFilteringEnabled();
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM11185o2 = configuration2.getParamsFromHttpsFiltering();
            DnsFilteringManager.ParamsForProtection paramsForProtectionMo40114mb = ProtectionManager.this.dnsFilteringManager.mo40114mb(ipv6FilteringEnabled, httpsFilteringEnabled, paramsForProtectionM11185o2 != null ? paramsForProtectionM11185o2.getHttp3FilteringEnabled() : false);
            if ((Intrinsics3.m34262b(configuration2.getParamsFromDnsFiltering(), paramsForProtectionMo40114mb) && zM3765C == configuration2.getActiveIPv6InterfaceExists()) || paramsForProtectionMo40114mb == null) {
                return;
            }
            ProtectionManager.f9730R.info("Parameters from DNS filtering are not the same, let's restart the DNS Proxy");
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = configuration2.getParamsFromOutboundProxy().getOutboundProxyParams();
            if (outboundProxyParams != null && (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) != null && (settings = selectedOutboundProxy.getSettings()) != null && settings.getFakeDnsEnabled()) {
                z9 = true;
            }
            if (ProtectionManager.this.dnsProxyWrapper == null && z9) {
                ProtectionManager.f9730R.info("DNS proxy is null (Fake DNS mode), updating parameters without restart");
                configuration2.m11196z(paramsForProtectionMo40114mb);
                configuration2.m11191u(zM3765C);
                return;
            }
            DnsProxyWrapper dnsProxyWrapper = ProtectionManager.this.dnsProxyWrapper;
            if (dnsProxyWrapper == null || !dnsProxyWrapper.m12101K(paramsForProtectionMo40114mb, configuration2.getOutboundProxyConfiguration(), configuration2.getParamsFromProtectionSettings().getRoutingMode(), zM3765C)) {
                ProtectionManager.f9730R.info("The DNS proxy restart is failed, let's restart the entire protection");
                ProtectionManager.this.m11292S0(true);
            } else {
                configuration2.m11196z(paramsForProtectionMo40114mb);
                configuration2.m11191u(zM3765C);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11356a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$W */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class W extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public W() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11314h0 = ProtectionManager.this.m11314h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11314h0) {
                ProtectionManager.f9730R.info("Won't process the action, the Protection manager state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11314h0);
        }
    }

    /* JADX INFO: renamed from: T0.g$X */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class X extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SupportClasses f9827e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionManager f9828i;

        /* JADX INFO: renamed from: T0.g$X$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9829a;

            static {
                int[] iArr = new int[SupportClasses.a.values().length];
                try {
                    iArr[SupportClasses.a.VpnRevokedBySystem.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f9829a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X(SupportClasses supportClasses, ProtectionManager protectionManager) {
            super(1);
            this.f9827e = supportClasses;
            this.f9828i = protectionManager;
        }

        /* JADX INFO: renamed from: a */
        public final void m11358a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            if (a.f9829a[this.f9827e.getCause().ordinal()] == 1) {
                ProtectionManager.f9730R.info("Receive `Vpn revoked by system`, start pausing protection");
                this.f9828i.m11284J0(StateInfo.b.VpnServiceRevoked);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11358a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$Y */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Y extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public Y() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean z9 = ProtectionManager.this.m11334w0() || ProtectionManager.this.m11314h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!z9) {
                ProtectionManager.f9730R.info("Won't process the 'pause' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: T0.g$Z */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Z extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public Z() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11360a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m11206d();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11360a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11813a extends FunctionReferenceImpl implements Function1<SupportClasses, Unit> {
        public C11813a(Object obj) {
            super(1, obj, ProtectionManager.class, "onVpnStatusChanged", "onVpnStatusChanged(Lcom/adguard/android/service/vpn/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m11361b(SupportClasses p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionManager) this.receiver).m11282H0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SupportClasses supportClasses) {
            m11361b(supportClasses);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11814a0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.c f9833i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11814a0(StateInfo.c cVar) {
            super(1);
            this.f9833i = cVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m11362a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            StateInfo.d state = ProtectionManager.this.m11332u0().getState();
            StateInfo.d dVar = StateInfo.d.Paused;
            if (state != dVar) {
                ProtectionManager.this.m11309e1();
            }
            ProtectionManager.this.m11298Z0(new StateInfo(dVar).m11405i(this.f9833i));
            ProtectionManager.this.integrationManager.mo35325u8();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11362a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11815b extends FunctionReferenceImpl implements Function1<HttpsFilteringStateChangedEvent, Unit> {
        public C11815b(Object obj) {
            super(1, obj, ProtectionManager.class, "onHttpsFilteringStateChanged", "onHttpsFilteringStateChanged(Lcom/adguard/android/management/https/HttpsFilteringStateChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m11363b(HttpsFilteringStateChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionManager) this.receiver).m11279E0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringStateChangedEvent httpsFilteringStateChangedEvent) {
            m11363b(httpsFilteringStateChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11816b0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.b f9835i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11816b0(StateInfo.b bVar) {
            super(1);
            this.f9835i = bVar;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean z9 = !PackageManagerWrapper.f9981a.m11482c(ProtectionManager.this.context).isEmpty();
            ProtectionManager protectionManager = ProtectionManager.this;
            StateInfo.b bVar = this.f9835i;
            if (!z9) {
                ProtectionManager.f9730R.info("No third-party VPN apps detected, let's stop the protection");
                protectionManager.m11303c(bVar);
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: T0.g$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11817c extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public C11817c(Object obj) {
            super(1, obj, ProtectionManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m11365b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionManager) this.receiver).m11281G0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m11365b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11818c0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11818c0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11314h0 = ProtectionManager.this.m11314h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11314h0) {
                ProtectionManager.f9730R.info("Can't process the 'pause with auto recovering or stop' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11314h0);
        }
    }

    /* JADX INFO: renamed from: T0.g$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11819d extends FunctionReferenceImpl implements Function1<ConnectivityStateChanged, Unit> {
        public C11819d(Object obj) {
            super(1, obj, ProtectionManager.class, "onInternetConnectivityChanged", "onInternetConnectivityChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m11367b(ConnectivityStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ProtectionManager) this.receiver).m11280F0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConnectivityStateChanged connectivityStateChanged) {
            m11367b(connectivityStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11820d0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C11820d0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11368a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.m11295W0(protectionManager.protectionSettingsManager.mo13712h3());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11368a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11822e0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.b f9839i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11822e0(StateInfo.b bVar) {
            super(1);
            this.f9839i = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m11369a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11309e1();
            ProtectionManager.this.m11298Z0(new StateInfo(StateInfo.d.Paused).m11404h(this.f9839i).m11405i(StateInfo.c.C10981c.f9920a));
            ProtectionManager.this.integrationManager.mo35325u8();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11369a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\b¨\u0006\u000e"}, m34209d2 = {"LT0/g$f;", "", "<init>", "(LT0/g;)V", "Le7/E;", "a", "()V", "", "Ljava/lang/String;", "ACTION_START", "b", "ACTION_STOP", "c", "ACTION_PAUSE", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C11823f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String ACTION_START = "start";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String ACTION_STOP = "stop";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String ACTION_PAUSE = "pause";

        /* JADX INFO: renamed from: T0.g$f$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"T0/g$f$a", "Lm/a$b;", "", "c", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements AutomatableModule.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ProtectionManager f9844a;

            public a(ProtectionManager protectionManager) {
                this.f9844a = protectionManager;
            }

            @Override // p403m.AutomatableModule.b
            /* JADX INFO: renamed from: c */
            public String mo11371c() {
                ProtectionStarter.a.m11396a(this.f9844a, null, 1, null);
                String string = this.f9844a.context.getString(C7996l.f29386U3);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: T0.g$f$b */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"T0/g$f$b", "Lm/a$b;", "", "c", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements AutomatableModule.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ProtectionManager f9845a;

            public b(ProtectionManager protectionManager) {
                this.f9845a = protectionManager;
            }

            @Override // p403m.AutomatableModule.b
            /* JADX INFO: renamed from: c */
            public String mo11371c() {
                this.f9845a.m11307d1();
                String string = this.f9845a.context.getString(C7996l.f29428V3);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: T0.g$f$c */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"T0/g$f$c", "Lm/a$b;", "", "c", "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements AutomatableModule.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ProtectionManager f9846a;

            public c(ProtectionManager protectionManager) {
                this.f9846a = protectionManager;
            }

            @Override // p403m.AutomatableModule.b
            /* JADX INFO: renamed from: c */
            public String mo11371c() {
                this.f9846a.m11283I0(StateInfo.c.a.f9918a);
                String string = this.f9846a.context.getString(C7996l.f29344T3);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
        }

        public C11823f() {
        }

        /* JADX INFO: renamed from: a */
        public final void m11370a() {
            ProtectionManager.this.automationManager.mo34837K9(this.ACTION_START, new a(ProtectionManager.this));
            ProtectionManager.this.automationManager.mo34837K9(this.ACTION_STOP, new b(ProtectionManager.this));
            ProtectionManager.this.automationManager.mo34837K9(this.ACTION_PAUSE, new c(ProtectionManager.this));
        }
    }

    /* JADX INFO: renamed from: T0.g$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11824f0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11824f0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean z9 = ProtectionManager.this.m11332u0().getState() == StateInfo.d.Started || ProtectionManager.this.m11334w0();
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!z9) {
                ProtectionManager.f9730R.info("Can't process 'pause for duration', current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: T0.g$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11825g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9848a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f9849b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f9850c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f9851d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f9852e;

        static {
            int[] iArr = new int[SupportClasses.b.values().length];
            try {
                iArr[SupportClasses.b.Stopped.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SupportClasses.b.Started.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9848a = iArr;
            int[] iArr2 = new int[RoutingMode.values().length];
            try {
                iArr2[RoutingMode.LocalVpn.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[RoutingMode.AutoProxy.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RoutingMode.ManualProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f9849b = iArr2;
            int[] iArr3 = new int[HttpsFilteringMode.values().length];
            try {
                iArr3[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f9850c = iArr3;
            int[] iArr4 = new int[StorageKey2.values().length];
            try {
                iArr4[StorageKey2.BackgroundActivityCardShouldBeShown.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[StorageKey2.PrivateBrowserOnboardingShouldBeShown.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[StorageKey2.LogLevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[StorageKey2.WebmasterId.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[StorageKey2.CouponId.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[StorageKey2.PrivacyPolicy.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr4[StorageKey2.AutomaticCrashReporting.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[StorageKey2.TechnicalAndInteractionData.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr4[StorageKey2.OnboardingFirstShown.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[StorageKey2.OnboardingSecondShown.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr4[StorageKey2.ProtectionHasBeenStartedOnce.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr4[StorageKey2.UserEmail.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr4[StorageKey2.AutoStart.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr4[StorageKey2.LastTimeProtectionEnabled.ordinal()] = 14;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[StorageKey2.HighContrastTheme.ordinal()] = 15;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr4[StorageKey2.Theme.ordinal()] = 16;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[StorageKey2.TVTheme.ordinal()] = 17;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr4[StorageKey2.AutomationEnabled.ordinal()] = 18;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr4[StorageKey2.AutomationPinCode.ordinal()] = 19;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr4[StorageKey2.WatchdogPeriod.ordinal()] = 20;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr4[StorageKey2.WatchdogEnabled.ordinal()] = 21;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr4[StorageKey2.BatteryStatistics.ordinal()] = 22;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr4[StorageKey2.EnableSamsungPayDetection.ordinal()] = 23;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr4[StorageKey2.ShownAppConflictNotifications.ordinal()] = 24;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[StorageKey2.LanguageCode.ordinal()] = 25;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[StorageKey2.WidgetAlpha.ordinal()] = 26;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[StorageKey2.SelectedStatisticsDatePeriod.ordinal()] = 27;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr4[StorageKey2.SelectedNetworkTypeForRequestsOnStatisticsScreen.ordinal()] = 28;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr4[StorageKey2.SelectedStatisticsSortedByForApplications.ordinal()] = 29;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr4[StorageKey2.SelectedStatisticsSortedByForCompanies.ordinal()] = 30;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr4[StorageKey2.SelectedNetworkTypeForDataUsageOnStatisticsScreen.ordinal()] = 31;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr4[StorageKey2.SelectedNetworkTypeForDnsOnStatisticsScreen.ordinal()] = 32;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr4[StorageKey2.SelectedSortedByOnAllDomainsStatisticsScreen.ordinal()] = 33;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr4[StorageKey2.SelectedSortedByOnAllSubdomainsStatisticsScreen.ordinal()] = 34;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr4[StorageKey2.SelectedSortedByForDomainsOnCompanyStatisticsScreen.ordinal()] = 35;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr4[StorageKey2.SelectedSortedByForApplicationsOnCompanyStatisticsScreen.ordinal()] = 36;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr4[StorageKey2.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen.ordinal()] = 37;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr4[StorageKey2.ForeverDismissedHttpsFilteringCard.ordinal()] = 38;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr4[StorageKey2.IntegrationDialogWasShown.ordinal()] = 39;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr4[StorageKey2.ExitDialogShouldBeShown.ordinal()] = 40;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr4[StorageKey2.PromoNotification.ordinal()] = 41;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr4[StorageKey2.LicenseExpirationNotification.ordinal()] = 42;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr4[StorageKey2.TrialExpirationNotification.ordinal()] = 43;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr4[StorageKey2.CallToBuyLicenseNotification.ordinal()] = 44;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr4[StorageKey2.OutboundProxyAllowToFilterDnsRequests.ordinal()] = 45;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr4[StorageKey2.AutoUpdatePeriod.ordinal()] = 46;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr4[StorageKey2.AutoUpdateEnabled.ordinal()] = 47;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr4[StorageKey2.UpdateNotificationShowsCount.ordinal()] = 48;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr4[StorageKey2.UpdateViaWiFiOnly.ordinal()] = 49;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr4[StorageKey2.UpdateChannel.ordinal()] = 50;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr4[StorageKey2.DeveloperName.ordinal()] = 51;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr4[StorageKey2.FilterRequestsTypes.ordinal()] = 52;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr4[StorageKey2.FilterRequestsOrigins.ordinal()] = 53;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr4[StorageKey2.FilterEventTypes.ordinal()] = 54;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr4[StorageKey2.FilterResourceTypes.ordinal()] = 55;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr4[StorageKey2.FilterApps.ordinal()] = 56;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr4[StorageKey2.FilterCompanies.ordinal()] = 57;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr4[StorageKey2.ShowUniqueUrlsOnly.ordinal()] = 58;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr4[StorageKey2.BrowsingSecurityRecommendedUpdateTime.ordinal()] = 59;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr4[StorageKey2.CRLiteRecommendedUpdateTime.ordinal()] = 60;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr4[StorageKey2.PreferredServersByUser.ordinal()] = 61;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr4[StorageKey2.IntegrationEnabled.ordinal()] = 62;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr4[StorageKey2.RemovedHtmlLogEnabled.ordinal()] = 63;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr4[StorageKey2.ScriptletsDebuggingEnabled.ordinal()] = 64;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr4[StorageKey2.WhatsNewDialogShownLastVersion.ordinal()] = 65;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr4[StorageKey2.EnableUpstreamsValidation.ordinal()] = 66;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr4[StorageKey2.ProcessedFiltersUpdatesProblemsSnacks.ordinal()] = 67;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr4[StorageKey2.HiddenHomeCards.ordinal()] = 68;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr4[StorageKey2.ApplicableHomeCardIds.ordinal()] = 69;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr4[StorageKey2.ShownHomeStoryCards.ordinal()] = 70;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr4[StorageKey2.ShowDeveloperToolsOnHomeScreen.ordinal()] = 71;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr4[StorageKey2.DisableYoutubePlayer.ordinal()] = 72;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr4[StorageKey2.AnnoyanceFilterIdsWithConsentApproved.ordinal()] = 73;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr4[StorageKey2.SynchronizationLastTime.ordinal()] = 74;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr4[StorageKey2.LocalizationUpdateCounter.ordinal()] = 75;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr4[StorageKey2.DnsLocalizationUpdateCounter.ordinal()] = 76;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr4[StorageKey2.BrowserDefaultDialogWasShown.ordinal()] = 77;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr4[StorageKey2.SearchSuggestionsEnabled.ordinal()] = 78;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr4[StorageKey2.EnabledSearchSuggestionsDialogWasShown.ordinal()] = 79;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr4[StorageKey2.CreateShortcutDialogWasShown.ordinal()] = 80;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr4[StorageKey2.CountOfOpeningPrivateBrowser.ordinal()] = 81;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr4[StorageKey2.CanShowCreateShortcutXiaomiDialog.ordinal()] = 82;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr4[StorageKey2.SearchEngine.ordinal()] = 83;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr4[StorageKey2.DisableIntegration.ordinal()] = 84;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr4[StorageKey2.EventsSyntheticId.ordinal()] = 85;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr4[StorageKey2.DeviceFallbackId.ordinal()] = 86;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr4[StorageKey2.FirstOpenTimeInMs.ordinal()] = 87;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                iArr4[StorageKey2.CustomTelemetryUrl.ordinal()] = 88;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                iArr4[StorageKey2.MigrationOutcomeSucceeded.ordinal()] = 89;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                iArr4[StorageKey2.NotificationsDialogShouldBeShown.ordinal()] = 90;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                iArr4[StorageKey2.DisableSecurityRelatedFeatures.ordinal()] = 91;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                iArr4[StorageKey2.DisablePauseProtection.ordinal()] = 92;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                iArr4[StorageKey2.SimplifiedUiMode.ordinal()] = 93;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                iArr4[StorageKey2.UpdateBadgeActive.ordinal()] = 94;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                iArr4[StorageKey2.LanguageAgreedWithSystem.ordinal()] = 95;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                iArr4[StorageKey2.LastSeenUpdateVersion.ordinal()] = 96;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                iArr4[StorageKey2.VpnRevocationRecoveryDelay.ordinal()] = 97;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                iArr4[StorageKey2.VpnRevocationRecoveryRescheduleDelay.ordinal()] = 98;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                iArr4[StorageKey2.PauseProtectionDuration.ordinal()] = 99;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                iArr4[StorageKey2.FirewallEnabled.ordinal()] = 100;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                iArr4[StorageKey2.FirewallGlobalRuleEnabled.ordinal()] = 101;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                iArr4[StorageKey2.FirewallCustomRulesEnabled.ordinal()] = 102;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                iArr4[StorageKey2.FirewallGlobalRule.ordinal()] = 103;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                iArr4[StorageKey2.FirewallNotificationsEnabled.ordinal()] = 104;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                iArr4[StorageKey2.FirewallCustomRules.ordinal()] = 105;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                iArr4[StorageKey2.FirewallNotificationRules.ordinal()] = 106;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                iArr4[StorageKey2.ReconfigureAutoProxyOnNetworkChange.ordinal()] = 107;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                iArr4[StorageKey2.ShowToastAfterProtectionRestart.ordinal()] = 108;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                iArr4[StorageKey2.ProxyPort.ordinal()] = 109;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                iArr4[StorageKey2.PlusCachedState.ordinal()] = 110;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                iArr4[StorageKey2.FilteringQuality.ordinal()] = 111;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                iArr4[StorageKey2.RoutingMode.ordinal()] = 112;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                iArr4[StorageKey2.WritePcap.ordinal()] = 113;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                iArr4[StorageKey2.FiltersList.ordinal()] = 114;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                iArr4[StorageKey2.FiltersMeta.ordinal()] = 115;
            } catch (NoSuchFieldError unused122) {
            }
            try {
                iArr4[StorageKey2.UserFilterEnabled.ordinal()] = 116;
            } catch (NoSuchFieldError unused123) {
            }
            try {
                iArr4[StorageKey2.AllUserFilterRules.ordinal()] = 117;
            } catch (NoSuchFieldError unused124) {
            }
            try {
                iArr4[StorageKey2.DisabledUserFilterRules.ordinal()] = 118;
            } catch (NoSuchFieldError unused125) {
            }
            try {
                iArr4[StorageKey2.AllowListEnabled.ordinal()] = 119;
            } catch (NoSuchFieldError unused126) {
            }
            try {
                iArr4[StorageKey2.AllAllowListRules.ordinal()] = 120;
            } catch (NoSuchFieldError unused127) {
            }
            try {
                iArr4[StorageKey2.DisabledAllowListRules.ordinal()] = 121;
            } catch (NoSuchFieldError unused128) {
            }
            try {
                iArr4[StorageKey2.AdBlockingEnabled.ordinal()] = 122;
            } catch (NoSuchFieldError unused129) {
            }
            try {
                iArr4[StorageKey2.AnnoyancesEnabled.ordinal()] = 123;
            } catch (NoSuchFieldError unused130) {
            }
            try {
                iArr4[StorageKey2.BrowsingSecurityEnabled.ordinal()] = 124;
            } catch (NoSuchFieldError unused131) {
            }
            try {
                iArr4[StorageKey2.LanguageSpecificAdBlockingEnabled.ordinal()] = 125;
            } catch (NoSuchFieldError unused132) {
            }
            try {
                iArr4[StorageKey2.FilteringPermissionsList.ordinal()] = 126;
            } catch (NoSuchFieldError unused133) {
            }
            try {
                iArr4[StorageKey2.StealthModeEnabled.ordinal()] = 127;
            } catch (NoSuchFieldError unused134) {
            }
            try {
                iArr4[StorageKey2.SelfDestructingFirstPartyCookie.ordinal()] = 128;
            } catch (NoSuchFieldError unused135) {
            }
            try {
                iArr4[StorageKey2.FirstPartyCookieValue.ordinal()] = 129;
            } catch (NoSuchFieldError unused136) {
            }
            try {
                iArr4[StorageKey2.SelfDestructingThirdPartyCookie.ordinal()] = 130;
            } catch (NoSuchFieldError unused137) {
            }
            try {
                iArr4[StorageKey2.ThirdPartyCookieValue.ordinal()] = 131;
            } catch (NoSuchFieldError unused138) {
            }
            try {
                iArr4[StorageKey2.HideUserAgent.ordinal()] = 132;
            } catch (NoSuchFieldError unused139) {
            }
            try {
                iArr4[StorageKey2.CustomUserAgent.ordinal()] = 133;
            } catch (NoSuchFieldError unused140) {
            }
            try {
                iArr4[StorageKey2.HideIpAddress.ordinal()] = 134;
            } catch (NoSuchFieldError unused141) {
            }
            try {
                iArr4[StorageKey2.CustomIpAddress.ordinal()] = 135;
            } catch (NoSuchFieldError unused142) {
            }
            try {
                iArr4[StorageKey2.HideRefererFromThirdParties.ordinal()] = 136;
            } catch (NoSuchFieldError unused143) {
            }
            try {
                iArr4[StorageKey2.CustomReferer.ordinal()] = 137;
            } catch (NoSuchFieldError unused144) {
            }
            try {
                iArr4[StorageKey2.BlockLocation.ordinal()] = 138;
            } catch (NoSuchFieldError unused145) {
            }
            try {
                iArr4[StorageKey2.BlockPushApi.ordinal()] = 139;
            } catch (NoSuchFieldError unused146) {
            }
            try {
                iArr4[StorageKey2.BlockWebRtc.ordinal()] = 140;
            } catch (NoSuchFieldError unused147) {
            }
            try {
                iArr4[StorageKey2.DisableThirdPartyRequestsAuthorization.ordinal()] = 141;
            } catch (NoSuchFieldError unused148) {
            }
            try {
                iArr4[StorageKey2.DisableCacheForThirdPartyRequests.ordinal()] = 142;
            } catch (NoSuchFieldError unused149) {
            }
            try {
                iArr4[StorageKey2.RemoveXClientDataHeader.ordinal()] = 143;
            } catch (NoSuchFieldError unused150) {
            }
            try {
                iArr4[StorageKey2.ProtectFromDpi.ordinal()] = 144;
            } catch (NoSuchFieldError unused151) {
            }
            try {
                iArr4[StorageKey2.ClientHelloSplitFragmentEnabled.ordinal()] = 145;
            } catch (NoSuchFieldError unused152) {
            }
            try {
                iArr4[StorageKey2.ClientHelloSplitFragmentSize.ordinal()] = 146;
            } catch (NoSuchFieldError unused153) {
            }
            try {
                iArr4[StorageKey2.ClientHelloSplitStrategy.ordinal()] = 147;
            } catch (NoSuchFieldError unused154) {
            }
            try {
                iArr4[StorageKey2.HttpSplitFragmentEnabled.ordinal()] = 148;
            } catch (NoSuchFieldError unused155) {
            }
            try {
                iArr4[StorageKey2.HttpSplitFragmentSize.ordinal()] = 149;
            } catch (NoSuchFieldError unused156) {
            }
            try {
                iArr4[StorageKey2.SplitDelayMs.ordinal()] = 150;
            } catch (NoSuchFieldError unused157) {
            }
            try {
                iArr4[StorageKey2.HttpSpaceJuggling.ordinal()] = 151;
            } catch (NoSuchFieldError unused158) {
            }
            try {
                iArr4[StorageKey2.IncreaseFirstPacketSize.ordinal()] = 152;
            } catch (NoSuchFieldError unused159) {
            }
            try {
                iArr4[StorageKey2.SendDoNotTrackSignals.ordinal()] = 153;
            } catch (NoSuchFieldError unused160) {
            }
            try {
                iArr4[StorageKey2.HideSearchQuery.ordinal()] = 154;
            } catch (NoSuchFieldError unused161) {
            }
            try {
                iArr4[StorageKey2.HttpsFilteringEnabled.ordinal()] = 155;
            } catch (NoSuchFieldError unused162) {
            }
            try {
                iArr4[StorageKey2.CertKeyPairInPem.ordinal()] = 156;
            } catch (NoSuchFieldError unused163) {
            }
            try {
                iArr4[StorageKey2.SecondaryCertKeyPairInPem.ordinal()] = 157;
            } catch (NoSuchFieldError unused164) {
            }
            try {
                iArr4[StorageKey2.FilterWithEvCertificate.ordinal()] = 158;
            } catch (NoSuchFieldError unused165) {
            }
            try {
                iArr4[StorageKey2.HttpsFilteringMode.ordinal()] = 159;
            } catch (NoSuchFieldError unused166) {
            }
            try {
                iArr4[StorageKey2.HttpsAllowlistEnabled.ordinal()] = 160;
            } catch (NoSuchFieldError unused167) {
            }
            try {
                iArr4[StorageKey2.HttpsBlocklistEnabled.ordinal()] = 161;
            } catch (NoSuchFieldError unused168) {
            }
            try {
                iArr4[StorageKey2.HttpsAllowList.ordinal()] = 162;
            } catch (NoSuchFieldError unused169) {
            }
            try {
                iArr4[StorageKey2.HttpsBlockList.ordinal()] = 163;
            } catch (NoSuchFieldError unused170) {
            }
            try {
                iArr4[StorageKey2.DisabledHttpsBlocklistRules.ordinal()] = 164;
            } catch (NoSuchFieldError unused171) {
            }
            try {
                iArr4[StorageKey2.ExcludedSubdomainsHttpsAllowlistRules.ordinal()] = 165;
            } catch (NoSuchFieldError unused172) {
            }
            try {
                iArr4[StorageKey2.ExcludedSubdomainsHttpsBlocklistRules.ordinal()] = 166;
            } catch (NoSuchFieldError unused173) {
            }
            try {
                iArr4[StorageKey2.DeletedHttpsAllowlistDefaultRules.ordinal()] = 167;
            } catch (NoSuchFieldError unused174) {
            }
            try {
                iArr4[StorageKey2.DisabledHttpsAllowlistDefaultRules.ordinal()] = 168;
            } catch (NoSuchFieldError unused175) {
            }
            try {
                iArr4[StorageKey2.HttpsAllowlistCustomRules.ordinal()] = 169;
            } catch (NoSuchFieldError unused176) {
            }
            try {
                iArr4[StorageKey2.DisabledHttpsAllowlistCustomRules.ordinal()] = 170;
            } catch (NoSuchFieldError unused177) {
            }
            try {
                iArr4[StorageKey2.WriteHAR.ordinal()] = 171;
            } catch (NoSuchFieldError unused178) {
            }
            try {
                iArr4[StorageKey2.OutboundProxyEnabled.ordinal()] = 172;
            } catch (NoSuchFieldError unused179) {
            }
            try {
                iArr4[StorageKey2.Proxies.ordinal()] = 173;
            } catch (NoSuchFieldError unused180) {
            }
            try {
                iArr4[StorageKey2.SelectedProxyId.ordinal()] = 174;
            } catch (NoSuchFieldError unused181) {
            }
            try {
                iArr4[StorageKey2.PortRanges.ordinal()] = 175;
            } catch (NoSuchFieldError unused182) {
            }
            try {
                iArr4[StorageKey2.ExcludedPackagesAndUids.ordinal()] = 176;
            } catch (NoSuchFieldError unused183) {
            }
            try {
                iArr4[StorageKey2.QuicBypassPackages.ordinal()] = 177;
            } catch (NoSuchFieldError unused184) {
            }
            try {
                iArr4[StorageKey2.Mtu.ordinal()] = 178;
            } catch (NoSuchFieldError unused185) {
            }
            try {
                iArr4[StorageKey2.IPv4Address.ordinal()] = 179;
            } catch (NoSuchFieldError unused186) {
            }
            try {
                iArr4[StorageKey2.ExcludedIPv4Routes.ordinal()] = 180;
            } catch (NoSuchFieldError unused187) {
            }
            try {
                iArr4[StorageKey2.IncludeGateway.ordinal()] = 181;
            } catch (NoSuchFieldError unused188) {
            }
            try {
                iArr4[StorageKey2.ForceIPv4DefaultRoute.ordinal()] = 182;
            } catch (NoSuchFieldError unused189) {
            }
            try {
                iArr4[StorageKey2.ForceIPv4ComplexRoute.ordinal()] = 183;
            } catch (NoSuchFieldError unused190) {
            }
            try {
                iArr4[StorageKey2.IPv6Address.ordinal()] = 184;
            } catch (NoSuchFieldError unused191) {
            }
            try {
                iArr4[StorageKey2.IPv6FilteringEnabled.ordinal()] = 185;
            } catch (NoSuchFieldError unused192) {
            }
            try {
                iArr4[StorageKey2.ExcludedIPv6Routes.ordinal()] = 186;
            } catch (NoSuchFieldError unused193) {
            }
            try {
                iArr4[StorageKey2.TcpKeepAliveProbes.ordinal()] = 187;
            } catch (NoSuchFieldError unused194) {
            }
            try {
                iArr4[StorageKey2.TcpKeepAliveIdleTimeSeconds.ordinal()] = 188;
            } catch (NoSuchFieldError unused195) {
            }
            try {
                iArr4[StorageKey2.TcpKeepAliveTimeoutSeconds.ordinal()] = 189;
            } catch (NoSuchFieldError unused196) {
            }
            try {
                iArr4[StorageKey2.DnsEnabled.ordinal()] = 190;
            } catch (NoSuchFieldError unused197) {
            }
            try {
                iArr4[StorageKey2.DnsFilteringEnabled.ordinal()] = 191;
            } catch (NoSuchFieldError unused198) {
            }
            try {
                iArr4[StorageKey2.SelectedDnsServerId.ordinal()] = 192;
            } catch (NoSuchFieldError unused199) {
            }
            try {
                iArr4[StorageKey2.CustomDnsServers.ordinal()] = 193;
            } catch (NoSuchFieldError unused200) {
            }
            try {
                iArr4[StorageKey2.DnsFallbackUpstreamsType.ordinal()] = 194;
            } catch (NoSuchFieldError unused201) {
            }
            try {
                iArr4[StorageKey2.DnsFallbackUpstreams.ordinal()] = 195;
            } catch (NoSuchFieldError unused202) {
            }
            try {
                iArr4[StorageKey2.DnsBootstrapUpstreamsType.ordinal()] = 196;
            } catch (NoSuchFieldError unused203) {
            }
            try {
                iArr4[StorageKey2.DnsBootstrapUpstreams.ordinal()] = 197;
            } catch (NoSuchFieldError unused204) {
            }
            try {
                iArr4[StorageKey2.DnsFallbackDomains.ordinal()] = 198;
            } catch (NoSuchFieldError unused205) {
            }
            try {
                iArr4[StorageKey2.FilterSecureDnsEnabled.ordinal()] = 199;
            } catch (NoSuchFieldError unused206) {
            }
            try {
                iArr4[StorageKey2.FilterSecureDnsType.ordinal()] = 200;
            } catch (NoSuchFieldError unused207) {
            }
            try {
                iArr4[StorageKey2.EnableECH.ordinal()] = 201;
            } catch (NoSuchFieldError unused208) {
            }
            try {
                iArr4[StorageKey2.Http3FilteringEnabled.ordinal()] = 202;
            } catch (NoSuchFieldError unused209) {
            }
            try {
                iArr4[StorageKey2.EnableOSCP.ordinal()] = 203;
            } catch (NoSuchFieldError unused210) {
            }
            try {
                iArr4[StorageKey2.DnsDetectSearchDomains.ordinal()] = 204;
            } catch (NoSuchFieldError unused211) {
            }
            try {
                iArr4[StorageKey2.DnsAdBlockingRulesBlockingType.ordinal()] = 205;
            } catch (NoSuchFieldError unused212) {
            }
            try {
                iArr4[StorageKey2.DnsHostsRulesBlockingType.ordinal()] = 206;
            } catch (NoSuchFieldError unused213) {
            }
            try {
                iArr4[StorageKey2.DnsRequestTimeout.ordinal()] = 207;
            } catch (NoSuchFieldError unused214) {
            }
            try {
                iArr4[StorageKey2.DnsFiltersList.ordinal()] = 208;
            } catch (NoSuchFieldError unused215) {
            }
            try {
                iArr4[StorageKey2.DnsFiltersMeta.ordinal()] = 209;
            } catch (NoSuchFieldError unused216) {
            }
            try {
                iArr4[StorageKey2.DnsUserFilterEnabled.ordinal()] = 210;
            } catch (NoSuchFieldError unused217) {
            }
            try {
                iArr4[StorageKey2.DnsUserRules.ordinal()] = 211;
            } catch (NoSuchFieldError unused218) {
            }
            try {
                iArr4[StorageKey2.DnsBlockedResponseTtlSecs.ordinal()] = 212;
            } catch (NoSuchFieldError unused219) {
            }
            try {
                iArr4[StorageKey2.DnsCustomBlockingIpv4.ordinal()] = 213;
            } catch (NoSuchFieldError unused220) {
            }
            try {
                iArr4[StorageKey2.DnsCustomBlockingIpv6.ordinal()] = 214;
            } catch (NoSuchFieldError unused221) {
            }
            try {
                iArr4[StorageKey2.DnsCacheSize.ordinal()] = 215;
            } catch (NoSuchFieldError unused222) {
            }
            try {
                iArr4[StorageKey2.DnsBlockEch.ordinal()] = 216;
            } catch (NoSuchFieldError unused223) {
            }
            try {
                iArr4[StorageKey2.DnsOutboundProxyAutomaticUpstreams.ordinal()] = 217;
            } catch (NoSuchFieldError unused224) {
            }
            try {
                iArr4[StorageKey2.TryHttp3ForDoH.ordinal()] = 218;
            } catch (NoSuchFieldError unused225) {
            }
            try {
                iArr4[StorageKey2.EnableServfailOnUpstreamsFailure.ordinal()] = 219;
            } catch (NoSuchFieldError unused226) {
            }
            try {
                iArr4[StorageKey2.EnableFallbackForNonFallbackDomains.ordinal()] = 220;
            } catch (NoSuchFieldError unused227) {
            }
            try {
                iArr4[StorageKey2.DisabledDnsUserRules.ordinal()] = 221;
            } catch (NoSuchFieldError unused228) {
            }
            try {
                iArr4[StorageKey2.ExtensionsEnabled.ordinal()] = 222;
            } catch (NoSuchFieldError unused229) {
            }
            try {
                iArr4[StorageKey2.OutboundProxyPermissionsList.ordinal()] = 223;
            } catch (NoSuchFieldError unused230) {
            }
            try {
                iArr4[StorageKey2.ExtensionInfos.ordinal()] = 224;
            } catch (NoSuchFieldError unused231) {
            }
            try {
                iArr4[StorageKey2.PostQuantumCryptographyEnabled.ordinal()] = 225;
            } catch (NoSuchFieldError unused232) {
            }
            try {
                iArr4[StorageKey2.DnsUseSystemDnsResolverForAutomaticDns.ordinal()] = 226;
            } catch (NoSuchFieldError unused233) {
            }
            f9851d = iArr4;
            int[] iArr5 = new int[StateInfo.d.values().length];
            try {
                iArr5[StateInfo.d.Stopped.ordinal()] = 1;
            } catch (NoSuchFieldError unused234) {
            }
            try {
                iArr5[StateInfo.d.Started.ordinal()] = 2;
            } catch (NoSuchFieldError unused235) {
            }
            try {
                iArr5[StateInfo.d.Paused.ordinal()] = 3;
            } catch (NoSuchFieldError unused236) {
            }
            try {
                iArr5[StateInfo.d.Starting.ordinal()] = 4;
            } catch (NoSuchFieldError unused237) {
            }
            try {
                iArr5[StateInfo.d.Restarting.ordinal()] = 5;
            } catch (NoSuchFieldError unused238) {
            }
            f9852e = iArr5;
        }
    }

    /* JADX INFO: renamed from: T0.g$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11826g0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C11826g0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11373a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m11206d();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11373a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11827h extends Lambda implements InterfaceC10177a<Unit> {
        public C11827h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionManager.this.bus.mo35001a(Reflection.m34216b(SupportClasses2.class), new SupportClasses2());
        }
    }

    /* JADX INFO: renamed from: T0.g$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11828h0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PauseDuration f9856i;

        /* JADX INFO: renamed from: T0.g$h0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
            public a(Object obj) {
                super(0, obj, ProtectionManager.class, "resumeFromTimedPauseIfActual", "resumeFromTimedPauseIfActual()V", 0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((ProtectionManager) this.receiver).m11293U0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11828h0(PauseDuration pauseDuration) {
            super(1);
            this.f9856i = pauseDuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m11374a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            StateInfo.d state = ProtectionManager.this.m11332u0().getState();
            StateInfo.d dVar = StateInfo.d.Paused;
            if (state != dVar) {
                ProtectionManager.this.m11309e1();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() + this.f9856i.getMillis();
            ProtectionManager.this.m11298Z0(new StateInfo(dVar).m11405i(new StateInfo.c.Timer(jElapsedRealtime, this.f9856i)));
            ProtectionManager.this.integrationManager.mo35325u8();
            ProtectionManager.this.pauseAutoResumeTrigger.m11210h(jElapsedRealtime, new a(ProtectionManager.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11374a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11829i extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11829i() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11314h0 = ProtectionManager.this.m11314h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11314h0) {
                ProtectionManager.f9730R.info("Can't process the 'check the current configuration to restart' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11314h0);
        }
    }

    /* JADX INFO: renamed from: T0.g$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11830i0 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public C11830i0(Object obj) {
            super(1, obj, AsyncLoggerDecorator.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m11376b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AsyncLoggerDecorator) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m11376b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11831j extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11831j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11310f0 = ProtectionManager.this.m11310f0();
            if (!zM11310f0) {
                ProtectionManager.f9730R.info("The protection restart is not needed");
            }
            return Boolean.valueOf(zM11310f0);
        }
    }

    /* JADX INFO: renamed from: T0.g$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11832j0 extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Configuration2 f9860i;

        /* JADX INFO: renamed from: T0.g$j0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9861e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Configuration2 configuration2) {
                super(0);
                this.f9861e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("IPv6 filtering enabled ", String.valueOf(this.f9861e.getParamsFromProtectionSettings().getIpv6FilteringEnabled()));
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$b */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final b f9862e = new b();

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Routing", "");
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$c */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9863e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Configuration2 configuration2) {
                super(0);
                this.f9863e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("IPv6 routing strategy", this.f9863e.getParamsFromRouting().getStrategy().getExplanation());
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$d */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class d extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final d f9864e = new d();

            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("General settings", "");
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$e */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class e extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9865e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Configuration2 configuration2) {
                super(0);
                this.f9865e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Permissions checker", "hash=[" + this.f9865e.getPermissionsChecker().hashCode() + "]");
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$f */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class f extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9866e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Configuration2 configuration2) {
                super(0);
                this.f9866e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Network rules", "hash=[" + this.f9866e.m11180j().hashCode() + "]");
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$g */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class g extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final g f9867e = new g();

            public g() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Protection settings", "");
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$h */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class h extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9868e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(Configuration2 configuration2) {
                super(0);
                this.f9868e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Routing mode", String.valueOf(this.f9868e.getParamsFromProtectionSettings().getRoutingMode()));
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$i */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class i extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9869e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(Configuration2 configuration2) {
                super(0);
                this.f9869e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Manual Proxy port", String.valueOf(this.f9869e.getParamsFromProtectionSettings().getProxyPort()));
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$j */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class j extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9870e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(Configuration2 configuration2) {
                super(0);
                this.f9870e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("TCP Keepalive probes", String.valueOf(this.f9870e.getParamsFromProtectionSettings().getTcpKeepAliveProbes()));
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$k */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class k extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9871e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(Configuration2 configuration2) {
                super(0);
                this.f9871e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("TCP Keepalive IDLE time", this.f9871e.getParamsFromProtectionSettings().getTcpKeepAliveIdleTimeSeconds() + "s");
            }
        }

        /* JADX INFO: renamed from: T0.g$j0$l */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class l extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f9872e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(Configuration2 configuration2) {
                super(0);
                this.f9872e = configuration2;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("TCP Keepalive timeout", this.f9872e.getParamsFromProtectionSettings().getTcpKeepAliveTimeoutSeconds() + "s");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11832j0(Configuration2 configuration2) {
            super(1);
            this.f9860i = configuration2;
        }

        /* JADX INFO: renamed from: a */
        public final void m11378a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("Protection Configurations");
            tablePrinter.m11784e();
            tablePrinter.m11788i(d.f9864e);
            ProtectionManager.this.outboundProxyConfigProvider.m11730b(tablePrinter, this.f9860i.getParamsFromOutboundProxy().getOutboundProxyParams());
            tablePrinter.m11788i(new e(this.f9860i));
            tablePrinter.m11788i(new f(this.f9860i));
            tablePrinter.m11784e();
            ProtectionManager.this.filteringConfigProvider.m11724g(tablePrinter, this.f9860i.getParamsFromFiltering());
            tablePrinter.m11784e();
            tablePrinter.m11788i(g.f9867e);
            tablePrinter.m11788i(new h(this.f9860i));
            tablePrinter.m11788i(new i(this.f9860i));
            tablePrinter.m11788i(new j(this.f9860i));
            tablePrinter.m11788i(new k(this.f9860i));
            tablePrinter.m11788i(new l(this.f9860i));
            TablePrinterPackagerExtensions.m28756a(tablePrinter, "Excluded apps", ProtectionManager.this.m11319j1(this.f9860i.getExcludedApps()));
            tablePrinter.m11788i(new a(this.f9860i));
            TablePrinterPackagerExtensions.m28756a(tablePrinter, "Excluded IPv4 routes", this.f9860i.getParamsFromProtectionSettings().m13733a());
            TablePrinterPackagerExtensions.m28756a(tablePrinter, "Excluded IPv6 routes", this.f9860i.getParamsFromProtectionSettings().m13734b());
            tablePrinter.m11784e();
            ProtectionManager.this.m11276B0(tablePrinter, this.f9860i.getParamsFromVpnSettings());
            tablePrinter.m11784e();
            ProtectionManager.this.m11275A0(tablePrinter, this.f9860i.getParamsFromHttpsFiltering());
            tablePrinter.m11784e();
            ProtectionManager.this.m11277C0(tablePrinter, this.f9860i.getParamsFromDnsFiltering());
            tablePrinter.m11784e();
            ProtectionManager.this.filteringConfigProvider.m11722e(tablePrinter, this.f9860i.getParamsFromExtensions());
            tablePrinter.m11784e();
            tablePrinter.m11788i(b.f9862e);
            tablePrinter.m11788i(new c(this.f9860i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m11378a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11833k extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C11833k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11379a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11292S0(true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11379a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11834k0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C11834k0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11380a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.checkVpnStateTaskId = null;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11380a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "reply", "Le7/E;", "a", "([B)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11835l extends Lambda implements Function1<byte[], Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f9876i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ short f9877j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11835l(long j10, short s10) {
            super(1);
            this.f9876i = j10;
            this.f9877j = s10;
        }

        /* JADX INFO: renamed from: a */
        public final void m11381a(byte[] reply) {
            Intrinsics3.m34267g(reply, "reply");
            ProxyServerWrapper proxyServerWrapper = ProtectionManager.this.proxyServerWrapper;
            if (proxyServerWrapper != null) {
                proxyServerWrapper.m12818K(this.f9876i, this.f9877j, reply);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
            m11381a(bArr);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$l0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11836l0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11836l0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11312g0 = ProtectionManager.this.m11312g0(StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11312g0) {
                ProtectionManager.f9730R.debug("Can't process VPN recovery, current state is " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11312g0);
        }
    }

    /* JADX INFO: renamed from: T0.g$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11837m extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f9879e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11837m(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9879e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Enable TLS 1.3", String.valueOf(this.f9879e.getEnableTls13()));
        }
    }

    /* JADX INFO: renamed from: T0.g$m0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11838m0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11838m0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean z9 = ProtectionManager.this.m11332u0().getCause() == StateInfo.b.VpnServiceRevoked;
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!z9) {
                ProtectionManager.f9730R.debug("Pause reason is '" + protectionManager.m11332u0().getCause() + "', no needs to schedule VPN state check");
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: T0.g$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11839n extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C11839n f9881e = new C11839n();

        public C11839n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("VPN settings", "Is empty due to the transport mode");
        }
    }

    /* JADX INFO: renamed from: T0.g$n0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11840n0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C11840n0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11384a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            if (C0661e.f2609n.m3772J()) {
                ProtectionManager.f9730R.debug("Third-party VPN network interface is still up, let's try the auto-recovering a little bit later");
                ProtectionManager protectionManager = ProtectionManager.this;
                protectionManager.m11295W0(protectionManager.protectionSettingsManager.mo13711h1());
            } else if (LocalVpnService.INSTANCE.m17072o(ProtectionManager.this.context)) {
                ProtectionManager.f9730R.debug("No active third-party VPN network interface detected, let's recover the protection");
                ProtectionStarter.a.m11396a(ProtectionManager.this, null, 1, null);
            } else {
                ProtectionManager.f9730R.debug("VPN Service cannot be prepared, looks like VPN profile has been removed");
                ProtectionManager.this.m11303c(StateInfo.b.VpnProfileRemoved);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11384a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11841o extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C11841o f9883e = new C11841o();

        public C11841o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("VPN settings", "");
        }
    }

    /* JADX INFO: renamed from: T0.g$o0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11842o0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C11842o0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11314h0 = ProtectionManager.this.m11314h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11314h0) {
                ProtectionManager.f9730R.info("Can't process the 'restart' request, current state: " + protectionManager.m11332u0());
            }
            return Boolean.valueOf(zM11314h0);
        }
    }

    /* JADX INFO: renamed from: T0.g$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11843p extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11843p(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9885e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("VPN MTU", String.valueOf(this.f9885e.getMtu()));
        }
    }

    /* JADX INFO: renamed from: T0.g$p0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11844p0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C11844p0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11386a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m11206d();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11386a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11845q extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9887e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11845q(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9887e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("PCAP writing", String.valueOf(this.f9887e.getWritePcap()));
        }
    }

    /* JADX INFO: renamed from: T0.g$q0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11846q0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.a f9889i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<ProtectionFunctionalityState> f9890j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11846q0(StateInfo.a aVar, Ref4<ProtectionFunctionalityState> ref4) {
            super(1);
            this.f9889i = aVar;
            this.f9890j = ref4;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, n0.d] */
        /* JADX INFO: renamed from: a */
        public final void m11387a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.this.m11298Z0(new StateInfo(StateInfo.d.Restarting).m11403g(this.f9889i));
            this.f9890j.f36707e = ProtectionManager.this.integrationManager.mo35325u8();
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.m11298Z0(protectionManager.m11332u0().m11397a().m11406j(this.f9890j.f36707e));
            ProtectionManager.this.m11309e1();
            ProtectionManager.this.statisticsManager.m16138S();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11387a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11847r extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9891e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11847r(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9891e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("IPv4 TUN interface address", this.f9891e.getIpv4Address());
        }
    }

    /* JADX INFO: renamed from: T0.g$r0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11848r0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref4<ProtectionFunctionalityState> f9893i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11848r0(Ref4<ProtectionFunctionalityState> ref4) {
            super(1);
            this.f9893i = ref4;
        }

        /* JADX INFO: renamed from: a */
        public final void m11388a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.configuration = protectionManager.m11322l0(this.f9893i.f36707e, true);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11388a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11849s extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9894e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11849s(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9894e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Force IPv4 default route", String.valueOf(this.f9894e.getForceIPv4DefaultRoute()));
        }
    }

    /* JADX INFO: renamed from: T0.g$s0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11850s0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: T0.g$s0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9896a;

            static {
                int[] iArr = new int[FilterSecureDnsType.values().length];
                try {
                    iArr[FilterSecureDnsType.FilterOnTheFly.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FilterSecureDnsType.RedirectToDnsProxy.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f9896a = iArr;
            }
        }

        public C11850s0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            int iValueOf;
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m11303c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = configuration2.getParamsFromOutboundProxy().getOutboundProxyParams();
            Boolean boolValueOf = (outboundProxyParams == null || (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) == null || (settings = selectedOutboundProxy.getSettings()) == null) ? null : Boolean.valueOf(settings.getFakeDnsEnabled());
            Boolean bool = Boolean.TRUE;
            if (Intrinsics3.m34262b(boolValueOf, bool)) {
                ProtectionManager.this.fakeDns = new FakeDns(0);
                ProxyUtils.setFakeDnsForOutboundProxy(ProtectionManager.this.fakeDns);
                return bool;
            }
            DnsFilteringManager.ParamsForProtection paramsForProtectionM11182l = configuration2.getParamsFromDnsFiltering();
            if (paramsForProtectionM11182l == null) {
                return bool;
            }
            if (!ProtectionManager.this.m11300a1(configuration2, paramsForProtectionM11182l)) {
                ProtectionManager.this.m11303c(StateInfo.b.DnsProxyNotStarted);
                return Boolean.FALSE;
            }
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM11185o = configuration2.getParamsFromHttpsFiltering();
            if (paramsForProtectionM11185o == null) {
                return bool;
            }
            DnsProxyWrapper dnsProxyWrapper = ProtectionManager.this.dnsProxyWrapper;
            if (dnsProxyWrapper == null) {
                ProtectionManager.this.m11303c(StateInfo.b.DnsProxyIsNull);
                return Boolean.FALSE;
            }
            configuration2.m11192v(Integer.valueOf(dnsProxyWrapper.getListenPort()));
            if (paramsForProtectionM11182l.getFilterSecureDnsEnabled()) {
                int i10 = a.f9896a[paramsForProtectionM11182l.getFilterSecureDnsType().ordinal()];
                if (i10 == 1) {
                    iValueOf = 0;
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iValueOf = Integer.valueOf(dnsProxyWrapper.getListenPort());
                }
                configuration2.m11194x(iValueOf);
            }
            if (paramsForProtectionM11185o.getEchEnabled()) {
                configuration2.m11193w(Integer.valueOf(paramsForProtectionM11182l.getBlockEch() ? dnsProxyWrapper.getBlockEchListenerPort() : dnsProxyWrapper.getListenPort()));
            }
            return bool;
        }
    }

    /* JADX INFO: renamed from: T0.g$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11851t extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9897e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11851t(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9897e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Force IPv4 complex route", String.valueOf(this.f9897e.getForceIPv4ComplexRoute()));
        }
    }

    /* JADX INFO: renamed from: T0.g$t0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public t0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m11303c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            boolean zM11304c1 = ProtectionManager.this.m11304c1(configuration2);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11304c1) {
                protectionManager.m11303c(StateInfo.b.ProxyServerNotStarted);
            }
            return Boolean.valueOf(zM11304c1);
        }
    }

    /* JADX INFO: renamed from: T0.g$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11852u extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C11852u f9899e = new C11852u();

        public C11852u() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("HTTPS filtering", "");
        }
    }

    /* JADX INFO: renamed from: T0.g$u0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public u0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11391a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 != null) {
                ProtectionManager.this.m11327p0(configuration2);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11391a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11853v extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f9901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11853v(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9901e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("IPv6 TUN interface address", this.f9901e.getIpv6Address());
        }
    }

    /* JADX INFO: renamed from: T0.g$v0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: T0.g$v0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9903a;

            static {
                int[] iArr = new int[RoutingMode.values().length];
                try {
                    iArr[RoutingMode.LocalVpn.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RoutingMode.ManualProxy.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RoutingMode.AutoProxy.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f9903a = iArr;
            }
        }

        public v0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m11303c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            ProtectionManager.this.m11288O0(configuration2);
            RoutingMode routingMode = configuration2.getParamsFromProtectionSettings().getRoutingMode();
            boolean zM11305d = true;
            boolean z9 = !Intrinsics3.m34262b(Scp343.f5406a.m6357f(), RootState.a.f5401a);
            boolean z10 = routingMode == RoutingMode.AutoProxy && !z9;
            if ((routingMode == RoutingMode.ManualProxy && !z9 && AndroidVersion.f36465a.m33748e()) || z10) {
                ProtectionManager.this.m11303c(StateInfo.b.InappropriateRoutingMode);
                return Boolean.FALSE;
            }
            int i10 = a.f9903a[configuration2.getParamsFromProtectionSettings().getRoutingMode().ordinal()];
            if (i10 == 1) {
                ProtectionManager protectionManager = ProtectionManager.this;
                zM11305d = protectionManager.m11305d(ProtectionManager.m11234M0(protectionManager, configuration2, null, 2, null));
            } else if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ProtectionManager protectionManager2 = ProtectionManager.this;
                zM11305d = protectionManager2.m11305d(protectionManager2.m11291R0(configuration2));
            }
            return Boolean.valueOf(zM11305d);
        }
    }

    /* JADX INFO: renamed from: T0.g$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11854w extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C11854w f9904e = new C11854w();

        public C11854w() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("DNS filtering", "");
        }
    }

    /* JADX INFO: renamed from: T0.g$w0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public w0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11393a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            if (ProtectionManager.this.m11331t0()) {
                ProtectionManager.this.m11278D0();
            }
            ProtectionManager.this.m11298Z0(new StateInfo(StateInfo.d.Started).m11406j(ProtectionManager.this.m11332u0().getFunctionalityState()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11393a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11855x extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9906e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11855x(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9906e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("DNS module enabled", String.valueOf(this.f9906e != null));
        }
    }

    /* JADX INFO: renamed from: T0.g$x0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "", "a", "(Lo3/i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public x0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            boolean zM11334w0 = ProtectionManager.this.m11334w0();
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM11334w0) {
                ProtectionManager.f9730R.info("Pause timer expired but state is " + protectionManager.m11332u0() + ", skipping auto-resume");
            }
            return Boolean.valueOf(zM11334w0);
        }
    }

    /* JADX INFO: renamed from: T0.g$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11856y extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9908e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11856y(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9908e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Automatic DNS", String.valueOf(this.f9908e.getAutomaticDns()));
        }
    }

    /* JADX INFO: renamed from: T0.g$y0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lo3/i;", "it", "Le7/E;", "a", "(Lo3/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public y0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11395a(FlowOperationStatus it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionManager.f9730R.info("Pause timer expired, auto-resuming protection");
            ProtectionStarter.a.m11396a(ProtectionManager.this, null, 1, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m11395a(flowOperationStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: T0.g$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11857z extends Lambda implements InterfaceC10177a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f9910e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11857z(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f9910e = paramsForProtection;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Collections4.m28627p("Fallback disabled", String.valueOf(this.f9910e.getFallbackDisabled()));
        }
    }

    /* JADX INFO: renamed from: T0.g$z0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z0 extends Lambda implements InterfaceC10177a<Unit> {
        public z0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionManager.this.m11308e0();
        }
    }

    public ProtectionManager(Localization localization, Context context, Configurations configurations, ProcessInfoProvider processInfoProvider, FilteringManager filteringManager, HttpsFilteringManager httpsFilteringManager, DnsFilteringManager dnsFilteringManager, DevSettingsManager devSettingsManager, OutboundProxyManager outboundProxyManager, AppsProvider appsProvider, NotificationManager notificationManager, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, FirewallManager firewallManager, ExtensionsManager extensionsManager, SettingsManager settingsManager, ProtectionSettingsManager protectionSettingsManager, VpnSettingsManager vpnSettingsManager, PlusManager plusManager, AutomationManager automationManager, IntegrationManager integrationManager, RoutingManager routingManager, BatteryManager batteryManager, BrowsersManager browsersManager, Bus bus, PauseAutoResumeTrigger pauseAutoResumeTrigger, VpnSocketProtectorHolder vpnSocketProtectorHolder, InterfaceC9980a fsAdapter, JsonSerializer2 jsonSerializer, Threading threading, ConnectionIdFinderHolder connectionIdFinderHolder) {
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(processInfoProvider, "processInfoProvider");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(devSettingsManager, "devSettingsManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(routingManager, "routingManager");
        Intrinsics3.m34267g(batteryManager, "batteryManager");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(pauseAutoResumeTrigger, "pauseAutoResumeTrigger");
        Intrinsics3.m34267g(vpnSocketProtectorHolder, "vpnSocketProtectorHolder");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        Intrinsics3.m34267g(connectionIdFinderHolder, "connectionIdFinderHolder");
        this.context = context;
        this.configurations = configurations;
        this.processInfoProvider = processInfoProvider;
        this.filteringManager = filteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.devSettingsManager = devSettingsManager;
        this.outboundProxyManager = outboundProxyManager;
        this.appsProvider = appsProvider;
        this.notificationManager = notificationManager;
        this.filteringLogManager = filteringLogManager;
        this.statisticsManager = statisticsManager;
        this.firewallManager = firewallManager;
        this.extensionsManager = extensionsManager;
        this.settingsManager = settingsManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.plusManager = plusManager;
        this.automationManager = automationManager;
        this.integrationManager = integrationManager;
        this.routingManager = routingManager;
        this.batteryManager = batteryManager;
        this.browsersManager = browsersManager;
        this.bus = bus;
        this.pauseAutoResumeTrigger = pauseAutoResumeTrigger;
        this.vpnSocketProtectorHolder = vpnSocketProtectorHolder;
        this.jsonSerializer = jsonSerializer;
        this.threading = threading;
        this.connectionIdFinderHolder = connectionIdFinderHolder;
        this.flowKeeper = new FlowKeeper(threading);
        C11823f c11823f = new C11823f();
        this.protectionAutomatableModuleAssistant = c11823f;
        this.filteringConfigProvider = new FilteringConfigProvider(localization, fsAdapter);
        this.outboundProxyConfigProvider = new OutboundProxyConfigProvider(jsonSerializer);
        this.stateInfoSync = new Object();
        this.stateInfo = new StateInfo(StateInfo.d.Stopped);
        AsyncLoggerDecorator asyncLoggerDecorator = f9730R;
        asyncLoggerDecorator.info("Protection manager is initializing");
        bus.mo35002b(Reflection.m34216b(SupportClasses.class), false, false, true, new C11813a(this));
        bus.mo35002b(Reflection.m34216b(HttpsFilteringStateChangedEvent.class), false, false, true, new C11815b(this));
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new C11817c(this));
        bus.mo35002b(Reflection.m34216b(ConnectivityStateChanged.class), false, false, true, new C11819d(this));
        c11823f.m11370a();
        asyncLoggerDecorator.info("Protection manager is initialized");
        this.checkToRestartDelay = 2000L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ StateInfo.b m11234M0(ProtectionManager protectionManager, Configuration2 configuration2, C0280c c0280c, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c0280c = null;
        }
        return protectionManager.m11286L0(configuration2, c0280c);
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ void m11242T0(ProtectionManager protectionManager, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = false;
        }
        protectionManager.m11292S0(z9);
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ Configuration2 m11261m0(ProtectionManager protectionManager, ProtectionFunctionalityState protectionFunctionalityState, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z9 = false;
        }
        return protectionManager.m11322l0(protectionFunctionalityState, z9);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m11275A0(TablePrinterPackager tablePrinterPackager, HttpsFilteringManager.ParamsForProtection paramsForProtection) {
        tablePrinterPackager.m11788i(C11852u.f9899e);
        tablePrinterPackager.m11788i(new E(paramsForProtection));
        if (paramsForProtection == null) {
            return;
        }
        tablePrinterPackager.m11788i(new N(paramsForProtection));
        tablePrinterPackager.m11788i(new O(paramsForProtection));
        tablePrinterPackager.m11788i(new P(paramsForProtection));
        tablePrinterPackager.m11788i(new Q(paramsForProtection));
        tablePrinterPackager.m11788i(new R(paramsForProtection));
        tablePrinterPackager.m11788i(new S(paramsForProtection));
        tablePrinterPackager.m11788i(new T(paramsForProtection));
        tablePrinterPackager.m11788i(new C11837m(paramsForProtection));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m11276B0(TablePrinterPackager tablePrinterPackager, VpnSettingsManager.ParamsForProtection paramsForProtection) {
        if (paramsForProtection == null) {
            tablePrinterPackager.m11788i(C11839n.f9881e);
            return;
        }
        tablePrinterPackager.m11788i(C11841o.f9883e);
        tablePrinterPackager.m11788i(new C11843p(paramsForProtection));
        tablePrinterPackager.m11788i(new C11845q(paramsForProtection));
        tablePrinterPackager.m11788i(new C11847r(paramsForProtection));
        tablePrinterPackager.m11788i(new C11849s(paramsForProtection));
        tablePrinterPackager.m11788i(new C11851t(paramsForProtection));
        tablePrinterPackager.m11788i(new C11853v(paramsForProtection));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m11277C0(TablePrinterPackager tablePrinterPackager, DnsFilteringManager.ParamsForProtection paramsForProtection) {
        tablePrinterPackager.m11788i(C11854w.f9904e);
        tablePrinterPackager.m11788i(new C11855x(paramsForProtection));
        if (paramsForProtection == null) {
            return;
        }
        tablePrinterPackager.m11788i(new C11856y(paramsForProtection));
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "Upstreams", paramsForProtection.m40150D());
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "Bootstrap upstreams", paramsForProtection.m40159g());
        tablePrinterPackager.m11788i(new C11857z(paramsForProtection));
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "Fallback upstreams", paramsForProtection.m40171s());
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "Fallback domains", paramsForProtection.m40170r());
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "System upstreams with vpn interface", paramsForProtection.m40147A());
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "System upstreams without vpn interface", paramsForProtection.m40148B());
        tablePrinterPackager.m11788i(new A(paramsForProtection));
        tablePrinterPackager.m11788i(new B(paramsForProtection));
        List<FilterParams> listM40172t = paramsForProtection.m40172t();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM40172t, 10));
        Iterator<T> it = listM40172t.iterator();
        while (it.hasNext()) {
            arrayList.add(m11323l1((FilterParams) it.next()));
        }
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "Filter parameters", arrayList);
        tablePrinterPackager.m11788i(new C(paramsForProtection));
        tablePrinterPackager.m11788i(new D(paramsForProtection));
        tablePrinterPackager.m11788i(new F(paramsForProtection));
        tablePrinterPackager.m11788i(new G(paramsForProtection));
        tablePrinterPackager.m11788i(new H(paramsForProtection));
        tablePrinterPackager.m11788i(new I(paramsForProtection));
        tablePrinterPackager.m11788i(new J(paramsForProtection));
        tablePrinterPackager.m11788i(new K(paramsForProtection));
        tablePrinterPackager.m11788i(new L(paramsForProtection));
        tablePrinterPackager.m11788i(new M(paramsForProtection));
        TablePrinterPackagerExtensions.m28756a(tablePrinterPackager, "Outbound proxy upstreams", paramsForProtection.m40177y());
    }

    /* JADX INFO: renamed from: D0 */
    public final void m11278D0() {
        if (m11332u0().getAction() == StateInfo.a.NotifyAboutAppliedSettings) {
            NotificationManager.m3666P(this.notificationManager, C7996l.f29109Nf, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m11279E0(HttpsFilteringStateChangedEvent event) {
        m11294V0();
    }

    /* JADX INFO: renamed from: F0 */
    public final void m11280F0(ConnectivityStateChanged event) {
        f9730R.info("Request 'check settings after the connectivity changed' received");
        this.flowKeeper.m36281f("Check settings after the connectivity changed", p571o3.Function1.m36294a(new U()), p571o3.Function1.m36295b(new V(event)));
    }

    /* JADX INFO: renamed from: G0 */
    public final void m11281G0(StorageChanged event) {
        m11289P0(event);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m11282H0(SupportClasses event) {
        f9730R.info("Event 'VPN service status changed' received: " + event);
        if (C11825g.f9848a[event.getState().ordinal()] == 1) {
            this.flowKeeper.m36281f("React to 'VPN service stopped' action", p571o3.Function1.m36294a(new W()), p571o3.Function1.m36295b(new X(event, this)));
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m11283I0(StateInfo.c reason) {
        Intrinsics3.m34267g(reason, "reason");
        f9730R.info("Request 'pause' received");
        this.flowKeeper.m36279d("pause", p571o3.Function1.m36294a(new Y()), p571o3.Function1.m36295b(new Z()), p571o3.Function1.m36295b(new C11814a0(reason)));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m11284J0(StateInfo.b cause) {
        f9730R.info("Request 'pause with auto recovering or stop' received");
        this.flowKeeper.m36281f("Pause with auto recovering or stop", p571o3.Function1.m36294a(new C11816b0(cause)), p571o3.Function1.m36294a(new C11818c0()), p571o3.Function1.m36295b(new C11820d0()), p571o3.Function1.m36295b(new C11822e0(cause)));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m11285K0() {
        PauseDuration pauseDurationMo14259T2 = this.settingsManager.mo14259T2();
        f9730R.info("Request 'pause for duration' received, duration: " + pauseDurationMo14259T2);
        this.flowKeeper.m36279d("pause for duration", p571o3.Function1.m36294a(new C11824f0()), p571o3.Function1.m36295b(new C11826g0()), p571o3.Function1.m36295b(new C11828h0(pauseDurationMo14259T2)));
    }

    /* JADX INFO: renamed from: L0 */
    public final StateInfo.b m11286L0(Configuration2 configuration, C0280c<Context> startContextHolder) {
        AsyncLoggerDecorator asyncLoggerDecorator = f9730R;
        asyncLoggerDecorator.info("Request 'prepare and start the VPN service' received");
        VpnSettingsManager.ParamsForProtection paramsForProtectionM11189s = configuration.getParamsFromVpnSettings();
        if (paramsForProtectionM11189s == null) {
            return StateInfo.b.VpnConfigurationIsNull;
        }
        VpnPrepareState vpnPrepareStateM11287N0 = m11287N0(startContextHolder);
        this.bus.mo35001a(Reflection.m34216b(VpnPrepareState.class), vpnPrepareStateM11287N0);
        if (vpnPrepareStateM11287N0 != VpnPrepareState.Success) {
            return StateInfo.b.INSTANCE.m11407a(vpnPrepareStateM11287N0);
        }
        if (m11306d0() == SupportClasses.b.Started && !m11311f1()) {
            return StateInfo.b.VpnServiceNotStopped;
        }
        Object objM11302b1 = m11302b1();
        if (objM11302b1 == null) {
            return StateInfo.b.VpnServiceNotCreated;
        }
        if (!(objM11302b1 instanceof SupportClasses)) {
            if (!(objM11302b1 instanceof SupportClasses4) || m11296X0(configuration, paramsForProtectionM11189s)) {
                return StateInfo.b.NoCause;
            }
            asyncLoggerDecorator.error("Configuration sent to the VPN service but it hasn't been started");
            return StateInfo.b.VpnServiceNotStarted;
        }
        int i10 = C11825g.f9848a[((SupportClasses) objM11302b1).getState().ordinal()];
        if (i10 == 1) {
            return StateInfo.b.VpnServiceStoppedDuringStart;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        StateInfo.b bVar = StateInfo.b.VpnServiceNotStopped;
        asyncLoggerDecorator.error("The VPN service should have stopped on the previous step");
        return bVar;
    }

    /* JADX INFO: renamed from: N0 */
    public final VpnPrepareState m11287N0(C0280c<Context> startContextHolder) {
        Context contextM1369a;
        AsyncLoggerDecorator asyncLoggerDecorator = f9730R;
        asyncLoggerDecorator.info("Request 'prepare VPN' received");
        if (LocalVpnService.INSTANCE.m17072o(this.context)) {
            VpnPrepareState vpnPrepareState = VpnPrepareState.Success;
            asyncLoggerDecorator.info("Local VPN is already prepared");
            return vpnPrepareState;
        }
        try {
            VpnPrepareActivity.Companion c6804a = VpnPrepareActivity.INSTANCE;
            if (startContextHolder == null || (contextM1369a = startContextHolder.m1369a()) == null) {
                contextM1369a = this.context;
            }
            c6804a.m23809a(contextM1369a, this.bus);
            return VpnPrepareState.Success;
        } catch (VpnNotPreparedException e10) {
            f9730R.warn("VPN is not prepared", e10);
            return VpnPrepareState.INSTANCE.m11410a(e10.getErrorType());
        } catch (Exception e11) {
            f9730R.error("Error occurred while VPN preparing", e11);
            return VpnPrepareState.Fail;
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final void m11288O0(Configuration2 configuration2) {
        TablePrinterPackager2.m11789a(Collections4.m28627p("Name", "Value"), new C11830i0(f9730R), new C11832j0(configuration2));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m11289P0(StorageChanged event) {
        StringBuilder sb;
        AsyncLoggerDecorator asyncLoggerDecorator = f9730R;
        asyncLoggerDecorator.info("Event 'storage state changed' received, key: " + event.getStorageKey().getValue());
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 == null) {
            asyncLoggerDecorator.info("Unknown storage key: " + event.getStorageKey().getValue());
            return;
        }
        if (m11312g0(StateInfo.d.Stopped, StateInfo.d.Paused)) {
            asyncLoggerDecorator.info("Don't need to process the 'storage state changed' event, the Protection manager state is 'Stopped', restart is not needed");
            return;
        }
        switch (C11825g.f9851d[storageKey2.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
                sb = new StringBuilder();
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 68:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
            case 89:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case SyslogConstants.LOG_NTP /* 96 */:
                sb = new StringBuilder();
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case TypedValues.TYPE_TARGET /* 101 */:
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
            case 103:
            case 104:
            case 105:
            case 106:
            case 107:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                asyncLoggerDecorator.info("Do nothing, the '" + storageKey2 + "' key influences the Protection manager instantly, without the restart");
                return;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
            case 110:
            case 111:
            case SyslogConstants.LOG_ALERT /* 112 */:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case SyslogConstants.LOG_CLOCK /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
            case 145:
            case 146:
            case 147:
            case 148:
            case 149:
            case 150:
            case 151:
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
            case 161:
            case 162:
            case 163:
            case 164:
            case 165:
            case 166:
            case 167:
            case SyslogConstants.LOG_LOCAL5 /* 168 */:
            case 169:
            case 170:
            case 171:
            case 172:
            case 173:
            case 174:
            case 175:
            case SyslogConstants.LOG_LOCAL6 /* 176 */:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case SyslogConstants.LOG_LOCAL7 /* 184 */:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 208:
            case 209:
            case 210:
            case 211:
            case 212:
            case 213:
            case 214:
            case 215:
            case 216:
            case 217:
            case 218:
            case 219:
            case 220:
            case 221:
            case 222:
            case 223:
            case 224:
            case 225:
            case 226:
                m11294V0();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
        sb.append("Do nothing, the '");
        sb.append(storageKey2);
        sb.append("' key doesn't influence the Protection manager");
        asyncLoggerDecorator.info(sb.toString());
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m11290Q0() {
        f9730R.info("Request 'recovery VPN after revocation or reschedule recovery' received");
        this.flowKeeper.m36281f("Recovery VPN after revocation or reschedule recovery", p571o3.Function1.m36295b(new C11834k0()), p571o3.Function1.m36294a(new C11836l0()), p571o3.Function1.m36294a(new C11838m0()), p571o3.Function1.m36295b(new C11840n0()));
    }

    /* JADX INFO: renamed from: R0 */
    public final StateInfo.b m11291R0(Configuration2 configuration) {
        f9730R.info("Request 'reset and configure system routes' received");
        return this.routingManager.m29768p(configuration.getParamsFromRouting().getStrategy(), configuration.getExcludedApps(), configuration.m11180j(), configuration.getParamsFromProtectionSettings().m13733a(), configuration.getParamsFromProtectionSettings().m13734b(), configuration.getBypassQuicPackageExclusions()) ? StateInfo.b.NoCause : StateInfo.b.SystemRoutesNotConfigured;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m11292S0(boolean notifySettingsApplied) {
        f9730R.info("Request 'restart' received");
        StateInfo.a aVar = notifySettingsApplied ? StateInfo.a.NotifyAboutAppliedSettings : StateInfo.a.None;
        Ref4 ref4 = new Ref4();
        this.flowKeeper.m36279d("restart", p571o3.Function1.m36294a(new C11842o0()), p571o3.Function1.m36295b(new C11844p0()), p571o3.Function1.m36295b(new C11846q0(aVar, ref4)), p571o3.Function1.m36295b(new C11848r0(ref4)), p571o3.Function1.m36294a(new C11850s0()), p571o3.Function1.m36294a(new t0()), p571o3.Function1.m36295b(new u0()), p571o3.Function1.m36294a(new v0()), p571o3.Function1.m36295b(new w0()));
    }

    /* JADX INFO: renamed from: U0 */
    public final void m11293U0() {
        f9730R.info("Request 'resume from timed pause if actual' received");
        this.flowKeeper.m36281f("pause auto-resume", p571o3.Function1.m36294a(new x0()), p571o3.Function1.m36295b(new y0()));
    }

    /* JADX INFO: renamed from: V0 */
    public final void m11294V0() {
        ScheduledWork scheduledWork = this.checkToRestartTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.checkToRestartTaskId = this.threading.getBackground().mo34930a(this.checkToRestartDelay, new z0());
    }

    /* JADX INFO: renamed from: W0 */
    public final void m11295W0(long delay) {
        if (this.checkVpnStateTaskId != null) {
            f9730R.debug("Task to check VPN and start has been scheduled previously, let's do nothing");
            return;
        }
        f9730R.info("Scheduling VPN recovery from revocation with delay " + delay);
        this.checkVpnStateTaskId = this.threading.getBackground().mo34930a(delay, new A0());
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m11296X0(Configuration2 configuration, VpnSettingsManager.ParamsForProtection vpnServiceSettings) {
        ProxyServerWrapper proxyServerWrapper = this.proxyServerWrapper;
        if (proxyServerWrapper == null) {
            f9730R.error("Current proxy server is unavailable");
            return false;
        }
        SupportClasses supportClasses = (SupportClasses) ChannelExtensions.m35016a(this.bus, this.threading.getBackground(), 60000L, new KClass[]{Reflection.m34216b(SupportClasses.class)}, (496 & 16) != 0 ? null : "Start sending the local VPN service configuration", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new B0(configuration, proxyServerWrapper, vpnServiceSettings));
        return (supportClasses != null ? supportClasses.getState() : null) == SupportClasses.b.Started;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m11297Y0(StateInfo stateInfo) {
        int i10 = C11825g.f9852e[stateInfo.getState().ordinal()];
        boolean z9 = true;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            ProtectionSettingsManager protectionSettingsManager = this.protectionSettingsManager;
            if (stateInfo.getState() != StateInfo.d.Started) {
                boolean zM11334w0 = m11334w0();
                f9730R.info("Saved the 'last time protection enabled' state: " + zM11334w0);
                if (!zM11334w0) {
                    z9 = false;
                }
            }
            protectionSettingsManager.mo13682I6(z9);
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m11298Z0(StateInfo stateInfo) {
        synchronized (this.stateInfoSync) {
            f9730R.info("State changed, old: " + this.stateInfo + ", new: " + stateInfo);
            this.stateInfo = stateInfo;
            m11297Y0(stateInfo);
            this.bus.mo35001a(Reflection.m34216b(StateInfo.class), stateInfo);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p191T0.ProtectionStarter
    /* JADX INFO: renamed from: a */
    public void mo11299a(C0280c<Context> startContextHolder) {
        f9730R.info("Request 'start' received");
        Ref4 ref4 = new Ref4();
        this.flowKeeper.m36281f("start", p571o3.Function1.m36294a(new C0()), p571o3.Function1.m36295b(new D0()), p571o3.Function1.m36295b(new E0(ref4)), p571o3.Function1.m36295b(new F0(ref4)), p571o3.Function1.m36294a(new G0()), p571o3.Function1.m36294a(new H0()), p571o3.Function1.m36295b(new I0()), p571o3.Function1.m36294a(new J0(startContextHolder)), p571o3.Function1.m36295b(new K0()));
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m11300a1(Configuration2 configuration, DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering) {
        f9730R.info("Request 'start DNS proxy' received");
        DnsProxyWrapper dnsProxyWrapper = new DnsProxyWrapper(this.context, paramsFromDnsFiltering, configuration.getOutboundProxyConfiguration(), configuration.getActiveIPv6InterfaceExists(), this.filteringLogManager, this.statisticsManager, configuration.getParamsFromProtectionSettings().getRoutingMode());
        this.dnsProxyWrapper = dnsProxyWrapper;
        return dnsProxyWrapper.m12102N();
    }

    @Override // p517w3.DnsProtectionStateProvider
    /* JADX INFO: renamed from: b */
    public boolean mo11301b() {
        return this.dnsProxyWrapper != null;
    }

    /* JADX INFO: renamed from: b1 */
    public final Object m11302b1() {
        return ChannelExtensions.m35016a(this.bus, this.threading.getBackground(), 60000L, new KClass[]{Reflection.m34216b(SupportClasses.class), Reflection.m34216b(SupportClasses4.class)}, (496 & 16) != 0 ? null : "Start launching the local VPN service", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new L0());
    }

    /* JADX INFO: renamed from: c */
    public final void m11303c(StateInfo.b cause) {
        f9730R.info("Request 'abort' received, the cause: " + cause + ", current state info: " + m11332u0());
        m11309e1();
        this.statisticsManager.m16138S();
        m11298Z0(new StateInfo(StateInfo.d.Stopped).m11404h(cause));
        this.integrationManager.mo35325u8();
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m11304c1(Configuration2 configuration) {
        f9730R.info("Request 'start a proxy server' received");
        Context context = this.context;
        RoutingMode routingMode = configuration.getParamsFromProtectionSettings().getRoutingMode();
        IPv6RoutingStrategy strategy = configuration.getParamsFromRouting().getStrategy();
        ConnectionsManager connectionsManagerM11173c = configuration.getConnectionsManager();
        ProcessInfoProvider processInfoProvider = this.processInfoProvider;
        BrowsersManager browsersManager = this.browsersManager;
        ProxyServerConfig proxyServerConfigM11326o0 = m11326o0(configuration);
        HttpsFilteringManager.ParamsForProtection paramsForProtectionM11185o = configuration.getParamsFromHttpsFiltering();
        ProxyServerWrapper proxyServerWrapper = new ProxyServerWrapper(context, routingMode, strategy, connectionsManagerM11173c, processInfoProvider, browsersManager, proxyServerConfigM11326o0, paramsForProtectionM11185o != null ? paramsForProtectionM11185o.getHttpsFilteringState() : null, configuration.getPermissionsChecker(), this.filteringLogManager, this.statisticsManager, this.firewallManager, this.routingManager, this.batteryManager, this, this.vpnSocketProtectorHolder, this.connectionIdFinderHolder, this.threading);
        this.proxyServerWrapper = proxyServerWrapper;
        InetSocketAddress inetSocketAddressM11328q0 = m11328q0(configuration.getParamsFromProtectionSettings().getRoutingMode(), configuration.getParamsFromProtectionSettings().getProxyPort());
        if (inetSocketAddressM11328q0 == null) {
            return false;
        }
        return proxyServerWrapper.m12819N(inetSocketAddressM11328q0);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11305d(StateInfo.b bVar) {
        if (bVar == StateInfo.b.NoCause) {
            return true;
        }
        m11303c(bVar);
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public final SupportClasses.b m11306d0() {
        SupportClasses supportClasses = (SupportClasses) ChannelExtensions.m35016a(this.bus, this.threading.getBackground(), 50L, new KClass[]{Reflection.m34216b(SupportClasses.class)}, (496 & 16) != 0 ? null : "Start asking the local VPN service is working or not", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C11827h());
        if (supportClasses != null) {
            return supportClasses.getState();
        }
        return null;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m11307d1() {
        f9730R.info("Request 'stop' received");
        this.flowKeeper.m36279d("stop", p571o3.Function1.m36294a(new M0()), p571o3.Function1.m36295b(new N0()), p571o3.Function1.m36295b(new O0()));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m11308e0() {
        f9730R.info("Request 'check the current configuration to restart' received");
        this.flowKeeper.m36281f("Check the current configuration to restart", p571o3.Function1.m36294a(new C11829i()), p571o3.Function1.m36294a(new C11831j()), p571o3.Function1.m36295b(new C11833k()));
    }

    /* JADX INFO: renamed from: e1 */
    public final void m11309e1() {
        ProtectionSettingsManager.ParamsForProtection paramsForProtectionM11187q;
        DnsProxyWrapper dnsProxyWrapper = this.dnsProxyWrapper;
        if (dnsProxyWrapper != null) {
            CloseableExtensions.m39813a(dnsProxyWrapper);
        }
        this.dnsProxyWrapper = null;
        ProxyServerWrapper proxyServerWrapper = this.proxyServerWrapper;
        if (proxyServerWrapper != null) {
            CloseableExtensions.m39813a(proxyServerWrapper);
        }
        this.proxyServerWrapper = null;
        ProxyUtils.setFakeDnsForOutboundProxy(null);
        FakeDns fakeDns = this.fakeDns;
        if (fakeDns != null) {
            CloseableExtensions.m39813a(fakeDns);
        }
        this.fakeDns = null;
        Configuration2 configuration2 = this.configuration;
        RoutingMode routingMode = (configuration2 == null || (paramsForProtectionM11187q = configuration2.getParamsFromProtectionSettings()) == null) ? null : paramsForProtectionM11187q.getRoutingMode();
        int i10 = routingMode == null ? -1 : C11825g.f9849b[routingMode.ordinal()];
        if (i10 == 1) {
            m11311f1();
        } else if (i10 == 2) {
            this.routingManager.m29769q();
        }
        this.configuration = null;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m11310f0() {
        AsyncLoggerDecorator asyncLoggerDecorator = f9730R;
        asyncLoggerDecorator.info("Request 'check the restart is needed' received");
        Configuration2 configuration2 = this.configuration;
        if (configuration2 == null) {
            asyncLoggerDecorator.info("The current configuration is null, let's restart the protection");
            return true;
        }
        asyncLoggerDecorator.info("Let's create a new configuration to compare with the existing one");
        Configuration2 configuration2M11261m0 = m11261m0(this, configuration2.getFunctionalityState(), false, 2, null);
        m11327p0(configuration2M11261m0);
        asyncLoggerDecorator.info("The new configuration is created, let's compare with the existing one");
        boolean zM34262b = true ^ Intrinsics3.m34262b(configuration2, configuration2M11261m0);
        if (zM34262b) {
            List listM28614c = CollectionsJVM.m28614c();
            if (configuration2.getActiveIPv6InterfaceExists() != configuration2M11261m0.getActiveIPv6InterfaceExists()) {
                listM28614c.add("activeIPv6InterfaceExists");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromDnsFiltering(), configuration2M11261m0.getParamsFromDnsFiltering())) {
                listM28614c.add("paramsFromDnsFiltering");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromFiltering(), configuration2M11261m0.getParamsFromFiltering())) {
                listM28614c.add("paramsFromFiltering");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromProtectionSettings(), configuration2M11261m0.getParamsFromProtectionSettings())) {
                listM28614c.add("paramsFromProtectionSettings");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromVpnSettings(), configuration2M11261m0.getParamsFromVpnSettings())) {
                listM28614c.add("paramsFromVpnSettings");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromExtensions(), configuration2M11261m0.getParamsFromExtensions())) {
                listM28614c.add("paramsFromExtensions");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromOutboundProxy(), configuration2M11261m0.getParamsFromOutboundProxy())) {
                listM28614c.add("paramsFromOutboundProxy");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromHttpsFiltering(), configuration2M11261m0.getParamsFromHttpsFiltering())) {
                listM28614c.add("paramsFromHttpsFiltering");
            }
            if (!Intrinsics3.m34262b(configuration2.getParamsFromRouting(), configuration2M11261m0.getParamsFromRouting())) {
                listM28614c.add("paramsFromRouting");
            }
            if (!Intrinsics3.m34262b(configuration2.getFunctionalityState(), configuration2M11261m0.getFunctionalityState())) {
                listM28614c.add("functionalityState");
            }
            if (configuration2.getFullFunctionalityAvailable() != configuration2M11261m0.getFullFunctionalityAvailable()) {
                listM28614c.add("fullFunctionalityAvailable");
            }
            if (!Intrinsics3.m34262b(configuration2.getPermissionsChecker(), configuration2M11261m0.getPermissionsChecker())) {
                listM28614c.add("permissionsChecker");
            }
            if (!Intrinsics3.m34262b(configuration2.getExcludedApps(), configuration2M11261m0.getExcludedApps())) {
                listM28614c.add("excludedApps");
            }
            if (!Intrinsics3.m34262b(configuration2.getBypassQuicPackageExclusions(), configuration2M11261m0.getBypassQuicPackageExclusions())) {
                listM28614c.add("bypassQuicPackageExclusions");
            }
            if (!Intrinsics3.m34262b(configuration2.m11180j(), configuration2M11261m0.m11180j())) {
                listM28614c.add("networkRules");
            }
            asyncLoggerDecorator.info("The fields differ in the configurations: " + _Collections.m28223u0(CollectionsJVM.m28612a(listM28614c), ", ", null, null, 0, null, null, 62, null));
        }
        return zM34262b;
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m11311f1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SupportClasses supportClasses = (SupportClasses) ChannelExtensions.m35016a(this.bus, this.threading.getBackground(), 60000L, new KClass[]{Reflection.m34216b(SupportClasses.class)}, (496 & 16) != 0 ? null : "Start terminating the local VPN service " + jCurrentTimeMillis, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new P0());
        f9730R.info("stopLocalVpnServiceSync koko 12");
        return (supportClasses != null ? supportClasses.getState() : null) == SupportClasses.b.Stopped;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m11312g0(StateInfo.d... states) {
        return _Arrays.m28458D(states, m11332u0().getState());
    }

    /* JADX INFO: renamed from: g1 */
    public final void m11313g1() throws InterruptedException {
        AsyncLoggerDecorator asyncLoggerDecorator = f9730R;
        asyncLoggerDecorator.info("Request 'stop synchronously' received, current state info: " + m11332u0());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.flowKeeper.m36279d("stop", p571o3.Function1.m36294a(new Q0(countDownLatch)), p571o3.Function1.m36295b(new R0()), p571o3.Function1.m36295b(new S0(countDownLatch)));
        countDownLatch.await(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
        asyncLoggerDecorator.info("Request 'stop synchronously' is finished to process, the protection has been stopped: " + (countDownLatch.getCount() == 0));
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m11314h0(StateInfo.d... states) {
        return !_Arrays.m28458D(states, m11332u0().getState());
    }

    /* JADX INFO: renamed from: h1 */
    public final String m11315h1(List<String> list) {
        return _Collections.m28223u0(StringListExtensions.m39844b(list), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: i0 */
    public final ExcludedApps m11316i0(List<String> installedPackageNames) {
        List<String> listM39809c = CharSequenceExtensions3.m39809c(this.protectionSettingsManager.mo13699X());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM39809c) {
            if (installedPackageNames.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new ExcludedApps(arrayList, this.context);
    }

    /* JADX INFO: renamed from: i1 */
    public final ProxyServerConfig.HttpsFiltering.Mode m11317i1(HttpsFilteringMode httpsFilteringMode) {
        int i10 = C11825g.f9850c[httpsFilteringMode.ordinal()];
        if (i10 == 1) {
            return ProxyServerConfig.HttpsFiltering.Mode.WHITELIST;
        }
        if (i10 == 2) {
            return ProxyServerConfig.HttpsFiltering.Mode.BLACKLIST;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j0 */
    public final ExcludedApps m11318j0(Map<Integer, FilteringPermissionsBundle> filteringPermissions, boolean collectiveWorkInIntegration) {
        List<String> listM39809c = CharSequenceExtensions3.m39809c(this.protectionSettingsManager.mo13684L1());
        listM39809c.add(this.configurations.getAppPackageName());
        if (collectiveWorkInIntegration) {
            listM39809c.add("com.adguard.vpn");
        }
        Collection<FilteringPermissionsBundle> collectionValues = filteringPermissions.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics3.m34262b(((FilteringPermissionsBundle) obj).getFilterTraffic(), Boolean.FALSE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList2, ((FilteringPermissionsBundle) it.next()).m40673d());
        }
        listM39809c.addAll(arrayList2);
        if (AndroidVersion.f36465a.m33749f()) {
            listM39809c.remove("com.android.providers.downloads");
            listM39809c.remove("com.android.providers.downloads.ui");
            listM39809c.remove("com.coloros.providers.downloads.ui");
        }
        return new ExcludedApps(listM39809c, this.context);
    }

    /* JADX INFO: renamed from: j1 */
    public final List<String> m11319j1(ExcludedApps excludedApps) {
        Map<String, Integer> mapM11477a = excludedApps.m11477a();
        ArrayList arrayList = new ArrayList(mapM11477a.size());
        for (Map.Entry<String, Integer> entry : mapM11477a.entrySet()) {
            String key = entry.getKey();
            arrayList.add("name=[" + ((Object) key) + "], uid=[" + entry.getValue() + "]");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k0 */
    public final List<NetworkRule> m11320k0(RoutingMode routingMode) {
        Integer numM12817D;
        ArrayList arrayList = new ArrayList();
        FakeDns fakeDns = this.fakeDns;
        if (fakeDns != null) {
            int iIntValue = Integer.valueOf(fakeDns.getListenPort()).intValue();
            PortRange portRange = new PortRange(53, 53);
            NetworkRule.a aVar = NetworkRule.a.Redirect;
            arrayList.add(new NetworkRule(aVar, Protocol.TCP, null, portRange, "127.0.0.1", iIntValue));
            arrayList.add(new NetworkRule(aVar, Protocol.UDP, null, portRange, "127.0.0.1", iIntValue));
        }
        ProxyServerWrapper proxyServerWrapper = this.proxyServerWrapper;
        if (proxyServerWrapper != null && (numM12817D = proxyServerWrapper.m12817D()) != null) {
            int iIntValue2 = numM12817D.intValue();
            for (PortRange portRange2 : this.protectionSettingsManager.mo13728x()) {
                NetworkRule.a aVar2 = NetworkRule.a.Redirect;
                MutableCollections.m28640C(arrayList, Collections4.m28629r(new NetworkRule(aVar2, Protocol.TCP, null, portRange2, "127.0.0.1", iIntValue2), routingMode == RoutingMode.LocalVpn ? new NetworkRule(aVar2, Protocol.IQUIC, null, portRange2, "127.0.0.1", iIntValue2) : null));
            }
        }
        DnsProxyWrapper dnsProxyWrapper = this.dnsProxyWrapper;
        if (dnsProxyWrapper != null) {
            int iIntValue3 = Integer.valueOf(dnsProxyWrapper.getListenPort()).intValue();
            PortRange portRange3 = new PortRange(53, 53);
            NetworkRule.a aVar3 = NetworkRule.a.Redirect;
            arrayList.add(new NetworkRule(aVar3, Protocol.TCP, null, portRange3, "127.0.0.1", iIntValue3));
            arrayList.add(new NetworkRule(aVar3, Protocol.UDP, null, portRange3, "127.0.0.1", iIntValue3));
        }
        return _Collections.m28199c0(arrayList);
    }

    /* JADX INFO: renamed from: k1 */
    public final String m11321k1(HttpsFilteringState httpsFilteringState) {
        Date intermediateValidationDate;
        Date personalValidationDate;
        if (httpsFilteringState == null) {
            return "null";
        }
        boolean httpsFilteringEnabled = httpsFilteringState.getHttpsFilteringEnabled();
        CertificateInfo certificateInfo = httpsFilteringState.getCertificateInfo();
        Long lValueOf = null;
        CertificateState state = certificateInfo != null ? certificateInfo.getState() : null;
        CertificateInfo certificateInfo2 = httpsFilteringState.getCertificateInfo();
        String personalName = certificateInfo2 != null ? certificateInfo2.getPersonalName() : null;
        CertificateInfo certificateInfo3 = httpsFilteringState.getCertificateInfo();
        Long lValueOf2 = (certificateInfo3 == null || (personalValidationDate = certificateInfo3.getPersonalValidationDate()) == null) ? null : Long.valueOf(personalValidationDate.getTime());
        CertificateInfo certificateInfo4 = httpsFilteringState.getCertificateInfo();
        String intermediateName = certificateInfo4 != null ? certificateInfo4.getIntermediateName() : null;
        CertificateInfo certificateInfo5 = httpsFilteringState.getCertificateInfo();
        if (certificateInfo5 != null && (intermediateValidationDate = certificateInfo5.getIntermediateValidationDate()) != null) {
            lValueOf = Long.valueOf(intermediateValidationDate.getTime());
        }
        return "enabled=[" + httpsFilteringEnabled + "], state=[" + state + "], personal name=[" + personalName + "], personal validation date=[" + lValueOf2 + "], intermediate name =[" + intermediateName + "], intermediate validation date=[" + lValueOf + "]";
    }

    /* JADX INFO: renamed from: l0 */
    public final Configuration2 m11322l0(ProtectionFunctionalityState functionalityState, boolean populateRules) {
        HttpsFilteringState httpsFilteringState;
        f9730R.info("Request 'create a configuration partially' received");
        boolean zM3765C = C0661e.f2609n.m3765C(this.context);
        boolean z9 = false;
        Boolean boolValueOf = null;
        List listM29432a = ManagedAppsProvider.a.m29432a(this.appsProvider, false, 1, null);
        Map<Integer, FilteringPermissionsBundle> mapMo16469C1 = this.filteringManager.mo16469C1();
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        OutboundProxyManager.ParamsForProtection paramsForProtectionMo4574b = this.outboundProxyManager.mo4574b(functionalityState != null && functionalityState.getIntegrationEnabled());
        OutboundProxy outboundProxyM11731c = (functionalityState != null && functionalityState.getIntegrationEnabled() && functionalityState.getWorkState() == WorkState.CollectiveWork) ? this.outboundProxyConfigProvider.m11731c(functionalityState.getProxyPort(), functionalityState.getProxyUsername(), functionalityState.getProxyPassword()) : m11324m1(paramsForProtectionMo4574b.getOutboundProxyParams());
        ProtectionSettingsManager.ParamsForProtection paramsForProtectionMo13692R2 = this.protectionSettingsManager.mo13692R2();
        HttpsFilteringManager.ParamsForProtection paramsForProtectionMo6562R2 = this.httpsFilteringManager.mo6562R2();
        boolean httpsFilteringEnabled = (paramsForProtectionMo6562R2 == null || (httpsFilteringState = paramsForProtectionMo6562R2.getHttpsFilteringState()) == null) ? false : httpsFilteringState.getHttpsFilteringEnabled();
        boolean http3FilteringEnabled = paramsForProtectionMo6562R2 != null ? paramsForProtectionMo6562R2.getHttp3FilteringEnabled() : false;
        int i10 = C11825g.f9849b[paramsForProtectionMo13692R2.getRoutingMode().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                Scp343 scp343 = Scp343.f5406a;
                boolValueOf = Boolean.valueOf(!Intrinsics3.m34262b(scp343.m6357f(), RootState.a.f5401a) && scp343.m6358g());
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (AndroidVersion.f36465a.m33748e()) {
                    Scp343 scp344 = Scp343.f5406a;
                    boolValueOf = Boolean.valueOf(!Intrinsics3.m34262b(scp344.m6357f(), RootState.a.f5401a) && scp344.m6358g());
                }
            }
        }
        FilteringManager.ParamsForProtection paramsForProtectionMo16517a9 = populateRules ? this.filteringManager.mo16517a9(zM7806a) : this.filteringManager.mo16518b(zM7806a);
        DnsFilteringManager.ParamsForProtection paramsForProtectionMo40114mb = this.dnsFilteringManager.mo40114mb(paramsForProtectionMo13692R2.getIpv6FilteringEnabled(), httpsFilteringEnabled, http3FilteringEnabled);
        VpnSettingsManager.ParamsForProtection paramsForProtectionMo34313d9 = this.vpnSettingsManager.mo34313d9(paramsForProtectionMo13692R2.getRoutingMode());
        ExtensionsManager.ParamsForProtection paramsForProtectionMo1040b = this.extensionsManager.mo1040b(zM7806a);
        RoutingManager.ParamsForProtection paramsForProtectionM29759g = this.routingManager.m29759g(zM3765C, paramsForProtectionMo13692R2.getIpv6FilteringEnabled(), paramsForProtectionMo13692R2.getRoutingMode());
        PermissionsChecker permissionsChecker = new PermissionsChecker(listM29432a, mapMo16469C1, paramsForProtectionMo4574b.m4587b(), this.browsersManager, zM7806a, this.httpsFilteringManager.mo6581m4());
        if (functionalityState != null && functionalityState.getIntegrationEnabled()) {
            z9 = true;
        }
        ExcludedApps excludedAppsM11318j0 = m11318j0(mapMo16469C1, z9);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM29432a, 10));
        Iterator it = listM29432a.iterator();
        while (it.hasNext()) {
            arrayList.add(((AppsProvider.d) it.next()).getPackageName());
        }
        return new Configuration2(zM3765C, paramsForProtectionMo40114mb, paramsForProtectionMo16517a9, paramsForProtectionMo13692R2, paramsForProtectionMo34313d9, paramsForProtectionMo1040b, paramsForProtectionMo4574b, paramsForProtectionMo6562R2, paramsForProtectionM29759g, functionalityState, zM7806a, permissionsChecker, excludedAppsM11318j0, m11316i0(arrayList), new ConnectionsManager(this.context, boolValueOf), outboundProxyM11731c);
    }

    /* JADX INFO: renamed from: l1 */
    public final String m11323l1(FilterParams filterParams) {
        StringBuilder sb;
        if (filterParams.isInMemory()) {
            int length = filterParams.getData().length();
            sb = new StringBuilder();
            sb.append("length=[");
            sb.append(length);
        } else {
            String data = filterParams.getData();
            sb = new StringBuilder();
            sb.append("path=[");
            sb.append(data);
        }
        sb.append("]");
        String string = sb.toString();
        return "id=[" + filterParams.getId() + "], " + string + ", isInMemory=[" + filterParams.isInMemory() + "], hash=[" + filterParams.hashCode() + "]";
    }

    /* JADX INFO: renamed from: m1 */
    public final OutboundProxy m11324m1(OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams) {
        if ((outboundProxyParams != null ? outboundProxyParams.getSelectedOutboundProxy() : null) == null) {
            return null;
        }
        if (outboundProxyParams.getSelectedOutboundProxy().getOrbotIntegration()) {
            this.outboundProxyManager.mo4573Va();
        }
        return outboundProxyParams.getSelectedOutboundProxy();
    }

    /* JADX INFO: renamed from: n0 */
    public final ProxyServerConfig.HttpsFiltering m11325n0(Configuration2 configuration) {
        CertKeyPair intermediateCertKeyPair;
        CertKeyPair certKeyPair;
        HttpsFilteringManager.ParamsForProtection paramsForProtectionM11185o = configuration.getParamsFromHttpsFiltering();
        if (paramsForProtectionM11185o == null || !paramsForProtectionM11185o.getHttpsFilteringState().m6684e()) {
            return null;
        }
        ProxyServerConfig.HttpsFiltering httpsFiltering = new ProxyServerConfig.HttpsFiltering();
        CertificateInfo certificateInfo = paramsForProtectionM11185o.getHttpsFilteringState().getCertificateInfo();
        if (certificateInfo != null && (certKeyPair = certificateInfo.getCertKeyPair()) != null) {
            httpsFiltering.setRootCertificate(certKeyPair.m6483a());
            httpsFiltering.setRootCertificateKey(certKeyPair.m6485c());
        }
        CertificateInfo certificateInfo2 = paramsForProtectionM11185o.getHttpsFilteringState().getCertificateInfo();
        if (certificateInfo2 != null && (intermediateCertKeyPair = certificateInfo2.getIntermediateCertKeyPair()) != null) {
            CertKeyPair certKeyPair2 = paramsForProtectionM11185o.getHttpsFilteringState().m6686g() ? intermediateCertKeyPair : null;
            if (certKeyPair2 != null) {
                httpsFiltering.setSecondaryCertificate(certKeyPair2.m6483a());
                httpsFiltering.setSecondaryCertificateKey(certKeyPair2.m6485c());
            }
        }
        httpsFiltering.setMode(m11317i1(paramsForProtectionM11185o.getHttpsFilteringMode()));
        int i10 = C11825g.f9850c[paramsForProtectionM11185o.getHttpsFilteringMode().ordinal()];
        if (i10 == 1) {
            httpsFiltering.setWhitelist(m11315h1(paramsForProtectionM11185o.m6604f()));
        } else if (i10 == 2) {
            httpsFiltering.setBlacklist(m11315h1(paramsForProtectionM11185o.m6604f()));
        }
        httpsFiltering.setFilterEvCertificates(paramsForProtectionM11185o.getFilterWithEvCertificate());
        httpsFiltering.setEnableTLS13(paramsForProtectionM11185o.getEnableTls13());
        httpsFiltering.setAlwaysFilterEvDomainList("");
        httpsFiltering.setCertificatesCache(this.protectionSettingsManager.mo13709f2());
        httpsFiltering.setHttp3FilteringEnabled(paramsForProtectionM11185o.getHttp3FilteringEnabled());
        httpsFiltering.setOcspCheckEnable(paramsForProtectionM11185o.getOcspCheckEnabled());
        httpsFiltering.setEnforceCertificateTransparency(paramsForProtectionM11185o.getEnforceCertificateTransparency());
        Integer numM11179i = configuration.getLocalDnsProxyTcpPortForFilterSecureDns();
        if (numM11179i != null) {
            int iIntValue = numM11179i.intValue();
            ProxyServerConfig.HttpsFiltering.FilterSecureDns filterSecureDns = new ProxyServerConfig.HttpsFiltering.FilterSecureDns();
            filterSecureDns.setLocalDnsProxyTcpPort(iIntValue);
            httpsFiltering.setFilterSecureDns(filterSecureDns);
        }
        Integer numM11178h = configuration.getLocalDnsProxyTcpPortForEchClient();
        if (numM11178h != null) {
            int iIntValue2 = numM11178h.intValue();
            ProxyServerConfig.HttpsFiltering.EchClient echClient = new ProxyServerConfig.HttpsFiltering.EchClient();
            echClient.setLocalDnsProxyTcpPort(iIntValue2);
            httpsFiltering.setEchClient(echClient);
        }
        ProxyServerConfig.PerAppTrustConfig perAppTrustConfig = new ProxyServerConfig.PerAppTrustConfig();
        perAppTrustConfig.setAppName("com.yandex.browser");
        perAppTrustConfig.setAddTrusted(ProxyServerConfig.HardcodedRootCert.RU.getAlias());
        httpsFiltering.setPerAppTrustConfigs(CollectionsJVM.m28616e(perAppTrustConfig));
        return httpsFiltering;
    }

    /* JADX INFO: renamed from: o0 */
    public final ProxyServerConfig m11326o0(Configuration2 configuration) {
        ProxyServerConfig proxyServerConfig = new ProxyServerConfig();
        proxyServerConfig.setApplicationId(this.settingsManager.mo14248I4());
        proxyServerConfig.setLocalApiServerPort(0);
        OutboundProxy outboundProxyM11181k = configuration.getOutboundProxyConfiguration();
        proxyServerConfig.setOutboundProxyConfig(outboundProxyM11181k != null ? C0810a.m4507a(outboundProxyM11181k) : null);
        proxyServerConfig.setFilteringConfig(this.filteringConfigProvider.m11725h(this.context, configuration.getParamsFromFiltering(), configuration.getParamsFromExtensions()));
        proxyServerConfig.setHttpsFilteringConfig(m11325n0(configuration));
        ProxyServerConfig.Keepalive keepalive = new ProxyServerConfig.Keepalive();
        keepalive.setTimeoutSeconds(configuration.getParamsFromProtectionSettings().getTcpKeepAliveTimeoutSeconds());
        keepalive.setIdleTimeSeconds(configuration.getParamsFromProtectionSettings().getTcpKeepAliveIdleTimeSeconds());
        proxyServerConfig.setKeepalive(configuration.getParamsFromProtectionSettings().getTcpKeepAliveProbes() ? keepalive : null);
        Integer numM11177g = configuration.getLocalDnsProxyTcpPort();
        if (numM11177g != null) {
            proxyServerConfig.setLocalDnsProxyTcpPort(numM11177g.intValue());
        }
        return proxyServerConfig;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m11327p0(Configuration2 configuration2) {
        f9730R.info("Request 'finish the configuration inflating' received");
        configuration2.m11195y(m11320k0(configuration2.getParamsFromProtectionSettings().getRoutingMode()));
    }

    /* JADX INFO: renamed from: q0 */
    public final InetSocketAddress m11328q0(RoutingMode routingMode, int proxyPort) {
        try {
            int i10 = C11825g.f9849b[routingMode.ordinal()];
            if (i10 == 1) {
                return new InetSocketAddress("127.0.0.1", 0);
            }
            if (i10 == 2) {
                return new InetSocketAddress(0);
            }
            if (i10 == 3) {
                return new InetSocketAddress(proxyPort);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e10) {
            f9730R.error("The error occurred while getting an address to start a proxy server", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final ProtectionFunctionalityState m11329r0() {
        return m11332u0().getFunctionalityState();
    }

    /* JADX INFO: renamed from: s0 */
    public final StateInfo m11330s0() {
        return m11332u0();
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m11331t0() {
        return this.devSettingsManager.m38816c();
    }

    /* JADX INFO: renamed from: u0 */
    public final StateInfo m11332u0() {
        StateInfo stateInfo;
        synchronized (this.stateInfoSync) {
            stateInfo = this.stateInfo;
        }
        return stateInfo;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m11333v0(long sessionId, short requestId, byte[] message) {
        ProxyServerWrapper proxyServerWrapper;
        Intrinsics3.m34267g(message, "message");
        DnsProxyWrapper dnsProxyWrapper = this.dnsProxyWrapper;
        if ((dnsProxyWrapper == null || dnsProxyWrapper.m12106v(message, new C11835l(sessionId, requestId)) == null) && (proxyServerWrapper = this.proxyServerWrapper) != null) {
            proxyServerWrapper.m12818K(sessionId, requestId, message);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m11334w0() {
        return m11332u0().getState() == StateInfo.d.Paused && (m11332u0().getPauseReason() instanceof StateInfo.c.Timer);
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m11335x0() {
        return m11312g0(StateInfo.d.Started);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m11336y0() {
        return m11312g0(StateInfo.d.Stopped);
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m11337z0() {
        return m11312g0(StateInfo.d.Stopped, StateInfo.d.Paused);
    }
}
