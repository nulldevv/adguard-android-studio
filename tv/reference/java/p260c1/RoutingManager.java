package p260c1;

import android.os.Build;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.network.Protocol;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p041E4.Scp343;
import p118N0.NetworkRule;
import p201W2.ExcludedApps;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Collections;
import p393o3.InterfaceC6792c;
import p443t3.InterfaceC7168a;
import p444t4.AssetsProvider;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p513X2.ListPrinterPackager;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: c1.h, reason: use source file name */
/* JADX INFO: compiled from: RoutingManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u0000 72\u00020\u0001:\u0002>AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0089\u0001\u0010,\u001a\u00020\u00112\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b,\u0010-J\u0091\u0001\u0010.\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00142\u0006\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102JO\u00107\u001a>\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r04j\b\u0012\u0004\u0012\u00020\r`503j\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r04j\b\u0012\u0004\u0012\u00020\r`5`6*\u00020\bH\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b9\u0010:J-\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010TR\u0016\u0010X\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010[¨\u0006_"}, m19802d2 = {"Lc1/h;", "", "Lt3/a;", "fsAdapter", "<init>", "(Lt3/a;)V", "Lc1/g;", "strategy", "LW2/a;", "excludedApps", "", "LN0/b;", "redirectRules", "", "ipv4NetworksToExclude", "ipv6NetworksToExclude", "excludedForQuicApps", "", "p", "(Lc1/g;LW2/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;LW2/a;)Z", "Lm6/E;", "q", "()V", "", "fd", "Lkotlin/Function0;", "processBeforeMakeSocketTransparent", "n", "(ILc1/g;LB6/a;)Z", "activeIPv6NetworkInterfaceExists", "ipv6FilteringEnabled", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lc1/h$b;", "g", "(ZZLcom/adguard/android/storage/RoutingMode;)Lc1/h$b;", "", "excludedUidsWithPackageNames", "dnsRedirectRules", "networksToExclude", "excludedForQuicUidsWithPackageNames", "quicPorts", "redirectPorts", "suitableRedirectRulesExceptDns", "o", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "f", "(Lc1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "command", "r", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "h", "(LW2/a;)Ljava/util/HashMap;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/util/List;", "rulesToExcept", "j", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "a", "Lt3/a;", "Lc1/i;", "b", "Lc1/i;", "supporterKit", "Lc1/a;", "c", "Lc1/a;", "ipv4RoutingSupporter", "Lc1/f;", DateTokenConverter.CONVERTER_KEY, "Lc1/f;", "ipv6RoutingResetSupporter", "Lc1/b;", "e", "Lc1/b;", "ipv6RoutingDisableSupporter", "Lc1/c;", "Lc1/c;", "ipv6RoutingOverNatSupporter", "Lc1/e;", "Lc1/e;", "ipv6RoutingOverTransparentProxySupporter", "k", "()Ljava/lang/String;", "initTransparentSocketBinaryFilePath", "", "l", "()[B", "ip6tablesExecutableFileCode", "m", "iptablesExecutableFileCode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RoutingManager {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f8466i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(RoutingManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SupporterKit supporterKit;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final IPv4RoutingSupporter ipv4RoutingSupporter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IPv6RoutingResetSupporter ipv6RoutingResetSupporter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final IPv6RoutingDisableSupporter ipv6RoutingDisableSupporter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final IPv6RoutingOverNatSupporter ipv6RoutingOverNatSupporter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final IPv6RoutingOverTransparentProxySupporter ipv6RoutingOverTransparentProxySupporter;

    /* JADX INFO: renamed from: c1.h$b, reason: from toString */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lc1/h$b;", "", "Lc1/g;", "strategy", "<init>", "(Lc1/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lc1/g;", "()Lc1/g;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final IPv6RoutingStrategy strategy;

        public ParamsForProtection(IPv6RoutingStrategy strategy) {
            Intrinsics.m19859f(strategy, "strategy");
            this.strategy = strategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final IPv6RoutingStrategy getStrategy() {
            return this.strategy;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ParamsForProtection) && this.strategy == ((ParamsForProtection) other).strategy;
        }

        public int hashCode() {
            return this.strategy.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(strategy=" + this.strategy + ")";
        }
    }

    /* JADX INFO: renamed from: c1.h$c */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8475a;

        static {
            int[] iArr = new int[IPv6RoutingStrategy.values().length];
            try {
                iArr[IPv6RoutingStrategy.DisableRouting.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IPv6RoutingStrategy.DoNothing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IPv6RoutingStrategy.RouteUsingTransparentProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IPv6RoutingStrategy.RouteUsingNatTable.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f8475a = iArr;
        }
    }

    /* JADX INFO: renamed from: c1.h$d */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()[B"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<byte[]> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            return RoutingManager.this.m10177m();
        }
    }

    /* JADX INFO: renamed from: c1.h$e */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()[B"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<byte[]> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            return RoutingManager.this.m10176l();
        }
    }

    /* JADX INFO: renamed from: c1.h$f */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        public f(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m10186t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10186t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((RoutingManager) this.receiver).m10182r(p9);
        }
    }

    /* JADX INFO: renamed from: c1.h$g */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {
        public g(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m10187t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10187t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((RoutingManager) this.receiver).m10182r(p9);
        }
    }

    /* JADX INFO: renamed from: c1.h$h */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<String, Unit> {
        public h(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m10188t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10188t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((RoutingManager) this.receiver).m10182r(p9);
        }
    }

    /* JADX INFO: renamed from: c1.h$i */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<String> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return RoutingManager.this.m10175k();
        }
    }

    /* JADX INFO: renamed from: c1.h$j */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<String, Unit> {
        public j(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m10189t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10189t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((RoutingManager) this.receiver).m10182r(p9);
        }
    }

    /* JADX INFO: renamed from: c1.h$k */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<String, Unit> {
        public k(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m10190t(str);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m10190t(String p9) {
            Intrinsics.m19859f(p9, "p0");
            ((RoutingManager) this.receiver).m10182r(p9);
        }
    }

    /* JADX INFO: renamed from: c1.h$l */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Ljava/lang/String;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f8479e = new l();

        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m10191a(String it) {
            Intrinsics.m19859f(it, "it");
            RoutingManager.f8466i.info(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m10191a(str);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: c1.h$m */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LX2/a;", "Lm6/E;", "a", "(LX2/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<ListPrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8480e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f8481i;

        /* JADX INFO: renamed from: c1.h$m$a */
        /* JADX INFO: compiled from: RoutingManager.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class a extends Lambda implements InterfaceC0107a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f8482e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(0);
                this.f8482e = list;
            }

            @Override // p016B6.InterfaceC0107a
            public final List<? extends String> invoke() {
                return this.f8482e;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, List<String> list) {
            super(1);
            this.f8480e = str;
            this.f8481i = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m10192a(ListPrinterPackager listPrinter) {
            Intrinsics.m19859f(listPrinter, "$this$listPrinter");
            listPrinter.m7507h("The '" + this.f8480e + "' command output");
            listPrinter.m7487j(new a(this.f8481i));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListPrinterPackager listPrinterPackager) {
            m10192a(listPrinterPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: c1.h$n */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"", "a", "()[B"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<byte[]> {
        public n() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            return RoutingManager.this.m10176l();
        }
    }

    public RoutingManager(InterfaceC7168a fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
        Logger2 logger2 = f8466i;
        SupporterKit supporterKit = new SupporterKit(logger2, new n());
        this.supporterKit = supporterKit;
        this.ipv4RoutingSupporter = new IPv4RoutingSupporter(logger2, new d(), new e(), new f(this));
        this.ipv6RoutingResetSupporter = new IPv6RoutingResetSupporter(supporterKit, logger2, new k(this));
        this.ipv6RoutingDisableSupporter = new IPv6RoutingDisableSupporter(supporterKit, logger2, new g(this));
        this.ipv6RoutingOverNatSupporter = new IPv6RoutingOverNatSupporter(supporterKit, logger2, new h(this));
        this.ipv6RoutingOverTransparentProxySupporter = new IPv6RoutingOverTransparentProxySupporter(supporterKit, logger2, fsAdapter, new i(), new j(this));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m10170f(IPv6RoutingStrategy strategy, Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        f8466i.info("Request 'apply an IPV6 routing strategy' received, strategy: " + strategy.getExplanation());
        int i9 = c.f8475a[strategy.ordinal()];
        if (i9 == 1) {
            if (this.ipv6RoutingResetSupporter.m10164a()) {
                return this.ipv6RoutingDisableSupporter.m10139a();
            }
            return false;
        }
        if (i9 == 2) {
            return true;
        }
        if (i9 == 3) {
            if (this.ipv6RoutingResetSupporter.m10164a()) {
                return this.ipv6RoutingOverTransparentProxySupporter.m10156h(excludedUidsWithPackageNames, dnsRedirectRules, networksToExclude, excludedForQuicUidsWithPackageNames, quicPorts, redirectPorts, suitableRedirectRulesExceptDns);
            }
            return false;
        }
        if (i9 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.ipv6RoutingResetSupporter.m10164a()) {
            return this.ipv6RoutingOverNatSupporter.m10145f(excludedUidsWithPackageNames, dnsRedirectRules, networksToExclude, excludedForQuicUidsWithPackageNames, quicPorts, redirectPorts, suitableRedirectRulesExceptDns);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final ParamsForProtection m10171g(boolean activeIPv6NetworkInterfaceExists, boolean ipv6FilteringEnabled, RoutingMode routingMode) {
        IPv6RoutingStrategy iPv6RoutingStrategy;
        Intrinsics.m19859f(routingMode, "routingMode");
        if (routingMode != RoutingMode.AutoProxy) {
            iPv6RoutingStrategy = IPv6RoutingStrategy.DoNothing;
        } else if (!ipv6FilteringEnabled && activeIPv6NetworkInterfaceExists) {
            iPv6RoutingStrategy = IPv6RoutingStrategy.DisableRouting;
        } else if (ipv6FilteringEnabled && activeIPv6NetworkInterfaceExists) {
            iPv6RoutingStrategy = this.supporterKit.m10196c() ? IPv6RoutingStrategy.RouteUsingNatTable : IPv6RoutingStrategy.RouteUsingTransparentProxy;
        } else {
            iPv6RoutingStrategy = IPv6RoutingStrategy.DoNothing;
        }
        return new ParamsForProtection(iPv6RoutingStrategy);
    }

    /* JADX INFO: renamed from: h */
    public final HashMap<Integer, ArrayList<String>> m10172h(ExcludedApps excludedApps) {
        Map<String, Integer> mapM7306a = excludedApps.m7306a();
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();
        for (Map.Entry<String, Integer> entry : mapM7306a.entrySet()) {
            String key = entry.getKey();
            Integer numValueOf = Integer.valueOf(entry.getValue().intValue());
            ArrayList<String> arrayList = map.get(numValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(numValueOf, arrayList);
            }
            arrayList.add(key);
        }
        return map;
    }

    /* JADX INFO: renamed from: i */
    public final List<NetworkRule> m10173i(List<NetworkRule> list) {
        InetAddress address;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NetworkRule networkRule = (NetworkRule) obj;
            if (networkRule.getProtocol() == Protocol.UDP || networkRule.getProtocol() == Protocol.TCP) {
                InetSocketAddress redirectAddress = networkRule.getRedirectAddress();
                if (redirectAddress != null && (address = redirectAddress.getAddress()) != null && !address.isLinkLocalAddress() && networkRule.getDestinationPortRange().getFirstPort() == 53 && networkRule.getDestinationPortRange().getLastPort() == 53) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final List<NetworkRule> m10174j(List<NetworkRule> list, List<NetworkRule> list2) {
        InetAddress address;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NetworkRule networkRule = (NetworkRule) obj;
            if (!list2.contains(networkRule) && (networkRule.getProtocol() == Protocol.TCP || networkRule.getProtocol() == Protocol.UDP)) {
                InetSocketAddress redirectAddress = networkRule.getRedirectAddress();
                if (redirectAddress != null && (address = redirectAddress.getAddress()) != null && !address.isLinkLocalAddress()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final String m10175k() {
        String str = Build.CPU_ABI;
        InterfaceC6792c interfaceC6792cMo22546b = this.fsAdapter.mo18832q().mo22546b("/init_transparent_socket/" + str + "/init_socket");
        String strMo22545a = interfaceC6792cMo22546b.mo22545a();
        if (!this.fsAdapter.mo18833r(interfaceC6792cMo22546b)) {
            strMo22545a = null;
        }
        if (strMo22545a != null) {
            return strMo22545a;
        }
        byte[] bArrM24732b = AssetsProvider.f20767a.m24732b("/preset/routes_equipment/init_transparent_socket/" + str + "/adguard_ipv6_proxy_init");
        if (bArrM24732b != null) {
            this.fsAdapter.mo18830o(interfaceC6792cMo22546b, bArrM24732b);
            return interfaceC6792cMo22546b.mo22545a();
        }
        f8466i.error("The 'adguard_ipv6_proxy_init' file has not been found, the '" + str + "' arch is not supported yet");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final byte[] m10176l() {
        byte[] bArrM24732b = AssetsProvider.f20767a.m24732b("/preset/routes_equipment/ip6tables");
        return bArrM24732b == null ? new byte[0] : bArrM24732b;
    }

    /* JADX INFO: renamed from: m */
    public final byte[] m10177m() {
        byte[] bArrM24732b = AssetsProvider.f20767a.m24732b("/preset/routes_equipment/iptables");
        return bArrM24732b == null ? new byte[0] : bArrM24732b;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m10178n(int fd, IPv6RoutingStrategy strategy, InterfaceC0107a<Unit> processBeforeMakeSocketTransparent) {
        Intrinsics.m19859f(strategy, "strategy");
        Intrinsics.m19859f(processBeforeMakeSocketTransparent, "processBeforeMakeSocketTransparent");
        if (strategy != IPv6RoutingStrategy.RouteUsingTransparentProxy) {
            return true;
        }
        return this.ipv6RoutingOverTransparentProxySupporter.m10160l(fd, processBeforeMakeSocketTransparent);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m10179o(Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        if (this.ipv4RoutingSupporter.m10137k()) {
            return this.ipv4RoutingSupporter.m10134h(excludedUidsWithPackageNames, dnsRedirectRules, networksToExclude, excludedForQuicUidsWithPackageNames, quicPorts, redirectPorts, suitableRedirectRulesExceptDns);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m10180p(IPv6RoutingStrategy strategy, ExcludedApps excludedApps, List<NetworkRule> redirectRules, List<String> ipv4NetworksToExclude, List<String> ipv6NetworksToExclude, ExcludedApps excludedForQuicApps) {
        Intrinsics.m19859f(strategy, "strategy");
        Intrinsics.m19859f(excludedApps, "excludedApps");
        Intrinsics.m19859f(redirectRules, "redirectRules");
        Intrinsics.m19859f(ipv4NetworksToExclude, "ipv4NetworksToExclude");
        Intrinsics.m19859f(ipv6NetworksToExclude, "ipv6NetworksToExclude");
        Intrinsics.m19859f(excludedForQuicApps, "excludedForQuicApps");
        f8466i.info("Request 'reset and configure system routes' received");
        HashMap<Integer, ArrayList<String>> mapM10172h = m10172h(excludedApps);
        List<NetworkRule> listM10173i = m10173i(redirectRules);
        HashMap<Integer, ArrayList<String>> mapM10172h2 = m10172h(excludedForQuicApps);
        List<Integer> listM22328p = Collections5.m22328p(80, 443);
        List<NetworkRule> listM10174j = m10174j(redirectRules, listM10173i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM10174j) {
            if (((NetworkRule) obj).getProtocol() == Protocol.TCP) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM10173i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InetSocketAddress redirectAddress = ((NetworkRule) it.next()).getRedirectAddress();
            Integer numValueOf = redirectAddress != null ? Integer.valueOf(redirectAddress.getPort()) : null;
            if (numValueOf != null) {
                arrayList2.add(numValueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InetSocketAddress redirectAddress2 = ((NetworkRule) it2.next()).getRedirectAddress();
            Integer numValueOf2 = redirectAddress2 != null ? Integer.valueOf(redirectAddress2.getPort()) : null;
            if (numValueOf2 != null) {
                arrayList3.add(numValueOf2);
            }
        }
        List<Integer> listM21882H0 = _Collections.m21882H0(arrayList2, arrayList3);
        if (!m10179o(mapM10172h, listM10173i, ipv4NetworksToExclude, mapM10172h2, listM22328p, listM21882H0, arrayList) || !m10170f(strategy, mapM10172h, listM10173i, ipv6NetworksToExclude, mapM10172h2, listM22328p, listM21882H0, arrayList)) {
            return false;
        }
        f8466i.info("System routes have been configured successfully");
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m10181q() {
        this.ipv4RoutingSupporter.m10137k();
        this.ipv6RoutingResetSupporter.m10164a();
    }

    /* JADX INFO: renamed from: r */
    public final void m10182r(String command) {
        Logger2 logger2 = f8466i;
        try {
            p513X2.Function1.m7488a(l.f8479e, new m(command, Scp343.f979a.m1163b(command)));
        } catch (Throwable th) {
            logger2.error("Failed to run command " + command, th);
        }
    }
}
