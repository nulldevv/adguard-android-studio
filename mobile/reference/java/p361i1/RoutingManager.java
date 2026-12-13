package p361i1;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p086I5.Scp343;
import p191T0.NetworkRule;
import p194T3.ExcludedApps;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Collections;
import p397l4.InterfaceC9496e;
import p452q4.InterfaceC9980a;
import p488t7.InterfaceC10177a;
import p530x5.AssetsProvider;
import p560U3.ListPrinterPackager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i1.h, reason: use source file name */
/* JADX INFO: compiled from: RoutingManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0006\u0018\u0000 72\u00020\u0001:\u0002>AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\"\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\u0089\u0001\u0010,\u001a\u00020\u00112\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b,\u0010-J\u0091\u0001\u0010.\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\n0$2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00142\u0006\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b1\u00102JO\u00107\u001a>\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r04j\b\u0012\u0004\u0012\u00020\r`503j\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\r04j\b\u0012\u0004\u0012\u00020\r`5`6*\u00020\bH\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b9\u0010:J-\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010TR\u0016\u0010X\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020Y8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010[¨\u0006_"}, m34209d2 = {"Li1/h;", "", "Lq4/a;", "fsAdapter", "<init>", "(Lq4/a;)V", "Li1/g;", "strategy", "LT3/a;", "excludedApps", "", "LT0/b;", "redirectRules", "", "ipv4NetworksToExclude", "ipv6NetworksToExclude", "excludedForQuicApps", "", "p", "(Li1/g;LT3/a;Ljava/util/List;Ljava/util/List;Ljava/util/List;LT3/a;)Z", "Le7/E;", "q", "()V", "", "fd", "Lkotlin/Function0;", "processBeforeMakeSocketTransparent", "n", "(ILi1/g;Lt7/a;)Z", "activeIPv6NetworkInterfaceExists", "ipv6FilteringEnabled", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Li1/h$b;", "g", "(ZZLcom/adguard/android/storage/RoutingMode;)Li1/h$b;", "", "excludedUidsWithPackageNames", "dnsRedirectRules", "networksToExclude", "excludedForQuicUidsWithPackageNames", "quicPorts", "redirectPorts", "suitableRedirectRulesExceptDns", "o", "(Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "f", "(Li1/g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Z", "command", "r", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "h", "(LT3/a;)Ljava/util/HashMap;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)Ljava/util/List;", "rulesToExcept", "j", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "a", "Lq4/a;", "Li1/i;", "b", "Li1/i;", "supporterKit", "Li1/a;", "c", "Li1/a;", "ipv4RoutingSupporter", "Li1/f;", DateTokenConverter.CONVERTER_KEY, "Li1/f;", "ipv6RoutingResetSupporter", "Li1/b;", "e", "Li1/b;", "ipv6RoutingDisableSupporter", "Li1/c;", "Li1/c;", "ipv6RoutingOverNatSupporter", "Li1/e;", "Li1/e;", "ipv6RoutingOverTransparentProxySupporter", "k", "()Ljava/lang/String;", "initTransparentSocketBinaryFilePath", "", "l", "()[B", "ip6tablesExecutableFileCode", "m", "iptablesExecutableFileCode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RoutingManager {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f32957i = LoggerFactory.f756a.m1215b(Reflection.m34216b(RoutingManager.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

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

    /* JADX INFO: renamed from: i1.h$b, reason: from toString */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Li1/h$b;", "", "Li1/g;", "strategy", "<init>", "(Li1/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Li1/g;", "()Li1/g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final IPv6RoutingStrategy strategy;

        public ParamsForProtection(IPv6RoutingStrategy strategy) {
            Intrinsics3.m34267g(strategy, "strategy");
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

    /* JADX INFO: renamed from: i1.h$c */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32966a;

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
            f32966a = iArr;
        }
    }

    /* JADX INFO: renamed from: i1.h$d */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()[B"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<byte[]> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            return RoutingManager.this.m29765m();
        }
    }

    /* JADX INFO: renamed from: i1.h$e */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()[B"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<byte[]> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            return RoutingManager.this.m29764l();
        }
    }

    /* JADX INFO: renamed from: i1.h$f */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        public f(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29774b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RoutingManager) this.receiver).m29770r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m29774b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$g */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {
        public g(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29775b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RoutingManager) this.receiver).m29770r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m29775b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$h */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<String, Unit> {
        public h(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29776b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RoutingManager) this.receiver).m29770r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m29776b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$i */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<String> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return RoutingManager.this.m29763k();
        }
    }

    /* JADX INFO: renamed from: i1.h$j */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<String, Unit> {
        public j(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29777b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RoutingManager) this.receiver).m29770r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m29777b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$k */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<String, Unit> {
        public k(Object obj) {
            super(1, obj, RoutingManager.class, "runCommand", "runCommand(Ljava/lang/String;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m29778b(String p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RoutingManager) this.receiver).m29770r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m29778b(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$l */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f32970e = new l();

        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m29779a(String it) {
            Intrinsics3.m34267g(it, "it");
            RoutingManager.f32957i.info(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m29779a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$m */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LU3/a;", "Le7/E;", "a", "(LU3/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<ListPrinterPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f32971e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f32972i;

        /* JADX INFO: renamed from: i1.h$m$a */
        /* JADX INFO: compiled from: RoutingManager.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f32973e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list) {
                super(0);
                this.f32973e = list;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return this.f32973e;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, List<String> list) {
            super(1);
            this.f32971e = str;
            this.f32972i = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m29780a(ListPrinterPackager listPrinter) {
            Intrinsics3.m34267g(listPrinter, "$this$listPrinter");
            listPrinter.m11787h("The '" + this.f32971e + "' command output");
            listPrinter.m11767j(new a(this.f32972i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ListPrinterPackager listPrinterPackager) {
            m29780a(listPrinterPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: i1.h$n */
    /* JADX INFO: compiled from: RoutingManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()[B"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<byte[]> {
        public n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            return RoutingManager.this.m29764l();
        }
    }

    public RoutingManager(InterfaceC9980a fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
        Logger2 logger2 = f32957i;
        SupporterKit supporterKit = new SupporterKit(logger2, new n());
        this.supporterKit = supporterKit;
        this.ipv4RoutingSupporter = new IPv4RoutingSupporter(logger2, new d(), new e(), new f(this));
        this.ipv6RoutingResetSupporter = new IPv6RoutingResetSupporter(supporterKit, logger2, new k(this));
        this.ipv6RoutingDisableSupporter = new IPv6RoutingDisableSupporter(supporterKit, logger2, new g(this));
        this.ipv6RoutingOverNatSupporter = new IPv6RoutingOverNatSupporter(supporterKit, logger2, new h(this));
        this.ipv6RoutingOverTransparentProxySupporter = new IPv6RoutingOverTransparentProxySupporter(supporterKit, logger2, fsAdapter, new i(), new j(this));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m29758f(IPv6RoutingStrategy strategy, Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        f32957i.info("Request 'apply an IPV6 routing strategy' received, strategy: " + strategy.getExplanation());
        int i10 = c.f32966a[strategy.ordinal()];
        if (i10 == 1) {
            if (this.ipv6RoutingResetSupporter.m29752a()) {
                return this.ipv6RoutingDisableSupporter.m29727a();
            }
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 3) {
            if (this.ipv6RoutingResetSupporter.m29752a()) {
                return this.ipv6RoutingOverTransparentProxySupporter.m29744h(excludedUidsWithPackageNames, dnsRedirectRules, networksToExclude, excludedForQuicUidsWithPackageNames, quicPorts, redirectPorts, suitableRedirectRulesExceptDns);
            }
            return false;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (this.ipv6RoutingResetSupporter.m29752a()) {
            return this.ipv6RoutingOverNatSupporter.m29733f(excludedUidsWithPackageNames, dnsRedirectRules, networksToExclude, excludedForQuicUidsWithPackageNames, quicPorts, redirectPorts, suitableRedirectRulesExceptDns);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final ParamsForProtection m29759g(boolean activeIPv6NetworkInterfaceExists, boolean ipv6FilteringEnabled, RoutingMode routingMode) {
        IPv6RoutingStrategy iPv6RoutingStrategy;
        Intrinsics3.m34267g(routingMode, "routingMode");
        if (routingMode != RoutingMode.AutoProxy) {
            iPv6RoutingStrategy = IPv6RoutingStrategy.DoNothing;
        } else if (!ipv6FilteringEnabled && activeIPv6NetworkInterfaceExists) {
            iPv6RoutingStrategy = IPv6RoutingStrategy.DisableRouting;
        } else if (ipv6FilteringEnabled && activeIPv6NetworkInterfaceExists) {
            iPv6RoutingStrategy = this.supporterKit.m29784c() ? IPv6RoutingStrategy.RouteUsingNatTable : IPv6RoutingStrategy.RouteUsingTransparentProxy;
        } else {
            iPv6RoutingStrategy = IPv6RoutingStrategy.DoNothing;
        }
        return new ParamsForProtection(iPv6RoutingStrategy);
    }

    /* JADX INFO: renamed from: h */
    public final HashMap<Integer, ArrayList<String>> m29760h(ExcludedApps excludedApps) {
        Map<String, Integer> mapM11477a = excludedApps.m11477a();
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();
        for (Map.Entry<String, Integer> entry : mapM11477a.entrySet()) {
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
    public final List<NetworkRule> m29761i(List<NetworkRule> list) {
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
    public final List<NetworkRule> m29762j(List<NetworkRule> list, List<NetworkRule> list2) {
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
    public final String m29763k() {
        String str = Build.CPU_ABI;
        InterfaceC9496e interfaceC9496eMo34367b = this.fsAdapter.getVirtualRootDir().mo34367b("/init_transparent_socket/" + str + "/init_socket");
        String strMo34366a = interfaceC9496eMo34367b.mo34366a();
        if (!this.fsAdapter.mo9418o(interfaceC9496eMo34367b)) {
            strMo34366a = null;
        }
        if (strMo34366a != null) {
            return strMo34366a;
        }
        byte[] bArrM39923b = AssetsProvider.f41761a.m39923b("/preset/routes_equipment/init_transparent_socket/" + str + "/adguard_ipv6_proxy_init");
        if (bArrM39923b != null) {
            this.fsAdapter.mo9411h(interfaceC9496eMo34367b, bArrM39923b);
            return interfaceC9496eMo34367b.mo34366a();
        }
        f32957i.error("The 'adguard_ipv6_proxy_init' file has not been found, the '" + str + "' arch is not supported yet");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final byte[] m29764l() {
        byte[] bArrM39923b = AssetsProvider.f41761a.m39923b("/preset/routes_equipment/ip6tables");
        return bArrM39923b == null ? new byte[0] : bArrM39923b;
    }

    /* JADX INFO: renamed from: m */
    public final byte[] m29765m() {
        byte[] bArrM39923b = AssetsProvider.f41761a.m39923b("/preset/routes_equipment/iptables");
        return bArrM39923b == null ? new byte[0] : bArrM39923b;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m29766n(int fd, IPv6RoutingStrategy strategy, InterfaceC10177a<Unit> processBeforeMakeSocketTransparent) {
        Intrinsics3.m34267g(strategy, "strategy");
        Intrinsics3.m34267g(processBeforeMakeSocketTransparent, "processBeforeMakeSocketTransparent");
        if (strategy != IPv6RoutingStrategy.RouteUsingTransparentProxy) {
            return true;
        }
        return this.ipv6RoutingOverTransparentProxySupporter.m29748l(fd, processBeforeMakeSocketTransparent);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m29767o(Map<Integer, ? extends List<String>> excludedUidsWithPackageNames, List<NetworkRule> dnsRedirectRules, List<String> networksToExclude, Map<Integer, ? extends List<String>> excludedForQuicUidsWithPackageNames, List<Integer> quicPorts, List<Integer> redirectPorts, List<NetworkRule> suitableRedirectRulesExceptDns) {
        if (this.ipv4RoutingSupporter.m29725k()) {
            return this.ipv4RoutingSupporter.m29722h(excludedUidsWithPackageNames, dnsRedirectRules, networksToExclude, excludedForQuicUidsWithPackageNames, quicPorts, redirectPorts, suitableRedirectRulesExceptDns);
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m29768p(IPv6RoutingStrategy strategy, ExcludedApps excludedApps, List<NetworkRule> redirectRules, List<String> ipv4NetworksToExclude, List<String> ipv6NetworksToExclude, ExcludedApps excludedForQuicApps) {
        Intrinsics3.m34267g(strategy, "strategy");
        Intrinsics3.m34267g(excludedApps, "excludedApps");
        Intrinsics3.m34267g(redirectRules, "redirectRules");
        Intrinsics3.m34267g(ipv4NetworksToExclude, "ipv4NetworksToExclude");
        Intrinsics3.m34267g(ipv6NetworksToExclude, "ipv6NetworksToExclude");
        Intrinsics3.m34267g(excludedForQuicApps, "excludedForQuicApps");
        f32957i.info("Request 'reset and configure system routes' received");
        HashMap<Integer, ArrayList<String>> mapM29760h = m29760h(excludedApps);
        List<NetworkRule> listM29761i = m29761i(redirectRules);
        HashMap<Integer, ArrayList<String>> mapM29760h2 = m29760h(excludedForQuicApps);
        List<Integer> listM28627p = Collections4.m28627p(80, 443);
        List<NetworkRule> listM29762j = m29762j(redirectRules, listM29761i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM29762j) {
            if (((NetworkRule) obj).getProtocol() == Protocol.TCP) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = listM29761i.iterator();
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
        List<Integer> listM28174H0 = _Collections.m28174H0(arrayList2, arrayList3);
        if (!m29767o(mapM29760h, listM29761i, ipv4NetworksToExclude, mapM29760h2, listM28627p, listM28174H0, arrayList) || !m29758f(strategy, mapM29760h, listM29761i, ipv6NetworksToExclude, mapM29760h2, listM28627p, listM28174H0, arrayList)) {
            return false;
        }
        f32957i.info("System routes have been configured successfully");
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m29769q() {
        this.ipv4RoutingSupporter.m29725k();
        this.ipv6RoutingResetSupporter.m29752a();
    }

    /* JADX INFO: renamed from: r */
    public final void m29770r(String command) {
        Logger2 logger2 = f32957i;
        try {
            p560U3.Function1.m11768a(l.f32970e, new m(command, Scp343.f5406a.m6353b(command)));
        } catch (Throwable th) {
            logger2.error("Failed to run command " + command, th);
        }
    }
}
