package p511L3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p112M3.RecyclerDataManager;
import p188U7.Sequence2;
import p188U7._Sequences;
import p376m6.Unit;
import p386n6._Collections;
import p402p2.SerialWorkExecutor;
import p402p2.SerialWorkExecutor2;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L3.n, reason: use source file name */
/* JADX INFO: compiled from: RecyclerAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0099\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001D\u0018\u0000 \u001f2\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004<>?5BU\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\b\u0010\u0010\u0011BC\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J#\u0010%\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!H\u0016¢\u0006\u0004\b%\u0010'J3\u0010+\u001a\u00020\u00072\u0010\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020(2\u0010\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00072\u0010\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020!¢\u0006\u0004\b.\u0010'J\u000f\u0010/\u001a\u00020\u0015H\u0000¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u0015*\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b3\u00104J+\u00105\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0018\u00010!H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u0007*\u00020\u00032\n\u00107\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010=R&\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u00060AR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010ER\u0017\u0010K\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001b\u0010O\u001a\u00060LR\u00020\u00008\u0006¢\u0006\f\n\u0004\bI\u0010M\u001a\u0004\bG\u0010NR0\u0010S\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150Pj\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015`Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010RR\u0016\u0010W\u001a\u0004\u0018\u00010T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010Z\u001a\u00020X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010Y¨\u0006["}, m19802d2 = {"LL3/n;", "Landroidx/recyclerview/widget/ListAdapter;", "LL3/p;", "LL3/v;", "LM3/c;", "recyclerDataManager", "Lkotlin/Function0;", "Lm6/E;", "updateDividers", "LU7/h;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getViewHoldersToRebind", "", "addAnchor", "Lkotlin/Function1;", "runOnMain", "<init>", "(LM3/c;LB6/a;LB6/a;ZLkotlin/jvm/functions/Function1;)V", "Lp2/K;", "main", "(LM3/c;LB6/a;LB6/a;ZLp2/K;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "l", "(Landroid/view/ViewGroup;I)LL3/v;", "holder", "k", "(LL3/v;I)V", "", "list", "Ljava/lang/Runnable;", "commitCallback", "submitList", "(Ljava/util/List;Ljava/lang/Runnable;)V", "(Ljava/util/List;)V", "", "previousList", "currentList", "onCurrentListChanged", "(Ljava/util/List;Ljava/util/List;)V", "entities", "o", IntegerTokenConverter.CONVERTER_KEY, "()I", "m", "()V", "n", "(LL3/p;)I", "e", "(Ljava/util/List;)Ljava/util/List;", "entity", "f", "(LL3/v;LL3/p;)V", "a", "LM3/c;", "b", "LB6/a;", "c", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "LL3/n$e;", "LL3/n$e;", "filter", "L3/n$c$a", "LL3/n$c$a;", "entitiesDiffer", "g", "Z", "h", "()Z", "hasAnchor", "LL3/n$d;", "LL3/n$d;", "()LL3/n$d;", "assistant", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "entityTypes", "LL3/b;", "j", "LL3/b;", "anchorEntity", "", "()Ljava/lang/String;", "typesKeys", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RecyclerAdapter extends ListAdapter<RecyclerEntities3<?>, UniversalViewHolder> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final AsyncLoggerDecorator f2908l = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(RecyclerAdapter.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RecyclerDataManager recyclerDataManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<Unit> updateDividers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<Sequence2<RecyclerView.ViewHolder>> getViewHoldersToRebind;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Function1<InterfaceC0107a<Unit>, Unit> runOnMain;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final e filter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Companion.a entitiesDiffer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean hasAnchor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final d assistant;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Integer, Integer> entityTypes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RecyclerEntities anchorEntity;

    /* JADX INFO: renamed from: L3.n$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lkotlin/Function0;", "Lm6/E;", "it", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SerialWorkExecutor f2919e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(SerialWorkExecutor serialWorkExecutor) {
            super(1);
            this.f2919e = serialWorkExecutor;
        }

        /* JADX INFO: renamed from: a */
        public final void m3572a(InterfaceC0107a<Unit> it) {
            Intrinsics.m19859f(it, "it");
            SerialWorkExecutor2.m22971a(this.f2919e, it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m3572a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: L3.n$b */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0096\u0004\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LL3/n$b;", "", "<init>", "(LL3/n;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public class b {
        public b() {
        }
    }

    /* JADX INFO: renamed from: L3.n$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LL3/n$c;", "", "<init>", "()V", "L3/n$c$a", "b", "()LL3/n$c$a;", "LF2/a;", "LOG", "LF2/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: L3.n$c$a */
        /* JADX INFO: compiled from: RecyclerAdapter.kt */
        @Metadata(m19801d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001J'\u0010\u0006\u001a\u00020\u00052\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u00020\u00052\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m19802d2 = {"L3/n$c$a", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "LL3/p;", "oldItem", "newItem", "", "b", "(LL3/p;LL3/p;)Z", "a", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class a extends DiffUtil.ItemCallback<RecyclerEntities3<?>> {
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public boolean areContentsTheSame(RecyclerEntities3<?> oldItem, RecyclerEntities3<?> newItem) {
                Function1<T, Boolean> function1M3583a;
                Intrinsics.m19859f(oldItem, "oldItem");
                Intrinsics.m19859f(newItem, "newItem");
                Companion unused = RecyclerAdapter.INSTANCE;
                try {
                    if (oldItem.m3583a() == null || newItem == null || (function1M3583a = oldItem.m3583a()) == 0) {
                        return true;
                    }
                    return function1M3583a.invoke(newItem).booleanValue();
                } catch (Throwable unused2) {
                    return true;
                }
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002b A[PHI: r2
  0x002b: PHI (r2v2 'oldItem' java.lang.Object) = (r2v1 'oldItem' ??), (r2v0 'oldItem' L3.p<?>), (r2v0 'oldItem' L3.p<?>) binds: [B:13:0x002b, B:4:0x0011, B:8:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX WARN: Type inference failed for: r2v8 */
            /* JADX WARN: Type inference failed for: r2v9 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002b -> B:14:0x002f). Please report as a decompilation issue!!! */
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean areItemsTheSame(RecyclerEntities3<?> oldItem, RecyclerEntities3<?> newItem) {
                Intrinsics.m19859f(oldItem, "oldItem");
                Intrinsics.m19859f(newItem, "newItem");
                Companion unused = RecyclerAdapter.INSTANCE;
                try {
                    if (oldItem.m3584b() == null) {
                        oldItem = Intrinsics.m19854a(oldItem, newItem);
                    } else if (newItem == null) {
                        oldItem = Intrinsics.m19854a(oldItem, newItem);
                    } else {
                        Function1 function1M3584b = oldItem.m3584b();
                        if (function1M3584b != null) {
                            oldItem = ((Boolean) function1M3584b.invoke(newItem)).booleanValue();
                        } else {
                            oldItem = Intrinsics.m19854a(oldItem, newItem);
                        }
                    }
                } catch (Throwable unused2) {
                }
                return oldItem;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final a m3574b() {
            return new a();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: L3.n$d */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LL3/n$d;", "LL3/n$b;", "LL3/n;", "<init>", "(LL3/n;)V", "", "position", "LL3/p;", "a", "(I)LL3/p;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class d extends b {
        public d() {
            super();
        }

        /* JADX INFO: renamed from: a */
        public final RecyclerEntities3<?> m3577a(int position) {
            List<RecyclerEntities3<?>> currentList = RecyclerAdapter.this.getCurrentList();
            Intrinsics.m19858e(currentList, "getCurrentList(...)");
            return (RecyclerEntities3) _Collections.m21926p0(currentList, position);
        }
    }

    /* JADX INFO: renamed from: L3.n$e */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LL3/n$e;", "Landroid/widget/Filter;", "<init>", "(LL3/n;)V", "", "constraint", "Landroid/widget/Filter$FilterResults;", "performFiltering", "(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults;", "results", "Lm6/E;", "publishResults", "(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class e extends Filter {
        public e() {
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence constraint) {
            List<RecyclerEntities3<?>> listM4092e = RecyclerAdapter.this.recyclerDataManager.m4092e();
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = listM4092e;
            filterResults.count = listM4092e.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence constraint, Filter.FilterResults results) {
            Object obj = results != null ? results.values : null;
            List<? extends RecyclerEntities3<?>> list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                RecyclerAdapter.this.m3571o(list);
            }
        }
    }

    /* JADX INFO: renamed from: L3.n$f */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"L3/n$f", "Landroidx/core/view/AccessibilityDelegateCompat;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Lm6/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerEntities3<?> f2923a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RecyclerAdapter f2924b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ UniversalViewHolder f2925c;

        public f(RecyclerEntities3<?> recyclerEntities3, RecyclerAdapter recyclerAdapter, UniversalViewHolder universalViewHolder) {
            this.f2923a = recyclerEntities3;
            this.f2924b = recyclerAdapter;
            this.f2925c = universalViewHolder;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            Intrinsics.m19859f(host, "host");
            Intrinsics.m19859f(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            if (!this.f2923a.getIsVisibleForTalkBack()) {
                info.setCollectionItemInfo(null);
                return;
            }
            AccessibilityNodeInfoCompat.CollectionItemInfoCompat collectionItemInfo = info.getCollectionItemInfo();
            if (collectionItemInfo != null) {
                List<RecyclerEntities3<?>> listSubList = this.f2924b.getCurrentList().subList(0, this.f2925c.getAdapterPosition());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSubList) {
                    if (((RecyclerEntities3) obj).getIsVisibleForTalkBack()) {
                        arrayList.add(obj);
                    }
                }
                info.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(arrayList.size(), collectionItemInfo.getRowSpan(), collectionItemInfo.getColumnIndex(), collectionItemInfo.getColumnSpan(), info.isHeading(), collectionItemInfo.isSelected()));
            }
        }
    }

    /* JADX INFO: renamed from: L3.n$g */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "it", "LL3/v;", "a", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)LL3/v;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<RecyclerView.ViewHolder, UniversalViewHolder> {

        /* JADX INFO: renamed from: e */
        public static final g f2926e = new g();

        public g() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UniversalViewHolder invoke(RecyclerView.ViewHolder it) {
            Intrinsics.m19859f(it, "it");
            if (it instanceof UniversalViewHolder) {
                return (UniversalViewHolder) it;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: L3.n$h */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LL3/v;", "it", "", "a", "(LL3/v;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements Function1<UniversalViewHolder, Boolean> {
        public h() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(UniversalViewHolder it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(RecyclerAdapter.this.anchorEntity != null && it.m3595b().m26201a() == RecyclerAdapter.this.anchorEntity);
        }
    }

    /* JADX INFO: renamed from: L3.n$i */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LL3/v;", "it", "", "a", "(LL3/v;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<UniversalViewHolder, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final i f2928e = new i();

        public i() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(UniversalViewHolder it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it.getAdapterPosition() == -1);
        }
    }

    /* JADX INFO: renamed from: L3.n$j */
    /* JADX INFO: compiled from: RecyclerAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(Ljava/lang/Integer;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Integer, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final j f2929e = new j();

        public j() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Integer it) {
            Intrinsics.m19859f(it, "it");
            return String.valueOf(it.intValue());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public RecyclerAdapter(RecyclerDataManager recyclerDataManager, InterfaceC0107a<Unit> interfaceC0107a, InterfaceC0107a<? extends Sequence2<? extends RecyclerView.ViewHolder>> interfaceC0107a2, boolean z9, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        Companion companion = INSTANCE;
        super(companion.m3574b());
        this.recyclerDataManager = recyclerDataManager;
        this.updateDividers = interfaceC0107a;
        this.getViewHoldersToRebind = interfaceC0107a2;
        this.runOnMain = function1;
        this.filter = new e();
        this.entitiesDiffer = companion.m3574b();
        this.hasAnchor = z9;
        this.assistant = new d();
        this.entityTypes = new HashMap<>();
        this.anchorEntity = z9 ? new RecyclerEntities() : null;
        submitList(recyclerDataManager.m4092e());
    }

    /* JADX INFO: renamed from: p */
    public static final void m3560p(RecyclerAdapter this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        AsyncLoggerDecorator asyncLoggerDecorator = f2908l;
        try {
            this$0.updateDividers.invoke();
        } catch (Throwable th) {
            asyncLoggerDecorator.error("The error occurred while updating dividers", th);
        }
        AsyncLoggerDecorator asyncLoggerDecorator2 = f2908l;
        try {
            this$0.m3569m();
        } catch (Throwable th2) {
            asyncLoggerDecorator2.error("The error occurred while rebinding view holders ", th2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final List<RecyclerEntities3<?>> m3561e(List<? extends RecyclerEntities3<?>> list) {
        if (list == 0 || list.isEmpty() || this.anchorEntity == null) {
            return list;
        }
        List<RecyclerEntities3<?>> listM21906b1 = _Collections.m21906b1(list);
        listM21906b1.add(0, this.anchorEntity);
        return listM21906b1;
    }

    /* JADX INFO: renamed from: f */
    public final void m3562f(UniversalViewHolder universalViewHolder, RecyclerEntities3<?> recyclerEntities3) {
        universalViewHolder.m3595b().m26202b(recyclerEntities3);
        InterfaceC0121o<UniversalViewHolder.a, View, b, Unit> interfaceC0121oM3585c = recyclerEntities3.m3585c();
        UniversalViewHolder.a aVarM3594a = universalViewHolder.getAssistant();
        View itemView = universalViewHolder.itemView;
        Intrinsics.m19858e(itemView, "itemView");
        interfaceC0121oM3585c.invoke(aVarM3594a, itemView, this.assistant);
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final d getAssistant() {
        return this.assistant;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        List<RecyclerEntities3<?>> currentList = getCurrentList();
        Intrinsics.m19858e(currentList, "getCurrentList(...)");
        RecyclerEntities3<?> recyclerEntities3 = (RecyclerEntities3) _Collections.m21926p0(currentList, position);
        if (recyclerEntities3 != null) {
            return m3570n(recyclerEntities3);
        }
        return 0;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getHasAnchor() {
        return this.hasAnchor;
    }

    /* JADX INFO: renamed from: i */
    public final int m3565i() {
        List<RecyclerEntities3<?>> currentList = getCurrentList();
        Intrinsics.m19858e(currentList, "getCurrentList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (((RecyclerEntities3) obj).getIsVisibleForTalkBack()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: j */
    public final String m3566j() {
        Set<Integer> setKeySet = this.entityTypes.keySet();
        Intrinsics.m19858e(setKeySet, "<get-keys>(...)");
        return _Collections.m21932v0(setKeySet, null, null, null, 0, null, j.f2929e, 31, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(UniversalViewHolder holder, int position) {
        Intrinsics.m19859f(holder, "holder");
        List<RecyclerEntities3<?>> currentList = getCurrentList();
        Intrinsics.m19858e(currentList, "getCurrentList(...)");
        RecyclerEntities3<?> recyclerEntities3 = (RecyclerEntities3) _Collections.m21926p0(currentList, position);
        if (recyclerEntities3 != null) {
            m3562f(holder, recyclerEntities3);
            ViewCompat.setAccessibilityDelegate(holder.itemView, new f(recyclerEntities3, this, holder));
            return;
        }
        f2908l.warn("The recycler entity not found by position " + position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public UniversalViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.m19859f(parent, "parent");
        Integer num = this.entityTypes.get(Integer.valueOf(viewType));
        if (num != null) {
            return new UniversalViewHolder(parent, num.intValue());
        }
        throw new RuntimeException("Entity type not found by its ID " + viewType + ", current type IDs: " + m3566j());
    }

    /* JADX INFO: renamed from: m */
    public final void m3569m() {
        RecyclerEntities3<?> recyclerEntities3M26201a;
        for (UniversalViewHolder universalViewHolder : _Sequences.m6918p(_Sequences.m6918p(_Sequences.m6928z(this.getViewHoldersToRebind.invoke(), g.f2926e), new h()), i.f2928e)) {
            List<RecyclerEntities3<?>> currentList = getCurrentList();
            Intrinsics.m19858e(currentList, "getCurrentList(...)");
            RecyclerEntities3<?> recyclerEntities3 = (RecyclerEntities3) _Collections.m21926p0(currentList, universalViewHolder.getAdapterPosition());
            if (recyclerEntities3 != null && (recyclerEntities3M26201a = universalViewHolder.m3595b().m26201a()) != null && recyclerEntities3M26201a != recyclerEntities3 && this.entitiesDiffer.areContentsTheSame(recyclerEntities3M26201a, recyclerEntities3)) {
                m3562f(universalViewHolder, recyclerEntities3);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final int m3570n(RecyclerEntities3<?> recyclerEntities3) {
        int iHashCode = recyclerEntities3.getClass().hashCode();
        this.entityTypes.put(Integer.valueOf(iHashCode), Integer.valueOf(recyclerEntities3.getItemLayoutId()));
        return iHashCode;
    }

    /* JADX INFO: renamed from: o */
    public final void m3571o(List<? extends RecyclerEntities3<?>> entities) {
        Intrinsics.m19859f(entities, "entities");
        submitList(entities, new Runnable() { // from class: L3.m
            @Override // java.lang.Runnable
            public final void run() {
                RecyclerAdapter.m3560p(this.f2906e);
            }
        });
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void onCurrentListChanged(List<RecyclerEntities3<?>> previousList, List<RecyclerEntities3<?>> currentList) {
        Intrinsics.m19859f(previousList, "previousList");
        Intrinsics.m19859f(currentList, "currentList");
        super.onCurrentListChanged(previousList, currentList);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(List<RecyclerEntities3<?>> list, Runnable commitCallback) {
        super.submitList(m3561e(list), commitCallback);
    }

    @Override // androidx.recyclerview.widget.ListAdapter
    public void submitList(List<RecyclerEntities3<?>> list) {
        super.submitList(m3561e(list));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecyclerAdapter(RecyclerDataManager recyclerDataManager, InterfaceC0107a<Unit> updateDividers, InterfaceC0107a<? extends Sequence2<? extends RecyclerView.ViewHolder>> getViewHoldersToRebind, boolean z9, SerialWorkExecutor main) {
        this(recyclerDataManager, updateDividers, getViewHoldersToRebind, z9, new Function0(main));
        Intrinsics.m19859f(recyclerDataManager, "recyclerDataManager");
        Intrinsics.m19859f(updateDividers, "updateDividers");
        Intrinsics.m19859f(getViewHoldersToRebind, "getViewHoldersToRebind");
        Intrinsics.m19859f(main, "main");
    }
}
