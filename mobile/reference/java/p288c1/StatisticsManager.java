package p288c1;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.statistics.generated.CompanyCategory;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p002A1.StatisticsStorage;
import p012B1.PersistentStatisticsData;
import p022C1.StatisticsTableInfo;
import p032D1.Links;
import p054F3.ConnectivityManager;
import p056F5.Localization;
import p116L5.TimeRangeUnit;
import p116L5.TimeRangeUnit2;
import p116L5.TimeRangeUnit3;
import p116L5.TimeRangeUnit4;
import p116L5.TimeRangeUnit5;
import p116L5.TimeRangeUnit6;
import p116L5.TruncateUnit5;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p306d1.AggregatedAppStatisticsAssistant;
import p306d1.AggregatedCompaniesStatisticsAssistant;
import p306d1.ApplicationStatisticsAssistant;
import p306d1.CompanyDomainsStatisticsAssistant;
import p306d1.CompanyStatisticsAssistant;
import p306d1.DomainStatisticsAssistant;
import p306d1.IndexAssistant;
import p306d1.PersistentStatisticsMergeAssistant;
import p306d1.SimplifiedConnectionsStatisticsAssistant;
import p306d1.SubdomainStatisticsAssistant;
import p306d1.SubdomainsByDomainStatisticsAssistant;
import p323e7.Tuples;
import p323e7.Tuples2;
import p323e7.Tuples3;
import p323e7.Unit;
import p328f1.ReduceAssistant;
import p328f1.ReduceType;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7.Sets2;
import p334f7._Collections;
import p339g1.CurrentProtectionSessionStrategy;
import p339g1.ReduceStrategy;
import p350h1.SimplifiedConnectionStatistics;
import p350h1.SimplifiedConnectionsStatisticsBundle;
import p350h1.SimplifiedConnectionsStatisticsReducer;
import p353h4.DatabaseAdapter;
import p353h4.Row2;
import p353h4.RowIterator;
import p407m3.Bus;
import p407m3.Future;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p458r.BrowsersManager;
import p466r7.AutoCloseableJVM;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p532x7.Random3;
import p546z1.CompaniesDataProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: c1.n, reason: use source file name */
/* JADX INFO: compiled from: StatisticsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 t2\u00020\u0001:\u0001xBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00180!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010'\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010\u001aJ\u000f\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010\u001aJ/\u0010/\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J9\u00103\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001f2\u0006\u0010.\u001a\u00020,2\u0006\u00102\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b6\u00107JW\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0=*\u0002082\b\u00101\u001a\u0004\u0018\u00010\u001f2\u0006\u00102\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u001cH\u0002¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00060\u001cj\u0002`@2\u0006\u0010+\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f¢\u0006\u0004\bA\u0010BJ\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bG\u0010HJ'\u0010J\u001a\b\u0012\u0004\u0012\u00020I0E2\u0006\u0010D\u001a\u00020C2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\bJ\u0010KJ\u001b\u0010M\u001a\b\u0012\u0004\u0012\u00020L0E2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bM\u0010HJ\u001d\u0010P\u001a\u00020O2\u0006\u0010N\u001a\u00020C2\u0006\u0010+\u001a\u00020\u001f¢\u0006\u0004\bP\u0010QJ)\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020S0R2\u0006\u0010N\u001a\u00020C2\u0006\u00105\u001a\u00020\u001f¢\u0006\u0004\bT\u0010UJ)\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020S0R2\u0006\u0010N\u001a\u00020C2\u0006\u0010V\u001a\u00020\u001f¢\u0006\u0004\bW\u0010UJ\u001d\u0010Z\u001a\u00020Y2\u0006\u0010D\u001a\u00020C2\u0006\u0010X\u001a\u00020\u001f¢\u0006\u0004\bZ\u0010[J\u001d\u0010]\u001a\u00020\\2\u0006\u0010D\u001a\u00020C2\u0006\u00105\u001a\u00020\u001f¢\u0006\u0004\b]\u0010^J'\u0010a\u001a\u00020`2\u0006\u0010D\u001a\u00020C2\u0006\u0010V\u001a\u00020\u001f2\b\u0010_\u001a\u0004\u0018\u00010)¢\u0006\u0004\ba\u0010bJU\u0010c\u001a\u00060\u001cj\u0002`@2\u0006\u0010+\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u00102\u001a\u00020\u001c2\b\b\u0002\u00109\u001a\u00020\u001c2\b\b\u0002\u0010:\u001a\u00020\u001c2\b\b\u0002\u0010;\u001a\u00020\u001c2\b\b\u0002\u0010<\u001a\u00020\u001c¢\u0006\u0004\bc\u0010dJ)\u0010f\u001a\u00020\u00182\n\u0010e\u001a\u00060\u001cj\u0002`@2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u001c¢\u0006\u0004\bf\u0010gJU\u0010h\u001a\u00020\u00182\n\u0010e\u001a\u00060\u001cj\u0002`@2\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u00102\u001a\u00020\u001c2\b\b\u0002\u00109\u001a\u00020\u001c2\b\b\u0002\u0010:\u001a\u00020\u001c2\b\b\u0002\u0010;\u001a\u00020\u001c2\b\b\u0002\u0010<\u001a\u00020\u001c¢\u0006\u0004\bh\u0010iJ\u0013\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00180j¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\u0018¢\u0006\u0004\bm\u0010\u001aJ\u0015\u0010n\u001a\u00020\u00182\u0006\u0010e\u001a\u00020\u001c¢\u0006\u0004\bn\u0010oJ\u001b\u0010r\u001a\u00020\u00182\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u001c0p¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020\u0018¢\u0006\u0004\bt\u0010\u001aJ\r\u0010u\u001a\u00020\u0018¢\u0006\u0004\bu\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R=\u0010\u008c\u0001\u001a(\u0012\b\u0012\u00060\u001cj\u0002`@\u0012\u0004\u0012\u0002080\u0088\u0001j\u0013\u0012\b\u0012\u00060\u001cj\u0002`@\u0012\u0004\u0012\u000208`\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R1\u0010\u0091\u0001\u001a\u001c\u0012\b\u0012\u00060\u001cj\u0002`@0\u008d\u0001j\r\u0012\b\u0012\u00060\u001cj\u0002`@`\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R5\u0010\u009a\u0001\u001a \u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001c0\u0088\u0001j\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001c`\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u008b\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0018\u0010¦\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010ª\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010®\u0001\u001a\u00030«\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0018\u0010²\u0001\u001a\u00030¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0018\u0010¶\u0001\u001a\u00030³\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u0018\u0010º\u0001\u001a\u00030·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010¾\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0018\u0010Â\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010Ê\u0001\u001a\u00030Ç\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R9\u0010Î\u0001\u001a$\u0012\u0005\u0012\u00030Ë\u0001\u0012\u0005\u0012\u00030Ì\u00010\u0088\u0001j\u0011\u0012\u0005\u0012\u00030Ë\u0001\u0012\u0005\u0012\u00030Ì\u0001`\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010\u008b\u0001R\u0017\u0010Ñ\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010Ð\u0001R*\u0010Ó\u0001\u001a\u0016\u0012\u0005\u0012\u00030Ò\u00010\u008d\u0001j\n\u0012\u0005\u0012\u00030Ò\u0001`\u008e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010\u0090\u0001R!\u0010×\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030Ô\u00010R8F¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ö\u0001¨\u0006Ø\u0001"}, m34209d2 = {"Lc1/n;", "", "LF3/e;", "connectivityManager", "Lr/a;", "browsersManager", "LA1/e;", "storage", "Lc1/l;", "statisticsDataResolver", "LD1/h;", "links", "Lh4/a;", "dbAdapter", "Lz1/d;", "companiesDataProvider", "LF5/f;", "localization", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LF3/e;Lr/a;LA1/e;Lc1/l;LD1/h;Lh4/a;Lz1/d;LF5/f;Lm3/e;Lm3/N;)V", "Le7/E;", "c0", "()V", "J", "", "H", "()Ljava/lang/Long;", "", "query", "Lkotlin/Function1;", "Lh4/e;", "process", "Q", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "C", "P", "N", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "packageName", "", "isAppBrowser", "tracker", "A", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;ZZ)J", "serverAddress", "blockedAdsOrTrackers", "z", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;Ljava/lang/String;ZJ)J", "domain", "K", "(Ljava/lang/String;)Z", "Lc1/k;", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "Le7/s;", "d0", "(Lc1/k;Ljava/lang/String;JJJJJ)Le7/s;", "Lcom/adguard/android/management/statistics/StatisticsId;", "Z", "(Ljava/lang/String;Ljava/lang/String;)J", "LL5/l;", TypedValues.Cycle.S_WAVE_PERIOD, "", "Lh1/a;", "I", "(LL5/l;)Ljava/util/List;", "Lc1/b;", "E", "(LL5/l;Ljava/lang/String;)Ljava/util/List;", "Lc1/a;", "D", "timeRangeUnit", "Lc1/d;", "T", "(LL5/l;Ljava/lang/String;)Lc1/d;", "", "Lc1/g;", "Y", "(LL5/l;Ljava/lang/String;)Ljava/util/Map;", "company", "W", "subdomain", "Lc1/q;", "X", "(LL5/l;Ljava/lang/String;)Lc1/q;", "Lc1/h;", "V", "(LL5/l;Ljava/lang/String;)Lc1/h;", "networkTypeForDataUsage", "Lc1/f;", "U", "(LL5/l;Ljava/lang/String;Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lc1/f;", "a0", "(Ljava/lang/String;Ljava/lang/String;JJJJJ)J", "id", "e0", "(JJJ)V", "f0", "(JLjava/lang/String;JJJJJ)V", "Lm3/s;", "R", "()Lm3/s;", "S", "L", "(J)V", "", "ids", "M", "(Ljava/util/Collection;)V", "B", "O", "a", "LF3/e;", "b", "Lr/a;", "c", "LA1/e;", DateTokenConverter.CONVERTER_KEY, "Lh4/a;", "e", "Lz1/d;", "Lm3/L;", "f", "Lm3/L;", "singleThread", "Ljava/util/concurrent/atomic/AtomicLong;", "g", "Ljava/util/concurrent/atomic/AtomicLong;", "tempStatisticsIdFactory", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "tempStatistics", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/HashSet;", "statisticsIdsToRemove", "j", "Ljava/lang/Object;", "mergeTemporaryStatisticsAndFlushToken", "Lm3/H;", "k", "Lm3/H;", "mergeTemporaryStatisticsAndFlushTask", "l", "serverAddressSyntheticIdsWithLastTimeToCountSavedBytes", "LW2/c;", "m", "LW2/c;", "appsAndCompaniesStatisticsAssistant", "Ld1/g;", "n", "Ld1/g;", "indexAssistant", "Ld1/c;", "o", "Ld1/c;", "applicationStatisticsAssistant", "Ld1/k;", "p", "Ld1/k;", "subdomainsByDomainStatisticsAssistant", "Ld1/d;", "q", "Ld1/d;", "companyDomainsStatisticsAssistant", "Ld1/j;", "r", "Ld1/j;", "subdomainStatisticsAssistant", "Ld1/f;", "s", "Ld1/f;", "domainStatisticsAssistant", "Ld1/e;", "t", "Ld1/e;", "companyStatisticsAssistant", "Ld1/i;", "u", "Ld1/i;", "simplifiedConnectionsStatisticsAssistant", "Ld1/b;", "v", "Ld1/b;", "aggregatedCompaniesStatisticsAssistant", "Ld1/a;", "w", "Ld1/a;", "aggregatedAppStatisticsAssistant", "Ld1/h;", "x", "Ld1/h;", "persistentStatisticsMergeAssistant", "Lf1/b;", "Lg1/b;", "y", "reduceStrategies", "Lf1/a;", "Lf1/a;", "reduceAssistant", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "trackersCompanyCategories", "Lt1/c;", "G", "()Ljava/util/Map;", "domainsWithCompanies", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StatisticsManager {

    /* JADX INFO: renamed from: C */
    public static final Logger2 f14618C = LoggerFactory.f756a.m1215b(Reflection.m34216b(StatisticsManager.class));

    /* JADX INFO: renamed from: D */
    public static final long f14619D = 60000;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final HashSet<CompanyCategory> trackersCompanyCategories;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConnectivityManager connectivityManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StatisticsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DatabaseAdapter dbAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CompaniesDataProvider companiesDataProvider;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AtomicLong tempStatisticsIdFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<Long, StatisticsData> tempStatistics;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashSet<Long> statisticsIdsToRemove;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Object mergeTemporaryStatisticsAndFlushToken;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ScheduledWork mergeTemporaryStatisticsAndFlushTask;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final HashMap<String, Long> serverAddressSyntheticIdsWithLastTimeToCountSavedBytes;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final IndexAssistant indexAssistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ApplicationStatisticsAssistant applicationStatisticsAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final SubdomainsByDomainStatisticsAssistant subdomainsByDomainStatisticsAssistant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final CompanyDomainsStatisticsAssistant companyDomainsStatisticsAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final SubdomainStatisticsAssistant subdomainStatisticsAssistant;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final DomainStatisticsAssistant domainStatisticsAssistant;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final CompanyStatisticsAssistant companyStatisticsAssistant;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SimplifiedConnectionsStatisticsAssistant simplifiedConnectionsStatisticsAssistant;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final AggregatedCompaniesStatisticsAssistant aggregatedCompaniesStatisticsAssistant;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final AggregatedAppStatisticsAssistant aggregatedAppStatisticsAssistant;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final PersistentStatisticsMergeAssistant persistentStatisticsMergeAssistant;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final HashMap<ReduceType, ReduceStrategy> reduceStrategies;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final ReduceAssistant reduceAssistant;

    /* JADX INFO: renamed from: c1.n$A */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class A extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public A(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16152b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16152b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$B */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class B extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public B(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16153b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16153b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$C */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public C(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16154b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16154b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11878a extends Lambda implements InterfaceC10177a<Unit> {
        public C11878a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Exception {
            StatisticsManager.this.indexAssistant.m26363a();
            StatisticsManager.this.m16129J();
        }
    }

    /* JADX INFO: renamed from: c1.n$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11880c extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public C11880c(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16155b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16155b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$d */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public d(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16156b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16156b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$e */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public e(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16157b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16157b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$f */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.storage.mo85L1();
            StatisticsManager.this.tempStatistics.clear();
            StatisticsManager.this.reduceAssistant.m27794d();
        }
    }

    /* JADX INFO: renamed from: c1.n$g */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public g(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16158b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16158b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$h */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public h(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16159b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16159b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$i */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f14650i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Object obj) {
            super(0);
            this.f14650i = obj;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.f14618C.debug("Request 'debounce temporary statistics merge once' start processing");
            if (StatisticsManager.this.mergeTemporaryStatisticsAndFlushToken != this.f14650i) {
                StatisticsManager.f14618C.info("The debounced task 'flush all finished temporary statistics' is processed recently, do nothing");
                return;
            }
            StatisticsManager.this.m16135P();
            StatisticsManager.this.mergeTemporaryStatisticsAndFlushToken = null;
            StatisticsManager.this.mergeTemporaryStatisticsAndFlushTask = null;
            StatisticsManager.f14618C.debug("Request 'debounce temporary statistics merge once' processed");
        }
    }

    /* JADX INFO: renamed from: c1.n$j */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public j(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m16160b(String p10, Function1<? super Row2, Unit> p11) throws Exception {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            ((StatisticsManager) this.receiver).m16136Q(p10, p11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m16160b(str, function1);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c1.n$k */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Lc1/a;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<List<? extends AggregatedAppStatistics>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14652i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(TimeRangeUnit6 timeRangeUnit6) {
            super(0);
            this.f14652i = timeRangeUnit6;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AggregatedAppStatistics> invoke() {
            return StatisticsManager.this.aggregatedAppStatisticsAssistant.m26337d(this.f14652i);
        }
    }

    /* JADX INFO: renamed from: c1.n$l */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Lc1/b;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<List<? extends AggregatedCompanyStatistics>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14654i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14655j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(TimeRangeUnit6 timeRangeUnit6, String str) {
            super(0);
            this.f14654i = timeRangeUnit6;
            this.f14655j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AggregatedCompanyStatistics> invoke() {
            return StatisticsManager.this.aggregatedCompaniesStatisticsAssistant.m26343e(this.f14654i, this.f14655j);
        }
    }

    /* JADX INFO: renamed from: c1.n$m */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final m f14656e = new m();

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
        }
    }

    /* JADX INFO: renamed from: c1.n$n */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f14658i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j10) {
            super(0);
            this.f14658i = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.statisticsIdsToRemove.add(Long.valueOf(this.f14658i));
        }
    }

    /* JADX INFO: renamed from: c1.n$o */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Collection<Long> f14660i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Collection<Long> collection) {
            super(0);
            this.f14660i = collection;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.statisticsIdsToRemove.addAll(this.f14660i);
        }
    }

    /* JADX INFO: renamed from: c1.n$p */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {
        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Exception {
            StatisticsManager.this.m16133N();
        }
    }

    /* JADX INFO: renamed from: c1.n$q */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {
        public q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.m16147c0();
        }
    }

    /* JADX INFO: renamed from: c1.n$r */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {
        public r() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.m16147c0();
        }
    }

    /* JADX INFO: renamed from: c1.n$s */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/d;", "a", "()Lc1/d;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<ApplicationStatistics> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14665i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14666j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(TimeRangeUnit6 timeRangeUnit6, String str) {
            super(0);
            this.f14665i = timeRangeUnit6;
            this.f14666j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ApplicationStatistics invoke() {
            return StatisticsManager.this.applicationStatisticsAssistant.m26349d(this.f14665i, this.f14666j);
        }
    }

    /* JADX INFO: renamed from: c1.n$t */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/f;", "a", "()Lc1/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<CompanyStatistics> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14668i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14669j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NetworkType f14670k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(TimeRangeUnit6 timeRangeUnit6, String str, NetworkType networkType) {
            super(0);
            this.f14668i = timeRangeUnit6;
            this.f14669j = str;
            this.f14670k = networkType;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompanyStatistics invoke() {
            return StatisticsManager.this.companyStatisticsAssistant.m26357d(this.f14668i, this.f14669j, this.f14670k);
        }
    }

    /* JADX INFO: renamed from: c1.n$u */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/h;", "a", "()Lc1/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<DomainStatistics> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14672i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14673j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(TimeRangeUnit6 timeRangeUnit6, String str) {
            super(0);
            this.f14672i = timeRangeUnit6;
            this.f14673j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DomainStatistics invoke() {
            return StatisticsManager.this.domainStatisticsAssistant.m26361c(this.f14672i, this.f14673j);
        }
    }

    /* JADX INFO: renamed from: c1.n$v */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "Lc1/g;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Map<String, ? extends DomainRequestsStatisticsData>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14675i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14676j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(TimeRangeUnit6 timeRangeUnit6, String str) {
            super(0);
            this.f14675i = timeRangeUnit6;
            this.f14676j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<String, ? extends DomainRequestsStatisticsData> invoke() {
            return StatisticsManager.this.companyDomainsStatisticsAssistant.m26352b(this.f14675i, this.f14676j);
        }
    }

    /* JADX INFO: renamed from: c1.n$w */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lc1/q;", "a", "()Lc1/q;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<SubdomainStatistics> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14678i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14679j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(TimeRangeUnit6 timeRangeUnit6, String str) {
            super(0);
            this.f14678i = timeRangeUnit6;
            this.f14679j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SubdomainStatistics invoke() {
            return StatisticsManager.this.subdomainStatisticsAssistant.m26373c(this.f14678i, this.f14679j);
        }
    }

    /* JADX INFO: renamed from: c1.n$x */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "", "Lc1/g;", "invoke", "()Ljava/util/Map;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Map<String, ? extends DomainRequestsStatisticsData>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TimeRangeUnit6 f14681i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14682j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(TimeRangeUnit6 timeRangeUnit6, String str) {
            super(0);
            this.f14681i = timeRangeUnit6;
            this.f14682j = str;
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<String, ? extends DomainRequestsStatisticsData> invoke() {
            return StatisticsManager.this.subdomainsByDomainStatisticsAssistant.m26377c(this.f14681i, this.f14682j);
        }
    }

    /* JADX INFO: renamed from: c1.n$y */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f14684i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14685j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NetworkType f14686k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f14687l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(long j10, String str, NetworkType networkType, String str2) {
            super(0);
            this.f14684i = j10;
            this.f14685j = str;
            this.f14686k = networkType;
            this.f14687l = str2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Tuples tuplesM27680a = Tuples3.m27680a(Long.valueOf(this.f14684i), new StatisticsData(this.f14685j, this.f14686k, System.currentTimeMillis(), this.f14687l));
            long jLongValue = ((Number) tuplesM27680a.m27664a()).longValue();
            StatisticsData statisticsData = (StatisticsData) tuplesM27680a.m27665b();
            StatisticsManager.this.tempStatistics.put(Long.valueOf(jLongValue), statisticsData);
            StatisticsManager.this.reduceAssistant.m27796f(statisticsData.m16069a());
            StatisticsManager.this.m16123C();
        }
    }

    /* JADX INFO: renamed from: c1.n$z */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f14689i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f14690j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NetworkType f14691k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f14692l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ StatisticsManager f14693m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ long f14694n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ long f14695o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ long f14696p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ long f14697q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ long f14698r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(long j10, String str, NetworkType networkType, String str2, StatisticsManager statisticsManager, long j11, long j12, long j13, long j14, long j15) {
            super(0);
            this.f14689i = j10;
            this.f14690j = str;
            this.f14691k = networkType;
            this.f14692l = str2;
            this.f14693m = statisticsManager;
            this.f14694n = j11;
            this.f14695o = j12;
            this.f14696p = j13;
            this.f14697q = j14;
            this.f14698r = j15;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Long lValueOf = Long.valueOf(this.f14689i);
            StatisticsData statisticsData = new StatisticsData(this.f14690j, this.f14691k, System.currentTimeMillis(), this.f14692l);
            this.f14693m.m16148d0(statisticsData, this.f14692l, this.f14694n, this.f14695o, this.f14696p, this.f14697q, this.f14698r);
            Tuples tuplesM27680a = Tuples3.m27680a(lValueOf, statisticsData);
            long jLongValue = ((Number) tuplesM27680a.m27664a()).longValue();
            StatisticsData statisticsData2 = (StatisticsData) tuplesM27680a.m27665b();
            StatisticsManager.this.tempStatistics.put(Long.valueOf(jLongValue), statisticsData2);
            StatisticsManager.this.reduceAssistant.m27796f(statisticsData2.m16069a());
            StatisticsManager.this.m16123C();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StatisticsManager(ConnectivityManager connectivityManager, BrowsersManager browsersManager, StatisticsStorage storage, StatisticsDataResolver statisticsDataResolver, Links links, DatabaseAdapter dbAdapter, CompaniesDataProvider companiesDataProvider, Localization localization, Bus bus, Threading threading) {
        Intrinsics3.m34267g(connectivityManager, "connectivityManager");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(dbAdapter, "dbAdapter");
        Intrinsics3.m34267g(companiesDataProvider, "companiesDataProvider");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.connectivityManager = connectivityManager;
        this.browsersManager = browsersManager;
        this.storage = storage;
        this.dbAdapter = dbAdapter;
        this.companiesDataProvider = companiesDataProvider;
        SerialWorkExecutor serialWorkExecutorMo34954b = threading.mo34954b("statistics");
        this.singleThread = serialWorkExecutorMo34954b;
        this.tempStatisticsIdFactory = new AtomicLong(0L);
        this.tempStatistics = new HashMap<>();
        this.statisticsIdsToRemove = new HashSet<>();
        this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes = new HashMap<>();
        AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), m16126G());
        this.appsAndCompaniesStatisticsAssistant = appsAndCompaniesStatisticsAssistant;
        this.indexAssistant = new IndexAssistant(dbAdapter);
        this.applicationStatisticsAssistant = new ApplicationStatisticsAssistant(appsAndCompaniesStatisticsAssistant, new e(this));
        this.subdomainsByDomainStatisticsAssistant = new SubdomainsByDomainStatisticsAssistant(new C(this));
        this.companyDomainsStatisticsAssistant = new CompanyDomainsStatisticsAssistant(new g(this));
        this.subdomainStatisticsAssistant = new SubdomainStatisticsAssistant(new B(this));
        this.domainStatisticsAssistant = new DomainStatisticsAssistant(new j(this));
        this.companyStatisticsAssistant = new CompanyStatisticsAssistant(statisticsDataResolver, new h(this));
        this.simplifiedConnectionsStatisticsAssistant = new SimplifiedConnectionsStatisticsAssistant(localization, statisticsDataResolver, new A(this));
        this.aggregatedCompaniesStatisticsAssistant = new AggregatedCompaniesStatisticsAssistant(appsAndCompaniesStatisticsAssistant, new d(this));
        this.aggregatedAppStatisticsAssistant = new AggregatedAppStatisticsAssistant(statisticsDataResolver, new C11880c(this));
        this.persistentStatisticsMergeAssistant = new PersistentStatisticsMergeAssistant(dbAdapter);
        HashMap<ReduceType, ReduceStrategy> mapM28280j = Maps2.m28280j(Tuples3.m27680a(ReduceType.CurrentProtectionSession, new CurrentProtectionSessionStrategy(bus, threading)), Tuples3.m27680a(ReduceType.SimplifiedConnectionsStatistics, new SimplifiedConnectionsStatisticsReducer(new SimplifiedConnectionsStatisticsBundle(), null, 2, 0 == true ? 1 : 0)));
        this.reduceStrategies = mapM28280j;
        this.reduceAssistant = new ReduceAssistant(mapM28280j, bus, threading);
        this.trackersCompanyCategories = Sets2.m28322e(CompanyCategory.SITE_ANALYTICS, CompanyCategory.MOBILE_ANALYTICS, CompanyCategory.TELEMETRY);
        serialWorkExecutorMo34954b.mo34931d(new C11878a());
        f14618C.info("Statistics manager is initialized");
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ List m16093F(StatisticsManager statisticsManager, TimeRangeUnit6 timeRangeUnit6, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return statisticsManager.m16125E(timeRangeUnit6, str);
    }

    /* JADX INFO: renamed from: A */
    public final long m16121A(NetworkType networkType, String packageName, boolean isAppBrowser, boolean tracker) {
        long j10;
        long j11 = tracker ? 5L : 5 * ((long) 3);
        if (!Intrinsics3.m34262b("com.adguard.dns", packageName)) {
            if (isAppBrowser) {
                j10 = 2;
            } else if (networkType == NetworkType.Cellular) {
                j11 /= (long) 2;
            }
            return j11 * ((long) 1024);
        }
        j10 = 10;
        j11 *= j10;
        return j11 * ((long) 1024);
    }

    /* JADX INFO: renamed from: B */
    public final void m16122B() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: C */
    public final void m16123C() {
        f14618C.debug("Request 'debounce temporary statistics merge once' received");
        if (this.mergeTemporaryStatisticsAndFlushToken != null) {
            return;
        }
        Object obj = new Object();
        this.mergeTemporaryStatisticsAndFlushToken = obj;
        try {
            ScheduledWork scheduledWorkMo34930a = this.singleThread.mo34930a(f14619D, new i(obj));
            if (this.mergeTemporaryStatisticsAndFlushToken == obj) {
                this.mergeTemporaryStatisticsAndFlushTask = scheduledWorkMo34930a;
            }
        } catch (Throwable th) {
            if (this.mergeTemporaryStatisticsAndFlushToken == obj) {
                this.mergeTemporaryStatisticsAndFlushToken = null;
                this.mergeTemporaryStatisticsAndFlushTask = null;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: D */
    public final List<AggregatedAppStatistics> m16124D(TimeRangeUnit6 period) {
        Intrinsics3.m34267g(period, "period");
        return (List) WorkExecutor2.m34992a(this.singleThread, new k(period)).m35048c();
    }

    /* JADX INFO: renamed from: E */
    public final List<AggregatedCompanyStatistics> m16125E(TimeRangeUnit6 period, String packageName) {
        Intrinsics3.m34267g(period, "period");
        return (List) WorkExecutor2.m34992a(this.singleThread, new l(period, packageName)).m35048c();
    }

    /* JADX INFO: renamed from: G */
    public final Map<String, Company> m16126G() {
        return this.companiesDataProvider.m40623f();
    }

    /* JADX INFO: renamed from: H */
    public final Long m16127H() throws Exception {
        RowIterator rowIteratorM27612a = this.dbAdapter.mo635A(StatisticsTableInfo.f681c, "SELECT MIN(average_time) AS min_time FROM statistics").m27612a();
        if (rowIteratorM27612a == null) {
            return null;
        }
        try {
            Row2 row2Mo29553V = rowIteratorM27612a.mo29553V();
            Long lMo29549a = row2Mo29553V != null ? row2Mo29553V.mo29549a("min_time") : null;
            AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
            return lMo29549a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final List<SimplifiedConnectionStatistics> m16128I(TimeRangeUnit6 period) {
        List<SimplifiedConnectionStatistics> listM29480d;
        Intrinsics3.m34267g(period, "period");
        ReduceStrategy reduceStrategy = this.reduceStrategies.get(ReduceType.SimplifiedConnectionsStatistics);
        if (reduceStrategy != null) {
            SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer = reduceStrategy instanceof SimplifiedConnectionsStatisticsReducer ? (SimplifiedConnectionsStatisticsReducer) reduceStrategy : null;
            if (simplifiedConnectionsStatisticsReducer != null) {
                if (!simplifiedConnectionsStatisticsReducer.getInflated()) {
                    WorkExecutor2.m34992a(this.singleThread, m.f14656e).m35048c();
                }
                SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundleM29492i = simplifiedConnectionsStatisticsReducer.m29492i();
                if (simplifiedConnectionsStatisticsBundleM29492i != null && (listM29480d = simplifiedConnectionsStatisticsBundleM29492i.m29480d(period)) != null) {
                    return listM29480d;
                }
            }
        }
        return Collections4.m28624m();
    }

    /* JADX INFO: renamed from: J */
    public final void m16129J() throws Exception {
        SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer;
        f14618C.info("Request 'inflate reducers' received");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<TimeRangeUnit6> listM28627p = Collections4.m28627p(new TimeRangeUnit3(), new TimeRangeUnit5(), new TimeRangeUnit4(), new TimeRangeUnit());
        ReduceStrategy reduceStrategy = this.reduceStrategies.get(ReduceType.SimplifiedConnectionsStatistics);
        if (reduceStrategy != null) {
            SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer2 = reduceStrategy instanceof SimplifiedConnectionsStatisticsReducer ? (SimplifiedConnectionsStatisticsReducer) reduceStrategy : null;
            if (simplifiedConnectionsStatisticsReducer2 != null) {
                Long lM16127H = m16127H();
                int i10 = 0;
                for (TimeRangeUnit6 timeRangeUnit6 : listM28627p) {
                    TimeRangeUnit6 timeRangeUnit7 = (TimeRangeUnit6) (i10 == 0 ? null : _Collections.m28205f0(listM28627p, i10 - 1));
                    TimeRangeUnit6 timeRangeUnit2 = timeRangeUnit7 != null ? new TimeRangeUnit2(timeRangeUnit6.getFrom(), timeRangeUnit7.getFrom(), false, timeRangeUnit6.getTruncateUnit()) : timeRangeUnit6;
                    if (lM16127H == null || timeRangeUnit2.getTo() >= lM16127H.longValue()) {
                        simplifiedConnectionsStatisticsReducer = simplifiedConnectionsStatisticsReducer2;
                        this.simplifiedConnectionsStatisticsAssistant.m26369d(true, timeRangeUnit2.getFrom(), timeRangeUnit2.getTo(), jCurrentTimeMillis, simplifiedConnectionsStatisticsReducer2, timeRangeUnit6);
                        this.simplifiedConnectionsStatisticsAssistant.m26369d(false, timeRangeUnit2.getFrom(), timeRangeUnit2.getTo(), jCurrentTimeMillis, simplifiedConnectionsStatisticsReducer, timeRangeUnit6);
                    } else {
                        simplifiedConnectionsStatisticsReducer = simplifiedConnectionsStatisticsReducer2;
                    }
                    i10++;
                    simplifiedConnectionsStatisticsReducer2 = simplifiedConnectionsStatisticsReducer;
                }
                simplifiedConnectionsStatisticsReducer2.m29495l(true);
                f14618C.info("Request 'inflate reducers' processed");
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final boolean m16130K(String domain) {
        Tuples<String, Company> tuplesM12860a;
        Company companyM27667d;
        CompanyCategory category;
        if (domain == null || (tuplesM12860a = this.appsAndCompaniesStatisticsAssistant.m12860a(domain)) == null || (companyM27667d = tuplesM12860a.m27667d()) == null || (category = companyM27667d.getCategory()) == null) {
            return false;
        }
        return this.trackersCompanyCategories.contains(category);
    }

    /* JADX INFO: renamed from: L */
    public final void m16131L(long id) {
        this.singleThread.mo34931d(new n(id));
    }

    /* JADX INFO: renamed from: M */
    public final void m16132M(Collection<Long> ids) {
        Intrinsics3.m34267g(ids, "ids");
        this.singleThread.mo34931d(new o(ids));
    }

    /* JADX INFO: renamed from: N */
    public final void m16133N() throws Exception {
        Logger2 logger2 = f14618C;
        logger2.info("Request 'merge persistent statistics and flush' received");
        this.indexAssistant.m26364b();
        m16135P();
        PersistentStatisticsMergeAssistant persistentStatisticsMergeAssistant = this.persistentStatisticsMergeAssistant;
        Long lM16127H = m16127H();
        persistentStatisticsMergeAssistant.m26365a(lM16127H != null ? lM16127H.longValue() : 0L);
        logger2.info("Request 'merge persistent statistics and flush' processed");
        this.indexAssistant.m26363a();
    }

    /* JADX INFO: renamed from: O */
    public final void m16134O() {
        this.singleThread.mo34931d(new p());
    }

    /* JADX INFO: renamed from: P */
    public final void m16135P() {
        f14618C.info("Request 'merge temporary statistics and flush' received");
        this.reduceAssistant.m27795e();
        TruncateUnit5 truncateUnit = new TimeRangeUnit3().getTruncateUnit();
        HashMap<Long, StatisticsData> map = this.tempStatistics;
        HashMap map2 = new HashMap();
        Iterator<Map.Entry<Long, StatisticsData>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            StatisticsData value = it.next().getValue();
            if (value.getBytesSent() != 0 || value.getBytesReceived() != 0 || value.getBytesSaved() != 0 || value.getBlockedAds() != 0 || value.getBlockedThreats() != 0 || value.getBlockedTrackers() != 0 || value.getTotalRequests() != 0) {
                long jMo7713a = truncateUnit.mo7713a(value.getTime());
                String str = value.getPackageName() + "_" + value.getServerAddress() + "_" + value.getNetworkType().getCode() + "_" + jMo7713a;
                Object objM676a = map2.get(str);
                if (objM676a == null) {
                    objM676a = PersistentStatisticsData.INSTANCE.m676a(value.getPackageName(), value.getNetworkType(), jMo7713a, value.getServerAddress());
                    map2.put(str, objM676a);
                }
                ((PersistentStatisticsData) objM676a).m675l(value.getBytesSent(), value.getBytesReceived(), value.getBytesSaved(), value.getBlockedAds(), value.getBlockedThreats(), value.getBlockedTrackers(), value.getTotalRequests());
                value.m16081m();
            }
        }
        try {
            StatisticsStorage statisticsStorage = this.storage;
            Collection<PersistentStatisticsData> collectionValues = map2.values();
            Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
            statisticsStorage.mo86a(collectionValues);
            int size = this.statisticsIdsToRemove.size();
            Iterator<T> it2 = this.statisticsIdsToRemove.iterator();
            while (it2.hasNext()) {
                this.tempStatistics.remove(Long.valueOf(((Number) it2.next()).longValue()));
            }
            this.statisticsIdsToRemove.clear();
            f14618C.info("All finished temporary statistics flushed, data count to flush: " + map2.size() + ", IDs count to remove: " + size);
        } catch (Throwable th) {
            f14618C.error("Can't merge temporary statistics and flush", th);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m16136Q(String query, Function1<? super Row2, Unit> process) throws Exception {
        RowIterator rowIteratorM27612a = this.dbAdapter.mo635A(StatisticsTableInfo.f681c, query).m27612a();
        if (rowIteratorM27612a != null) {
            try {
                Iterator<Row2> it = rowIteratorM27612a.iterator();
                while (it.hasNext()) {
                    process.invoke(it.next());
                }
                Unit unit = Unit.f31232a;
                AutoCloseableJVM.m37778a(rowIteratorM27612a, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(rowIteratorM27612a, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: R */
    public final Future<Unit> m16137R() {
        f14618C.info("Request 'process recording stop and flush temporary statistics' received");
        return WorkExecutor2.m34992a(this.singleThread, new q());
    }

    /* JADX INFO: renamed from: S */
    public final void m16138S() {
        f14618C.info("Request 'process recording stop and flush temporary statistics' received");
        this.singleThread.mo34931d(new r());
    }

    /* JADX INFO: renamed from: T */
    public final ApplicationStatistics m16139T(TimeRangeUnit6 timeRangeUnit, String packageName) {
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        Intrinsics3.m34267g(packageName, "packageName");
        return (ApplicationStatistics) WorkExecutor2.m34992a(this.singleThread, new s(timeRangeUnit, packageName)).m35048c();
    }

    /* JADX INFO: renamed from: U */
    public final CompanyStatistics m16140U(TimeRangeUnit6 period, String company, NetworkType networkTypeForDataUsage) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(company, "company");
        return (CompanyStatistics) WorkExecutor2.m34992a(this.singleThread, new t(period, company, networkTypeForDataUsage)).m35048c();
    }

    /* JADX INFO: renamed from: V */
    public final DomainStatistics m16141V(TimeRangeUnit6 period, String domain) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(domain, "domain");
        return (DomainStatistics) WorkExecutor2.m34992a(this.singleThread, new u(period, domain)).m35048c();
    }

    /* JADX INFO: renamed from: W */
    public final Map<String, DomainRequestsStatisticsData> m16142W(TimeRangeUnit6 timeRangeUnit, String company) {
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        Intrinsics3.m34267g(company, "company");
        return (Map) WorkExecutor2.m34992a(this.singleThread, new v(timeRangeUnit, company)).m35048c();
    }

    /* JADX INFO: renamed from: X */
    public final SubdomainStatistics m16143X(TimeRangeUnit6 period, String subdomain) {
        Intrinsics3.m34267g(period, "period");
        Intrinsics3.m34267g(subdomain, "subdomain");
        return (SubdomainStatistics) WorkExecutor2.m34992a(this.singleThread, new w(period, subdomain)).m35048c();
    }

    /* JADX INFO: renamed from: Y */
    public final Map<String, DomainRequestsStatisticsData> m16144Y(TimeRangeUnit6 timeRangeUnit, String domain) {
        Intrinsics3.m34267g(timeRangeUnit, "timeRangeUnit");
        Intrinsics3.m34267g(domain, "domain");
        return (Map) WorkExecutor2.m34992a(this.singleThread, new x(timeRangeUnit, domain)).m35048c();
    }

    /* JADX INFO: renamed from: Z */
    public final long m16145Z(String packageName, String serverAddress) {
        Intrinsics3.m34267g(packageName, "packageName");
        Intrinsics3.m34267g(serverAddress, "serverAddress");
        long andIncrement = this.tempStatisticsIdFactory.getAndIncrement();
        this.singleThread.mo34931d(new y(andIncrement, packageName, this.connectivityManager.getConnectivityState().getNetworkType(), serverAddress));
        return andIncrement;
    }

    /* JADX INFO: renamed from: a0 */
    public final long m16146a0(String packageName, String serverAddress, long blockedAdsOrTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived) {
        Intrinsics3.m34267g(packageName, "packageName");
        long andIncrement = this.tempStatisticsIdFactory.getAndIncrement();
        this.singleThread.mo34931d(new z(andIncrement, packageName, this.connectivityManager.getConnectivityState().getNetworkType(), serverAddress, this, blockedAdsOrTrackers, blockedThreats, totalRequests, bytesSent, bytesReceived));
        return andIncrement;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m16147c0() {
        ScheduledWork scheduledWork = this.mergeTemporaryStatisticsAndFlushTask;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.mergeTemporaryStatisticsAndFlushTask = null;
        this.mergeTemporaryStatisticsAndFlushToken = null;
        this.statisticsIdsToRemove.addAll(this.tempStatistics.keySet());
        m16135P();
        this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes.clear();
    }

    /* JADX INFO: renamed from: d0 */
    public final Tuples2<Long, Long, Long> m16148d0(StatisticsData statisticsData, String str, long j10, long j11, long j12, long j13, long j14) {
        long j15;
        boolean zM16130K = m16130K(str);
        long jM16151z = m16151z(statisticsData.getNetworkType(), statisticsData.getPackageName(), str, zM16130K, j10);
        statisticsData.m16086r(statisticsData.getBytesSaved() + jM16151z);
        long j16 = 0;
        if (zM16130K) {
            statisticsData.m16084p(statisticsData.getBlockedTrackers() + j10);
            j15 = 0;
            j16 = j10;
        } else {
            statisticsData.m16082n(statisticsData.getBlockedAds() + j10);
            j15 = j10;
        }
        statisticsData.m16083o(statisticsData.getBlockedThreats() + j11);
        statisticsData.m16087s(statisticsData.getBytesSent() + j13);
        statisticsData.m16085q(statisticsData.getBytesReceived() + j14);
        statisticsData.m16088t(statisticsData.getTotalRequests() + j12);
        return new Tuples2<>(Long.valueOf(j16), Long.valueOf(j15), Long.valueOf(jM16151z));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m16149e0(long id, long bytesSent, long bytesReceived) {
        this.singleThread.mo34931d(new StatisticsManager2(this, id, bytesSent, bytesReceived));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m16150f0(long id, String serverAddress, long blockedAdsOrTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived) {
        this.singleThread.mo34931d(new StatisticsManager3(this, id, serverAddress, blockedAdsOrTrackers, blockedThreats, totalRequests, bytesSent, bytesReceived));
    }

    /* JADX INFO: renamed from: z */
    public final long m16151z(NetworkType networkType, String packageName, String serverAddress, boolean tracker, long blockedAdsOrTrackers) {
        if (blockedAdsOrTrackers <= 0) {
            return 0L;
        }
        boolean zM37695a = this.browsersManager.m37695a(packageName);
        long jM16121A = m16121A(networkType, packageName, zM37695a, tracker);
        long jMo40004g = Random3.INSTANCE.mo40004g(jM16121A, (blockedAdsOrTrackers * jM16121A) + 1);
        if (serverAddress == null || zM37695a) {
            return jMo40004g;
        }
        String str = packageName + "_" + serverAddress;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l10 = this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes.get(str);
        if (l10 == null) {
            this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes.put(str, Long.valueOf(jCurrentTimeMillis));
            return jMo40004g;
        }
        if (jCurrentTimeMillis - l10.longValue() < 500) {
            return 0L;
        }
        return jMo40004g;
    }
}
