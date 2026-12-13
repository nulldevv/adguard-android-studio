package p063H;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import com.adguard.corelibs.proxy.DefaultFilteringSettings;
import com.adguard.corelibs.proxy.ProxyUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p027D.FilteringPermissionsBundle;
import p027D.PermissionsProvider;
import p180U.HttpsFilteringSettingsImpExData;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p319h.AppsProvider;
import p340j0.ProcessInfoProvider;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p431s1.Configurations;
import p441t1.HttpsFilteringSettingsStorage;
import p443t3.InterfaceC7168a;
import p444t4.AssetsProvider;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H.h, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b3\u0018\u0000 \u009b\u00012\u00020\u0001:\u00029;BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001f\u001a\u00020\u001c*\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020\u001c0/H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020\u001c0/H\u0016¢\u0006\u0004\b2\u00101J\u000f\u00104\u001a\u000203H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR(\u0010`\u001a\u0004\u0018\u00010!2\b\u0010[\u001a\u0004\u0018\u00010!8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010e\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010h\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010b\"\u0004\bg\u0010dR$\u0010n\u001a\u00020i2\u0006\u0010[\u001a\u00020i8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR$\u0010q\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010b\"\u0004\bp\u0010dR$\u0010t\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010b\"\u0004\bs\u0010dR0\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\bu\u00101\"\u0004\bv\u0010wR0\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\bx\u00101\"\u0004\by\u0010wR0\u0010}\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\b{\u00101\"\u0004\b|\u0010wR1\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\f\u001a\u0004\b~\u00101\"\u0004\b\u007f\u0010wR3\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u00101\"\u0005\b\u0082\u0001\u0010wR3\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u00101\"\u0005\b\u0085\u0001\u0010wR3\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u00101\"\u0005\b\u0088\u0001\u0010wR3\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u00101\"\u0005\b\u008b\u0001\u0010wR3\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001c0/8V@RX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u00101\"\u0005\b\u008e\u0001\u0010wR\u001c\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0/8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u00101R'\u0010\u0094\u0001\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0092\u0001\u0010b\"\u0005\b\u0093\u0001\u0010dR'\u0010\u0097\u0001\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0095\u0001\u0010b\"\u0005\b\u0096\u0001\u0010dR'\u0010\u009a\u0001\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\u001d8V@VX\u0096\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0001\u0010b\"\u0005\b\u0099\u0001\u0010d¨\u0006\u009c\u0001"}, m19802d2 = {"LH/h;", "LH/g;", "Lt1/B;", "storage", "Ls1/a;", "configurations", "Lj0/a;", "processInfoProvider", "LD/b;", "permissionsProvider", "Lh/d;", "appsProvider", "Lt3/a;", "fsAdapter", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lt1/B;Ls1/a;Lj0/a;LD/b;Lh/d;Lt3/a;Lp2/e;Lp2/M;)V", "LH/d;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "r2", "(LH/d;)V", "Lh/d$e;", "q2", "(Lh/d$e;)V", "", "", "allowlist", "T1", "(Ljava/lang/String;Z)Ljava/lang/String;", "LH/i;", "s2", "()LH/i;", "LH/f;", "x0", "()LH/f;", "", "", "LD/a;", "h1", "()Ljava/util/Map;", "LH/g$c;", "e0", "()LH/g$c;", "", "U1", "()Ljava/util/List;", "V1", "LH/g$b;", "I", "()LH/g$b;", "LU/a;", "W1", "()LU/a;", "c", "Lt1/B;", DateTokenConverter.CONVERTER_KEY, "Ls1/a;", "e", "Lj0/a;", "f", "LD/b;", "g", "Lh/d;", "h", "Lt3/a;", IntegerTokenConverter.CONVERTER_KEY, "Lp2/e;", "j", "Lp2/M;", "LH/h$c;", "k", "Lm6/g;", "a2", "()LH/h$c;", "assistant", "LH/e;", "l", "LH/e;", "httpCertificateAssistant", "", "m", "Ljava/lang/Object;", "stateSync", "Lp2/K;", "n", "Lp2/K;", "singleThreadForPermissions", "value", "o", "LH/i;", "t2", "(LH/i;)V", "httpsFilteringState", "n2", "()Z", "setHttpsFilteringEnabledState", "(Z)V", "httpsFilteringEnabledState", "l2", "setFilterWithEvCertificate", "filterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "o2", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "setMode", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "mode", "Z1", "setAllowlistEnabled", "allowlistEnabled", "c2", "setBlocklistEnabled", "blocklistEnabled", "X1", "setAllowlist", "(Ljava/util/List;)V", "b2", "setBlocklist", "blocklist", "g2", "setDisabledBlocklistRules", "disabledBlocklistRules", "i2", "setExcludedSubdomainsAllowlistRules", "excludedSubdomainsAllowlistRules", "d2", "setDeletedAllowlistDefaultRules", "deletedAllowlistDefaultRules", "f2", "setDisabledAllowlistDefaultRules", "disabledAllowlistDefaultRules", "Y1", "setAllowlistCustomRules", "allowlistCustomRules", "e2", "setDisabledAllowlistCustomRules", "disabledAllowlistCustomRules", "j2", "setExcludedSubdomainsBlocklistRules", "excludedSubdomainsBlocklistRules", "k2", "filterHttpsTrafficDefaultInclusions", "p2", "setOcspCheckEnabled", "ocspCheckEnabled", "h2", "setEnableEch", "enableEch", "m2", "setHttp3FilteringEnabled", "http3FilteringEnabled", "p", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class HttpsFilteringManagerImpl implements HttpsFilteringManager {

    /* JADX INFO: renamed from: q */
    public static final AsyncLoggerDecorator f1678q = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(HttpsFilteringManagerImpl.class)));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpsFilteringSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProcessInfoProvider processInfoProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PermissionsProvider permissionsProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 assistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final HttpCertificateAssistant httpCertificateAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Object stateSync;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForPermissions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public HttpsFilteringState httpsFilteringState;

    /* JADX INFO: renamed from: H.h$a */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<CheckHttpsCaEvent, Unit> {
        public a(Object obj) {
            super(1, obj, HttpsFilteringManagerImpl.class, "onCheckHttpsCaEvent", "onCheckHttpsCaEvent(Lcom/adguard/android/management/https/CheckHttpsCaEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CheckHttpsCaEvent checkHttpsCaEvent) {
            m2029t(checkHttpsCaEvent);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m2029t(CheckHttpsCaEvent p9) {
            Intrinsics.m19859f(p9, "p0");
            ((HttpsFilteringManagerImpl) this.receiver).m2026r2(p9);
        }
    }

    /* JADX INFO: renamed from: H.h$b */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public b(Object obj) {
            super(1, obj, HttpsFilteringManagerImpl.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m2030t(eVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m2030t(AppsProvider.e p9) {
            Intrinsics.m19859f(p9, "p0");
            ((HttpsFilteringManagerImpl) this.receiver).m2000q2(p9);
        }
    }

    /* JADX INFO: renamed from: H.h$c */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0017R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b!\u0010\u0017R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010\u0017R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b%\u0010\u0017R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b'\u0010\u0017R\u0011\u0010*\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b)\u0010\u000bR\u0011\u0010,\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b+\u0010\u000bR\u0011\u0010.\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b-\u0010\u000bR\u0011\u00100\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b/\u0010\u000bR\u0011\u00102\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b1\u0010\u000bR\u0011\u00104\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b3\u0010\u000b¨\u00065"}, m19802d2 = {"LH/h$c;", "", "<init>", "()V", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "kotlin.jvm.PlatformType", "a", "Lcom/adguard/corelibs/proxy/DefaultFilteringSettings;", "defaultSettings", "", "o", "()Z", "defaultFilterWithEvCertificate", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "r", "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "defaultHttpsFilteringMode", "c", "defaultAllowlistEnabled", "e", "defaultBlocklistEnabled", "", "", "()Ljava/util/List;", "defaultAllowlist", DateTokenConverter.CONVERTER_KEY, "defaultBlocklist", IntegerTokenConverter.CONVERTER_KEY, "defaultDisabledBlocklistRules", "m", "defaultExcludedSubdomainsAllowlistRules", "f", "defaultDeletedAllowlistDefaultRules", "h", "defaultDisabledAllowlistDefaultRules", "b", "defaultAllowlistCustomRules", "g", "defaultDisabledAllowlistCustomRules", "n", "defaultExcludedSubdomainsBlocklistRules", "s", "defaultOcspEnabled", "j", "defaultEnableEch", "p", "defaultHttp3FilteringEnabled", "q", "defaultHttpsFilteringEnabledState", "l", "defaultEnforceCertificateTransparency", "k", "defaultEnableTls13", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DefaultFilteringSettings defaultSettings = ProxyUtils.getDefaultFilteringSettings();

        /* JADX INFO: renamed from: a */
        public final List<String> m2031a() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m2032b() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: c */
        public final boolean m2033c() {
            return true;
        }

        /* JADX INFO: renamed from: d */
        public final List<String> m2034d() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: e */
        public final boolean m2035e() {
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final List<String> m2036f() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: g */
        public final List<String> m2037g() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: h */
        public final List<String> m2038h() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: i */
        public final List<String> m2039i() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: j */
        public final boolean m2040j() {
            return this.defaultSettings.isEnableEch();
        }

        /* JADX INFO: renamed from: k */
        public final boolean m2041k() {
            return this.defaultSettings.isEnableTLS13();
        }

        /* JADX INFO: renamed from: l */
        public final boolean m2042l() {
            return this.defaultSettings.isEnforceCertificateTransparency();
        }

        /* JADX INFO: renamed from: m */
        public final List<String> m2043m() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: n */
        public final List<String> m2044n() {
            return Collections5.m22325m();
        }

        /* JADX INFO: renamed from: o */
        public final boolean m2045o() {
            return true;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m2046p() {
            return this.defaultSettings.isHttp3FilteringEnabled();
        }

        /* JADX INFO: renamed from: q */
        public final boolean m2047q() {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public final HttpsFilteringMode m2048r() {
            return HttpsFilteringMode.AllExceptDomainsFromList;
        }

        /* JADX INFO: renamed from: s */
        public final boolean m2049s() {
            return this.defaultSettings.isOcspCheckEnabled();
        }
    }

    /* JADX INFO: renamed from: H.h$e */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1693a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1694b;

        static {
            int[] iArr = new int[HttpsFilteringMode.values().length];
            try {
                iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1693a = iArr;
            int[] iArr2 = new int[SecurityCertificateType.values().length];
            try {
                iArr2[SecurityCertificateType.Personal.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[SecurityCertificateType.Intermediate.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f1694b = iArr2;
        }
    }

    /* JADX INFO: renamed from: H.h$f */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LH/h$c;", "a", "()LH/h$c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<c> {

        /* JADX INFO: renamed from: e */
        public static final f f1695e = new f();

        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c invoke() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: H.h$g */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsProvider.e f1697i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AppsProvider.e eVar) {
            super(0);
            this.f1697i = eVar;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Map<Integer, FilteringPermissionsBundle> mapM700r = HttpsFilteringManagerImpl.this.permissionsProvider.m700r();
            Collection<FilteringPermissionsBundle> collectionValues = mapM700r.values();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                MutableCollections.m22341C(arrayList, ((FilteringPermissionsBundle) it.next()).m22499d());
            }
            boolean zContains = _Collections.m21898X0(arrayList).contains(this.f1697i.getPackageName());
            if (!mapM700r.containsKey(Integer.valueOf(this.f1697i.getUid())) && !zContains) {
                HttpsFilteringManagerImpl.this.bus.mo23020b(Reflection.m19809b(HttpsFilteringManager.a.class), HttpsFilteringManager.a.f1666a);
            } else {
                HttpsFilteringManagerImpl.this.permissionsProvider.m701s();
                HttpsFilteringManagerImpl.this.permissionsProvider.m700r();
                HttpsFilteringManagerImpl.this.bus.mo23020b(Reflection.m19809b(HttpsFilteringManager.a.class), HttpsFilteringManager.a.f1666a);
            }
        }
    }

    /* JADX INFO: renamed from: H.h$h */
    /* JADX INFO: compiled from: HttpsFilteringManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "", "LD/a;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Map<Integer, ? extends FilteringPermissionsBundle>> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<Integer, ? extends FilteringPermissionsBundle> invoke() {
            return HttpsFilteringManagerImpl.this.permissionsProvider.m700r();
        }
    }

    public HttpsFilteringManagerImpl(HttpsFilteringSettingsStorage storage, Configurations configurations, ProcessInfoProvider processInfoProvider, PermissionsProvider permissionsProvider, AppsProvider appsProvider, InterfaceC7168a fsAdapter, Bus bus, Threading threading) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(processInfoProvider, "processInfoProvider");
        Intrinsics.m19859f(permissionsProvider, "permissionsProvider");
        Intrinsics.m19859f(appsProvider, "appsProvider");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.configurations = configurations;
        this.processInfoProvider = processInfoProvider;
        this.permissionsProvider = permissionsProvider;
        this.appsProvider = appsProvider;
        this.fsAdapter = fsAdapter;
        this.bus = bus;
        this.threading = threading;
        this.assistant = LazyJVM.m21605a(f.f1695e);
        this.httpCertificateAssistant = new HttpCertificateAssistant(storage, configurations);
        this.stateSync = new Object();
        this.singleThreadForPermissions = threading.mo22973b("https-filtering-manager-permissions");
        bus.mo23021c(Reflection.m19809b(CheckHttpsCaEvent.class), false, false, true, new a(this));
        bus.mo23021c(Reflection.m19809b(AppsProvider.e.class), false, false, true, new b(this));
        f1678q.info("HTTPS filtering manager is initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q2 */
    public final void m2000q2(AppsProvider.e event) {
        this.singleThreadForPermissions.mo22949a(new g(event));
    }

    @Override // p063H.HttpsFilteringManager
    /* JADX INFO: renamed from: I */
    public HttpsFilteringManager.ParamsForNetworkEnvironment mo1984I() {
        return new HttpsFilteringManager.ParamsForNetworkEnvironment(m2027s2());
    }

    /* JADX INFO: renamed from: T1 */
    public final String m2002T1(String str, boolean z9) {
        if (!z9) {
            if (!m2019j2().contains(str)) {
                return str;
            }
            return "\"" + str + "\"";
        }
        if (!m2018i2().contains(str)) {
            return str;
        }
        if (Strings2.m7164P(str, "$app=", false, 2, null)) {
            return "\"" + StringsJVM.m7130G(str, "$app", "\"$app", false, 4, null);
        }
        return "\"" + str + "\"";
    }

    /* JADX INFO: renamed from: U1 */
    public List<String> m2003U1() {
        List listM21878D0 = _Collections.m21878D0(_Collections.m21878D0(_Collections.m21878D0(_Collections.m21882H0(m2006X1(), m2007Y1()), _Collections.m21910d1(m2013e2())), _Collections.m21910d1(m2014f2())), _Collections.m21910d1(m2012d2()));
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21878D0, 10));
        Iterator it = listM21878D0.iterator();
        while (it.hasNext()) {
            arrayList.add(m2002T1((String) it.next(), true));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: V1 */
    public List<String> m2004V1() {
        List listM21878D0 = _Collections.m21878D0(m2010b2(), _Collections.m21910d1(m2015g2()));
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21878D0, 10));
        Iterator it = listM21878D0.iterator();
        while (it.hasNext()) {
            arrayList.add(m2002T1((String) it.next(), false));
        }
        return arrayList;
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public HttpsFilteringSettingsImpExData mo44P1() {
        Boolean boolMo24285n = this.storage.mo24285n();
        Boolean boolValueOf = Boolean.valueOf(m2021l2());
        HttpsFilteringMode httpsFilteringModeM2024o2 = m2024o2();
        Boolean boolValueOf2 = Boolean.valueOf(m2008Z1());
        Boolean boolValueOf3 = Boolean.valueOf(m2011c2());
        List<String> listM2006X1 = m2006X1();
        List<String> listM2010b2 = m2010b2();
        List<String> listM2012d2 = m2012d2();
        List<String> listM2014f2 = m2014f2();
        List<String> listM2007Y1 = m2007Y1();
        List<String> listM2013e2 = m2013e2();
        List<String> listM2015g2 = m2015g2();
        List<String> listM2018i2 = m2018i2();
        List<String> listM2019j2 = m2019j2();
        Boolean boolValueOf4 = Boolean.valueOf(m2017h2());
        Boolean boolValueOf5 = Boolean.valueOf(m2022m2());
        Boolean boolValueOf6 = Boolean.valueOf(m2025p2());
        Collection<FilteringPermissionsBundle> collectionValues = m2016h1().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            FilteringPermissionsBundle filteringPermissionsBundle = (FilteringPermissionsBundle) it.next();
            List<String> listM22499d = filteringPermissionsBundle.m22499d();
            Iterator it2 = it;
            List<String> list = listM2018i2;
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM22499d, 10));
            for (Iterator it3 = listM22499d.iterator(); it3.hasNext(); it3 = it3) {
                arrayList2.add(Tuples3.m21624a((String) it3.next(), filteringPermissionsBundle.getFilterHttpsTraffic()));
            }
            MutableCollections.m22341C(arrayList, arrayList2);
            it = it2;
            listM2018i2 = list;
        }
        return new HttpsFilteringSettingsImpExData(boolMo24285n, boolValueOf, httpsFilteringModeM2024o2, boolValueOf2, boolValueOf3, listM2006X1, listM2010b2, listM2012d2, listM2014f2, listM2007Y1, listM2013e2, listM2015g2, listM2018i2, listM2019j2, boolValueOf4, boolValueOf5, boolValueOf6, Maps2.m21997s(arrayList));
    }

    /* JADX INFO: renamed from: X1 */
    public List<String> m2006X1() {
        List<String> listMo24287p = this.storage.mo24287p();
        if (listMo24287p != null) {
            return listMo24287p;
        }
        List<String> listM24705e = AssetsProvider.f20767a.m24705e("/preset/https/ssl_allow_list.txt", true);
        return listM24705e == null ? m2009a2().m2031a() : listM24705e;
    }

    /* JADX INFO: renamed from: Y1 */
    public List<String> m2007Y1() {
        List<String> listMo24273b = this.storage.mo24273b();
        return listMo24273b == null ? m2009a2().m2032b() : listMo24273b;
    }

    /* JADX INFO: renamed from: Z1 */
    public boolean m2008Z1() {
        Boolean boolMo24282k = this.storage.mo24282k();
        return boolMo24282k != null ? boolMo24282k.booleanValue() : m2009a2().m2033c();
    }

    /* JADX INFO: renamed from: a2 */
    public final c m2009a2() {
        return (c) this.assistant.getValue();
    }

    /* JADX INFO: renamed from: b2 */
    public List<String> m2010b2() {
        List<String> listMo24289r = this.storage.mo24289r();
        if (listMo24289r != null) {
            return listMo24289r;
        }
        List<String> listM24705e = AssetsProvider.f20767a.m24705e("/preset/https/ssl_block_list.txt", true);
        return listM24705e == null ? m2009a2().m2034d() : listM24705e;
    }

    /* JADX INFO: renamed from: c2 */
    public boolean m2011c2() {
        Boolean boolMo24283l = this.storage.mo24283l();
        return boolMo24283l != null ? boolMo24283l.booleanValue() : m2009a2().m2035e();
    }

    /* JADX INFO: renamed from: d2 */
    public List<String> m2012d2() {
        List<String> listMo24290s = this.storage.mo24290s();
        return listMo24290s == null ? m2009a2().m2036f() : listMo24290s;
    }

    @Override // p063H.HttpsFilteringManager
    /* JADX INFO: renamed from: e0 */
    public HttpsFilteringManager.ParamsForProtection mo1985e0() {
        List<String> listM2003U1;
        HttpsFilteringState httpsFilteringStateM2027s2 = m2027s2();
        int i9 = e.f1693a[m2024o2().ordinal()];
        if (i9 == 1) {
            listM2003U1 = m2003U1();
        } else {
            if (i9 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            listM2003U1 = m2004V1();
        }
        HttpsFilteringManager.ParamsForProtection paramsForProtection = new HttpsFilteringManager.ParamsForProtection(m2024o2(), httpsFilteringStateM2027s2, listM2003U1, m2021l2(), m2017h2(), m2025p2(), m2009a2().m2041k(), m2009a2().m2042l(), m2022m2());
        HttpsFilteringState httpsFilteringState = paramsForProtection.getHttpsFilteringState();
        if (httpsFilteringState.m2053c() && httpsFilteringState.getHttpsFilteringEnabled()) {
            return paramsForProtection;
        }
        return null;
    }

    /* JADX INFO: renamed from: e2 */
    public List<String> m2013e2() {
        List<String> listMo24278g = this.storage.mo24278g();
        return listMo24278g == null ? m2009a2().m2037g() : listMo24278g;
    }

    /* JADX INFO: renamed from: f2 */
    public List<String> m2014f2() {
        List<String> listMo24279h = this.storage.mo24279h();
        return listMo24279h == null ? m2009a2().m2038h() : listMo24279h;
    }

    /* JADX INFO: renamed from: g2 */
    public List<String> m2015g2() {
        List<String> listMo24286o = this.storage.mo24286o();
        return listMo24286o == null ? m2009a2().m2039i() : listMo24286o;
    }

    /* JADX INFO: renamed from: h1 */
    public Map<Integer, FilteringPermissionsBundle> m2016h1() {
        return (Map) WorkExecutor2.m23010a(this.singleThreadForPermissions, new h()).m23065c();
    }

    /* JADX INFO: renamed from: h2 */
    public boolean m2017h2() {
        Boolean boolMo24284m = this.storage.mo24284m();
        return boolMo24284m != null ? boolMo24284m.booleanValue() : m2009a2().m2040j();
    }

    /* JADX INFO: renamed from: i2 */
    public List<String> m2018i2() {
        List<String> listMo24276e = this.storage.mo24276e();
        return listMo24276e == null ? m2009a2().m2043m() : listMo24276e;
    }

    /* JADX INFO: renamed from: j2 */
    public List<String> m2019j2() {
        List<String> listMo24291t = this.storage.mo24291t();
        return listMo24291t == null ? m2009a2().m2044n() : listMo24291t;
    }

    /* JADX INFO: renamed from: k2 */
    public List<String> m2020k2() {
        return this.permissionsProvider.m694l();
    }

    /* JADX INFO: renamed from: l2 */
    public boolean m2021l2() {
        Boolean boolMo24274c = this.storage.mo24274c();
        return boolMo24274c != null ? boolMo24274c.booleanValue() : m2009a2().m2045o();
    }

    /* JADX INFO: renamed from: m2 */
    public boolean m2022m2() {
        Boolean boolMo24288q = this.storage.mo24288q();
        return boolMo24288q != null ? boolMo24288q.booleanValue() : m2009a2().m2046p();
    }

    /* JADX INFO: renamed from: n2 */
    public final boolean m2023n2() {
        Boolean boolMo24285n = this.storage.mo24285n();
        return boolMo24285n != null ? boolMo24285n.booleanValue() : m2009a2().m2047q();
    }

    /* JADX INFO: renamed from: o2 */
    public HttpsFilteringMode m2024o2() {
        HttpsFilteringMode httpsFilteringModeMo24281j = this.storage.mo24281j();
        return httpsFilteringModeMo24281j == null ? m2009a2().m2048r() : httpsFilteringModeMo24281j;
    }

    /* JADX INFO: renamed from: p2 */
    public boolean m2025p2() {
        Boolean boolMo24292u = this.storage.mo24292u();
        return boolMo24292u != null ? boolMo24292u.booleanValue() : m2009a2().m2049s();
    }

    /* JADX INFO: renamed from: r2 */
    public final void m2026r2(CheckHttpsCaEvent event) {
        f1678q.debug("HTTPS CA state may changed, let's reset the cache");
        this.httpCertificateAssistant.m1967o();
        m2028t2(new HttpsFilteringState(m2023n2(), this.httpCertificateAssistant.m1961i()));
    }

    /* JADX INFO: renamed from: s2 */
    public HttpsFilteringState m2027s2() {
        HttpsFilteringState httpsFilteringState = new HttpsFilteringState(m2023n2(), this.httpCertificateAssistant.m1961i());
        m2028t2(httpsFilteringState);
        return httpsFilteringState;
    }

    /* JADX INFO: renamed from: t2 */
    public final void m2028t2(HttpsFilteringState httpsFilteringState) {
        synchronized (this.stateSync) {
            try {
                if (!Intrinsics.m19854a(this.httpsFilteringState, httpsFilteringState)) {
                    f1678q.info("HTTPS Filtering state changed, old: " + this.httpsFilteringState + ", new: " + httpsFilteringState);
                    this.httpsFilteringState = httpsFilteringState;
                    this.bus.mo23020b(Reflection.m19809b(HttpsFilteringStateChangedEvent.class), HttpsFilteringStateChangedEvent.f1702a);
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p063H.HttpsFilteringManager
    /* JADX INFO: renamed from: x0 */
    public HttpsFilteringChecker mo1986x0() {
        return new HttpsFilteringChecker(m2027s2(), m2016h1(), m2020k2(), this.processInfoProvider);
    }
}
