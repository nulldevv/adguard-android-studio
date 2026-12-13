package p554I2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.model.Card;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.DatePeriod;
import com.adguard.kit.integration.WorkState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p010B.HomeBasicLevelExperiment;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p032D1.Links;
import p061G0.NotificationManager;
import p070H.FirewallManager;
import p080I.HomeStoryCardsManager;
import p090J.HttpsFilteringManager;
import p090J.HttpsFilteringState;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p104K3.ExperimentManager;
import p104K3.ProductExperimentVariant;
import p111L0.ExtTrialInfo;
import p111L0.FullFunctionalityStrategy;
import p116L5.TimeCalculator;
import p121M0.PlusStateExtensions;
import p123M2.HomeCardsComposer;
import p124M3.UpdateState;
import p126M5.TelemetryViewModel;
import p131N0.PlusState;
import p131N0.PlusStateChanged;
import p161Q0.ProcessManager;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p191T0.StateInfo;
import p262a1.SettingsManager;
import p288c1.StatisticsManager;
import p319e3.IntegrationInfo;
import p320e4.StorageChanged;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MutableCollections;
import p334f7._Collections;
import p337g.DatePeriodExtensions;
import p343g5.RealTimeLiveData;
import p350h1.SimplifiedConnectionStatistics;
import p359i.AppBackendUpdateInfo;
import p359i.ApplicationUpdateManager;
import p372j1.UiSettingsManager;
import p383k1.UpdateManager2;
import p407m3.Bus;
import p407m3.ScheduledWork;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p415n0.ProtectionFunctionalityState;
import p425o.AndroidPermissionManager;
import p438p1.FilterWithMeta;
import p440p3.Subscription2;
import p472s2.UnlockButtonVariant;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p534y.DnsFilteringManager;
import p544z.EventName2;
import p544z.EventRefererPage;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.G, reason: use source file name */
/* JADX INFO: compiled from: HomeViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ý\u00012\u00020\u0001:\u0016\u0095\u0001\u0097\u0001\u0099\u0001\u009b\u0001\u009d\u0001\u009f\u0001¡\u0001£\u0001¥\u0001§\u0001©\u0001B·\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002022\u0006\u00101\u001a\u000205H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u0002022\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u0002022\u0006\u00101\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u000202H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u0002022\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u000202H\u0002¢\u0006\u0004\bH\u0010@J\u000f\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u0002022\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020IH\u0002¢\u0006\u0004\bP\u0010KJ\u000f\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u0013\u0010U\u001a\u00020T*\u00020QH\u0002¢\u0006\u0004\bU\u0010VJ\u0015\u0010X\u001a\u00020W*\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u000202¢\u0006\u0004\bZ\u0010@J\r\u0010[\u001a\u000202¢\u0006\u0004\b[\u0010@J\r\u0010\\\u001a\u000202¢\u0006\u0004\b\\\u0010@J\u0015\u0010_\u001a\u0002022\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u0015\u0010b\u001a\u0002022\u0006\u0010a\u001a\u00020I¢\u0006\u0004\bb\u0010cJ\u0015\u0010e\u001a\u0002022\u0006\u0010d\u001a\u00020I¢\u0006\u0004\be\u0010cJ\u0017\u0010h\u001a\u0002022\b\b\u0002\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\u0015\u0010l\u001a\u0002022\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u000202¢\u0006\u0004\bn\u0010@J\r\u0010o\u001a\u000202¢\u0006\u0004\bo\u0010@J\r\u0010p\u001a\u000202¢\u0006\u0004\bp\u0010@J\r\u0010q\u001a\u000202¢\u0006\u0004\bq\u0010@J\r\u0010r\u001a\u000202¢\u0006\u0004\br\u0010@J\r\u0010s\u001a\u000202¢\u0006\u0004\bs\u0010@J\r\u0010t\u001a\u000202¢\u0006\u0004\bt\u0010@J\u0015\u0010v\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0004\bv\u0010cJ\u0015\u0010w\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0004\bw\u0010cJ\u0015\u0010x\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0004\bx\u0010cJ\r\u0010y\u001a\u000202¢\u0006\u0004\by\u0010@J\u0013\u0010|\u001a\b\u0012\u0004\u0012\u00020{0z¢\u0006\u0004\b|\u0010}J\u001f\u0010\u0081\u0001\u001a\u0002022\r\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0~¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0017\u0010\u0083\u0001\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0005\b\u0083\u0001\u0010cJ\u0017\u0010\u0084\u0001\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0005\b\u0084\u0001\u0010cJ\u0017\u0010\u0085\u0001\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0005\b\u0085\u0001\u0010cJ\u0017\u0010\u0086\u0001\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0005\b\u0086\u0001\u0010cJ\u0017\u0010\u0087\u0001\u001a\u0002022\u0006\u0010u\u001a\u00020I¢\u0006\u0005\b\u0087\u0001\u0010cJ\u001a\u0010\u008a\u0001\u001a\u0002022\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u000202¢\u0006\u0005\b\u008c\u0001\u0010@J\u001a\u0010\u008d\u0001\u001a\u0002022\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001¢\u0006\u0006\b\u008d\u0001\u0010\u008b\u0001J\u0011\u0010\u008e\u0001\u001a\u000202H\u0014¢\u0006\u0005\b\u008e\u0001\u0010@R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0016\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0016\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0016\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0016\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R$\u0010¿\u0001\u001a\n\u0012\u0005\u0012\u00030º\u00010¹\u00018\u0006¢\u0006\u0010\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001R*\u0010Ã\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020A0À\u00010¹\u00018\u0006¢\u0006\u0010\n\u0006\bÁ\u0001\u0010¼\u0001\u001a\u0006\bÂ\u0001\u0010¾\u0001R0\u0010Ç\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ä\u00010~0z0¹\u00018\u0006¢\u0006\u0010\n\u0006\bÅ\u0001\u0010¼\u0001\u001a\u0006\bÆ\u0001\u0010¾\u0001R)\u0010Ê\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0z0¹\u00018\u0006¢\u0006\u0010\n\u0006\bÈ\u0001\u0010¼\u0001\u001a\u0006\bÉ\u0001\u0010¾\u0001R$\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030Ë\u00010¹\u00018\u0006¢\u0006\u0010\n\u0006\bÌ\u0001\u0010¼\u0001\u001a\u0006\bÍ\u0001\u0010¾\u0001R&\u0010Ò\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ï\u00010¹\u00018\u0006¢\u0006\u0010\n\u0006\bÐ\u0001\u0010¼\u0001\u001a\u0006\bÑ\u0001\u0010¾\u0001R\u0018\u0010Ö\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001d\u0010Ü\u0001\u001a\u00030×\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u001e\u0010ß\u0001\u001a\t\u0012\u0004\u0012\u00020A0À\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0018\u0010á\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010Õ\u0001R$\u0010ä\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030Ä\u00010~0z8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u0017\u0010ç\u0001\u001a\u00030å\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bs\u0010æ\u0001R\u001c\u0010è\u0001\u001a\b\u0012\u0004\u0012\u00020{0z8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010ã\u0001R\u001b\u0010ë\u0001\u001a\u0005\u0018\u00010é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bJ\u0010ê\u0001R\u0017\u0010ì\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bH\u0010Õ\u0001R\u0018\u0010í\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Õ\u0001R\u0018\u0010î\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Õ\u0001R\u0018\u0010ð\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010Õ\u0001R\u0018\u0010ò\u0001\u001a\u00030Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0001\u0010Õ\u0001R+\u0010ø\u0001\u001a\u0016\u0012\u0005\u0012\u00030ô\u00010ó\u0001j\n\u0012\u0005\u0012\u00030ô\u0001`õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001a\u0010g\u001a\u00020f*\u00020D8BX\u0082\u0004¢\u0006\b\u001a\u0006\bï\u0001\u0010ù\u0001R'\u0010ü\u0001\u001a\u00020I2\u0006\u0010u\u001a\u00020I8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bú\u0001\u0010K\"\u0005\bû\u0001\u0010cR'\u0010ÿ\u0001\u001a\u00020I2\u0006\u0010u\u001a\u00020I8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bý\u0001\u0010K\"\u0005\bþ\u0001\u0010cR'\u0010\u0081\u0002\u001a\u00020I2\u0006\u0010u\u001a\u00020I8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bñ\u0001\u0010K\"\u0005\b\u0080\u0002\u0010cR\u0013\u0010\u0083\u0002\u001a\u00020I8F¢\u0006\u0007\u001a\u0005\b\u0082\u0002\u0010KR\u0013\u0010\u0085\u0002\u001a\u00020I8F¢\u0006\u0007\u001a\u0005\b\u0084\u0002\u0010KR\u0013\u0010\u0086\u0002\u001a\u00020I8F¢\u0006\u0007\u001a\u0005\bö\u0001\u0010K¨\u0006\u0087\u0002"}, m34209d2 = {"LI2/G;", "LM5/a;", "Lc1/n;", "statisticsManager", "Lj1/c;", "uiSettingsManager", "LI/a;", "homeStoryCardsManager", "LK0/a;", "plusManager", "Ln0/b;", "integrationManager", "LJ/i;", "httpsFilteringManager", "LT0/g;", "protectionManager", "Ly/c;", "dnsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "La1/a;", "settingsManager", "LH/x;", "firewallManager", "LQ0/a;", "processManager", "LG0/c;", "notificationManager", "Lo/a;", "androidPermissionManager", "Lx/a;", "distributionManager", "Lm3/e;", "bus", "LD1/h;", "links", "Lk1/d;", "updateManager", "LK3/b;", "experimentManager", "LB/a;", "homeBasicLevelExperiment", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lc1/n;Lj1/c;LI/a;LK0/a;Ln0/b;LJ/i;LT0/g;Ly/c;Lcom/adguard/android/management/filtering/a;La1/a;LH/x;LQ0/a;LG0/c;Lo/a;Lx/a;Lm3/e;LD1/h;Lk1/d;LK3/b;LB/a;LJ3/t;Lm3/N;)V", "Ln0/b$c;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "g0", "(Ln0/b$c;)V", "LN0/l;", "h0", "(LN0/l;)V", "LT0/i;", "stateInfo", "i0", "(LT0/i;)V", "Le4/b;", "j0", "(Le4/b;)V", "n0", "()V", "LI2/G$l;", "S", "()LI2/G$l;", "LI2/G$f$b$a;", "reason", "l0", "(LI2/G$f$b$a;)V", "K", "", "J", "()Z", "LI2/G$i;", "config", "f0", "(LI2/G$i;)V", "w0", "LN0/k;", "U", "()LN0/k;", "LI2/G$o;", "b0", "(LN0/k;)LI2/G$o;", "Ls2/x;", "N0", "(LN0/k;)Ls2/x;", "L0", "M0", "k0", "Lcom/adguard/android/management/protection/PauseDuration;", "duration", "G0", "(Lcom/adguard/android/management/protection/PauseDuration;)V", "showDialogOnSuccess", "q0", "(Z)V", "enabled", "C0", "", "delay", "o0", "(J)V", "Lz/e;", "currentPage", "u0", "(Lz/e;)V", "v0", "r0", "t0", "s0", "m0", "H", "e0", "value", "E0", "D0", "F0", "d0", "LC5/a;", "LI2/G$m;", "I", "()LC5/a;", "", "", "filterIds", "y0", "(Ljava/util/List;)V", "z0", "B0", "I0", "x0", "A0", "Lcom/adguard/android/model/Card;", "card", "c0", "(Lcom/adguard/android/model/Card;)V", "K0", "J0", "onCleared", "b", "Lc1/n;", "c", "Lj1/c;", DateTokenConverter.CONVERTER_KEY, "LI/a;", "e", "LK0/a;", "f", "Ln0/b;", "g", "LJ/i;", "h", "LT0/g;", IntegerTokenConverter.CONVERTER_KEY, "Ly/c;", "j", "Lcom/adguard/android/management/filtering/a;", "k", "La1/a;", "l", "LH/x;", "m", "LQ0/a;", "n", "LG0/c;", "o", "Lo/a;", "p", "Lx/a;", "q", "Lm3/e;", "r", "LD1/h;", "s", "Lk1/d;", "t", "LK3/b;", "u", "LB/a;", "v", "Lm3/N;", "Lg5/l;", "LI2/G$n;", "w", "Lg5/l;", "Z", "()Lg5/l;", "protectionIconsConfigurationLiveData", "LC5/b;", "x", "T", "integrationStateLiveData", "LI2/G$g;", "y", "M", "cardViewConfigurationLiveData", "z", "X", "protectionConfigurationLiveData", "LI2/G$k;", "A", "R", "httpsFilteringStateLiveData", "LI2/G$e;", "B", "L", "applicationUpdateLiveData", "Lm3/L;", "C", "Lm3/L;", "singleThreadForDialog", "LI2/G$j;", "D", "LI2/G$j;", "a0", "()LI2/G$j;", "queueDialogsHandler", "E", "LC5/b;", "integrationStateHolder", "F", "singleThread", "G", "LC5/a;", "cardConfigurationHolder", "LM2/a;", "LM2/a;", "homeCardsComposer", "protectionConfigurationHolder", "Lm3/H;", "Lm3/H;", "pretendToApplyingChangesTaskId", "singleThreadForStatistics", "singleThreadForProtectionIcons", "singleThreadForProtectionConfiguration", "N", "singleThreadForHttpsFilteringState", "O", "singleThreadForApplicationUpdate", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "P", "Ljava/util/ArrayList;", "subscriptions", "(LI2/G$f$b$a;)J", "Y", "H0", "protectionHasBeenStartedOnce", "Q", "setForeverDismissedHttpsFilteringCard", "foreverDismissedHttpsFilteringCard", "setDeveloperToolsEnabled", "developerToolsEnabled", "V", "pauseProtectionAvailable", "W", "promoScreenShown", "expiredLicenseOrTrialScreenShown", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: R */
    public static final AsyncLoggerDecorator f3740R = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(HomeViewModel.class)));

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final RealTimeLiveData<C11790k> httpsFilteringStateLiveData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final RealTimeLiveData<C11785e> applicationUpdateLiveData;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForDialog;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final j queueDialogsHandler;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final OptionalHolder<AbstractC11791l> integrationStateHolder;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Holder<List<AbstractC11787g>> cardConfigurationHolder;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final HomeCardsComposer homeCardsComposer;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Holder<C11792m> protectionConfigurationHolder;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public ScheduledWork pretendToApplyingChangesTaskId;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForStatistics;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForProtectionIcons;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForProtectionConfiguration;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForHttpsFilteringState;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadForApplicationUpdate;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HomeStoryCardsManager homeStoryCardsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final UpdateManager2 updateManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final ExperimentManager experimentManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final HomeBasicLevelExperiment homeBasicLevelExperiment;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final RealTimeLiveData<C11793n> protectionIconsConfigurationLiveData;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<AbstractC11791l>> integrationStateLiveData;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final RealTimeLiveData<Holder<List<AbstractC11787g>>> cardViewConfigurationLiveData;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final RealTimeLiveData<Holder<C11792m>> protectionConfigurationLiveData;

    /* JADX INFO: renamed from: I2.G$A */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class A extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.G$A$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "state", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<UpdateState, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeViewModel f3783e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeViewModel homeViewModel) {
                super(1);
                this.f3783e = homeViewModel;
            }

            /* JADX INFO: renamed from: a */
            public final void m4939a(UpdateState state) {
                Intrinsics3.m34267g(state, "state");
                C11785e c11785e = null;
                ApplicationUpdateManager.b bVar = state instanceof ApplicationUpdateManager.b ? (ApplicationUpdateManager.b) state : null;
                if (bVar != null) {
                    if (bVar instanceof ApplicationUpdateManager.b.C11593b) {
                        return;
                    }
                    if (!(bVar instanceof ApplicationUpdateManager.b.Finished)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ApplicationUpdateManager.d updateInfo = ((ApplicationUpdateManager.b.Finished) bVar).getUpdateInfo();
                    if (!Intrinsics3.m34262b(updateInfo, ApplicationUpdateManager.d.b.f32897a) && !Intrinsics3.m34262b(updateInfo, ApplicationUpdateManager.d.a.f32896a)) {
                        if (!(updateInfo instanceof ApplicationUpdateManager.d.UpdateAvailable)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c11785e = new C11785e(((ApplicationUpdateManager.d.UpdateAvailable) updateInfo).getAppBackendUpdateInfo(), !this.f3783e.uiSettingsManager.mo33021vb());
                    }
                }
                this.f3783e.m4899L().postValue(c11785e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                m4939a(updateState);
                return Unit.f31232a;
            }
        }

        public A() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.updateManager.m7850c("application", new a(HomeViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.G$B */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class B extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f3785i;

        /* JADX INFO: renamed from: I2.G$B$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
            public a(Object obj) {
                super(0, obj, HomeViewModel.class, "provideCardViewConfigurations", "provideCardViewConfigurations()V", 0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((HomeViewModel) this.receiver).m4927n0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B(long j10) {
            super(0);
            this.f3785i = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.singleThread.mo34930a(this.f3785i, new a(HomeViewModel.this));
        }
    }

    /* JADX INFO: renamed from: I2.G$C */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3787i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C(boolean z9) {
            super(0);
            this.f3787i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4908R().postValue(new C11790k(HomeViewModel.this.httpsFilteringManager.mo6546B4(), this.f3787i));
        }
    }

    /* JADX INFO: renamed from: I2.G$D */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class D extends Lambda implements InterfaceC10177a<Unit> {
        public D() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.integrationStateHolder.m1367e(HomeViewModel.this.m4909S());
            HomeViewModel.this.m4910T().postValue(HomeViewModel.this.integrationStateHolder);
        }
    }

    /* JADX INFO: renamed from: I2.G$E */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class E extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.G$E$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeViewModel f3790e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeViewModel homeViewModel) {
                super(0);
                this.f3790e = homeViewModel;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                boolean zM7806a = PlusStateExtensions.m7806a(this.f3790e.m4911U());
                boolean z9 = false;
                boolean z10 = this.f3790e.notificationManager.m3669I() && this.f3790e.notificationManager.m3672L();
                if (this.f3790e.uiSettingsManager.mo33002i() && ((this.f3790e.m4913W() || zM7806a) && !z10 && !this.f3790e.uiSettingsManager.mo32965I3() && this.f3790e.m4915Y() && this.f3790e.m4895J())) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            }
        }

        public E() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (HomeViewModel.this.uiSettingsManager.mo33002i()) {
                HomeViewModel.this.getQueueDialogsHandler().m4967k(new AbstractC11789i.b(new a(HomeViewModel.this)));
            }
        }
    }

    /* JADX INFO: renamed from: I2.G$F */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class F extends Lambda implements InterfaceC10177a<Unit> {
        public F() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4914X().postValue(HomeViewModel.this.protectionConfigurationHolder);
        }
    }

    /* JADX INFO: renamed from: I2.G$G */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class G extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventRefererPage f3793i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public G(EventRefererPage eventRefererPage) {
            super(0);
            this.f3793i = eventRefererPage;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Set<Integer> setMo16568p7 = HomeViewModel.this.filteringManager.mo16568p7();
            boolean zMo10118b = HomeViewModel.this.processManager.mo10118b();
            List<FilterWithMeta> listMo16512X5 = HomeViewModel.this.filteringManager.mo16512X5(FilterGroup.Annoyances);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo16512X5) {
                if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (true ^ setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj2).m37226b()))) {
                    arrayList2.add(obj2);
                }
            }
            C11793n value = HomeViewModel.this.m4916Z().getValue();
            if (value != null && !value.getUsageAccessGiven() && zMo10118b) {
                HomeViewModel.this.m7880a(EventName2.FirewallActivated, this.f3793i);
            }
            boolean zMo39726b = HomeViewModel.this.distributionManager.mo39726b();
            boolean z9 = !zMo39726b;
            boolean z10 = !zMo39726b;
            boolean z11 = !zMo39726b;
            boolean z12 = !zMo39726b;
            FullFunctionalityStrategy fullFunctionalityStrategyM7807b = PlusStateExtensions.m7807b(PlusManager.b.m7019a(HomeViewModel.this.plusManager, null, null, 3, null));
            HomeViewModel.this.m4916Z().postValue(new C11793n(fullFunctionalityStrategyM7807b, HomeViewModel.this.filteringManager.mo16565p0(), HomeViewModel.this.filteringManager.mo16485I2(), HomeViewModel.this.filteringManager.mo16583u(), arrayList2, HomeViewModel.this.dnsFilteringManager.mo40089d2(), HomeViewModel.this.firewallManager.mo4088G2(), zMo10118b, HomeViewModel.this.links.mo1656m("home_view_model"), HomeViewModel.this.m4905O(), z9, z10, z11, true, z12, HomeViewModel.this.m4935w0() && (fullFunctionalityStrategyM7807b == null || !fullFunctionalityStrategyM7807b.getFullFunctionality())));
        }
    }

    /* JADX INFO: renamed from: I2.G$H */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class H extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.G$H$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeViewModel f3795e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeViewModel homeViewModel) {
                super(0);
                this.f3795e = homeViewModel;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f3795e.uiSettingsManager.mo32962G7() && this.f3795e.m4895J());
            }
        }

        public H() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.getQueueDialogsHandler().m4967k(new AbstractC11789i.d(new a(HomeViewModel.this)));
        }
    }

    /* JADX INFO: renamed from: I2.G$I */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class I extends FunctionReferenceImpl implements Function1<AbstractC11789i, Unit> {
        public I(Object obj) {
            super(1, obj, HomeViewModel.class, "onDialogConfigProcessed", "onDialogConfigProcessed(Lcom/adguard/android/ui/viewmodel/HomeViewModel$DialogConfigurations;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4940b(AbstractC11789i p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HomeViewModel) this.receiver).m4922f0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC11789i abstractC11789i) {
            m4940b(abstractC11789i);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.G$J, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "task", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
        public Function0() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m4941a(InterfaceC10177a<Unit> task) {
            Intrinsics3.m34267g(task, "task");
            HomeViewModel.this.singleThreadForDialog.mo34931d(task);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m4941a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.G$K */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class K extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3798i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public K(boolean z9) {
            super(0);
            this.f3798i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4925l0(new AbstractC11786f.b.a.C10906a(this.f3798i));
            HomeViewModel.this.filteringManager.mo16528c6(this.f3798i);
        }
    }

    /* JADX INFO: renamed from: I2.G$L */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class L extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f3800i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public L(List<Integer> list) {
            super(0);
            this.f3800i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.filteringManager.mo16490L9(this.f3800i);
        }
    }

    /* JADX INFO: renamed from: I2.G$M */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class M extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3802i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(boolean z9) {
            super(0);
            this.f3802i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4925l0(new AbstractC11786f.b.a.C10907b(this.f3802i));
            HomeViewModel.this.filteringManager.mo16484H7(this.f3802i);
        }
    }

    /* JADX INFO: renamed from: I2.G$N */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class N extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3804i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N(boolean z9) {
            super(0);
            this.f3804i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4925l0(new AbstractC11786f.b.a.c(this.f3804i));
            HomeViewModel.this.dnsFilteringManager.mo40053L6(this.f3804i);
        }
    }

    /* JADX INFO: renamed from: I2.G$O */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class O extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3806i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O(boolean z9) {
            super(0);
            this.f3806i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4925l0(new AbstractC11786f.b.a.d(this.f3806i));
            HomeViewModel.this.firewallManager.setEnabled(this.f3806i);
        }
    }

    /* JADX INFO: renamed from: I2.G$P */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class P extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3808i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public P(boolean z9) {
            super(0);
            this.f3808i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.httpsFilteringManager.mo6563R7(this.f3808i);
            HomeViewModel.m4873p0(HomeViewModel.this, 0L, 1, null);
        }
    }

    /* JADX INFO: renamed from: I2.G$Q */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f3810i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q(boolean z9) {
            super(0);
            this.f3810i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4925l0(new AbstractC11786f.b.a.e(this.f3810i));
            HomeViewModel.this.filteringManager.mo16585ub(this.f3810i);
        }
    }

    /* JADX INFO: renamed from: I2.G$R */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class R extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Card f3812i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public R(Card card) {
            super(0);
            this.f3812i = card;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.homeStoryCardsManager.mo4505a(this.f3812i);
        }
    }

    /* JADX INFO: renamed from: I2.G$S */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class S extends Lambda implements InterfaceC10177a<Unit> {
        public S() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.uiSettingsManager.mo32963H0(Collections4.m28624m());
            HomeViewModel.this.m4927n0();
        }
    }

    /* JADX INFO: renamed from: I2.G$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11781a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public C11781a(Object obj) {
            super(1, obj, HomeViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4942b(PlusStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HomeViewModel) this.receiver).m4863h0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m4942b(plusStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.G$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11782b extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public C11782b(Object obj) {
            super(1, obj, HomeViewModel.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4943b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HomeViewModel) this.receiver).m4865i0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m4943b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.G$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11783c extends FunctionReferenceImpl implements Function1<IntegrationManager.c, Unit> {
        public C11783c(Object obj) {
            super(1, obj, HomeViewModel.class, "onNewCoreFunctionalityStateBundleReceived", "onNewCoreFunctionalityStateBundleReceived(Lcom/adguard/android/management/integration/IntegrationManager$NewCoreFunctionalityStateBundleReceivedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4944b(IntegrationManager.c p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HomeViewModel) this.receiver).m4861g0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.c cVar) {
            m4944b(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.G$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11784d extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public C11784d(Object obj) {
            super(1, obj, HomeViewModel.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m4945b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HomeViewModel) this.receiver).m4923j0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m4945b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.G$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LI2/G$e;", "", "Li/c;", "updateInfo", "", "showUpdateSnack", "<init>", "(Li/c;Z)V", "a", "Li/c;", "b", "()Li/c;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11785e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AppBackendUpdateInfo updateInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean showUpdateSnack;

        public C11785e(AppBackendUpdateInfo updateInfo, boolean z9) {
            Intrinsics3.m34267g(updateInfo, "updateInfo");
            this.updateInfo = updateInfo;
            this.showUpdateSnack = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShowUpdateSnack() {
            return this.showUpdateSnack;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final AppBackendUpdateInfo getUpdateInfo() {
            return this.updateInfo;
        }
    }

    /* JADX INFO: renamed from: I2.G$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"LI2/G$f;", "", "<init>", "()V", "a", "b", "c", "LI2/G$f$a;", "LI2/G$f$b;", "LI2/G$f$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11786f {

        /* JADX INFO: renamed from: I2.G$f$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$f$a;", "LI2/G$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC11786f {

            /* JADX INFO: renamed from: a */
            public static final a f3816a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$f$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/G$f$b;", "LI2/G$f;", "LI2/G$f$b$a;", "pretendReason", "<init>", "(LI2/G$f$b$a;)V", "a", "LI2/G$f$b$a;", "()LI2/G$f$b$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11786f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final a pretendReason;

            /* JADX INFO: renamed from: I2.G$f$b$a */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0006\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LI2/G$f$b$a;", "", "", "enabling", "<init>", "(Z)V", "a", "Z", "()Z", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LI2/G$f$b$a$a;", "LI2/G$f$b$a$b;", "LI2/G$f$b$a$c;", "LI2/G$f$b$a$d;", "LI2/G$f$b$a$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static abstract class a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final boolean enabling;

                /* JADX INFO: renamed from: I2.G$f$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/G$f$b$a$a;", "LI2/G$f$b$a;", "", "enabling", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class C10906a extends a {
                    public C10906a(boolean z9) {
                        super(z9, null);
                    }
                }

                /* JADX INFO: renamed from: I2.G$f$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/G$f$b$a$b;", "LI2/G$f$b$a;", "", "enabling", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class C10907b extends a {
                    public C10907b(boolean z9) {
                        super(z9, null);
                    }
                }

                /* JADX INFO: renamed from: I2.G$f$b$a$c */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/G$f$b$a$c;", "LI2/G$f$b$a;", "", "enabling", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class c extends a {
                    public c(boolean z9) {
                        super(z9, null);
                    }
                }

                /* JADX INFO: renamed from: I2.G$f$b$a$d */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/G$f$b$a$d;", "LI2/G$f$b$a;", "", "enabling", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class d extends a {
                    public d(boolean z9) {
                        super(z9, null);
                    }
                }

                /* JADX INFO: renamed from: I2.G$f$b$a$e */
                /* JADX INFO: compiled from: HomeViewModel.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/G$f$b$a$e;", "LI2/G$f$b$a;", "", "enabling", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class e extends a {
                    public e(boolean z9) {
                        super(z9, null);
                    }
                }

                public /* synthetic */ a(boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
                    this(z9);
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final boolean getEnabling() {
                    return this.enabling;
                }

                public a(boolean z9) {
                    this.enabling = z9;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(a pretendReason) {
                super(null);
                Intrinsics3.m34267g(pretendReason, "pretendReason");
                this.pretendReason = pretendReason;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final a getPretendReason() {
                return this.pretendReason;
            }
        }

        /* JADX INFO: renamed from: I2.G$f$c */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$f$c;", "LI2/G$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC11786f {

            /* JADX INFO: renamed from: a */
            public static final c f3819a = new c();

            public c() {
                super(null);
            }
        }

        public AbstractC11786f() {
        }

        public /* synthetic */ AbstractC11786f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.G$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\b\u000e\u000f\u0010\u0011\u0012\u0013B\u0013\b\u0004\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\u0082\u0001\b\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, m34209d2 = {"LI2/G$g;", "", "", "shouldBeShown", "<init>", "(Z)V", "a", "Z", "b", "()Z", "Lcom/adguard/android/model/Card;", "Lcom/adguard/android/model/Card;", "()Lcom/adguard/android/model/Card;", "card", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "LI2/G$g$a;", "LI2/G$g$b;", "LI2/G$g$c;", "LI2/G$g$d;", "LI2/G$g$e;", "LI2/G$g$f;", "LI2/G$g$g;", "LI2/G$g$h;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11787g {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean shouldBeShown;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Card card;

        /* JADX INFO: renamed from: I2.G$g$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m34209d2 = {"LI2/G$g$a;", "LI2/G$g;", "", "shouldBeShown", "<init>", "(Z)V", "Lcom/adguard/android/model/Card;", "c", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final Card card;

            public a(boolean z9) {
                super(z9, null);
                this.card = Card.BackgroundWork;
            }

            @Override // p554I2.HomeViewModel.AbstractC11787g
            /* JADX INFO: renamed from: a, reason: from getter */
            public Card getCard() {
                return this.card;
            }
        }

        /* JADX INFO: renamed from: I2.G$g$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LI2/G$g$b;", "LI2/G$g;", "LJ/l;", "httpsFilteringState", "<init>", "(LJ/l;)V", "c", "LJ/l;", "()LJ/l;", "Lcom/adguard/android/model/Card;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final HttpsFilteringState httpsFilteringState;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final Card card;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteringState httpsFilteringState) {
                super(false, 1, null);
                Intrinsics3.m34267g(httpsFilteringState, "httpsFilteringState");
                this.httpsFilteringState = httpsFilteringState;
                this.card = Card.HttpsFiltering;
            }

            @Override // p554I2.HomeViewModel.AbstractC11787g
            /* JADX INFO: renamed from: a, reason: from getter */
            public Card getCard() {
                return this.card;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final HttpsFilteringState getHttpsFilteringState() {
                return this.httpsFilteringState;
            }
        }

        /* JADX INFO: renamed from: I2.G$g$c */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LI2/G$g$c;", "LI2/G$g;", "<init>", "()V", "Lcom/adguard/android/model/Card;", "c", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final Card card;

            public c() {
                super(false, 1, null);
                this.card = Card.MorePrivacyTools;
            }

            @Override // p554I2.HomeViewModel.AbstractC11787g
            /* JADX INFO: renamed from: a, reason: from getter */
            public Card getCard() {
                return this.card;
            }
        }

        /* JADX INFO: renamed from: I2.G$g$d */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LI2/G$g$d;", "LI2/G$g;", "", "privateBrowserOnboardingShouldBeShown", "<init>", "(Z)V", "c", "Z", "()Z", "Lcom/adguard/android/model/Card;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final boolean privateBrowserOnboardingShouldBeShown;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final Card card;

            public d(boolean z9) {
                super(false, 1, null);
                this.privateBrowserOnboardingShouldBeShown = z9;
                this.card = Card.PrivateBrowser;
            }

            @Override // p554I2.HomeViewModel.AbstractC11787g
            /* JADX INFO: renamed from: a, reason: from getter */
            public Card getCard() {
                return this.card;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getPrivateBrowserOnboardingShouldBeShown() {
                return this.privateBrowserOnboardingShouldBeShown;
            }
        }

        /* JADX INFO: renamed from: I2.G$g$e */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$g$e;", "LI2/G$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends AbstractC11787g {
            public e() {
                super(false, 1, null);
            }
        }

        /* JADX INFO: renamed from: I2.G$g$f */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\bB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u0082\u0001\u0003\u0013\u0014\u0015¨\u0006\u0016"}, m34209d2 = {"LI2/G$g$f;", "LI2/G$g;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "data", "<init>", "(Lcom/adguard/android/storage/DatePeriod;J)V", "c", "Lcom/adguard/android/storage/DatePeriod;", "getDatePeriod", "()Lcom/adguard/android/storage/DatePeriod;", DateTokenConverter.CONVERTER_KEY, "J", "()J", "setData", "(J)V", "a", "b", "LI2/G$g$f$a;", "LI2/G$g$f$b;", "LI2/G$g$f$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class f extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final DatePeriod datePeriod;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public long data;

            /* JADX INFO: renamed from: I2.G$g$f$a */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LI2/G$g$f$a;", "LI2/G$g$f;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "data", "<init>", "(Lcom/adguard/android/storage/DatePeriod;J)V", "Lcom/adguard/android/model/Card;", "e", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends f {

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final Card card;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(DatePeriod datePeriod, long j10) {
                    super(datePeriod, j10, null);
                    Intrinsics3.m34267g(datePeriod, "datePeriod");
                    this.card = Card.StatisticAdsBlocked;
                }

                @Override // p554I2.HomeViewModel.AbstractC11787g
                /* JADX INFO: renamed from: a, reason: from getter */
                public Card getCard() {
                    return this.card;
                }
            }

            /* JADX INFO: renamed from: I2.G$g$f$b */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LI2/G$g$f$b;", "LI2/G$g$f;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "data", "<init>", "(Lcom/adguard/android/storage/DatePeriod;J)V", "Lcom/adguard/android/model/Card;", "e", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends f {

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final Card card;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DatePeriod datePeriod, long j10) {
                    super(datePeriod, j10, null);
                    Intrinsics3.m34267g(datePeriod, "datePeriod");
                    this.card = Card.StatisticSavedDataUsage;
                }

                @Override // p554I2.HomeViewModel.AbstractC11787g
                /* JADX INFO: renamed from: a, reason: from getter */
                public Card getCard() {
                    return this.card;
                }
            }

            /* JADX INFO: renamed from: I2.G$g$f$c */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"LI2/G$g$f$c;", "LI2/G$g$f;", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "data", "<init>", "(Lcom/adguard/android/storage/DatePeriod;J)V", "Lcom/adguard/android/model/Card;", "e", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends f {

                /* JADX INFO: renamed from: e, reason: from kotlin metadata */
                public final Card card;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(DatePeriod datePeriod, long j10) {
                    super(datePeriod, j10, null);
                    Intrinsics3.m34267g(datePeriod, "datePeriod");
                    this.card = Card.StatisticTrackersBlocked;
                }

                @Override // p554I2.HomeViewModel.AbstractC11787g
                /* JADX INFO: renamed from: a, reason: from getter */
                public Card getCard() {
                    return this.card;
                }
            }

            public /* synthetic */ f(DatePeriod datePeriod, long j10, DefaultConstructorMarker defaultConstructorMarker) {
                this(datePeriod, j10);
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final long getData() {
                return this.data;
            }

            public f(DatePeriod datePeriod, long j10) {
                super(true, null);
                this.datePeriod = datePeriod;
                this.data = j10;
            }
        }

        /* JADX INFO: renamed from: I2.G$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LI2/G$g$g;", "LI2/G$g;", "Ls2/x;", "variant", "<init>", "(Ls2/x;)V", "c", "Ls2/x;", "()Ls2/x;", "Lcom/adguard/android/model/Card;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10908g extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final UnlockButtonVariant variant;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final Card card;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10908g(UnlockButtonVariant variant) {
                super(false, 1, null);
                Intrinsics3.m34267g(variant, "variant");
                this.variant = variant;
                this.card = Card.UnlockAdvancedFeatures;
            }

            @Override // p554I2.HomeViewModel.AbstractC11787g
            /* JADX INFO: renamed from: a, reason: from getter */
            public Card getCard() {
                return this.card;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final UnlockButtonVariant getVariant() {
                return this.variant;
            }
        }

        /* JADX INFO: renamed from: I2.G$g$h */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LI2/G$g$h;", "LI2/G$g;", "<init>", "()V", "Lcom/adguard/android/model/Card;", "c", "Lcom/adguard/android/model/Card;", "a", "()Lcom/adguard/android/model/Card;", "card", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class h extends AbstractC11787g {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final Card card;

            public h() {
                super(false, 1, null);
                this.card = Card.WatchVideosAdFree;
            }

            @Override // p554I2.HomeViewModel.AbstractC11787g
            /* JADX INFO: renamed from: a, reason: from getter */
            public Card getCard() {
                return this.card;
            }
        }

        public /* synthetic */ AbstractC11787g(boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
            this(z9);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public Card getCard() {
            return this.card;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShouldBeShown() {
            return this.shouldBeShown;
        }

        public AbstractC11787g(boolean z9) {
            this.shouldBeShown = z9;
        }

        public /* synthetic */ AbstractC11787g(boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? true : z9, null);
        }
    }

    /* JADX INFO: renamed from: I2.G$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0007\n\u000b\fB\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m34209d2 = {"LI2/G$i;", "", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "a", "Lt7/a;", "()Lt7/a;", "b", "c", DateTokenConverter.CONVERTER_KEY, "LI2/G$i$a;", "LI2/G$i$b;", "LI2/G$i$c;", "LI2/G$i$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11789i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC10177a<Boolean> shouldShowDialog;

        /* JADX INFO: renamed from: I2.G$i$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0017\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, m34209d2 = {"LI2/G$i$a;", "LI2/G$i;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "a", "b", "c", "LI2/G$i$a$a;", "LI2/G$i$a$b;", "LI2/G$i$a$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class a extends AbstractC11789i {

            /* JADX INFO: renamed from: I2.G$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/G$i$a$a;", "LI2/G$i$a;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C10909a extends a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10909a(InterfaceC10177a<Boolean> shouldShowDialog) {
                    super(shouldShowDialog, null);
                    Intrinsics3.m34267g(shouldShowDialog, "shouldShowDialog");
                }
            }

            /* JADX INFO: renamed from: I2.G$i$a$b */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/G$i$a$b;", "LI2/G$i$a;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterfaceC10177a<Boolean> shouldShowDialog) {
                    super(shouldShowDialog, null);
                    Intrinsics3.m34267g(shouldShowDialog, "shouldShowDialog");
                }
            }

            /* JADX INFO: renamed from: I2.G$i$a$c */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/G$i$a$c;", "LI2/G$i$a;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends a {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(InterfaceC10177a<Boolean> shouldShowDialog) {
                    super(shouldShowDialog, null);
                    Intrinsics3.m34267g(shouldShowDialog, "shouldShowDialog");
                }
            }

            public /* synthetic */ a(InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
                this(interfaceC10177a);
            }

            public a(InterfaceC10177a<Boolean> interfaceC10177a) {
                super(interfaceC10177a, null);
            }
        }

        /* JADX INFO: renamed from: I2.G$i$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/G$i$b;", "LI2/G$i;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11789i {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Boolean> shouldShowDialog) {
                super(shouldShowDialog, null);
                Intrinsics3.m34267g(shouldShowDialog, "shouldShowDialog");
            }
        }

        /* JADX INFO: renamed from: I2.G$i$c */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/G$i$c;", "LI2/G$i;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC11789i {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC10177a<Boolean> shouldShowDialog) {
                super(shouldShowDialog, null);
                Intrinsics3.m34267g(shouldShowDialog, "shouldShowDialog");
            }
        }

        /* JADX INFO: renamed from: I2.G$i$d */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LI2/G$i$d;", "LI2/G$i;", "Lkotlin/Function0;", "", "shouldShowDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends AbstractC11789i {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(InterfaceC10177a<Boolean> shouldShowDialog) {
                super(shouldShowDialog, null);
                Intrinsics3.m34267g(shouldShowDialog, "shouldShowDialog");
            }
        }

        public /* synthetic */ AbstractC11789i(InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC10177a);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC10177a<Boolean> m4956a() {
            return this.shouldShowDialog;
        }

        public AbstractC11789i(InterfaceC10177a<Boolean> interfaceC10177a) {
            this.shouldShowDialog = interfaceC10177a;
        }
    }

    /* JADX INFO: renamed from: I2.G$j */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B5\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0007\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m34209d2 = {"LI2/G$j;", "", "Lkotlin/Function1;", "LI2/G$i;", "Le7/E;", "onConfigProcessed", "Lkotlin/Function0;", "dispatch", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "config", "k", "(LI2/G$i;)V", "l", "()V", "j", "g", "m", IntegerTokenConverter.CONVERTER_KEY, "()LI2/G$i;", "a", "Lkotlin/jvm/functions/Function1;", "b", "Lg5/l;", "c", "Lg5/l;", "h", "()Lg5/l;", "dialogConfigurationsLiveData", "Ljava/util/LinkedList;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/LinkedList;", "dialogsQueue", "", "e", "Z", "dialogShowingInProcess", "f", "redirectInitiated", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class j {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Function1<AbstractC11789i, Unit> onConfigProcessed;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Function1<InterfaceC10177a<Unit>, Unit> dispatch;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final RealTimeLiveData<AbstractC11789i> dialogConfigurationsLiveData;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final LinkedList<AbstractC11789i> dialogsQueue;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public boolean dialogShowingInProcess;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean redirectInitiated;

        /* JADX INFO: renamed from: I2.G$j$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractC11789i f3844i;

            /* JADX INFO: renamed from: I2.G$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/G$i;", "it", "", "a", "(LI2/G$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10910a extends Lambda implements Function1<AbstractC11789i, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AbstractC11789i f3845e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10910a(AbstractC11789i abstractC11789i) {
                    super(1);
                    this.f3845e = abstractC11789i;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(AbstractC11789i it) {
                    Intrinsics3.m34267g(it, "it");
                    return Boolean.valueOf(it.getClass() == this.f3845e.getClass());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC11789i abstractC11789i) {
                super(0);
                this.f3844i = abstractC11789i;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                j.this.onConfigProcessed.invoke(this.f3844i);
                j.this.dialogShowingInProcess = false;
                MutableCollections.m28646I(j.this.dialogsQueue, new C10910a(this.f3844i));
                if (j.this.redirectInitiated) {
                    j.this.redirectInitiated = false;
                } else {
                    j.this.m4969m();
                }
            }
        }

        /* JADX INFO: renamed from: I2.G$j$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {
            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                j.this.redirectInitiated = true;
            }
        }

        /* JADX INFO: renamed from: I2.G$j$c */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AbstractC11789i f3848i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AbstractC11789i abstractC11789i) {
                super(0);
                this.f3848i = abstractC11789i;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LinkedList linkedList = j.this.dialogsQueue;
                AbstractC11789i abstractC11789i = this.f3848i;
                if ((linkedList instanceof Collection) && linkedList.isEmpty()) {
                    j.this.dialogsQueue.add(this.f3848i);
                } else {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        if (((AbstractC11789i) it.next()).getClass() == abstractC11789i.getClass()) {
                        }
                    }
                    j.this.dialogsQueue.add(this.f3848i);
                }
                j.this.m4969m();
            }
        }

        /* JADX INFO: renamed from: I2.G$j$d */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {
            public d() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                j.this.m4969m();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public j(Function1<? super AbstractC11789i, Unit> onConfigProcessed, Function1<? super InterfaceC10177a<Unit>, Unit> dispatch) {
            Intrinsics3.m34267g(onConfigProcessed, "onConfigProcessed");
            Intrinsics3.m34267g(dispatch, "dispatch");
            this.onConfigProcessed = onConfigProcessed;
            this.dispatch = dispatch;
            this.dialogConfigurationsLiveData = new RealTimeLiveData<>();
            this.dialogsQueue = new LinkedList<>();
        }

        /* JADX INFO: renamed from: g */
        public final void m4963g(AbstractC11789i config) {
            Intrinsics3.m34267g(config, "config");
            this.dispatch.invoke(new a(config));
        }

        /* JADX INFO: renamed from: h */
        public final RealTimeLiveData<AbstractC11789i> m4964h() {
            return this.dialogConfigurationsLiveData;
        }

        /* JADX INFO: renamed from: i */
        public final AbstractC11789i m4965i() {
            Object next;
            Iterator<T> it = this.dialogsQueue.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((AbstractC11789i) next).m4956a().invoke().booleanValue());
            AbstractC11789i abstractC11789i = (AbstractC11789i) next;
            if (abstractC11789i == null) {
                return null;
            }
            this.dialogsQueue.remove(abstractC11789i);
            return abstractC11789i;
        }

        /* JADX INFO: renamed from: j */
        public final void m4966j() {
            this.dispatch.invoke(new b());
        }

        /* JADX INFO: renamed from: k */
        public final void m4967k(AbstractC11789i config) {
            Intrinsics3.m34267g(config, "config");
            this.dispatch.invoke(new c(config));
        }

        /* JADX INFO: renamed from: l */
        public final void m4968l() {
            this.dispatch.invoke(new d());
        }

        /* JADX INFO: renamed from: m */
        public final void m4969m() {
            AbstractC11789i abstractC11789iM4965i;
            if (this.dialogShowingInProcess || (abstractC11789iM4965i = m4965i()) == null) {
                return;
            }
            this.dialogShowingInProcess = true;
            this.dialogConfigurationsLiveData.postValue(abstractC11789iM4965i);
        }
    }

    /* JADX INFO: renamed from: I2.G$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LI2/G$k;", "", "LJ/l;", "httpsFilteringState", "", "showDialogOnSuccess", "<init>", "(LJ/l;Z)V", "a", "LJ/l;", "()LJ/l;", "b", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11790k {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final HttpsFilteringState httpsFilteringState;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean showDialogOnSuccess;

        public C11790k(HttpsFilteringState httpsFilteringState, boolean z9) {
            Intrinsics3.m34267g(httpsFilteringState, "httpsFilteringState");
            this.httpsFilteringState = httpsFilteringState;
            this.showDialogOnSuccess = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final HttpsFilteringState getHttpsFilteringState() {
            return this.httpsFilteringState;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShowDialogOnSuccess() {
            return this.showDialogOnSuccess;
        }
    }

    /* JADX INFO: renamed from: I2.G$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m34209d2 = {"LI2/G$l;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "LI2/G$l$a;", "LI2/G$l$b;", "LI2/G$l$c;", "LI2/G$l$d;", "LI2/G$l$e;", "LI2/G$l$f;", "LI2/G$l$g;", "LI2/G$l$h;", "LI2/G$l$i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11791l {

        /* JADX INFO: renamed from: I2.G$l$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$a;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final a f3852a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$b;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final b f3853a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$c */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$c;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final c f3854a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$d */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$d;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final d f3855a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$e */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$e;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final e f3856a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$f */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$f;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final f f3857a = new f();

            public f() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$g */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$g;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final g f3858a = new g();

            public g() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$h */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$h;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class h extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final h f3859a = new h();

            public h() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$l$i */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$l$i;", "LI2/G$l;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class i extends AbstractC11791l {

            /* JADX INFO: renamed from: a */
            public static final i f3860a = new i();

            public i() {
                super(null);
            }
        }

        public AbstractC11791l() {
        }

        public /* synthetic */ AbstractC11791l(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.G$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b#\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0015\u001a\u00020\u0004\u0012\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\"\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b \u0010%R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010\u001fR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010\u001fR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b&\u0010\u001fR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b/\u0010\u001fR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b#\u0010\u001fR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b)\u0010\u001fR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b.\u0010\u001fR\u0017\u0010\u0016\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b0\u0010\u001f¨\u00061"}, m34209d2 = {"LI2/G$n;", "", "LL0/b;", "fullFunctionalityStrategy", "", "adBlockingEnabled", "stealthModeEnabled", "annoyancesBlockingEnabled", "", "Lp1/d;", "annoyances", "dnsModuleEnabled", "firewallEnabled", "usageAccessGiven", "", "privacyUrl", "developerToolsEnabled", "adBlockingVisible", "stealthVisible", "annoyancesVisible", "dnsVisible", "firewallVisible", "trackingProtectionHighlighted", "<init>", "(LL0/b;ZZZLjava/util/List;ZZZLjava/lang/String;ZZZZZZZ)V", "a", "LL0/b;", "k", "()LL0/b;", "b", "Z", "()Z", "c", "m", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/util/List;", "()Ljava/util/List;", "f", "g", IntegerTokenConverter.CONVERTER_KEY, "h", "p", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "j", "n", "o", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11793n {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final FullFunctionalityStrategy fullFunctionalityStrategy;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean stealthModeEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean annoyancesBlockingEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final List<FilterWithMeta> annoyances;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final boolean dnsModuleEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean usageAccessGiven;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String privacyUrl;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean developerToolsEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean adBlockingVisible;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean stealthVisible;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final boolean annoyancesVisible;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final boolean dnsVisible;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final boolean firewallVisible;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final boolean trackingProtectionHighlighted;

        /* JADX WARN: Multi-variable type inference failed */
        public C11793n(FullFunctionalityStrategy fullFunctionalityStrategy, boolean z9, boolean z10, boolean z11, List<? extends FilterWithMeta> annoyances, boolean z12, boolean z13, boolean z14, String privacyUrl, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21) {
            Intrinsics3.m34267g(annoyances, "annoyances");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            this.fullFunctionalityStrategy = fullFunctionalityStrategy;
            this.adBlockingEnabled = z9;
            this.stealthModeEnabled = z10;
            this.annoyancesBlockingEnabled = z11;
            this.annoyances = annoyances;
            this.dnsModuleEnabled = z12;
            this.firewallEnabled = z13;
            this.usageAccessGiven = z14;
            this.privacyUrl = privacyUrl;
            this.developerToolsEnabled = z15;
            this.adBlockingVisible = z16;
            this.stealthVisible = z17;
            this.annoyancesVisible = z18;
            this.dnsVisible = z19;
            this.firewallVisible = z20;
            this.trackingProtectionHighlighted = z21;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAdBlockingVisible() {
            return this.adBlockingVisible;
        }

        /* JADX INFO: renamed from: c */
        public final List<FilterWithMeta> m4979c() {
            return this.annoyances;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getAnnoyancesBlockingEnabled() {
            return this.annoyancesBlockingEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getAnnoyancesVisible() {
            return this.annoyancesVisible;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getDeveloperToolsEnabled() {
            return this.developerToolsEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getDnsModuleEnabled() {
            return this.dnsModuleEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getDnsVisible() {
            return this.dnsVisible;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getFirewallVisible() {
            return this.firewallVisible;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final FullFunctionalityStrategy getFullFunctionalityStrategy() {
            return this.fullFunctionalityStrategy;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final boolean getStealthModeEnabled() {
            return this.stealthModeEnabled;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getStealthVisible() {
            return this.stealthVisible;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final boolean getTrackingProtectionHighlighted() {
            return this.trackingProtectionHighlighted;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getUsageAccessGiven() {
            return this.usageAccessGiven;
        }
    }

    /* JADX INFO: renamed from: I2.G$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"LI2/G$o;", "", "<init>", "()V", "a", "b", "LI2/G$o$a;", "LI2/G$o$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC11794o {

        /* JADX INFO: renamed from: I2.G$o$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/G$o$a;", "LI2/G$o;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC11794o {

            /* JADX INFO: renamed from: a */
            public static final a f3881a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: I2.G$o$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LI2/G$o$b;", "LI2/G$o;", "", "trialDaysBeforeExpiration", "<init>", "(Ljava/lang/Integer;)V", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC11794o {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Integer trialDaysBeforeExpiration;

            public b(Integer num) {
                super(null);
                this.trialDaysBeforeExpiration = num;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Integer getTrialDaysBeforeExpiration() {
                return this.trialDaysBeforeExpiration;
            }
        }

        public AbstractC11794o() {
        }

        public /* synthetic */ AbstractC11794o(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: I2.G$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C11795p {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3883a;

        static {
            int[] iArr = new int[WorkState.values().length];
            try {
                iArr[WorkState.CollectiveWork.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkState.OnlyAdGuardVpnWork.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3883a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.G$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C11796q extends Lambda implements InterfaceC10177a<Unit> {
        public C11796q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.pretendToApplyingChangesTaskId = null;
            C11792m c11792m = (C11792m) HomeViewModel.this.protectionConfigurationHolder.m1361a();
            AbstractC11794o trialStatus = c11792m.getTrialStatus();
            AbstractC11786f applyingChangesReason = c11792m.getApplyingChangesReason();
            AbstractC11786f.a aVar = AbstractC11786f.a.f3816a;
            if (Intrinsics3.m34262b(applyingChangesReason, aVar)) {
                return;
            }
            HomeViewModel.this.protectionConfigurationHolder.m1362b(new C11792m(c11792m.getStateInfo(), aVar, trialStatus, c11792m.getShowHomeBasicLevelText()));
            HomeViewModel.this.m4914X().postValue(HomeViewModel.this.protectionConfigurationHolder);
        }
    }

    /* JADX INFO: renamed from: I2.G$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11797r extends Lambda implements InterfaceC10177a<Boolean> {
        public C11797r() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(!HomeViewModel.this.uiSettingsManager.mo32956B3() && HomeViewModel.this.m4895J());
        }
    }

    /* JADX INFO: renamed from: I2.G$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C11798s extends Lambda implements InterfaceC10177a<Boolean> {
        public C11798s() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(!HomeViewModel.this.uiSettingsManager.mo32956B3() && HomeViewModel.this.m4895J());
        }
    }

    /* JADX INFO: renamed from: I2.G$t */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class t extends Lambda implements InterfaceC10177a<Boolean> {
        public t() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(!HomeViewModel.this.uiSettingsManager.mo33005l0() && HomeViewModel.this.m4895J());
        }
    }

    /* JADX INFO: renamed from: I2.G$u */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class u extends Lambda implements InterfaceC10177a<Boolean> {
        public u() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(!HomeViewModel.this.uiSettingsManager.mo33005l0() && HomeViewModel.this.m4895J());
        }
    }

    /* JADX INFO: renamed from: I2.G$v */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Card f3890i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(Card card) {
            super(0);
            this.f3890i = card;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.uiSettingsManager.mo32963H0(_Collections.m28175I0(HomeViewModel.this.uiSettingsManager.mo33023z1(), this.f3890i));
            HomeViewModel.this.m4928o0(100L);
        }
    }

    /* JADX INFO: renamed from: I2.G$w */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PlusStateChanged f3892i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(PlusStateChanged plusStateChanged) {
            super(0);
            this.f3892i = plusStateChanged;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C11792m c11792m = (C11792m) HomeViewModel.this.protectionConfigurationHolder.m1361a();
            HomeViewModel.this.protectionConfigurationHolder.m1362b(new C11792m(c11792m.getStateInfo(), c11792m.getApplyingChangesReason(), HomeViewModel.this.m4918b0(this.f3892i.getNew()), !PlusStateExtensions.m7806a(this.f3892i.getNew()) && HomeViewModel.this.m4935w0()));
            HomeViewModel.this.m4914X().postValue(HomeViewModel.this.protectionConfigurationHolder);
        }
    }

    /* JADX INFO: renamed from: I2.G$x */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StateInfo f3893e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeViewModel f3894i;

        /* JADX INFO: renamed from: I2.G$x$a */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeViewModel f3895e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeViewModel homeViewModel) {
                super(0);
                this.f3895e = homeViewModel;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(((C11792m) this.f3895e.protectionConfigurationHolder.m1361a()).getStateInfo().getState() == StateInfo.d.Started && !this.f3895e.m4915Y() && this.f3895e.m4895J());
            }
        }

        /* JADX INFO: renamed from: I2.G$x$b */
        /* JADX INFO: compiled from: HomeViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f3896a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Restarting.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f3896a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(StateInfo stateInfo, HomeViewModel homeViewModel) {
            super(0);
            this.f3893e = stateInfo;
            this.f3894i = homeViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.f3740R.info("The protection state info received: " + this.f3893e);
            Holder holder = this.f3894i.protectionConfigurationHolder;
            StateInfo stateInfo = this.f3893e;
            holder.m1362b(new C11792m(stateInfo, b.f3896a[stateInfo.getState().ordinal()] == 1 ? AbstractC11786f.c.f3819a : AbstractC11786f.a.f3816a, ((C11792m) this.f3894i.protectionConfigurationHolder.m1361a()).getTrialStatus(), ((C11792m) this.f3894i.protectionConfigurationHolder.m1361a()).getShowHomeBasicLevelText()));
            this.f3894i.getQueueDialogsHandler().m4967k(new AbstractC11789i.c(new a(this.f3894i)));
            this.f3894i.m4914X().postValue(this.f3894i.protectionConfigurationHolder);
        }
    }

    /* JADX INFO: renamed from: I2.G$y */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StorageChanged f3897e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeViewModel f3898i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(StorageChanged storageChanged, HomeViewModel homeViewModel) {
            super(0);
            this.f3897e = storageChanged;
            this.f3898i = homeViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f3897e.getStorageKey() == StorageKey2.ShownHomeStoryCards) {
                this.f3898i.m4927n0();
            }
        }
    }

    /* JADX INFO: renamed from: I2.G$z */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class z extends Lambda implements InterfaceC10177a<Unit> {
        public z() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HomeViewModel.this.m4897K();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel(StatisticsManager statisticsManager, UiSettingsManager uiSettingsManager, HomeStoryCardsManager homeStoryCardsManager, PlusManager plusManager, IntegrationManager integrationManager, HttpsFilteringManager httpsFilteringManager, ProtectionManager protectionManager, DnsFilteringManager dnsFilteringManager, FilteringManager filteringManager, SettingsManager settingsManager, FirewallManager firewallManager, ProcessManager processManager, NotificationManager notificationManager, AndroidPermissionManager androidPermissionManager, DistributionManager distributionManager, Bus bus, Links links, UpdateManager2 updateManager, ExperimentManager experimentManager, HomeBasicLevelExperiment homeBasicLevelExperiment, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(homeStoryCardsManager, "homeStoryCardsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(updateManager, "updateManager");
        Intrinsics3.m34267g(experimentManager, "experimentManager");
        Intrinsics3.m34267g(homeBasicLevelExperiment, "homeBasicLevelExperiment");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.statisticsManager = statisticsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.homeStoryCardsManager = homeStoryCardsManager;
        this.plusManager = plusManager;
        this.integrationManager = integrationManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.protectionManager = protectionManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.filteringManager = filteringManager;
        this.settingsManager = settingsManager;
        this.firewallManager = firewallManager;
        this.processManager = processManager;
        this.notificationManager = notificationManager;
        this.androidPermissionManager = androidPermissionManager;
        this.distributionManager = distributionManager;
        this.bus = bus;
        this.links = links;
        this.updateManager = updateManager;
        this.experimentManager = experimentManager;
        this.homeBasicLevelExperiment = homeBasicLevelExperiment;
        this.threading = threading;
        this.protectionIconsConfigurationLiveData = new RealTimeLiveData<>();
        this.integrationStateLiveData = new RealTimeLiveData<>();
        this.cardViewConfigurationLiveData = new RealTimeLiveData<>();
        this.protectionConfigurationLiveData = new RealTimeLiveData<>();
        this.httpsFilteringStateLiveData = new RealTimeLiveData<>();
        this.applicationUpdateLiveData = new RealTimeLiveData<>();
        this.singleThreadForDialog = threading.mo34954b("home-dialog");
        this.queueDialogsHandler = new j(new I(this), new Function0());
        this.integrationStateHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("home_view_model");
        this.cardConfigurationHolder = new Holder<>(Collections4.m28624m());
        this.homeCardsComposer = new HomeCardsComposer();
        this.protectionConfigurationHolder = new Holder<>(new C11792m(new StateInfo(StateInfo.d.Stopped), AbstractC11786f.a.f3816a, m4918b0(plusManager.mo7015cb()), false, 8, null));
        this.singleThreadForStatistics = threading.mo34954b("home-statistics");
        this.singleThreadForProtectionIcons = threading.mo34954b("home-protection-icon");
        this.singleThreadForProtectionConfiguration = threading.mo34954b("home-protection-state");
        this.singleThreadForHttpsFilteringState = threading.mo34954b("home-https-filtering");
        this.singleThreadForApplicationUpdate = threading.mo34954b("home-app-update");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PlusStateChanged.class), false, false, true, new C11781a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(StateInfo.class), false, true, true, new C11782b(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(IntegrationManager.c.class), false, true, true, new C11783c(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new C11784d(this)));
        f3740R.info("Home View Model is initialized");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final void m4861g0(IntegrationManager.c event) {
        m4930r0();
        this.bus.mo35004d(Reflection.m34216b(event.getClass()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final void m4863h0(PlusStateChanged event) {
        this.singleThreadForProtectionConfiguration.mo34931d(new w(event));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m4865i0(StateInfo stateInfo) {
        this.singleThread.mo34931d(new x(stateInfo, this));
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ void m4873p0(HomeViewModel homeViewModel, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        homeViewModel.m4928o0(j10);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m4884A0(boolean value) {
        this.singleThreadForProtectionIcons.mo34931d(new N(value));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m4885B0(boolean value) {
        this.singleThreadForProtectionIcons.mo34931d(new O(value));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m4886C0(boolean enabled) {
        this.singleThreadForHttpsFilteringState.mo34931d(new P(enabled));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m4887D0(boolean value) {
        this.uiSettingsManager.mo32986X6(value);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m4888E0(boolean value) {
        this.uiSettingsManager.mo33001ha(value);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m4889F0(boolean value) {
        this.uiSettingsManager.mo33018t5(value);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m4890G0(PauseDuration duration) {
        Intrinsics3.m34267g(duration, "duration");
        this.settingsManager.mo14243F0(duration);
    }

    /* JADX INFO: renamed from: H */
    public final void m4891H() {
        this.uiSettingsManager.mo32997db(true);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m4892H0(boolean z9) {
        this.settingsManager.mo14273e6(z9);
    }

    /* JADX INFO: renamed from: I */
    public final Holder<C11792m> m4893I() {
        this.protectionConfigurationHolder.m1362b(new C11792m(this.protectionManager.m11330s0(), AbstractC11786f.a.f3816a, m4918b0(this.plusManager.mo7015cb()), !PlusStateExtensions.m7806a(this.plusManager.mo7015cb()) && m4935w0()));
        return this.protectionConfigurationHolder;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m4894I0(boolean value) {
        this.singleThreadForProtectionIcons.mo34931d(new Q(value));
    }

    /* JADX INFO: renamed from: J */
    public final boolean m4895J() {
        PlusState plusStateM4911U = m4911U();
        return (this.uiSettingsManager.mo32988Y0() || PlusStateExtensions.m7806a(plusStateM4911U)) && ((!(plusStateM4911U instanceof PlusState.ExpiredLicense) && !(plusStateM4911U instanceof PlusState.ExpiredTrial)) || this.uiSettingsManager.mo32987Y());
    }

    /* JADX INFO: renamed from: J0 */
    public final void m4896J0(Card card) {
        Intrinsics3.m34267g(card, "card");
        this.singleThread.mo34931d(new R(card));
    }

    /* JADX INFO: renamed from: K */
    public final void m4897K() {
        this.singleThread.mo34931d(new C11796q());
    }

    /* JADX INFO: renamed from: K0 */
    public final void m4898K0() {
        this.singleThread.mo34931d(new S());
    }

    /* JADX INFO: renamed from: L */
    public final RealTimeLiveData<C11785e> m4899L() {
        return this.applicationUpdateLiveData;
    }

    /* JADX INFO: renamed from: L0 */
    public final void m4900L0() {
        ProtectionStarter.a.m11396a(this.protectionManager, null, 1, null);
    }

    /* JADX INFO: renamed from: M */
    public final RealTimeLiveData<Holder<List<AbstractC11787g>>> m4901M() {
        return this.cardViewConfigurationLiveData;
    }

    /* JADX INFO: renamed from: M0 */
    public final void m4902M0() {
        this.protectionManager.m11307d1();
    }

    /* JADX INFO: renamed from: N */
    public final long m4903N(AbstractC11786f.b.a aVar) {
        if ((aVar instanceof AbstractC11786f.b.a.C10906a) || (aVar instanceof AbstractC11786f.b.a.C10907b) || (aVar instanceof AbstractC11786f.b.a.c) || (aVar instanceof AbstractC11786f.b.a.e)) {
            return 10000L;
        }
        if (aVar instanceof AbstractC11786f.b.a.d) {
            return 1000L;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: N0 */
    public final UnlockButtonVariant m4904N0(PlusState plusState) {
        ExtTrialInfo extTrialInfo;
        return ((plusState instanceof PlusState.Free) && (extTrialInfo = ((PlusState.Free) plusState).getExtTrialInfo()) != null && Intrinsics3.m34262b(extTrialInfo.getAvailable(), Boolean.TRUE)) ? UnlockButtonVariant.Trial : UnlockButtonVariant.Buy;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m4905O() {
        return this.uiSettingsManager.mo32959E0();
    }

    /* JADX INFO: renamed from: P */
    public final boolean m4906P() {
        return this.uiSettingsManager.mo32987Y();
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m4907Q() {
        return this.uiSettingsManager.mo32998e0();
    }

    /* JADX INFO: renamed from: R */
    public final RealTimeLiveData<C11790k> m4908R() {
        return this.httpsFilteringStateLiveData;
    }

    /* JADX INFO: renamed from: S */
    public final AbstractC11791l m4909S() {
        AbstractC11791l abstractC11791l;
        IntegrationInfo integrationInfoM35323d5 = this.integrationManager.m35323d5();
        if ((integrationInfoM35323d5 instanceof IntegrationInfo.b) || (integrationInfoM35323d5 instanceof IntegrationInfo.a) || (integrationInfoM35323d5 instanceof IntegrationInfo.c) || (integrationInfoM35323d5 instanceof IntegrationInfo.e) || (integrationInfoM35323d5 instanceof IntegrationInfo.f) || (integrationInfoM35323d5 instanceof IntegrationInfo.g)) {
            abstractC11791l = AbstractC11791l.a.f3852a;
        } else if (integrationInfoM35323d5 instanceof IntegrationInfo.h) {
            if (this.uiSettingsManager.mo32956B3()) {
                abstractC11791l = AbstractC11791l.a.f3852a;
            } else {
                this.queueDialogsHandler.m4967k(new AbstractC11789i.a.b(new C11797r()));
                abstractC11791l = AbstractC11791l.c.f3854a;
            }
        } else if (integrationInfoM35323d5 instanceof IntegrationInfo.i) {
            if (this.uiSettingsManager.mo32956B3()) {
                abstractC11791l = AbstractC11791l.a.f3852a;
            } else {
                this.queueDialogsHandler.m4967k(new AbstractC11789i.a.C10909a(new C11798s()));
                abstractC11791l = AbstractC11791l.b.f3853a;
            }
        } else {
            if (!(integrationInfoM35323d5 instanceof IntegrationInfo.d)) {
                throw new NoWhenBranchMatchedException();
            }
            ProtectionFunctionalityState protectionFunctionalityStateMo35325u8 = this.integrationManager.mo35325u8();
            WorkState workState = protectionFunctionalityStateMo35325u8 != null ? protectionFunctionalityStateMo35325u8.getWorkState() : null;
            int i10 = workState == null ? -1 : C11795p.f3883a[workState.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    abstractC11791l = AbstractC11791l.f.f3857a;
                } else if (this.uiSettingsManager.mo33005l0()) {
                    abstractC11791l = AbstractC11791l.h.f3859a;
                } else {
                    this.queueDialogsHandler.m4967k(new AbstractC11789i.a.c(new u()));
                    abstractC11791l = AbstractC11791l.e.f3856a;
                }
            } else if (this.uiSettingsManager.mo33005l0()) {
                abstractC11791l = AbstractC11791l.g.f3858a;
            } else {
                this.queueDialogsHandler.m4967k(new AbstractC11789i.a.c(new t()));
                abstractC11791l = AbstractC11791l.d.f3855a;
            }
        }
        return (!this.settingsManager.mo14282kb() || this.distributionManager.mo39726b()) ? AbstractC11791l.i.f3860a : abstractC11791l;
    }

    /* JADX INFO: renamed from: T */
    public final RealTimeLiveData<OptionalHolder<AbstractC11791l>> m4910T() {
        return this.integrationStateLiveData;
    }

    /* JADX INFO: renamed from: U */
    public final PlusState m4911U() {
        PlusState plusStateMo7015cb = this.plusManager.mo7015cb();
        if (!(!Intrinsics3.m34262b(plusStateMo7015cb, PlusState.t.f7274e))) {
            plusStateMo7015cb = null;
        }
        return plusStateMo7015cb == null ? PlusManager.b.m7019a(this.plusManager, null, null, 3, null) : plusStateMo7015cb;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m4912V() {
        return !this.distributionManager.mo39728d();
    }

    /* JADX INFO: renamed from: W */
    public final boolean m4913W() {
        return this.uiSettingsManager.mo32988Y0();
    }

    /* JADX INFO: renamed from: X */
    public final RealTimeLiveData<Holder<C11792m>> m4914X() {
        return this.protectionConfigurationLiveData;
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m4915Y() {
        return this.settingsManager.mo14275g2();
    }

    /* JADX INFO: renamed from: Z */
    public final RealTimeLiveData<C11793n> m4916Z() {
        return this.protectionIconsConfigurationLiveData;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final j getQueueDialogsHandler() {
        return this.queueDialogsHandler;
    }

    /* JADX INFO: renamed from: b0 */
    public final AbstractC11794o m4918b0(PlusState plusState) {
        if (plusState instanceof PlusState.Trial) {
            return new AbstractC11794o.b(TimeCalculator.f6678a.m7715b(((PlusState.Trial) plusState).getExpirationDate()));
        }
        if (plusState instanceof PlusState.CachedTrial) {
            return new AbstractC11794o.b(TimeCalculator.f6678a.m7715b(((PlusState.CachedTrial) plusState).getExpirationDate()));
        }
        if ((plusState instanceof PlusState.a) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.d) || (plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.t)) {
            return AbstractC11794o.a.f3881a;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m4919c0(Card card) {
        Intrinsics3.m34267g(card, "card");
        this.singleThread.mo34931d(new v(card));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m4920d0() {
        this.uiSettingsManager.mo32983W9();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m4921e0() {
        this.uiSettingsManager.mo33000h9(false);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m4922f0(AbstractC11789i config) {
        if (config instanceof AbstractC11789i.d) {
            m4920d0();
            return;
        }
        if (config instanceof AbstractC11789i.c) {
            m4892H0(true);
            return;
        }
        if (config instanceof AbstractC11789i.a.c) {
            m4888E0(true);
            return;
        }
        if (config instanceof AbstractC11789i.a.C10909a) {
            m4887D0(true);
        } else if (config instanceof AbstractC11789i.a.b) {
            m4887D0(true);
        } else if (config instanceof AbstractC11789i.b) {
            m4889F0(true);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m4923j0(StorageChanged event) {
        this.singleThread.mo34931d(new y(event, this));
    }

    /* JADX INFO: renamed from: k0 */
    public final void m4924k0() {
        if (m4912V()) {
            this.protectionManager.m11285K0();
        } else {
            f3740R.info("The protection pause is disabled by distribution settings, ignoring the request");
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m4925l0(AbstractC11786f.b.a reason) {
        StateInfo stateInfo = this.protectionConfigurationHolder.m1361a().getStateInfo();
        AbstractC11794o trialStatus = this.protectionConfigurationHolder.m1361a().getTrialStatus();
        if (stateInfo.getState() != StateInfo.d.Started) {
            return;
        }
        this.protectionConfigurationHolder.m1362b(new C11792m(stateInfo, new AbstractC11786f.b(reason), trialStatus, this.protectionConfigurationHolder.m1361a().getShowHomeBasicLevelText()));
        this.protectionConfigurationLiveData.postValue(this.protectionConfigurationHolder);
        ScheduledWork scheduledWork = this.pretendToApplyingChangesTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        this.pretendToApplyingChangesTaskId = this.threading.getBackground().mo34930a(m4903N(reason), new z());
    }

    /* JADX INFO: renamed from: m0 */
    public final void m4926m0() {
        this.singleThreadForApplicationUpdate.mo34931d(new A());
    }

    /* JADX INFO: renamed from: n0 */
    public final void m4927n0() {
        DatePeriod datePeriodMo32960F2 = this.uiSettingsManager.mo32960F2();
        List<SimplifiedConnectionStatistics> listM16128I = this.statisticsManager.m16128I(DatePeriodExtensions.m28734b(datePeriodMo32960F2));
        Iterator<T> it = listM16128I.iterator();
        long blockedAds = 0;
        while (it.hasNext()) {
            blockedAds += ((SimplifiedConnectionStatistics) it.next()).getBlockedAds();
        }
        Iterator<T> it2 = listM16128I.iterator();
        long blockedTrackers = 0;
        while (it2.hasNext()) {
            blockedTrackers += ((SimplifiedConnectionStatistics) it2.next()).getBlockedTrackers();
        }
        Iterator<T> it3 = listM16128I.iterator();
        long bytesSaved = 0;
        while (it3.hasNext()) {
            bytesSaved += ((SimplifiedConnectionStatistics) it3.next()).getBytesSaved();
        }
        PlusState plusStateMo7015cb = this.plusManager.mo7015cb();
        HttpsFilteringState httpsFilteringStateMo6546B4 = m4907Q() ^ true ? this.httpsFilteringManager.mo6546B4() : null;
        boolean z9 = this.uiSettingsManager.mo33014r3() && !this.androidPermissionManager.mo35462b();
        boolean zM34262b = Intrinsics3.m34262b(PlusStateExtensions.m7807b(plusStateMo7015cb), FullFunctionalityStrategy.a.f6265b);
        UnlockButtonVariant unlockButtonVariantM4904N0 = m4904N0(plusStateMo7015cb);
        boolean zMo32977Q2 = this.uiSettingsManager.mo32977Q2();
        HomeCardsComposer.d dVar = new HomeCardsComposer.d(datePeriodMo32960F2, blockedAds, blockedTrackers, bytesSaved);
        List<Card> listMo33023z1 = this.uiSettingsManager.mo33023z1();
        List<Card> listMo32968K = this.uiSettingsManager.mo32968K();
        HomeCardsComposer.c cVarM7821c = this.homeCardsComposer.m7821c(new HomeCardsComposer.b(httpsFilteringStateMo6546B4, z9, zM34262b, unlockButtonVariantM4904N0, zMo32977Q2, dVar, listMo33023z1, listMo32968K != null ? _Collections.m28202d1(listMo32968K) : null, _Collections.m28202d1(this.homeStoryCardsManager.mo4506b())));
        if (!Intrinsics3.m34262b(cVarM7821c.m7835c(), this.uiSettingsManager.mo33023z1())) {
            this.uiSettingsManager.mo32963H0(cVarM7821c.m7835c());
        }
        List<? extends Card> listM28194Z0 = _Collections.m28194Z0(cVarM7821c.m7833a());
        if (!Intrinsics3.m34262b(this.uiSettingsManager.mo32968K(), listM28194Z0)) {
            this.uiSettingsManager.mo33016s2(listM28194Z0);
        }
        this.cardConfigurationHolder.m1362b(cVarM7821c.m7834b());
        this.cardViewConfigurationLiveData.postValue(this.cardConfigurationHolder);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m4928o0(long delay) {
        this.singleThread.mo34931d(new B(delay));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        ScheduledWork scheduledWork = this.pretendToApplyingChangesTaskId;
        if (scheduledWork != null) {
            scheduledWork.cancel();
        }
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m4929q0(boolean showDialogOnSuccess) {
        this.singleThreadForHttpsFilteringState.mo34931d(new C(showDialogOnSuccess));
    }

    /* JADX INFO: renamed from: r0 */
    public final void m4930r0() {
        this.singleThreadForStatistics.mo34931d(new D());
    }

    /* JADX INFO: renamed from: s0 */
    public final void m4931s0() {
        this.singleThreadForDialog.mo34931d(new E());
    }

    /* JADX INFO: renamed from: t0 */
    public final void m4932t0() {
        this.singleThreadForProtectionConfiguration.mo34931d(new F());
    }

    /* JADX INFO: renamed from: u0 */
    public final void m4933u0(EventRefererPage currentPage) {
        Intrinsics3.m34267g(currentPage, "currentPage");
        this.singleThreadForProtectionIcons.mo34931d(new G(currentPage));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m4934v0() {
        this.singleThreadForDialog.mo34931d(new H());
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m4935w0() {
        ProductExperimentVariant productExperimentVariantM7161e = this.experimentManager.m7161e(this.homeBasicLevelExperiment.getExperimentName());
        if (productExperimentVariantM7161e == null) {
            productExperimentVariantM7161e = this.homeBasicLevelExperiment.getDefaultVariant();
        }
        return Intrinsics3.m34262b(productExperimentVariantM7161e, HomeBasicLevelExperiment.INSTANCE.m617a());
    }

    /* JADX INFO: renamed from: x0 */
    public final void m4936x0(boolean value) {
        this.singleThreadForProtectionIcons.mo34931d(new K(value));
    }

    /* JADX INFO: renamed from: y0 */
    public final void m4937y0(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        this.singleThreadForProtectionIcons.mo34931d(new L(filterIds));
    }

    /* JADX INFO: renamed from: z0 */
    public final void m4938z0(boolean value) {
        this.singleThreadForProtectionIcons.mo34931d(new M(value));
    }

    /* JADX INFO: renamed from: I2.G$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: HomeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/G$m;", "", "LT0/i;", "stateInfo", "LI2/G$f;", "applyingChangesReason", "LI2/G$o;", "trialStatus", "", "showHomeBasicLevelText", "<init>", "(LT0/i;LI2/G$f;LI2/G$o;Z)V", "a", "LT0/i;", "c", "()LT0/i;", "b", "LI2/G$f;", "()LI2/G$f;", "LI2/G$o;", DateTokenConverter.CONVERTER_KEY, "()LI2/G$o;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C11792m {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final StateInfo stateInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final AbstractC11786f applyingChangesReason;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final AbstractC11794o trialStatus;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean showHomeBasicLevelText;

        public C11792m(StateInfo stateInfo, AbstractC11786f applyingChangesReason, AbstractC11794o trialStatus, boolean z9) {
            Intrinsics3.m34267g(stateInfo, "stateInfo");
            Intrinsics3.m34267g(applyingChangesReason, "applyingChangesReason");
            Intrinsics3.m34267g(trialStatus, "trialStatus");
            this.stateInfo = stateInfo;
            this.applyingChangesReason = applyingChangesReason;
            this.trialStatus = trialStatus;
            this.showHomeBasicLevelText = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AbstractC11786f getApplyingChangesReason() {
            return this.applyingChangesReason;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getShowHomeBasicLevelText() {
            return this.showHomeBasicLevelText;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final StateInfo getStateInfo() {
            return this.stateInfo;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final AbstractC11794o getTrialStatus() {
            return this.trialStatus;
        }

        public /* synthetic */ C11792m(StateInfo stateInfo, AbstractC11786f abstractC11786f, AbstractC11794o abstractC11794o, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(stateInfo, abstractC11786f, abstractC11794o, (i10 & 8) != 0 ? false : z9);
        }
    }
}
