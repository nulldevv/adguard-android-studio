package p193T2;

import android.content.Context;
import android.net.http.SslCertificate;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.filter.NativeFilterRule;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogEvents;
import p060G.FilteringLogManager;
import p060G.ProxyRequestInfo;
import p060G.TlsConnectionDetails;
import p060G.TlsInfo;
import p070H.AbstractC0712w;
import p070H.C0700k;
import p070H.C0701l;
import p070H.C0702m;
import p070H.C0703n;
import p070H.C0704o;
import p070H.C0705p;
import p070H.C0706q;
import p070H.C0707r;
import p070H.C0708s;
import p070H.C0709t;
import p070H.FirewallManager;
import p071H0.OriginalCertificateInfo;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7.MutableCollections;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p385k3.AndroidVersion;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p416n1.CertificateInfoConverter;
import p427o1.DnsFilterWithMeta;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p458r.BrowsersManager;
import p488t7.InterfaceC10177a;
import p528x3.CloseableExtensions;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T2.g, reason: use source file name */
/* JADX INFO: compiled from: RequestDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 R2\u00020\u0001:\u0002`bBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J;\u0010(\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#*\b\u0012\u0004\u0012\u00020$0#2\u0018\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180&0%H\u0002¢\u0006\u0004\b(\u0010)J[\u00104\u001a\u0004\u0018\u00010\u0014\"\b\b\u0000\u0010+*\u00020**\u00020\u00182\u0006\u0010-\u001a\u00020,2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180.2\b\b\u0002\u00101\u001a\u0002002\u0014\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u000002H\u0002¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\u0004\u0018\u000107*\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0013\u0010;\u001a\u00020:*\u000206H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001aH\u0014¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u0004\u0018\u00010\u00142\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010C\u001a\u00020\u0018¢\u0006\u0004\bD\u0010EJ!\u0010F\u001a\u0004\u0018\u00010\u00142\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010C\u001a\u00020\u0018¢\u0006\u0004\bF\u0010EJ\u0015\u0010H\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0014¢\u0006\u0004\bH\u0010IJ\u0017\u0010M\u001a\u0004\u0018\u00010L2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\b\u0012\u0004\u0012\u00020L0O2\u0006\u0010K\u001a\u00020J¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0014¢\u0006\u0004\bR\u0010IJ\u0015\u0010S\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0014¢\u0006\u0004\bS\u0010IJ\u0015\u0010T\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u0014¢\u0006\u0004\bT\u0010IJ\u0015\u0010W\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bY\u0010XJ\u0015\u0010Z\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bZ\u0010XJ\u001d\u0010^\u001a\u00020\u001a2\u0006\u0010\\\u001a\u00020[2\u0006\u0010]\u001a\u00020\u0018¢\u0006\u0004\b^\u0010_R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020o0n8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001d\u0010w\u001a\b\u0012\u0004\u0012\u00020\u00180n8\u0006¢\u0006\f\n\u0004\bu\u0010q\u001a\u0004\bv\u0010sR\u0014\u0010z\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010yR$\u0010\u007f\u001a\u0012\u0012\u0004\u0012\u00020L0{j\b\u0012\u0004\u0012\u00020L`|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~¨\u0006\u0080\u0001"}, m34209d2 = {"LT2/g;", "Landroidx/lifecycle/ViewModel;", "LG/n;", "filteringLogManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LH/x;", "firewallManager", "Lp0/a;", "localizationManager", "Lh/d;", "appsProvider", "Lr/a;", "browsersManager", "Lm3/N;", "threading", "<init>", "(LG/n;Lcom/adguard/android/management/filtering/a;Ly/c;LH/x;Lp0/a;Lh/d;Lr/a;Lm3/N;)V", "", "packageName", "u", "(Ljava/lang/String;)Ljava/lang/String;", "", "messageId", "Le7/E;", "z", "(I)V", "LG/h$n;", "F", "(LG/h$n;)LG/h$n;", "LG/h$o;", "G", "(LG/h$o;)LG/h$o;", "", "Lcom/adguard/filter/NativeFilterRule;", "", "Le7/n;", "seen", "o", "([Lcom/adguard/filter/NativeFilterRule;Ljava/util/Set;)[Lcom/adguard/filter/NativeFilterRule;", "Lp1/a;", "T", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "defaultNames", "", "useStandardLocalizations", "Lkotlin/Function1;", "getFilterLambda", "j", "(ILandroid/content/Context;Ljava/util/Map;ZLkotlin/jvm/functions/Function1;)Ljava/lang/String;", "LG/s;", "LH0/a;", "E", "(LG/s;)LH0/a;", "LG/r;", "D", "(LG/s;)LG/r;", "onCleared", "()V", "", "id", "A", "(J)V", "filterId", "q", "(Landroid/content/Context;I)Ljava/lang/String;", "p", "rule", "B", "(Ljava/lang/String;)V", "LG/h;", NotificationCompat.CATEGORY_EVENT, "LT2/c;", "r", "(LG/h;)LT2/c;", "", "s", "(LG/h;)Ljava/util/List;", "l", "n", "C", "LT2/k;", "ruleType", "w", "(LT2/k;)V", "x", "y", "LH/w;", "strategy", "uid", "m", "(LH/w;I)V", "a", "LG/n;", "b", "Lcom/adguard/android/management/filtering/a;", "c", "Ly/c;", DateTokenConverter.CONVERTER_KEY, "LH/x;", "e", "Lp0/a;", "f", "Lh/d;", "g", "Lr/a;", "Lg5/l;", "LT2/g$b;", "h", "Lg5/l;", "v", "()Lg5/l;", "liveData", IntegerTokenConverter.CONVERTER_KEY, "t", "filterRuleEventLiveData", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "k", "Ljava/util/ArrayList;", "filterRuleActions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RequestDetailsViewModel extends ViewModel {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f9951m = LoggerFactory.f756a.m1215b(Reflection.m34216b(RequestDetailsViewModel.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<b> liveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<Integer> filterRuleEventLiveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ArrayList<FilterRuleAction> filterRuleActions;

    /* JADX INFO: renamed from: T2.g$b */
    /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LT2/g$b;", "", "a", "b", "LT2/g$b$a;", "LT2/g$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: T2.g$b$a */
        /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LT2/g$b$a;", "LT2/g$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a */
            public static final a f9963a = new a();
        }

        /* JADX INFO: renamed from: T2.g$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\t\u000b\u000e\u0010\u0014\u0015\u0016\u0017\u0018\u0019B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u001a"}, m34209d2 = {"LT2/g$b$b;", "LG/h;", "T", "LT2/g$b;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h;ILjava/lang/String;)V", "a", "LG/h;", "()LG/h;", "b", "I", "c", "()I", "Ljava/lang/String;", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static class C10983b<T extends FilteringLogEvents> implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final T event;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final int uid;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final String label;

            /* JADX INFO: renamed from: T2.g$b$b$a */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$a;", "LT2/g$b$b;", "LG/h$c;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$c;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends C10983b<FilteringLogEvents.BlockedByFirewallRequest> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FilteringLogEvents.BlockedByFirewallRequest event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$b;", "LT2/g$b$b;", "LG/h$d;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$d;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C10984b extends C10983b<FilteringLogEvents.BlockedByNetworkRuleRequest> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10984b(FilteringLogEvents.BlockedByNetworkRuleRequest event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$c */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$c;", "LT2/g$b$b;", "LG/h$f;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$f;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends C10983b<FilteringLogEvents.BlockedGQuicRequest> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(FilteringLogEvents.BlockedGQuicRequest event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$d */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$d;", "LT2/g$b$b;", "LG/h$h;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$h;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class d extends C10983b<FilteringLogEvents.BypassedRequest> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(FilteringLogEvents.BypassedRequest event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$e */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$e;", "LT2/g$b$b;", "LG/h$k;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$k;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class e extends C10983b<FilteringLogEvents.k> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(FilteringLogEvents.k event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$f */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$f;", "LT2/g$b$b;", "LG/h$n;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$n;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class f extends C10983b<FilteringLogEvents.ModifiedCookie> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(FilteringLogEvents.ModifiedCookie event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$g */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LT2/g$b$b$g;", "LT2/g$b$b;", "LG/h$o;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "LH0/a;", "originalCertificateInfo", "LG/r;", "tlsConnectionDetails", "<init>", "(LG/h$o;Ljava/lang/Integer;Ljava/lang/String;LH0/a;LG/r;)V", DateTokenConverter.CONVERTER_KEY, "LH0/a;", "()LH0/a;", "e", "LG/r;", "()LG/r;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class g extends C10983b<FilteringLogEvents.o> {

                /* JADX INFO: renamed from: d, reason: from kotlin metadata */
                public final OriginalCertificateInfo originalCertificateInfo;

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final TlsConnectionDetails tlsConnectionDetails;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(FilteringLogEvents.o event, Integer num, String label, OriginalCertificateInfo originalCertificateInfo, TlsConnectionDetails tlsConnectionDetails) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                    this.originalCertificateInfo = originalCertificateInfo;
                    this.tlsConnectionDetails = tlsConnectionDetails;
                }

                /* JADX INFO: renamed from: d, reason: from getter */
                public final OriginalCertificateInfo getOriginalCertificateInfo() {
                    return this.originalCertificateInfo;
                }

                /* JADX INFO: renamed from: e, reason: from getter */
                public final TlsConnectionDetails getTlsConnectionDetails() {
                    return this.tlsConnectionDetails;
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$h */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$h;", "LT2/g$b$b;", "LG/h$r;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$r;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class h extends C10983b<FilteringLogEvents.RemovedHtmlElement> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(FilteringLogEvents.RemovedHtmlElement event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            /* JADX INFO: renamed from: T2.g$b$b$i */
            /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LT2/g$b$b$i;", "LT2/g$b$b;", "LG/h$s;", NotificationCompat.CATEGORY_EVENT, "", "uid", "", "label", "<init>", "(LG/h$s;Ljava/lang/Integer;Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class i extends C10983b<FilteringLogEvents.WhitelistedByNetworkRuleRequest> {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public i(FilteringLogEvents.WhitelistedByNetworkRuleRequest event, Integer num, String label) {
                    super(event, num != null ? num.intValue() : -1, label);
                    Intrinsics3.m34267g(event, "event");
                    Intrinsics3.m34267g(label, "label");
                }
            }

            public C10983b(T event, int i10, String label) {
                Intrinsics3.m34267g(event, "event");
                Intrinsics3.m34267g(label, "label");
                this.event = event;
                this.uid = i10;
                this.label = label;
            }

            /* JADX INFO: renamed from: a */
            public final T m11466a() {
                return this.event;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getUid() {
                return this.uid;
            }
        }
    }

    /* JADX INFO: renamed from: T2.g$c */
    /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9969a;

        static {
            int[] iArr = new int[RuleType2.values().length];
            try {
                iArr[RuleType2.Block.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RuleType2.Whitelist.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9969a = iArr;
        }
    }

    /* JADX INFO: renamed from: T2.g$d */
    /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Lp1/a;", "a", "(I)Lp1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Integer, Filter2> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Filter2 m11471a(int i10) {
            DnsFilterWithMeta dnsFilterWithMetaMo40051L3 = RequestDetailsViewModel.this.dnsFilteringManager.mo40051L3(i10);
            if (dnsFilterWithMetaMo40051L3 != null) {
                return dnsFilterWithMetaMo40051L3.getFilter();
            }
            return null;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Filter2 invoke(Integer num) {
            return m11471a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: T2.g$e */
    /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Lp1/a;", "a", "(I)Lp1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Integer, Filter2> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Filter2 m11472a(int i10) {
            FilterWithMeta filterWithMetaMo16488L3 = RequestDetailsViewModel.this.filteringManager.mo16488L3(i10);
            if (filterWithMetaMo16488L3 != null) {
                return filterWithMetaMo16488L3.getFilter();
            }
            return null;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Filter2 invoke(Integer num) {
            return m11472a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: T2.g$f */
    /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9973i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10) {
            super(0);
            this.f9973i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RequestDetailsViewModel.this.m11459t().postValue(Integer.valueOf(this.f9973i));
        }
    }

    /* JADX INFO: renamed from: T2.g$g */
    /* JADX INFO: compiled from: RequestDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f9975i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j10) {
            super(0);
            this.f9975i = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b iVar;
            Map<Integer, List<String>> mapM29385w = RequestDetailsViewModel.this.appsProvider.m29385w(false);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, List<String>> entry : mapM29385w.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                List<String> value = entry.getValue();
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Tuples3.m27680a((String) it.next(), Integer.valueOf(iIntValue)));
                }
                MutableCollections.m28640C(arrayList, arrayList2);
            }
            Map mapM28289s = Maps2.m28289s(arrayList);
            FilteringLogEvents filteringLogEventsM3597hc = RequestDetailsViewModel.this.filteringLogManager.m3597hc(this.f9975i);
            if (filteringLogEventsM3597hc instanceof FilteringLogEvents.BlockedByFirewallRequest) {
                FilteringLogEvents.BlockedByFirewallRequest blockedByFirewallRequest = (FilteringLogEvents.BlockedByFirewallRequest) filteringLogEventsM3597hc;
                iVar = new b.C10983b.a(blockedByFirewallRequest, (Integer) mapM28289s.get(blockedByFirewallRequest.getPackageName()), RequestDetailsViewModel.this.m11460u(blockedByFirewallRequest.getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
                FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (FilteringLogEvents.BlockedByNetworkRuleRequest) filteringLogEventsM3597hc;
                iVar = new b.C10983b.C10984b(blockedByNetworkRuleRequest, (Integer) mapM28289s.get(blockedByNetworkRuleRequest.getPackageName()), RequestDetailsViewModel.this.m11460u(blockedByNetworkRuleRequest.getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.BlockedGQuicRequest) {
                FilteringLogEvents.BlockedGQuicRequest blockedGQuicRequest = (FilteringLogEvents.BlockedGQuicRequest) filteringLogEventsM3597hc;
                iVar = new b.C10983b.c(blockedGQuicRequest, (Integer) mapM28289s.get(blockedGQuicRequest.getPackageName()), RequestDetailsViewModel.this.m11460u(blockedGQuicRequest.getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.BypassedRequest) {
                FilteringLogEvents.BypassedRequest bypassedRequest = (FilteringLogEvents.BypassedRequest) filteringLogEventsM3597hc;
                iVar = new b.C10983b.d(bypassedRequest, (Integer) mapM28289s.get(bypassedRequest.getPackageName()), RequestDetailsViewModel.this.m11460u(bypassedRequest.getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.k) {
                FilteringLogEvents.k kVar = (FilteringLogEvents.k) filteringLogEventsM3597hc;
                iVar = new b.C10983b.e(kVar, (Integer) mapM28289s.get(kVar.getRequest().getPackageName()), RequestDetailsViewModel.this.m11460u(kVar.getRequest().getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.ModifiedCookie) {
                FilteringLogEvents.ModifiedCookie modifiedCookie = (FilteringLogEvents.ModifiedCookie) filteringLogEventsM3597hc;
                iVar = new b.C10983b.f(RequestDetailsViewModel.this.m11448F(modifiedCookie), (Integer) mapM28289s.get(modifiedCookie.getPackageName()), RequestDetailsViewModel.this.m11460u(modifiedCookie.getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.o) {
                FilteringLogEvents.o oVar = (FilteringLogEvents.o) filteringLogEventsM3597hc;
                FilteringLogEvents.o oVarM11449G = RequestDetailsViewModel.this.m11449G(oVar);
                Integer num = (Integer) mapM28289s.get(oVar.getRequest().getPackageName());
                String strM11460u = RequestDetailsViewModel.this.m11460u(oVar.getRequest().getPackageName());
                TlsInfo tlsInfoM3646y = oVar.getRequest().m3646y();
                OriginalCertificateInfo originalCertificateInfoM11447E = tlsInfoM3646y != null ? RequestDetailsViewModel.this.m11447E(tlsInfoM3646y) : null;
                TlsInfo tlsInfoM3646y2 = oVar.getRequest().m3646y();
                iVar = new b.C10983b.g(oVarM11449G, num, strM11460u, originalCertificateInfoM11447E, tlsInfoM3646y2 != null ? RequestDetailsViewModel.this.m11446D(tlsInfoM3646y2) : null);
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.RemovedHtmlElement) {
                FilteringLogEvents.RemovedHtmlElement removedHtmlElement = (FilteringLogEvents.RemovedHtmlElement) filteringLogEventsM3597hc;
                iVar = new b.C10983b.h(removedHtmlElement, (Integer) mapM28289s.get(removedHtmlElement.getPackageName()), RequestDetailsViewModel.this.m11460u(removedHtmlElement.getPackageName()));
            } else if (filteringLogEventsM3597hc instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
                FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (FilteringLogEvents.WhitelistedByNetworkRuleRequest) filteringLogEventsM3597hc;
                iVar = new b.C10983b.i(whitelistedByNetworkRuleRequest, (Integer) mapM28289s.get(whitelistedByNetworkRuleRequest.getPackageName()), RequestDetailsViewModel.this.m11460u(whitelistedByNetworkRuleRequest.getPackageName()));
            } else {
                iVar = b.a.f9963a;
            }
            RequestDetailsViewModel.this.m11461v().postValue(iVar);
        }
    }

    public RequestDetailsViewModel(FilteringLogManager filteringLogManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, FirewallManager firewallManager, LocalizationManager localizationManager, AppsProvider appsProvider, BrowsersManager browsersManager, Threading threading) {
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringLogManager = filteringLogManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.firewallManager = firewallManager;
        this.localizationManager = localizationManager;
        this.appsProvider = appsProvider;
        this.browsersManager = browsersManager;
        this.liveData = new RealTimeLiveData<>();
        this.filterRuleEventLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("request-details-view-model");
        this.filterRuleActions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ String m11442k(RequestDetailsViewModel requestDetailsViewModel, int i10, Context context, Map map, boolean z9, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z9 = true;
        }
        return requestDetailsViewModel.m11450j(i10, context, map, z9, function1);
    }

    /* JADX INFO: renamed from: A */
    public final void m11443A(long id) {
        this.singleThread.mo34931d(new g(id));
    }

    /* JADX INFO: renamed from: B */
    public final void m11444B(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        this.dnsFilteringManager.mo40095g3(rule);
    }

    /* JADX INFO: renamed from: C */
    public final void m11445C(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        this.filteringManager.mo16537g3(rule);
    }

    /* JADX INFO: renamed from: D */
    public final TlsConnectionDetails m11446D(TlsInfo tlsInfo) {
        String strTlsVersionCodeToString = tlsInfo.getQuic() ? "QUIC" : ProxyUtils.tlsVersionCodeToString(tlsInfo.getTlsVersion());
        Intrinsics3.m34264d(strTlsVersionCodeToString);
        return new TlsConnectionDetails(strTlsVersionCodeToString, tlsInfo.getCipher(), tlsInfo.getEch(), tlsInfo.getQuic());
    }

    /* JADX INFO: renamed from: E */
    public final OriginalCertificateInfo m11447E(TlsInfo tlsInfo) {
        String strM35361c;
        BigInteger serialNumber;
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(tlsInfo.getCert()));
            X509Certificate x509Certificate = certificateGenerateCertificate instanceof X509Certificate ? (X509Certificate) certificateGenerateCertificate : null;
            SslCertificate sslCertificate = x509Certificate != null ? new SslCertificate(x509Certificate) : null;
            boolean z9 = false;
            if (x509Certificate != null) {
                try {
                    x509Certificate.checkValidity();
                    Unit unit = Unit.f31232a;
                    z9 = true;
                } catch (Throwable th) {
                    f9951m.debug("Certificate validity check failed", th);
                }
            }
            boolean z10 = z9;
            if (sslCertificate == null) {
                return null;
            }
            String cName = sslCertificate.getIssuedTo().getCName();
            String oName = sslCertificate.getIssuedTo().getOName();
            String cName2 = sslCertificate.getIssuedBy().getCName();
            String oName2 = sslCertificate.getIssuedBy().getOName();
            Date validNotBeforeDate = sslCertificate.getValidNotBeforeDate();
            Date validNotAfterDate = sslCertificate.getValidNotAfterDate();
            String strM35360b = CertificateInfoConverter.m35360b(tlsInfo.getCert(), "SHA-256");
            String strM35360b2 = CertificateInfoConverter.m35360b(tlsInfo.getCert(), "SHA-1");
            List<String> listM35362d = CertificateInfoConverter.m35362d(x509Certificate);
            if (AndroidVersion.f36465a.m33748e()) {
                X509Certificate x509Certificate2 = sslCertificate.getX509Certificate();
                strM35361c = CertificateInfoConverter.m35361c((x509Certificate2 == null || (serialNumber = x509Certificate2.getSerialNumber()) == null) ? null : serialNumber.toByteArray());
            } else {
                strM35361c = null;
            }
            Intrinsics3.m34264d(cName);
            Intrinsics3.m34264d(oName);
            Intrinsics3.m34264d(cName2);
            Intrinsics3.m34264d(oName2);
            Intrinsics3.m34264d(validNotBeforeDate);
            Intrinsics3.m34264d(validNotAfterDate);
            return new OriginalCertificateInfo(cName, oName, cName2, oName2, strM35361c, validNotBeforeDate, validNotAfterDate, strM35360b, strM35360b2, listM35362d, z10);
        } catch (Throwable th2) {
            f9951m.mo1129m("Certificate exception occurred", th2);
            return null;
        }
    }

    /* JADX INFO: renamed from: F */
    public final FilteringLogEvents.ModifiedCookie m11448F(FilteringLogEvents.ModifiedCookie modifiedCookie) {
        NativeFilterRule[] nativeFilterRuleArr;
        NativeFilterRule[] appliedRules = modifiedCookie.getAppliedRules();
        if (appliedRules != null) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            for (NativeFilterRule nativeFilterRule : appliedRules) {
                if (hashSet.add(Tuples3.m27680a(nativeFilterRule.ruleText, Integer.valueOf(nativeFilterRule.filterListId)))) {
                    arrayList.add(nativeFilterRule);
                }
            }
            nativeFilterRuleArr = (NativeFilterRule[]) arrayList.toArray(new NativeFilterRule[0]);
        } else {
            nativeFilterRuleArr = null;
        }
        return modifiedCookie.m3487a((1983 & 1) != 0 ? modifiedCookie.packageName : null, (1983 & 2) != 0 ? modifiedCookie.source : null, (1983 & 4) != 0 ? modifiedCookie.originalCookieValue : null, (1983 & 8) != 0 ? modifiedCookie.originalCookieName : null, (1983 & 16) != 0 ? modifiedCookie.modifiedCookieValue : null, (1983 & 32) != 0 ? modifiedCookie.modifiedCookieName : null, (1983 & 64) != 0 ? modifiedCookie.appliedRules : nativeFilterRuleArr, (1983 & 128) != 0 ? modifiedCookie.requestUrl : null, (1983 & 256) != 0 ? modifiedCookie.referrerUrl : null, (1983 & 512) != 0 ? modifiedCookie.domain : null, (1983 & 1024) != 0 ? modifiedCookie.creationTime : 0L);
    }

    /* JADX INFO: renamed from: G */
    public final FilteringLogEvents.o m11449G(FilteringLogEvents.o oVar) {
        NativeFilterRule[] nativeFilterRuleArrM11454o;
        NativeFilterRule[] nativeFilterRuleArrM11454o2;
        NativeFilterRule[] nativeFilterRuleArrM11454o3;
        NativeFilterRule[] nativeFilterRuleArrM11454o4;
        NativeFilterRule[] nativeFilterRuleArrM11454o5;
        NativeFilterRule[] nativeFilterRuleArrM11454o6;
        NativeFilterRule[] nativeFilterRuleArrM11454o7;
        NativeFilterRule[] nativeFilterRuleArrM11454o8;
        NativeFilterRule[] nativeFilterRuleArrM11454o9;
        NativeFilterRule[] nativeFilterRuleArrM11454o10;
        NativeFilterRule[] nativeFilterRuleArrM11454o11;
        NativeFilterRule[] nativeFilterRuleArrM11454o12;
        RequestProcessedEvent.AppliedRules appliedRules = oVar.getRequest().getAppliedRules();
        if (appliedRules == null) {
            return oVar;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NativeFilterRule nativeFilterRule = appliedRules.url;
        if (nativeFilterRule != null) {
            linkedHashSet.add(Tuples3.m27680a(nativeFilterRule.ruleText, Integer.valueOf(nativeFilterRule.filterListId)));
        }
        NativeFilterRule nativeFilterRule2 = appliedRules.referrer;
        if (nativeFilterRule2 != null) {
            linkedHashSet.add(Tuples3.m27680a(nativeFilterRule2.ruleText, Integer.valueOf(nativeFilterRule2.filterListId)));
        }
        NativeFilterRule nativeFilterRule3 = appliedRules.basicContent;
        if (nativeFilterRule3 != null) {
            linkedHashSet.add(Tuples3.m27680a(nativeFilterRule3.ruleText, Integer.valueOf(nativeFilterRule3.filterListId)));
        }
        RequestProcessedEvent.AppliedRules appliedRules2 = new RequestProcessedEvent.AppliedRules();
        appliedRules2.url = appliedRules.url;
        appliedRules2.referrer = appliedRules.referrer;
        appliedRules2.basicContent = appliedRules.basicContent;
        NativeFilterRule[] nativeFilterRuleArr = appliedRules.removeparam;
        NativeFilterRule[] nativeFilterRuleArrM11454o13 = null;
        if (nativeFilterRuleArr != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr);
            nativeFilterRuleArrM11454o = m11454o(nativeFilterRuleArr, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o = null;
        }
        appliedRules2.removeparam = nativeFilterRuleArrM11454o;
        NativeFilterRule[] nativeFilterRuleArr2 = appliedRules.urltransform;
        if (nativeFilterRuleArr2 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr2);
            nativeFilterRuleArrM11454o2 = m11454o(nativeFilterRuleArr2, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o2 = null;
        }
        appliedRules2.urltransform = nativeFilterRuleArrM11454o2;
        NativeFilterRule[] nativeFilterRuleArr3 = appliedRules.xmlprune;
        if (nativeFilterRuleArr3 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr3);
            nativeFilterRuleArrM11454o3 = m11454o(nativeFilterRuleArr3, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o3 = null;
        }
        appliedRules2.xmlprune = nativeFilterRuleArrM11454o3;
        NativeFilterRule[] nativeFilterRuleArr4 = appliedRules.jsonprune;
        if (nativeFilterRuleArr4 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr4);
            nativeFilterRuleArrM11454o4 = m11454o(nativeFilterRuleArr4, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o4 = null;
        }
        appliedRules2.jsonprune = nativeFilterRuleArrM11454o4;
        NativeFilterRule[] nativeFilterRuleArr5 = appliedRules.hls;
        if (nativeFilterRuleArr5 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr5);
            nativeFilterRuleArrM11454o5 = m11454o(nativeFilterRuleArr5, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o5 = null;
        }
        appliedRules2.hls = nativeFilterRuleArrM11454o5;
        NativeFilterRule[] nativeFilterRuleArr6 = appliedRules.csp;
        if (nativeFilterRuleArr6 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr6);
            nativeFilterRuleArrM11454o6 = m11454o(nativeFilterRuleArr6, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o6 = null;
        }
        appliedRules2.csp = nativeFilterRuleArrM11454o6;
        NativeFilterRule[] nativeFilterRuleArr7 = appliedRules.replace;
        if (nativeFilterRuleArr7 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr7);
            nativeFilterRuleArrM11454o7 = m11454o(nativeFilterRuleArr7, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o7 = null;
        }
        appliedRules2.replace = nativeFilterRuleArrM11454o7;
        NativeFilterRule[] nativeFilterRuleArr8 = appliedRules.removeheader;
        if (nativeFilterRuleArr8 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr8);
            nativeFilterRuleArrM11454o8 = m11454o(nativeFilterRuleArr8, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o8 = null;
        }
        appliedRules2.removeheader = nativeFilterRuleArrM11454o8;
        NativeFilterRule[] nativeFilterRuleArr9 = appliedRules.permissions;
        if (nativeFilterRuleArr9 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr9);
            nativeFilterRuleArrM11454o9 = m11454o(nativeFilterRuleArr9, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o9 = null;
        }
        appliedRules2.permissions = nativeFilterRuleArrM11454o9;
        NativeFilterRule[] nativeFilterRuleArr10 = appliedRules.referrerpolicy;
        if (nativeFilterRuleArr10 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr10);
            nativeFilterRuleArrM11454o10 = m11454o(nativeFilterRuleArr10, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o10 = null;
        }
        appliedRules2.referrerpolicy = nativeFilterRuleArrM11454o10;
        NativeFilterRule[] nativeFilterRuleArr11 = appliedRules.cookie;
        if (nativeFilterRuleArr11 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr11);
            nativeFilterRuleArrM11454o11 = m11454o(nativeFilterRuleArr11, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o11 = null;
        }
        appliedRules2.cookie = nativeFilterRuleArrM11454o11;
        NativeFilterRule[] nativeFilterRuleArr12 = appliedRules.stealth;
        if (nativeFilterRuleArr12 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr12);
            nativeFilterRuleArrM11454o12 = m11454o(nativeFilterRuleArr12, linkedHashSet);
        } else {
            nativeFilterRuleArrM11454o12 = null;
        }
        appliedRules2.stealth = nativeFilterRuleArrM11454o12;
        NativeFilterRule[] nativeFilterRuleArr13 = appliedRules.extension;
        if (nativeFilterRuleArr13 != null) {
            Intrinsics3.m34264d(nativeFilterRuleArr13);
            nativeFilterRuleArrM11454o13 = m11454o(nativeFilterRuleArr13, linkedHashSet);
        }
        appliedRules2.extension = nativeFilterRuleArrM11454o13;
        appliedRules2.badfilter = appliedRules.badfilter;
        ProxyRequestInfo request = oVar.getRequest();
        return oVar.mo3365c(request.m3623a((8126463 & 1) != 0 ? request.packageName : null, (8126463 & 2) != 0 ? request.protocol : null, (8126463 & 4) != 0 ? request.sessionId : 0L, (8126463 & 8) != 0 ? request.httpMethod : null, (8126463 & 16) != 0 ? request.requestUrl : null, (8126463 & 32) != 0 ? request.destinationAddress : null, (8126463 & 64) != 0 ? request.domain : null, (8126463 & 128) != 0 ? request.referrerUrl : null, (8126463 & 256) != 0 ? request.redirectUrl : null, (8126463 & 512) != 0 ? request.thirdPartyRequest : false, (8126463 & 1024) != 0 ? request.modifiedMetaReasons : null, (8126463 & 2048) != 0 ? request.modifiedContentReasons : null, (8126463 & 4096) != 0 ? request.creationTime : 0L, (8126463 & 8192) != 0 ? request.elapsedTime : 0L, (8126463 & 16384) != 0 ? request.sent : 0L, (8126463 & 32768) != 0 ? request.received : 0L, (8126463 & 65536) != 0 ? request.resourceTypes : null, (131072 & 8126463) != 0 ? request.statuses : null, (8126463 & 262144) != 0 ? request.appliedRules : appliedRules2, (8126463 & 524288) != 0 ? request.appliedStealthModeOptions : null, (8126463 & 1048576) != 0 ? request.remoteAddress : null, (8126463 & 2097152) != 0 ? request.language : null, (8126463 & 4194304) != 0 ? request._tlsInfo : null));
    }

    /* JADX INFO: renamed from: j */
    public final <T extends Filter2> String m11450j(int i10, Context context, Map<Integer, Integer> map, boolean z9, Function1<? super Integer, ? extends T> function1) {
        LocalizationInfo localizationInfoMo37175P0;
        String name;
        String string;
        Integer num = map.get(Integer.valueOf(i10));
        if (num != null && (string = context.getString(num.intValue())) != null) {
            return string;
        }
        T tInvoke = function1.invoke(Integer.valueOf(i10));
        if (tInvoke == null) {
            return null;
        }
        if (z9 && (localizationInfoMo37175P0 = this.localizationManager.mo37175P0(tInvoke.getId())) != null && (name = localizationInfoMo37175P0.getName()) != null) {
            return name;
        }
        String str = tInvoke.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
        return str;
    }

    /* JADX INFO: renamed from: l */
    public final void m11451l(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        this.dnsFilteringManager.mo40106j1(rule);
    }

    /* JADX INFO: renamed from: m */
    public final void m11452m(AbstractC0712w strategy, int uid) {
        Intrinsics3.m34267g(strategy, "strategy");
        if (strategy instanceof C0700k) {
            this.firewallManager.mo4112e5(uid, Boolean.TRUE).m35048c();
            return;
        }
        if (strategy instanceof C0701l) {
            this.firewallManager.mo4115k7(uid, Boolean.TRUE).m35048c();
            return;
        }
        if (strategy instanceof C0703n) {
            this.firewallManager.mo4103U6(uid, Boolean.TRUE).m35048c();
            return;
        }
        if (strategy instanceof C0704o) {
            this.firewallManager.mo4099T7(uid, Boolean.TRUE).m35048c();
            return;
        }
        if (strategy instanceof C0702m) {
            this.firewallManager.mo4108Z5(uid, Boolean.TRUE).m35048c();
            return;
        }
        if (strategy instanceof C0705p) {
            this.firewallManager.mo4111da(true);
            return;
        }
        if (strategy instanceof C0706q) {
            this.firewallManager.mo4102U5(true);
            return;
        }
        if (strategy instanceof C0708s) {
            this.firewallManager.mo4105W8(true);
        } else if (strategy instanceof C0709t) {
            this.firewallManager.mo4101U3(true);
        } else if (strategy instanceof C0707r) {
            this.firewallManager.mo4094N5(true);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m11453n(String rule) {
        Intrinsics3.m34267g(rule, "rule");
        this.filteringManager.mo16547j1(rule);
    }

    /* JADX INFO: renamed from: o */
    public final NativeFilterRule[] m11454o(NativeFilterRule[] nativeFilterRuleArr, Set<Tuples<String, Integer>> set) {
        ArrayList arrayList = new ArrayList();
        for (NativeFilterRule nativeFilterRule : nativeFilterRuleArr) {
            if (set.add(Tuples3.m27680a(nativeFilterRule.ruleText, Integer.valueOf(nativeFilterRule.filterListId)))) {
                arrayList.add(nativeFilterRule);
            }
        }
        NativeFilterRule[] nativeFilterRuleArr2 = (NativeFilterRule[]) arrayList.toArray(new NativeFilterRule[0]);
        if (!(nativeFilterRuleArr2.length == 0)) {
            return nativeFilterRuleArr2;
        }
        return null;
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        Iterator<T> it = this.filterRuleActions.iterator();
        while (it.hasNext()) {
            CloseableExtensions.m39813a((FilterRuleAction) it.next());
        }
        super.onCleared();
    }

    /* JADX INFO: renamed from: p */
    public final String m11455p(Context context, int filterId) {
        if (context == null) {
            return null;
        }
        return m11450j(filterId, context, MapsJVM.m28275e(Tuples3.m27680a(-1, Integer.valueOf(C7996l.f28662Cy))), false, new d());
    }

    /* JADX INFO: renamed from: q */
    public final String m11456q(Context context, int filterId) {
        if (context == null) {
            return null;
        }
        return m11442k(this, filterId, context, Maps2.m28281k(Tuples3.m27680a(-1, Integer.valueOf(C7996l.f28662Cy)), Tuples3.m27680a(-2, Integer.valueOf(C7996l.f28831Gv))), false, new e(), 4, null);
    }

    /* JADX INFO: renamed from: r */
    public final FilterRuleAction m11457r(FilteringLogEvents event) {
        Intrinsics3.m34267g(event, "event");
        FilterRuleAction filterRuleActionM11419a = FilterRuleActionSupporter.f9937a.m11419a(event);
        if (filterRuleActionM11419a == null) {
            return null;
        }
        this.filterRuleActions.add(filterRuleActionM11419a);
        return filterRuleActionM11419a;
    }

    /* JADX INFO: renamed from: s */
    public final List<FilterRuleAction> m11458s(FilteringLogEvents event) {
        Intrinsics3.m34267g(event, "event");
        List<FilterRuleAction> listM11420b = FilterRuleActionSupporter.f9937a.m11420b(event);
        this.filterRuleActions.addAll(listM11420b);
        return listM11420b;
    }

    /* JADX INFO: renamed from: t */
    public final RealTimeLiveData<Integer> m11459t() {
        return this.filterRuleEventLiveData;
    }

    /* JADX INFO: renamed from: u */
    public final String m11460u(String packageName) {
        return this.appsProvider.m29375m(packageName);
    }

    /* JADX INFO: renamed from: v */
    public final RealTimeLiveData<b> m11461v() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: w */
    public final void m11462w(RuleType2 ruleType) {
        int i10;
        Intrinsics3.m34267g(ruleType, "ruleType");
        int i11 = c.f9969a[ruleType.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f29000Kw;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f28874Hw;
        }
        m11465z(i10);
    }

    /* JADX INFO: renamed from: x */
    public final void m11463x(RuleType2 ruleType) {
        int i10;
        Intrinsics3.m34267g(ruleType, "ruleType");
        int i11 = c.f9969a[ruleType.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f29042Lw;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f28916Iw;
        }
        m11465z(i10);
    }

    /* JADX INFO: renamed from: y */
    public final void m11464y(RuleType2 ruleType) {
        int i10;
        Intrinsics3.m34267g(ruleType, "ruleType");
        int i11 = c.f9969a[ruleType.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f29084Mw;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f28958Jw;
        }
        m11465z(i10);
    }

    /* JADX INFO: renamed from: z */
    public final void m11465z(@StringRes int messageId) {
        this.singleThread.mo34931d(new f(messageId));
    }
}
