package p213V2;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.proxy.DefaultFilteringSettings;
import com.adguard.corelibs.proxy.ProxyUtils;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.filter.NativeFilterRule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p026C5.Holder;
import p032D1.Links;
import p060G.FilteringLogEventDuplicate;
import p060G.FilteringLogEventFilter;
import p060G.FilteringLogEvents;
import p060G.FilteringLogManager;
import p060G.FilteringLogUpdatedEvent;
import p094J3.EventsManager;
import p126M5.UiStateViewModel;
import p129M8.Sequence2;
import p129M8._Sequences;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p223W2.AppsAndCompaniesStatisticsAssistant;
import p262a1.SettingsManager;
import p288c1.StatisticsManager;
import p315e.C7989e;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p332f5.DataModelUiAdapter;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7._Collections;
import p348h.AppsProvider;
import p348h.ManagedAppsProvider;
import p406m2.RequestDetailsExtensions;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.ThrottleDebouncer;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p461r2.SearchQueryNormalization;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p493u1.SystemLocaleChangeReceiver;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V2.l, reason: use source file name */
/* JADX INFO: compiled from: RecentActivityViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000°\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ¡\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\b|~\u0080\u0001\u0083\u0001\u0086\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001dJ\u0015\u0010!\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0017¢\u0006\u0004\b&\u0010\u001dJ\u0019\u0010(\u001a\u00020\u00172\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00172\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020\u00172\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00172\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00172\u0006\u0010,\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0017H\u0002¢\u0006\u0004\b5\u0010\u001dJ\u0017\u00107\u001a\u00020\u00172\u0006\u0010,\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u00172\u0006\u0010,\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\u0004\u0018\u00010#2\u0006\u0010,\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J)\u0010C\u001a\u00020\u00172\u0018\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020<0@0?H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0017H\u0002¢\u0006\u0004\bE\u0010\u001dJ\u000f\u0010F\u001a\u00020\u0017H\u0002¢\u0006\u0004\bF\u0010\u001dJE\u0010J\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H`I2\u0018\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020<0@0?H\u0002¢\u0006\u0004\bJ\u0010KJ7\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020<0@0L*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020<0@0LH\u0002¢\u0006\u0004\bM\u0010NJI\u0010T\u001a\u00020S2\u0006\u0010O\u001a\u00020#2\"\u0010P\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H`I2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020#0QH\u0002¢\u0006\u0004\bT\u0010UJ%\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020V2\b\u0010'\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\bW\u0010XJg\u0010[\u001a\u00020S2\u0006\u0010,\u001a\u00020<2\u0006\u0010Y\u001a\u00020#2\"\u0010Z\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#`I2\"\u0010P\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H`IH\u0002¢\u0006\u0004\b[\u0010\\JE\u0010]\u001a\u0004\u0018\u00010S2\u0006\u0010,\u001a\u00020<2\u0006\u0010Y\u001a\u00020#2\"\u0010P\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H`IH\u0002¢\u0006\u0004\b]\u0010^J#\u0010_\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010@*\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b_\u0010`J\u001d\u0010a\u001a\u00020S*\u0004\u0018\u00010#2\u0006\u0010Y\u001a\u00020#H\u0002¢\u0006\u0004\ba\u0010bJ\u0013\u0010e\u001a\u00020d*\u00020cH\u0002¢\u0006\u0004\be\u0010fJ\u0013\u0010h\u001a\u00020d*\u00020gH\u0002¢\u0006\u0004\bh\u0010iJ#\u0010m\u001a\u00020l*\u00020<2\u0006\u0010j\u001a\u00020A2\u0006\u0010k\u001a\u00020SH\u0002¢\u0006\u0004\bm\u0010nJ\u001d\u0010p\u001a\u00020S*\u0004\u0018\u00010o2\u0006\u0010Y\u001a\u00020#H\u0002¢\u0006\u0004\bp\u0010qJ#\u0010t\u001a\u00020S*\n\u0012\u0004\u0012\u00020s\u0018\u00010r2\u0006\u0010Y\u001a\u00020#H\u0002¢\u0006\u0004\bt\u0010uJ/\u0010x\u001a\u00020S*\u0016\u0012\u0004\u0012\u00020w\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0?\u0018\u00010v2\u0006\u0010Y\u001a\u00020#H\u0002¢\u0006\u0004\bx\u0010yR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R0\u0010\u0085\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020<0@0?0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R:\u0010\u0087\u0001\u001a%\u0012 \u0012\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020H`I0\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0084\u0001R9\u0010\u0088\u0001\u001a%\u0012 \u0012\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0Gj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#`I0\u0082\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001a\u0010\u0084\u0001R%\u0010\u008b\u0001\u001a\u0011\u0012\r\u0012\u000b \u0089\u0001*\u0004\u0018\u00010#0#0Q8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u008a\u0001R\u0018\u0010\u008f\u0001\u001a\u00030\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0018\u0010\u0093\u0001\u001a\u00030\u0090\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001b\u0010\u009a\u0001\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R+\u0010 \u0001\u001a\u0016\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u0001j\n\u0012\u0005\u0012\u00030\u009c\u0001`\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001¨\u0006¢\u0001"}, m34209d2 = {"LV2/l;", "LM5/b;", "LV2/l$g;", "LD1/h;", "links", "Lc1/n;", "statisticsManager", "LG/n;", "filteringLogManager", "Lh/d;", "appsProvider", "La1/a;", "settingsManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LD1/h;Lc1/n;LG/n;Lh/d;La1/a;Lm3/e;LJ3/t;Lm3/N;)V", "previousConfiguration", "configuration", "Le7/E;", "l", "(LV2/l$g;LV2/l$g;)V", "k", "()LV2/l$g;", "onCleared", "()V", "M", "Landroid/net/Uri;", "uri", "T", "(Landroid/net/Uri;)V", "", "W", "()Ljava/lang/String;", "N", "searchQuery", "l0", "(Ljava/lang/String;)V", "m0", "LG/o;", NotificationCompat.CATEGORY_EVENT, "e0", "(LG/o;)V", "Lh/d$e;", "b0", "(Lh/d$e;)V", "Lu1/f$b;", "f0", "(Lu1/f$b;)V", "h0", "LG/n$f;", "c0", "(LG/n$f;)V", "LG/n$d;", "d0", "(LG/n$d;)V", "LG/h;", "X", "(LG/h;)Ljava/lang/String;", "", "Le7/n;", "", "events", "i0", "(Ljava/util/List;)V", "k0", "j0", "Ljava/util/HashMap;", "Lt1/c;", "Lkotlin/collections/HashMap;", "g0", "(Ljava/util/List;)Ljava/util/HashMap;", "LM8/h;", "S", "(LM8/h;)LM8/h;", "domain", "companies", "", "filterCompanies", "", "a0", "(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Set;)Z", "Lkotlin/Function1;", "V", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "query", "packageNamesToLabels", "Y", "(LG/h;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)Z", "Z", "(LG/h;Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/Boolean;", "U", "(Ljava/lang/String;)Le7/n;", "O", "(Ljava/lang/String;Ljava/lang/String;)Z", "LG/h$o;", "LV2/l$j;", "p0", "(LG/h$o;)LV2/l$j;", "LG/h$k;", "o0", "(LG/h$k;)LV2/l$j;", "id", "highContrastTheme", "LV2/l$i;", "n0", "(LG/h;JZ)LV2/l$i;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "P", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;Ljava/lang/String;)Z", "", "Lcom/adguard/filter/NativeFilterRule;", "R", "([Lcom/adguard/filter/NativeFilterRule;Ljava/lang/String;)Z", "", "", "Q", "(Ljava/util/Map;Ljava/lang/String;)Z", "e", "LG/n;", "f", "Lh/d;", "g", "La1/a;", "h", "Lm3/e;", "LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "LC5/a;", "eventsHolder", "j", "companiesHolder", "packageNamesToLabelsHolder", "kotlin.jvm.PlatformType", "Ljava/util/Set;", "injectionHosts", "LW2/c;", "m", "LW2/c;", "assistant", "Lm3/L;", "n", "Lm3/L;", "companiesUpdateSingleThread", "Lm3/O;", "o", "Lm3/O;", "recyclerUpdates", "p", "Ljava/lang/String;", "currentSearchQuery", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "q", "Ljava/util/ArrayList;", "subscriptions", "r", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RecentActivityViewModel extends UiStateViewModel<Configuration> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final AppsProvider appsProvider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Holder<List<Tuples<Long, FilteringLogEvents>>> eventsHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Holder<HashMap<String, Company>> companiesHolder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Holder<HashMap<String, String>> packageNamesToLabelsHolder;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Set<String> injectionHosts;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final AppsAndCompaniesStatisticsAssistant assistant;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor companiesUpdateSingleThread;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ThrottleDebouncer recyclerUpdates;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String currentSearchQuery;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: V2.l$a */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<FilteringLogUpdatedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, RecentActivityViewModel.class, "onFilteringLogUpdated", "onFilteringLogUpdated(Lcom/adguard/android/management/filteringlog/FilteringLogUpdatedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12485b(FilteringLogUpdatedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RecentActivityViewModel) this.receiver).m12472e0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilteringLogUpdatedEvent filteringLogUpdatedEvent) {
            m12485b(filteringLogUpdatedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.l$b */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<AppsProvider.e, Unit> {
        public b(Object obj) {
            super(1, obj, RecentActivityViewModel.class, "onAppsListChangedEvent", "onAppsListChangedEvent(Lcom/adguard/android/management/AppsProvider$AppsListChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12486b(AppsProvider.e p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RecentActivityViewModel) this.receiver).m12469b0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppsProvider.e eVar) {
            m12486b(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.l$c */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<SystemLocaleChangeReceiver.SystemLocaleChangedEvent, Unit> {
        public c(Object obj) {
            super(1, obj, RecentActivityViewModel.class, "onSystemLocaleChangedEvent", "onSystemLocaleChangedEvent(Lcom/adguard/android/receiver/SystemLocaleChangeReceiver$SystemLocaleChangedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12487b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RecentActivityViewModel) this.receiver).m12439f0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SystemLocaleChangeReceiver.SystemLocaleChangedEvent systemLocaleChangedEvent) {
            m12487b(systemLocaleChangedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.l$d */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<FilteringLogManager.f, Unit> {
        public d(Object obj) {
            super(1, obj, RecentActivityViewModel.class, "onExportProgress", "onExportProgress(Lcom/adguard/android/management/filteringlog/FilteringLogManager$ExportProgressEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12488b(FilteringLogManager.f p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RecentActivityViewModel) this.receiver).m12470c0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilteringLogManager.f fVar) {
            m12488b(fVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.l$e */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<FilteringLogManager.d, Unit> {
        public e(Object obj) {
            super(1, obj, RecentActivityViewModel.class, "onExportResult", "onExportResult(Lcom/adguard/android/management/filteringlog/FilteringLogManager$ExportEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m12489b(FilteringLogManager.d p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((RecentActivityViewModel) this.receiver).m12471d0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FilteringLogManager.d dVar) {
            m12489b(dVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: V2.l$g, reason: from toString */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ4\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m34209d2 = {"LV2/l$g;", "LM5/b$a;", "", "LV2/l$i;", "eventsToShow", "LV2/l$h;", "exportState", "", "filtersCustomized", "<init>", "(Ljava/util/List;LV2/l$h;Z)V", "a", "(Ljava/util/List;LV2/l$h;Z)LV2/l$g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "setEventsToShow", "(Ljava/util/List;)V", "b", "LV2/l$h;", DateTokenConverter.CONVERTER_KEY, "()LV2/l$h;", "setExportState", "(LV2/l$h;)V", "Z", "e", "()Z", "setFiltersCustomized", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration implements UiStateViewModel.a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public List<FilteringLogToShow> eventsToShow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public h exportState;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public boolean filtersCustomized;

        public Configuration() {
            this(null, null, false, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Configuration m12490b(Configuration configuration, List list, h hVar, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = configuration.eventsToShow;
            }
            if ((i10 & 2) != 0) {
                hVar = configuration.exportState;
            }
            if ((i10 & 4) != 0) {
                z9 = configuration.filtersCustomized;
            }
            return configuration.m12491a(list, hVar, z9);
        }

        /* JADX INFO: renamed from: a */
        public final Configuration m12491a(List<FilteringLogToShow> eventsToShow, h exportState, boolean filtersCustomized) {
            Intrinsics3.m34267g(eventsToShow, "eventsToShow");
            Intrinsics3.m34267g(exportState, "exportState");
            return new Configuration(eventsToShow, exportState, filtersCustomized);
        }

        /* JADX INFO: renamed from: c */
        public final List<FilteringLogToShow> m12492c() {
            return this.eventsToShow;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final h getExportState() {
            return this.exportState;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFiltersCustomized() {
            return this.filtersCustomized;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.eventsToShow, configuration.eventsToShow) && Intrinsics3.m34262b(this.exportState, configuration.exportState) && this.filtersCustomized == configuration.filtersCustomized;
        }

        public int hashCode() {
            return (((this.eventsToShow.hashCode() * 31) + this.exportState.hashCode()) * 31) + Boolean.hashCode(this.filtersCustomized);
        }

        public String toString() {
            return "Configuration(eventsToShow=" + this.eventsToShow + ", exportState=" + this.exportState + ", filtersCustomized=" + this.filtersCustomized + ")";
        }

        public Configuration(List<FilteringLogToShow> eventsToShow, h exportState, boolean z9) {
            Intrinsics3.m34267g(eventsToShow, "eventsToShow");
            Intrinsics3.m34267g(exportState, "exportState");
            this.eventsToShow = eventsToShow;
            this.exportState = exportState;
            this.filtersCustomized = z9;
        }

        public /* synthetic */ Configuration(List list, h hVar, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? Collections4.m28624m() : list, (i10 & 2) != 0 ? h.b.f11031a : hVar, (i10 & 4) != 0 ? false : z9);
        }
    }

    /* JADX INFO: renamed from: V2.l$h */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m34209d2 = {"LV2/l$h;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LV2/l$h$a;", "LV2/l$h$b;", "LV2/l$h$c;", "LV2/l$h$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class h {

        /* JADX INFO: renamed from: V2.l$h$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LV2/l$h$a;", "LV2/l$h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends h {

            /* JADX INFO: renamed from: a */
            public static final a f11030a = new a();

            public a() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -1295955294;
            }

            public String toString() {
                return "Fail";
            }
        }

        /* JADX INFO: renamed from: V2.l$h$b */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LV2/l$h$b;", "LV2/l$h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends h {

            /* JADX INFO: renamed from: a */
            public static final b f11031a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -1295862952;
            }

            public String toString() {
                return "Idle";
            }
        }

        /* JADX INFO: renamed from: V2.l$h$c, reason: from toString */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m34209d2 = {"LV2/l$h$c;", "LV2/l$h;", "", "percentage", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class InProgress extends h {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int percentage;

            public InProgress(int i10) {
                super(null);
                this.percentage = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getPercentage() {
                return this.percentage;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InProgress) && this.percentage == ((InProgress) other).percentage;
            }

            public int hashCode() {
                return Integer.hashCode(this.percentage);
            }

            public String toString() {
                return "InProgress(percentage=" + this.percentage + ")";
            }
        }

        /* JADX INFO: renamed from: V2.l$h$d, reason: from toString */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LV2/l$h$d;", "LV2/l$h;", "", "fileName", "Landroid/net/Uri;", "uri", "<init>", "(Ljava/lang/String;Landroid/net/Uri;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Landroid/net/Uri;", "()Landroid/net/Uri;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Success extends h {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String fileName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final Uri uri;

            public Success(String str, Uri uri) {
                super(null);
                this.fileName = str;
                this.uri = uri;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getFileName() {
                return this.fileName;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Uri getUri() {
                return this.uri;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics3.m34262b(this.fileName, success.fileName) && Intrinsics3.m34262b(this.uri, success.uri);
            }

            public int hashCode() {
                String str = this.fileName;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Uri uri = this.uri;
                return iHashCode + (uri != null ? uri.hashCode() : 0);
            }

            public String toString() {
                return "Success(fileName=" + this.fileName + ", uri=" + this.uri + ")";
            }
        }

        public h() {
        }

        public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: V2.l$j */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"LV2/l$j;", "", "", "backgroundId", "<init>", "(Ljava/lang/String;II)V", "I", "getBackgroundId", "()I", "Danger", "Warning", "MinimalWarning", "Default", "Good", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum j {
        Danger(C7989e.f27559z3),
        Warning(C7989e.f27326C3),
        MinimalWarning(C7989e.f27321B3),
        Default(C7989e.f27549x3),
        Good(C7989e.f27316A3);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final int backgroundId;

        j(int i10) {
            this.backgroundId = i10;
        }

        public static EnumEntries<j> getEntries() {
            return $ENTRIES;
        }

        public final int getBackgroundId() {
            return this.backgroundId;
        }
    }

    /* JADX INFO: renamed from: V2.l$k */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: V2.l$k$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final a f11044e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return Configuration.m12490b(configuration, null, h.b.f11031a, false, 5, null);
            }
        }

        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DataModelUiAdapter dataModelUiAdapterM7884g = RecentActivityViewModel.this.m7884g();
            a aVar = a.f11044e;
            RecentActivityViewModel recentActivityViewModel = RecentActivityViewModel.this;
            dataModelUiAdapterM7884g.m28165e(aVar, recentActivityViewModel.m12463V(recentActivityViewModel.currentSearchQuery));
        }
    }

    /* JADX INFO: renamed from: V2.l$l */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Le7/n;", "", "LG/h;", "<name for destructuring parameter 0>", "", "invoke", "(Le7/n;)Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Tuples<? extends Long, ? extends FilteringLogEvents>, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set<String> f11045e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Set<String> set) {
            super(1);
            this.f11045e = set;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Boolean invoke2(Tuples<Long, ? extends FilteringLogEvents> tuples) {
            Intrinsics3.m34267g(tuples, "<name for destructuring parameter 0>");
            return Boolean.valueOf(this.f11045e.add(FilteringLogEventDuplicate.m3529a(tuples.m27665b())));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Tuples<? extends Long, ? extends FilteringLogEvents> tuples) {
            return invoke2((Tuples<Long, ? extends FilteringLogEvents>) tuples);
        }
    }

    /* JADX INFO: renamed from: V2.l$m */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: V2.l$m$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final a f11047e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return Configuration.m12490b(configuration, null, new h.InProgress(0), false, 5, null);
            }
        }

        /* JADX INFO: renamed from: V2.l$m$b */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "it", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final b f11048e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration it) {
                Intrinsics3.m34267g(it, "it");
                return it;
            }
        }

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
            RecentActivityViewModel.this.m7884g().m28165e(a.f11047e, b.f11048e);
        }
    }

    /* JADX INFO: renamed from: V2.l$o */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Unit> {
        public o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RecentActivityViewModel.this.m12474h0();
        }
    }

    /* JADX INFO: renamed from: V2.l$p */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ h f11061i;

        /* JADX INFO: renamed from: V2.l$p$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ h f11062e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(h hVar) {
                super(1);
                this.f11062e = hVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return Configuration.m12490b(configuration, null, this.f11062e, false, 5, null);
            }
        }

        /* JADX INFO: renamed from: V2.l$p$b */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "it", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final b f11063e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration it) {
                Intrinsics3.m34267g(it, "it");
                return it;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(h hVar) {
            super(0);
            this.f11061i = hVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RecentActivityViewModel.this.m7884g().m28165e(new a(this.f11061i), b.f11063e);
        }
    }

    /* JADX INFO: renamed from: V2.l$q */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringLogManager.d f11064e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecentActivityViewModel f11065i;

        /* JADX INFO: renamed from: V2.l$q$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ h.Success f11066e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(h.Success success) {
                super(1);
                this.f11066e = success;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return Configuration.m12490b(configuration, null, this.f11066e, false, 5, null);
            }
        }

        /* JADX INFO: renamed from: V2.l$q$b */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final b f11067e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return Configuration.m12490b(configuration, null, h.a.f11030a, false, 5, null);
            }
        }

        /* JADX INFO: renamed from: V2.l$q$c */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f11068a;

            static {
                int[] iArr = new int[FilteringLogManager.d.values().length];
                try {
                    iArr[FilteringLogManager.d.Success.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FilteringLogManager.d.Fail.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FilteringLogManager.d.Final.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f11068a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(FilteringLogManager.d dVar, RecentActivityViewModel recentActivityViewModel) {
            super(0);
            this.f11064e = dVar;
            this.f11065i = recentActivityViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i10 = c.f11068a[this.f11064e.ordinal()];
            if (i10 == 1) {
                h.Success success = new h.Success(this.f11064e.getFileName(), this.f11064e.getUri());
                DataModelUiAdapter dataModelUiAdapterM7884g = this.f11065i.m7884g();
                a aVar = new a(success);
                RecentActivityViewModel recentActivityViewModel = this.f11065i;
                dataModelUiAdapterM7884g.m28165e(aVar, recentActivityViewModel.m12463V(recentActivityViewModel.currentSearchQuery));
                return;
            }
            if (i10 != 2) {
                return;
            }
            DataModelUiAdapter dataModelUiAdapterM7884g2 = this.f11065i.m7884g();
            b bVar = b.f11067e;
            RecentActivityViewModel recentActivityViewModel2 = this.f11065i;
            dataModelUiAdapterM7884g2.m28165e(bVar, recentActivityViewModel2.m12463V(recentActivityViewModel2.currentSearchQuery));
        }
    }

    /* JADX INFO: renamed from: V2.l$r */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: V2.l$r$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityViewModel f11070e;

            /* JADX INFO: renamed from: V2.l$r$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RecentActivityViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10999a extends Lambda implements Function1<Configuration, Configuration> {

                /* JADX INFO: renamed from: e */
                public static final C10999a f11071e = new C10999a();

                public C10999a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Configuration invoke(Configuration configuration) {
                    Intrinsics3.m34267g(configuration, "configuration");
                    return configuration;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityViewModel recentActivityViewModel) {
                super(0);
                this.f11070e = recentActivityViewModel;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                List<Tuples<Long, FilteringLogEvents>> listM3598ic = this.f11070e.filteringLogManager.m3598ic();
                this.f11070e.eventsHolder.m1362b(listM3598ic);
                this.f11070e.m12475i0(listM3598ic);
                DataModelUiAdapter dataModelUiAdapterM7884g = this.f11070e.m7884g();
                C10999a c10999a = C10999a.f11071e;
                RecentActivityViewModel recentActivityViewModel = this.f11070e;
                dataModelUiAdapterM7884g.m28165e(c10999a, recentActivityViewModel.m12463V(recentActivityViewModel.currentSearchQuery));
            }
        }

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
            RecentActivityViewModel.this.getSerial().mo34931d(new a(RecentActivityViewModel.this));
        }
    }

    /* JADX INFO: renamed from: V2.l$s */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {
        public s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RecentActivityViewModel.this.packageNamesToLabelsHolder.m1362b(new HashMap());
            RecentActivityViewModel.this.m12474h0();
        }
    }

    /* JADX INFO: renamed from: V2.l$t */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements Function1<Configuration, Configuration> {

        /* JADX INFO: renamed from: e */
        public static final t f11073e = new t();

        public t() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke(Configuration configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            return configuration;
        }
    }

    /* JADX INFO: renamed from: V2.l$u */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Tuples<Long, FilteringLogEvents>> f11075i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public u(List<? extends Tuples<Long, ? extends FilteringLogEvents>> list) {
            super(0);
            this.f11075i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            boolean zIsEmpty = ((HashMap) RecentActivityViewModel.this.companiesHolder.m1361a()).isEmpty();
            RecentActivityViewModel.this.companiesHolder.m1362b(RecentActivityViewModel.this.m12473g0(this.f11075i));
            if (zIsEmpty) {
                RecentActivityViewModel.this.m12478k0();
            }
        }
    }

    /* JADX INFO: renamed from: V2.l$v */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: V2.l$v$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public static final a f11077e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                Intrinsics3.m34267g(configuration, "configuration");
                return configuration;
            }
        }

        public v() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DataModelUiAdapter dataModelUiAdapterM7884g = RecentActivityViewModel.this.m7884g();
            a aVar = a.f11077e;
            RecentActivityViewModel recentActivityViewModel = RecentActivityViewModel.this;
            dataModelUiAdapterM7884g.m28165e(aVar, recentActivityViewModel.m12463V(recentActivityViewModel.currentSearchQuery));
        }
    }

    /* JADX INFO: renamed from: V2.l$w */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f11079i;

        /* JADX INFO: renamed from: V2.l$w$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "it", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Configuration, Configuration> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityViewModel f11080e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityViewModel recentActivityViewModel) {
                super(1);
                this.f11080e = recentActivityViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Configuration invoke(Configuration configuration) {
                return RecentActivityViewModel.m12440m(this.f11080e, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(String str) {
            super(0);
            this.f11079i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RecentActivityViewModel.this.currentSearchQuery = this.f11079i;
            RecentActivityViewModel.this.m7884g().m28163c(new a(RecentActivityViewModel.this), RecentActivityViewModel.this.m12463V(this.f11079i));
        }
    }

    /* JADX INFO: renamed from: V2.l$x */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class x extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f11082i;

        /* JADX INFO: renamed from: V2.l$x$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityViewModel f11083e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f11084i;

            /* JADX INFO: renamed from: V2.l$x$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RecentActivityViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11000a extends Lambda implements Function1<Configuration, Configuration> {

                /* JADX INFO: renamed from: e */
                public static final C11000a f11085e = new C11000a();

                public C11000a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Configuration invoke(Configuration configuration) {
                    Intrinsics3.m34267g(configuration, "configuration");
                    return configuration;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityViewModel recentActivityViewModel, String str) {
                super(0);
                this.f11083e = recentActivityViewModel;
                this.f11084i = str;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f11083e.currentSearchQuery = this.f11084i;
                this.f11083e.m7884g().m28165e(C11000a.f11085e, this.f11083e.m12463V(this.f11084i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(String str) {
            super(0);
            this.f11082i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RecentActivityViewModel.this.getSerial().mo34931d(new a(RecentActivityViewModel.this, this.f11082i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentActivityViewModel(Links links, StatisticsManager statisticsManager, FilteringLogManager filteringLogManager, AppsProvider appsProvider, SettingsManager settingsManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager, "recent-activity", threading);
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(appsProvider, "appsProvider");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringLogManager = filteringLogManager;
        this.appsProvider = appsProvider;
        this.settingsManager = settingsManager;
        this.bus = bus;
        this.eventsHolder = new Holder<>(Collections4.m28624m());
        this.companiesHolder = new Holder<>(new HashMap());
        this.packageNamesToLabelsHolder = new Holder<>(new HashMap());
        DefaultFilteringSettings defaultFilteringSettings = ProxyUtils.getDefaultFilteringSettings();
        this.injectionHosts = Sets2.m28326i(defaultFilteringSettings.getInjectionsHost(), defaultFilteringSettings.getAltInjectionsHost());
        this.assistant = new AppsAndCompaniesStatisticsAssistant(links.mo1619I(), statisticsManager.m16126G());
        this.companiesUpdateSingleThread = threading.mo34954b("recent-activity-view-model-companies");
        this.recyclerUpdates = new ThrottleDebouncer(threading.getBackground(), 500L, 100L);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(FilteringLogUpdatedEvent.class), false, true, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(AppsProvider.e.class), false, false, true, new b(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(SystemLocaleChangeReceiver.SystemLocaleChangedEvent.class), false, false, true, new c(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(FilteringLogManager.f.class), false, false, true, new d(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(FilteringLogManager.d.class), false, false, true, new e(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final void m12439f0(SystemLocaleChangeReceiver.SystemLocaleChangedEvent event) {
        getSerial().mo34931d(new s());
    }

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ Configuration m12440m(RecentActivityViewModel recentActivityViewModel, Configuration configuration) {
        return recentActivityViewModel.m7882c(configuration);
    }

    /* JADX INFO: renamed from: M */
    public final void m12454M() {
        this.filteringLogManager.m3578Nb();
    }

    /* JADX INFO: renamed from: N */
    public final void m12455N() {
        getSerial().mo34931d(new k());
    }

    /* JADX INFO: renamed from: O */
    public final boolean m12456O(String str, String str2) {
        return str != null && Strings2.m9014N(str, str2, true);
    }

    /* JADX INFO: renamed from: P */
    public final boolean m12457P(RequestProcessedEvent.AppliedRules appliedRules, String str) {
        if (appliedRules == null) {
            return false;
        }
        NativeFilterRule nativeFilterRule = appliedRules.url;
        if (!m12456O(nativeFilterRule != null ? nativeFilterRule.ruleText : null, str)) {
            NativeFilterRule nativeFilterRule2 = appliedRules.referrer;
            if (!m12456O(nativeFilterRule2 != null ? nativeFilterRule2.ruleText : null, str)) {
                NativeFilterRule nativeFilterRule3 = appliedRules.basicContent;
                if (!m12456O(nativeFilterRule3 != null ? nativeFilterRule3.ruleText : null, str) && !m12459R(appliedRules.replace, str) && !m12459R(appliedRules.urltransform, str) && !m12459R(appliedRules.csp, str) && !m12459R(appliedRules.cookie, str) && !m12459R(appliedRules.stealth, str) && !m12459R(appliedRules.badfilter, str) && !m12459R(appliedRules.removeparam, str) && !m12459R(appliedRules.removeheader, str) && !m12459R(appliedRules.hls, str) && !m12459R(appliedRules.jsonprune, str) && !m12459R(appliedRules.permissions, str) && !m12459R(appliedRules.referrerpolicy, str) && !m12459R(appliedRules.extension, str) && !m12459R(appliedRules.xmlprune, str)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m12458Q(Map<Integer, ? extends List<String>> map, String str) {
        if (map == null || map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<Integer, ? extends List<String>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            List<String> value = it.next().getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it2 = value.iterator();
                while (it2.hasNext()) {
                    if (Strings2.m9014N((String) it2.next(), str, true)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m12459R(NativeFilterRule[] nativeFilterRuleArr, String str) {
        if (nativeFilterRuleArr == null) {
            return false;
        }
        for (NativeFilterRule nativeFilterRule : nativeFilterRuleArr) {
            String ruleText = nativeFilterRule.ruleText;
            Intrinsics3.m34266f(ruleText, "ruleText");
            if (Strings2.m9014N(ruleText, str, true)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final Sequence2<Tuples<Long, FilteringLogEvents>> m12460S(Sequence2<? extends Tuples<Long, ? extends FilteringLogEvents>> sequence2) {
        return _Sequences.m8229o(sequence2, new l(new LinkedHashSet()));
    }

    /* JADX INFO: renamed from: T */
    public final void m12461T(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        getSerial().mo34931d(new m());
        this.filteringLogManager.m3581Qb(uri);
    }

    /* JADX INFO: renamed from: U */
    public final Tuples<String, String> m12462U(String str) {
        List listM9002D0;
        if (str != null && (listM9002D0 = Strings2.m9002D0(str, new String[]{":"}, false, 0, 6, null)) != null) {
            if (listM9002D0.size() != 2) {
                listM9002D0 = null;
            }
            if (listM9002D0 != null) {
                return Tuples3.m27680a(listM9002D0.get(0), listM9002D0.get(1));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: V */
    public final Function1<Configuration, Configuration> m12463V(String searchQuery) {
        return new n(searchQuery, this);
    }

    /* JADX INFO: renamed from: W */
    public final String m12464W() {
        return this.filteringLogManager.m3584Tb();
    }

    /* JADX INFO: renamed from: X */
    public final String m12465X(FilteringLogEvents event) {
        if (event instanceof FilteringLogEvents.BlockedByFirewallRequest) {
            return ((FilteringLogEvents.BlockedByFirewallRequest) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            return ((FilteringLogEvents.BlockedByNetworkRuleRequest) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
            return ((FilteringLogEvents.BlockedGQuicRequest) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.BypassedRequest) {
            return ((FilteringLogEvents.BypassedRequest) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            return ((FilteringLogEvents.WhitelistedByNetworkRuleRequest) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.o) {
            return ((FilteringLogEvents.o) event).getRequest().getDomain();
        }
        if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
            return ((FilteringLogEvents.RemovedHtmlElement) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.ModifiedCookie) {
            return ((FilteringLogEvents.ModifiedCookie) event).getDomain();
        }
        if (event instanceof FilteringLogEvents.k) {
            return ((FilteringLogEvents.k) event).getRequest().getDomain();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m12466Y(FilteringLogEvents event, String query, HashMap<String, String> packageNamesToLabels, HashMap<String, Company> companies) {
        String packageName;
        Boolean boolM12467Z = m12467Z(event, query, companies);
        if (boolM12467Z != null) {
            return boolM12467Z.booleanValue();
        }
        boolean z9 = event instanceof FilteringLogEvents.BlockedByFirewallRequest;
        if (z9) {
            packageName = ((FilteringLogEvents.BlockedByFirewallRequest) event).getPackageName();
        } else if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            packageName = ((FilteringLogEvents.BlockedByNetworkRuleRequest) event).getPackageName();
        } else if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
            packageName = ((FilteringLogEvents.BlockedGQuicRequest) event).getPackageName();
        } else if (event instanceof FilteringLogEvents.BypassedRequest) {
            packageName = ((FilteringLogEvents.BypassedRequest) event).getPackageName();
        } else if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            packageName = ((FilteringLogEvents.WhitelistedByNetworkRuleRequest) event).getPackageName();
        } else if (event instanceof FilteringLogEvents.o) {
            packageName = ((FilteringLogEvents.o) event).getRequest().getPackageName();
        } else if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
            packageName = ((FilteringLogEvents.RemovedHtmlElement) event).getPackageName();
        } else if (event instanceof FilteringLogEvents.ModifiedCookie) {
            packageName = ((FilteringLogEvents.ModifiedCookie) event).getPackageName();
        } else {
            if (!(event instanceof FilteringLogEvents.k)) {
                throw new NoWhenBranchMatchedException();
            }
            packageName = ((FilteringLogEvents.k) event).getRequest().getPackageName();
        }
        if (Strings2.m9018P(packageName, query, false, 2, null) || m12456O(packageNamesToLabels.get(packageName), query)) {
            return true;
        }
        if (z9) {
            FilteringLogEvents.BlockedByFirewallRequest blockedByFirewallRequest = (FilteringLogEvents.BlockedByFirewallRequest) event;
            if (!m12456O(blockedByFirewallRequest.getDomain(), query) && !m12456O(blockedByFirewallRequest.getRequestUrl(), query) && !m12456O(String.valueOf(blockedByFirewallRequest.getDestinationAddress()), query)) {
                return false;
            }
        } else if (event instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (FilteringLogEvents.BlockedByNetworkRuleRequest) event;
            if (!m12456O(blockedByNetworkRuleRequest.getDomain(), query) && !m12456O(blockedByNetworkRuleRequest.getRequestUrl(), query) && !m12456O(String.valueOf(blockedByNetworkRuleRequest.getDestinationAddress()), query)) {
                NativeFilterRule appliedRule = blockedByNetworkRuleRequest.getAppliedRule();
                if (!m12456O(appliedRule != null ? appliedRule.ruleText : null, query)) {
                    return false;
                }
            }
        } else if (event instanceof FilteringLogEvents.BlockedGQuicRequest) {
            FilteringLogEvents.BlockedGQuicRequest blockedGQuicRequest = (FilteringLogEvents.BlockedGQuicRequest) event;
            if (!m12456O(blockedGQuicRequest.getDomain(), query) && !m12456O(blockedGQuicRequest.getRequestUrl(), query) && !m12456O(String.valueOf(blockedGQuicRequest.getDestinationAddress()), query)) {
                return false;
            }
        } else if (event instanceof FilteringLogEvents.BypassedRequest) {
            FilteringLogEvents.BypassedRequest bypassedRequest = (FilteringLogEvents.BypassedRequest) event;
            if (!m12456O(bypassedRequest.getDomain(), query) && !m12456O(bypassedRequest.getRequestUrl(), query) && !m12456O(String.valueOf(bypassedRequest.getDestinationAddress()), query)) {
                return false;
            }
        } else if (event instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (FilteringLogEvents.WhitelistedByNetworkRuleRequest) event;
            if (!m12456O(whitelistedByNetworkRuleRequest.getDomain(), query) && !m12456O(whitelistedByNetworkRuleRequest.getRequestUrl(), query) && !m12456O(String.valueOf(whitelistedByNetworkRuleRequest.getDestinationAddress()), query)) {
                NativeFilterRule appliedRule2 = whitelistedByNetworkRuleRequest.getAppliedRule();
                if (!m12456O(appliedRule2 != null ? appliedRule2.ruleText : null, query)) {
                    return false;
                }
            }
        } else if (event instanceof FilteringLogEvents.o) {
            FilteringLogEvents.o oVar = (FilteringLogEvents.o) event;
            if (!m12456O(oVar.getRequest().getDomain(), query) && !m12456O(oVar.getRequest().getRequestUrl(), query) && !m12456O(String.valueOf(oVar.getRequest().getDestinationAddress()), query) && !m12456O(oVar.getRequest().getReferrerUrl(), query) && !m12456O(oVar.getRequest().getRedirectUrl(), query) && !m12457P(oVar.getRequest().getAppliedRules(), query)) {
                return false;
            }
        } else if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
            FilteringLogEvents.RemovedHtmlElement removedHtmlElement = (FilteringLogEvents.RemovedHtmlElement) event;
            if (!m12456O(removedHtmlElement.getDomain(), query) && !m12456O(removedHtmlElement.getRequestUrl(), query) && !m12456O(removedHtmlElement.getHtmlElement(), query)) {
                NativeFilterRule appliedRule3 = removedHtmlElement.getAppliedRule();
                if (!m12456O(appliedRule3 != null ? appliedRule3.ruleText : null, query)) {
                    return false;
                }
            }
        } else if (event instanceof FilteringLogEvents.ModifiedCookie) {
            FilteringLogEvents.ModifiedCookie modifiedCookie = (FilteringLogEvents.ModifiedCookie) event;
            if (!m12456O(modifiedCookie.getDomain(), query) && !m12456O(modifiedCookie.getRequestUrl(), query) && !m12459R(modifiedCookie.getAppliedRules(), query)) {
                return false;
            }
        } else {
            if (!(event instanceof FilteringLogEvents.k)) {
                throw new NoWhenBranchMatchedException();
            }
            FilteringLogEvents.k kVar = (FilteringLogEvents.k) event;
            if (!m12456O(kVar.getRequest().getDomain(), query) && !m12456O(kVar.getRequest().getRequestUrl(), query) && !m12456O(kVar.getRequest().getAnswer(), query) && !m12458Q(kVar.mo3362c(), query)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public final Boolean m12467Z(FilteringLogEvents event, String query, HashMap<String, Company> companies) {
        String domain;
        Company company;
        Company company2;
        Company company3;
        Tuples<String, String> tuplesM12462U = m12462U(query);
        String name = null;
        if (tuplesM12462U == null) {
            return null;
        }
        String strM27664a = tuplesM12462U.m27664a();
        String strM27665b = tuplesM12462U.m27665b();
        if (!Intrinsics3.m34262b(strM27664a, "company")) {
            return null;
        }
        if (event instanceof FilteringLogEvents.o) {
            String domain2 = ((FilteringLogEvents.o) event).getRequest().getDomain();
            if (domain2 != null && (company3 = companies.get(domain2)) != null) {
                name = company3.getName();
            }
        } else if (event instanceof FilteringLogEvents.RemovedHtmlElement) {
            String domain3 = ((FilteringLogEvents.RemovedHtmlElement) event).getDomain();
            if (domain3 != null && (company2 = companies.get(domain3)) != null) {
                name = company2.getName();
            }
        } else if ((event instanceof FilteringLogEvents.k) && (domain = ((FilteringLogEvents.k) event).getRequest().getDomain()) != null && (company = companies.get(domain)) != null) {
            name = company.getName();
        }
        return Boolean.valueOf(Intrinsics3.m34262b(name, strM27665b));
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m12468a0(String domain, HashMap<String, Company> companies, Set<String> filterCompanies) {
        if (filterCompanies.isEmpty()) {
            return true;
        }
        Company company = companies.get(domain);
        if (company == null) {
            return false;
        }
        return filterCompanies.contains(company.getName());
    }

    /* JADX INFO: renamed from: b0 */
    public final void m12469b0(AppsProvider.e event) {
        getSerial().mo34931d(new o());
    }

    /* JADX INFO: renamed from: c0 */
    public final void m12470c0(FilteringLogManager.f event) {
        Integer numValueOf = Integer.valueOf(event.getPercentage());
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue >= 100) {
            numValueOf = null;
        }
        getSerial().mo34931d(new p(numValueOf != null ? new h.InProgress(numValueOf.intValue()) : h.b.f11031a));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m12471d0(FilteringLogManager.d event) {
        getSerial().mo34931d(new q(event, this));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m12472e0(FilteringLogUpdatedEvent event) {
        this.recyclerUpdates.m34975t(new r());
    }

    /* JADX INFO: renamed from: g0 */
    public final HashMap<String, Company> m12473g0(List<? extends Tuples<Long, ? extends FilteringLogEvents>> events) {
        String domain;
        Tuples<String, Company> tuplesM12860a;
        HashMap<String, Company> map = new HashMap<>();
        Iterator<T> it = events.iterator();
        while (it.hasNext()) {
            FilteringLogEvents filteringLogEvents = (FilteringLogEvents) ((Tuples) it.next()).m27667d();
            if (filteringLogEvents instanceof FilteringLogEvents.k) {
                domain = ((FilteringLogEvents.k) filteringLogEvents).getRequest().getDomain();
            } else if (filteringLogEvents instanceof FilteringLogEvents.o) {
                domain = ((FilteringLogEvents.o) filteringLogEvents).getRequest().getDomain();
            } else if (filteringLogEvents instanceof FilteringLogEvents.RemovedHtmlElement) {
                domain = ((FilteringLogEvents.RemovedHtmlElement) filteringLogEvents).getDomain();
            }
            if (map.get(domain) == null && (tuplesM12860a = this.assistant.m12860a(domain)) != null) {
                String strM27664a = tuplesM12860a.m27664a();
                Company companyM27665b = tuplesM12860a.m27665b();
                if (domain == null) {
                    domain = strM27664a;
                }
                map.put(domain, companyM27665b);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m12474h0() {
        m12476j0();
        m7884g().m28165e(t.f11073e, m12463V(this.currentSearchQuery));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m12475i0(List<? extends Tuples<Long, ? extends FilteringLogEvents>> events) {
        if ((!this.filteringLogManager.mo3547K1().isEmpty()) && this.companiesHolder.m1361a().isEmpty()) {
            this.companiesHolder.m1362b(m12473g0(events));
        } else {
            this.companiesUpdateSingleThread.mo34931d(new u(events));
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m12476j0() {
        HashMap<String, String> map = new HashMap<>();
        for (AppsProvider.d dVar : ManagedAppsProvider.a.m29432a(this.appsProvider, false, 1, null)) {
            map.put(dVar.getPackageName(), dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
        }
        this.packageNamesToLabelsHolder.m1362b(map);
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Configuration mo5657d() {
        return new Configuration(null, null, false, 7, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m12478k0() {
        getSerial().mo34931d(new v());
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo5658e(Configuration previousConfiguration, Configuration configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
        super.mo5658e(previousConfiguration, configuration);
        List<Tuples<Long, FilteringLogEvents>> listM3598ic = this.filteringLogManager.m3598ic();
        this.eventsHolder.m1362b(listM3598ic);
        m12476j0();
        m12475i0(listM3598ic);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m12480l0(String searchQuery) {
        getSerial().mo34931d(new w(searchQuery));
    }

    /* JADX INFO: renamed from: m0 */
    public final void m12481m0(String searchQuery) {
        this.recyclerUpdates.m34975t(new x(searchQuery));
    }

    /* JADX INFO: renamed from: n0 */
    public final FilteringLogToShow m12482n0(FilteringLogEvents filteringLogEvents, long j10, boolean z9) {
        if (filteringLogEvents instanceof FilteringLogEvents.BlockedByFirewallRequest) {
            FilteringLogEvents.BlockedByFirewallRequest blockedByFirewallRequest = (FilteringLogEvents.BlockedByFirewallRequest) filteringLogEvents;
            return new FilteringLogToShow(j10, blockedByFirewallRequest.getPackageName(), blockedByFirewallRequest.getDomain(), blockedByFirewallRequest.getRequestUrl(), j.Danger, blockedByFirewallRequest.getCreationTime(), z9, false, 128, null);
        }
        if (filteringLogEvents instanceof FilteringLogEvents.BlockedByNetworkRuleRequest) {
            FilteringLogEvents.BlockedByNetworkRuleRequest blockedByNetworkRuleRequest = (FilteringLogEvents.BlockedByNetworkRuleRequest) filteringLogEvents;
            return new FilteringLogToShow(j10, blockedByNetworkRuleRequest.getPackageName(), blockedByNetworkRuleRequest.getDomain(), blockedByNetworkRuleRequest.getRequestUrl(), j.Danger, blockedByNetworkRuleRequest.getCreationTime(), z9, false, 128, null);
        }
        if (filteringLogEvents instanceof FilteringLogEvents.BlockedGQuicRequest) {
            FilteringLogEvents.BlockedGQuicRequest blockedGQuicRequest = (FilteringLogEvents.BlockedGQuicRequest) filteringLogEvents;
            return new FilteringLogToShow(j10, blockedGQuicRequest.getPackageName(), blockedGQuicRequest.getDomain(), blockedGQuicRequest.getRequestUrl(), j.Danger, blockedGQuicRequest.getCreationTime(), z9, false, 128, null);
        }
        if (filteringLogEvents instanceof FilteringLogEvents.BypassedRequest) {
            FilteringLogEvents.BypassedRequest bypassedRequest = (FilteringLogEvents.BypassedRequest) filteringLogEvents;
            return new FilteringLogToShow(j10, bypassedRequest.getPackageName(), bypassedRequest.getDomain(), bypassedRequest.getRequestUrl(), j.Default, bypassedRequest.getCreationTime(), z9, false, 128, null);
        }
        if (filteringLogEvents instanceof FilteringLogEvents.WhitelistedByNetworkRuleRequest) {
            FilteringLogEvents.WhitelistedByNetworkRuleRequest whitelistedByNetworkRuleRequest = (FilteringLogEvents.WhitelistedByNetworkRuleRequest) filteringLogEvents;
            return new FilteringLogToShow(j10, whitelistedByNetworkRuleRequest.getPackageName(), whitelistedByNetworkRuleRequest.getDomain(), whitelistedByNetworkRuleRequest.getRequestUrl(), j.Good, whitelistedByNetworkRuleRequest.getCreationTime(), z9, false, 128, null);
        }
        if (filteringLogEvents instanceof FilteringLogEvents.o) {
            FilteringLogEvents.o oVar = (FilteringLogEvents.o) filteringLogEvents;
            return new FilteringLogToShow(j10, oVar.getRequest().getPackageName(), oVar.getRequest().getDomain(), oVar.getRequest().getRequestUrl(), m12484p0(oVar), oVar.getRequest().getCreationTime(), z9, filteringLogEvents instanceof FilteringLogEvents.FailedProxyRequest);
        }
        if (filteringLogEvents instanceof FilteringLogEvents.RemovedHtmlElement) {
            FilteringLogEvents.RemovedHtmlElement removedHtmlElement = (FilteringLogEvents.RemovedHtmlElement) filteringLogEvents;
            String packageName = removedHtmlElement.getPackageName();
            String domain = removedHtmlElement.getDomain();
            String blockedUrl = removedHtmlElement.getBlockedUrl();
            if (blockedUrl == null && (blockedUrl = removedHtmlElement.getRequestUrl()) == null) {
                blockedUrl = removedHtmlElement.getReferrerUrl();
            }
            return new FilteringLogToShow(j10, packageName, domain, blockedUrl, j.Warning, removedHtmlElement.getCreationTime(), z9, false, 128, null);
        }
        if (!(filteringLogEvents instanceof FilteringLogEvents.ModifiedCookie)) {
            if (!(filteringLogEvents instanceof FilteringLogEvents.k)) {
                throw new NoWhenBranchMatchedException();
            }
            FilteringLogEvents.k kVar = (FilteringLogEvents.k) filteringLogEvents;
            return new FilteringLogToShow(j10, kVar.getRequest().getPackageName(), RequestDetailsExtensions.m34923l(kVar.getRequest().getDomain()), kVar.getRequest().getAnswer(), m12483o0(kVar), kVar.getRequest().getStartTime(), z9, false, 128, null);
        }
        FilteringLogEvents.ModifiedCookie modifiedCookie = (FilteringLogEvents.ModifiedCookie) filteringLogEvents;
        String packageName2 = modifiedCookie.getPackageName();
        String domain2 = modifiedCookie.getDomain();
        String requestUrl = modifiedCookie.getRequestUrl();
        if (requestUrl == null) {
            requestUrl = modifiedCookie.getOriginalCookieValue();
        }
        return new FilteringLogToShow(j10, packageName2, domain2, requestUrl, j.MinimalWarning, modifiedCookie.getCreationTime(), z9, false, 128, null);
    }

    /* JADX INFO: renamed from: o0 */
    public final j m12483o0(FilteringLogEvents.k kVar) {
        if (kVar instanceof FilteringLogEvents.BlockedDnsRequest) {
            return j.Danger;
        }
        if (kVar instanceof FilteringLogEvents.AllowedDnsRequest) {
            return j.Good;
        }
        if (kVar instanceof FilteringLogEvents.RegularDnsRequest) {
            return j.Default;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        this.recyclerUpdates.m34966k();
    }

    /* JADX INFO: renamed from: p0 */
    public final j m12484p0(FilteringLogEvents.o oVar) {
        if (oVar instanceof FilteringLogEvents.BlockedProxyRequest) {
            return j.Danger;
        }
        if (oVar instanceof FilteringLogEvents.AllowedProxyRequest) {
            return j.Good;
        }
        if (oVar instanceof FilteringLogEvents.MetaModifiedProxyRequest) {
            return j.MinimalWarning;
        }
        if (oVar instanceof FilteringLogEvents.ContentModifiedProxyRequest) {
            return j.Warning;
        }
        if ((oVar instanceof FilteringLogEvents.RegularProxyRequest) || (oVar instanceof FilteringLogEvents.FailedProxyRequest)) {
            return j.Default;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: V2.l$n */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LV2/l$g;", "configuration", "a", "(LV2/l$g;)LV2/l$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function1<Configuration, Configuration> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f11049e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecentActivityViewModel f11050i;

        /* JADX INFO: renamed from: V2.l$n$b */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Le7/n;", "", "LG/h;", "<name for destructuring parameter 0>", "LV2/l$i;", "a", "(Le7/n;)LV2/l$i;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Tuples<? extends Long, ? extends FilteringLogEvents>, FilteringLogToShow> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityViewModel f11057e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f11058i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(RecentActivityViewModel recentActivityViewModel, boolean z9) {
                super(1);
                this.f11057e = recentActivityViewModel;
                this.f11058i = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilteringLogToShow invoke(Tuples<Long, ? extends FilteringLogEvents> tuples) {
                Intrinsics3.m34267g(tuples, "<name for destructuring parameter 0>");
                long jLongValue = tuples.m27664a().longValue();
                return this.f11057e.m12482n0(tuples.m27665b(), jLongValue, this.f11058i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, RecentActivityViewModel recentActivityViewModel) {
            super(1);
            this.f11049e = str;
            this.f11050i = recentActivityViewModel;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration invoke(Configuration configuration) {
            String strM37726b;
            Intrinsics3.m34267g(configuration, "configuration");
            String str = this.f11049e;
            String str2 = (str == null || (strM37726b = SearchQueryNormalization.m37726b(str)) == null || !(StringsJVM.m8997y(strM37726b) ^ true)) ? null : strM37726b;
            FilteringLogEventFilter filteringLogEventFilter = new FilteringLogEventFilter(this.f11050i.filteringLogManager.mo3552T9(), this.f11050i.filteringLogManager.mo3544A5(), this.f11050i.filteringLogManager.mo3551S2(), this.f11050i.filteringLogManager.mo3550R0(), this.f11050i.filteringLogManager.mo3553U0());
            Set<String> setMo3547K1 = this.f11050i.filteringLogManager.mo3547K1();
            boolean zMo3559z = this.f11050i.filteringLogManager.mo3559z();
            boolean zMo3545C7 = this.f11050i.filteringLogManager.mo3545C7();
            boolean zMo14249J3 = this.f11050i.settingsManager.mo14249J3();
            Sequence2 sequence2M8229o = _Sequences.m8229o(_Collections.m28193Z((Iterable) this.f11050i.eventsHolder.m1361a()), new a(this.f11050i, filteringLogEventFilter, (HashMap) this.f11050i.companiesHolder.m1361a(), setMo3547K1, str2, (HashMap) this.f11050i.packageNamesToLabelsHolder.m1361a()));
            RecentActivityViewModel recentActivityViewModel = this.f11050i;
            if (zMo3559z) {
                sequence2M8229o = recentActivityViewModel.m12460S(sequence2M8229o);
            }
            return Configuration.m12490b(configuration, _Sequences.m8222F(_Sequences.m8239y(_Sequences.m8219C(sequence2M8229o, 10000), new b(this.f11050i, zMo14249J3))), null, zMo3545C7, 2, null);
        }

        /* JADX INFO: renamed from: V2.l$n$a */
        /* JADX INFO: compiled from: RecentActivityViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Le7/n;", "", "LG/h;", "<name for destructuring parameter 0>", "", "invoke", "(Le7/n;)Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Tuples<? extends Long, ? extends FilteringLogEvents>, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityViewModel f11051e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilteringLogEventFilter f11052i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HashMap<String, Company> f11053j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Set<String> f11054k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f11055l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ HashMap<String, String> f11056m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityViewModel recentActivityViewModel, FilteringLogEventFilter filteringLogEventFilter, HashMap<String, Company> map, Set<String> set, String str, HashMap<String, String> map2) {
                super(1);
                this.f11051e = recentActivityViewModel;
                this.f11052i = filteringLogEventFilter;
                this.f11053j = map;
                this.f11054k = set;
                this.f11055l = str;
                this.f11056m = map2;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Boolean invoke2(Tuples<Long, ? extends FilteringLogEvents> tuples) {
                Intrinsics3.m34267g(tuples, "<name for destructuring parameter 0>");
                FilteringLogEvents filteringLogEventsM27665b = tuples.m27665b();
                String strM12465X = this.f11051e.m12465X(filteringLogEventsM27665b);
                if (strM12465X == null || this.f11051e.injectionHosts.contains(strM12465X)) {
                    return Boolean.FALSE;
                }
                if (this.f11052i.m3531b(filteringLogEventsM27665b) && this.f11051e.m12468a0(strM12465X, this.f11053j, this.f11054k)) {
                    String str = this.f11055l;
                    return Boolean.valueOf(str == null || this.f11051e.m12466Y(filteringLogEventsM27665b, str, this.f11056m, this.f11053j));
                }
                return Boolean.FALSE;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Tuples<? extends Long, ? extends FilteringLogEvents> tuples) {
                return invoke2((Tuples<Long, ? extends FilteringLogEvents>) tuples);
            }
        }
    }

    /* JADX INFO: renamed from: V2.l$i, reason: from toString */
    /* JADX INFO: compiled from: RecentActivityViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001aR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001b\u0010%R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b&\u0010%¨\u0006'"}, m34209d2 = {"LV2/l$i;", "", "", "eventId", "", "packageName", "title", "summary", "LV2/l$j;", "viewState", "startedTime", "", "highContrastTheme", "isFailed", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/String;", "c", "f", DateTokenConverter.CONVERTER_KEY, "e", "LV2/l$j;", "g", "()LV2/l$j;", "Z", "()Z", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class FilteringLogToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long eventId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String title;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String summary;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final j viewState;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final long startedTime;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean highContrastTheme;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean isFailed;

        public FilteringLogToShow(long j10, String packageName, String str, String str2, j viewState, long j11, boolean z9, boolean z10) {
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(viewState, "viewState");
            this.eventId = j10;
            this.packageName = packageName;
            this.title = str;
            this.summary = str2;
            this.viewState = viewState;
            this.startedTime = j11;
            this.highContrastTheme = z9;
            this.isFailed = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getEventId() {
            return this.eventId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getHighContrastTheme() {
            return this.highContrastTheme;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getStartedTime() {
            return this.startedTime;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FilteringLogToShow)) {
                return false;
            }
            FilteringLogToShow filteringLogToShow = (FilteringLogToShow) other;
            return this.eventId == filteringLogToShow.eventId && Intrinsics3.m34262b(this.packageName, filteringLogToShow.packageName) && Intrinsics3.m34262b(this.title, filteringLogToShow.title) && Intrinsics3.m34262b(this.summary, filteringLogToShow.summary) && this.viewState == filteringLogToShow.viewState && this.startedTime == filteringLogToShow.startedTime && this.highContrastTheme == filteringLogToShow.highContrastTheme && this.isFailed == filteringLogToShow.isFailed;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final j getViewState() {
            return this.viewState;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsFailed() {
            return this.isFailed;
        }

        public int hashCode() {
            int iHashCode = ((Long.hashCode(this.eventId) * 31) + this.packageName.hashCode()) * 31;
            String str = this.title;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.summary;
            return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.viewState.hashCode()) * 31) + Long.hashCode(this.startedTime)) * 31) + Boolean.hashCode(this.highContrastTheme)) * 31) + Boolean.hashCode(this.isFailed);
        }

        public String toString() {
            return "FilteringLogToShow(eventId=" + this.eventId + ", packageName=" + this.packageName + ", title=" + this.title + ", summary=" + this.summary + ", viewState=" + this.viewState + ", startedTime=" + this.startedTime + ", highContrastTheme=" + this.highContrastTheme + ", isFailed=" + this.isFailed + ")";
        }

        public /* synthetic */ FilteringLogToShow(long j10, String str, String str2, String str3, j jVar, long j11, boolean z9, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10, str, str2, str3, jVar, j11, z9, (i10 & 128) != 0 ? false : z10);
        }
    }
}
