package p241Y0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.LogLevel;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.CoreLibs;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p042E1.ProtectionSettingsStorage;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p086I5.RootState;
import p086I5.Scp343;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p262a1.SettingsManager;
import p316e0.ProtectionSettingsImpExData;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p528x3.CharSequenceExtensions3;
import p528x3.StringExtensions3;
import p528x3.StringListExtensions;
import p530x5.AssetsProvider;
import p546z1.PortRange;
import p546z1.StorageKey2;
import p560U3.TablePrinterPackager;
import p560U3.TablePrinterPackager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Y0.f, reason: use source file name */
/* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bA\u0018\u0000 ¥\u00012\u00020\u0001:\u0003¦\u0001`B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"JE\u0010)\u001a\u00020&2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020&0%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00100%H\u0002¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020&2\b\u0010$\u001a\u0004\u0018\u00010+2\u0014\u0010(\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u00100%H\u0002¢\u0006\u0004\b,\u0010-J+\u0010/\u001a\u00020&2\u0006\u0010$\u001a\u00020.2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00100%H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00106\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b6\u00105J\u001d\u00108\u001a\u00020\u00102\f\u0010$\u001a\b\u0012\u0004\u0012\u0002070#H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u00020:2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170#H\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010=\u001a\u00020&2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170#H\u0016¢\u0006\u0004\b=\u0010>J\u001d\u0010?\u001a\u00020&2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00170#H\u0016¢\u0006\u0004\b?\u0010>J\u0019\u0010@\u001a\u00020&2\b\u0010$\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010B\u001a\u00020&2\b\u0010$\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\bB\u0010AJ\u0017\u0010C\u001a\u00020&2\u0006\u0010$\u001a\u00020.H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020&2\u0006\u0010$\u001a\u00020.H\u0016¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u0010H\u0016¢\u0006\u0004\bF\u0010\"J\u000f\u0010G\u001a\u00020\u0010H\u0016¢\u0006\u0004\bG\u0010\"J\u000f\u0010H\u001a\u00020\u0010H\u0016¢\u0006\u0004\bH\u0010\"J\u000f\u0010I\u001a\u00020\u0010H\u0016¢\u0006\u0004\bI\u0010\"J\u000f\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bJ\u0010\"J\u000f\u0010K\u001a\u00020\u0010H\u0016¢\u0006\u0004\bK\u0010\"J\u000f\u0010L\u001a\u00020\u0010H\u0016¢\u0006\u0004\bL\u0010\"J\u000f\u0010M\u001a\u00020\u0010H\u0016¢\u0006\u0004\bM\u0010\"J\u000f\u0010N\u001a\u00020\u0010H\u0016¢\u0006\u0004\bN\u0010\"J\u000f\u0010O\u001a\u00020\u0010H\u0016¢\u0006\u0004\bO\u0010\"J\u000f\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010\"J\u000f\u0010Q\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010\"J\u000f\u0010R\u001a\u00020\u0010H\u0016¢\u0006\u0004\bR\u0010\"J\u000f\u0010S\u001a\u00020\u0010H\u0016¢\u0006\u0004\bS\u0010\"J\u000f\u0010T\u001a\u00020\u0010H\u0016¢\u0006\u0004\bT\u0010\"J\u000f\u0010U\u001a\u00020\u0010H\u0016¢\u0006\u0004\bU\u0010\"J\u000f\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\u00102\u0006\u0010Y\u001a\u00020VH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\u00102\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b^\u0010_R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u0002070#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010kR$\u0010q\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR$\u0010t\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR$\u0010x\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bu\u0010\u0019\"\u0004\bv\u0010wR$\u0010{\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\by\u0010\u0019\"\u0004\bz\u0010wR\u0014\u0010}\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u0019R'\u0010\u0082\u0001\u001a\u00020.2\u0006\u0010$\u001a\u00020.8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R)\u0010\u0087\u0001\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R'\u0010\u008a\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0088\u0001\u0010n\"\u0005\b\u0089\u0001\u0010pR'\u0010\u008d\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008b\u0001\u0010n\"\u0005\b\u008c\u0001\u0010pR\u0017\u0010\u0090\u0001\u001a\u00020+8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0017\u0010\u0092\u0001\u001a\u00020+8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0001\u0010\u008f\u0001R'\u0010\u0095\u0001\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0001\u0010\u0019\"\u0005\b\u0094\u0001\u0010wR'\u0010\u0098\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0096\u0001\u0010n\"\u0005\b\u0097\u0001\u0010pR'\u0010\u009b\u0001\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u0010\u0019\"\u0005\b\u009a\u0001\u0010wR'\u0010\u009e\u0001\u001a\u00020&2\u0006\u0010$\u001a\u00020&8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010n\"\u0005\b\u009d\u0001\u0010pR(\u0010¡\u0001\u001a\u00020.2\u0006\u0010$\u001a\u00020.8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u009f\u0001\u0010\u007f\"\u0006\b \u0001\u0010\u0081\u0001R(\u0010¤\u0001\u001a\u00020.2\u0006\u0010$\u001a\u00020.8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b¢\u0001\u0010\u007f\"\u0006\b£\u0001\u0010\u0081\u0001¨\u0006§\u0001"}, m34209d2 = {"LY0/f;", "LY0/c;", "LE1/P;", "storage", "La1/a;", "settingsManager", "LY0/d;", "assistant", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LE1/P;La1/a;LY0/d;Lm3/e;Lm3/N;)V", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "N6", "(Le4/b;)V", "Lcom/adguard/android/storage/RoutingMode;", "requestedMode", "Cb", "(Lcom/adguard/android/storage/RoutingMode;)Lcom/adguard/android/storage/RoutingMode;", "", "O2", "()Ljava/lang/String;", "S2", "c2", "e2", "LY0/f$c;", "list", "A5", "(LY0/f$c;)Ljava/lang/String;", "zb", "()V", "", "value", "Lkotlin/Function1;", "", "isValid", "write", "C7", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "", "o7", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z", "", "s6", "(ILkotlin/jvm/functions/Function1;)Z", "LY0/c$b;", "R2", "()LY0/c$b;", "Ab", "(Ljava/lang/Long;)V", "Bb", "Lz1/o;", "wb", "(Ljava/util/List;)V", "LY0/a;", "Y8", "(Ljava/util/List;)LY0/a;", "b8", "(Ljava/util/List;)Z", "na", "q8", "(Ljava/lang/Long;)Z", "fb", "q7", "(I)Z", "c7", "x8", "y5", "i9", "w6", "La", "Q9", "S9", "d4", "O4", "Ra", "O7", "U9", "F7", "Ya", "Ba", "X8", "Le0/a;", "K1", "()Le0/a;", "params", "U0", "(Le0/a;)V", "LY0/b;", "protectionSettingsFromLink", "ma", "(LY0/b;)V", "c", "LE1/P;", DateTokenConverter.CONVERTER_KEY, "La1/a;", "e", "LY0/d;", "Lm3/L;", "f", "Lm3/L;", "singleThread", "x", "()Ljava/util/List;", "portRanges", "Q1", "()Z", "m8", "(Z)V", "removedHtmlLogEnabled", "T1", "N9", "scriptletsDebuggingEnabled", "L1", "b2", "(Ljava/lang/String;)V", "excludedPackagesAndUids", "X", "w0", "quicBypassPackages", "f2", "certificatesCacheDir", "y0", "()I", "v4", "(I)V", "proxyPort", "w3", "()Lcom/adguard/android/storage/RoutingMode;", "b3", "(Lcom/adguard/android/storage/RoutingMode;)V", "routingMode", "u0", "ra", "reconfigureAutoProxyOnNetworkChange", "d0", "I6", "lastTimeProtectionEnabled", "h3", "()J", "vpnRevocationRecoveryDelay", "h1", "vpnRevocationRecoveryRescheduleDelay", "s1", "T9", "excludedIPv4Routes", "F1", "G9", "ipv6FilteringEnabled", "v0", "fa", "excludedIPv6Routes", "O", "T3", "tcpKeepAliveProbes", "K0", "xb", "tcpKeepAliveIdleTimeSeconds", "V", "yb", "tcpKeepAliveTimeoutSeconds", "g", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionSettingsManagerImpl implements ProtectionSettingsManager {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f12332h = LoggerFactory.f756a.m1215b(Reflection.m34216b(ProtectionSettingsManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProtectionSettingsManagerAssistant assistant;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: Y0.f$a */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Bus f12338i;

        /* JADX INFO: renamed from: Y0.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11013a extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
            public C11013a(Object obj) {
                super(1, obj, ProtectionSettingsManagerImpl.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m13779b(StorageChanged p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((ProtectionSettingsManagerImpl) this.receiver).m13757N6(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
                m13779b(storageChanged);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bus bus) {
            super(0);
            this.f12338i = bus;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionSettingsManagerImpl.this.m13778zb();
            this.f12338i.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new C11013a(ProtectionSettingsManagerImpl.this));
            ProtectionSettingsManagerImpl.f12332h.info("Protection settings manager is initialized");
        }
    }

    /* JADX INFO: renamed from: Y0.f$c */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LY0/f$c;", "", "<init>", "(Ljava/lang/String;I)V", "Default", "Problematic", "ExtremelyProblematic", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        Default,
        Problematic,
        ExtremelyProblematic;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: Y0.f$d */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12339a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f12340b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f12341c;

        static {
            int[] iArr = new int[StorageKey2.values().length];
            try {
                iArr[StorageKey2.LogLevel.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StorageKey2.RemovedHtmlLogEnabled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StorageKey2.ScriptletsDebuggingEnabled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12339a = iArr;
            int[] iArr2 = new int[RoutingMode.values().length];
            try {
                iArr2[RoutingMode.AutoProxy.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RoutingMode.LocalVpn.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RoutingMode.ManualProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f12340b = iArr2;
            int[] iArr3 = new int[c.values().length];
            try {
                iArr3[c.ExtremelyProblematic.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[c.Problematic.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[c.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            f12341c = iArr3;
        }
    }

    /* JADX INFO: renamed from: Y0.f$e */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final e f12342e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            C0661e c0661e = C0661e.f2609n;
            return Boolean.valueOf(NetworkerCommonPart.m3785f(c0661e, it, false, 2, null) || NetworkerCommonPart.m3786i(c0661e, it, false, 2, null));
        }
    }

    /* JADX INFO: renamed from: Y0.f$f */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<String, Unit> {
        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m13780a(String it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionSettingsManagerImpl.this.m13769T9(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m13780a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$g */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final g f12344e = new g();

        public g() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            C0661e c0661e = C0661e.f2609n;
            return Boolean.valueOf(NetworkerCommonPart.m3787l(c0661e, it, false, 2, null) || NetworkerCommonPart.m3788o(c0661e, it, false, 2, null));
        }
    }

    /* JADX INFO: renamed from: Y0.f$h */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<String, Unit> {
        public h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m13781a(String it) {
            Intrinsics3.m34267g(it, "it");
            ProtectionSettingsManagerImpl.this.m13773fa(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m13781a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$i */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Integer, Unit> {
        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m13782a(int i10) {
            ProtectionSettingsManagerImpl.this.m13776xb(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m13782a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$j */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Integer, Unit> {
        public j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m13783a(int i10) {
            ProtectionSettingsManagerImpl.this.m13777yb(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m13783a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$k */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<String, Unit> {
        public k(Object obj) {
            super(1, obj, Logger2.class, "info", "info(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m13784b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((Logger2) this.receiver).info(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m13784b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$l */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/e;", "Le7/E;", "a", "(LU3/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<TablePrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f12348e;

        /* JADX INFO: renamed from: Y0.f$l$a */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f12349e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends CoreLibs.DeveloperModeFlag> list) {
                super(0);
                this.f12349e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Page debug comments", String.valueOf(this.f12349e.contains(CoreLibs.DeveloperModeFlag.PAGE_DEBUG_COMMENTS)));
            }
        }

        /* JADX INFO: renamed from: Y0.f$l$b */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f12350e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(List<? extends CoreLibs.DeveloperModeFlag> list) {
                super(0);
                this.f12350e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Scriptlets debugging enabled", String.valueOf(this.f12350e.contains(CoreLibs.DeveloperModeFlag.SCRIPTLETS_DEBUG)));
            }
        }

        /* JADX INFO: renamed from: Y0.f$l$c */
        /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class c extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<CoreLibs.DeveloperModeFlag> f12351e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends CoreLibs.DeveloperModeFlag> list) {
                super(0);
                this.f12351e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return Collections4.m28627p("Removed HTML elements enabled", String.valueOf(this.f12351e.contains(CoreLibs.DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public l(List<? extends CoreLibs.DeveloperModeFlag> list) {
            super(1);
            this.f12348e = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m13785a(TablePrinterPackager tablePrinter) {
            Intrinsics3.m34267g(tablePrinter, "$this$tablePrinter");
            tablePrinter.m11787h("Developer flags configuration");
            tablePrinter.m11788i(new a(this.f12348e));
            tablePrinter.m11788i(new b(this.f12348e));
            tablePrinter.m11788i(new c(this.f12348e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TablePrinterPackager tablePrinterPackager) {
            m13785a(tablePrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$m */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/Long;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<Long, Unit> {
        public m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m13786a(Long l10) {
            ProtectionSettingsManagerImpl.this.m13762Ab(l10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            m13786a(l10);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y0.f$n */
    /* JADX INFO: compiled from: ProtectionSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/Long;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<Long, Unit> {
        public n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m13787a(Long l10) {
            ProtectionSettingsManagerImpl.this.m13763Bb(l10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l10) {
            m13787a(l10);
            return Unit.f31232a;
        }
    }

    public ProtectionSettingsManagerImpl(ProtectionSettingsStorage storage, SettingsManager settingsManager, ProtectionSettingsManagerAssistant assistant, Bus bus, Threading threading) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(assistant, "assistant");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.settingsManager = settingsManager;
        this.assistant = assistant;
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("protection-settings-manager-initialization");
        this.singleThread = serialWorkExecutorMo34954b;
        serialWorkExecutorMo34954b.mo34931d(new a(bus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N6 */
    public final void m13757N6(StorageChanged event) {
        StorageKey storageKey = event.getStorageKey();
        StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
        if (storageKey2 == null) {
            f12332h.debug("Unknown storage key: " + event.getStorageKey());
            return;
        }
        int i10 = d.f12339a[storageKey2.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            m13778zb();
        }
    }

    /* JADX INFO: renamed from: o7 */
    private final boolean m13759o7(Long value, Function1<? super Long, Unit> write) {
        if (value != null && value.longValue() <= 0) {
            return false;
        }
        write.invoke(value);
        return true;
    }

    /* JADX INFO: renamed from: A5 */
    public final String m13761A5(c list) {
        int i10 = d.f12341c[list.ordinal()];
        if (i10 == 1) {
            return "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu_only_reserved.txt";
        }
        if (i10 == 2) {
            return "/preset/routes_equipment/ipv4_routes_exclusions_fujitsu.txt";
        }
        if (i10 == 3) {
            return "/preset/routes_equipment/ipv4_routes_exclusions.txt";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: Ab */
    public void m13762Ab(Long value) {
        ProtectionSettingsStorage protectionSettingsStorage = this.storage;
        if (value == null) {
            value = Long.valueOf(this.assistant.mo13750j());
        }
        protectionSettingsStorage.mo2361B3(value);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: Ba */
    public void mo13678Ba() {
        this.storage.mo2372K3(null);
    }

    /* JADX INFO: renamed from: Bb */
    public void m13763Bb(Long value) {
        ProtectionSettingsStorage protectionSettingsStorage = this.storage;
        if (value == null) {
            value = Long.valueOf(this.assistant.mo13741a());
        }
        protectionSettingsStorage.mo2362C3(value);
    }

    /* JADX INFO: renamed from: C7 */
    public final boolean m13764C7(List<String> value, Function1<? super String, Boolean> isValid, Function1<? super String, Unit> write) {
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(Strings2.m9045c1((String) it.next()).toString());
        }
        List<String> listM39844b = StringListExtensions.m39844b(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM39844b) {
            if (!StringsJVM.m8997y((String) obj)) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            if (!isValid.invoke((String) it2.next()).booleanValue()) {
                return false;
            }
        }
        write.invoke(_Collections.m28223u0(arrayList, "\n", null, null, 0, null, null, 62, null));
        return true;
    }

    /* JADX INFO: renamed from: Cb */
    public final RoutingMode m13765Cb(RoutingMode requestedMode) {
        boolean z9 = !Intrinsics3.m34262b(Scp343.f5406a.m6357f(), RootState.a.f5401a);
        boolean zM33748e = AndroidVersion.f36465a.m33748e();
        if (z9) {
            return requestedMode;
        }
        int i10 = d.f12340b[requestedMode.ordinal()];
        if (i10 == 1) {
            return RoutingMode.LocalVpn;
        }
        if (i10 == 2) {
            return requestedMode;
        }
        if (i10 == 3) {
            return zM33748e ? RoutingMode.LocalVpn : requestedMode;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: F1 */
    public boolean mo13679F1() {
        Boolean boolMo2365F1 = this.storage.mo2365F1();
        return boolMo2365F1 != null ? boolMo2365F1.booleanValue() : this.assistant.mo13752l();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: F7 */
    public void mo13680F7() {
        this.storage.mo2393y3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: G9 */
    public void mo13681G9(boolean z9) {
        this.storage.mo2394z3(Boolean.valueOf(z9));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: I6 */
    public void mo13682I6(boolean z9) {
        this.storage.mo2368H3(Boolean.valueOf(z9));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: K0 */
    public int mo13683K0() {
        Integer numMo2371K0 = this.storage.mo2371K0();
        return numMo2371K0 != null ? numMo2371K0.intValue() : this.assistant.mo13742b();
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public ProtectionSettingsImpExData mo1066sb() {
        return new ProtectionSettingsImpExData(mo13728x(), Boolean.valueOf(mo13690Q1()), Boolean.valueOf(mo13695T1()), mo13684L1(), mo13721s1(), mo13723v0(), Boolean.valueOf(mo13679F1()), Boolean.valueOf(mo13722u0()), Integer.valueOf(mo13730y0()), mo13726w3(), Long.valueOf(mo13712h3()), Long.valueOf(mo13711h1()), mo13699X(), Boolean.valueOf(mo13687O()), Integer.valueOf(mo13683K0()), Integer.valueOf(mo13698V()));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: L1 */
    public String mo13684L1() {
        String strMo2373L1 = this.storage.mo2373L1();
        return strMo2373L1 == null ? m13767O2() : strMo2373L1;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: La */
    public void mo13685La() {
        this.storage.mo2388w0(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: N9 */
    public void mo13686N9(boolean z9) {
        this.storage.mo2360A3(Boolean.valueOf(z9));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: O */
    public boolean mo13687O() {
        Boolean boolMo2374O = this.storage.mo2374O();
        return boolMo2374O != null ? boolMo2374O.booleanValue() : this.assistant.mo13746f();
    }

    /* JADX INFO: renamed from: O2 */
    public final String m13767O2() {
        String strM39880d = AssetsProvider.f41761a.m39880d("/preset/pkg_exclusions.txt");
        return strM39880d == null ? "" : strM39880d;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: O4 */
    public void mo13688O4() {
        this.storage.mo2394z3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: O7 */
    public void mo13689O7() {
        this.storage.mo2369I3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: Q1 */
    public boolean mo13690Q1() {
        Boolean boolMo2375Q1 = this.storage.mo2375Q1();
        return boolMo2375Q1 != null ? boolMo2375Q1.booleanValue() : this.assistant.mo13749i();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: Q9 */
    public void mo13691Q9() {
        this.storage.mo2361B3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: R2 */
    public ProtectionSettingsManager.ParamsForProtection mo13692R2() {
        return new ProtectionSettingsManager.ParamsForProtection(mo13730y0(), mo13726w3(), mo13679F1(), CharSequenceExtensions3.m39809c(mo13721s1()), CharSequenceExtensions3.m39809c(mo13723v0()), mo13687O(), mo13683K0(), mo13698V());
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: Ra */
    public void mo13693Ra() {
        this.storage.mo2366F3(null);
    }

    /* JADX INFO: renamed from: S2 */
    public final String m13768S2() {
        String strM39880d = AssetsProvider.f41761a.m39880d("/preset/quic_pkg_exclusions.txt");
        return strM39880d == null ? "" : strM39880d;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: S9 */
    public void mo13694S9() {
        this.storage.mo2362C3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: T1 */
    public boolean mo13695T1() {
        Boolean boolMo2376T1 = this.storage.mo2376T1();
        return boolMo2376T1 != null ? boolMo2376T1.booleanValue() : this.assistant.mo13748h();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: T3 */
    public void mo13696T3(boolean z9) {
        this.storage.mo2369I3(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: T9 */
    public void m13769T9(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2367G3(value);
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(ProtectionSettingsImpExData params) {
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        RoutingMode routingModeM13765Cb;
        int iIntValue3;
        boolean zBooleanValue4;
        boolean zBooleanValue5;
        Intrinsics3.m34267g(params, "params");
        List<PortRange> listM27557g = params.m27557g();
        if (listM27557g != null && !Intrinsics3.m34262b(mo13728x(), listM27557g)) {
            m13775wb(listM27557g);
        }
        Boolean removedHtmlLogEnabled = params.getRemovedHtmlLogEnabled();
        if (removedHtmlLogEnabled != null && mo13690Q1() != (zBooleanValue5 = removedHtmlLogEnabled.booleanValue())) {
            mo13714m8(zBooleanValue5);
        }
        Boolean scriptletsDebuggingEnabled = params.getScriptletsDebuggingEnabled();
        if (scriptletsDebuggingEnabled != null && mo13695T1() != (zBooleanValue4 = scriptletsDebuggingEnabled.booleanValue())) {
            mo13686N9(zBooleanValue4);
        }
        String excludedPackagesAndUids = params.getExcludedPackagesAndUids();
        if (excludedPackagesAndUids != null && !Intrinsics3.m34262b(mo13684L1(), excludedPackagesAndUids)) {
            mo13703b2(excludedPackagesAndUids);
        }
        Integer proxyPort = params.getProxyPort();
        if (proxyPort != null && mo13730y0() != (iIntValue3 = proxyPort.intValue())) {
            mo13724v4(iIntValue3);
        }
        RoutingMode routingMode = params.getRoutingMode();
        if (routingMode != null && mo13726w3() != (routingModeM13765Cb = m13765Cb(routingMode))) {
            mo13704b3(routingModeM13765Cb);
        }
        Long vpnRevocationRecoveryDelay = params.getVpnRevocationRecoveryDelay();
        if (vpnRevocationRecoveryDelay != null) {
            long jLongValue = vpnRevocationRecoveryDelay.longValue();
            if (mo13712h3() != jLongValue) {
                m13762Ab(Long.valueOf(jLongValue));
            }
        }
        Long vpnRevocationRecoveryRescheduleDelay = params.getVpnRevocationRecoveryRescheduleDelay();
        if (vpnRevocationRecoveryRescheduleDelay != null) {
            long jLongValue2 = vpnRevocationRecoveryRescheduleDelay.longValue();
            if (mo13711h1() != jLongValue2) {
                m13763Bb(Long.valueOf(jLongValue2));
            }
        }
        String quicBypassPackages = params.getQuicBypassPackages();
        if (quicBypassPackages != null && !Intrinsics3.m34262b(mo13699X(), quicBypassPackages)) {
            mo13725w0(quicBypassPackages);
        }
        String excludedIPv4Routes = params.getExcludedIPv4Routes();
        if (excludedIPv4Routes != null && !Intrinsics3.m34262b(mo13721s1(), excludedIPv4Routes)) {
            m13769T9(excludedIPv4Routes);
        }
        String excludedIPv6Routes = params.getExcludedIPv6Routes();
        if (excludedIPv6Routes != null && !Intrinsics3.m34262b(mo13723v0(), excludedIPv6Routes)) {
            m13773fa(excludedIPv6Routes);
        }
        Boolean ipv6FilteringEnabled = params.getIpv6FilteringEnabled();
        if (ipv6FilteringEnabled != null && mo13679F1() != (zBooleanValue3 = ipv6FilteringEnabled.booleanValue())) {
            mo13681G9(zBooleanValue3);
        }
        Boolean reconfigureAutoProxyOnNetworkChange = params.getReconfigureAutoProxyOnNetworkChange();
        if (reconfigureAutoProxyOnNetworkChange != null && mo13722u0() != (zBooleanValue2 = reconfigureAutoProxyOnNetworkChange.booleanValue())) {
            mo13719ra(zBooleanValue2);
        }
        Boolean tcpKeepAliveProbes = params.getTcpKeepAliveProbes();
        if (tcpKeepAliveProbes != null && mo13687O() != (zBooleanValue = tcpKeepAliveProbes.booleanValue())) {
            mo13696T3(zBooleanValue);
        }
        Integer tcpKeepAliveIdleTimeSeconds = params.getTcpKeepAliveIdleTimeSeconds();
        if (tcpKeepAliveIdleTimeSeconds != null && mo13683K0() != (iIntValue2 = tcpKeepAliveIdleTimeSeconds.intValue())) {
            m13776xb(iIntValue2);
        }
        Integer tcpKeepAliveTimeoutSeconds = params.getTcpKeepAliveTimeoutSeconds();
        if (tcpKeepAliveTimeoutSeconds == null || mo13698V() == (iIntValue = tcpKeepAliveTimeoutSeconds.intValue())) {
            return;
        }
        m13777yb(iIntValue);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: U9 */
    public void mo13697U9() {
        this.storage.mo2363D3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: V */
    public int mo13698V() {
        Integer numMo2377V = this.storage.mo2377V();
        return numMo2377V != null ? numMo2377V.intValue() : this.assistant.mo13753m();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: X */
    public String mo13699X() {
        String strMo2378X = this.storage.mo2378X();
        return strMo2378X == null ? m13768S2() : strMo2378X;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: X8 */
    public void mo13700X8() {
        this.storage.mo2391x3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: Y8 */
    public PortRangesWriteResult mo13701Y8(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            String str = (String) StringExtensions3.m39841e((String) it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            List listM9002D0 = Strings2.m9002D0((String) it2.next(), new String[]{CallerDataConverter.DEFAULT_RANGE_DELIMITER}, false, 0, 6, null);
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = listM9002D0.iterator();
            while (it3.hasNext()) {
                Integer numM8974m = StringNumberConversions.m8974m((String) it3.next());
                if (numM8974m != null) {
                    arrayList3.add(numM8974m);
                }
            }
            if (arrayList3.size() != 2) {
                return PortRangesWriteResult.IncorrectSyntax;
            }
            if (!arrayList3.isEmpty()) {
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    int iIntValue = ((Number) it4.next()).intValue();
                    if (iIntValue < 0 || iIntValue > 65535) {
                        return PortRangesWriteResult.ValueOutOfRange;
                    }
                }
            }
            if (((Number) arrayList3.get(0)).intValue() >= ((Number) arrayList3.get(1)).intValue()) {
                return PortRangesWriteResult.FirstPortGreater;
            }
            arrayList2.add(new PortRange(((Number) arrayList3.get(0)).intValue(), ((Number) arrayList3.get(1)).intValue()));
        }
        m13775wb(arrayList2);
        return PortRangesWriteResult.Written;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: Ya */
    public void mo13702Ya() {
        this.storage.mo2380b3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: b2 */
    public void mo13703b2(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2379b2(value);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: b3 */
    public void mo13704b3(RoutingMode value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2380b3(value);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: b8 */
    public boolean mo13705b8(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        return m13764C7(value, e.f12342e, new f());
    }

    /* JADX INFO: renamed from: c2 */
    public final String m13771c2() {
        String strM39880d = AssetsProvider.f41761a.m39880d(m13761A5(this.assistant.mo13751k()));
        return strM39880d == null ? "" : strM39880d;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: c7 */
    public boolean mo13706c7(int value) {
        return m13774s6(value, new j());
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: d0 */
    public boolean mo13707d0() {
        Boolean boolMo2381d0 = this.storage.mo2381d0();
        return boolMo2381d0 != null ? boolMo2381d0.booleanValue() : this.assistant.mo13754n();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: d4 */
    public void mo13708d4() {
        this.storage.mo2367G3(null);
    }

    /* JADX INFO: renamed from: e2 */
    public final String m13772e2() {
        String strM39880d = AssetsProvider.f41761a.m39880d("/preset/routes_equipment/ipv6_routes_exclusions.txt");
        return strM39880d == null ? "" : strM39880d;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: f2 */
    public String mo13709f2() {
        return this.storage.mo2382f2();
    }

    /* JADX INFO: renamed from: fa */
    public void m13773fa(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2366F3(value);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: fb */
    public boolean mo13710fb(Long value) {
        return m13759o7(value, new n());
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: h1 */
    public long mo13711h1() {
        Long lMo2383h1 = this.storage.mo2383h1();
        return lMo2383h1 != null ? lMo2383h1.longValue() : this.assistant.mo13741a();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: h3 */
    public long mo13712h3() {
        Long lMo2384h3 = this.storage.mo2384h3();
        return lMo2384h3 != null ? lMo2384h3.longValue() : this.assistant.mo13750j();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: i9 */
    public void mo13713i9() {
        this.storage.mo2360A3(null);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: m8 */
    public void mo13714m8(boolean z9) {
        this.storage.mo2364E3(Boolean.valueOf(z9));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: ma */
    public void mo13715ma(ProtectionSettingsFromLink protectionSettingsFromLink) {
        RoutingMode routingModeM13765Cb;
        int iIntValue;
        Intrinsics3.m34267g(protectionSettingsFromLink, "protectionSettingsFromLink");
        Integer proxyPort = protectionSettingsFromLink.getProxyPort();
        if (proxyPort != null && mo13730y0() != (iIntValue = proxyPort.intValue())) {
            mo13724v4(iIntValue);
        }
        RoutingMode routingMode = protectionSettingsFromLink.getRoutingMode();
        if (routingMode == null || mo13726w3() == (routingModeM13765Cb = m13765Cb(routingMode))) {
            return;
        }
        mo13704b3(routingModeM13765Cb);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: na */
    public boolean mo13716na(List<String> value) {
        Intrinsics3.m34267g(value, "value");
        return m13764C7(value, g.f12344e, new h());
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: q7 */
    public boolean mo13717q7(int value) {
        return m13774s6(value, new i());
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: q8 */
    public boolean mo13718q8(Long value) {
        return m13759o7(value, new m());
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: ra */
    public void mo13719ra(boolean z9) {
        this.storage.mo2391x3(Boolean.valueOf(z9));
    }

    @Override // p241Y0.ProtectionSettingsManager, p517w3.LocalVpnRoutingProvider
    /* JADX INFO: renamed from: s0 */
    public boolean mo13720s0() {
        return ProtectionSettingsManager.a.m13732a(this);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: s1 */
    public String mo13721s1() {
        String strMo2385s1 = this.storage.mo2385s1();
        return strMo2385s1 == null ? m13771c2() : strMo2385s1;
    }

    /* JADX INFO: renamed from: s6 */
    public final boolean m13774s6(int value, Function1<? super Integer, Unit> write) {
        if (value < 0) {
            return false;
        }
        write.invoke(Integer.valueOf(value));
        return true;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: u0 */
    public boolean mo13722u0() {
        Boolean boolMo2386u0 = this.storage.mo2386u0();
        return boolMo2386u0 != null ? boolMo2386u0.booleanValue() : this.assistant.mo13745e();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: v0 */
    public String mo13723v0() {
        String strMo2387v0 = this.storage.mo2387v0();
        return strMo2387v0 == null ? m13772e2() : strMo2387v0;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: v4 */
    public void mo13724v4(int i10) {
        this.storage.mo2372K3(Integer.valueOf(i10));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: w0 */
    public void mo13725w0(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2388w0(value);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: w3 */
    public RoutingMode mo13726w3() {
        RoutingMode routingModeMo2389w3 = this.storage.mo2389w3();
        return routingModeMo2389w3 == null ? this.assistant.mo13744d() : routingModeMo2389w3;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: w6 */
    public void mo13727w6() {
        this.storage.mo2379b2(null);
    }

    /* JADX INFO: renamed from: wb */
    public void m13775wb(List<PortRange> value) {
        Intrinsics3.m34267g(value, "value");
        ProtectionSettingsStorage protectionSettingsStorage = this.storage;
        if (value.isEmpty()) {
            value = this.assistant.mo13743c();
        }
        protectionSettingsStorage.mo2370J3(value);
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: x */
    public List<PortRange> mo13728x() {
        List<PortRange> listMo2390x = this.storage.mo2390x();
        return listMo2390x == null ? this.assistant.mo13743c() : listMo2390x;
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: x8 */
    public void mo13729x8() {
        this.storage.mo2370J3(null);
    }

    /* JADX INFO: renamed from: xb */
    public void m13776xb(int i10) {
        this.storage.mo2363D3(Integer.valueOf(i10));
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: y0 */
    public int mo13730y0() {
        Integer numMo2392y0 = this.storage.mo2392y0();
        return numMo2392y0 != null ? numMo2392y0.intValue() : this.assistant.mo13747g();
    }

    @Override // p241Y0.ProtectionSettingsManager
    /* JADX INFO: renamed from: y5 */
    public void mo13731y5() {
        this.storage.mo2364E3(null);
    }

    /* JADX INFO: renamed from: yb */
    public void m13777yb(int i10) {
        this.storage.mo2393y3(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: zb */
    public final void m13778zb() {
        CoreLibs.DeveloperModeFlag developerModeFlag = CoreLibs.DeveloperModeFlag.HTML_ELEMENT_IN_REMOVED_EVENT;
        if (!mo13690Q1()) {
            developerModeFlag = null;
        }
        CoreLibs.DeveloperModeFlag developerModeFlag2 = CoreLibs.DeveloperModeFlag.SCRIPTLETS_DEBUG;
        if (!mo13695T1()) {
            developerModeFlag2 = null;
        }
        CoreLibs.DeveloperModeFlag developerModeFlag3 = CoreLibs.DeveloperModeFlag.CONTENTSCRIPT_DEBUG;
        if (!mo13695T1()) {
            developerModeFlag3 = null;
        }
        List listM28629r = Collections4.m28629r(developerModeFlag, developerModeFlag2, developerModeFlag3, this.settingsManager.mo14283l1() == LogLevel.Debug ? CoreLibs.DeveloperModeFlag.PAGE_DEBUG_COMMENTS : null);
        TablePrinterPackager2.m11789a(Collections4.m28627p("Flag name", "Flag value"), new k(f12332h), new l(listM28629r));
        EnumSet enumSetNoneOf = EnumSet.noneOf(CoreLibs.DeveloperModeFlag.class);
        enumSetNoneOf.addAll(listM28629r);
        CoreLibs.setDeveloperModeFlags((EnumSet<CoreLibs.DeveloperModeFlag>) enumSetNoneOf);
    }
}
