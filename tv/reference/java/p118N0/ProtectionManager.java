package p118N0;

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
import com.adguard.mobile.multikit.common.p274ui.activity.VpnPrepareActivity;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p000A.ExtensionsManager3;
import p003A2.CharSequenceExtensions;
import p003A2.CloseableExtensions;
import p003A2.StringListExtensions;
import p010B0.NotificationManager;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p019C0.C0148a;
import p019C0.OutboundProxy;
import p019C0.OutboundProxyManager;
import p023C4.C0173e;
import p027D.FilteringPermissionsBundle;
import p036E.FilteringLogManager;
import p037E0.PlusManager;
import p041E4.RootState;
import p041E4.Scp343;
import p045F.FirewallManager;
import p055G0.PlusStateExtensions;
import p063H.CertKeyPair;
import p063H.CertificateInfo;
import p063H.CertificateState;
import p063H.HttpsFilteringManager;
import p063H.HttpsFilteringState;
import p063H.HttpsFilteringStateChangedEvent;
import p075I2.ConnectivityStateChanged;
import p127O0.FilteringConfigProvider;
import p127O0.OutboundProxyConfigProvider;
import p136P0.DnsProxyWrapper;
import p145Q0.ProxyServerWrapper;
import p163S0.ProtectionSettingsManager;
import p166S3.VpnNotPreparedException;
import p181U0.SettingsManager;
import p199W0.StatisticsManager;
import p201W2.ExcludedApps;
import p201W2.PackageManagerWrapper;
import p238a3.JsonSerializer2;
import p260c1.IPv6RoutingStrategy;
import p260c1.RoutingManager;
import p289e.C5315j;
import p301f1.VpnSettingsManager;
import p309g.TablePrinterPackagerExtensions;
import p319h.AppsProvider;
import p319h.ManagedAppsProvider;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p330i0.IntegrationManager;
import p330i0.ProtectionFunctionalityState;
import p340j0.ProcessInfoProvider;
import p349k.AutomatableModule;
import p349k.AutomationManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p379n.BatteryManager;
import p381n1.ConnectionFilter;
import p381n1.ConnectionIdFinderHolder;
import p381n1.SupportClasses2;
import p381n1.SupportClasses3;
import p381n1.SupportClasses4;
import p381n1.VpnSocketProtectorHolder;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p386n6._Arrays;
import p386n6._Collections;
import p391o1.PortRange;
import p391o1.StorageKey2;
import p399p.BrowsersManager;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.ScheduledWork;
import p402p2.Threading;
import p419r.ConnectionsManager;
import p431s1.Configurations;
import p439t.DevSettingsManager;
import p443t3.InterfaceC7168a;
import p469w.DnsFilteringManager;
import p494y4.C7577c;
import p502z2.DnsProtectionStateProvider;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p513X2.TablePrinterPackager;
import p513X2.TablePrinterPackager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref3;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;
import p524r2.FlowKeeper;
import p524r2.FlowOperationStatus;

