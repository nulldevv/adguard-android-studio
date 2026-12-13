package p511L3;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewGroup2;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.GridRecyclerLayoutManager;
import com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.LinearRecyclerLayoutManager;
import com.adguard.mobile.multikit.common.p274ui.dsl.recycler.layoutmanager.RecyclerLayoutManager;
import com.adguard.mobile.multikit.common.p274ui.dsl.recycler.lifecycle.LifecycleOwnerManager;
import com.google.android.material.snackbar.Snackbar;
import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p112M3.RecyclerDataManager;
import p112M3.SpaceId;
import p112M3.SpaceIdFactory;
import p112M3.SpaceSettings;
import p121N3.StrategicDividerDecoration;
import p130O3.EventsBundle;
import p175T3.ShadowExtensions2;
import p188U7.Sequence2;
import p188U7._Sequences;
import p372m2.CacheBox;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p402p2.Bus;
import p402p2.Threading;
import p492y2.DI;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L3.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\f\b\u0000\u0010\u0003*\u00020\u0001*\u00020\u00022\u00020\u0004B\u0019\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJA\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f0\u000b2\u0018\u0010\u0010\u001a\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0017J!\u0010\u001e\u001a\u00020\u001d2\u0010\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ9\u0010 \u001a\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0018\u00010\u000f2\u0016\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f0\u000bH\u0002¢\u0006\u0004\b \u0010!J1\u0010$\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00012\u0018\u0010#\u001a\u0014\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+*\u0006\u0012\u0002\b\u00030\u000fH\u0002¢\u0006\u0004\b,\u0010-J\u0019\u00101\u001a\u0004\u0018\u0001002\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020\u0015*\u00020\u0005H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\u0015*\u00020\u00052\n\u00107\u001a\u000605R\u000206H\u0002¢\u0006\u0004\b8\u00109J?\u0010>\u001a\u0004\u0018\u00010\u0015*\u00020\u00052\n\u00107\u001a\u000605R\u0002062\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00150:2\b\u0010=\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010B\u001a\u0004\u0018\u00010A*\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010E\u001a\u00020\u0015*\u00020\u00052\u0006\u0010D\u001a\u000206H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00028\u00002\u0006\u0010D\u001a\u000206H$¢\u0006\u0004\bG\u0010HJ+\u0010J\u001a\u00020\u00152\u001c\u0010I\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\u0012\u0004\u0012\u00020\u00150:¢\u0006\u0004\bJ\u0010KJ!\u0010N\u001a\u00020\u00152\u0012\u0010M\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\u00150:¢\u0006\u0004\bN\u0010KJ!\u0010Q\u001a\u00020\u00152\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\u00150:¢\u0006\u0004\bQ\u0010KJ#\u0010S\u001a\u00020\u00152\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u00150:H\u0007¢\u0006\u0004\bS\u0010KJ\u000f\u0010U\u001a\u00020TH\u0000¢\u0006\u0004\bU\u0010VR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010]\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R.\u0010`\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\u0012\u0004\u0012\u00020\u0015\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010d\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR.\u0010i\u001a\u001a\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u001b\u0012\u0004\u0012\u00020\u0015\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010_¨\u0006j"}, m19802d2 = {"LL3/a;", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Lp2/e;", "bus", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lp2/e;)V", "Ly4/b;", "", "LL3/p;", "entitiesToTransformHolder", "Lm2/a;", "transformCacheBox", "LM3/c;", IntegerTokenConverter.CONVERTER_KEY, "(Ly4/b;Lm2/a;)LM3/c;", "Lkotlin/Function0;", "Lm6/E;", "k", "()LB6/a;", "LU7/h;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "p", "", "entities", "", "y", "(Ljava/util/List;)I", "j", "(Ly4/b;)Lm2/a;", "layoutManager", "cacheBox", "t", "(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;Lm2/a;)V", "recyclerDataManager", "LL3/t;", "snackBehaviorManager", "s", "(Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;LM3/c;LL3/t;)V", "LO3/a;", "z", "(Lm2/a;)LO3/a;", "Landroid/view/View;", "view", "Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;", "h", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;", "v", "(Landroidx/recyclerview/widget/RecyclerView;)V", "LL3/n$d;", "LL3/n;", "assistant", "u", "(Landroidx/recyclerview/widget/RecyclerView;LL3/n$d;)V", "Lkotlin/Function1;", "Lcom/google/android/material/snackbar/Snackbar;", "snackCreated", "lifecycleOwnerManager", "w", "(Landroidx/recyclerview/widget/RecyclerView;LL3/n$d;Lkotlin/jvm/functions/Function1;Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager;)Lm6/E;", "Landroid/content/Context;", "Landroidx/lifecycle/LifecycleOwner;", "o", "(Landroid/content/Context;)Landroidx/lifecycle/LifecycleOwner;", "adapter", "q", "(Landroidx/recyclerview/widget/RecyclerView;LL3/n;)V", "g", "(LL3/n;)Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "block", "n", "(Lkotlin/jvm/functions/Function1;)V", "LL3/s;", "setUpShadows", "x", "LL3/j;", "setUpDividerHandler", "m", "LL3/i;", "l", "LL3/o;", "r", "()LL3/o;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "b", "Lp2/e;", "c", "LL3/s;", "shadows", DateTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "getEntities", "LL3/f;", "e", "LL3/f;", "dividerHandler", "LL3/e;", "f", "LL3/e;", "customSettingsHandler", "beforeStockSaving", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractRecyclerPackager<T extends RecyclerView.LayoutManager & RecyclerLayoutManager> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RecyclerView recycler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Shadows shadows;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Function1<? super List<RecyclerEntities3<?>>, Unit> getEntities;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DividerHandlers dividerHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CustomSettingsHandler customSettingsHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Function1<? super List<RecyclerEntities3<?>>, Unit> beforeStockSaving;

    /* JADX INFO: renamed from: L3.a$a */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LL3/p;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends RecyclerEntities3<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2864e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f2864e = abstractRecyclerPackager;
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends RecyclerEntities3<?>> invoke() {
            ArrayList arrayList = new ArrayList();
            Function1 function1 = this.f2864e.getEntities;
            if (function1 != null) {
                function1.invoke(arrayList);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: L3.a$b */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LL3/p;", "cachedList", "a", "(Ljava/util/List;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<List<? extends RecyclerEntities3<?>>, List<? extends RecyclerEntities3<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2865e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(1);
            this.f2865e = abstractRecyclerPackager;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<RecyclerEntities3<?>> invoke(List<? extends RecyclerEntities3<?>> cachedList) {
            Intrinsics.m19859f(cachedList, "cachedList");
            ArrayList arrayList = new ArrayList(cachedList);
            this.f2865e.m3523y(arrayList);
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: L3.a$c */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "LL3/p;", "cachedList", "a", "(Ljava/util/List;)Ljava/util/List;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<List<? extends RecyclerEntities3<?>>, List<? extends RecyclerEntities3<?>>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2866e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC0107a<String> f2867i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CacheBox<List<RecyclerEntities3<?>>> f2868j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OptionalHolder<List<RecyclerEntities3<?>>> f2869k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractRecyclerPackager<T> abstractRecyclerPackager, InterfaceC0107a<String> interfaceC0107a, CacheBox<List<RecyclerEntities3<?>>> cacheBox, OptionalHolder<List<RecyclerEntities3<?>>> optionalHolder) {
            super(1);
            this.f2866e = abstractRecyclerPackager;
            this.f2867i = interfaceC0107a;
            this.f2868j = cacheBox;
            this.f2869k = optionalHolder;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<RecyclerEntities3<?>> invoke(List<? extends RecyclerEntities3<?>> cachedList) {
            Intrinsics.m19859f(cachedList, "cachedList");
            AbstractRecyclerPackager.m3503e(this.f2866e);
            return cachedList;
        }
    }

    /* JADX INFO: renamed from: L3.a$d */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LM3/e;", "a", "()LM3/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<SpaceId> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2870e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SpaceId f2871i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SpaceId f2872j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractRecyclerPackager<T> abstractRecyclerPackager, SpaceId spaceId, SpaceId spaceId2) {
            super(0);
            this.f2870e = abstractRecyclerPackager;
            this.f2871i = spaceId;
            this.f2872j = spaceId2;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SpaceId invoke() {
            AbstractRecyclerPackager.m3503e(this.f2870e);
            return this.f2871i;
        }
    }

    /* JADX INFO: renamed from: L3.a$e */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "invoke", "()Ljava/lang/String;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f2873e = abstractRecyclerPackager;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            AbstractRecyclerPackager.m3503e(this.f2873e);
            return "";
        }
    }

    /* JADX INFO: renamed from: L3.a$f */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2874e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f2874e = abstractRecyclerPackager;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f2874e.recycler.invalidateItemDecorations();
        }
    }

    /* JADX INFO: renamed from: L3.a$g */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LU7/h;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "kotlin.jvm.PlatformType", "a", "()LU7/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Sequence2<? extends RecyclerView.ViewHolder>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2875e;

        /* JADX INFO: renamed from: L3.a$g$a */
        /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Landroid/view/View;", "it", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "kotlin.jvm.PlatformType", "a", "(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<View, RecyclerView.ViewHolder> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractRecyclerPackager<T> f2876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
                super(1);
                this.f2876e = abstractRecyclerPackager;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RecyclerView.ViewHolder invoke(View it) {
                Intrinsics.m19859f(it, "it");
                return this.f2876e.recycler.getChildViewHolder(it);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(0);
            this.f2875e = abstractRecyclerPackager;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<RecyclerView.ViewHolder> invoke() {
            return _Sequences.m6927y(ViewGroup2.getChildren(this.f2875e.recycler), new a(this.f2875e));
        }
    }

    /* JADX INFO: renamed from: L3.a$h */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"L3/a$h", "Landroidx/recyclerview/widget/RecyclerViewAccessibilityDelegate;", "Landroid/view/View;", "host", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Lm6/E;", "onInitializeAccessibilityNodeInfo", "(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class h extends RecyclerViewAccessibilityDelegate {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerAdapter f2877a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(RecyclerView recyclerView, RecyclerAdapter recyclerAdapter) {
            super(recyclerView);
            this.f2877a = recyclerAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
            Intrinsics.m19859f(host, "host");
            Intrinsics.m19859f(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            AccessibilityNodeInfoCompat.CollectionInfoCompat collectionInfo = info.getCollectionInfo();
            if (collectionInfo != null) {
                info.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(this.f2877a.m3565i(), collectionInfo.getColumnCount(), collectionInfo.isHierarchical(), collectionInfo.getSelectionMode()));
            }
        }
    }

    /* JADX INFO: renamed from: L3.a$i */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function1<Snackbar, Unit> {
        public i(Object obj) {
            super(1, obj, SnackBehaviorManager.class, "processOnSnackCreated", "processOnSnackCreated(Lcom/google/android/material/snackbar/Snackbar;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Snackbar snackbar) {
            m3530t(snackbar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m3530t(Snackbar p9) {
            Intrinsics.m19859f(p9, "p0");
            ((SnackBehaviorManager) this.receiver).m3593b(p9);
        }
    }

    /* JADX INFO: renamed from: L3.a$j */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerDataManager f2878e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerAdapter f2879i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(RecyclerDataManager recyclerDataManager, RecyclerAdapter recyclerAdapter) {
            super(0);
            this.f2878e = recyclerDataManager;
            this.f2879i = recyclerAdapter;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f2878e.m4093f();
            this.f2878e.m4090c();
            this.f2879i.m3571o(this.f2878e.m4092e());
        }
    }

    /* JADX INFO: renamed from: L3.a$k */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SnackBehaviorManager f2880e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(SnackBehaviorManager snackBehaviorManager) {
            super(0);
            this.f2880e = snackBehaviorManager;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f2880e.m3592a();
        }
    }

    /* JADX INFO: renamed from: L3.a$l */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SnackBehaviorManager f2881e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(SnackBehaviorManager snackBehaviorManager) {
            super(0);
            this.f2881e = snackBehaviorManager;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f2881e.m3592a();
        }
    }

    /* JADX INFO: renamed from: L3.a$m */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EventsBundle f2882e;

        public m(EventsBundle eventsBundle) {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f2882e.m4728a();
        }
    }

    /* JADX INFO: renamed from: L3.a$n */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ EventsBundle f2883e;

        public n(EventsBundle eventsBundle) {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f2883e.m4729b();
        }
    }

    /* JADX INFO: renamed from: L3.a$o */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "", "position", "LL3/p;", "a", "(I)LL3/p;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<Integer, RecyclerEntities3<?>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerAdapter.d f2884e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(RecyclerAdapter.d dVar) {
            super(1);
            this.f2884e = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final RecyclerEntities3<?> m3531a(int i9) {
            return this.f2884e.m3577a(i9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ RecyclerEntities3<?> invoke(Integer num) {
            return m3531a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: L3.a$p */
    /* JADX INFO: compiled from: AbstractRecyclerPackager.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/layoutmanager/a;", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "T", "LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class p extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AbstractRecyclerPackager<T> f2885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(AbstractRecyclerPackager<T> abstractRecyclerPackager) {
            super(2);
            this.f2885e = abstractRecyclerPackager;
        }

        /* JADX INFO: renamed from: a */
        public final Boolean m3532a(RecyclerEntities3<?> $receiver, int i9) {
            boolean zBooleanValue;
            Function2<RecyclerEntities3<?>, Integer, Boolean> function2M3537f;
            Intrinsics.m19859f($receiver, "$this$$receiver");
            DividerHandlers dividerHandlers = this.f2885e.dividerHandler;
            if (dividerHandlers == null || (function2M3537f = dividerHandlers.m3537f()) == null) {
                zBooleanValue = false;
            } else {
                if (this.f2885e.customSettingsHandler.getAddAnchor()) {
                    i9--;
                }
                zBooleanValue = function2M3537f.mo26418invoke($receiver, Integer.valueOf(i9)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
            return m3532a(recyclerEntities3, num.intValue());
        }
    }

    public AbstractRecyclerPackager(RecyclerView recycler, Bus bus) {
        Intrinsics.m19859f(recycler, "recycler");
        Intrinsics.m19859f(bus, "bus");
        this.recycler = recycler;
        this.bus = bus;
        this.shadows = new Shadows();
        this.customSettingsHandler = new CustomSettingsHandler();
    }

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ SearchHandlers m3503e(AbstractRecyclerPackager abstractRecyclerPackager) {
        abstractRecyclerPackager.getClass();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public abstract T mo3505g(RecyclerAdapter adapter);

    /* JADX INFO: renamed from: h */
    public final LifecycleOwnerManager m3506h(View view) {
        Context context = view.getContext();
        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
        if (contextWrapper == null) {
            return null;
        }
        LifecycleOwner lifecycleOwnerM3513o = m3513o(contextWrapper);
        if (lifecycleOwnerM3513o == null) {
            Context baseContext = contextWrapper.getBaseContext();
            Intrinsics.m19858e(baseContext, "getBaseContext(...)");
            lifecycleOwnerM3513o = m3513o(baseContext);
        }
        if (lifecycleOwnerM3513o != null) {
            return new LifecycleOwnerManager(lifecycleOwnerM3513o);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final RecyclerDataManager m3507i(OptionalHolder<List<RecyclerEntities3<?>>> entitiesToTransformHolder, CacheBox<List<RecyclerEntities3<?>>> transformCacheBox) {
        SpaceIdFactory spaceIdFactoryM4102a = SpaceIdFactory.INSTANCE.m4102a();
        SpaceId spaceIdM4101a = spaceIdFactoryM4102a.m4101a();
        SpaceId spaceIdM4101a2 = spaceIdFactoryM4102a.m4101a();
        return new RecyclerDataManager(new a(this), Collections5.m22328p(new SpaceSettings(spaceIdM4101a, "Not in filtering", this.customSettingsHandler.getPrimaryTransformStrategy(), this.beforeStockSaving, new b(this), this.customSettingsHandler.getSynchronizationAllowed(), this.customSettingsHandler.getResetCacheWhenSpaceBecomeInactive()), new SpaceSettings(spaceIdM4101a2, "In filtering", this.customSettingsHandler.m3536h().getPrimaryTransformStrategy(), null, new c(this, new e(this), transformCacheBox, entitiesToTransformHolder), this.customSettingsHandler.m3536h().getSynchronizationAllowed(), this.customSettingsHandler.getResetCacheWhenSpaceBecomeInactive())), new d(this, spaceIdM4101a, spaceIdM4101a2));
    }

    /* JADX INFO: renamed from: j */
    public final CacheBox<List<RecyclerEntities3<?>>> m3508j(OptionalHolder<List<RecyclerEntities3<?>>> entitiesToTransformHolder) {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC0107a<Unit> m3509k() {
        return new f(this);
    }

    /* JADX INFO: renamed from: l */
    public final void m3510l(Function1<? super CustomSettingsHandler2, Unit> block) {
        Intrinsics.m19859f(block, "block");
        block.invoke(this.customSettingsHandler);
    }

    /* JADX INFO: renamed from: m */
    public final void m3511m(Function1<? super DividerHandlers2, Unit> setUpDividerHandler) {
        Intrinsics.m19859f(setUpDividerHandler, "setUpDividerHandler");
        DividerHandlers dividerHandlers = new DividerHandlers();
        setUpDividerHandler.invoke(dividerHandlers);
        this.dividerHandler = dividerHandlers;
    }

    /* JADX INFO: renamed from: n */
    public final void m3512n(Function1<? super List<RecyclerEntities3<?>>, Unit> block) {
        Intrinsics.m19859f(block, "block");
        this.getEntities = block;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final LifecycleOwner m3513o(Context context) {
        LifecycleOwner viewLifecycleOwner;
        if (!(context instanceof FragmentActivity)) {
            if (context instanceof AppCompatActivity) {
                return (LifecycleOwner) context;
            }
            return null;
        }
        List<Fragment> fragments = ((FragmentActivity) context).getSupportFragmentManager().getFragments();
        Intrinsics.m19858e(fragments, "getFragments(...)");
        Fragment fragment = (Fragment) _Collections.m21936z0(fragments);
        try {
            if (fragment instanceof NavHostFragment) {
                List<Fragment> fragments2 = ((NavHostFragment) fragment).getChildFragmentManager().getFragments();
                Intrinsics.m19858e(fragments2, "getFragments(...)");
                Fragment fragment2 = (Fragment) _Collections.m21936z0(fragments2);
                if (fragment2 != null) {
                    viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                    if (viewLifecycleOwner == null) {
                    }
                }
                return fragment;
            }
            viewLifecycleOwner = fragment != null ? fragment.getViewLifecycleOwner() : (LifecycleOwner) context;
            return viewLifecycleOwner;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC0107a<Sequence2<RecyclerView.ViewHolder>> m3514p() {
        return new g(this);
    }

    /* JADX INFO: renamed from: q */
    public final void m3515q(RecyclerView recyclerView, RecyclerAdapter recyclerAdapter) {
        recyclerView.setAccessibilityDelegateCompat(new h(recyclerView, recyclerAdapter));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: r */
    public final RecyclerAssistant m3516r() {
        OptionalHolder<List<RecyclerEntities3<?>>> optionalHolder = new OptionalHolder<>(null, 1, null);
        CacheBox<List<RecyclerEntities3<?>>> cacheBoxM3508j = m3508j(optionalHolder);
        RecyclerDataManager recyclerDataManagerM3507i = m3507i(optionalHolder, cacheBoxM3508j);
        recyclerDataManagerM3507i.m4090c();
        RecyclerAdapter recyclerAdapter = new RecyclerAdapter(recyclerDataManagerM3507i, m3509k(), m3514p(), this.customSettingsHandler.getAddAnchor(), ((Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null)).mo22972a());
        RecyclerView.LayoutManager layoutManagerMo3505g = mo3505g(recyclerAdapter);
        if (layoutManagerMo3505g instanceof LinearRecyclerLayoutManager) {
            ((LinearRecyclerLayoutManager) layoutManagerMo3505g).m12018j(this.customSettingsHandler.getImmediateScrollOnFocus());
        } else if (layoutManagerMo3505g instanceof GridRecyclerLayoutManager) {
            ((GridRecyclerLayoutManager) layoutManagerMo3505g).m12012h(this.customSettingsHandler.getImmediateScrollOnFocus());
        }
        SnackBehaviorManager snackBehaviorManager = new SnackBehaviorManager();
        LifecycleOwnerManager lifecycleOwnerManagerM3506h = m3506h(this.recycler);
        RecyclerLayoutManager recyclerLayoutManager = (RecyclerLayoutManager) layoutManagerMo3505g;
        m3518t(recyclerLayoutManager, cacheBoxM3508j);
        m3517s(recyclerLayoutManager, recyclerDataManagerM3507i, snackBehaviorManager);
        this.recycler.setLayoutManager(layoutManagerMo3505g);
        this.recycler.setAdapter(recyclerAdapter);
        m3520v(this.recycler);
        m3519u(this.recycler, recyclerAdapter.getAssistant());
        m3515q(this.recycler, recyclerAdapter);
        m3521w(this.recycler, recyclerAdapter.getAssistant(), new i(snackBehaviorManager), lifecycleOwnerManagerM3506h);
        return new RecyclerAssistant(new j(recyclerDataManagerM3507i, recyclerAdapter));
    }

    /* JADX INFO: renamed from: s */
    public final void m3517s(RecyclerLayoutManager layoutManager, RecyclerDataManager recyclerDataManager, SnackBehaviorManager snackBehaviorManager) {
        recyclerDataManager.m4089b(new k(snackBehaviorManager));
        layoutManager.mo12006b(new l(snackBehaviorManager));
    }

    /* JADX INFO: renamed from: t */
    public final void m3518t(RecyclerLayoutManager layoutManager, CacheBox<List<RecyclerEntities3<?>>> cacheBox) {
        if (cacheBox != null) {
            m3524z(cacheBox);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX INFO: renamed from: u */
    public final void m3519u(RecyclerView recyclerView, RecyclerAdapter.d dVar) {
        List listM22317e;
        Holders hideBetweenTypes;
        Holders2<RecyclerEntities3<?>> holders2M3550c;
        Holders2<RecyclerEntities3<?>> holders2M3551d;
        Context context = recyclerView.getContext();
        Intrinsics.m19858e(context, "getContext(...)");
        o oVar = new o(dVar);
        DividerHandlers dividerHandlers = this.dividerHandler;
        if (dividerHandlers != null && (holders2M3551d = dividerHandlers.m3551d()) != null && (listM22317e = (List) holders2M3551d.m26196a()) != null) {
            if (this.customSettingsHandler.getAddAnchor()) {
                listM22317e = _Collections.m21883I0(listM22317e, RecyclerEntities.class);
            }
            if (listM22317e == null) {
                if (this.customSettingsHandler.getAddAnchor()) {
                    listM22317e = CollectionsJVM.m22317e(RecyclerEntities.class);
                } else {
                    listM22317e = null;
                }
            }
        } else if (this.customSettingsHandler.getAddAnchor()) {
            listM22317e = CollectionsJVM.m22317e(RecyclerEntities.class);
        } else {
            listM22317e = null;
        }
        DividerHandlers dividerHandlers2 = this.dividerHandler;
        List list = (dividerHandlers2 == null || (holders2M3550c = dividerHandlers2.m3550c()) == null) ? null : (List) holders2M3550c.m26196a();
        DividerHandlers dividerHandlers3 = this.dividerHandler;
        recyclerView.addItemDecoration(new StrategicDividerDecoration(context, oVar, listM22317e, list, (dividerHandlers3 == null || (hideBetweenTypes = dividerHandlers3.getHideBetweenTypes()) == null) ? null : hideBetweenTypes.m26196a(), new p(this)));
    }

    /* JADX INFO: renamed from: v */
    public final void m3520v(RecyclerView recyclerView) {
        if (this.shadows.getTop() && this.shadows.getBottom()) {
            ShadowExtensions2.m6339j(recyclerView, new View[0], null, 2, null);
        } else if (this.shadows.getTop()) {
            ShadowExtensions2.m6337h(recyclerView, new View[0], null, 2, null);
        } else if (this.shadows.getBottom()) {
            ShadowExtensions2.m6335f(recyclerView, new View[0], null, 2, null);
        }
    }

    /* JADX INFO: renamed from: w */
    public final Unit m3521w(RecyclerView recyclerView, RecyclerAdapter.d dVar, Function1<? super Snackbar, Unit> function1, LifecycleOwnerManager lifecycleOwnerManager) {
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final void m3522x(Function1<? super Shadows, Unit> setUpShadows) {
        Intrinsics.m19859f(setUpShadows, "setUpShadows");
        setUpShadows.invoke(this.shadows);
    }

    /* JADX INFO: renamed from: y */
    public final int m3523y(List<RecyclerEntities3<?>> entities) {
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public final EventsBundle m3524z(CacheBox<?> cacheBox) {
        return null;
    }
}
