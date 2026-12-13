package p199W0;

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
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p052F6.Random;
import p068H4.TimeRangeUnit;
import p068H4.TimeRangeUnit2;
import p068H4.TimeRangeUnit3;
import p068H4.TimeRangeUnit4;
import p068H4.TimeRangeUnit5;
import p068H4.TimeRangeUnit6;
import p068H4.TruncateUnit5;
import p075I2.ConnectivityManager;
import p208X0.AggregatedAppStatisticsAssistant;
import p208X0.AggregatedCompaniesStatisticsAssistant;
import p208X0.ApplicationStatisticsAssistant;
import p208X0.CompanyDomainsStatisticsAssistant;
import p208X0.CompanyStatisticsAssistant;
import p208X0.DomainStatisticsAssistant;
import p208X0.IndexAssistant;
import p208X0.PersistentStatisticsMergeAssistant;
import p208X0.SimplifiedConnectionsStatisticsAssistant;
import p208X0.SubdomainStatisticsAssistant;
import p208X0.SubdomainsByDomainStatisticsAssistant;
import p226Z0.ReduceAssistant;
import p226Z0.ReduceType;
import p236a1.CurrentProtectionSessionStrategy;
import p236a1.ReduceStrategy;
import p237a2.AppsAndCompaniesStatisticsAssistant;
import p250b1.SimplifiedConnectionStatistics;
import p250b1.SimplifiedConnectionsStatisticsBundle;
import p250b1.SimplifiedConnectionsStatisticsReducer;
import p351k1.Company;
import p353k3.DatabaseAdapter;
import p353k3.Row2;
import p353k3.RowIterator;
import p376m6.Tuples;
import p376m6.Tuples2;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Maps2;
import p386n6.Sets2;
import p386n6._Collections;
import p391o1.CompaniesDataProvider;
import p399p.BrowsersManager;
import p401p1.StatisticsStorage;
import p402p2.Bus;
import p402p2.Future;
import p402p2.ScheduledWork;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p411q1.PersistentStatisticsData;
import p421r1.StatisticsTableInfo;
import p431s1.Links;
import p506z6.AutoCloseableJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W0.d, reason: use source file name */
/* JADX INFO: compiled from: StatisticsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000æ\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 X2\u00020\u0001:\u0001^BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00180!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010'\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010\u001aJ\u000f\u0010(\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010\u001aJ/\u0010/\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J9\u00103\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001f2\u0006\u0010.\u001a\u00020,2\u0006\u00102\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020,2\b\u00105\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b6\u00107JW\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0=*\u0002082\b\u00101\u001a\u0004\u0018\u00010\u001f2\u0006\u00102\u001a\u00020\u001c2\u0006\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u001cH\u0002¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00060\u001cj\u0002`@2\u0006\u0010+\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f¢\u0006\u0004\bA\u0010BJ\u001b\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bG\u0010HJU\u0010I\u001a\u00060\u001cj\u0002`@2\u0006\u0010+\u001a\u00020\u001f2\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u00102\u001a\u00020\u001c2\b\b\u0002\u00109\u001a\u00020\u001c2\b\b\u0002\u0010:\u001a\u00020\u001c2\b\b\u0002\u0010;\u001a\u00020\u001c2\b\b\u0002\u0010<\u001a\u00020\u001c¢\u0006\u0004\bI\u0010JJ)\u0010L\u001a\u00020\u00182\n\u0010K\u001a\u00060\u001cj\u0002`@2\u0006\u0010;\u001a\u00020\u001c2\u0006\u0010<\u001a\u00020\u001c¢\u0006\u0004\bL\u0010MJU\u0010N\u001a\u00020\u00182\n\u0010K\u001a\u00060\u001cj\u0002`@2\b\u00101\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u00102\u001a\u00020\u001c2\b\b\u0002\u00109\u001a\u00020\u001c2\b\b\u0002\u0010:\u001a\u00020\u001c2\b\b\u0002\u0010;\u001a\u00020\u001c2\b\b\u0002\u0010<\u001a\u00020\u001c¢\u0006\u0004\bN\u0010OJ\u0013\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00180P¢\u0006\u0004\bQ\u0010RJ\r\u0010S\u001a\u00020\u0018¢\u0006\u0004\bS\u0010\u001aJ\u0015\u0010T\u001a\u00020\u00182\u0006\u0010K\u001a\u00020\u001c¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u00020\u00182\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u001c0V¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u0018¢\u0006\u0004\bZ\u0010\u001aJ\r\u0010[\u001a\u00020\u0018¢\u0006\u0004\b[\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR8\u0010r\u001a&\u0012\b\u0012\u00060\u001cj\u0002`@\u0012\u0004\u0012\u0002080nj\u0012\u0012\b\u0012\u00060\u001cj\u0002`@\u0012\u0004\u0012\u000208`o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR,\u0010w\u001a\u001a\u0012\b\u0012\u00060\u001cj\u0002`@0sj\f\u0012\b\u0012\u00060\u001cj\u0002`@`t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R1\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001c0nj\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001c`o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010qR\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008c\u0001\u001a\u00030\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u0090\u0001\u001a\u00030\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010\u0097\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b3\u0010\u0096\u0001R\u0017\u0010\u009a\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b/\u0010\u0099\u0001R\u0017\u0010\u009d\u0001\u001a\u00030\u009b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010\u009c\u0001R\u0017\u0010 \u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0017\u0010§\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010¦\u0001R\u0017\u0010ª\u0001\u001a\u00030¨\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bG\u0010©\u0001R5\u0010\u00ad\u0001\u001a\"\u0012\u0005\u0012\u00030«\u0001\u0012\u0005\u0012\u00030¬\u00010nj\u0010\u0012\u0005\u0012\u00030«\u0001\u0012\u0005\u0012\u00030¬\u0001`o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010qR\u0017\u0010°\u0001\u001a\u00030®\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b6\u0010¯\u0001R'\u0010²\u0001\u001a\u0014\u0012\u0005\u0012\u00030±\u00010sj\t\u0012\u0005\u0012\u00030±\u0001`t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010vR\"\u0010¶\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030´\u00010³\u00018F¢\u0006\b\u001a\u0006\b¢\u0001\u0010µ\u0001¨\u0006·\u0001"}, m19802d2 = {"LW0/d;", "", "LI2/e;", "connectivityManager", "Lp/a;", "browsersManager", "Lp1/e;", "storage", "LW0/b;", "statisticsDataResolver", "Ls1/h;", "links", "Lk3/a;", "dbAdapter", "Lo1/d;", "companiesDataProvider", "LB4/f;", "localization", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(LI2/e;Lp/a;Lp1/e;LW0/b;Ls1/h;Lk3/a;Lo1/d;LB4/f;Lp2/e;Lp2/M;)V", "Lm6/E;", "L", "()V", "y", "", "w", "()Ljava/lang/Long;", "", "query", "Lkotlin/Function1;", "Lk3/e;", "process", "F", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "u", "E", "C", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "packageName", "", "isAppBrowser", "tracker", "s", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;ZZ)J", "serverAddress", "blockedAdsOrTrackers", "r", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;Ljava/lang/String;Ljava/lang/String;ZJ)J", "domain", "z", "(Ljava/lang/String;)Z", "LW0/a;", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "Lm6/s;", "M", "(LW0/a;Ljava/lang/String;JJJJJ)Lm6/s;", "Lcom/adguard/android/management/statistics/StatisticsId;", "I", "(Ljava/lang/String;Ljava/lang/String;)J", "LH4/l;", TypedValues.Cycle.S_WAVE_PERIOD, "", "Lb1/a;", "x", "(LH4/l;)Ljava/util/List;", "J", "(Ljava/lang/String;Ljava/lang/String;JJJJJ)J", "id", "N", "(JJJ)V", "O", "(JLjava/lang/String;JJJJJ)V", "Lp2/r;", "G", "()Lp2/r;", "H", "A", "(J)V", "", "ids", "B", "(Ljava/util/Collection;)V", "t", "D", "a", "LI2/e;", "b", "Lp/a;", "c", "Lp1/e;", DateTokenConverter.CONVERTER_KEY, "Lk3/a;", "e", "Lo1/d;", "Lp2/K;", "f", "Lp2/K;", "singleThread", "Ljava/util/concurrent/atomic/AtomicLong;", "g", "Ljava/util/concurrent/atomic/AtomicLong;", "tempStatisticsIdFactory", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "tempStatistics", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/HashSet;", "statisticsIdsToRemove", "j", "Ljava/lang/Object;", "mergeTemporaryStatisticsAndFlushToken", "Lp2/G;", "k", "Lp2/G;", "mergeTemporaryStatisticsAndFlushTask", "l", "serverAddressSyntheticIdsWithLastTimeToCountSavedBytes", "La2/a;", "m", "La2/a;", "appsAndCompaniesStatisticsAssistant", "LX0/g;", "n", "LX0/g;", "indexAssistant", "LX0/c;", "o", "LX0/c;", "applicationStatisticsAssistant", "LX0/k;", "p", "LX0/k;", "subdomainsByDomainStatisticsAssistant", "LX0/d;", "q", "LX0/d;", "companyDomainsStatisticsAssistant", "LX0/j;", "LX0/j;", "subdomainStatisticsAssistant", "LX0/f;", "LX0/f;", "domainStatisticsAssistant", "LX0/e;", "LX0/e;", "companyStatisticsAssistant", "LX0/i;", "LX0/i;", "simplifiedConnectionsStatisticsAssistant", "LX0/b;", "v", "LX0/b;", "aggregatedCompaniesStatisticsAssistant", "LX0/a;", "LX0/a;", "aggregatedAppStatisticsAssistant", "LX0/h;", "LX0/h;", "persistentStatisticsMergeAssistant", "LZ0/b;", "La1/b;", "reduceStrategies", "LZ0/a;", "LZ0/a;", "reduceAssistant", "Lcom/adguard/android/model/statistics/generated/CompanyCategory;", "trackersCompanyCategories", "", "Lk1/c;", "()Ljava/util/Map;", "domainsWithCompanies", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StatisticsManager {

    /* JADX INFO: renamed from: C */
    public static final Logger2 f6014C = LoggerFactory.f1319a.m1582b(Reflection.m19809b(StatisticsManager.class));

    /* JADX INFO: renamed from: D */
    public static final long f6015D = 60000;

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

    /* JADX INFO: renamed from: W0.d$a */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Exception {
            StatisticsManager.this.indexAssistant.m7456a();
            StatisticsManager.this.m7295y();
        }
    }

    /* JADX INFO: renamed from: W0.d$c */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public c(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7297t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7297t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$d */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public d(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7298t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7298t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$e */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public e(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7299t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7299t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$f */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.storage.mo22941a();
            StatisticsManager.this.tempStatistics.clear();
            StatisticsManager.this.reduceAssistant.m8320d();
        }
    }

    /* JADX INFO: renamed from: W0.d$g */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public g(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7300t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7300t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$h */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public h(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7301t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7301t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$i */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Object f6046i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Object obj) {
            super(0);
            this.f6046i = obj;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.f6014C.debug("Request 'debounce temporary statistics merge once' start processing");
            if (StatisticsManager.this.mergeTemporaryStatisticsAndFlushToken != this.f6046i) {
                StatisticsManager.f6014C.info("The debounced task 'flush all finished temporary statistics' is processed recently, do nothing");
                return;
            }
            StatisticsManager.this.m7278E();
            StatisticsManager.this.mergeTemporaryStatisticsAndFlushToken = null;
            StatisticsManager.this.mergeTemporaryStatisticsAndFlushTask = null;
            StatisticsManager.f6014C.debug("Request 'debounce temporary statistics merge once' processed");
        }
    }

    /* JADX INFO: renamed from: W0.d$j */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public j(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7302t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7302t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$k */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final k f6047e = new k();

        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: W0.d$l */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f6049i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j9) {
            super(0);
            this.f6049i = j9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.statisticsIdsToRemove.add(Long.valueOf(this.f6049i));
        }
    }

    /* JADX INFO: renamed from: W0.d$m */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Collection<Long> f6051i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Collection<Long> collection) {
            super(0);
            this.f6051i = collection;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.statisticsIdsToRemove.addAll(this.f6051i);
        }
    }

    /* JADX INFO: renamed from: W0.d$n */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<Unit> {
        public n() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() throws Exception {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() throws Exception {
            StatisticsManager.this.m7276C();
        }
    }

    /* JADX INFO: renamed from: W0.d$o */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC0107a<Unit> {
        public o() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.m7284L();
        }
    }

    /* JADX INFO: renamed from: W0.d$p */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC0107a<Unit> {
        public p() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            StatisticsManager.this.m7284L();
        }
    }

    /* JADX INFO: renamed from: W0.d$q */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f6056i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f6057j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NetworkType f6058k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f6059l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(long j9, String str, NetworkType networkType, String str2) {
            super(0);
            this.f6056i = j9;
            this.f6057j = str;
            this.f6058k = networkType;
            this.f6059l = str2;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Tuples tuplesM21624a = Tuples3.m21624a(Long.valueOf(this.f6056i), new StatisticsData(this.f6057j, this.f6058k, System.currentTimeMillis(), this.f6059l));
            long jLongValue = ((Number) tuplesM21624a.m21608a()).longValue();
            StatisticsData statisticsData = (StatisticsData) tuplesM21624a.m21609b();
            StatisticsManager.this.tempStatistics.put(Long.valueOf(jLongValue), statisticsData);
            StatisticsManager.this.reduceAssistant.m8322f(statisticsData.m7231a());
            StatisticsManager.this.m7291u();
        }
    }

    /* JADX INFO: renamed from: W0.d$r */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f6061i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f6062j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ NetworkType f6063k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f6064l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ StatisticsManager f6065m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ long f6066n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ long f6067o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ long f6068p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ long f6069q;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ long f6070r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(long j9, String str, NetworkType networkType, String str2, StatisticsManager statisticsManager, long j10, long j11, long j12, long j13, long j14) {
            super(0);
            this.f6061i = j9;
            this.f6062j = str;
            this.f6063k = networkType;
            this.f6064l = str2;
            this.f6065m = statisticsManager;
            this.f6066n = j10;
            this.f6067o = j11;
            this.f6068p = j12;
            this.f6069q = j13;
            this.f6070r = j14;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Long lValueOf = Long.valueOf(this.f6061i);
            StatisticsData statisticsData = new StatisticsData(this.f6062j, this.f6063k, System.currentTimeMillis(), this.f6064l);
            this.f6065m.m7285M(statisticsData, this.f6064l, this.f6066n, this.f6067o, this.f6068p, this.f6069q, this.f6070r);
            Tuples tuplesM21624a = Tuples3.m21624a(lValueOf, statisticsData);
            long jLongValue = ((Number) tuplesM21624a.m21608a()).longValue();
            StatisticsData statisticsData2 = (StatisticsData) tuplesM21624a.m21609b();
            StatisticsManager.this.tempStatistics.put(Long.valueOf(jLongValue), statisticsData2);
            StatisticsManager.this.reduceAssistant.m8322f(statisticsData2.m7231a());
            StatisticsManager.this.m7291u();
        }
    }

    /* JADX INFO: renamed from: W0.d$s */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class s extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public s(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7303t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7303t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$t */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class t extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public t(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7304t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7304t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX INFO: renamed from: W0.d$u */
    /* JADX INFO: compiled from: StatisticsManager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class u extends FunctionReferenceImpl implements Function2<String, Function1<? super Row2, ? extends Unit>, Unit> {
        public u(Object obj) {
            super(2, obj, StatisticsManager.class, "performAndProcessSelectQuery", "performAndProcessSelectQuery(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(String str, Function1<? super Row2, ? extends Unit> function1) throws Exception {
            m7305t(str, function1);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m7305t(String p9, Function1<? super Row2, Unit> p10) throws Exception {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            ((StatisticsManager) this.receiver).m7279F(p9, p10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StatisticsManager(ConnectivityManager connectivityManager, BrowsersManager browsersManager, StatisticsStorage storage, StatisticsDataResolver statisticsDataResolver, Links links, DatabaseAdapter dbAdapter, CompaniesDataProvider companiesDataProvider, Localization localization, Bus bus, Threading threading) {
        Intrinsics.m19859f(connectivityManager, "connectivityManager");
        Intrinsics.m19859f(browsersManager, "browsersManager");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(dbAdapter, "dbAdapter");
        Intrinsics.m19859f(companiesDataProvider, "companiesDataProvider");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.connectivityManager = connectivityManager;
        this.browsersManager = browsersManager;
        this.storage = storage;
        this.dbAdapter = dbAdapter;
        this.companiesDataProvider = companiesDataProvider;
        SerialWorkExecutor serialWorkExecutorMo22973b = threading.mo22973b("statistics");
        this.singleThread = serialWorkExecutorMo22973b;
        this.tempStatisticsIdFactory = new AtomicLong(0L);
        this.tempStatistics = new HashMap<>();
        this.statisticsIdsToRemove = new HashSet<>();
        this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes = new HashMap<>();
        AppsAndCompaniesStatisticsAssistant appsAndCompaniesStatisticsAssistant = new AppsAndCompaniesStatisticsAssistant(links.mo15083x(), m7292v());
        this.appsAndCompaniesStatisticsAssistant = appsAndCompaniesStatisticsAssistant;
        this.indexAssistant = new IndexAssistant(dbAdapter);
        this.applicationStatisticsAssistant = new ApplicationStatisticsAssistant(appsAndCompaniesStatisticsAssistant, new e(this));
        this.subdomainsByDomainStatisticsAssistant = new SubdomainsByDomainStatisticsAssistant(new u(this));
        this.companyDomainsStatisticsAssistant = new CompanyDomainsStatisticsAssistant(new g(this));
        this.subdomainStatisticsAssistant = new SubdomainStatisticsAssistant(new t(this));
        this.domainStatisticsAssistant = new DomainStatisticsAssistant(new j(this));
        this.companyStatisticsAssistant = new CompanyStatisticsAssistant(statisticsDataResolver, new h(this));
        this.simplifiedConnectionsStatisticsAssistant = new SimplifiedConnectionsStatisticsAssistant(localization, statisticsDataResolver, new s(this));
        this.aggregatedCompaniesStatisticsAssistant = new AggregatedCompaniesStatisticsAssistant(appsAndCompaniesStatisticsAssistant, new d(this));
        this.aggregatedAppStatisticsAssistant = new AggregatedAppStatisticsAssistant(statisticsDataResolver, new c(this));
        this.persistentStatisticsMergeAssistant = new PersistentStatisticsMergeAssistant(dbAdapter);
        HashMap<ReduceType, ReduceStrategy> mapM21988j = Maps2.m21988j(Tuples3.m21624a(ReduceType.CurrentProtectionSession, new CurrentProtectionSessionStrategy(bus, threading)), Tuples3.m21624a(ReduceType.SimplifiedConnectionsStatistics, new SimplifiedConnectionsStatisticsReducer(new SimplifiedConnectionsStatisticsBundle(), null, 2, 0 == true ? 1 : 0)));
        this.reduceStrategies = mapM21988j;
        this.reduceAssistant = new ReduceAssistant(mapM21988j, bus, threading);
        this.trackersCompanyCategories = Sets2.m22030e(CompanyCategory.SITE_ANALYTICS, CompanyCategory.MOBILE_ANALYTICS, CompanyCategory.TELEMETRY);
        serialWorkExecutorMo22973b.mo22949a(new a());
        f6014C.info("Statistics manager is initialized");
    }

    /* JADX INFO: renamed from: A */
    public final void m7274A(long id) {
        this.singleThread.mo22949a(new l(id));
    }

    /* JADX INFO: renamed from: B */
    public final void m7275B(Collection<Long> ids) {
        Intrinsics.m19859f(ids, "ids");
        this.singleThread.mo22949a(new m(ids));
    }

    /* JADX INFO: renamed from: C */
    public final void m7276C() throws Exception {
        Logger2 logger2 = f6014C;
        logger2.info("Request 'merge persistent statistics and flush' received");
        this.indexAssistant.m7457b();
        m7278E();
        PersistentStatisticsMergeAssistant persistentStatisticsMergeAssistant = this.persistentStatisticsMergeAssistant;
        Long lM7293w = m7293w();
        persistentStatisticsMergeAssistant.m7458a(lM7293w != null ? lM7293w.longValue() : 0L);
        logger2.info("Request 'merge persistent statistics and flush' processed");
        this.indexAssistant.m7456a();
    }

    /* JADX INFO: renamed from: D */
    public final void m7277D() {
        this.singleThread.mo22949a(new n());
    }

    /* JADX INFO: renamed from: E */
    public final void m7278E() {
        f6014C.info("Request 'merge temporary statistics and flush' received");
        this.reduceAssistant.m8321e();
        TruncateUnit5 truncateUnit = new TimeRangeUnit3().getTruncateUnit();
        HashMap<Long, StatisticsData> map = this.tempStatistics;
        HashMap map2 = new HashMap();
        Iterator<Map.Entry<Long, StatisticsData>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            StatisticsData value = it.next().getValue();
            if (value.getBytesSent() != 0 || value.getBytesReceived() != 0 || value.getBytesSaved() != 0 || value.getBlockedAds() != 0 || value.getBlockedThreats() != 0 || value.getBlockedTrackers() != 0 || value.getTotalRequests() != 0) {
                long jMo2199a = truncateUnit.mo2199a(value.getTime());
                String str = value.getPackageName() + "_" + value.getServerAddress() + "_" + value.getNetworkType().getCode() + "_" + jMo2199a;
                Object objM23332a = map2.get(str);
                if (objM23332a == null) {
                    objM23332a = PersistentStatisticsData.INSTANCE.m23332a(value.getPackageName(), value.getNetworkType(), jMo2199a, value.getServerAddress());
                    map2.put(str, objM23332a);
                }
                ((PersistentStatisticsData) objM23332a).m23331l(value.getBytesSent(), value.getBytesReceived(), value.getBytesSaved(), value.getBlockedAds(), value.getBlockedThreats(), value.getBlockedTrackers(), value.getTotalRequests());
                value.m7243m();
            }
        }
        try {
            StatisticsStorage statisticsStorage = this.storage;
            Collection<PersistentStatisticsData> collectionValues = map2.values();
            Intrinsics.m19858e(collectionValues, "<get-values>(...)");
            statisticsStorage.mo22942b(collectionValues);
            int size = this.statisticsIdsToRemove.size();
            Iterator<T> it2 = this.statisticsIdsToRemove.iterator();
            while (it2.hasNext()) {
                this.tempStatistics.remove(Long.valueOf(((Number) it2.next()).longValue()));
            }
            this.statisticsIdsToRemove.clear();
            f6014C.info("All finished temporary statistics flushed, data count to flush: " + map2.size() + ", IDs count to remove: " + size);
        } catch (Throwable th) {
            f6014C.error("Can't merge temporary statistics and flush", th);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m7279F(String query, Function1<? super Row2, Unit> process) throws Exception {
        RowIterator rowIteratorM15359a = this.dbAdapter.mo19230R(StatisticsTableInfo.f20041c, query).m15359a();
        if (rowIteratorM15359a != null) {
            try {
                Iterator<Row2> it = rowIteratorM15359a.iterator();
                while (it.hasNext()) {
                    process.invoke(it.next());
                }
                Unit unit = Unit.f18551a;
                AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final Future<Unit> m7280G() {
        f6014C.info("Request 'process recording stop and flush temporary statistics' received");
        return WorkExecutor2.m23010a(this.singleThread, new o());
    }

    /* JADX INFO: renamed from: H */
    public final void m7281H() {
        f6014C.info("Request 'process recording stop and flush temporary statistics' received");
        this.singleThread.mo22949a(new p());
    }

    /* JADX INFO: renamed from: I */
    public final long m7282I(String packageName, String serverAddress) {
        Intrinsics.m19859f(packageName, "packageName");
        Intrinsics.m19859f(serverAddress, "serverAddress");
        long andIncrement = this.tempStatisticsIdFactory.getAndIncrement();
        this.singleThread.mo22949a(new q(andIncrement, packageName, this.connectivityManager.getConnectivityState().getNetworkType(), serverAddress));
        return andIncrement;
    }

    /* JADX INFO: renamed from: J */
    public final long m7283J(String packageName, String serverAddress, long blockedAdsOrTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived) {
        Intrinsics.m19859f(packageName, "packageName");
        long andIncrement = this.tempStatisticsIdFactory.getAndIncrement();
        this.singleThread.mo22949a(new r(andIncrement, packageName, this.connectivityManager.getConnectivityState().getNetworkType(), serverAddress, this, blockedAdsOrTrackers, blockedThreats, totalRequests, bytesSent, bytesReceived));
        return andIncrement;
    }

    /* JADX INFO: renamed from: L */
    public final void m7284L() {
        ScheduledWork scheduledWork = this.mergeTemporaryStatisticsAndFlushTask;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.mergeTemporaryStatisticsAndFlushTask = null;
        this.mergeTemporaryStatisticsAndFlushToken = null;
        this.statisticsIdsToRemove.addAll(this.tempStatistics.keySet());
        m7278E();
        this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes.clear();
    }

    /* JADX INFO: renamed from: M */
    public final Tuples2<Long, Long, Long> m7285M(StatisticsData statisticsData, String str, long j9, long j10, long j11, long j12, long j13) {
        long j14;
        boolean zM7296z = m7296z(str);
        long jM7288r = m7288r(statisticsData.getNetworkType(), statisticsData.getPackageName(), str, zM7296z, j9);
        statisticsData.m7248r(statisticsData.getBytesSaved() + jM7288r);
        long j15 = 0;
        if (zM7296z) {
            statisticsData.m7246p(statisticsData.getBlockedTrackers() + j9);
            j14 = 0;
            j15 = j9;
        } else {
            statisticsData.m7244n(statisticsData.getBlockedAds() + j9);
            j14 = j9;
        }
        statisticsData.m7245o(statisticsData.getBlockedThreats() + j10);
        statisticsData.m7249s(statisticsData.getBytesSent() + j12);
        statisticsData.m7247q(statisticsData.getBytesReceived() + j13);
        statisticsData.m7250t(statisticsData.getTotalRequests() + j11);
        return new Tuples2<>(Long.valueOf(j15), Long.valueOf(j14), Long.valueOf(jM7288r));
    }

    /* JADX INFO: renamed from: N */
    public final void m7286N(long id, long bytesSent, long bytesReceived) {
        this.singleThread.mo22949a(new StatisticsManager2(this, id, bytesSent, bytesReceived));
    }

    /* JADX INFO: renamed from: O */
    public final void m7287O(long id, String serverAddress, long blockedAdsOrTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived) {
        this.singleThread.mo22949a(new StatisticsManager3(this, id, serverAddress, blockedAdsOrTrackers, blockedThreats, totalRequests, bytesSent, bytesReceived));
    }

    /* JADX INFO: renamed from: r */
    public final long m7288r(NetworkType networkType, String packageName, String serverAddress, boolean tracker, long blockedAdsOrTrackers) {
        if (blockedAdsOrTrackers <= 0) {
            return 0L;
        }
        boolean zM22897a = this.browsersManager.m22897a(packageName);
        long jM7289s = m7289s(networkType, packageName, zM22897a, tracker);
        long jMo1654g = Random.INSTANCE.mo1654g(jM7289s, (blockedAdsOrTrackers * jM7289s) + 1);
        if (serverAddress == null || zM22897a) {
            return jMo1654g;
        }
        String str = packageName + "_" + serverAddress;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l9 = this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes.get(str);
        if (l9 == null) {
            this.serverAddressSyntheticIdsWithLastTimeToCountSavedBytes.put(str, Long.valueOf(jCurrentTimeMillis));
            return jMo1654g;
        }
        if (jCurrentTimeMillis - l9.longValue() < 500) {
            return 0L;
        }
        return jMo1654g;
    }

    /* JADX INFO: renamed from: s */
    public final long m7289s(NetworkType networkType, String packageName, boolean isAppBrowser, boolean tracker) {
        long j9;
        long j10 = tracker ? 5L : 5 * ((long) 3);
        if (!Intrinsics.m19854a("com.adguard.dns", packageName)) {
            if (isAppBrowser) {
                j9 = 2;
            } else if (networkType == NetworkType.Cellular) {
                j10 /= (long) 2;
            }
            return j10 * ((long) 1024);
        }
        j9 = 10;
        j10 *= j9;
        return j10 * ((long) 1024);
    }

    /* JADX INFO: renamed from: t */
    public final void m7290t() {
        this.singleThread.mo22949a(new f());
    }

    /* JADX INFO: renamed from: u */
    public final void m7291u() {
        f6014C.debug("Request 'debounce temporary statistics merge once' received");
        if (this.mergeTemporaryStatisticsAndFlushToken != null) {
            return;
        }
        Object obj = new Object();
        this.mergeTemporaryStatisticsAndFlushToken = obj;
        try {
            ScheduledWork scheduledWorkMo22950d = this.singleThread.mo22950d(f6015D, new i(obj));
            if (this.mergeTemporaryStatisticsAndFlushToken == obj) {
                this.mergeTemporaryStatisticsAndFlushTask = scheduledWorkMo22950d;
            }
        } catch (Throwable th) {
            if (this.mergeTemporaryStatisticsAndFlushToken == obj) {
                this.mergeTemporaryStatisticsAndFlushToken = null;
                this.mergeTemporaryStatisticsAndFlushTask = null;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: v */
    public final Map<String, Company> m7292v() {
        return this.companiesDataProvider.m22451e();
    }

    /* JADX INFO: renamed from: w */
    public final Long m7293w() throws Exception {
        RowIterator rowIteratorM15359a = this.dbAdapter.mo19230R(StatisticsTableInfo.f20041c, "SELECT MIN(average_time) AS min_time FROM statistics").m15359a();
        if (rowIteratorM15359a == null) {
            return null;
        }
        try {
            Row2 row2Mo19273X = rowIteratorM15359a.mo19273X();
            Long lMo19269a = row2Mo19273X != null ? row2Mo19273X.mo19269a("min_time") : null;
            AutoCloseableJVM.m26383a(rowIteratorM15359a, null);
            return lMo19269a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableJVM.m26383a(rowIteratorM15359a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final List<SimplifiedConnectionStatistics> m7294x(TimeRangeUnit6 period) {
        List<SimplifiedConnectionStatistics> listM9597d;
        Intrinsics.m19859f(period, "period");
        ReduceStrategy reduceStrategy = this.reduceStrategies.get(ReduceType.SimplifiedConnectionsStatistics);
        if (reduceStrategy != null) {
            SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer = reduceStrategy instanceof SimplifiedConnectionsStatisticsReducer ? (SimplifiedConnectionsStatisticsReducer) reduceStrategy : null;
            if (simplifiedConnectionsStatisticsReducer != null) {
                if (!simplifiedConnectionsStatisticsReducer.getInflated()) {
                    WorkExecutor2.m23010a(this.singleThread, k.f6047e).m23065c();
                }
                SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundleM9609i = simplifiedConnectionsStatisticsReducer.m9609i();
                if (simplifiedConnectionsStatisticsBundleM9609i != null && (listM9597d = simplifiedConnectionsStatisticsBundleM9609i.m9597d(period)) != null) {
                    return listM9597d;
                }
            }
        }
        return Collections5.m22325m();
    }

    /* JADX INFO: renamed from: y */
    public final void m7295y() throws Exception {
        SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer;
        f6014C.info("Request 'inflate reducers' received");
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<TimeRangeUnit6> listM22328p = Collections5.m22328p(new TimeRangeUnit3(), new TimeRangeUnit5(), new TimeRangeUnit4(), new TimeRangeUnit());
        ReduceStrategy reduceStrategy = this.reduceStrategies.get(ReduceType.SimplifiedConnectionsStatistics);
        if (reduceStrategy != null) {
            SimplifiedConnectionsStatisticsReducer simplifiedConnectionsStatisticsReducer2 = reduceStrategy instanceof SimplifiedConnectionsStatisticsReducer ? (SimplifiedConnectionsStatisticsReducer) reduceStrategy : null;
            if (simplifiedConnectionsStatisticsReducer2 != null) {
                Long lM7293w = m7293w();
                int i9 = 0;
                for (TimeRangeUnit6 timeRangeUnit6 : listM22328p) {
                    TimeRangeUnit6 timeRangeUnit7 = (TimeRangeUnit6) (i9 == 0 ? null : _Collections.m21913f0(listM22328p, i9 - 1));
                    TimeRangeUnit6 timeRangeUnit2 = timeRangeUnit7 != null ? new TimeRangeUnit2(timeRangeUnit6.getFrom(), timeRangeUnit7.getFrom(), false, timeRangeUnit6.getTruncateUnit()) : timeRangeUnit6;
                    if (lM7293w == null || timeRangeUnit2.getTo() >= lM7293w.longValue()) {
                        simplifiedConnectionsStatisticsReducer = simplifiedConnectionsStatisticsReducer2;
                        this.simplifiedConnectionsStatisticsAssistant.m7462d(true, timeRangeUnit2.getFrom(), timeRangeUnit2.getTo(), jCurrentTimeMillis, simplifiedConnectionsStatisticsReducer2, timeRangeUnit6);
                        this.simplifiedConnectionsStatisticsAssistant.m7462d(false, timeRangeUnit2.getFrom(), timeRangeUnit2.getTo(), jCurrentTimeMillis, simplifiedConnectionsStatisticsReducer, timeRangeUnit6);
                    } else {
                        simplifiedConnectionsStatisticsReducer = simplifiedConnectionsStatisticsReducer2;
                    }
                    i9++;
                    simplifiedConnectionsStatisticsReducer2 = simplifiedConnectionsStatisticsReducer;
                }
                simplifiedConnectionsStatisticsReducer2.m9612l(true);
                f6014C.info("Request 'inflate reducers' processed");
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final boolean m7296z(String domain) {
        Tuples<String, Company> tuplesM8704a;
        Company companyM21611d;
        CompanyCategory category;
        if (domain == null || (tuplesM8704a = this.appsAndCompaniesStatisticsAssistant.m8704a(domain)) == null || (companyM21611d = tuplesM8704a.m21611d()) == null || (category = companyM21611d.getCategory()) == null) {
            return false;
        }
        return this.trackersCompanyCategories.contains(category);
    }
}