/* JADX INFO: renamed from: N0.g, reason: use source file name */
/* JADX INFO: compiled from: ProtectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000°\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 Ò\u00022\u00020\u00012\u00020\u0002:\u0004î\u0001ð\u0001Bÿ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010<\u001a\u00020;\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020E2\u0006\u0010D\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020E2\u0006\u0010D\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020E2\u0006\u0010D\u001a\u00020NH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020EH\u0002¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020EH\u0002¢\u0006\u0004\bS\u0010RJ\u0017\u0010V\u001a\u00020E2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020EH\u0002¢\u0006\u0004\bX\u0010RJ\u000f\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bZ\u0010[J#\u0010`\u001a\u00020_2\b\u0010]\u001a\u0004\u0018\u00010\\2\b\b\u0002\u0010^\u001a\u00020YH\u0002¢\u0006\u0004\b`\u0010aJ)\u0010e\u001a\u00020T2\u0006\u0010b\u001a\u00020_2\u0010\b\u0002\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010cH\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020T2\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0004\bg\u0010hJ\u001f\u0010k\u001a\u00020Y2\u0006\u0010b\u001a\u00020_2\u0006\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bk\u0010lJ\u001b\u0010p\u001a\u0004\u0018\u00010o2\b\u0010n\u001a\u0004\u0018\u00010mH\u0002¢\u0006\u0004\bp\u0010qJ!\u0010s\u001a\u00020r2\u0010\b\u0002\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010cH\u0002¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020E2\u0006\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bu\u0010WJ\u000f\u0010v\u001a\u00020EH\u0002¢\u0006\u0004\bv\u0010RJ\u001f\u0010y\u001a\u00020Y2\u0006\u0010b\u001a\u00020_2\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020Y2\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0004\b{\u0010|J\u0011\u0010~\u001a\u0004\u0018\u00010}H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0011\u0010\u0080\u0001\u001a\u00020YH\u0002¢\u0006\u0005\b\u0080\u0001\u0010[J\u0015\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0085\u0001\u001a\u00030\u0084\u00012\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001d\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00012\u0006\u0010b\u001a\u00020_H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008c\u0001\u001a\u00020E2\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J*\u0010\u0091\u0001\u001a\u00020Y2\u0016\u0010\u0090\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u008f\u00010\u008e\u0001\"\u00030\u008f\u0001H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J*\u0010\u0093\u0001\u001a\u00020Y2\u0016\u0010\u0090\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u008f\u00010\u008e\u0001\"\u00030\u008f\u0001H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0092\u0001J)\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J$\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J$\u0010¢\u0001\u001a\u00030¡\u00012\u000f\u0010 \u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u0001H\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J4\u0010¨\u0001\u001a\u00030¡\u00012\u0016\u0010¦\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u0096\u0001\u0012\u0005\u0012\u00030¥\u00010¤\u00012\u0007\u0010§\u0001\u001a\u00020YH\u0002¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0011\u0010ª\u0001\u001a\u00020EH\u0002¢\u0006\u0005\bª\u0001\u0010RJ\u0011\u0010«\u0001\u001a\u00020YH\u0002¢\u0006\u0005\b«\u0001\u0010[J\u0019\u0010¬\u0001\u001a\u00020E2\u0006\u0010D\u001a\u00020HH\u0002¢\u0006\u0005\b¬\u0001\u0010JJ\u001c\u0010¯\u0001\u001a\u00020E2\b\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0016\u0010±\u0001\u001a\u00020E*\u00020_H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0016\u0010³\u0001\u001a\u00020Y*\u00020TH\u0002¢\u0006\u0006\b³\u0001\u0010´\u0001J\u0018\u0010·\u0001\u001a\u00030¶\u0001*\u00030µ\u0001H\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001f\u0010¹\u0001\u001a\u00030\u009f\u0001*\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u0001H\u0002¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u0016\u0010»\u0001\u001a\u00020E*\u00020_H\u0002¢\u0006\u0006\b»\u0001\u0010²\u0001J#\u0010¿\u0001\u001a\u00020E*\u00030¼\u00012\n\u0010¾\u0001\u001a\u0005\u0018\u00010½\u0001H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J\"\u0010Â\u0001\u001a\u00020E*\u00030¼\u00012\t\u0010Á\u0001\u001a\u0004\u0018\u00010iH\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J!\u0010Ä\u0001\u001a\u00020E*\u00030¼\u00012\b\u0010x\u001a\u0004\u0018\u00010wH\u0002¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001a\u0010Ç\u0001\u001a\u00030\u009f\u0001*\u0005\u0018\u00010Æ\u0001H\u0002¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0018\u0010Ê\u0001\u001a\u00030\u009f\u0001*\u00030É\u0001H\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001f\u0010Ì\u0001\u001a\n\u0012\u0005\u0012\u00030\u009f\u00010\u009b\u0001*\u00030¡\u0001H\u0002¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\"\u0010Î\u0001\u001a\u00020E2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010cH\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J\u001a\u0010Ò\u0001\u001a\u00020E2\b\u0010Ñ\u0001\u001a\u00030Ð\u0001¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J\u000f\u0010Ô\u0001\u001a\u00020E¢\u0006\u0005\bÔ\u0001\u0010RJ\u000f\u0010Õ\u0001\u001a\u00020E¢\u0006\u0005\bÕ\u0001\u0010RJ\u000f\u0010Ö\u0001\u001a\u00020E¢\u0006\u0005\bÖ\u0001\u0010RJ\u001b\u0010Ø\u0001\u001a\u00020E2\t\b\u0002\u0010×\u0001\u001a\u00020Y¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u000f\u0010Ú\u0001\u001a\u00020Y¢\u0006\u0005\bÚ\u0001\u0010[J\u000f\u0010Û\u0001\u001a\u00020Y¢\u0006\u0005\bÛ\u0001\u0010[J\u000f\u0010Ü\u0001\u001a\u00020Y¢\u0006\u0005\bÜ\u0001\u0010[J\u0012\u0010Ý\u0001\u001a\u0004\u0018\u00010\\¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0011\u0010ß\u0001\u001a\u00030\u00ad\u0001¢\u0006\u0006\bß\u0001\u0010à\u0001J.\u0010æ\u0001\u001a\u00020E2\b\u0010á\u0001\u001a\u00030\u008a\u00012\b\u0010ã\u0001\u001a\u00030â\u00012\b\u0010å\u0001\u001a\u00030ä\u0001¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u000f\u0010è\u0001\u001a\u00020E¢\u0006\u0005\bè\u0001\u0010RR\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010ë\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010ì\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010í\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0001\u0010ý\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bþ\u0001\u0010ÿ\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0002\u0010\u0085\u0002R\u0016\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u0016\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010\u0089\u0002R\u0016\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0002\u0010\u008b\u0002R\u0016\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\u0016\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u008f\u0002R\u0016\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0002\u0010\u0091\u0002R\u0016\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0016\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0002\u0010\u0095\u0002R\u0016\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0016\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0099\u0002R\u0016\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u0016\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0002\u0010\u009d\u0002R\u0016\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010 \u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010§\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0002\u0010¦\u0002R\u001c\u0010«\u0002\u001a\u0005\u0018\u00010¨\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R\u0018\u0010¯\u0002\u001a\u00030¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\u001c\u0010³\u0002\u001a\u00070°\u0002R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u0018\u0010·\u0002\u001a\u00030´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R\u0018\u0010»\u0002\u001a\u00030¸\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0002\u0010º\u0002R\u0017\u0010¾\u0002\u001a\u00020}8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0002\u0010½\u0002R4\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010¿\u0002\u001a\u00030\u00ad\u00018B@BX\u0082\u000e¢\u0006\u0018\n\u0006\bÀ\u0002\u0010Á\u0002\u001a\u0006\bÂ\u0002\u0010à\u0001\"\u0006\bÃ\u0002\u0010°\u0001R\u001a\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u001c\u0010É\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u001c\u0010Ë\u0002\u001a\u0005\u0018\u00010Æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010È\u0002R\u0018\u0010Í\u0002\u001a\u00030\u008a\u00018\u0002X\u0082D¢\u0006\b\n\u0006\bÌ\u0002\u0010¹\u0002R)\u0010Ð\u0002\u001a\u00020Y2\u0007\u0010¿\u0002\u001a\u00020Y8B@BX\u0082\u000e¢\u0006\u000f\u001a\u0005\bÎ\u0002\u0010[\"\u0006\bÏ\u0002\u0010Ù\u0001R\u0016\u0010Ñ\u0002\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bé\u0001\u0010[¨\u0006Ó\u0002"}, m19802d2 = {"LN0/g;", "Lz2/a;", "LN0/h;", "LB4/f;", "localization", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Ls1/a;", "configurations", "Lj0/a;", "processInfoProvider", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LH/g;", "httpsFilteringManager", "Lw/b;", "dnsFilteringManager", "Lt/a;", "devSettingsManager", "LC0/d;", "outboundProxyManager", "Lh/d;", "appsProvider", "LB0/c;", "notificationManager", "LE/l;", "filteringLogManager", "LW0/d;", "statisticsManager", "LF/x;", "firewallManager", "LA/f;", "extensionsManager", "LU0/a;", "settingsManager", "LS0/a;", "protectionSettingsManager", "Lf1/a;", "vpnSettingsManager", "LE0/a;", "plusManager", "Lk/b;", "automationManager", "Li0/c;", "integrationManager", "Lc1/h;", "routingManager", "Ln/a;", "batteryManager", "Lp/a;", "browsersManager", "Lp2/e;", "bus", "LN0/c;", "pauseAutoResumeTrigger", "Ln1/l;", "vpnSocketProtectorHolder", "Lt3/a;", "fsAdapter", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "Ln1/c;", "connectionIdFinderHolder", "<init>", "(LB4/f;Landroid/content/Context;Ls1/a;Lj0/a;Lcom/adguard/android/management/filtering/a;LH/g;Lw/b;Lt/a;LC0/d;Lh/d;LB0/c;LE/l;LW0/d;LF/x;LA/f;LU0/a;LS0/a;Lf1/a;LE0/a;Lk/b;Li0/c;Lc1/h;Ln/a;Lp/a;Lp2/e;LN0/c;Ln1/l;Lt3/a;La3/c;Lp2/M;Ln1/c;)V", "Lcom/adguard/android/service/vpn/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "H0", "(Lcom/adguard/android/service/vpn/b;)V", "Lh3/b;", "G0", "(Lh3/b;)V", "LH/j;", "E0", "(LH/j;)V", "LI2/g;", "F0", "(LI2/g;)V", "e0", "()V", "Q0", "LN0/i$b;", "cause", "J0", "(LN0/i$b;)V", "U0", "", "w0", "()Z", "Li0/e;", "functionalityState", "populateRules", "LN0/a;", "l0", "(Li0/e;Z)LN0/a;", "configuration", "Ly4/c;", "startContextHolder", "L0", "(LN0/a;Ly4/c;)LN0/i$b;", "R0", "(LN0/a;)LN0/i$b;", "Lf1/a$a;", "vpnServiceSettings", "X0", "(LN0/a;Lf1/a$a;)Z", "LC0/d$b$a;", "outboundProxyParams", "LC0/c;", "m1", "(LC0/d$b$a;)LC0/c;", "LN0/j;", "N0", "(Ly4/c;)LN0/j;", "c", "e1", "Lw/b$d;", "paramsFromDnsFiltering", "a1", "(LN0/a;Lw/b$d;)Z", "c1", "(LN0/a;)Z", "", "b1", "()Ljava/lang/Object;", "f1", "Lcom/adguard/android/service/vpn/b$b;", "d0", "()Lcom/adguard/android/service/vpn/b$b;", "Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "o0", "(LN0/a;)Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;", "n0", "(LN0/a;)Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering;", "", "delay", "W0", "(J)V", "", "LN0/i$d;", "states", "g0", "([LN0/i$d;)Z", "h0", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "", "proxyPort", "Ljava/net/InetSocketAddress;", "q0", "(Lcom/adguard/android/storage/RoutingMode;I)Ljava/net/InetSocketAddress;", "", "LN0/b;", "k0", "(Lcom/adguard/android/storage/RoutingMode;)Ljava/util/List;", "", "installedPackageNames", "LW2/a;", "i0", "(Ljava/util/List;)LW2/a;", "", "LD/a;", "filteringPermissions", "collectiveWorkInIntegration", "j0", "(Ljava/util/Map;Z)LW2/a;", "D0", "f0", "P0", "LN0/i;", "stateInfo", "Y0", "(LN0/i;)V", "p0", "(LN0/a;)V", DateTokenConverter.CONVERTER_KEY, "(LN0/i$b;)Z", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;", "i1", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)Lcom/adguard/corelibs/proxy/ProxyServerConfig$HttpsFiltering$Mode;", "h1", "(Ljava/util/List;)Ljava/lang/String;", "O0", "LX2/e;", "LH/g$c;", "paramsFromHttpsFiltering", "A0", "(LX2/e;LH/g$c;)V", "paramsFromVpnSettings", "B0", "(LX2/e;Lf1/a$a;)V", "C0", "(LX2/e;Lw/b$d;)V", "LH/i;", "k1", "(LH/i;)Ljava/lang/String;", "Lcom/adguard/dnslibs/proxy/FilterParams;", "l1", "(Lcom/adguard/dnslibs/proxy/FilterParams;)Ljava/lang/String;", "j1", "(LW2/a;)Ljava/util/List;", "b", "(Ly4/c;)V", "LN0/i$c;", "reason", "I0", "(LN0/i$c;)V", "K0", "d1", "g1", "notifySettingsApplied", "S0", "(Z)V", "z0", "y0", "x0", "r0", "()Li0/e;", "s0", "()LN0/i;", "sessionId", "", "requestId", "", "message", "v0", "(JS[B)V", "V0", "a", "Landroid/content/Context;", "Ls1/a;", "Lj0/a;", "Lcom/adguard/android/management/filtering/a;", "e", "LH/g;", "f", "Lw/b;", "g", "Lt/a;", "h", "LC0/d;", IntegerTokenConverter.CONVERTER_KEY, "Lh/d;", "j", "LB0/c;", "k", "LE/l;", "l", "LW0/d;", "m", "LF/x;", "n", "LA/f;", "o", "LU0/a;", "p", "LS0/a;", "q", "Lf1/a;", "r", "LE0/a;", "s", "Lk/b;", "t", "Li0/c;", "u", "Lc1/h;", "v", "Ln/a;", "w", "Lp/a;", "x", "Lp2/e;", "y", "LN0/c;", "z", "Ln1/l;", "A", "La3/c;", "B", "Lp2/M;", "C", "Ln1/c;", "LQ0/c;", "D", "LQ0/c;", "proxyServerWrapper", "LP0/d;", "E", "LP0/d;", "dnsProxyWrapper", "Lcom/adguard/corelibs/network/FakeDns;", "F", "Lcom/adguard/corelibs/network/FakeDns;", "fakeDns", "Lr2/f;", "G", "Lr2/f;", "flowKeeper", "LN0/g$f;", "H", "LN0/g$f;", "protectionAutomatableModuleAssistant", "LO0/a;", "I", "LO0/a;", "filteringConfigProvider", "LO0/b;", "J", "LO0/b;", "outboundProxyConfigProvider", "K", "Ljava/lang/Object;", "stateInfoSync", "value", "L", "LN0/i;", "u0", "Z0", "M", "LN0/a;", "Lp2/G;", "N", "Lp2/G;", "checkVpnStateTaskId", "O", "checkToRestartTaskId", "P", "checkToRestartDelay", "t0", "setShowToastAfterProtectionRestart", "showToastAfterProtectionRestart", "dnsProtectionRunning", "Q", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProtectionManager implements DnsProtectionStateProvider, ProtectionStarter {

    /* JADX INFO: renamed from: R */
    public static final AsyncLoggerDecorator f3571R = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(ProtectionManager.class)));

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
    public final C7943f protectionAutomatableModuleAssistant;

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
    public final ExtensionsManager3 extensionsManager;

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

    /* JADX INFO: renamed from: N0.g$A */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class A extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3614e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3614e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Wait time for DNS64", String.valueOf(this.f3614e.getWaitTimeForDNS64()));
        }
    }

    /* JADX INFO: renamed from: N0.g$A0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class A0 extends Lambda implements InterfaceC0107a<Unit> {
        public A0() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionManager.this.m4386Q0();
        }
    }

    /* JADX INFO: renamed from: N0.g$B */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class B extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3616e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3616e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Max tries for DNS64", String.valueOf(this.f3616e.getMaxTriesForDNS64()));
        }
    }

    /* JADX INFO: renamed from: N0.g$B0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class B0 extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Configuration2 f3618i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ProxyServerWrapper f3619j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3620k;

        /* JADX INFO: renamed from: N0.g$B0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC0107a<ConnectionFilter> {
            public a(Object obj) {
                super(0, obj, ConnectionFilter.a.class, "create", "create()Lcom/adguard/android/service/vpn/ConnectionFilter;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final ConnectionFilter invoke() {
                return ((ConnectionFilter.a) this.receiver).m21764a();
            }
        }

        /* JADX INFO: renamed from: N0.g$B0$b */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements InterfaceC0107a<NativeNetworkFilter> {
            public b(Object obj) {
                super(0, obj, ProxyServerWrapper.class, "cloneNetworkFilter", "cloneNetworkFilter$base_tvRelease()Lcom/adguard/filter/NativeNetworkFilter;", 0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public final NativeNetworkFilter invoke() {
                return ((ProxyServerWrapper) this.receiver).m5334m();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B0(Configuration2 configuration2, ProxyServerWrapper proxyServerWrapper, VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3618i = configuration2;
            this.f3619j = proxyServerWrapper;
            this.f3620k = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams;
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            Bus bus = ProtectionManager.this.bus;
            boolean zM4267a = this.f3618i.getActiveIPv6InterfaceExists();
            List<NetworkRule> listM4276j = this.f3618i.m4276j();
            ExcludedApps excludedAppsM4270d = this.f3618i.getExcludedApps();
            ExcludedApps excludedAppsM4268b = this.f3618i.getBypassQuicPackageExclusions();
            boolean z9 = (this.f3618i.getParamsFromDnsFiltering() == null && ((outboundProxyParams = this.f3618i.getParamsFromOutboundProxy().getOutboundProxyParams()) == null || (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) == null || (settings = selectedOutboundProxy.getSettings()) == null || !settings.getFakeDnsEnabled())) ? false : true;
            PermissionsChecker permissionsCheckerM4286t = this.f3618i.getPermissionsChecker();
            FilteringManager.ParamsForProtection.StealthModeParams stealthModeParams = this.f3618i.getParamsFromFiltering().getStealthModeParams();
            boolean z10 = stealthModeParams != null && stealthModeParams.getBlockWebRtc();
            ConnectionsManager connectionsManagerM4269c = this.f3618i.getConnectionsManager();
            a aVar = new a(new ConnectionFilter.a(new b(this.f3619j)));
            int mtu = this.f3620k.getMtu();
            boolean writePcap = this.f3620k.getWritePcap();
            String ipv4Address = this.f3620k.getIpv4Address();
            boolean includeGateway = this.f3620k.getIncludeGateway();
            boolean forceIPv4DefaultRoute = this.f3620k.getForceIPv4DefaultRoute();
            boolean forceIPv4ComplexRoute = this.f3620k.getForceIPv4ComplexRoute();
            List<String> listM5918a = this.f3618i.getParamsFromProtectionSettings().m5918a();
            String ipv6Address = this.f3620k.getIpv6Address();
            boolean ipv6FilteringEnabled = this.f3618i.getParamsFromProtectionSettings().getIpv6FilteringEnabled();
            List<String> listM5919b = this.f3618i.getParamsFromProtectionSettings().m5919b();
            OutboundProxy outboundProxyM4277k = this.f3618i.getOutboundProxyConfiguration();
            bus.mo23020b(Reflection.m19809b(SupportClasses3.class), new SupportClasses3(zM4267a, listM4276j, excludedAppsM4270d, excludedAppsM4268b, z9, permissionsCheckerM4286t, z10, connectionsManagerM4269c, aVar, mtu, writePcap, ipv4Address, includeGateway, forceIPv4DefaultRoute, forceIPv4ComplexRoute, listM5918a, ipv6Address, ipv6FilteringEnabled, listM5919b, outboundProxyM4277k != null ? C0148a.m481a(outboundProxyM4277k) : null));
        }
    }

    /* JADX INFO: renamed from: N0.g$C */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3621e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3621e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Adblock rules blocking mode", String.valueOf(this.f3621e.getAdblockRulesBlockingMode()));
        }
    }

    /* JADX INFO: renamed from: N0.g$C0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4408g0 = ProtectionManager.this.m4408g0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4408g0) {
                ProtectionManager.f3571R.info("Can't process the 'start' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4408g0);
        }
    }

    /* JADX INFO: renamed from: N0.g$D */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class D extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3623e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3623e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Hosts rules blocking mode", String.valueOf(this.f3623e.getHostsRulesBlockingMode()));
        }
    }

    /* JADX INFO: renamed from: N0.g$D0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class D0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public D0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4437a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m4302d();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4437a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$E */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class E extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3626i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3626i = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            ProtectionManager protectionManager = ProtectionManager.this;
            HttpsFilteringManager.ParamsForProtection paramsForProtection = this.f3626i;
            return Collections5.m22328p("HTTPS filtering state", protectionManager.m4417k1(paramsForProtection != null ? paramsForProtection.getHttpsFilteringState() : null));
        }
    }

    /* JADX INFO: renamed from: N0.g$E0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class E0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3<ProtectionFunctionalityState> f3628i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E0(Ref3<ProtectionFunctionalityState> ref3) {
            super(1);
            this.f3628i = ref3;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, i0.e] */
        /* JADX INFO: renamed from: a */
        public final void m4438a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4394Z0(new StateInfo(StateInfo.d.Starting));
            this.f3628i.f16745e = ProtectionManager.this.integrationManager.mo15575t1();
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.m4394Z0(protectionManager.m4428u0().m4493a().m4502j(this.f3628i.f16745e));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4438a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$F */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class F extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3629e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3629e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Detect search domains", String.valueOf(this.f3629e.getDetectSearchDomains()));
        }
    }

    /* JADX INFO: renamed from: N0.g$F0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class F0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3<ProtectionFunctionalityState> f3631i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F0(Ref3<ProtectionFunctionalityState> ref3) {
            super(1);
            this.f3631i = ref3;
        }

        /* JADX INFO: renamed from: a */
        public final void m4439a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.configuration = protectionManager.m4418l0(this.f3631i.f16745e, true);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4439a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$G */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class G extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3632e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3632e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Block IPv6", String.valueOf(this.f3632e.getBlockIPv6()));
        }
    }

    /* JADX INFO: renamed from: N0.g$G0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class G0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: N0.g$G0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3634a;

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
                f3634a = iArr;
            }
        }

        public G0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            int iValueOf;
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m4399c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = configuration2.getParamsFromOutboundProxy().getOutboundProxyParams();
            Boolean boolValueOf = (outboundProxyParams == null || (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) == null || (settings = selectedOutboundProxy.getSettings()) == null) ? null : Boolean.valueOf(settings.getFakeDnsEnabled());
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.m19854a(boolValueOf, bool)) {
                ProtectionManager.this.fakeDns = new FakeDns(0);
                ProxyUtils.setFakeDnsForOutboundProxy(ProtectionManager.this.fakeDns);
                return bool;
            }
            DnsFilteringManager.ParamsForProtection paramsForProtectionM4278l = configuration2.getParamsFromDnsFiltering();
            if (paramsForProtectionM4278l == null) {
                return bool;
            }
            if (!ProtectionManager.this.m4396a1(configuration2, paramsForProtectionM4278l)) {
                ProtectionManager.this.m4399c(StateInfo.b.DnsProxyNotStarted);
                return Boolean.FALSE;
            }
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM4281o = configuration2.getParamsFromHttpsFiltering();
            if (paramsForProtectionM4281o == null) {
                return bool;
            }
            DnsProxyWrapper dnsProxyWrapper = ProtectionManager.this.dnsProxyWrapper;
            if (dnsProxyWrapper == null) {
                ProtectionManager.this.m4399c(StateInfo.b.DnsProxyIsNull);
                return Boolean.FALSE;
            }
            configuration2.m4288v(Integer.valueOf(dnsProxyWrapper.getListenPort()));
            if (paramsForProtectionM4278l.getFilterSecureDnsEnabled()) {
                int i9 = a.f3634a[paramsForProtectionM4278l.getFilterSecureDnsType().ordinal()];
                if (i9 == 1) {
                    iValueOf = 0;
                } else {
                    if (i9 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iValueOf = Integer.valueOf(dnsProxyWrapper.getListenPort());
                }
                configuration2.m4290x(iValueOf);
            }
            if (paramsForProtectionM4281o.getEchEnabled()) {
                configuration2.m4289w(Integer.valueOf(paramsForProtectionM4278l.getBlockEch() ? dnsProxyWrapper.getBlockEchListenerPort() : dnsProxyWrapper.getListenPort()));
            }
            return bool;
        }
    }

    /* JADX INFO: renamed from: N0.g$H */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class H extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3635e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3635e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Is IPv6 available", String.valueOf(this.f3635e.getIsIPv6Available()));
        }
    }

    /* JADX INFO: renamed from: N0.g$H0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class H0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public H0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m4399c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            boolean zM4400c1 = ProtectionManager.this.m4400c1(configuration2);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4400c1) {
                protectionManager.m4399c(StateInfo.b.ProxyServerNotStarted);
            }
            return Boolean.valueOf(zM4400c1);
        }
    }

    /* JADX INFO: renamed from: N0.g$I */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class I extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public I(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3637e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Block ECH", String.valueOf(this.f3637e.getBlockEch()));
        }
    }

    /* JADX INFO: renamed from: N0.g$I0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class I0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public I0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4442a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 != null) {
                ProtectionManager.this.m4423p0(configuration2);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4442a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$J */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class J extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3639e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3639e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Try HTTP3 for DNS-over-HTTPS", String.valueOf(this.f3639e.getTryHttp3ForDoH()));
        }
    }

    /* JADX INFO: renamed from: N0.g$J0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class J0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7577c<Context> f3641i;

        /* JADX INFO: renamed from: N0.g$J0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3642a;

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
                f3642a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public J0(C7577c<Context> c7577c) {
            super(1);
            this.f3641i = c7577c;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m4399c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            ProtectionManager.this.m4384O0(configuration2);
            RoutingMode routingMode = configuration2.getParamsFromProtectionSettings().getRoutingMode();
            boolean zM4401d = true;
            boolean z9 = !Intrinsics.m19854a(Scp343.f979a.m1166e(), RootState.a.f974a);
            boolean z10 = routingMode == RoutingMode.AutoProxy && !z9;
            if ((routingMode == RoutingMode.ManualProxy && !z9 && AndroidVersion.f18740a.m21832e()) || z10) {
                ProtectionManager.this.m4399c(StateInfo.b.InappropriateRoutingMode);
                return Boolean.FALSE;
            }
            int i9 = a.f3642a[routingMode.ordinal()];
            if (i9 == 1) {
                ProtectionManager protectionManager = ProtectionManager.this;
                zM4401d = protectionManager.m4401d(protectionManager.m4382L0(configuration2, this.f3641i));
            } else if (i9 != 2) {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ProtectionManager protectionManager2 = ProtectionManager.this;
                zM4401d = protectionManager2.m4401d(protectionManager2.m4387R0(configuration2));
            }
            return Boolean.valueOf(zM4401d);
        }
    }

    /* JADX INFO: renamed from: N0.g$K */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class K extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3643e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3643e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enable SERVFAIL response on failure", String.valueOf(this.f3643e.getEnableServfailOnUpstreamsFailure()));
        }
    }

    /* JADX INFO: renamed from: N0.g$K0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class K0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public K0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4444a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4394Z0(new StateInfo(StateInfo.d.Started).m4502j(ProtectionManager.this.m4428u0().getFunctionalityState()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4444a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$L */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class L extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3645e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3645e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enable fallback upstreams for non-fallback domains", String.valueOf(this.f3645e.getEnableFallbackForNonFallbackDomains()));
        }
    }

    /* JADX INFO: renamed from: N0.g$L0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class L0 extends Lambda implements InterfaceC0107a<Unit> {
        public L0() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocalVpnService.INSTANCE.m15093e(ProtectionManager.this.context);
        }
    }

    /* JADX INFO: renamed from: N0.g$M */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class M extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3647e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3647e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enable parallel upstream queries", String.valueOf(this.f3647e.getEnableParallelUpstreamQueries()));
        }
    }

    /* JADX INFO: renamed from: N0.g$M0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class M0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public M0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4410h0 = ProtectionManager.this.m4410h0(StateInfo.d.Stopped);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4410h0) {
                ProtectionManager.f3571R.info("Can't process the 'stop' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4410h0);
        }
    }

    /* JADX INFO: renamed from: N0.g$N */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class N extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3649e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3649e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("HTTPS filtering mode", String.valueOf(this.f3649e.getHttpsFilteringMode()));
        }
    }

    /* JADX INFO: renamed from: N0.g$N0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class N0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public N0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4446a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m4302d();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4446a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$O */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class O extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3651e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3651e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Filter EV certificates", String.valueOf(this.f3651e.getFilterWithEvCertificate()));
        }
    }

    /* JADX INFO: renamed from: N0.g$O0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class O0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public O0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4447a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4399c(StateInfo.b.NoCause);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4447a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$P */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class P extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3653e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public P(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3653e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            List<String> listM1993f = this.f3653e.m1993f();
            return Collections5.m22328p("HTTPS filtering exceptions list", "count=[" + listM1993f.size() + ", hash=[" + listM1993f.hashCode() + "]]");
        }
    }

    /* JADX INFO: renamed from: N0.g$P0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class P0 extends Lambda implements InterfaceC0107a<Unit> {
        public P0() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LocalVpnService.INSTANCE.mo10783k(ProtectionManager.this.context);
        }
    }

    /* JADX INFO: renamed from: N0.g$Q */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class Q extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3655e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3655e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enable ECH", String.valueOf(this.f3655e.getEchEnabled()));
        }
    }

    /* JADX INFO: renamed from: N0.g$Q0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Q0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f3657i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q0(CountDownLatch countDownLatch) {
            super(1);
            this.f3657i = countDownLatch;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4410h0 = ProtectionManager.this.m4410h0(StateInfo.d.Stopped);
            ProtectionManager protectionManager = ProtectionManager.this;
            CountDownLatch countDownLatch = this.f3657i;
            if (!zM4410h0) {
                ProtectionManager.f3571R.info("Can't process the 'stop' request, current state: " + protectionManager.m4428u0());
                countDownLatch.countDown();
            }
            return Boolean.valueOf(zM4410h0);
        }
    }

    /* JADX INFO: renamed from: N0.g$R */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class R extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3658e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public R(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3658e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("HTTP/3 filtering enabled", String.valueOf(this.f3658e.getHttp3FilteringEnabled()));
        }
    }

    /* JADX INFO: renamed from: N0.g$R0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class R0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public R0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4449a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m4302d();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4449a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$S */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class S extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3660e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public S(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3660e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enable OCSP check", String.valueOf(this.f3660e.getOcspCheckEnabled()));
        }
    }

    /* JADX INFO: renamed from: N0.g$S0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class S0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CountDownLatch f3662i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public S0(CountDownLatch countDownLatch) {
            super(1);
            this.f3662i = countDownLatch;
        }

        /* JADX INFO: renamed from: a */
        public final void m4450a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4399c(StateInfo.b.NoCause);
            this.f3662i.countDown();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4450a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$T */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class T extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3663e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public T(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3663e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enforce certificate transparency", String.valueOf(this.f3663e.getEnforceCertificateTransparency()));
        }
    }

    /* JADX INFO: renamed from: N0.g$U */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class U extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public U() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4408g0 = ProtectionManager.this.m4408g0(StateInfo.d.Started);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4408g0) {
                ProtectionManager.f3571R.info("Can't process the 'check settings after the connectivity changed' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4408g0);
        }
    }

    /* JADX INFO: renamed from: N0.g$V */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class V extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectivityStateChanged f3666i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public V(ConnectivityStateChanged connectivityStateChanged) {
            super(1);
            this.f3666i = connectivityStateChanged;
        }

        /* JADX INFO: renamed from: a */
        public final void m4452a(FlowOperationStatus it) {
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            HttpsFilteringState httpsFilteringState;
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.f3571R.warn("Configuration is null during the settings check, do nothing");
                return;
            }
            boolean zM654w = C0173e.f493n.m654w(ProtectionManager.this.context);
            boolean ipv6FilteringEnabled = configuration2.getParamsFromProtectionSettings().getIpv6FilteringEnabled();
            RoutingManager.ParamsForProtection paramsForProtectionM10171g = ProtectionManager.this.routingManager.m10171g(zM654w, ipv6FilteringEnabled, configuration2.getParamsFromProtectionSettings().getRoutingMode());
            boolean z9 = false;
            boolean z10 = ProtectionManager.this.protectionSettingsManager.mo5916v() && this.f3666i.getOldConnectivityState().getNetworkType() != this.f3666i.getNewConnectivityState().getNetworkType() && configuration2.getParamsFromProtectionSettings().getRoutingMode() == RoutingMode.AutoProxy;
            boolean z11 = !Intrinsics.m19854a(configuration2.getParamsFromRouting(), paramsForProtectionM10171g);
            if (z11 || z10) {
                ProtectionManager.f3571R.info("Restart protection. Routing parameters is changed=" + z11 + ", need to reconfigure automatic proxy=" + z10);
                ProtectionManager.this.m4388S0(true);
                return;
            }
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM4281o = configuration2.getParamsFromHttpsFiltering();
            boolean httpsFilteringEnabled = (paramsForProtectionM4281o == null || (httpsFilteringState = paramsForProtectionM4281o.getHttpsFilteringState()) == null) ? false : httpsFilteringState.getHttpsFilteringEnabled();
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM4281o2 = configuration2.getParamsFromHttpsFiltering();
            DnsFilteringManager.ParamsForProtection paramsForProtectionMo25491O1 = ProtectionManager.this.dnsFilteringManager.mo25491O1(ipv6FilteringEnabled, httpsFilteringEnabled, paramsForProtectionM4281o2 != null ? paramsForProtectionM4281o2.getHttp3FilteringEnabled() : false);
            if ((Intrinsics.m19854a(configuration2.getParamsFromDnsFiltering(), paramsForProtectionMo25491O1) && zM654w == configuration2.getActiveIPv6InterfaceExists()) || paramsForProtectionMo25491O1 == null) {
                return;
            }
            ProtectionManager.f3571R.info("Parameters from DNS filtering are not the same, let's restart the DNS Proxy");
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = configuration2.getParamsFromOutboundProxy().getOutboundProxyParams();
            if (outboundProxyParams != null && (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) != null && (settings = selectedOutboundProxy.getSettings()) != null && settings.getFakeDnsEnabled()) {
                z9 = true;
            }
            if (ProtectionManager.this.dnsProxyWrapper == null && z9) {
                ProtectionManager.f3571R.info("DNS proxy is null (Fake DNS mode), updating parameters without restart");
                configuration2.m4292z(paramsForProtectionMo25491O1);
                configuration2.m4287u(zM654w);
                return;
            }
            DnsProxyWrapper dnsProxyWrapper = ProtectionManager.this.dnsProxyWrapper;
            if (dnsProxyWrapper == null || !dnsProxyWrapper.m5060J(paramsForProtectionMo25491O1, configuration2.getOutboundProxyConfiguration(), configuration2.getParamsFromProtectionSettings().getRoutingMode(), zM654w)) {
                ProtectionManager.f3571R.info("The DNS proxy restart is failed, let's restart the entire protection");
                ProtectionManager.this.m4388S0(true);
            } else {
                configuration2.m4292z(paramsForProtectionMo25491O1);
                configuration2.m4287u(zM654w);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4452a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$W */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class W extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public W() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4410h0 = ProtectionManager.this.m4410h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4410h0) {
                ProtectionManager.f3571R.info("Won't process the action, the Protection manager state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4410h0);
        }
    }

    /* JADX INFO: renamed from: N0.g$X */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class X extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SupportClasses f3668e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionManager f3669i;

        /* JADX INFO: renamed from: N0.g$X$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3670a;

            static {
                int[] iArr = new int[SupportClasses.a.values().length];
                try {
                    iArr[SupportClasses.a.VpnRevokedBySystem.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f3670a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X(SupportClasses supportClasses, ProtectionManager protectionManager) {
            super(1);
            this.f3668e = supportClasses;
            this.f3669i = protectionManager;
        }

        /* JADX INFO: renamed from: a */
        public final void m4454a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            if (a.f3670a[this.f3668e.getCause().ordinal()] == 1) {
                ProtectionManager.f3571R.info("Receive `Vpn revoked by system`, start pausing protection");
                this.f3669i.m4380J0(StateInfo.b.VpnServiceRevoked);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4454a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$Y */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Y extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public Y() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean z9 = ProtectionManager.this.m4430w0() || ProtectionManager.this.m4410h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!z9) {
                ProtectionManager.f3571R.info("Won't process the 'pause' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: N0.g$Z */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Z extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public Z() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4456a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m4302d();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4456a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C7933a extends FunctionReferenceImpl implements Function1<SupportClasses, Unit> {
        public C7933a(Object obj) {
            super(1, obj, ProtectionManager.class, "onVpnStatusChanged", "onVpnStatusChanged(Lcom/adguard/android/service/vpn/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SupportClasses supportClasses) {
            m4457t(supportClasses);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m4457t(SupportClasses p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionManager) this.receiver).m4378H0(p9);
        }
    }

    /* JADX INFO: renamed from: N0.g$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7934a0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.c f3674i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7934a0(StateInfo.c cVar) {
            super(1);
            this.f3674i = cVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m4458a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            StateInfo.d state = ProtectionManager.this.m4428u0().getState();
            StateInfo.d dVar = StateInfo.d.Paused;
            if (state != dVar) {
                ProtectionManager.this.m4405e1();
            }
            ProtectionManager.this.m4394Z0(new StateInfo(dVar).m4501i(this.f3674i));
            ProtectionManager.this.integrationManager.mo15575t1();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4458a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C7935b extends FunctionReferenceImpl implements Function1<HttpsFilteringStateChangedEvent, Unit> {
        public C7935b(Object obj) {
            super(1, obj, ProtectionManager.class, "onHttpsFilteringStateChanged", "onHttpsFilteringStateChanged(Lcom/adguard/android/management/https/HttpsFilteringStateChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringStateChangedEvent httpsFilteringStateChangedEvent) {
            m4459t(httpsFilteringStateChangedEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m4459t(HttpsFilteringStateChangedEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionManager) this.receiver).m4375E0(p9);
        }
    }

    /* JADX INFO: renamed from: N0.g$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7936b0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.b f3676i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7936b0(StateInfo.b bVar) {
            super(1);
            this.f3676i = bVar;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean z9 = !PackageManagerWrapper.f6089a.m7311c(ProtectionManager.this.context).isEmpty();
            ProtectionManager protectionManager = ProtectionManager.this;
            StateInfo.b bVar = this.f3676i;
            if (!z9) {
                ProtectionManager.f3571R.info("No third-party VPN apps detected, let's stop the protection");
                protectionManager.m4399c(bVar);
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: N0.g$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C7937c extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public C7937c(Object obj) {
            super(1, obj, ProtectionManager.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m4461t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m4461t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionManager) this.receiver).m4377G0(p9);
        }
    }

    /* JADX INFO: renamed from: N0.g$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7938c0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7938c0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4410h0 = ProtectionManager.this.m4410h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4410h0) {
                ProtectionManager.f3571R.info("Can't process the 'pause with auto recovering or stop' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4410h0);
        }
    }

    /* JADX INFO: renamed from: N0.g$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C7939d extends FunctionReferenceImpl implements Function1<ConnectivityStateChanged, Unit> {
        public C7939d(Object obj) {
            super(1, obj, ProtectionManager.class, "onInternetConnectivityChanged", "onInternetConnectivityChanged(Lcom/adguard/mobile/multikit/common/management/connectivity/ConnectivityStateChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConnectivityStateChanged connectivityStateChanged) {
            m4463t(connectivityStateChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m4463t(ConnectivityStateChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ProtectionManager) this.receiver).m4376F0(p9);
        }
    }

    /* JADX INFO: renamed from: N0.g$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7940d0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C7940d0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4464a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.m4391W0(protectionManager.protectionSettingsManager.mo5912k0());
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4464a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7942e0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.b f3680i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7942e0(StateInfo.b bVar) {
            super(1);
            this.f3680i = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m4465a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4405e1();
            ProtectionManager.this.m4394Z0(new StateInfo(StateInfo.d.Paused).m4500h(this.f3680i).m4501i(StateInfo.c.C7701c.f3761a));
            ProtectionManager.this.integrationManager.mo15575t1();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4465a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\b¨\u0006\u000e"}, m19802d2 = {"LN0/g$f;", "", "<init>", "(LN0/g;)V", "Lm6/E;", "a", "()V", "", "Ljava/lang/String;", "ACTION_START", "b", "ACTION_STOP", "c", "ACTION_PAUSE", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C7943f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String ACTION_START = "start";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String ACTION_STOP = "stop";

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String ACTION_PAUSE = "pause";

        /* JADX INFO: renamed from: N0.g$f$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"N0/g$f$a", "Lk/a$b;", "", "c", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a implements AutomatableModule.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ProtectionManager f3685a;

            public a(ProtectionManager protectionManager) {
                this.f3685a = protectionManager;
            }

            @Override // p349k.AutomatableModule.b
            /* JADX INFO: renamed from: c */
            public String mo4467c() {
                ProtectionStarter.a.m4492a(this.f3685a, null, 1, null);
                String string = this.f3685a.context.getString(C5315j.f12787v);
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: N0.g$f$b */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"N0/g$f$b", "Lk/a$b;", "", "c", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class b implements AutomatableModule.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ProtectionManager f3686a;

            public b(ProtectionManager protectionManager) {
                this.f3686a = protectionManager;
            }

            @Override // p349k.AutomatableModule.b
            /* JADX INFO: renamed from: c */
            public String mo4467c() {
                this.f3686a.m4403d1();
                String string = this.f3686a.context.getString(C5315j.f12793w);
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            }
        }

        /* JADX INFO: renamed from: N0.g$f$c */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"N0/g$f$c", "Lk/a$b;", "", "c", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class c implements AutomatableModule.b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ProtectionManager f3687a;

            public c(ProtectionManager protectionManager) {
                this.f3687a = protectionManager;
            }

            @Override // p349k.AutomatableModule.b
            /* JADX INFO: renamed from: c */
            public String mo4467c() {
                this.f3687a.m4379I0(StateInfo.c.a.f3759a);
                String string = this.f3687a.context.getString(C5315j.f12781u);
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            }
        }

        public C7943f() {
        }

        /* JADX INFO: renamed from: a */
        public final void m4466a() {
            ProtectionManager.this.automationManager.mo19170T0(this.ACTION_START, new a(ProtectionManager.this));
            ProtectionManager.this.automationManager.mo19170T0(this.ACTION_STOP, new b(ProtectionManager.this));
            ProtectionManager.this.automationManager.mo19170T0(this.ACTION_PAUSE, new c(ProtectionManager.this));
        }
    }

    /* JADX INFO: renamed from: N0.g$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7944f0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7944f0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean z9 = ProtectionManager.this.m4428u0().getState() == StateInfo.d.Started || ProtectionManager.this.m4430w0();
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!z9) {
                ProtectionManager.f3571R.info("Can't process 'pause for duration', current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: N0.g$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C7945g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3689a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f3690b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f3691c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f3692d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f3693e;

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
            f3689a = iArr;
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
            f3690b = iArr2;
            int[] iArr3 = new int[HttpsFilteringMode.values().length];
            try {
                iArr3[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f3691c = iArr3;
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
            f3692d = iArr4;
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
            f3693e = iArr5;
        }
    }

    /* JADX INFO: renamed from: N0.g$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7946g0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C7946g0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4469a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m4302d();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4469a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7947h extends Lambda implements InterfaceC0107a<Unit> {
        public C7947h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionManager.this.bus.mo23020b(Reflection.m19809b(SupportClasses2.class), new SupportClasses2());
        }
    }

    /* JADX INFO: renamed from: N0.g$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7948h0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PauseDuration f3697i;

        /* JADX INFO: renamed from: N0.g$h0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC0107a<Unit> {
            public a(Object obj) {
                super(0, obj, ProtectionManager.class, "resumeFromTimedPauseIfActual", "resumeFromTimedPauseIfActual()V", 0);
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((ProtectionManager) this.receiver).m4389U0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7948h0(PauseDuration pauseDuration) {
            super(1);
            this.f3697i = pauseDuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m4470a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            StateInfo.d state = ProtectionManager.this.m4428u0().getState();
            StateInfo.d dVar = StateInfo.d.Paused;
            if (state != dVar) {
                ProtectionManager.this.m4405e1();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() + this.f3697i.getMillis();
            ProtectionManager.this.m4394Z0(new StateInfo(dVar).m4501i(new StateInfo.c.Timer(jElapsedRealtime, this.f3697i)));
            ProtectionManager.this.integrationManager.mo15575t1();
            ProtectionManager.this.pauseAutoResumeTrigger.m4306h(jElapsedRealtime, new a(ProtectionManager.this));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4470a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7949i extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7949i() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4410h0 = ProtectionManager.this.m4410h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4410h0) {
                ProtectionManager.f3571R.info("Can't process the 'check the current configuration to restart' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4410h0);
        }
    }

    /* JADX INFO: renamed from: N0.g$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C7950i0 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public C7950i0(Object obj) {
            super(1, obj, AsyncLoggerDecorator.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m4472t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m4472t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((AsyncLoggerDecorator) this.receiver).info(p9);
        }
    }

    /* JADX INFO: renamed from: N0.g$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7951j extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7951j() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4406f0 = ProtectionManager.this.m4406f0();
            if (!zM4406f0) {
                ProtectionManager.f3571R.info("The protection restart is not needed");
            }
            return Boolean.valueOf(zM4406f0);
        }
    }

    /* JADX INFO: renamed from: N0.g$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/e;", "Lm6/E;", "a", "(LX2/e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7952j0 extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Configuration2 f3701i;

        /* JADX INFO: renamed from: N0.g$j0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3702e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Configuration2 configuration2) {
                super(0);
                this.f3702e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("IPv6 filtering enabled ", String.valueOf(this.f3702e.getParamsFromProtectionSettings().getIpv6FilteringEnabled()));
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$b */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final b f3703e = new b();

            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Routing", "");
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$c */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class c extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3704e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Configuration2 configuration2) {
                super(0);
                this.f3704e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("IPv6 routing strategy", this.f3704e.getParamsFromRouting().getStrategy().getExplanation());
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$d */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class d extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final d f3705e = new d();

            public d() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("General settings", "");
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$e */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class e extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3706e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Configuration2 configuration2) {
                super(0);
                this.f3706e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Permissions checker", "hash=[" + this.f3706e.getPermissionsChecker().hashCode() + "]");
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$f */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class f extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3707e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(Configuration2 configuration2) {
                super(0);
                this.f3707e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Network rules", "hash=[" + this.f3707e.m4276j().hashCode() + "]");
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$g */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class g extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public static final g f3708e = new g();

            public g() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Protection settings", "");
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$h */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class h extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3709e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(Configuration2 configuration2) {
                super(0);
                this.f3709e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Routing mode", String.valueOf(this.f3709e.getParamsFromProtectionSettings().getRoutingMode()));
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$i */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class i extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3710e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(Configuration2 configuration2) {
                super(0);
                this.f3710e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("Manual Proxy port", String.valueOf(this.f3710e.getParamsFromProtectionSettings().getProxyPort()));
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$j */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class j extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3711e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(Configuration2 configuration2) {
                super(0);
                this.f3711e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("TCP Keepalive probes", String.valueOf(this.f3711e.getParamsFromProtectionSettings().getTcpKeepAliveProbes()));
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$k */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class k extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3712e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(Configuration2 configuration2) {
                super(0);
                this.f3712e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("TCP Keepalive IDLE time", this.f3712e.getParamsFromProtectionSettings().getTcpKeepAliveIdleTimeSeconds() + "s");
            }
        }

        /* JADX INFO: renamed from: N0.g$j0$l */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class l extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Configuration2 f3713e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(Configuration2 configuration2) {
                super(0);
                this.f3713e = configuration2;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return Collections5.m22328p("TCP Keepalive timeout", this.f3713e.getParamsFromProtectionSettings().getTcpKeepAliveTimeoutSeconds() + "s");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7952j0(Configuration2 configuration2) {
            super(1);
            this.f3701i = configuration2;
        }

        /* JADX INFO: renamed from: a */
        public final void m4474a(TablePrinterPackager tablePrinter) {
            Intrinsics.m19859f(tablePrinter, "$this$tablePrinter");
            tablePrinter.m7507h("Protection Configurations");
            tablePrinter.m7504e();
            tablePrinter.m7508i(d.f3705e);
            ProtectionManager.this.outboundProxyConfigProvider.m4712b(tablePrinter, this.f3701i.getParamsFromOutboundProxy().getOutboundProxyParams());
            tablePrinter.m7508i(new e(this.f3701i));
            tablePrinter.m7508i(new f(this.f3701i));
            tablePrinter.m7504e();
            ProtectionManager.this.filteringConfigProvider.m4706g(tablePrinter, this.f3701i.getParamsFromFiltering());
            tablePrinter.m7504e();
            tablePrinter.m7508i(g.f3708e);
            tablePrinter.m7508i(new h(this.f3701i));
            tablePrinter.m7508i(new i(this.f3701i));
            tablePrinter.m7508i(new j(this.f3701i));
            tablePrinter.m7508i(new k(this.f3701i));
            tablePrinter.m7508i(new l(this.f3701i));
            TablePrinterPackagerExtensions.m15002a(tablePrinter, "Excluded apps", ProtectionManager.this.m4415j1(this.f3701i.getExcludedApps()));
            tablePrinter.m7508i(new a(this.f3701i));
            TablePrinterPackagerExtensions.m15002a(tablePrinter, "Excluded IPv4 routes", this.f3701i.getParamsFromProtectionSettings().m5918a());
            TablePrinterPackagerExtensions.m15002a(tablePrinter, "Excluded IPv6 routes", this.f3701i.getParamsFromProtectionSettings().m5919b());
            tablePrinter.m7504e();
            ProtectionManager.this.m4372B0(tablePrinter, this.f3701i.getParamsFromVpnSettings());
            tablePrinter.m7504e();
            ProtectionManager.this.m4371A0(tablePrinter, this.f3701i.getParamsFromHttpsFiltering());
            tablePrinter.m7504e();
            ProtectionManager.this.m4373C0(tablePrinter, this.f3701i.getParamsFromDnsFiltering());
            tablePrinter.m7504e();
            ProtectionManager.this.filteringConfigProvider.m4704e(tablePrinter, this.f3701i.getParamsFromExtensions());
            tablePrinter.m7504e();
            tablePrinter.m7508i(b.f3703e);
            tablePrinter.m7508i(new c(this.f3701i));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m4474a(tablePrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7953k extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C7953k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4475a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4388S0(true);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4475a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7954k0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C7954k0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4476a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.checkVpnStateTaskId = null;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4476a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "reply", "Lm6/E;", "a", "([B)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7955l extends Lambda implements Function1<byte[], Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f3717i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ short f3718j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7955l(long j9, short s9) {
            super(1);
            this.f3717i = j9;
            this.f3718j = s9;
        }

        /* JADX INFO: renamed from: a */
        public final void m4477a(byte[] reply) {
            Intrinsics.m19859f(reply, "reply");
            ProxyServerWrapper proxyServerWrapper = ProtectionManager.this.proxyServerWrapper;
            if (proxyServerWrapper != null) {
                proxyServerWrapper.m5331J(this.f3717i, this.f3718j, reply);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
            m4477a(bArr);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$l0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7956l0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7956l0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4408g0 = ProtectionManager.this.m4408g0(StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4408g0) {
                ProtectionManager.f3571R.debug("Can't process VPN recovery, current state is " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4408g0);
        }
    }

    /* JADX INFO: renamed from: N0.g$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7957m extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringManager.ParamsForProtection f3720e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7957m(HttpsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3720e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Enable TLS 1.3", String.valueOf(this.f3720e.getEnableTls13()));
        }
    }

    /* JADX INFO: renamed from: N0.g$m0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7958m0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7958m0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean z9 = ProtectionManager.this.m4428u0().getCause() == StateInfo.b.VpnServiceRevoked;
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!z9) {
                ProtectionManager.f3571R.debug("Pause reason is '" + protectionManager.m4428u0().getCause() + "', no needs to schedule VPN state check");
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: N0.g$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7959n extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C7959n f3722e = new C7959n();

        public C7959n() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("VPN settings", "Is empty due to the transport mode");
        }
    }

    /* JADX INFO: renamed from: N0.g$n0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7960n0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C7960n0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4480a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            if (C0173e.f493n.m640D()) {
                ProtectionManager.f3571R.debug("Third-party VPN network interface is still up, let's try the auto-recovering a little bit later");
                ProtectionManager protectionManager = ProtectionManager.this;
                protectionManager.m4391W0(protectionManager.protectionSettingsManager.mo5906C());
            } else if (LocalVpnService.INSTANCE.m10951o(ProtectionManager.this.context)) {
                ProtectionManager.f3571R.debug("No active third-party VPN network interface detected, let's recover the protection");
                ProtectionStarter.a.m4492a(ProtectionManager.this, null, 1, null);
            } else {
                ProtectionManager.f3571R.debug("VPN Service cannot be prepared, looks like VPN profile has been removed");
                ProtectionManager.this.m4399c(StateInfo.b.VpnProfileRemoved);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4480a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7961o extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C7961o f3724e = new C7961o();

        public C7961o() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("VPN settings", "");
        }
    }

    /* JADX INFO: renamed from: N0.g$o0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7962o0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public C7962o0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4410h0 = ProtectionManager.this.m4410h0(StateInfo.d.Stopped, StateInfo.d.Paused);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4410h0) {
                ProtectionManager.f3571R.info("Can't process the 'restart' request, current state: " + protectionManager.m4428u0());
            }
            return Boolean.valueOf(zM4410h0);
        }
    }

    /* JADX INFO: renamed from: N0.g$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7963p extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3726e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7963p(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3726e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("VPN MTU", String.valueOf(this.f3726e.getMtu()));
        }
    }

    /* JADX INFO: renamed from: N0.g$p0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7964p0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public C7964p0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4482a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.pauseAutoResumeTrigger.m4302d();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4482a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7965q extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3728e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7965q(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3728e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("PCAP writing", String.valueOf(this.f3728e.getWritePcap()));
        }
    }

    /* JADX INFO: renamed from: N0.g$q0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7966q0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StateInfo.a f3730i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref3<ProtectionFunctionalityState> f3731j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7966q0(StateInfo.a aVar, Ref3<ProtectionFunctionalityState> ref3) {
            super(1);
            this.f3730i = aVar;
            this.f3731j = ref3;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, i0.e] */
        /* JADX INFO: renamed from: a */
        public final void m4483a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.this.m4394Z0(new StateInfo(StateInfo.d.Restarting).m4499g(this.f3730i));
            this.f3731j.f16745e = ProtectionManager.this.integrationManager.mo15575t1();
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.m4394Z0(protectionManager.m4428u0().m4493a().m4502j(this.f3731j.f16745e));
            ProtectionManager.this.m4405e1();
            ProtectionManager.this.statisticsManager.m7281H();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4483a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7967r extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3732e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7967r(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3732e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("IPv4 TUN interface address", this.f3732e.getIpv4Address());
        }
    }

    /* JADX INFO: renamed from: N0.g$r0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7968r0 extends Lambda implements Function1<FlowOperationStatus, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref3<ProtectionFunctionalityState> f3734i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7968r0(Ref3<ProtectionFunctionalityState> ref3) {
            super(1);
            this.f3734i = ref3;
        }

        /* JADX INFO: renamed from: a */
        public final void m4484a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager protectionManager = ProtectionManager.this;
            protectionManager.configuration = protectionManager.m4418l0(this.f3734i.f16745e, true);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4484a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7969s extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3735e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7969s(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3735e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Force IPv4 default route", String.valueOf(this.f3735e.getForceIPv4DefaultRoute()));
        }
    }

    /* JADX INFO: renamed from: N0.g$s0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C7970s0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: N0.g$s0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3737a;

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
                f3737a = iArr;
            }
        }

        public C7970s0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            int iValueOf;
            OutboundProxy selectedOutboundProxy;
            OutboundProxy.Settings settings;
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m4399c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams = configuration2.getParamsFromOutboundProxy().getOutboundProxyParams();
            Boolean boolValueOf = (outboundProxyParams == null || (selectedOutboundProxy = outboundProxyParams.getSelectedOutboundProxy()) == null || (settings = selectedOutboundProxy.getSettings()) == null) ? null : Boolean.valueOf(settings.getFakeDnsEnabled());
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.m19854a(boolValueOf, bool)) {
                ProtectionManager.this.fakeDns = new FakeDns(0);
                ProxyUtils.setFakeDnsForOutboundProxy(ProtectionManager.this.fakeDns);
                return bool;
            }
            DnsFilteringManager.ParamsForProtection paramsForProtectionM4278l = configuration2.getParamsFromDnsFiltering();
            if (paramsForProtectionM4278l == null) {
                return bool;
            }
            if (!ProtectionManager.this.m4396a1(configuration2, paramsForProtectionM4278l)) {
                ProtectionManager.this.m4399c(StateInfo.b.DnsProxyNotStarted);
                return Boolean.FALSE;
            }
            HttpsFilteringManager.ParamsForProtection paramsForProtectionM4281o = configuration2.getParamsFromHttpsFiltering();
            if (paramsForProtectionM4281o == null) {
                return bool;
            }
            DnsProxyWrapper dnsProxyWrapper = ProtectionManager.this.dnsProxyWrapper;
            if (dnsProxyWrapper == null) {
                ProtectionManager.this.m4399c(StateInfo.b.DnsProxyIsNull);
                return Boolean.FALSE;
            }
            configuration2.m4288v(Integer.valueOf(dnsProxyWrapper.getListenPort()));
            if (paramsForProtectionM4278l.getFilterSecureDnsEnabled()) {
                int i9 = a.f3737a[paramsForProtectionM4278l.getFilterSecureDnsType().ordinal()];
                if (i9 == 1) {
                    iValueOf = 0;
                } else {
                    if (i9 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iValueOf = Integer.valueOf(dnsProxyWrapper.getListenPort());
                }
                configuration2.m4290x(iValueOf);
            }
            if (paramsForProtectionM4281o.getEchEnabled()) {
                configuration2.m4289w(Integer.valueOf(paramsForProtectionM4278l.getBlockEch() ? dnsProxyWrapper.getBlockEchListenerPort() : dnsProxyWrapper.getListenPort()));
            }
            return bool;
        }
    }

    /* JADX INFO: renamed from: N0.g$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7971t extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3738e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7971t(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3738e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Force IPv4 complex route", String.valueOf(this.f3738e.getForceIPv4ComplexRoute()));
        }
    }

    /* JADX INFO: renamed from: N0.g$t0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class t0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public t0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m4399c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            boolean zM4400c1 = ProtectionManager.this.m4400c1(configuration2);
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4400c1) {
                protectionManager.m4399c(StateInfo.b.ProxyServerNotStarted);
            }
            return Boolean.valueOf(zM4400c1);
        }
    }

    /* JADX INFO: renamed from: N0.g$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7972u extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C7972u f3740e = new C7972u();

        public C7972u() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("HTTPS filtering", "");
        }
    }

    /* JADX INFO: renamed from: N0.g$u0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class u0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public u0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4487a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 != null) {
                ProtectionManager.this.m4423p0(configuration2);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4487a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7973v extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ VpnSettingsManager.ParamsForProtection f3742e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7973v(VpnSettingsManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3742e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("IPv6 TUN interface address", this.f3742e.getIpv6Address());
        }
    }

    /* JADX INFO: renamed from: N0.g$v0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class v0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {

        /* JADX INFO: renamed from: N0.g$v0$a */
        /* JADX INFO: compiled from: ProtectionManager.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3744a;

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
                f3744a = iArr;
            }
        }

        public v0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            Configuration2 configuration2 = ProtectionManager.this.configuration;
            if (configuration2 == null) {
                ProtectionManager.this.m4399c(StateInfo.b.ConfigurationIsNull);
                return Boolean.FALSE;
            }
            ProtectionManager.this.m4384O0(configuration2);
            RoutingMode routingMode = configuration2.getParamsFromProtectionSettings().getRoutingMode();
            boolean zM4401d = true;
            boolean z9 = !Intrinsics.m19854a(Scp343.f979a.m1166e(), RootState.a.f974a);
            boolean z10 = routingMode == RoutingMode.AutoProxy && !z9;
            if ((routingMode == RoutingMode.ManualProxy && !z9 && AndroidVersion.f18740a.m21832e()) || z10) {
                ProtectionManager.this.m4399c(StateInfo.b.InappropriateRoutingMode);
                return Boolean.FALSE;
            }
            int i9 = a.f3744a[configuration2.getParamsFromProtectionSettings().getRoutingMode().ordinal()];
            if (i9 == 1) {
                ProtectionManager protectionManager = ProtectionManager.this;
                zM4401d = protectionManager.m4401d(ProtectionManager.m4330M0(protectionManager, configuration2, null, 2, null));
            } else if (i9 != 2) {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ProtectionManager protectionManager2 = ProtectionManager.this;
                zM4401d = protectionManager2.m4401d(protectionManager2.m4387R0(configuration2));
            }
            return Boolean.valueOf(zM4401d);
        }
    }

    /* JADX INFO: renamed from: N0.g$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7974w extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public static final C7974w f3745e = new C7974w();

        public C7974w() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("DNS filtering", "");
        }
    }

    /* JADX INFO: renamed from: N0.g$w0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class w0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public w0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4489a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            if (ProtectionManager.this.m4427t0()) {
                ProtectionManager.this.m4374D0();
            }
            ProtectionManager.this.m4394Z0(new StateInfo(StateInfo.d.Started).m4502j(ProtectionManager.this.m4428u0().getFunctionalityState()));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4489a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7975x extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3747e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7975x(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3747e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("DNS module enabled", String.valueOf(this.f3747e != null));
        }
    }

    /* JADX INFO: renamed from: N0.g$x0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "", "a", "(Lr2/i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class x0 extends Lambda implements Function1<FlowOperationStatus, Boolean> {
        public x0() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            boolean zM4430w0 = ProtectionManager.this.m4430w0();
            ProtectionManager protectionManager = ProtectionManager.this;
            if (!zM4430w0) {
                ProtectionManager.f3571R.info("Pause timer expired but state is " + protectionManager.m4428u0() + ", skipping auto-resume");
            }
            return Boolean.valueOf(zM4430w0);
        }
    }

    /* JADX INFO: renamed from: N0.g$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7976y extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3749e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7976y(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3749e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Automatic DNS", String.valueOf(this.f3749e.getAutomaticDns()));
        }
    }

    /* JADX INFO: renamed from: N0.g$y0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lr2/i;", "it", "Lm6/E;", "a", "(Lr2/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class y0 extends Lambda implements Function1<FlowOperationStatus, Unit> {
        public y0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4491a(FlowOperationStatus it) {
            Intrinsics.m19859f(it, "it");
            ProtectionManager.f3571R.info("Pause timer expired, auto-resuming protection");
            ProtectionStarter.a.m4492a(ProtectionManager.this, null, 1, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FlowOperationStatus flowOperationStatus) {
            m4491a(flowOperationStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: N0.g$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C7977z extends Lambda implements InterfaceC0107a<List<? extends String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager.ParamsForProtection f3751e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C7977z(DnsFilteringManager.ParamsForProtection paramsForProtection) {
            super(0);
            this.f3751e = paramsForProtection;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends String> invoke() {
            return Collections5.m22328p("Fallback disabled", String.valueOf(this.f3751e.getFallbackDisabled()));
        }
    }

    /* JADX INFO: renamed from: N0.g$z0 */
    /* JADX INFO: compiled from: ProtectionManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class z0 extends Lambda implements InterfaceC0107a<Unit> {
        public z0() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionManager.this.m4404e0();
        }
    }

    public ProtectionManager(Localization localization, Context context, Configurations configurations, ProcessInfoProvider processInfoProvider, FilteringManager filteringManager, HttpsFilteringManager httpsFilteringManager, DnsFilteringManager dnsFilteringManager, DevSettingsManager devSettingsManager, OutboundProxyManager outboundProxyManager, AppsProvider appsProvider, NotificationManager notificationManager, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, FirewallManager firewallManager, ExtensionsManager3 extensionsManager, SettingsManager settingsManager, ProtectionSettingsManager protectionSettingsManager, VpnSettingsManager vpnSettingsManager, PlusManager plusManager, AutomationManager automationManager, IntegrationManager integrationManager, RoutingManager routingManager, BatteryManager batteryManager, BrowsersManager browsersManager, Bus bus, PauseAutoResumeTrigger pauseAutoResumeTrigger, VpnSocketProtectorHolder vpnSocketProtectorHolder, InterfaceC7168a fsAdapter, JsonSerializer2 jsonSerializer, Threading threading, ConnectionIdFinderHolder connectionIdFinderHolder) {
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(processInfoProvider, "processInfoProvider");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(devSettingsManager, "devSettingsManager");
        Intrinsics.m19859f(outboundProxyManager, "outboundProxyManager");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(extensionsManager, "extensionsManager");
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics.m19859f(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(automationManager, "automationManager");
        Intrinsics.m19859f(integrationManager, "integrationManager");
        Intrinsics.m19859f(routingManager, "routingManager");
        Intrinsics.m19859f(batteryManager, "batteryManager");
        Intrinsics.m19859f(browsersManager, "browsersManager");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(pauseAutoResumeTrigger, "pauseAutoResumeTrigger");
        Intrinsics.m19859f(vpnSocketProtectorHolder, "vpnSocketProtectorHolder");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        Intrinsics.m19859f(connectionIdFinderHolder, "connectionIdFinderHolder");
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
        C7943f c7943f = new C7943f();
        this.protectionAutomatableModuleAssistant = c7943f;
        this.filteringConfigProvider = new FilteringConfigProvider(localization, fsAdapter);
        this.outboundProxyConfigProvider = new OutboundProxyConfigProvider(jsonSerializer);
        this.stateInfoSync = new Object();
        this.stateInfo = new StateInfo(StateInfo.d.Stopped);
        AsyncLoggerDecorator asyncLoggerDecorator = f3571R;
        asyncLoggerDecorator.info("Protection manager is initializing");
        bus.mo23021c(Reflection.m19809b(SupportClasses.class), false, false, true, new C7933a(this));
        bus.mo23021c(Reflection.m19809b(HttpsFilteringStateChangedEvent.class), false, false, true, new C7935b(this));
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new C7937c(this));
        bus.mo23021c(Reflection.m19809b(ConnectivityStateChanged.class), false, false, true, new C7939d(this));
        c7943f.m4466a();
        asyncLoggerDecorator.info("Protection manager is initialized");
        this.checkToRestartDelay = 2000L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ StateInfo.b m4330M0(ProtectionManager protectionManager, Configuration2 configuration2, C7577c c7577c, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            c7577c = null;
        }
        return protectionManager.m4382L0(configuration2, c7577c);
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ void m4338T0(ProtectionManager protectionManager, boolean z9, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            z9 = false;
        }
        protectionManager.m4388S0(z9);
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ Configuration2 m4357m0(ProtectionManager protectionManager, ProtectionFunctionalityState protectionFunctionalityState, boolean z9, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            z9 = false;
        }
        return protectionManager.m4418l0(protectionFunctionalityState, z9);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m4371A0(TablePrinterPackager tablePrinterPackager, HttpsFilteringManager.ParamsForProtection paramsForProtection) {
        tablePrinterPackager.m7508i(C7972u.f3740e);
        tablePrinterPackager.m7508i(new E(paramsForProtection));
        if (paramsForProtection == null) {
            return;
        }
        tablePrinterPackager.m7508i(new N(paramsForProtection));
        tablePrinterPackager.m7508i(new O(paramsForProtection));
        tablePrinterPackager.m7508i(new P(paramsForProtection));
        tablePrinterPackager.m7508i(new Q(paramsForProtection));
        tablePrinterPackager.m7508i(new R(paramsForProtection));
        tablePrinterPackager.m7508i(new S(paramsForProtection));
        tablePrinterPackager.m7508i(new T(paramsForProtection));
        tablePrinterPackager.m7508i(new C7957m(paramsForProtection));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m4372B0(TablePrinterPackager tablePrinterPackager, VpnSettingsManager.ParamsForProtection paramsForProtection) {
        if (paramsForProtection == null) {
            tablePrinterPackager.m7508i(C7959n.f3722e);
            return;
        }
        tablePrinterPackager.m7508i(C7961o.f3724e);
        tablePrinterPackager.m7508i(new C7963p(paramsForProtection));
        tablePrinterPackager.m7508i(new C7965q(paramsForProtection));
        tablePrinterPackager.m7508i(new C7967r(paramsForProtection));
        tablePrinterPackager.m7508i(new C7969s(paramsForProtection));
        tablePrinterPackager.m7508i(new C7971t(paramsForProtection));
        tablePrinterPackager.m7508i(new C7973v(paramsForProtection));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m4373C0(TablePrinterPackager tablePrinterPackager, DnsFilteringManager.ParamsForProtection paramsForProtection) {
        tablePrinterPackager.m7508i(C7974w.f3745e);
        tablePrinterPackager.m7508i(new C7975x(paramsForProtection));
        if (paramsForProtection == null) {
            return;
        }
        tablePrinterPackager.m7508i(new C7976y(paramsForProtection));
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "Upstreams", paramsForProtection.m25514D());
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "Bootstrap upstreams", paramsForProtection.m25523g());
        tablePrinterPackager.m7508i(new C7977z(paramsForProtection));
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "Fallback upstreams", paramsForProtection.m25535s());
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "Fallback domains", paramsForProtection.m25534r());
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "System upstreams with vpn interface", paramsForProtection.m25511A());
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "System upstreams without vpn interface", paramsForProtection.m25512B());
        tablePrinterPackager.m7508i(new A(paramsForProtection));
        tablePrinterPackager.m7508i(new B(paramsForProtection));
        List<FilterParams> listM25536t = paramsForProtection.m25536t();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM25536t, 10));
        Iterator<T> it = listM25536t.iterator();
        while (it.hasNext()) {
            arrayList.add(m4419l1((FilterParams) it.next()));
        }
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "Filter parameters", arrayList);
        tablePrinterPackager.m7508i(new C(paramsForProtection));
        tablePrinterPackager.m7508i(new D(paramsForProtection));
        tablePrinterPackager.m7508i(new F(paramsForProtection));
        tablePrinterPackager.m7508i(new G(paramsForProtection));
        tablePrinterPackager.m7508i(new H(paramsForProtection));
        tablePrinterPackager.m7508i(new I(paramsForProtection));
        tablePrinterPackager.m7508i(new J(paramsForProtection));
        tablePrinterPackager.m7508i(new K(paramsForProtection));
        tablePrinterPackager.m7508i(new L(paramsForProtection));
        tablePrinterPackager.m7508i(new M(paramsForProtection));
        TablePrinterPackagerExtensions.m15002a(tablePrinterPackager, "Outbound proxy upstreams", paramsForProtection.m25541y());
    }

    /* JADX INFO: renamed from: D0 */
    public final void m4374D0() {
        if (m4428u0().getAction() == StateInfo.a.NotifyAboutAppliedSettings) {
            NotificationManager.m231N(this.notificationManager, C5315j.f12632U0, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m4375E0(HttpsFilteringStateChangedEvent event) {
        m4390V0();
    }

    /* JADX INFO: renamed from: F0 */
    public final void m4376F0(ConnectivityStateChanged event) {
        f3571R.info("Request 'check settings after the connectivity changed' received");
        this.flowKeeper.m23703f("Check settings after the connectivity changed", p524r2.Function1.m23716a(new U()), p524r2.Function1.m23717b(new V(event)));
    }

    /* JADX INFO: renamed from: G0 */
    public final void m4377G0(StorageChanged event) {
        m4385P0(event);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m4378H0(SupportClasses event) {
        f3571R.info("Event 'VPN service status changed' received: " + event);
        if (C7945g.f3689a[event.getState().ordinal()] == 1) {
            this.flowKeeper.m23703f("React to 'VPN service stopped' action", p524r2.Function1.m23716a(new W()), p524r2.Function1.m23717b(new X(event, this)));
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m4379I0(StateInfo.c reason) {
        Intrinsics.m19859f(reason, "reason");
        f3571R.info("Request 'pause' received");
        this.flowKeeper.m23701d("pause", p524r2.Function1.m23716a(new Y()), p524r2.Function1.m23717b(new Z()), p524r2.Function1.m23717b(new C7934a0(reason)));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m4380J0(StateInfo.b cause) {
        f3571R.info("Request 'pause with auto recovering or stop' received");
        this.flowKeeper.m23703f("Pause with auto recovering or stop", p524r2.Function1.m23716a(new C7936b0(cause)), p524r2.Function1.m23716a(new C7938c0()), p524r2.Function1.m23717b(new C7940d0()), p524r2.Function1.m23717b(new C7942e0(cause)));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m4381K0() {
        PauseDuration pauseDurationMo6451f0 = this.settingsManager.mo6451f0();
        f3571R.info("Request 'pause for duration' received, duration: " + pauseDurationMo6451f0);
        this.flowKeeper.m23701d("pause for duration", p524r2.Function1.m23716a(new C7944f0()), p524r2.Function1.m23717b(new C7946g0()), p524r2.Function1.m23717b(new C7948h0(pauseDurationMo6451f0)));
    }

    /* JADX INFO: renamed from: L0 */
    public final StateInfo.b m4382L0(Configuration2 configuration, C7577c<Context> startContextHolder) {
        AsyncLoggerDecorator asyncLoggerDecorator = f3571R;
        asyncLoggerDecorator.info("Request 'prepare and start the VPN service' received");
        VpnSettingsManager.ParamsForProtection paramsForProtectionM4285s = configuration.getParamsFromVpnSettings();
        if (paramsForProtectionM4285s == null) {
            return StateInfo.b.VpnConfigurationIsNull;
        }
        VpnPrepareState vpnPrepareStateM4383N0 = m4383N0(startContextHolder);
        this.bus.mo23020b(Reflection.m19809b(VpnPrepareState.class), vpnPrepareStateM4383N0);
        if (vpnPrepareStateM4383N0 != VpnPrepareState.Success) {
            return StateInfo.b.INSTANCE.m4503a(vpnPrepareStateM4383N0);
        }
        if (m4402d0() == SupportClasses.b.Started && !m4407f1()) {
            return StateInfo.b.VpnServiceNotStopped;
        }
        Object objM4398b1 = m4398b1();
        if (objM4398b1 == null) {
            return StateInfo.b.VpnServiceNotCreated;
        }
        if (!(objM4398b1 instanceof SupportClasses)) {
            if (!(objM4398b1 instanceof SupportClasses4) || m4392X0(configuration, paramsForProtectionM4285s)) {
                return StateInfo.b.NoCause;
            }
            asyncLoggerDecorator.error("Configuration sent to the VPN service but it hasn't been started");
            return StateInfo.b.VpnServiceNotStarted;
        }
        int i9 = C7945g.f3689a[((SupportClasses) objM4398b1).getState().ordinal()];
        if (i9 == 1) {
            return StateInfo.b.VpnServiceStoppedDuringStart;
        }
        if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        StateInfo.b bVar = StateInfo.b.VpnServiceNotStopped;
        asyncLoggerDecorator.error("The VPN service should have stopped on the previous step");
        return bVar;
    }

    /* JADX INFO: renamed from: N0 */
    public final VpnPrepareState m4383N0(C7577c<Context> startContextHolder) {
        Context contextM26201a;
        AsyncLoggerDecorator asyncLoggerDecorator = f3571R;
        asyncLoggerDecorator.info("Request 'prepare VPN' received");
        if (LocalVpnService.INSTANCE.m10951o(this.context)) {
            VpnPrepareState vpnPrepareState = VpnPrepareState.Success;
            asyncLoggerDecorator.info("Local VPN is already prepared");
            return vpnPrepareState;
        }
        try {
            VpnPrepareActivity.Companion c4214a = VpnPrepareActivity.INSTANCE;
            if (startContextHolder == null || (contextM26201a = startContextHolder.m26201a()) == null) {
                contextM26201a = this.context;
            }
            c4214a.m11878a(contextM26201a, this.bus);
            return VpnPrepareState.Success;
        } catch (VpnNotPreparedException e9) {
            f3571R.warn("VPN is not prepared", e9);
            return VpnPrepareState.INSTANCE.m4505a(e9.getErrorType());
        } catch (Exception e10) {
            f3571R.error("Error occurred while VPN preparing", e10);
            return VpnPrepareState.Fail;
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final void m4384O0(Configuration2 configuration2) {
        TablePrinterPackager2.m7509a(Collections5.m22328p("Name", "Value"), new C7950i0(f3571R), new C7952j0(configuration2));
    }

    /* JADX INFO: renamed from: P0 */
    public final void m4385P0(StorageChanged event) {
        StringBuilder sb;
        AsyncLoggerDecorator asyncLoggerDecorator = f3571R;
        asyncLoggerDecorator.info("Event 'storage state changed' received, key: " + event.getStorageKey().getValue());
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 == null) {
            asyncLoggerDecorator.info("Unknown storage key: " + event.getStorageKey().getValue());
            return;
        }
        if (m4408g0(StateInfo.d.Stopped, StateInfo.d.Paused)) {
            asyncLoggerDecorator.info("Don't need to process the 'storage state changed' event, the Protection manager state is 'Stopped', restart is not needed");
            return;
        }
        switch (C7945g.f3692d[storageKey2.ordinal()]) {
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
                m4390V0();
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
    public final void m4386Q0() {
        f3571R.info("Request 'recovery VPN after revocation or reschedule recovery' received");
        this.flowKeeper.m23703f("Recovery VPN after revocation or reschedule recovery", p524r2.Function1.m23717b(new C7954k0()), p524r2.Function1.m23716a(new C7956l0()), p524r2.Function1.m23716a(new C7958m0()), p524r2.Function1.m23717b(new C7960n0()));
    }

    /* JADX INFO: renamed from: R0 */
    public final StateInfo.b m4387R0(Configuration2 configuration) {
        f3571R.info("Request 'reset and configure system routes' received");
        return this.routingManager.m10180p(configuration.getParamsFromRouting().getStrategy(), configuration.getExcludedApps(), configuration.m4276j(), configuration.getParamsFromProtectionSettings().m5918a(), configuration.getParamsFromProtectionSettings().m5919b(), configuration.getBypassQuicPackageExclusions()) ? StateInfo.b.NoCause : StateInfo.b.SystemRoutesNotConfigured;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m4388S0(boolean notifySettingsApplied) {
        f3571R.info("Request 'restart' received");
        StateInfo.a aVar = notifySettingsApplied ? StateInfo.a.NotifyAboutAppliedSettings : StateInfo.a.None;
        Ref3 ref3 = new Ref3();
        this.flowKeeper.m23701d("restart", p524r2.Function1.m23716a(new C7962o0()), p524r2.Function1.m23717b(new C7964p0()), p524r2.Function1.m23717b(new C7966q0(aVar, ref3)), p524r2.Function1.m23717b(new C7968r0(ref3)), p524r2.Function1.m23716a(new C7970s0()), p524r2.Function1.m23716a(new t0()), p524r2.Function1.m23717b(new u0()), p524r2.Function1.m23716a(new v0()), p524r2.Function1.m23717b(new w0()));
    }

    /* JADX INFO: renamed from: U0 */
    public final void m4389U0() {
        f3571R.info("Request 'resume from timed pause if actual' received");
        this.flowKeeper.m23703f("pause auto-resume", p524r2.Function1.m23716a(new x0()), p524r2.Function1.m23717b(new y0()));
    }

    /* JADX INFO: renamed from: V0 */
    public final void m4390V0() {
        ScheduledWork scheduledWork = this.checkToRestartTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.checkToRestartTaskId = this.threading.getBackground().mo22950d(this.checkToRestartDelay, new z0());
    }

    /* JADX INFO: renamed from: W0 */
    public final void m4391W0(long delay) {
        if (this.checkVpnStateTaskId != null) {
            f3571R.debug("Task to check VPN and start has been scheduled previously, let's do nothing");
            return;
        }
        f3571R.info("Scheduling VPN recovery from revocation with delay " + delay);
        this.checkVpnStateTaskId = this.threading.getBackground().mo22950d(delay, new A0());
    }

    /* JADX INFO: renamed from: X0 */
    public final boolean m4392X0(Configuration2 configuration, VpnSettingsManager.ParamsForProtection vpnServiceSettings) {
        ProxyServerWrapper proxyServerWrapper = this.proxyServerWrapper;
        if (proxyServerWrapper == null) {
            f3571R.error("Current proxy server is unavailable");
            return false;
        }
        SupportClasses supportClasses = (SupportClasses) ChannelExtensions.m23033a(this.bus, this.threading.getBackground(), 60000L, new KClass[]{Reflection.m19809b(SupportClasses.class)}, (496 & 16) != 0 ? null : "Start sending the local VPN service configuration", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new B0(configuration, proxyServerWrapper, vpnServiceSettings));
        return (supportClasses != null ? supportClasses.getState() : null) == SupportClasses.b.Started;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m4393Y0(StateInfo stateInfo) {
        int i9 = C7945g.f3693e[stateInfo.getState().ordinal()];
        boolean z9 = true;
        if (i9 == 1 || i9 == 2 || i9 == 3) {
            ProtectionSettingsManager protectionSettingsManager = this.protectionSettingsManager;
            if (stateInfo.getState() != StateInfo.d.Started) {
                boolean zM4430w0 = m4430w0();
                f3571R.info("Saved the 'last time protection enabled' state: " + zM4430w0);
                if (!zM4430w0) {
                    z9 = false;
                }
            }
            protectionSettingsManager.mo5909V0(z9);
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m4394Z0(StateInfo stateInfo) {
        synchronized (this.stateInfoSync) {
            f3571R.info("State changed, old: " + this.stateInfo + ", new: " + stateInfo);
            this.stateInfo = stateInfo;
            m4393Y0(stateInfo);
            this.bus.mo23020b(Reflection.m19809b(StateInfo.class), stateInfo);
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p502z2.DnsProtectionStateProvider
    /* JADX INFO: renamed from: a */
    public boolean mo4395a() {
        return this.dnsProxyWrapper != null;
    }

    /* JADX INFO: renamed from: a1 */
    public final boolean m4396a1(Configuration2 configuration, DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering) {
        f3571R.info("Request 'start DNS proxy' received");
        DnsProxyWrapper dnsProxyWrapper = new DnsProxyWrapper(this.context, paramsFromDnsFiltering, configuration.getOutboundProxyConfiguration(), configuration.getActiveIPv6InterfaceExists(), this.filteringLogManager, this.statisticsManager, configuration.getParamsFromProtectionSettings().getRoutingMode());
        this.dnsProxyWrapper = dnsProxyWrapper;
        return dnsProxyWrapper.m5061N();
    }

    @Override // p118N0.ProtectionStarter
    /* JADX INFO: renamed from: b */
    public void mo4397b(C7577c<Context> startContextHolder) {
        f3571R.info("Request 'start' received");
        Ref3 ref3 = new Ref3();
        this.flowKeeper.m23703f("start", p524r2.Function1.m23716a(new C0()), p524r2.Function1.m23717b(new D0()), p524r2.Function1.m23717b(new E0(ref3)), p524r2.Function1.m23717b(new F0(ref3)), p524r2.Function1.m23716a(new G0()), p524r2.Function1.m23716a(new H0()), p524r2.Function1.m23717b(new I0()), p524r2.Function1.m23716a(new J0(startContextHolder)), p524r2.Function1.m23717b(new K0()));
    }

    /* JADX INFO: renamed from: b1 */
    public final Object m4398b1() {
        return ChannelExtensions.m23033a(this.bus, this.threading.getBackground(), 60000L, new KClass[]{Reflection.m19809b(SupportClasses.class), Reflection.m19809b(SupportClasses4.class)}, (496 & 16) != 0 ? null : "Start launching the local VPN service", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new L0());
    }

    /* JADX INFO: renamed from: c */
    public final void m4399c(StateInfo.b cause) {
        f3571R.info("Request 'abort' received, the cause: " + cause + ", current state info: " + m4428u0());
        m4405e1();
        this.statisticsManager.m7281H();
        m4394Z0(new StateInfo(StateInfo.d.Stopped).m4500h(cause));
        this.integrationManager.mo15575t1();
    }

    /* JADX INFO: renamed from: c1 */
    public final boolean m4400c1(Configuration2 configuration) {
        f3571R.info("Request 'start a proxy server' received");
        Context context = this.context;
        RoutingMode routingMode = configuration.getParamsFromProtectionSettings().getRoutingMode();
        IPv6RoutingStrategy strategy = configuration.getParamsFromRouting().getStrategy();
        ConnectionsManager connectionsManagerM4269c = configuration.getConnectionsManager();
        ProcessInfoProvider processInfoProvider = this.processInfoProvider;
        BrowsersManager browsersManager = this.browsersManager;
        ProxyServerConfig proxyServerConfigM4422o0 = m4422o0(configuration);
        HttpsFilteringManager.ParamsForProtection paramsForProtectionM4281o = configuration.getParamsFromHttpsFiltering();
        ProxyServerWrapper proxyServerWrapper = new ProxyServerWrapper(context, routingMode, strategy, connectionsManagerM4269c, processInfoProvider, browsersManager, proxyServerConfigM4422o0, paramsForProtectionM4281o != null ? paramsForProtectionM4281o.getHttpsFilteringState() : null, configuration.getPermissionsChecker(), this.filteringLogManager, this.statisticsManager, this.firewallManager, this.routingManager, this.batteryManager, this, this.vpnSocketProtectorHolder, this.connectionIdFinderHolder, this.threading);
        this.proxyServerWrapper = proxyServerWrapper;
        InetSocketAddress inetSocketAddressM4424q0 = m4424q0(configuration.getParamsFromProtectionSettings().getRoutingMode(), configuration.getParamsFromProtectionSettings().getProxyPort());
        if (inetSocketAddressM4424q0 == null) {
            return false;
        }
        return proxyServerWrapper.m5332N(inetSocketAddressM4424q0);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m4401d(StateInfo.b bVar) {
        if (bVar == StateInfo.b.NoCause) {
            return true;
        }
        m4399c(bVar);
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public final SupportClasses.b m4402d0() {
        SupportClasses supportClasses = (SupportClasses) ChannelExtensions.m23033a(this.bus, this.threading.getBackground(), 50L, new KClass[]{Reflection.m19809b(SupportClasses.class)}, (496 & 16) != 0 ? null : "Start asking the local VPN service is working or not", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C7947h());
        if (supportClasses != null) {
            return supportClasses.getState();
        }
        return null;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m4403d1() {
        f3571R.info("Request 'stop' received");
        this.flowKeeper.m23701d("stop", p524r2.Function1.m23716a(new M0()), p524r2.Function1.m23717b(new N0()), p524r2.Function1.m23717b(new O0()));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4404e0() {
        f3571R.info("Request 'check the current configuration to restart' received");
        this.flowKeeper.m23703f("Check the current configuration to restart", p524r2.Function1.m23716a(new C7949i()), p524r2.Function1.m23716a(new C7951j()), p524r2.Function1.m23717b(new C7953k()));
    }

    /* JADX INFO: renamed from: e1 */
    public final void m4405e1() {
        ProtectionSettingsManager.ParamsForProtection paramsForProtectionM4283q;
        DnsProxyWrapper dnsProxyWrapper = this.dnsProxyWrapper;
        if (dnsProxyWrapper != null) {
            CloseableExtensions.m84a(dnsProxyWrapper);
        }
        this.dnsProxyWrapper = null;
        ProxyServerWrapper proxyServerWrapper = this.proxyServerWrapper;
        if (proxyServerWrapper != null) {
            CloseableExtensions.m84a(proxyServerWrapper);
        }
        this.proxyServerWrapper = null;
        ProxyUtils.setFakeDnsForOutboundProxy(null);
        FakeDns fakeDns = this.fakeDns;
        if (fakeDns != null) {
            CloseableExtensions.m84a(fakeDns);
        }
        this.fakeDns = null;
        Configuration2 configuration2 = this.configuration;
        RoutingMode routingMode = (configuration2 == null || (paramsForProtectionM4283q = configuration2.getParamsFromProtectionSettings()) == null) ? null : paramsForProtectionM4283q.getRoutingMode();
        int i9 = routingMode == null ? -1 : C7945g.f3690b[routingMode.ordinal()];
        if (i9 == 1) {
            m4407f1();
        } else if (i9 == 2) {
            this.routingManager.m10181q();
        }
        this.configuration = null;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m4406f0() {
        AsyncLoggerDecorator asyncLoggerDecorator = f3571R;
        asyncLoggerDecorator.info("Request 'check the restart is needed' received");
        Configuration2 configuration2 = this.configuration;
        if (configuration2 == null) {
            asyncLoggerDecorator.info("The current configuration is null, let's restart the protection");
            return true;
        }
        asyncLoggerDecorator.info("Let's create a new configuration to compare with the existing one");
        Configuration2 configuration2M4357m0 = m4357m0(this, configuration2.getFunctionalityState(), false, 2, null);
        m4423p0(configuration2M4357m0);
        asyncLoggerDecorator.info("The new configuration is created, let's compare with the existing one");
        boolean zM19854a = true ^ Intrinsics.m19854a(configuration2, configuration2M4357m0);
        if (zM19854a) {
            List listM22315c = CollectionsJVM.m22315c();
            if (configuration2.getActiveIPv6InterfaceExists() != configuration2M4357m0.getActiveIPv6InterfaceExists()) {
                listM22315c.add("activeIPv6InterfaceExists");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromDnsFiltering(), configuration2M4357m0.getParamsFromDnsFiltering())) {
                listM22315c.add("paramsFromDnsFiltering");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromFiltering(), configuration2M4357m0.getParamsFromFiltering())) {
                listM22315c.add("paramsFromFiltering");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromProtectionSettings(), configuration2M4357m0.getParamsFromProtectionSettings())) {
                listM22315c.add("paramsFromProtectionSettings");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromVpnSettings(), configuration2M4357m0.getParamsFromVpnSettings())) {
                listM22315c.add("paramsFromVpnSettings");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromExtensions(), configuration2M4357m0.getParamsFromExtensions())) {
                listM22315c.add("paramsFromExtensions");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromOutboundProxy(), configuration2M4357m0.getParamsFromOutboundProxy())) {
                listM22315c.add("paramsFromOutboundProxy");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromHttpsFiltering(), configuration2M4357m0.getParamsFromHttpsFiltering())) {
                listM22315c.add("paramsFromHttpsFiltering");
            }
            if (!Intrinsics.m19854a(configuration2.getParamsFromRouting(), configuration2M4357m0.getParamsFromRouting())) {
                listM22315c.add("paramsFromRouting");
            }
            if (!Intrinsics.m19854a(configuration2.getFunctionalityState(), configuration2M4357m0.getFunctionalityState())) {
                listM22315c.add("functionalityState");
            }
            if (configuration2.getFullFunctionalityAvailable() != configuration2M4357m0.getFullFunctionalityAvailable()) {
                listM22315c.add("fullFunctionalityAvailable");
            }
            if (!Intrinsics.m19854a(configuration2.getPermissionsChecker(), configuration2M4357m0.getPermissionsChecker())) {
                listM22315c.add("permissionsChecker");
            }
            if (!Intrinsics.m19854a(configuration2.getExcludedApps(), configuration2M4357m0.getExcludedApps())) {
                listM22315c.add("excludedApps");
            }
            if (!Intrinsics.m19854a(configuration2.getBypassQuicPackageExclusions(), configuration2M4357m0.getBypassQuicPackageExclusions())) {
                listM22315c.add("bypassQuicPackageExclusions");
            }
            if (!Intrinsics.m19854a(configuration2.m4276j(), configuration2M4357m0.m4276j())) {
                listM22315c.add("networkRules");
            }
            asyncLoggerDecorator.info("The fields differ in the configurations: " + _Collections.m21932v0(CollectionsJVM.m22313a(listM22315c), ", ", null, null, 0, null, null, 62, null));
        }
        return zM19854a;
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m4407f1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SupportClasses supportClasses = (SupportClasses) ChannelExtensions.m23033a(this.bus, this.threading.getBackground(), 60000L, new KClass[]{Reflection.m19809b(SupportClasses.class)}, (496 & 16) != 0 ? null : "Start terminating the local VPN service " + jCurrentTimeMillis, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new P0());
        f3571R.info("stopLocalVpnServiceSync koko 12");
        return (supportClasses != null ? supportClasses.getState() : null) == SupportClasses.b.Stopped;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m4408g0(StateInfo.d... states) {
        return _Arrays.m22164D(states, m4428u0().getState());
    }

    /* JADX INFO: renamed from: g1 */
    public final void m4409g1() throws InterruptedException {
        AsyncLoggerDecorator asyncLoggerDecorator = f3571R;
        asyncLoggerDecorator.info("Request 'stop synchronously' received, current state info: " + m4428u0());
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.flowKeeper.m23701d("stop", p524r2.Function1.m23716a(new Q0(countDownLatch)), p524r2.Function1.m23717b(new R0()), p524r2.Function1.m23717b(new S0(countDownLatch)));
        countDownLatch.await(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, TimeUnit.MILLISECONDS);
        asyncLoggerDecorator.info("Request 'stop synchronously' is finished to process, the protection has been stopped: " + (countDownLatch.getCount() == 0));
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m4410h0(StateInfo.d... states) {
        return !_Arrays.m22164D(states, m4428u0().getState());
    }

    /* JADX INFO: renamed from: h1 */
    public final String m4411h1(List<String> list) {
        return _Collections.m21932v0(StringListExtensions.m113b(list), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: i0 */
    public final ExcludedApps m4412i0(List<String> installedPackageNames) {
        List<String> listM80c = CharSequenceExtensions.m80c(this.protectionSettingsManager.mo5913p());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM80c) {
            if (installedPackageNames.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return new ExcludedApps(arrayList, this.context);
    }

    /* JADX INFO: renamed from: i1 */
    public final ProxyServerConfig.HttpsFiltering.Mode m4413i1(HttpsFilteringMode httpsFilteringMode) {
        int i9 = C7945g.f3691c[httpsFilteringMode.ordinal()];
        if (i9 == 1) {
            return ProxyServerConfig.HttpsFiltering.Mode.WHITELIST;
        }
        if (i9 == 2) {
            return ProxyServerConfig.HttpsFiltering.Mode.BLACKLIST;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j0 */
    public final ExcludedApps m4414j0(Map<Integer, FilteringPermissionsBundle> filteringPermissions, boolean collectiveWorkInIntegration) {
        List<String> listM80c = CharSequenceExtensions.m80c(this.protectionSettingsManager.mo5907K());
        listM80c.add(this.configurations.getAppPackageName());
        if (collectiveWorkInIntegration) {
            listM80c.add("com.adguard.vpn");
        }
        Collection<FilteringPermissionsBundle> collectionValues = filteringPermissions.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics.m19854a(((FilteringPermissionsBundle) obj).getFilterTraffic(), Boolean.FALSE)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList2, ((FilteringPermissionsBundle) it.next()).m22499d());
        }
        listM80c.addAll(arrayList2);
        if (AndroidVersion.f18740a.m21833f()) {
            listM80c.remove("com.android.providers.downloads");
            listM80c.remove("com.android.providers.downloads.ui");
            listM80c.remove("com.coloros.providers.downloads.ui");
        }
        return new ExcludedApps(listM80c, this.context);
    }

    /* JADX INFO: renamed from: j1 */
    public final List<String> m4415j1(ExcludedApps excludedApps) {
        Map<String, Integer> mapM7306a = excludedApps.m7306a();
        ArrayList arrayList = new ArrayList(mapM7306a.size());
        for (Map.Entry<String, Integer> entry : mapM7306a.entrySet()) {
            String key = entry.getKey();
            arrayList.add("name=[" + ((Object) key) + "], uid=[" + entry.getValue() + "]");
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k0 */
    public final List<NetworkRule> m4416k0(RoutingMode routingMode) {
        Integer numM5330B;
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
        if (proxyServerWrapper != null && (numM5330B = proxyServerWrapper.m5330B()) != null) {
            int iIntValue2 = numM5330B.intValue();
            for (PortRange portRange2 : this.protectionSettingsManager.mo5911j()) {
                NetworkRule.a aVar2 = NetworkRule.a.Redirect;
                MutableCollections.m22341C(arrayList, Collections5.m22330r(new NetworkRule(aVar2, Protocol.TCP, null, portRange2, "127.0.0.1", iIntValue2), routingMode == RoutingMode.LocalVpn ? new NetworkRule(aVar2, Protocol.IQUIC, null, portRange2, "127.0.0.1", iIntValue2) : null));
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
        return _Collections.m21907c0(arrayList);
    }

    /* JADX INFO: renamed from: k1 */
    public final String m4417k1(HttpsFilteringState httpsFilteringState) {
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
    public final Configuration2 m4418l0(ProtectionFunctionalityState functionalityState, boolean populateRules) {
        HttpsFilteringState httpsFilteringState;
        f3571R.info("Request 'create a configuration partially' received");
        boolean zM654w = C0173e.f493n.m654w(this.context);
        boolean z9 = false;
        Boolean boolValueOf = null;
        List listM15327a = ManagedAppsProvider.a.m15327a(this.appsProvider, false, 1, null);
        Map<Integer, FilteringPermissionsBundle> mapMo10491h1 = this.filteringManager.mo10491h1();
        boolean zM1668a = PlusStateExtensions.m1668a(PlusManager.b.m1113a(this.plusManager, null, null, 3, null));
        OutboundProxyManager.ParamsForProtection paramsForProtectionMo520b = this.outboundProxyManager.mo520b(functionalityState != null && functionalityState.getIntegrationEnabled());
        OutboundProxy outboundProxyM4713c = (functionalityState != null && functionalityState.getIntegrationEnabled() && functionalityState.getWorkState() == WorkState.CollectiveWork) ? this.outboundProxyConfigProvider.m4713c(functionalityState.getProxyPort(), functionalityState.getProxyUsername(), functionalityState.getProxyPassword()) : m4420m1(paramsForProtectionMo520b.getOutboundProxyParams());
        ProtectionSettingsManager.ParamsForProtection paramsForProtectionMo5910e0 = this.protectionSettingsManager.mo5910e0();
        HttpsFilteringManager.ParamsForProtection paramsForProtectionMo1985e0 = this.httpsFilteringManager.mo1985e0();
        boolean httpsFilteringEnabled = (paramsForProtectionMo1985e0 == null || (httpsFilteringState = paramsForProtectionMo1985e0.getHttpsFilteringState()) == null) ? false : httpsFilteringState.getHttpsFilteringEnabled();
        boolean http3FilteringEnabled = paramsForProtectionMo1985e0 != null ? paramsForProtectionMo1985e0.getHttp3FilteringEnabled() : false;
        int i9 = C7945g.f3690b[paramsForProtectionMo5910e0.getRoutingMode().ordinal()];
        if (i9 != 1) {
            if (i9 == 2) {
                Scp343 scp343 = Scp343.f979a;
                boolValueOf = Boolean.valueOf(!Intrinsics.m19854a(scp343.m1166e(), RootState.a.f974a) && scp343.m1167f());
            } else {
                if (i9 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (AndroidVersion.f18740a.m21832e()) {
                    Scp343 scp344 = Scp343.f979a;
                    boolValueOf = Boolean.valueOf(!Intrinsics.m19854a(scp344.m1166e(), RootState.a.f974a) && scp344.m1167f());
                }
            }
        }
        FilteringManager.ParamsForProtection paramsForProtectionMo10502y1 = populateRules ? this.filteringManager.mo10502y1(zM1668a) : this.filteringManager.mo10485b(zM1668a);
        DnsFilteringManager.ParamsForProtection paramsForProtectionMo25491O1 = this.dnsFilteringManager.mo25491O1(paramsForProtectionMo5910e0.getIpv6FilteringEnabled(), httpsFilteringEnabled, http3FilteringEnabled);
        VpnSettingsManager.ParamsForProtection paramsForProtectionMo14802z1 = this.vpnSettingsManager.mo14802z1(paramsForProtectionMo5910e0.getRoutingMode());
        ExtensionsManager3.ParamsForProtection paramsForProtectionMo36b = this.extensionsManager.mo36b(zM1668a);
        RoutingManager.ParamsForProtection paramsForProtectionM10171g = this.routingManager.m10171g(zM654w, paramsForProtectionMo5910e0.getIpv6FilteringEnabled(), paramsForProtectionMo5910e0.getRoutingMode());
        PermissionsChecker permissionsChecker = new PermissionsChecker(listM15327a, mapMo10491h1, paramsForProtectionMo520b.m524b(), this.browsersManager, zM1668a, this.httpsFilteringManager.mo1986x0());
        if (functionalityState != null && functionalityState.getIntegrationEnabled()) {
            z9 = true;
        }
        ExcludedApps excludedAppsM4414j0 = m4414j0(mapMo10491h1, z9);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM15327a, 10));
        Iterator it = listM15327a.iterator();
        while (it.hasNext()) {
            arrayList.add(((AppsProvider.d) it.next()).getPackageName());
        }
        return new Configuration2(zM654w, paramsForProtectionMo25491O1, paramsForProtectionMo10502y1, paramsForProtectionMo5910e0, paramsForProtectionMo14802z1, paramsForProtectionMo36b, paramsForProtectionMo520b, paramsForProtectionMo1985e0, paramsForProtectionM10171g, functionalityState, zM1668a, permissionsChecker, excludedAppsM4414j0, m4412i0(arrayList), new ConnectionsManager(this.context, boolValueOf), outboundProxyM4713c);
    }

    /* JADX INFO: renamed from: l1 */
    public final String m4419l1(FilterParams filterParams) {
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
    public final OutboundProxy m4420m1(OutboundProxyManager.ParamsForProtection.OutboundProxyParams outboundProxyParams) {
        if ((outboundProxyParams != null ? outboundProxyParams.getSelectedOutboundProxy() : null) == null) {
            return null;
        }
        if (outboundProxyParams.getSelectedOutboundProxy().getOrbotIntegration()) {
            this.outboundProxyManager.mo519J1();
        }
        return outboundProxyParams.getSelectedOutboundProxy();
    }

    /* JADX INFO: renamed from: n0 */
    public final ProxyServerConfig.HttpsFiltering m4421n0(Configuration2 configuration) {
        CertKeyPair intermediateCertKeyPair;
        CertKeyPair certKeyPair;
        HttpsFilteringManager.ParamsForProtection paramsForProtectionM4281o = configuration.getParamsFromHttpsFiltering();
        if (paramsForProtectionM4281o == null || !paramsForProtectionM4281o.getHttpsFilteringState().m2053c()) {
            return null;
        }
        ProxyServerConfig.HttpsFiltering httpsFiltering = new ProxyServerConfig.HttpsFiltering();
        CertificateInfo certificateInfo = paramsForProtectionM4281o.getHttpsFilteringState().getCertificateInfo();
        if (certificateInfo != null && (certKeyPair = certificateInfo.getCertKeyPair()) != null) {
            httpsFiltering.setRootCertificate(certKeyPair.m1943a());
            httpsFiltering.setRootCertificateKey(certKeyPair.m1945c());
        }
        CertificateInfo certificateInfo2 = paramsForProtectionM4281o.getHttpsFilteringState().getCertificateInfo();
        if (certificateInfo2 != null && (intermediateCertKeyPair = certificateInfo2.getIntermediateCertKeyPair()) != null) {
            CertKeyPair certKeyPair2 = paramsForProtectionM4281o.getHttpsFilteringState().m2055e() ? intermediateCertKeyPair : null;
            if (certKeyPair2 != null) {
                httpsFiltering.setSecondaryCertificate(certKeyPair2.m1943a());
                httpsFiltering.setSecondaryCertificateKey(certKeyPair2.m1945c());
            }
        }
        httpsFiltering.setMode(m4413i1(paramsForProtectionM4281o.getHttpsFilteringMode()));
        int i9 = C7945g.f3691c[paramsForProtectionM4281o.getHttpsFilteringMode().ordinal()];
        if (i9 == 1) {
            httpsFiltering.setWhitelist(m4411h1(paramsForProtectionM4281o.m1993f()));
        } else if (i9 == 2) {
            httpsFiltering.setBlacklist(m4411h1(paramsForProtectionM4281o.m1993f()));
        }
        httpsFiltering.setFilterEvCertificates(paramsForProtectionM4281o.getFilterWithEvCertificate());
        httpsFiltering.setEnableTLS13(paramsForProtectionM4281o.getEnableTls13());
        httpsFiltering.setAlwaysFilterEvDomainList("");
        httpsFiltering.setCertificatesCache(this.protectionSettingsManager.mo5908S());
        httpsFiltering.setHttp3FilteringEnabled(paramsForProtectionM4281o.getHttp3FilteringEnabled());
        httpsFiltering.setOcspCheckEnable(paramsForProtectionM4281o.getOcspCheckEnabled());
        httpsFiltering.setEnforceCertificateTransparency(paramsForProtectionM4281o.getEnforceCertificateTransparency());
        Integer numM4275i = configuration.getLocalDnsProxyTcpPortForFilterSecureDns();
        if (numM4275i != null) {
            int iIntValue = numM4275i.intValue();
            ProxyServerConfig.HttpsFiltering.FilterSecureDns filterSecureDns = new ProxyServerConfig.HttpsFiltering.FilterSecureDns();
            filterSecureDns.setLocalDnsProxyTcpPort(iIntValue);
            httpsFiltering.setFilterSecureDns(filterSecureDns);
        }
        Integer numM4274h = configuration.getLocalDnsProxyTcpPortForEchClient();
        if (numM4274h != null) {
            int iIntValue2 = numM4274h.intValue();
            ProxyServerConfig.HttpsFiltering.EchClient echClient = new ProxyServerConfig.HttpsFiltering.EchClient();
            echClient.setLocalDnsProxyTcpPort(iIntValue2);
            httpsFiltering.setEchClient(echClient);
        }
        ProxyServerConfig.PerAppTrustConfig perAppTrustConfig = new ProxyServerConfig.PerAppTrustConfig();
        perAppTrustConfig.setAppName("com.yandex.browser");
        perAppTrustConfig.setAddTrusted(ProxyServerConfig.HardcodedRootCert.RU.getAlias());
        httpsFiltering.setPerAppTrustConfigs(CollectionsJVM.m22317e(perAppTrustConfig));
        return httpsFiltering;
    }

    /* JADX INFO: renamed from: o0 */
    public final ProxyServerConfig m4422o0(Configuration2 configuration) {
        ProxyServerConfig proxyServerConfig = new ProxyServerConfig();
        proxyServerConfig.setApplicationId(this.settingsManager.mo6427A0());
        proxyServerConfig.setLocalApiServerPort(0);
        OutboundProxy outboundProxyM4277k = configuration.getOutboundProxyConfiguration();
        proxyServerConfig.setOutboundProxyConfig(outboundProxyM4277k != null ? C0148a.m481a(outboundProxyM4277k) : null);
        proxyServerConfig.setFilteringConfig(this.filteringConfigProvider.m4707h(this.context, configuration.getParamsFromFiltering(), configuration.getParamsFromExtensions()));
        proxyServerConfig.setHttpsFilteringConfig(m4421n0(configuration));
        ProxyServerConfig.Keepalive keepalive = new ProxyServerConfig.Keepalive();
        keepalive.setTimeoutSeconds(configuration.getParamsFromProtectionSettings().getTcpKeepAliveTimeoutSeconds());
        keepalive.setIdleTimeSeconds(configuration.getParamsFromProtectionSettings().getTcpKeepAliveIdleTimeSeconds());
        proxyServerConfig.setKeepalive(configuration.getParamsFromProtectionSettings().getTcpKeepAliveProbes() ? keepalive : null);
        Integer numM4273g = configuration.getLocalDnsProxyTcpPort();
        if (numM4273g != null) {
            proxyServerConfig.setLocalDnsProxyTcpPort(numM4273g.intValue());
        }
        return proxyServerConfig;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m4423p0(Configuration2 configuration2) {
        f3571R.info("Request 'finish the configuration inflating' received");
        configuration2.m4291y(m4416k0(configuration2.getParamsFromProtectionSettings().getRoutingMode()));
    }

    /* JADX INFO: renamed from: q0 */
    public final InetSocketAddress m4424q0(RoutingMode routingMode, int proxyPort) {
        try {
            int i9 = C7945g.f3690b[routingMode.ordinal()];
            if (i9 == 1) {
                return new InetSocketAddress("127.0.0.1", 0);
            }
            if (i9 == 2) {
                return new InetSocketAddress(0);
            }
            if (i9 == 3) {
                return new InetSocketAddress(proxyPort);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e9) {
            f3571R.error("The error occurred while getting an address to start a proxy server", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final ProtectionFunctionalityState m4425r0() {
        return m4428u0().getFunctionalityState();
    }

    /* JADX INFO: renamed from: s0 */
    public final StateInfo m4426s0() {
        return m4428u0();
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m4427t0() {
        return this.devSettingsManager.m24259c();
    }

    /* JADX INFO: renamed from: u0 */
    public final StateInfo m4428u0() {
        StateInfo stateInfo;
        synchronized (this.stateInfoSync) {
            stateInfo = this.stateInfo;
        }
        return stateInfo;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m4429v0(long sessionId, short requestId, byte[] message) {
        ProxyServerWrapper proxyServerWrapper;
        Intrinsics.m19859f(message, "message");
        DnsProxyWrapper dnsProxyWrapper = this.dnsProxyWrapper;
        if ((dnsProxyWrapper == null || dnsProxyWrapper.m5065u(message, new C7955l(sessionId, requestId)) == null) && (proxyServerWrapper = this.proxyServerWrapper) != null) {
            proxyServerWrapper.m5331J(sessionId, requestId, message);
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m4430w0() {
        return m4428u0().getState() == StateInfo.d.Paused && (m4428u0().getPauseReason() instanceof StateInfo.c.Timer);
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m4431x0() {
        return m4408g0(StateInfo.d.Started);
    }

    /* JADX INFO: renamed from: y0 */
    public final boolean m4432y0() {
        return m4408g0(StateInfo.d.Stopped);
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m4433z0() {
        return m4408g0(StateInfo.d.Stopped, StateInfo.d.Paused);
    }
}
