package p133N2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p020C.Extension;
import p023C2.LocaleSwitchAssistant;
import p032D1.Links;
import p070H.FirewallManager;
import p090J.CheckHttpsCaEvent;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p110L.Category;
import p110L.DataToImpEx;
import p110L.StorageImpExManager;
import p126M5.UiStateViewModel;
import p143O2.CategoryItem;
import p143O2.DataForImport;
import p143O2.ImportState;
import p143O2.ImportUiState2;
import p143O2.ImportUiState4;
import p143O2.ImportUiState5;
import p143O2.ImportUiState6;
import p143O2.PendingImport;
import p143O2.ThemeSnapshot;
import p161Q0.ProcessManager;
import p200U.ExtensionImpExEntry;
import p230X.FirewallSettingsImpExData;
import p251Z0.SamsungPayManager;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Sets2;
import p334f7._Collections;
import p334f7._Sets;
import p371j0.CollectRequisiteImportResult;
import p371j0.RequisiteForImport;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p546z1.PersistentCustomFirewallRuleBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p569l3.Function2;

/* JADX INFO: renamed from: N2.b, reason: use source file name */
/* JADX INFO: compiled from: ImportViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ¬\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u00ad\u0001Bo\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010 \u001a\u00020$2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00022\u0006\u0010 \u001a\u00020'2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b*\u0010+J%\u00102\u001a\u0002012\u0006\u0010-\u001a\u00020,2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00022\u0006\u0010 \u001a\u0002042\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b7\u0010+J\u0017\u00108\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b8\u0010+J\u001f\u0010:\u001a\u00020\u00022\u0006\u0010 \u001a\u0002092\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b<\u0010+J\u0017\u0010=\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b=\u0010+J\u0017\u0010>\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b>\u0010+J\u0017\u0010?\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b?\u0010+J\u0017\u0010@\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010+J\u0017\u0010A\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bA\u0010+J\u0017\u0010B\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bB\u0010+J\u0017\u0010C\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bC\u0010+J\u0017\u0010D\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bD\u0010+J\u0017\u0010E\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bE\u0010+J\u001f\u0010G\u001a\u00020\u00022\u0006\u0010 \u001a\u00020F2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010K\u001a\u0004\u0018\u00010,2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010O\u001a\u0002012\u0006\u0010N\u001a\u00020M2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bQ\u0010+J\u0017\u0010R\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bR\u0010+J\u0017\u0010S\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bS\u0010+J'\u0010X\u001a\u00020W2\u0006\u0010-\u001a\u00020,2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\bX\u0010YJ'\u0010Z\u001a\u00020W2\u0006\u0010-\u001a\u00020,2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\bZ\u0010YJ'\u0010[\u001a\u00020W2\u0006\u0010-\u001a\u00020,2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\b[\u0010YJ'\u0010\\\u001a\u00020W2\u0006\u0010-\u001a\u00020,2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\b\\\u0010YJ'\u0010]\u001a\u00020W2\u0006\u0010-\u001a\u00020,2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\b]\u0010YJ\u001d\u0010^\u001a\u00020W2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020U0TH\u0002¢\u0006\u0004\b^\u0010_J+\u0010d\u001a\b\u0012\u0004\u0012\u00020c0.2\u0006\u0010a\u001a\u00020`2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020/0.H\u0002¢\u0006\u0004\bd\u0010eJ\u0015\u0010g\u001a\b\u0012\u0004\u0012\u00020f0.H\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010j\u001a\u00020iH\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010m\u001a\u00020lH\u0002¢\u0006\u0004\bm\u0010nJ\u0017\u0010p\u001a\u00020o2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bp\u0010qJ\u0017\u0010r\u001a\u00020o2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\br\u0010qJ\u0017\u0010s\u001a\u00020o2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bs\u0010qJ\u0017\u0010t\u001a\u00020o2\u0006\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0002H\u0014¢\u0006\u0004\bv\u0010wJ\u0015\u0010x\u001a\u0002012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bx\u0010yJ\r\u0010{\u001a\u00020z¢\u0006\u0004\b{\u0010|J\u0015\u0010~\u001a\u00020o2\u0006\u0010}\u001a\u00020z¢\u0006\u0004\b~\u0010\u007fJ\u0018\u0010\u0080\u0001\u001a\u0002012\u0006\u0010}\u001a\u00020z¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0010\u0010\u0082\u0001\u001a\u00020o¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0010\u0010\u0084\u0001\u001a\u000201¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u000f\u0010\u0086\u0001\u001a\u00020i¢\u0006\u0005\b\u0086\u0001\u0010kR\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bv\u0010\u0093\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010£\u0001\u001a\u00030 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0018\u0010§\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001b\u0010ª\u0001\u001a\u00020o*\u00020W8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¨\u0001\u0010©\u0001R\u0012\u0010!\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b«\u0001\u0010w¨\u0006®\u0001"}, m34209d2 = {"LN2/b;", "LM5/b;", "LO2/j;", "LL/q;", "storageImpExManager", "LJ/i;", "httpsFilteringManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LH/x;", "firewallManager", "LQ0/a;", "processManager", "LZ0/a;", "samsungPayManager", "La1/a;", "settingsManager", "LC2/a;", "languageHandover", "Lo/a;", "androidPermissionManager", "LD1/h;", "links", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LL/q;LJ/i;Lcom/adguard/android/management/filtering/a;LH/x;LQ0/a;LZ0/a;La1/a;LC2/a;Lo/a;LD1/h;Lm3/e;LJ3/t;Lm3/N;)V", "LO2/i;", "action", "state", "g0", "(LO2/i;LO2/j;)LO2/j;", "LO2/i$u;", "f0", "(LO2/i$u;LO2/j;)LO2/j;", "LO2/i$v;", "h0", "(LO2/i$v;LO2/j;)LO2/j;", "U", "(LO2/j;)LO2/j;", "LO2/c;", "importData", "", "LL/a;", "selectedCategories", "Le7/E;", "F", "(LO2/c;Ljava/util/List;)V", "LO2/i$a;", "M", "(LO2/i$a;LO2/j;)LO2/j;", "T", "b0", "LO2/i$b;", "N", "(LO2/i$b;LO2/j;)LO2/j;", "V", "c0", "Y", "Q", "X", "P", "Z", "R", "d0", "a0", "LO2/i$j;", "W", "(LO2/i$j;LO2/j;)LO2/j;", "LO2/l;", "pendingImport", "m0", "(LO2/l;)LO2/c;", "LO2/m;", "pendingCheck", "G", "(LO2/m;LO2/j;)V", "e0", "S", "O", "", "LO2/n;", "skipped", "LO2/k;", "z", "(LO2/c;Ljava/util/Set;)LO2/k;", "B", "C", "D", "E", "y", "(Ljava/util/Set;)LO2/k;", "LL/d;", "dataToImpEx", "categories", "LO2/a;", "w", "(LL/d;Ljava/util/List;)Ljava/util/List;", "Lp1/d;", "H", "()Ljava/util/List;", "", "I", "()Ljava/lang/String;", "LO2/o;", "q0", "()LO2/o;", "", "o0", "(LO2/c;)Z", "n0", "p0", "v", "(LO2/j;)Z", "k", "()LO2/j;", "k0", "(LO2/i;)V", "", "l0", "()I", "generation", "i0", "(I)Z", "r0", "(I)V", "j0", "()Z", "x", "()V", "K", "e", "LL/q;", "f", "LJ/i;", "g", "Lcom/adguard/android/management/filtering/a;", "h", "LH/x;", IntegerTokenConverter.CONVERTER_KEY, "LQ0/a;", "j", "LZ0/a;", "La1/a;", "l", "LC2/a;", "m", "Lo/a;", "n", "LD1/h;", "o", "Lm3/e;", "Ljava/util/concurrent/atomic/AtomicInteger;", "p", "Ljava/util/concurrent/atomic/AtomicInteger;", "dialogGeneration", "Ljava/util/concurrent/atomic/AtomicBoolean;", "q", "Ljava/util/concurrent/atomic/AtomicBoolean;", "dialogOnScreen", "Lm3/L;", "r", "Lm3/L;", "importExecutor", "J", "(LO2/k;)Z", "importIsOver", "L", "s", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImportViewModel extends UiStateViewModel<ImportState> {

    /* JADX INFO: renamed from: t */
    public static final Logger2 f7337t = LoggerFactory.f756a.m1215b(Reflection.m34216b(ImportViewModel.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final StorageImpExManager storageImpExManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final LocaleSwitchAssistant languageHandover;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final AtomicInteger dialogGeneration;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final AtomicBoolean dialogOnScreen;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final SerialWorkExecutor importExecutor;

    /* JADX INFO: renamed from: N2.b$b */
    /* JADX INFO: compiled from: ImportViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7352a;

        static {
            int[] iArr = new int[ImportUiState5.values().length];
            try {
                iArr[ImportUiState5.SamsungPayUsageAccess.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImportUiState5.SamsungPayAlarms.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImportUiState5.FirewallUsageAccess.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImportUiState5.WatchdogAlarms.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f7352a = iArr;
        }
    }

    /* JADX INFO: renamed from: N2.b$c */
    /* JADX INFO: compiled from: ImportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: N2.b$c$a */
        /* JADX INFO: compiled from: ImportViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/j;", "state", "a", "(LO2/j;)LO2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ImportState, ImportState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f7354e;

            /* JADX INFO: renamed from: N2.b$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ImportViewModel.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C10961a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f7355a;

                static {
                    int[] iArr = new int[ImportUiState5.values().length];
                    try {
                        iArr[ImportUiState5.SamsungPayUsageAccess.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ImportUiState5.SamsungPayAlarms.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ImportUiState5.FirewallUsageAccess.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ImportUiState5.WatchdogAlarms.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f7355a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImportViewModel importViewModel) {
                super(1);
                this.f7354e = importViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportState invoke(ImportState state) {
                Intrinsics3.m34267g(state, "state");
                ImportViewModel.f7337t.info("The dialog is shown, " + ImportViewModel2.m8530d(state));
                state.m9163g(false);
                if (state.getDataForImport() == null) {
                    return state;
                }
                ImportUiState5 pendingSettingsCheck = state.getPendingSettingsCheck();
                int i10 = pendingSettingsCheck == null ? -1 : C10961a.f7355a[pendingSettingsCheck.ordinal()];
                if (i10 != -1) {
                    if (i10 == 1) {
                        state = this.f7354e.m8490Q(state);
                    } else if (i10 == 2) {
                        state = this.f7354e.m8489P(state);
                    } else if (i10 == 3) {
                        state = this.f7354e.m8491R(state);
                    } else {
                        if (i10 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        state = this.f7354e.m8492S(state);
                    }
                }
                ImportViewModel.f7337t.info("The pending settings result is processed, " + ImportViewModel2.m8530d(state));
                return state;
            }
        }

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImportViewModel.this.m7884g().m28164d(new a(ImportViewModel.this));
        }
    }

    /* JADX INFO: renamed from: N2.b$d */
    /* JADX INFO: compiled from: ImportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RequisiteForImport f7357i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DataForImport f7358j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<Category> f7359k;

        /* JADX INFO: renamed from: N2.b$d$a */
        /* JADX INFO: compiled from: ImportViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/j;", "state", "a", "(LO2/j;)LO2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ImportState, ImportState> {

            /* JADX INFO: renamed from: e */
            public static final a f7360e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportState invoke(ImportState state) {
                Intrinsics3.m34267g(state, "state");
                if (!(state.getUi() instanceof ImportUiState4.Categories)) {
                    return state;
                }
                state.m9162f(null);
                state.m9166j(ImportUiState4.f.b.f7724a);
                return state;
            }
        }

        /* JADX INFO: renamed from: N2.b$d$b */
        /* JADX INFO: compiled from: ImportViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/j;", "state", "a", "(LO2/j;)LO2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ImportState, ImportState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DataForImport f7361e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<Category> f7362i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ImportViewModel f7363j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(DataForImport dataForImport, List<? extends Category> list, ImportViewModel importViewModel) {
                super(1);
                this.f7361e = dataForImport;
                this.f7362i = list;
                this.f7363j = importViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportState invoke(ImportState state) {
                Intrinsics3.m34267g(state, "state");
                if (!(state.getUi() instanceof ImportUiState4.Categories)) {
                    return state;
                }
                DataForImport dataForImportM9134b = DataForImport.m9134b(this.f7361e, null, null, null, this.f7362i, 7, null);
                state.m9162f(dataForImportM9134b);
                if (this.f7363j.m8519v(state)) {
                    state.m9163g(true);
                    this.f7363j.languageHandover.mo1083b();
                }
                state.m9166j(ImportViewModel.m8463A(this.f7363j, dataForImportM9134b, null, 2, null));
                return state;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(RequisiteForImport requisiteForImport, DataForImport dataForImport, List<? extends Category> list) {
            super(0);
            this.f7357i = requisiteForImport;
            this.f7358j = dataForImport;
            this.f7359k = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            try {
                ImportViewModel.this.storageImpExManager.mo7332b(this.f7357i);
                ImportViewModel.this.m7884g().m28164d(new b(this.f7358j, this.f7359k, ImportViewModel.this));
            } catch (Throwable th) {
                Function2.m34361a().mo40893invoke(th, "import-execute");
                ImportViewModel.f7337t.error("Import failed", th);
                ImportViewModel.this.m7884g().m28164d(a.f7360e);
            }
        }
    }

    /* JADX INFO: renamed from: N2.b$e */
    /* JADX INFO: compiled from: ImportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImportUiState2 f7365i;

        /* JADX INFO: renamed from: N2.b$e$a */
        /* JADX INFO: compiled from: ImportViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/j;", "state", "a", "(LO2/j;)LO2/j;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ImportState, ImportState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImportViewModel f7366e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImportUiState2 f7367i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImportViewModel importViewModel, ImportUiState2 importUiState2) {
                super(1);
                this.f7366e = importViewModel;
                this.f7367i = importUiState2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ImportState invoke(ImportState state) {
                Intrinsics3.m34267g(state, "state");
                ImportState importStateM8506g0 = this.f7366e.m8506g0(this.f7367i, state);
                ImportUiState2 importUiState2 = this.f7367i;
                ImportViewModel.f7337t.info("Action '" + importUiState2.getClass().getSimpleName() + "' applied, " + ImportViewModel2.m8530d(importStateM8506g0));
                return importStateM8506g0;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ImportUiState2 importUiState2) {
            super(0);
            this.f7365i = importUiState2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ImportViewModel.this.m7884g().m28164d(new a(ImportViewModel.this, this.f7365i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImportViewModel(StorageImpExManager storageImpExManager, HttpsFilteringManager httpsFilteringManager, FilteringManager filteringManager, FirewallManager firewallManager, ProcessManager processManager, SamsungPayManager samsungPayManager, SettingsManager settingsManager, LocaleSwitchAssistant languageHandover, AndroidPermissionManager androidPermissionManager, Links links, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager, "import-dialog", threading);
        Intrinsics3.m34267g(storageImpExManager, "storageImpExManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(languageHandover, "languageHandover");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.storageImpExManager = storageImpExManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.filteringManager = filteringManager;
        this.firewallManager = firewallManager;
        this.processManager = processManager;
        this.samsungPayManager = samsungPayManager;
        this.settingsManager = settingsManager;
        this.languageHandover = languageHandover;
        this.androidPermissionManager = androidPermissionManager;
        this.links = links;
        this.bus = bus;
        this.dialogGeneration = new AtomicInteger();
        this.dialogOnScreen = new AtomicBoolean(false);
        this.importExecutor = threading.mo34954b("import-execute");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ ImportUiState4 m8463A(ImportViewModel importViewModel, DataForImport dataForImport, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = Sets2.m28321d();
        }
        return importViewModel.m8522z(dataForImport, set);
    }

    /* JADX INFO: renamed from: w */
    private final List<CategoryItem> m8474w(DataToImpEx dataToImpEx, List<? extends Category> categories) {
        Integer numValueOf;
        List<Tuples<ExtensionImpExEntry, Extension>> listM11713b;
        List listM28627p = Collections4.m28627p(Category.AdBlocking, Category.Annoyances, Category.Dns, Category.Tracking);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(categories, 10));
        for (Category category : categories) {
            Integer numValueOf2 = (category != Category.Extensions || (listM11713b = dataToImpEx.getExtensionsSettings().m11713b()) == null) ? null : Integer.valueOf(listM11713b.size());
            if (category == Category.Firewall) {
                FirewallSettingsImpExData firewallSettings = dataToImpEx.getFirewallSettings();
                int size = firewallSettings.getGlobalRule() != null ? 1 : 0;
                List<PersistentCustomFirewallRuleBundle> listM13384b = firewallSettings.m13384b();
                if (listM13384b != null) {
                    size += listM13384b.size();
                }
                Unit unit = Unit.f31232a;
                numValueOf = Integer.valueOf(size);
            } else {
                numValueOf = null;
            }
            arrayList.add(new CategoryItem(category, true, true, numValueOf2, numValueOf, listM28627p.contains(category) && categories.contains(Category.Filters)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    public final ImportUiState4 m8475B(DataForImport importData, Set<? extends ImportUiState6> skipped) {
        return (importData.m9137d().contains(Category.NetworkSettings) && Intrinsics3.m34262b(importData.getRequisite().getDataToImport().getHttpsFilteringSettings().getHttpsFilteringEnabled(), Boolean.TRUE) && (this.httpsFilteringManager.mo6546B4().m6683d() ^ true)) ? ImportUiState4.c.f7719a : m8476C(importData, skipped);
    }

    /* JADX INFO: renamed from: C */
    public final ImportUiState4 m8476C(DataForImport importData, Set<? extends ImportUiState6> skipped) {
        if (m8515o0(importData)) {
            return new ImportUiState4.SamsungPayPermissions(this.processManager.mo10118b(), this.androidPermissionManager.mo35461a());
        }
        return m8514n0(importData) ? ImportUiState4.m.f7734a : m8478E(importData, skipped);
    }

    /* JADX INFO: renamed from: D */
    public final ImportUiState4 m8477D(DataForImport importData, Set<? extends ImportUiState6> skipped) {
        return m8514n0(importData) ? ImportUiState4.m.f7734a : m8478E(importData, skipped);
    }

    /* JADX INFO: renamed from: E */
    public final ImportUiState4 m8478E(DataForImport importData, Set<? extends ImportUiState6> skipped) {
        return m8516p0(importData) ? ImportUiState4.o.f7736a : m8521y(skipped);
    }

    /* JADX INFO: renamed from: F */
    public final void m8479F(DataForImport importData, List<? extends Category> selectedCategories) {
        this.importExecutor.mo34931d(new d(new RequisiteForImport(importData.getRequisite().getStorage(), importData.getRequisite().getDataToImport(), _Collections.m28198b1(selectedCategories)), importData, selectedCategories));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0049 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX INFO: renamed from: G */
    public final void m8480G(ImportUiState5 pendingCheck, ImportState state) {
        int i10;
        ImportUiState6 importUiState6;
        int[] iArr = b.f7352a;
        int i11 = iArr[pendingCheck.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!this.androidPermissionManager.mo35461a()) {
                        Set<ImportUiState6> setM9160d = state.m9160d();
                        i10 = iArr[pendingCheck.ordinal()];
                        if (i10 != 1 || i10 == 2) {
                            importUiState6 = ImportUiState6.SamsungPay;
                        } else if (i10 == 3) {
                            importUiState6 = ImportUiState6.Firewall;
                        } else {
                            if (i10 != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            importUiState6 = ImportUiState6.Watchdog;
                        }
                        state.m9165i(_Sets.m28330m(setM9160d, importUiState6));
                    }
                } else if (!this.processManager.mo10118b()) {
                    Set<ImportUiState6> setM9160d2 = state.m9160d();
                    i10 = iArr[pendingCheck.ordinal()];
                    if (i10 != 1) {
                        importUiState6 = ImportUiState6.SamsungPay;
                    } else {
                        importUiState6 = ImportUiState6.SamsungPay;
                    }
                    state.m9165i(_Sets.m28330m(setM9160d2, importUiState6));
                }
            } else if (!this.androidPermissionManager.mo35461a()) {
                Set<ImportUiState6> setM9160d3 = state.m9160d();
                i10 = iArr[pendingCheck.ordinal()];
                if (i10 != 1) {
                    importUiState6 = ImportUiState6.SamsungPay;
                } else {
                    importUiState6 = ImportUiState6.SamsungPay;
                }
                state.m9165i(_Sets.m28330m(setM9160d3, importUiState6));
            }
        } else if (!this.processManager.mo10118b()) {
            Set<ImportUiState6> setM9160d4 = state.m9160d();
            i10 = iArr[pendingCheck.ordinal()];
            if (i10 != 1) {
                importUiState6 = ImportUiState6.SamsungPay;
            } else {
                importUiState6 = ImportUiState6.SamsungPay;
            }
            state.m9165i(_Sets.m28330m(setM9160d4, importUiState6));
        }
        state.m9164h(null);
        state.m9166j(m8521y(state.m9160d()));
    }

    /* JADX INFO: renamed from: H */
    public final List<FilterWithMeta> m8481H() {
        Set<Integer> setMo16568p7 = this.filteringManager.mo16568p7();
        List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(FilterGroup.Annoyances);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo16512X5) {
            if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj2).m37226b()))) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: I */
    public final String m8482I() {
        return this.links.mo1652i();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m8483J(ImportUiState4 importUiState4) {
        return (importUiState4 instanceof ImportUiState4.l) || (importUiState4 instanceof ImportUiState4.d) || (importUiState4 instanceof ImportUiState4.k) || (importUiState4 instanceof ImportUiState4.PartialSuccess) || (importUiState4 instanceof ImportUiState4.f);
    }

    /* JADX INFO: renamed from: K */
    public final String m8484K() {
        return this.links.mo1656m("import");
    }

    /* JADX INFO: renamed from: L */
    public final ImportState m8485L() {
        ImportState importStateM34994a = m7883f().m13805b().m34994a();
        return importStateM34994a == null ? mo5657d() : importStateM34994a;
    }

    /* JADX INFO: renamed from: M */
    public final ImportState m8486M(ImportUiState2.ApplyAnnoyances action, ImportState state) {
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null) {
            return state;
        }
        ImportUiState4 ui = state.getUi();
        ImportUiState4.AnnoyancesConsent annoyancesConsent = ui instanceof ImportUiState4.AnnoyancesConsent ? (ImportUiState4.AnnoyancesConsent) ui : null;
        if (annoyancesConsent == null) {
            return state;
        }
        this.filteringManager.mo16484H7(action.getEnabled());
        if (action.getEnabled()) {
            FilteringManager filteringManager = this.filteringManager;
            List<FilterWithMeta> listM9167a = annoyancesConsent.m9167a();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM9167a, 10));
            Iterator<T> it = listM9167a.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
            }
            filteringManager.mo16490L9(arrayList);
        } else {
            state.m9165i(_Sets.m28330m(state.m9160d(), ImportUiState6.Annoyances));
        }
        state.m9166j(m8475B(dataForImport, state.m9160d()));
        return state;
    }

    /* JADX INFO: renamed from: N */
    public final ImportState m8487N(ImportUiState2.CaInstallationResult action, ImportState state) {
        ImportUiState4 importUiState4;
        if (action.getInstalled()) {
            this.bus.mo35001a(Reflection.m34216b(CheckHttpsCaEvent.class), CheckHttpsCaEvent.f5536a);
            importUiState4 = this.httpsFilteringManager.mo6546B4().m6683d() ? ImportUiState4.g.f7727a : ImportUiState4.h.f7728a;
        } else {
            importUiState4 = ImportUiState4.h.f7728a;
        }
        state.m9166j(importUiState4);
        return state;
    }

    /* JADX INFO: renamed from: O */
    public final ImportState m8488O(ImportState state) {
        RequisiteForImport requisite;
        state.m9163g(false);
        state.m9164h(null);
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport != null && (requisite = dataForImport.getRequisite()) != null) {
            this.storageImpExManager.mo7336f(requisite);
        }
        state.m9162f(null);
        if (state.getUi() instanceof ImportUiState4.AnnoyancesConsent) {
            this.filteringManager.mo16484H7(false);
        }
        state.m9166j(ImportUiState4.d.f7720a);
        return state;
    }

    /* JADX INFO: renamed from: P */
    public final ImportState m8489P(ImportState state) {
        DataForImport dataForImport;
        ImportUiState4 importUiState4M8477D;
        if (state.getPendingSettingsCheck() != ImportUiState5.SamsungPayAlarms || (dataForImport = state.getDataForImport()) == null) {
            return state;
        }
        boolean zMo35461a = this.androidPermissionManager.mo35461a();
        state.m9164h(null);
        state.m9163g(false);
        if (this.processManager.mo10118b()) {
            importUiState4M8477D = !zMo35461a ? ImportUiState4.a.f7716a : m8477D(dataForImport, state.m9160d());
        } else {
            importUiState4M8477D = ImportUiState4.n.f7735a;
        }
        state.m9166j(importUiState4M8477D);
        return state;
    }

    /* JADX INFO: renamed from: Q */
    public final ImportState m8490Q(ImportState state) {
        DataForImport dataForImport;
        ImportUiState4 importUiState4M8477D;
        if (state.getPendingSettingsCheck() != ImportUiState5.SamsungPayUsageAccess || (dataForImport = state.getDataForImport()) == null) {
            return state;
        }
        boolean zMo10118b = this.processManager.mo10118b();
        state.m9164h(null);
        state.m9163g(false);
        boolean zMo35461a = this.androidPermissionManager.mo35461a();
        if (zMo10118b) {
            importUiState4M8477D = !zMo35461a ? ImportUiState4.a.f7716a : m8477D(dataForImport, state.m9160d());
        } else {
            importUiState4M8477D = ImportUiState4.n.f7735a;
        }
        state.m9166j(importUiState4M8477D);
        return state;
    }

    /* JADX INFO: renamed from: R */
    public final ImportState m8491R(ImportState state) {
        DataForImport dataForImport;
        if (state.getPendingSettingsCheck() == ImportUiState5.SamsungPayUsageAccess) {
            return m8490Q(state);
        }
        if (state.getPendingSettingsCheck() != ImportUiState5.FirewallUsageAccess || (dataForImport = state.getDataForImport()) == null) {
            return state;
        }
        boolean zMo10118b = this.processManager.mo10118b();
        state.m9164h(null);
        state.m9166j(zMo10118b ? m8478E(dataForImport, state.m9160d()) : ImportUiState4.m.f7734a);
        return state;
    }

    /* JADX INFO: renamed from: S */
    public final ImportState m8492S(ImportState state) {
        if (state.getPendingSettingsCheck() != ImportUiState5.WatchdogAlarms) {
            return state;
        }
        boolean zMo35461a = this.androidPermissionManager.mo35461a();
        state.m9164h(null);
        state.m9166j(zMo35461a ? m8521y(state.m9160d()) : ImportUiState4.o.f7736a);
        return state;
    }

    /* JADX INFO: renamed from: T */
    public final ImportState m8493T(ImportState state) {
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null) {
            return state;
        }
        state.m9166j(m8476C(dataForImport, state.m9160d()));
        return state;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX INFO: renamed from: U */
    public final ImportState m8494U(ImportState state) {
        ImportUiState4 ui = state.getUi();
        ImportUiState4.Categories categories = ui instanceof ImportUiState4.Categories ? (ImportUiState4.Categories) ui : null;
        if (categories != null) {
            ImportUiState4.Categories categories2 = categories.getBusy() ? null : categories;
            if (categories2 != null) {
                List<CategoryItem> listM9172d = categories2.m9172d();
                if (!(listM9172d instanceof Collection) || !listM9172d.isEmpty()) {
                    Iterator<T> it = listM9172d.iterator();
                    while (it.hasNext()) {
                        if (((CategoryItem) it.next()).getChecked()) {
                            DataForImport dataForImport = state.getDataForImport();
                            if (dataForImport == null) {
                                return state;
                            }
                            List<CategoryItem> listM9172d2 = categories2.m9172d();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : listM9172d2) {
                                if (((CategoryItem) obj).getChecked()) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(((CategoryItem) it2.next()).getCategory());
                            }
                            List<CategoryItem> listM9172d3 = categories2.m9172d();
                            ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(listM9172d3, 10));
                            Iterator<T> it3 = listM9172d3.iterator();
                            while (it3.hasNext()) {
                                arrayList3.add(CategoryItem.m9124b((CategoryItem) it3.next(), null, false, false, null, null, false, 59, null));
                            }
                            state.m9166j(categories2.m9170a(arrayList3, true));
                            m8479F(dataForImport, arrayList2);
                            return state;
                        }
                    }
                }
            }
        }
        return state;
    }

    /* JADX INFO: renamed from: V */
    public final ImportState m8495V(ImportState state) {
        ImportUiState4 importUiState4M8477D;
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null) {
            return state;
        }
        boolean zMo10118b = this.processManager.mo10118b();
        boolean zMo35461a = this.androidPermissionManager.mo35461a();
        if (zMo10118b) {
            importUiState4M8477D = !zMo35461a ? ImportUiState4.a.f7716a : m8477D(dataForImport, state.m9160d());
        } else {
            importUiState4M8477D = ImportUiState4.n.f7735a;
        }
        state.m9166j(importUiState4M8477D);
        return state;
    }

    /* JADX INFO: renamed from: W */
    public final ImportState m8496W(ImportUiState2.FinalizePermissionCheckAfterRestore action, ImportState state) {
        PendingImport pendingImport = action.getPendingImport();
        state.m9165i(pendingImport.m9178c());
        state.m9164h(pendingImport.getPendingCheck());
        DataForImport dataForImportM8513m0 = m8513m0(pendingImport);
        if (dataForImportM8513m0 == null) {
            m8480G(pendingImport.getPendingCheck(), state);
            return state;
        }
        state.m9162f(dataForImportM8513m0);
        int i10 = b.f7352a[pendingImport.getPendingCheck().ordinal()];
        if (i10 == 1) {
            return m8490Q(state);
        }
        if (i10 == 2) {
            return m8489P(state);
        }
        if (i10 == 3) {
            return m8491R(state);
        }
        if (i10 == 4) {
            return m8492S(state);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: X */
    public final ImportState m8497X(ImportState state) {
        return ImportViewModel2.m8529c(state, ImportUiState5.SamsungPayAlarms);
    }

    /* JADX INFO: renamed from: Y */
    public final ImportState m8498Y(ImportState state) {
        return ImportViewModel2.m8529c(state, ImportUiState5.SamsungPayUsageAccess);
    }

    /* JADX INFO: renamed from: Z */
    public final ImportState m8499Z(ImportState state) {
        return ImportViewModel2.m8529c(state, ImportUiState5.FirewallUsageAccess);
    }

    /* JADX INFO: renamed from: a0 */
    public final ImportState m8500a0(ImportState state) {
        return ImportViewModel2.m8529c(state, ImportUiState5.WatchdogAlarms);
    }

    /* JADX INFO: renamed from: b0 */
    public final ImportState m8501b0(ImportState state) {
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null) {
            return state;
        }
        state.m9165i(_Sets.m28330m(state.m9160d(), ImportUiState6.HttpsFiltering));
        state.m9166j(m8476C(dataForImport, state.m9160d()));
        return state;
    }

    /* JADX INFO: renamed from: c0 */
    public final ImportState m8502c0(ImportState state) {
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null) {
            return state;
        }
        state.m9165i(_Sets.m28330m(state.m9160d(), ImportUiState6.SamsungPay));
        state.m9166j(m8477D(dataForImport, state.m9160d()));
        return state;
    }

    /* JADX INFO: renamed from: d0 */
    public final ImportState m8503d0(ImportState state) {
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null) {
            return state;
        }
        state.m9165i(_Sets.m28330m(state.m9160d(), ImportUiState6.Firewall));
        state.m9166j(m8478E(dataForImport, state.m9160d()));
        return state;
    }

    /* JADX INFO: renamed from: e0 */
    public final ImportState m8504e0(ImportState state) {
        state.m9165i(_Sets.m28330m(state.m9160d(), ImportUiState6.Watchdog));
        state.m9166j(m8521y(state.m9160d()));
        return state;
    }

    /* JADX INFO: renamed from: f0 */
    public final ImportState m8505f0(ImportUiState2.Start action, ImportState state) {
        DataForImport dataForImport = state.getDataForImport();
        if (Intrinsics3.m34262b(dataForImport != null ? dataForImport.getUri() : null, action.getUri()) && !m8483J(state.getUi())) {
            return state;
        }
        state.m9165i(Sets2.m28321d());
        state.m9164h(null);
        state.m9163g(false);
        ThemeSnapshot themeSnapshotM8517q0 = m8517q0();
        CollectRequisiteImportResult collectRequisiteImportResultMo7334d = this.storageImpExManager.mo7334d(action.getUri());
        if (collectRequisiteImportResultMo7334d instanceof CollectRequisiteImportResult.RequisiteIsCollected) {
            RequisiteForImport requisite = ((CollectRequisiteImportResult.RequisiteIsCollected) collectRequisiteImportResultMo7334d).getRequisite();
            if (requisite.m32951a().isEmpty()) {
                state.m9162f(null);
                state.m9166j(ImportUiState4.f.a.f7723a);
            } else {
                List<CategoryItem> listM8474w = m8474w(requisite.getDataToImport(), requisite.m32951a());
                state.m9162f(new DataForImport(action.getUri(), requisite, themeSnapshotM8517q0, Collections4.m28624m()));
                state.m9166j(new ImportUiState4.Categories(listM8474w, false));
            }
        } else if ((collectRequisiteImportResultMo7334d instanceof CollectRequisiteImportResult.e) || (collectRequisiteImportResultMo7334d instanceof CollectRequisiteImportResult.a)) {
            state.m9162f(null);
            state.m9166j(ImportUiState4.f.d.f7726a);
        } else if (collectRequisiteImportResultMo7334d instanceof CollectRequisiteImportResult.d) {
            state.m9162f(null);
            state.m9166j(ImportUiState4.f.c.f7725a);
        } else {
            state.m9162f(null);
            state.m9166j(ImportUiState4.f.b.f7724a);
        }
        return state;
    }

    /* JADX INFO: renamed from: g0 */
    public final ImportState m8506g0(ImportUiState2 action, ImportState state) {
        if (action instanceof ImportUiState2.Start) {
            return m8505f0((ImportUiState2.Start) action, state);
        }
        if (action instanceof ImportUiState2.ToggleCategory) {
            return m8507h0((ImportUiState2.ToggleCategory) action, state);
        }
        if (action instanceof ImportUiState2.ApplyAnnoyances) {
            return m8486M((ImportUiState2.ApplyAnnoyances) action, state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.h.f7695a)) {
            return m8493T(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.q.f7704a)) {
            return m8501b0(state);
        }
        if (action instanceof ImportUiState2.CaInstallationResult) {
            return m8487N((ImportUiState2.CaInstallationResult) action, state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.i.f7696a)) {
            return m8495V(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.r.f7705a)) {
            return m8502c0(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.m.f7700a)) {
            return m8498Y(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.k.f7698a)) {
            return m8497X(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.d.f7691a)) {
            return m8489P(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.l.f7699a)) {
            return m8499Z(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.e.f7692a)) {
            return m8491R(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.s.f7706a)) {
            return m8503d0(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.n.f7701a)) {
            return m8500a0(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.t.f7707a)) {
            return m8504e0(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.f.f7693a)) {
            return m8492S(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.g.f7694a)) {
            return m8494U(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.c.f7690a)) {
            return m8488O(state);
        }
        if (Intrinsics3.m34262b(action, ImportUiState2.p.f7703a) || Intrinsics3.m34262b(action, ImportUiState2.o.f7702a)) {
            return state;
        }
        if (action instanceof ImportUiState2.FinalizePermissionCheckAfterRestore) {
            return m8496W((ImportUiState2.FinalizePermissionCheckAfterRestore) action, state);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h0 */
    public final ImportState m8507h0(ImportUiState2.ToggleCategory action, ImportState state) {
        ImportUiState4 ui = state.getUi();
        ImportUiState4.Categories categories = ui instanceof ImportUiState4.Categories ? (ImportUiState4.Categories) ui : null;
        if (categories != null) {
            if (categories.getBusy()) {
                categories = null;
            }
            if (categories != null) {
                List<CategoryItem> listM9172d = categories.m9172d();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM9172d, 10));
                for (CategoryItem categoryItemM9124b : listM9172d) {
                    if (categoryItemM9124b.getCategory() == action.getCategory()) {
                        categoryItemM9124b = CategoryItem.m9124b(categoryItemM9124b, null, action.getChecked(), false, null, null, false, 61, null);
                    }
                    arrayList.add(categoryItemM9124b);
                }
                state.m9166j(ImportUiState4.Categories.m9169b(categories, arrayList, false, 2, null));
            }
        }
        return state;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m8508i0(int generation) {
        return this.dialogGeneration.get() == generation;
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m8509j0() {
        return this.dialogOnScreen.get();
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ImportState mo5657d() {
        return new ImportState(null, ImportUiState4.l.f7733a, null, null, false, 28, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m8511k0(ImportUiState2 action) {
        Intrinsics3.m34267g(action, "action");
        getSerial().mo34931d(new e(action));
    }

    /* JADX INFO: renamed from: l0 */
    public final int m8512l0() {
        this.dialogOnScreen.set(true);
        int iIncrementAndGet = this.dialogGeneration.incrementAndGet();
        f7337t.info("The dialog instance #" + iIncrementAndGet + " is registered");
        return iIncrementAndGet;
    }

    /* JADX INFO: renamed from: m0 */
    public final DataForImport m8513m0(PendingImport pendingImport) {
        CollectRequisiteImportResult collectRequisiteImportResultMo7334d = this.storageImpExManager.mo7334d(pendingImport.getUri());
        if (collectRequisiteImportResultMo7334d instanceof CollectRequisiteImportResult.RequisiteIsCollected) {
            return new DataForImport(pendingImport.getUri(), ((CollectRequisiteImportResult.RequisiteIsCollected) collectRequisiteImportResultMo7334d).getRequisite(), m8517q0(), pendingImport.m9177b());
        }
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m8514n0(DataForImport importData) {
        return importData.m9137d().contains(Category.Firewall) && Intrinsics3.m34262b(importData.getRequisite().getDataToImport().getFirewallSettings().getEnabled(), Boolean.TRUE) && !this.processManager.mo10118b();
    }

    /* JADX INFO: renamed from: o0 */
    public final boolean m8515o0(DataForImport importData) {
        if (AndroidVersion.f36465a.m33751h() && importData.m9137d().contains(Category.AdvancedSettings) && Intrinsics3.m34262b(importData.getRequisite().getDataToImport().getSamsungPaySettings().getEnableSamsungPayDetection(), Boolean.TRUE)) {
            return (this.processManager.mo10118b() && this.androidPermissionManager.mo35461a()) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m8516p0(DataForImport importData) {
        return AndroidVersion.f36465a.m33751h() && importData.m9137d().contains(Category.GeneralSettings) && Intrinsics3.m34262b(importData.getRequisite().getDataToImport().getSettings().getWatchdogEnabled(), Boolean.TRUE) && !this.androidPermissionManager.mo35461a();
    }

    /* JADX INFO: renamed from: q0 */
    public final ThemeSnapshot m8517q0() {
        return new ThemeSnapshot(this.settingsManager.mo14271e(), this.settingsManager.mo14249J3(), this.settingsManager.mo14239C2());
    }

    /* JADX INFO: renamed from: r0 */
    public final void m8518r0(int generation) {
        if (m8508i0(generation)) {
            this.dialogOnScreen.set(false);
        }
    }

    /* JADX INFO: renamed from: v */
    public final boolean m8519v(ImportState state) {
        ThemeSnapshot themeSnapshot;
        DataForImport dataForImport = state.getDataForImport();
        if (dataForImport == null || (themeSnapshot = dataForImport.getThemeSnapshot()) == null) {
            return false;
        }
        return !Intrinsics3.m34262b(m8517q0(), themeSnapshot);
    }

    /* JADX INFO: renamed from: x */
    public final void m8520x() {
        getSerial().mo34931d(new c());
    }

    /* JADX INFO: renamed from: y */
    public final ImportUiState4 m8521y(Set<? extends ImportUiState6> skipped) {
        return skipped.isEmpty() ^ true ? new ImportUiState4.PartialSuccess(skipped) : ImportUiState4.k.f7732a;
    }

    /* JADX INFO: renamed from: z */
    public final ImportUiState4 m8522z(DataForImport importData, Set<? extends ImportUiState6> skipped) {
        boolean zContains = importData.m9137d().contains(Category.Annoyances);
        Boolean annoyancesBlockingEnabled = importData.getRequisite().getDataToImport().getFilteringSettings().getAnnoyancesBlockingEnabled();
        Boolean bool = Boolean.TRUE;
        boolean zM34262b = Intrinsics3.m34262b(annoyancesBlockingEnabled, bool);
        List<FilterWithMeta> listM8481H = m8481H();
        if (zContains && zM34262b && (!listM8481H.isEmpty())) {
            return new ImportUiState4.AnnoyancesConsent(listM8481H, m8482I());
        }
        return (importData.m9137d().contains(Category.NetworkSettings) && Intrinsics3.m34262b(importData.getRequisite().getDataToImport().getHttpsFilteringSettings().getHttpsFilteringEnabled(), bool) && (this.httpsFilteringManager.mo6546B4().m6683d() ^ true)) ? ImportUiState4.c.f7719a : m8476C(importData, skipped);
    }
}
