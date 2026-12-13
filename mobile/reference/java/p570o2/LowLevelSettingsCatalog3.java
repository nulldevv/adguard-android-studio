package p570o2;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.p298ui.preferences.catalog.BlockingModeType;
import com.adguard.android.p298ui.preferences.catalog.flows.FileExportFlow;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.android.storage.RoutingMode;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import p032D1.Links;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p139N8.Strings2;
import p161Q0.ProcessManager;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p251Z0.SamsungPayManager;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Collections;
import p334f7._Sets;
import p372j1.UiSettingsManager;
import p376j5.CustomizableLinkMovementMethod;
import p385k3.AndroidVersion;
import p394l1.VpnSettingsManager;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p439p2.SettingFlows;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflictManager;
import p524x.DistributionManager;
import p534y.DnsFilteringManager;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p546z1.PortRange;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.a0, reason: use source file name */
/* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b:\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002¢\u0006\u0004\b\"\u0010#J?\u0010.\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0003\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J?\u00101\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u0002002\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0003\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b1\u00102J\u0083\u0001\u0010?\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u000e\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104032\u0016\b\u0002\u00109\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000208\u0018\u0001062\u0012\b\u0002\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001032\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\u000e\b\u0002\u0010>\u001a\b\u0012\u0004\u0012\u00020=0:H\u0002¢\u0006\u0004\b?\u0010@J±\u0001\u0010J\u001a\u00020!\"\u0004\b\u0000\u0010?2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000A2&\u0010H\u001a\"\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020E\u0012\f\u0012\n\u0012\u0004\u0012\u00020F\u0018\u000103\u0012\u0004\u0012\u00020G0C2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u0000032\u0012\b\u0002\u00105\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001032\u0012\b\u0002\u0010-\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001032\u000e\b\u0002\u0010<\u001a\b\u0012\u0004\u0012\u00020;0:2\u000e\b\u0002\u0010>\u001a\b\u0012\u0004\u0012\u00020=0:H\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010M\u001a\u0002042\u0006\u0010L\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\bM\u0010NJ#\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0 2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0 H\u0002¢\u0006\u0004\bR\u0010SJ\u0013\u0010T\u001a\u000204*\u00020QH\u0002¢\u0006\u0004\bT\u0010UJ\u0013\u0010W\u001a\u000204*\u00020VH\u0002¢\u0006\u0004\bW\u0010XJ#\u0010[\u001a\u0004\u0018\u000104*\u00020Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Q0 H\u0002¢\u0006\u0004\b[\u0010\\J#\u0010^\u001a\u0004\u0018\u000104*\u00020]2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Q0 H\u0002¢\u0006\u0004\b^\u0010_J\u0013\u0010a\u001a\u000204*\u00020`H\u0002¢\u0006\u0004\ba\u0010bJ)\u0010g\u001a\u0004\u0018\u0001042\u0006\u0010c\u001a\u0002072\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u000207H\u0002¢\u0006\u0004\bg\u0010hJ'\u0010i\u001a\u0002042\u0006\u0010c\u001a\u0002072\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u000207H\u0002¢\u0006\u0004\bi\u0010hJ!\u0010l\u001a\u0004\u0018\u0001042\u0006\u0010j\u001a\u0002072\u0006\u0010k\u001a\u000207H\u0002¢\u0006\u0004\bl\u0010mJ\u0019\u0010n\u001a\u0004\u0018\u0001042\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bn\u0010oJ\u0019\u0010p\u001a\u0004\u0018\u0001042\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bp\u0010oJ\u0019\u0010q\u001a\u0004\u0018\u0001042\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bq\u0010oJ/\u0010s\u001a\u0002002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010r\u001a\u00020QH\u0002¢\u0006\u0004\bs\u0010tJ?\u0010w\u001a\u00020G2\u0006\u0010u\u001a\u00020E2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u000e\u0010v\u001a\n\u0012\u0004\u0012\u00020F\u0018\u000103H\u0002¢\u0006\u0004\bw\u0010xJ\u001f\u0010y\u001a\u00020G2\u0006\u0010u\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\by\u0010zJ'\u0010|\u001a\u00020G2\u0006\u0010{\u001a\u00020D2\u0006\u0010u\u001a\u00020E2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b|\u0010}J\u0015\u0010~\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016¢\u0006\u0004\b~\u0010#R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001d\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020=0:8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009e\u0001"}, m34209d2 = {"Lo2/a0;", "Lo2/G0;", "Ly/c;", "dnsFilteringManager", "LY0/c;", "protectionSettingsManager", "Ll1/a;", "vpnSettingsManager", "Lw3/f;", "privateDnsConflictManager", "LZ0/a;", "samsungPayManager", "LQ0/a;", "processManager", "Lo/a;", "androidPermissionManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LJ/i;", "httpsFilteringManager", "LI0/d;", "outboundProxyManager", "Lj1/c;", "uiSettingsManager", "Lx/a;", "distributionManager", "LD1/h;", "links", "Lm3/N;", "threading", "<init>", "(Ly/c;LY0/c;Ll1/a;Lw3/f;LZ0/a;LQ0/a;Lo/a;Lcom/adguard/android/management/filtering/a;LJ/i;LI0/d;Lj1/c;Lx/a;LD1/h;Lm3/N;)V", "", "Lo2/y0;", "E", "()Ljava/util/List;", "Lo2/K0;", "id", "Lo2/v0;", "category", "Lo2/t0;", "behavior", "Lo2/p0;", "dynamic", "", "note", "P", "(Lo2/K0;Lo2/v0;Lo2/t0;Lo2/p0;Ljava/lang/Integer;)Lo2/y0;", "Lo2/t0$g;", "R", "(Lo2/K0;Lo2/v0;Lo2/t0$g;Lo2/p0;Ljava/lang/Integer;)Lo2/y0;", "Lkotlin/Function0;", "Lo2/F0;", "value", "Lkotlin/Function1;", "", "LX4/a;", "colorStrategy", "", "Lo2/A0;", "deps", "Lz1/p;", "storageKeys", "T", "(Lo2/K0;Lo2/v0;Lo2/t0;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0;", "Lo2/O$b;", "spec", "Lkotlin/Function3;", "Lo2/z0;", "Landroid/content/Context;", "Le7/E;", "Lo2/O$a;", "notes", "input", "N", "(Lo2/K0;Lo2/v0;Lo2/O$b;Lt7/o;Lt7/a;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;)Lo2/y0;", "description", "Z", "(ILo2/F0;)Lo2/F0;", "Lz1/o;", "ranges", "", "H", "(Ljava/util/List;)Ljava/util/List;", "C", "(Ljava/lang/String;)Lo2/F0;", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "M", "(Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)Lo2/F0;", "Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", "dnsUpstreams", "K", "(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;Ljava/util/List;)Lo2/F0;", "Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", "J", "(Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;Ljava/util/List;)Lo2/F0;", "Lcom/adguard/android/storage/FilterSecureDnsType;", "L", "(Lcom/adguard/android/storage/FilterSecureDnsType;)Lo2/F0;", "dnsModuleEnabled", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "privateDnsDetected", "G", "(ZLcom/adguard/android/storage/RoutingMode;Z)Lo2/F0;", "Y", "httpsFilteringEnabled", "httpsCaInstalled", "I", "(ZZ)Lo2/F0;", "W", "(Lcom/adguard/android/storage/RoutingMode;)Lo2/F0;", "D", "b0", "privacyUrl", "X", "(LZ0/a;LQ0/a;Lo/a;Ljava/lang/String;)Lo2/t0$g;", CoreConstants.CONTEXT_SCOPE_VALUE, "onValueWritten", "F", "(Landroid/content/Context;Ly/c;LY0/c;Lw3/f;Lt7/a;)Lo2/O$a;", "V", "(Landroid/content/Context;LY0/c;)Lo2/O$a;", "host", "a0", "(Lo2/z0;Landroid/content/Context;LY0/c;)Lo2/O$a;", "a", "e", "Ly/c;", IntegerTokenConverter.CONVERTER_KEY, "LY0/c;", "j", "Ll1/a;", "k", "Lw3/f;", "l", "LZ0/a;", "m", "LQ0/a;", "n", "Lo/a;", "o", "Lcom/adguard/android/management/filtering/a;", "p", "LJ/i;", "q", "LI0/d;", "r", "Lj1/c;", "s", "Lx/a;", "t", "LD1/h;", "u", "Lm3/N;", "v", "Ljava/util/Set;", "dnsNoteKeys", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelSettingsCatalog3 implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Set<StorageKey2> dnsNoteKeys;

    /* JADX INFO: renamed from: o2.a0$A */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "onValueWritten", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public A() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35754F(context, lowLevelSettingsCatalog3.dnsFilteringManager, LowLevelSettingsCatalog3.this.protectionSettingsManager, LowLevelSettingsCatalog3.this.privateDnsConflictManager, interfaceC10177a);
        }
    }

    /* JADX INFO: renamed from: o2.a0$A0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class A0 extends Lambda implements InterfaceC10177a<List<? extends String>> {
        public A0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Strings2.m9002D0(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13699X(), new String[]{"\n"}, false, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: o2.a0$A1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A1 extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f38036i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<SettingText> f38037j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public A1(int i10, InterfaceC10177a<? extends SettingText> interfaceC10177a) {
            super(0);
            this.f38036i = i10;
            this.f38037j = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return LowLevelSettingsCatalog3.this.m35770Z(this.f38036i, this.f38037j.invoke());
        }
    }

    /* JADX INFO: renamed from: o2.a0$B */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements InterfaceC10177a<Long> {
        public B() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40132t());
        }
    }

    /* JADX INFO: renamed from: o2.a0$B0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class B0 extends Lambda implements InterfaceC10177a<Boolean> {
        public B0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13722u0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$B1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38040e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B1(Context context) {
            super(1);
            this.f38040e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            String string = this.f38040e.getString(C7996l.f28909Ip);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: o2.a0$C */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements InterfaceC10177a<SettingText> {
        public C() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f30264on, CollectionsJVM.m28616e(Long.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40132t())));
        }
    }

    /* JADX INFO: renamed from: o2.a0$C0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C0 extends Lambda implements Function1<Boolean, Unit> {
        public C0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35778a(boolean z9) {
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13719ra(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35778a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$C1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C1 extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SamsungPayManager f38043e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1(SamsungPayManager samsungPayManager) {
            super(0);
            this.f38043e = samsungPayManager;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(this.f38043e.mo13949B0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$D */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements Function1<Long, Boolean> {
        public D() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Long l10) {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40067R4(l10));
        }
    }

    /* JADX INFO: renamed from: o2.a0$D0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class D0 extends Lambda implements InterfaceC10177a<Boolean> {
        public D0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13679F1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$D1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D1 extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ProcessManager f38046e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AndroidPermissionManager f38047i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f38048j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SamsungPayManager f38049k;

        /* JADX INFO: renamed from: o2.a0$D1$a */
        /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProcessManager f38050e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AndroidPermissionManager f38051i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f38052j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f38053k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ SamsungPayManager f38054l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProcessManager processManager, AndroidPermissionManager androidPermissionManager, boolean z9, String str, SamsungPayManager samsungPayManager) {
                super(0);
                this.f38050e = processManager;
                this.f38051i = androidPermissionManager;
                this.f38052j = z9;
                this.f38053k = str;
                this.f38054l = samsungPayManager;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                boolean z9 = this.f38050e.mo10118b() && this.f38051i.mo35461a();
                boolean z10 = this.f38052j;
                if (z10 && !z9) {
                    return new ToggleOutcome.ConfirmationRequired(new SettingConfirmationRequest.SamsungPayPermissions(this.f38053k));
                }
                this.f38054l.mo13948A9(z10);
                return ToggleOutcome.a.f37822a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public D1(ProcessManager processManager, AndroidPermissionManager androidPermissionManager, String str, SamsungPayManager samsungPayManager) {
            super(2);
            this.f38046e = processManager;
            this.f38047i = androidPermissionManager;
            this.f38048j = str;
            this.f38049k = samsungPayManager;
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35780a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(this.f38046e, this.f38047i, z9, this.f38048j, this.f38049k));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35780a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.a0$E */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "onValueWritten", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public E() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35754F(context, lowLevelSettingsCatalog3.dnsFilteringManager, LowLevelSettingsCatalog3.this.protectionSettingsManager, LowLevelSettingsCatalog3.this.privateDnsConflictManager, interfaceC10177a);
        }
    }

    /* JADX INFO: renamed from: o2.a0$E0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E0 extends Lambda implements Function1<Boolean, Unit> {
        public E0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35783a(boolean z9) {
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13681G9(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35783a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$E1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38057e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public E1(Context context) {
            super(1);
            this.f38057e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            String string = this.f38057e.getString(C7996l.f28867Hp);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: o2.a0$F */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class F extends Lambda implements InterfaceC10177a<Boolean> {
        public F() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40065R());
        }
    }

    /* JADX INFO: renamed from: o2.a0$F0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "value", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F0 extends Lambda implements Function1<List<? extends String>, LowLevelSettingActions.e> {
        public F0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.e invoke(List<String> value) {
            Intrinsics3.m34267g(value, "value");
            List list = null;
            Object[] objArr = 0;
            if (LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13705b8(value)) {
                return null;
            }
            return new LowLevelSettingActions.e(C7996l.f28866Ho, list, 2, objArr == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: o2.a0$F1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38060e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f38061i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public F1(Context context, String str) {
            super(1);
            this.f38060e = context;
            this.f38061i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            Context context2 = this.f38060e;
            int i10 = C7996l.f28951Jp;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{this.f38061i, "configureRouting"}, 2)), 63);
            return spannedFromHtml == null ? "" : spannedFromHtml;
        }
    }

    /* JADX INFO: renamed from: o2.a0$G */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements InterfaceC10177a<Long> {
        public G() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40093f1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$G0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public G0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35766V(context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$G1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Ly4/b;", "dialog", "Landroid/view/View;", "noteView", "Lj5/b;", "a", "(Ly4/b;Landroid/view/View;)Lj5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G1 extends Lambda implements Function2<Dialog, View, CustomizableLinkMovementMethod> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f38064e;

        /* JADX INFO: renamed from: o2.a0$G1$a */
        /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Dialog f38065e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38066i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Dialog dialog, SettingHost settingHost) {
                super(0);
                this.f38065e = dialog;
                this.f38066i = settingHost;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f38065e.dismiss();
                this.f38066i.mo36144f(new SettingRoute(C7990f.f28008o5, null, 2, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G1(SettingHost settingHost) {
            super(2);
            this.f38064e = settingHost;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CustomizableLinkMovementMethod mo40893invoke(Dialog dialog, View noteView) {
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(noteView, "noteView");
            return new CustomizableLinkMovementMethod(noteView, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("configureRouting", new a(dialog, this.f38064e))});
        }
    }

    /* JADX INFO: renamed from: o2.a0$H */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements InterfaceC10177a<SettingText> {
        public H() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f30350qn, CollectionsJVM.m28616e(Long.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40093f1())));
        }
    }

    /* JADX INFO: renamed from: o2.a0$H0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class H0 extends Lambda implements InterfaceC10177a<List<? extends String>> {
        public H0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Strings2.m9002D0(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13721s1(), new String[]{"\n"}, false, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: o2.a0$I */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class I extends Lambda implements Function1<Long, Boolean> {
        public I() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Long l10) {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40142za(l10));
        }
    }

    /* JADX INFO: renamed from: o2.a0$I0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class I0 extends Lambda implements InterfaceC10177a<List<? extends String>> {
        public I0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40060P();
        }
    }

    /* JADX INFO: renamed from: o2.a0$J */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "onValueWritten", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public J() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35754F(context, lowLevelSettingsCatalog3.dnsFilteringManager, LowLevelSettingsCatalog3.this.protectionSettingsManager, LowLevelSettingsCatalog3.this.privateDnsConflictManager, interfaceC10177a);
        }
    }

    /* JADX INFO: renamed from: o2.a0$J0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "value", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class J0 extends Lambda implements Function1<List<? extends String>, LowLevelSettingActions.e> {
        public J0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.e invoke(List<String> value) {
            Intrinsics3.m34267g(value, "value");
            List list = null;
            Object[] objArr = 0;
            if (LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13716na(value)) {
                return null;
            }
            return new LowLevelSettingActions.e(C7996l.f28866Ho, list, 2, objArr == true ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: o2.a0$K */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements InterfaceC10177a<Long> {
        public K() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40076W1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$K0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public K0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35766V(context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$L */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class L extends Lambda implements InterfaceC10177a<SettingText> {
        public L() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35751C(String.valueOf(lowLevelSettingsCatalog3.dnsFilteringManager.mo40076W1()));
        }
    }

    /* JADX INFO: renamed from: o2.a0$L0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class L0 extends Lambda implements InterfaceC10177a<List<? extends String>> {
        public L0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Strings2.m9002D0(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13723v0(), new String[]{"\n"}, false, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: o2.a0$M */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class M extends Lambda implements InterfaceC10177a<Boolean> {
        public M() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40126r0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$M0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class M0 extends Lambda implements InterfaceC10177a<Boolean> {
        public M0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13687O());
        }
    }

    /* JADX INFO: renamed from: o2.a0$N */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class N extends Lambda implements Function1<Boolean, Unit> {
        public N() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35797a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40058O9(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35797a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$N0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class N0 extends Lambda implements Function1<Boolean, Unit> {
        public N0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35798a(boolean z9) {
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13696T3(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35798a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$O */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class O extends Lambda implements InterfaceC10177a<Boolean> {
        public O() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40071U());
        }
    }

    /* JADX INFO: renamed from: o2.a0$O0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class O0 extends Lambda implements InterfaceC10177a<SettingText> {
        public O0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f28696Dp, Collections4.m28627p(Integer.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13683K0()), Integer.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13698V())));
        }
    }

    /* JADX INFO: renamed from: o2.a0$P */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class P extends Lambda implements Function1<Boolean, Unit> {
        public P() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35800a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40059Oa(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35800a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$P0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class P0 extends Lambda implements Function1<Long, Boolean> {
        public P0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Long l10) {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13718q8(l10));
        }
    }

    /* JADX INFO: renamed from: o2.a0$Q */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Q extends Lambda implements Function1<Boolean, Unit> {
        public Q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35802a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40057N3(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35802a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$Q0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Q0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public Q0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost host, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35771a0(host, context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$R */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class R extends Lambda implements InterfaceC10177a<Boolean> {
        public R() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40127r1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$R0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class R0 extends Lambda implements InterfaceC10177a<Long> {
        public R0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13712h3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$S */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class S extends Lambda implements Function1<Boolean, Unit> {
        public S() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35805a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40097g6(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35805a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$S0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class S0 extends Lambda implements InterfaceC10177a<SettingText> {
        public S0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f29410Um, CollectionsJVM.m28616e(Long.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13712h3())));
        }
    }

    /* JADX INFO: renamed from: o2.a0$T */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class T extends Lambda implements InterfaceC10177a<Boolean> {
        public T() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40039G());
        }
    }

    /* JADX INFO: renamed from: o2.a0$T0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class T0 extends Lambda implements InterfaceC10177a<Boolean> {
        public T0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40140x2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$U */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class U extends Lambda implements Function1<Boolean, Unit> {
        public U() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35807a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40137v5(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35807a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$U0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class U0 extends Lambda implements Function1<Long, Boolean> {
        public U0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Long l10) {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13710fb(l10));
        }
    }

    /* JADX INFO: renamed from: o2.a0$V */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class V extends Lambda implements InterfaceC10177a<Boolean> {
        public V() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40054M2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$V0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class V0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public V0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost host, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35771a0(host, context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$W */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class W extends Lambda implements Function1<Boolean, Unit> {
        public W() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35810a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40117n5(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35810a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$W0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class W0 extends Lambda implements InterfaceC10177a<Long> {
        public W0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13711h1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$X */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class X extends Lambda implements InterfaceC10177a<Boolean> {
        public X() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40050L2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$X0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class X0 extends Lambda implements InterfaceC10177a<SettingText> {
        public X0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f29410Um, CollectionsJVM.m28616e(Long.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13711h1())));
        }
    }

    /* JADX INFO: renamed from: o2.a0$Y */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Y extends Lambda implements Function1<Boolean, Unit> {
        public Y() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35813a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40134tb(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35813a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$Y0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Y0 extends Lambda implements Function1<Integer, Boolean> {
        public Y0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Integer num) {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34309M7(num));
        }
    }

    /* JADX INFO: renamed from: o2.a0$Z */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Z extends Lambda implements InterfaceC10177a<SettingText> {
        public Z() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35760L(lowLevelSettingsCatalog3.dnsFilteringManager.mo40026B1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$Z0 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Z0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public Z0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost host, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35771a0(host, context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11973a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38105a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f38106b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f38107c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f38108d;

        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ int[] f38109e;

        static {
            int[] iArr = new int[DnsProxySettings.BlockingMode.values().length];
            try {
                iArr[DnsProxySettings.BlockingMode.REFUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DnsProxySettings.BlockingMode.NXDOMAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DnsProxySettings.BlockingMode.UNSPECIFIED_ADDRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DnsProxySettings.BlockingMode.ADDRESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38105a = iArr;
            int[] iArr2 = new int[DnsFallbackUpstreamsType.values().length];
            try {
                iArr2[DnsFallbackUpstreamsType.Automatic.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DnsFallbackUpstreamsType.None.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DnsFallbackUpstreamsType.CustomDns.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f38106b = iArr2;
            int[] iArr3 = new int[DnsBootstrapUpstreamsType.values().length];
            try {
                iArr3[DnsBootstrapUpstreamsType.Automatic.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[DnsBootstrapUpstreamsType.CustomDns.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            f38107c = iArr3;
            int[] iArr4 = new int[FilterSecureDnsType.values().length];
            try {
                iArr4[FilterSecureDnsType.FilterOnTheFly.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[FilterSecureDnsType.RedirectToDnsProxy.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            f38108d = iArr4;
            int[] iArr5 = new int[RoutingMode.values().length];
            try {
                iArr5[RoutingMode.ManualProxy.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr5[RoutingMode.LocalVpn.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[RoutingMode.AutoProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            f38109e = iArr5;
        }
    }

    /* JADX INFO: renamed from: o2.a0$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11974a0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11974a0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40036E3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$a1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11975a1 extends Lambda implements InterfaceC10177a<Integer> {
        public C11975a1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34318m0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11976b extends Lambda implements Function1<Boolean, ColorStrategy> {
        public C11976b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35818a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13726w3() == RoutingMode.AutoProxy);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35818a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.a0$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11977b0 extends Lambda implements InterfaceC10177a<SettingText> {
        public C11977b0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35759K(lowLevelSettingsCatalog3.dnsFilteringManager.mo40077X1(), LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40043J0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$b1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11978b1 extends Lambda implements InterfaceC10177a<SettingText> {
        public C11978b1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f29368Tm, CollectionsJVM.m28616e(Integer.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34318m0())));
        }
    }

    /* JADX INFO: renamed from: o2.a0$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11979c extends Lambda implements InterfaceC10177a<SettingText> {
        public C11979c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35752D(lowLevelSettingsCatalog3.protectionSettingsManager.mo13726w3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11980c0 extends Lambda implements Function1<Boolean, Unit> {
        public C11980c0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35822a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40079X7(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35822a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$c1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11981c1 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11981c1() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34322u2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11982d extends Lambda implements Function1<Boolean, ColorStrategy> {
        public C11982d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35823a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40089d2());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35823a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.a0$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11983d0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11983d0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.filteringManager.mo16554k1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$d1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11984d1 extends Lambda implements Function1<Boolean, Unit> {
        public C11984d1() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35824a(boolean z9) {
            LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34329z7(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35824a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11985e extends Lambda implements InterfaceC10177a<SettingText> {
        public C11985e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35755G(lowLevelSettingsCatalog3.dnsFilteringManager.mo40089d2(), LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13726w3(), PrivateDnsConflictManager.a.m39504a(LowLevelSettingsCatalog3.this.privateDnsConflictManager, false, 1, null) instanceof PrivateDnsConflict.Detected);
        }
    }

    /* JADX INFO: renamed from: o2.a0$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11986e0 extends Lambda implements Function1<Boolean, Unit> {
        public C11986e0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35826a(boolean z9) {
            LowLevelSettingsCatalog3.this.filteringManager.mo16495P8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35826a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$e1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11987e1 extends Lambda implements Function1<Boolean, Unit> {
        public C11987e1() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35827a(boolean z9) {
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40085b5(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35827a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/r0$a;", "a", "()Lo2/r0$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11988f extends Lambda implements InterfaceC10177a<RowSnack.Action> {
        public C11988f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RowSnack.Action invoke() {
            RowSnack.Action action;
            if (!LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40089d2()) {
                action = new RowSnack.Action(C7996l.f30693ym, C7996l.f30650xm, new SettingRoute(C7990f.f28084v4, null, 2, null), null, SettingConfirmationRequest.b.f38626a, 8, null);
            } else {
                if (LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13726w3() != RoutingMode.ManualProxy) {
                    return null;
                }
                action = new RowSnack.Action(C7996l.f28736Em, C7996l.f28779Fm, new SettingRoute(C7990f.f28008o5, null, 2, null), new SettingRoute(C7990f.f28008o5, null, 2, null), null, 16, null);
            }
            return action;
        }
    }

    /* JADX INFO: renamed from: o2.a0$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11989f0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11989f0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6560M1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$f1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11990f1 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11990f1() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34310Q());
        }
    }

    /* JADX INFO: renamed from: o2.a0$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11991g extends Lambda implements Function1<Boolean, ColorStrategy> {
        public C11991g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35829a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6546B4().getHttpsFilteringEnabled());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35829a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.a0$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11992g0 extends Lambda implements Function1<Boolean, Unit> {
        public C11992g0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35830a(boolean z9) {
            LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6561Na(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35830a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$g1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11993g1 extends Lambda implements Function1<Boolean, Unit> {
        public C11993g1() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35831a(boolean z9) {
            LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34325xa(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35831a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11994h extends Lambda implements InterfaceC10177a<SettingText> {
        public C11994h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            HttpsFilteringState httpsFilteringStateMo6546B4 = LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6546B4();
            return LowLevelSettingsCatalog3.this.m35757I(httpsFilteringStateMo6546B4.getHttpsFilteringEnabled(), httpsFilteringStateMo6546B4.m6683d());
        }
    }

    /* JADX INFO: renamed from: o2.a0$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11995h0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11995h0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6550D3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$h1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h1 extends Lambda implements Function1<String, Boolean> {
        public h1() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34315h4(it));
        }
    }

    /* JADX INFO: renamed from: o2.a0$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/r0$a;", "a", "()Lo2/r0$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11996i extends Lambda implements InterfaceC10177a<RowSnack.Action> {
        public C11996i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RowSnack.Action invoke() {
            HttpsFilteringState httpsFilteringStateMo6546B4 = LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6546B4();
            if (!httpsFilteringStateMo6546B4.getHttpsFilteringEnabled() && httpsFilteringStateMo6546B4.m6683d()) {
                return new RowSnack.Action(C7996l.f28607Bm, C7996l.f30650xm, new SettingRoute(C7990f.f27796V4, null, 2, null), null, SettingConfirmationRequest.e.f38629a, 8, null);
            }
            if (httpsFilteringStateMo6546B4.m6683d()) {
                return null;
            }
            return new RowSnack.Action(C7996l.f30736zm, C7996l.f28564Am, null, null, SettingConfirmationRequest.d.f38628a, 12, null);
        }
    }

    /* JADX INFO: renamed from: o2.a0$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11997i0 extends Lambda implements Function1<Boolean, Unit> {
        public C11997i0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35834a(boolean z9) {
            LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6587t9(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35834a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$i1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i1 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public i1() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost host, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35771a0(host, context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11998j extends Lambda implements InterfaceC10177a<SettingText> {
        public C11998j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35767W(lowLevelSettingsCatalog3.protectionSettingsManager.mo13726w3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11999j0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C11999j0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6582o2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$j1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j1 extends Lambda implements InterfaceC10177a<String> {
        public j1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34317l2();
        }
    }

    /* JADX INFO: renamed from: o2.a0$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12000k extends Lambda implements Function1<Boolean, ColorStrategy> {
        public C12000k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m35837a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40089d2() && LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13720s0());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m35837a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.a0$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12001k0 extends Lambda implements Function1<Boolean, Unit> {
        public C12001k0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35838a(boolean z9) {
            LowLevelSettingsCatalog3.this.httpsFilteringManager.mo6594x6(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35838a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$k1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k1 extends Lambda implements InterfaceC10177a<SettingText> {
        public k1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35751C(lowLevelSettingsCatalog3.vpnSettingsManager.mo34317l2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12002l extends Lambda implements InterfaceC10177a<SettingText> {
        public C12002l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35769Y(lowLevelSettingsCatalog3.dnsFilteringManager.mo40089d2(), LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13726w3(), PrivateDnsConflictManager.a.m39504a(LowLevelSettingsCatalog3.this.privateDnsConflictManager, false, 1, null) instanceof PrivateDnsConflict.Detected);
        }
    }

    /* JADX INFO: renamed from: o2.a0$l0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12003l0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C12003l0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.outboundProxyManager.mo4580k());
        }
    }

    /* JADX INFO: renamed from: o2.a0$l1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l1 extends Lambda implements InterfaceC10177a<Boolean> {
        public l1() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34323v2());
        }
    }

    /* JADX INFO: renamed from: o2.a0$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12004m extends Lambda implements Function1<String, Boolean> {
        public C12004m() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34319q6(it));
        }
    }

    /* JADX INFO: renamed from: o2.a0$m0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "value", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12005m0 extends Lambda implements Function1<List<? extends String>, LowLevelSettingActions.e> {
        public C12005m0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.e invoke(List<String> value) {
            Intrinsics3.m34267g(value, "value");
            LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40075W0(value);
            return null;
        }
    }

    /* JADX INFO: renamed from: o2.a0$m1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m1 extends Lambda implements Function1<Boolean, Unit> {
        public m1() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35842a(boolean z9) {
            LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34324w8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35842a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12006n extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public C12006n() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost host, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35771a0(host, context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$n0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12007n0 extends Lambda implements Function1<Boolean, Unit> {
        public C12007n0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35844a(boolean z9) {
            LowLevelSettingsCatalog3.this.outboundProxyManager.mo4565Ga(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35844a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$n1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class n1 extends Lambda implements InterfaceC10177a<Boolean> {
        public n1() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34316l());
        }
    }

    /* JADX INFO: renamed from: o2.a0$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12008o extends Lambda implements InterfaceC10177a<String> {
        public C12008o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34328z0();
        }
    }

    /* JADX INFO: renamed from: o2.a0$o0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", "<anonymous parameter 1>", "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12009o0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {

        /* JADX INFO: renamed from: e */
        public static final C12009o0 f38152e = new C12009o0();

        public C12009o0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "<anonymous parameter 1>");
            return LowLevelSettingActions.a.INSTANCE.m35630a();
        }
    }

    /* JADX INFO: renamed from: o2.a0$o1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o1 extends Lambda implements Function1<Boolean, Unit> {
        public o1() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35846a(boolean z9) {
            LowLevelSettingsCatalog3.this.vpnSettingsManager.mo34326y4(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35846a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12010p extends Lambda implements InterfaceC10177a<SettingText> {
        public C12010p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35751C(lowLevelSettingsCatalog3.vpnSettingsManager.mo34328z0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$p0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12011p0 extends Lambda implements InterfaceC10177a<List<? extends String>> {
        public C12011p0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35756H(lowLevelSettingsCatalog3.protectionSettingsManager.mo13728x());
        }
    }

    /* JADX INFO: renamed from: o2.a0$p1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p1 extends Lambda implements InterfaceC10177a<SettingText> {
        public p1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35758J(lowLevelSettingsCatalog3.dnsFilteringManager.mo40023A0(), LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40049L());
        }
    }

    /* JADX INFO: renamed from: o2.a0$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12012q extends Lambda implements InterfaceC10177a<Boolean> {
        public C12012q() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.uiSettingsManager.mo32959E0());
        }
    }

    /* JADX INFO: renamed from: o2.a0$q0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12013q0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C12013q0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13690Q1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$q1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q1 extends Lambda implements InterfaceC10177a<SettingText> {
        public q1() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35772b0(lowLevelSettingsCatalog3.protectionSettingsManager.mo13726w3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12014r extends Lambda implements Function1<Boolean, Unit> {
        public C12014r() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35850a(boolean z9) {
            LowLevelSettingsCatalog3.this.uiSettingsManager.mo32981U4(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35850a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$r0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12015r0 extends Lambda implements Function1<Boolean, Unit> {
        public C12015r0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35851a(boolean z9) {
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13714m8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35851a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$r1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r1(Context context) {
            super(1);
            this.f38162e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            String string = this.f38162e.getString(C7996l.f29922go);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: o2.a0$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12016s extends Lambda implements InterfaceC10177a<Boolean> {
        public C12016s() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.distributionManager.mo39726b());
        }
    }

    /* JADX INFO: renamed from: o2.a0$s0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12017s0 extends Lambda implements InterfaceC10177a<Boolean> {
        public C12017s0() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13695T1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$s1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s1(Context context) {
            super(1);
            this.f38165e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            String string = this.f38165e.getString(C7996l.f28909Ip);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: o2.a0$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12018t extends Lambda implements Function1<Boolean, Unit> {
        public C12018t() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35854a(boolean z9) {
            LowLevelSettingsCatalog3.this.distributionManager.mo39731g(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35854a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$t0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12019t0 extends Lambda implements Function1<Boolean, Unit> {
        public C12019t0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35855a(boolean z9) {
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13686N9(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35855a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$t1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38168e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t1(Context context) {
            super(1);
            this.f38168e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            String string = this.f38168e.getString(C7996l.f29245Qp);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
    }

    /* JADX INFO: renamed from: o2.a0$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "<anonymous parameter 1>", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12020u extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C12020u f38169e = new C12020u();

        public C12020u() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35857a(SettingHost host, View view) {
            Unit unit;
            FileExportFlow databaseExport;
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(view, "<anonymous parameter 1>");
            SettingFlows settingFlows = host.getSettingFlows();
            if (settingFlows == null || (databaseExport = settingFlows.getDatabaseExport()) == null) {
                unit = null;
            } else {
                databaseExport.m23380u();
                unit = Unit.f31232a;
            }
            if (unit == null) {
                host.mo36144f(SettingRoutes.f37676a.m35492k());
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35857a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$u0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "value", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12021u0 extends Lambda implements Function1<List<? extends String>, LowLevelSettingActions.e> {
        public C12021u0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.e invoke(List<String> value) {
            Intrinsics3.m34267g(value, "value");
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13703b2(_Collections.m28223u0(value, "\n", null, null, 0, null, null, 62, null));
            return null;
        }
    }

    /* JADX INFO: renamed from: o2.a0$u1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38171e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f38172i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u1(Context context, String str) {
            super(1);
            this.f38171e = context;
            this.f38172i = str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            Context context2 = this.f38171e;
            int i10 = C7996l.f29965ho;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{this.f38172i, "enableDns"}, 2)), 63);
            return spannedFromHtml == null ? "" : spannedFromHtml;
        }
    }

    /* JADX INFO: renamed from: o2.a0$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12022v extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C12022v f38173e = new C12022v();

        public C12022v() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35860a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putInt(BlockingModeType.BLOCKING_MODE_TYPE, BlockingModeType.AdBlockRules.getCode());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35860a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$v0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12023v0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public C12023v0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35766V(context, lowLevelSettingsCatalog3.protectionSettingsManager);
        }
    }

    /* JADX INFO: renamed from: o2.a0$v1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38175e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v1(Context context) {
            super(1);
            this.f38175e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            Context context2 = this.f38175e;
            int i10 = C7996l.f28909Ip;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
            return spannedFromHtml == null ? "" : spannedFromHtml;
        }
    }

    /* JADX INFO: renamed from: o2.a0$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12024w extends Lambda implements InterfaceC10177a<SettingText> {
        public C12024w() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35761M(lowLevelSettingsCatalog3.dnsFilteringManager.mo40044J1());
        }
    }

    /* JADX INFO: renamed from: o2.a0$w0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C12025w0 extends Lambda implements InterfaceC10177a<List<? extends String>> {
        public C12025w0() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends String> invoke() {
            return Strings2.m9002D0(LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13684L1(), new String[]{"\n"}, false, 0, 6, null);
        }
    }

    /* JADX INFO: renamed from: o2.a0$w1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w1 extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f38178e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w1(Context context) {
            super(1);
            this.f38178e = context;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            Context context2 = this.f38178e;
            int i10 = C7996l.f29245Qp;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
            return spannedFromHtml == null ? "" : spannedFromHtml;
        }
    }

    /* JADX INFO: renamed from: o2.a0$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12026x extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C12026x f38179e = new C12026x();

        public C12026x() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35865a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putInt(BlockingModeType.BLOCKING_MODE_TYPE, BlockingModeType.HostsRules.getCode());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35865a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$x0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/Function0;", "Le7/E;", "onValueWritten", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12027x0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {
        public C12027x0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "context");
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35754F(context, lowLevelSettingsCatalog3.dnsFilteringManager, LowLevelSettingsCatalog3.this.protectionSettingsManager, LowLevelSettingsCatalog3.this.privateDnsConflictManager, interfaceC10177a);
        }
    }

    /* JADX INFO: renamed from: o2.a0$x1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Ly4/b;", "<anonymous parameter 0>", "Landroid/view/View;", "noteView", "Lj5/b;", "a", "(Ly4/b;Landroid/view/View;)Lj5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x1 extends Lambda implements Function2<Dialog, View, CustomizableLinkMovementMethod> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilteringManager f38181e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelSettingsCatalog3 f38182i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f38183j;

        /* JADX INFO: renamed from: o2.a0$x1$a */
        /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f38184e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFilteringManager f38185i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ LowLevelSettingsCatalog3 f38186j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f38187k;

            /* JADX INFO: renamed from: o2.a0$x1$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11632a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFilteringManager f38188e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ LowLevelSettingsCatalog3 f38189i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC10177a<Unit> f38190j;

                /* JADX INFO: renamed from: o2.a0$x1$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11633a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10177a<Unit> f38191e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11633a(InterfaceC10177a<Unit> interfaceC10177a) {
                        super(0);
                        this.f38191e = interfaceC10177a;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        InterfaceC10177a<Unit> interfaceC10177a = this.f38191e;
                        if (interfaceC10177a != null) {
                            interfaceC10177a.invoke();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11632a(DnsFilteringManager dnsFilteringManager, LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, InterfaceC10177a<Unit> interfaceC10177a) {
                    super(0);
                    this.f38188e = dnsFilteringManager;
                    this.f38189i = lowLevelSettingsCatalog3;
                    this.f38190j = interfaceC10177a;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f38188e.mo40053L6(true);
                    SerialWorkExecutor2.m34952a(this.f38189i.threading.mo34953a(), new C11633a(this.f38190j));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, DnsFilteringManager dnsFilteringManager, LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, InterfaceC10177a<Unit> interfaceC10177a) {
                super(0);
                this.f38184e = view;
                this.f38185i = dnsFilteringManager;
                this.f38186j = lowLevelSettingsCatalog3;
                this.f38187k = interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VisibilityExtensions.m13035b(this.f38184e, false, 1, null);
                OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11632a(this.f38185i, this.f38186j, this.f38187k));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x1(DnsFilteringManager dnsFilteringManager, LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, InterfaceC10177a<Unit> interfaceC10177a) {
            super(2);
            this.f38181e = dnsFilteringManager;
            this.f38182i = lowLevelSettingsCatalog3;
            this.f38183j = interfaceC10177a;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CustomizableLinkMovementMethod mo40893invoke(Dialog dialog, View noteView) {
            Intrinsics3.m34267g(dialog, "<anonymous parameter 0>");
            Intrinsics3.m34267g(noteView, "noteView");
            return new CustomizableLinkMovementMethod(noteView, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("enableDns", new a(noteView, this.f38181e, this.f38182i, this.f38183j))});
        }
    }

    /* JADX INFO: renamed from: o2.a0$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12028y extends Lambda implements InterfaceC10177a<SettingText> {
        public C12028y() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            LowLevelSettingsCatalog3 lowLevelSettingsCatalog3 = LowLevelSettingsCatalog3.this;
            return lowLevelSettingsCatalog3.m35761M(lowLevelSettingsCatalog3.dnsFilteringManager.mo40112m3());
        }
    }

    /* JADX INFO: renamed from: o2.a0$y0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "", "value", "Lo2/O$e;", "a", "(Ljava/util/List;)Lo2/O$e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12029y0 extends Lambda implements Function1<List<? extends String>, LowLevelSettingActions.e> {
        public C12029y0() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.e invoke(List<String> value) {
            Intrinsics3.m34267g(value, "value");
            LowLevelSettingsCatalog3.this.protectionSettingsManager.mo13725w0(_Collections.m28223u0(value, "\n", null, null, 0, null, null, 62, null));
            return null;
        }
    }

    /* JADX INFO: renamed from: o2.a0$y1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"T", "Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y1 extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StaticSettingId f38194e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingKey.Static f38195i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10191o<SettingHost, Context, InterfaceC10177a<Unit>, LowLevelSettingActions.a> f38196j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<T> f38197k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ LowLevelSettingsCatalog3 f38198l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ LowLevelSettingActions.EditDialogSpec<T> f38199m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ int f38200n;

        /* JADX INFO: renamed from: o2.a0$y1$a */
        /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10191o<SettingHost, Context, InterfaceC10177a<Unit>, LowLevelSettingActions.a> f38201e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38202i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f38203j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f38204k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<T> f38205l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ LowLevelSettingsCatalog3 f38206m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ LowLevelSettingActions.EditDialogSpec<T> f38207n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ int f38208o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ int f38209p;

            /* JADX INFO: renamed from: o2.a0$y1$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11634a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38210e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ LowLevelSettingActions.EditDialogSpec<T> f38211i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f38212j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f38213k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ LowLevelSettingActions.a f38214l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ T f38215m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ View f38216n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ InterfaceC10177a<Unit> f38217o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11634a(SettingHost settingHost, LowLevelSettingActions.EditDialogSpec<T> editDialogSpec, int i10, int i11, LowLevelSettingActions.a aVar, T t10, View view, InterfaceC10177a<Unit> interfaceC10177a) {
                    super(0);
                    this.f38210e = settingHost;
                    this.f38211i = editDialogSpec;
                    this.f38212j = i10;
                    this.f38213k = i11;
                    this.f38214l = aVar;
                    this.f38215m = t10;
                    this.f38216n = view;
                    this.f38217o = interfaceC10177a;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    LowLevelSettingActions.f37827a.m35624m(this.f38210e, this.f38211i, this.f38212j, this.f38213k, this.f38214l, this.f38215m, this.f38216n, this.f38217o);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC10191o<? super SettingHost, ? super Context, ? super InterfaceC10177a<Unit>, LowLevelSettingActions.a> interfaceC10191o, SettingHost settingHost, View view, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<? extends T> interfaceC10177a2, LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, LowLevelSettingActions.EditDialogSpec<T> editDialogSpec, int i10, int i11) {
                super(0);
                this.f38201e = interfaceC10191o;
                this.f38202i = settingHost;
                this.f38203j = view;
                this.f38204k = interfaceC10177a;
                this.f38205l = interfaceC10177a2;
                this.f38206m = lowLevelSettingsCatalog3;
                this.f38207n = editDialogSpec;
                this.f38208o = i10;
                this.f38209p = i11;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                InterfaceC10191o<SettingHost, Context, InterfaceC10177a<Unit>, LowLevelSettingActions.a> interfaceC10191o = this.f38201e;
                SettingHost settingHost = this.f38202i;
                Context context = this.f38203j.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                SerialWorkExecutor2.m34952a(this.f38206m.threading.mo34953a(), new C11634a(this.f38202i, this.f38207n, this.f38208o, this.f38209p, interfaceC10191o.invoke(settingHost, context, this.f38204k), this.f38205l.invoke(), this.f38203j, this.f38204k));
            }
        }

        /* JADX INFO: renamed from: o2.a0$y1$b */
        /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SettingHost f38218e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingKey.Static f38219i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SettingHost settingHost, SettingKey.Static r10) {
                super(0);
                this.f38218e = settingHost;
                this.f38219i = r10;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C12032c0.m35905b(this.f38218e, this.f38219i, ToggleOutcome.a.f37822a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public y1(StaticSettingId staticSettingId, SettingKey.Static r10, InterfaceC10191o<? super SettingHost, ? super Context, ? super InterfaceC10177a<Unit>, LowLevelSettingActions.a> interfaceC10191o, InterfaceC10177a<? extends T> interfaceC10177a, LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, LowLevelSettingActions.EditDialogSpec<T> editDialogSpec, int i10) {
            super(2);
            this.f38194e = staticSettingId;
            this.f38195i = r10;
            this.f38196j = interfaceC10191o;
            this.f38197k = interfaceC10177a;
            this.f38198l = lowLevelSettingsCatalog3;
            this.f38199m = editDialogSpec;
            this.f38200n = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m35870a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            int iM35606c = LowLevelSettingsCatalog.f37820a.m35606c(this.f38194e);
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(this.f38196j, host, sourceView, new b(host, this.f38195i), this.f38197k, this.f38198l, this.f38199m, iM35606c, this.f38200n));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35870a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.a0$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(Ljava/lang/Long;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12030z extends Lambda implements Function1<Long, Boolean> {
        public C12030z() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Long l10) {
            return Boolean.valueOf(LowLevelSettingsCatalog3.this.dnsFilteringManager.mo40041H9(l10));
        }
    }

    /* JADX INFO: renamed from: o2.a0$z0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"Lo2/z0;", "<anonymous parameter 0>", "Landroid/content/Context;", "<anonymous parameter 1>", "Lkotlin/Function0;", "Le7/E;", "<anonymous parameter 2>", "Lo2/O$a;", "a", "(Lo2/z0;Landroid/content/Context;Lt7/a;)Lo2/O$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C12031z0 extends Lambda implements InterfaceC10191o<SettingHost, Context, InterfaceC10177a<? extends Unit>, LowLevelSettingActions.a> {

        /* JADX INFO: renamed from: e */
        public static final C12031z0 f38221e = new C12031z0();

        public C12031z0() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LowLevelSettingActions.a invoke(SettingHost settingHost, Context context, InterfaceC10177a<Unit> interfaceC10177a) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 0>");
            Intrinsics3.m34267g(context, "<anonymous parameter 1>");
            return LowLevelSettingActions.a.INSTANCE.m35630a();
        }
    }

    /* JADX INFO: renamed from: o2.a0$z1 */
    /* JADX INFO: compiled from: LowLevelSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"T", "Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z1 extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f38223i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<SettingText> f38224j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public z1(int i10, InterfaceC10177a<? extends SettingText> interfaceC10177a) {
            super(0);
            this.f38223i = i10;
            this.f38224j = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return LowLevelSettingsCatalog3.this.m35770Z(this.f38223i, this.f38224j.invoke());
        }
    }

    public LowLevelSettingsCatalog3(DnsFilteringManager dnsFilteringManager, ProtectionSettingsManager protectionSettingsManager, VpnSettingsManager vpnSettingsManager, PrivateDnsConflictManager privateDnsConflictManager, SamsungPayManager samsungPayManager, ProcessManager processManager, AndroidPermissionManager androidPermissionManager, FilteringManager filteringManager, HttpsFilteringManager httpsFilteringManager, OutboundProxyManager outboundProxyManager, UiSettingsManager uiSettingsManager, DistributionManager distributionManager, Links links, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.samsungPayManager = samsungPayManager;
        this.processManager = processManager;
        this.androidPermissionManager = androidPermissionManager;
        this.filteringManager = filteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.uiSettingsManager = uiSettingsManager;
        this.distributionManager = distributionManager;
        this.links = links;
        this.threading = threading;
        this.dnsNoteKeys = Sets2.m28326i(StorageKey2.DnsEnabled, StorageKey2.RoutingMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public static /* synthetic */ SettingDescriptor m35723O(LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, StaticSettingId staticSettingId, SettingCategory settingCategory, LowLevelSettingActions.EditDialogSpec editDialogSpec, InterfaceC10191o interfaceC10191o, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, InterfaceC10177a interfaceC10177a3, Set set, Set set2, int i10, Object obj) {
        return lowLevelSettingsCatalog3.m35762N(staticSettingId, settingCategory, editDialogSpec, interfaceC10191o, interfaceC10177a, (i10 & 32) != 0 ? null : interfaceC10177a2, (i10 & 64) != 0 ? null : interfaceC10177a3, (i10 & 128) != 0 ? Sets2.m28321d() : set, (i10 & 256) != 0 ? Sets2.m28321d() : set2);
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ SettingDescriptor m35724Q(LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, StaticSettingId staticSettingId, SettingCategory settingCategory, SettingBehavior settingBehavior, RowDynamic rowDynamic, Integer num, int i10, Object obj) {
        return lowLevelSettingsCatalog3.m35763P(staticSettingId, settingCategory, settingBehavior, (i10 & 8) != 0 ? null : rowDynamic, (i10 & 16) != 0 ? null : num);
    }

    /* JADX INFO: renamed from: S */
    public static /* synthetic */ SettingDescriptor m35725S(LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, StaticSettingId staticSettingId, SettingCategory settingCategory, SettingBehavior.Toggle toggle, RowDynamic rowDynamic, Integer num, int i10, Object obj) {
        return lowLevelSettingsCatalog3.m35764R(staticSettingId, settingCategory, toggle, (i10 & 8) != 0 ? null : rowDynamic, (i10 & 16) != 0 ? null : num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: U */
    public static /* synthetic */ SettingDescriptor m35726U(LowLevelSettingsCatalog3 lowLevelSettingsCatalog3, StaticSettingId staticSettingId, SettingCategory settingCategory, SettingBehavior settingBehavior, InterfaceC10177a interfaceC10177a, Function1 function1, InterfaceC10177a interfaceC10177a2, Set set, Set set2, int i10, Object obj) {
        return lowLevelSettingsCatalog3.m35765T(staticSettingId, settingCategory, settingBehavior, interfaceC10177a, (i10 & 16) != 0 ? null : function1, (i10 & 32) != 0 ? null : interfaceC10177a2, (i10 & 64) != 0 ? Sets2.m28321d() : set, (i10 & 128) != 0 ? Sets2.m28321d() : set2);
    }

    /* JADX INFO: renamed from: C */
    public final SettingText m35751C(String str) {
        return new SettingText.Raw(str, str);
    }

    /* JADX INFO: renamed from: D */
    public final SettingText m35752D(RoutingMode routingMode) {
        int i10 = C11973a.f38109e[routingMode.ordinal()];
        if (i10 == 1 || i10 == 2) {
            SettingText.Resource resource = new SettingText.Resource(C7996l.f29455Vp, null, 2, null);
            return resource;
        }
        if (i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: E */
    public final List<SettingDescriptor> m35753E() {
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36163j = settingCategories.m36163j();
        SettingCategory settingCategoryM36169p = settingCategories.m36169p();
        SettingCategory settingCategoryM36166m = settingCategories.m36166m();
        SettingCategory settingCategoryM36167n = settingCategories.m36167n();
        C11985e c11985e = new C11985e();
        C12002l c12002l = new C12002l();
        C11994h c11994h = new C11994h();
        C11991g c11991g = new C11991g();
        C12000k c12000k = new C12000k();
        C11982d c11982d = new C11982d();
        C11976b c11976b = new C11976b();
        C11998j c11998j = new C11998j();
        C11979c c11979c = new C11979c();
        q1 q1Var = new q1();
        Set<? extends SettingKey> setM28320c = SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.NetworkRoutingMode));
        Set setM28326i = Sets2.m28326i(new SettingKey.Static(StaticSettingId.HttpsFilteringEnabled), new SettingKey.Static(StaticSettingId.NetworkHttpsFiltering));
        C11988f c11988f = new C11988f();
        C11996i c11996i = new C11996i();
        SettingDescriptor settingDescriptorM35725S = m35725S(this, StaticSettingId.LowLevelDnsUseSystemDnsResolver, settingCategoryM36163j, Function0.m35599b(new F(), new Q()), new RowDynamic(null, c12002l, c12000k, null, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsUseSystemDnsResolverForAutomaticDns), null, 153, null), null, 16, null);
        SettingDescriptor settingDescriptorM35726U = m35726U(this, StaticSettingId.LowLevelDnsFallbackUpstreams, settingCategoryM36163j, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27852a5, null, 2, null)), new C11977b0(), null, c11985e, setM28320c, _Sets.m28330m(_Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsFallbackUpstreamsType), StorageKey2.DnsFallbackUpstreams), 16, null);
        StaticSettingId staticSettingId = StaticSettingId.LowLevelDnsFallbackDomains;
        LowLevelSettingActions lowLevelSettingActions = LowLevelSettingActions.f37827a;
        SettingDescriptor settingDescriptorM35723O = m35723O(this, staticSettingId, settingCategoryM36163j, lowLevelSettingActions.m35620h(C7996l.f29707bn, Integer.valueOf(C7996l.f29229QE), new C12005m0()), new C12027x0(), new I0(), null, c11985e, setM28320c, this.dnsNoteKeys, 32, null);
        SettingDescriptor settingDescriptorM35725S2 = m35725S(this, StaticSettingId.LowLevelDnsDetectSearchDomains, settingCategoryM36163j, Function0.m35599b(new T0(), new C11987e1()), new RowDynamic(null, c11985e, c11982d, null, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsDetectSearchDomains), null, 153, null), null, 16, null);
        SettingDescriptor settingDescriptorM35726U2 = m35726U(this, StaticSettingId.LowLevelDnsBootstrapUpstreams, settingCategoryM36163j, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27840Z4, null, 2, null)), new p1(), null, c11985e, setM28320c, _Sets.m28330m(_Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsBootstrapUpstreamsType), StorageKey2.DnsBootstrapUpstreams), 16, null);
        SettingDescriptor settingDescriptorM35726U3 = m35726U(this, StaticSettingId.LowLevelDnsAdBlockRulesBlockingMode, settingCategoryM36163j, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27829Y4, C12022v.f38173e)), new C12024w(), null, c11985e, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsAdBlockingRulesBlockingType), 16, null);
        SettingDescriptor settingDescriptorM35726U4 = m35726U(this, StaticSettingId.LowLevelDnsHostsRulesBlockingMode, settingCategoryM36163j, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27829Y4, C12026x.f38179e)), new C12028y(), null, c11985e, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsHostsRulesBlockingType), 16, null);
        SettingDescriptor settingDescriptorM35762N = m35762N(StaticSettingId.LowLevelDnsRequestTimeout, settingCategoryM36163j, lowLevelSettingActions.m35621i(C7996l.f30221nn, Integer.valueOf(C7996l.f30050jo), new C12030z()), new A(), new B(), new C(), c11985e, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsRequestTimeout));
        SettingDescriptor settingDescriptorM35762N2 = m35762N(StaticSettingId.LowLevelDnsBlockedResponseTtl, settingCategoryM36163j, LowLevelSettingActions.m35614j(lowLevelSettingActions, C7996l.f30307pn, null, new D(), 2, null), new E(), new G(), new H(), c11985e, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsBlockedResponseTtlSecs));
        SettingDescriptor settingDescriptorM35762N3 = m35762N(StaticSettingId.LowLevelDnsCacheSize, settingCategoryM36163j, LowLevelSettingActions.m35614j(lowLevelSettingActions, C7996l.f29578Ym, null, new I(), 2, null), new J(), new K(), new L(), c11985e, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsCacheSize));
        SettingDescriptor settingDescriptorM35725S3 = m35725S(this, StaticSettingId.LowLevelDnsBlockEch, settingCategoryM36163j, Function0.m35599b(new M(), new N()), new RowDynamic(null, c11985e, c11982d, c11988f, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.DnsBlockEch), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S4 = m35725S(this, StaticSettingId.LowLevelDnsTryHttp3ForDoH, settingCategoryM36163j, Function0.m35599b(new O(), new P()), new RowDynamic(null, c11985e, c11982d, c11988f, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.TryHttp3ForDoH), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S5 = m35725S(this, StaticSettingId.LowLevelDnsServfailOnUpstreamsFailure, settingCategoryM36163j, Function0.m35599b(new R(), new S()), new RowDynamic(null, c11985e, c11982d, c11988f, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.EnableServfailOnUpstreamsFailure), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S6 = m35725S(this, StaticSettingId.LowLevelDnsFallbackForNonFallbackDomains, settingCategoryM36163j, Function0.m35599b(new T(), new U()), new RowDynamic(null, c11985e, c11982d, c11988f, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.EnableFallbackForNonFallbackDomains), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S7 = m35725S(this, StaticSettingId.LowLevelDnsUpstreamsValidation, settingCategoryM36163j, Function0.m35599b(new V(), new W()), new RowDynamic(null, c11985e, c11982d, c11988f, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.EnableUpstreamsValidation), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35765T = m35765T(StaticSettingId.LowLevelDnsFilterSecureDns, settingCategoryM36163j, Function0.m35598a(new SettingRoute(C7990f.f27887d5, null, 2, null), new X(), new Y()), new Z(), c11982d, c11985e, setM28320c, _Sets.m28330m(_Sets.m28330m(this.dnsNoteKeys, StorageKey2.FilterSecureDnsEnabled), StorageKey2.FilterSecureDnsType));
        SettingDescriptor settingDescriptorM35725S8 = m35725S(this, StaticSettingId.LowLevelDnsPostQuantumCryptography, settingCategoryM36163j, Function0.m35599b(new C11974a0(), new C11980c0()), new RowDynamic(null, c11985e, c11982d, c11988f, null, setM28320c, _Sets.m28330m(this.dnsNoteKeys, StorageKey2.PostQuantumCryptographyEnabled), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35764R = m35764R(StaticSettingId.LowLevelFilteringHarCapture, settingCategories.m36164k(), Function0.m35599b(new C11983d0(), new C11986e0()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.WriteHAR), null, 191, null), Integer.valueOf(C7996l.f30051jp));
        StaticSettingId staticSettingId2 = StaticSettingId.LowLevelHttpsEnableEch;
        SettingCategory settingCategoryM36165l = settingCategories.m36165l();
        SettingBehavior.Toggle toggleM35599b = Function0.m35599b(new C11989f0(), new C11992g0());
        StorageKey2 storageKey2 = StorageKey2.HttpsFilteringEnabled;
        SettingDescriptor settingDescriptorM35725S9 = m35725S(this, staticSettingId2, settingCategoryM36165l, toggleM35599b, new RowDynamic(null, c11994h, c11991g, c11996i, null, setM28326i, Sets2.m28326i(storageKey2, StorageKey2.EnableECH), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S10 = m35725S(this, StaticSettingId.LowLevelHttpsOcspCheck, settingCategories.m36165l(), Function0.m35599b(new C11995h0(), new C11997i0()), new RowDynamic(null, c11994h, c11991g, c11996i, null, setM28326i, Sets2.m28326i(storageKey2, StorageKey2.EnableOSCP), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S11 = m35725S(this, StaticSettingId.LowLevelHttpsHttp3Filtering, settingCategories.m36165l(), Function0.m35599b(new C11999j0(), new C12001k0()), new RowDynamic(null, c11994h, c11991g, c11996i, null, setM28326i, Sets2.m28326i(storageKey2, StorageKey2.Http3FilteringEnabled), null, 145, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S12 = m35725S(this, StaticSettingId.LowLevelProxyFilterDnsRequests, settingCategories.m36168o(), Function0.m35599b(new C12003l0(), new C12007n0()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.OutboundProxyAllowToFilterDnsRequests), null, 191, null), null, 16, null);
        SettingDescriptor settingDescriptorM35723O2 = m35723O(this, StaticSettingId.LowLevelProtectionPortRanges, settingCategoryM36169p, lowLevelSettingActions.m35622k(this.protectionSettingsManager), C12009o0.f38152e, new C12011p0(), null, null, null, null, 480, null);
        SettingDescriptor settingDescriptorM35725S13 = m35725S(this, StaticSettingId.LowLevelProtectionRemovedHtmlLog, settingCategoryM36169p, Function0.m35599b(new C12013q0(), new C12015r0()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.RemovedHtmlLogEnabled), null, 191, null), null, 16, null);
        SettingDescriptor settingDescriptorM35725S14 = m35725S(this, StaticSettingId.LowLevelProtectionScriptletsDebugging, settingCategoryM36169p, Function0.m35599b(new C12017s0(), new C12019t0()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.ScriptletsDebuggingEnabled), null, 191, null), null, 16, null);
        StaticSettingId staticSettingId3 = StaticSettingId.LowLevelProtectionExcludedApps;
        LowLevelSettingActions.EditDialogSpec<List<String>> editDialogSpecM35620h = lowLevelSettingActions.m35620h(C7996l.f29620Zm, Integer.valueOf(C7996l.f29664an), new C12021u0());
        StorageKey2 storageKey3 = StorageKey2.RoutingMode;
        List<SettingDescriptor> listM28627p = Collections4.m28627p(settingDescriptorM35725S, settingDescriptorM35726U, settingDescriptorM35723O, settingDescriptorM35725S2, settingDescriptorM35726U2, settingDescriptorM35726U3, settingDescriptorM35726U4, settingDescriptorM35762N, settingDescriptorM35762N2, settingDescriptorM35762N3, settingDescriptorM35725S3, settingDescriptorM35725S4, settingDescriptorM35725S5, settingDescriptorM35725S6, settingDescriptorM35725S7, settingDescriptorM35765T, settingDescriptorM35725S8, settingDescriptorM35764R, settingDescriptorM35725S9, settingDescriptorM35725S10, settingDescriptorM35725S11, settingDescriptorM35725S12, settingDescriptorM35723O2, settingDescriptorM35725S13, settingDescriptorM35725S14, m35723O(this, staticSettingId3, settingCategoryM36169p, editDialogSpecM35620h, new C12023v0(), new C12025w0(), null, c11998j, setM28320c, SetsJVM.m28320c(storageKey3), 32, null), m35723O(this, StaticSettingId.LowLevelProtectionBypassQuicPackages, settingCategoryM36169p, lowLevelSettingActions.m35620h(C7996l.f30135ln, Integer.valueOf(C7996l.f30178mn), new C12029y0()), C12031z0.f38221e, new A0(), null, null, null, null, 480, null), m35725S(this, StaticSettingId.LowLevelProtectionReconfigureAutoProxy, settingCategoryM36169p, Function0.m35599b(new B0(), new C0()), new RowDynamic(null, c11979c, c11976b, null, null, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.ReconfigureAutoProxyOnNetworkChange), null, 153, null), null, 16, null), m35725S(this, StaticSettingId.LowLevelProtectionIpv6Filtering, settingCategoryM36169p, Function0.m35599b(new D0(), new E0()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.IPv6FilteringEnabled), null, 191, null), null, 16, null), m35723O(this, StaticSettingId.LowLevelProtectionExcludedIpv4Routes, settingCategoryM36169p, lowLevelSettingActions.m35620h(C7996l.f29792dn, Integer.valueOf(C7996l.f29878fn), new F0()), new G0(), new H0(), null, c11998j, setM28320c, SetsJVM.m28320c(storageKey3), 32, null), m35723O(this, StaticSettingId.LowLevelProtectionExcludedIpv6Routes, settingCategoryM36169p, lowLevelSettingActions.m35620h(C7996l.f29792dn, Integer.valueOf(C7996l.f29964hn), new J0()), new K0(), new L0(), null, c11998j, setM28320c, SetsJVM.m28320c(storageKey3), 32, null), m35724Q(this, StaticSettingId.LowLevelProtectionTcpKeepAlive, settingCategoryM36169p, Function0.m35598a(new SettingRoute(C7990f.f27864b5, null, 2, null), new M0(), new N0()), new RowDynamic(new O0(), null, null, null, null, null, Sets2.m28326i(StorageKey2.TcpKeepAliveProbes, StorageKey2.TcpKeepAliveIdleTimeSeconds, StorageKey2.TcpKeepAliveTimeoutSeconds), null, 190, null), null, 16, null), m35762N(StaticSettingId.LowLevelVpnRevocationRecoveryDelay, settingCategoryM36166m, LowLevelSettingActions.m35614j(lowLevelSettingActions, C7996l.f29536Xm, null, new P0(), 2, null), new Q0(), new R0(), new S0(), q1Var, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.VpnRevocationRecoveryDelay)), m35762N(StaticSettingId.LowLevelVpnRevocationRecoveryRescheduleDelay, settingCategoryM36166m, LowLevelSettingActions.m35614j(lowLevelSettingActions, C7996l.f29536Xm, null, new U0(), 2, null), new V0(), new W0(), new X0(), q1Var, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.VpnRevocationRecoveryRescheduleDelay)), m35762N(StaticSettingId.LowLevelVpnMtu, settingCategoryM36166m, lowLevelSettingActions.m35619g(C7996l.f30007in, Integer.valueOf(C7996l.f30138lq), new Y0()), new Z0(), new C11975a1(), new C11978b1(), q1Var, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.Mtu)), m35725S(this, StaticSettingId.LowLevelVpnWritePcap, settingCategoryM36166m, Function0.m35599b(new C11981c1(), new C11984d1()), new RowDynamic(null, q1Var, null, null, null, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.WritePcap), null, 157, null), null, 16, null), m35725S(this, StaticSettingId.LowLevelVpnIncludeGateway, settingCategoryM36166m, Function0.m35599b(new C11990f1(), new C11993g1()), new RowDynamic(null, q1Var, null, null, null, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.IncludeGateway), null, 157, null), null, 16, null), m35762N(StaticSettingId.LowLevelVpnIpv4Address, settingCategoryM36166m, lowLevelSettingActions.m35616d(C7996l.f29835en, new h1()), new i1(), new j1(), new k1(), q1Var, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.IPv4Address)), m35725S(this, StaticSettingId.LowLevelVpnForceIpv4DefaultRoute, settingCategoryM36166m, Function0.m35599b(new l1(), new m1()), new RowDynamic(null, q1Var, null, null, null, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.ForceIPv4DefaultRoute), null, 157, null), null, 16, null), m35725S(this, StaticSettingId.LowLevelVpnForceIpv4ComplexRoute, settingCategoryM36166m, Function0.m35599b(new n1(), new o1()), new RowDynamic(null, q1Var, null, null, null, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.ForceIPv4ComplexRoute), null, 157, null), null, 16, null), m35762N(StaticSettingId.LowLevelVpnIpv6Address, settingCategoryM36166m, lowLevelSettingActions.m35616d(C7996l.f29921gn, new C12004m()), new C12006n(), new C12008o(), new C12010p(), q1Var, setM28320c, Sets2.m28326i(storageKey3, StorageKey2.IPv6Address)), m35725S(this, StaticSettingId.LowLevelMiscDeveloperTools, settingCategoryM36167n, Function0.m35599b(new C12012q(), new C12014r()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.ShowDeveloperToolsOnHomeScreen), null, 191, null), null, 16, null), m35725S(this, StaticSettingId.LowLevelMiscSimplifiedUiMode, settingCategoryM36167n, Function0.m35599b(new C12016s(), new C12018t()), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.SimplifiedUiMode), null, 191, null), null, 16, null), m35725S(this, StaticSettingId.LowLevelMiscSamsungPayDetection, settingCategoryM36167n, m35768X(this.samsungPayManager, this.processManager, this.androidPermissionManager, this.links.mo1656m("low_level_preferences")), new RowDynamic(null, null, null, null, null, null, SetsJVM.m28320c(StorageKey2.EnableSamsungPayDetection), null, 191, null), null, 16, null), m35724Q(this, StaticSettingId.LowLevelMiscExportDatabase, settingCategoryM36167n, new SettingBehavior.Action(new SettingBehavior.BodyAction(C12020u.f38169e)), null, null, 24, null));
        if (AndroidVersion.f36465a.m33748e()) {
            return listM28627p;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28627p) {
            if (!Intrinsics3.m34262b(((SettingDescriptor) obj).getKey(), new SettingKey.Static(StaticSettingId.LowLevelDnsUseSystemDnsResolver))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public final LowLevelSettingActions.a m35754F(Context context, DnsFilteringManager dnsFilteringManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictManager privateDnsConflictManager, InterfaceC10177a<Unit> onValueWritten) {
        Function1 t1Var;
        Function1 w1Var;
        boolean z9 = true;
        boolean z10 = !dnsFilteringManager.mo40089d2();
        RoutingMode routingModeMo13726w3 = protectionSettingsManager.mo13726w3();
        PrivateDnsConflict privateDnsConflictM39504a = PrivateDnsConflictManager.a.m39504a(privateDnsConflictManager, false, 1, null);
        if (privateDnsConflictM39504a instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else if (!(privateDnsConflictM39504a instanceof PrivateDnsConflict.Detected)) {
            throw new NoWhenBranchMatchedException();
        }
        String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
        if (z10) {
            t1Var = new r1(context);
        } else if (routingModeMo13726w3 == RoutingMode.ManualProxy) {
            t1Var = new s1(context);
        } else {
            t1Var = z9 ? new t1(context) : null;
        }
        if (z10) {
            w1Var = new u1(context, strM40367c);
        } else if (routingModeMo13726w3 == RoutingMode.ManualProxy) {
            w1Var = new v1(context);
        } else {
            w1Var = z9 ? new w1(context) : null;
        }
        return new LowLevelSettingActions.a(t1Var, w1Var, z10 ? new x1(dnsFilteringManager, this, onValueWritten) : null);
    }

    /* JADX INFO: renamed from: G */
    public final SettingText m35755G(boolean dnsModuleEnabled, RoutingMode routingMode, boolean privateDnsDetected) {
        SettingText.Resource resource;
        if (!dnsModuleEnabled) {
            resource = new SettingText.Resource(C7996l.f29922go, null, 2, null);
        } else if (routingMode == RoutingMode.ManualProxy) {
            resource = new SettingText.Resource(C7996l.f28909Ip, null, 2, null);
        } else {
            if (!privateDnsDetected) {
                return null;
            }
            resource = new SettingText.Resource(C7996l.f29245Qp, null, 2, null);
        }
        return resource;
    }

    /* JADX INFO: renamed from: H */
    public final List<String> m35756H(List<PortRange> ranges) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(ranges, 10));
        for (PortRange portRange : ranges) {
            arrayList.add(portRange.getFirstPort() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + portRange.getLastPort());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: I */
    public final SettingText m35757I(boolean httpsFilteringEnabled, boolean httpsCaInstalled) {
        SettingText.Resource resource;
        if (!httpsFilteringEnabled) {
            resource = new SettingText.Resource(C7996l.f29966hp, null, 2, null);
        } else {
            if (httpsCaInstalled) {
                return null;
            }
            resource = new SettingText.Resource(C7996l.f29923gp, null, 2, null);
        }
        return resource;
    }

    /* JADX INFO: renamed from: J */
    public final SettingText m35758J(DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType, List<String> list) {
        String strM28223u0;
        int i10 = C11973a.f38107c[dnsBootstrapUpstreamsType.ordinal()];
        if (i10 == 1) {
            return new SettingText.Resource(C7996l.f29285Rn, null, 2, null);
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        List listM28187U0 = _Collections.m28187U0(list, 2);
        List list2 = listM28187U0.isEmpty() ^ true ? listM28187U0 : null;
        if (list2 == null || (strM28223u0 = _Collections.m28223u0(list2, "\n", null, null, 0, null, null, 62, null)) == null) {
            return null;
        }
        return m35751C(strM28223u0);
    }

    /* JADX INFO: renamed from: K */
    public final SettingText m35759K(DnsFallbackUpstreamsType dnsFallbackUpstreamsType, List<String> list) {
        SettingText.Resource resource;
        String strM28223u0;
        int i10 = C11973a.f38106b[dnsFallbackUpstreamsType.ordinal()];
        if (i10 == 1) {
            resource = new SettingText.Resource(C7996l.f29285Rn, null, 2, null);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                List listM28187U0 = _Collections.m28187U0(list, 2);
                List list2 = listM28187U0.isEmpty() ^ true ? listM28187U0 : null;
                if (list2 == null || (strM28223u0 = _Collections.m28223u0(list2, "\n", null, null, 0, null, null, 62, null)) == null) {
                    return null;
                }
                return m35751C(strM28223u0);
            }
            resource = new SettingText.Resource(C7996l.f29495Wn, null, 2, null);
        }
        return resource;
    }

    /* JADX INFO: renamed from: L */
    public final SettingText m35760L(FilterSecureDnsType filterSecureDnsType) {
        int i10 = C11973a.f38108d[filterSecureDnsType.ordinal()];
        if (i10 == 1) {
            return new SettingText.Resource(C7996l.f29708bo, null, 2, null);
        }
        if (i10 == 2) {
            return new SettingText.Resource(C7996l.f29750co, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: M */
    public final SettingText m35761M(DnsProxySettings.BlockingMode blockingMode) {
        int i10 = C11973a.f38105a[blockingMode.ordinal()];
        if (i10 == 1) {
            return new SettingText.Resource(C7996l.f29032Lm, null, 2, null);
        }
        if (i10 == 2) {
            return new SettingText.Resource(C7996l.f28990Km, null, 2, null);
        }
        if (i10 == 3) {
            return new SettingText.Resource(C7996l.f29074Mm, null, 2, null);
        }
        if (i10 == 4) {
            return new SettingText.Resource(C7996l.f28948Jm, null, 2, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: N */
    public final <T> SettingDescriptor m35762N(StaticSettingId id, SettingCategory category, LowLevelSettingActions.EditDialogSpec<T> spec, InterfaceC10191o<? super SettingHost, ? super Context, ? super InterfaceC10177a<Unit>, LowLevelSettingActions.a> notes, InterfaceC10177a<? extends T> input, InterfaceC10177a<? extends SettingText> value, InterfaceC10177a<? extends SettingText> note, Set<? extends SettingKey> deps, Set<? extends StorageKey2> storageKeys) {
        int iM35604a = LowLevelSettingsCatalog.f37820a.m35604a(id);
        return m35724Q(this, id, category, new SettingBehavior.Action(new SettingBehavior.BodyAction(new y1(id, new SettingKey.Static(id), notes, input, this, spec, iM35604a))), new RowDynamic(value != null ? new z1(iM35604a, value) : null, note, null, null, null, deps, storageKeys, null, 156, null), null, 16, null);
    }

    /* JADX INFO: renamed from: P */
    public final SettingDescriptor m35763P(StaticSettingId id, SettingCategory category, SettingBehavior behavior, RowDynamic dynamic, @StringRes Integer note) {
        LowLevelSettingsCatalog2 lowLevelSettingsCatalog2M35605b = LowLevelSettingsCatalog.f37820a.m35605b(id);
        SettingKey.Static r10 = new SettingKey.Static(id);
        SettingText.Resource resource = new SettingText.Resource(lowLevelSettingsCatalog2M35605b.getTitle(), null, 2, null);
        Integer description = lowLevelSettingsCatalog2M35605b.getDescription();
        return new SettingDescriptor(r10, category, resource, description != null ? new SettingText.Resource(description.intValue(), null, 2, null) : null, note != null ? new SettingText.Resource(note.intValue(), null, 2, null) : null, null, null, behavior, dynamic, false, TypedValues.Motion.TYPE_DRAW_PATH, null);
    }

    /* JADX INFO: renamed from: R */
    public final SettingDescriptor m35764R(StaticSettingId id, SettingCategory category, SettingBehavior.Toggle behavior, RowDynamic dynamic, @StringRes Integer note) {
        return m35763P(id, category, behavior, dynamic, note);
    }

    /* JADX INFO: renamed from: T */
    public final SettingDescriptor m35765T(StaticSettingId id, SettingCategory category, SettingBehavior behavior, InterfaceC10177a<? extends SettingText> value, Function1<? super Boolean, ? extends ColorStrategy> colorStrategy, InterfaceC10177a<? extends SettingText> note, Set<? extends SettingKey> deps, Set<? extends StorageKey2> storageKeys) {
        return m35724Q(this, id, category, behavior, new RowDynamic(new A1(LowLevelSettingsCatalog.f37820a.m35604a(id), value), note, colorStrategy, null, null, deps, storageKeys, null, SyslogConstants.LOG_LOCAL3, null), null, 16, null);
    }

    /* JADX INFO: renamed from: V */
    public final LowLevelSettingActions.a m35766V(Context context, ProtectionSettingsManager protectionSettingsManager) {
        return new LowLevelSettingActions.a(C11973a.f38109e[protectionSettingsManager.mo13726w3().ordinal()] == 1 ? new B1(context) : null, null, null);
    }

    /* JADX INFO: renamed from: W */
    public final SettingText m35767W(RoutingMode routingMode) {
        int i10 = C11973a.f38109e[routingMode.ordinal()];
        if (i10 == 1) {
            return new SettingText.Resource(C7996l.f28909Ip, null, 2, null);
        }
        if (i10 == 2 || i10 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: X */
    public final SettingBehavior.Toggle m35768X(SamsungPayManager samsungPayManager, ProcessManager processManager, AndroidPermissionManager androidPermissionManager, String privacyUrl) {
        return new SettingBehavior.Toggle(new SettingBehavior.Switch(new C1(samsungPayManager), new D1(processManager, androidPermissionManager, privacyUrl, samsungPayManager)));
    }

    /* JADX INFO: renamed from: Y */
    public final SettingText m35769Y(boolean dnsModuleEnabled, RoutingMode routingMode, boolean privateDnsDetected) {
        if (!dnsModuleEnabled) {
            return new SettingText.Resource(C7996l.f29922go, null, 2, null);
        }
        if (routingMode != RoutingMode.LocalVpn) {
            return new SettingText.Resource(C7996l.f28867Hp, null, 2, null);
        }
        return privateDnsDetected ? new SettingText.Resource(C7996l.f29245Qp, null, 2, null) : new SettingText.Resource(C7996l.f30265oo, null, 2, null);
    }

    /* JADX INFO: renamed from: Z */
    public final SettingText m35770Z(int description, SettingText value) {
        return value == null ? new SettingText.Resource(description, null, 2, null) : new SettingText.Joined(Collections4.m28627p(new SettingText.Resource(description, null, 2, null), value), null, 2, null);
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        return m35753E();
    }

    /* JADX INFO: renamed from: a0 */
    public final LowLevelSettingActions.a m35771a0(SettingHost host, Context context, ProtectionSettingsManager protectionSettingsManager) {
        String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
        RoutingMode routingModeMo13726w3 = protectionSettingsManager.mo13726w3();
        int[] iArr = C11973a.f38109e;
        int i10 = iArr[routingModeMo13726w3.ordinal()];
        E1 e10 = (i10 == 1 || i10 == 3) ? new E1(context) : null;
        int i11 = iArr[protectionSettingsManager.mo13726w3().ordinal()];
        F1 f10 = (i11 == 1 || i11 == 3) ? new F1(context, strM40367c) : null;
        int i12 = iArr[protectionSettingsManager.mo13726w3().ordinal()];
        return new LowLevelSettingActions.a(e10, f10, (i12 == 1 || i12 == 3) ? new G1(host) : null);
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: b0 */
    public final SettingText m35772b0(RoutingMode routingMode) {
        int i10 = C11973a.f38109e[routingMode.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return null;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return new SettingText.Resource(C7996l.f28867Hp, null, 2, null);
    }
}
