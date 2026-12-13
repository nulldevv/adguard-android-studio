package com.adguard.android.p269ui.fragment.p271tv.protection.adblocking;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.android.p269ui.fragment.p271tv.protection.adblocking.TvDialogAllowlistFragment;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITC;
import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p058G3.TvDialogFragment;
import p119N1.TvRecyclerEntities2;
import p119N1.TvRecyclerEntities3;
import p175T3.VisibilityExtensions;
import p182U1.ScrollUpFinishHelper;
import p251b2.TvDialogAllowlistViewModel;
import p263c4.RealTimeLiveData;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p344j4.EndImage;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Iterables2;
import p492y2.ViewModelFactory;
import p494y4.Holder;
import p494y4.OptionalHolder;
import p511L3.DividerHandlers2;
import p511L3.LinearRecyclerPackager;
import p511L3.LinearRecyclerPackager2;
import p511L3.RecyclerAdapter;
import p511L3.RecyclerAssistant;
import p511L3.RecyclerEntities3;
import p511L3.UniversalViewHolder;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-¨\u00060"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;", "LG3/b;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Ly4/b;", "Lb2/l$b;", "holder", "LL3/o;", "A", "(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "onResume", "onDestroyView", "configuration", "B", "(Lb2/l$b;)V", "j", "LL3/o;", "recyclerAssistant", "Lb2/l;", "k", "Lm6/g;", "y", "()Lb2/l;", "vm", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "removeButton", "Landroidx/recyclerview/widget/RecyclerView;", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAllowlistFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button removeButton;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$a */
    /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$a;", "LN1/c;", "Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;", "", "title", "<init>", "(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;I)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4063a extends TvRecyclerEntities3<C4063a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$a$a */
        /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f10506e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogAllowlistFragment f10507i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9, TvDialogAllowlistFragment tvDialogAllowlistFragment) {
                super(3);
                this.f10506e = i9;
                this.f10507i = tvDialogAllowlistFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11663c(TvDialogAllowlistFragment this$0, View view) {
                Intrinsics.m19859f(this$0, "this$0");
                TvDialogFragment.m1724q(this$0, C5310e.f12268L1, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m11664b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f10506e);
                EndImage.a.m18842a(view, C5309d.f12232z, false, 2, null);
                final TvDialogAllowlistFragment tvDialogAllowlistFragment = this.f10507i;
                view.setOnClickListener(new View.OnClickListener() { // from class: L1.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TvDialogAllowlistFragment.C4063a.a.m11663c(tvDialogAllowlistFragment, view2);
                    }
                });
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m11664b(aVar, constructITI, bVar);
                return Unit.f18551a;
            }
        }

        public C4063a(int i9) {
            super(new a(i9, TvDialogAllowlistFragment.this), null, null, null, 14, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$c */
    /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/l$b;", "holder", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4065c extends Lambda implements Function1<OptionalHolder<TvDialogAllowlistViewModel.Configuration>, Unit> {
        public C4065c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11667a(OptionalHolder<TvDialogAllowlistViewModel.Configuration> holder) {
            Intrinsics.m19859f(holder, "holder");
            TvDialogAllowlistViewModel.Configuration configurationM26196a = holder.m26196a();
            if (configurationM26196a == null) {
                return;
            }
            TvDialogAllowlistFragment.this.m11660B(configurationM26196a);
            RecyclerAssistant recyclerAssistant = TvDialogAllowlistFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m3582a();
                return;
            }
            RecyclerView recyclerView = TvDialogAllowlistFragment.this.recyclerView;
            if (recyclerView != null) {
                TvDialogAllowlistFragment tvDialogAllowlistFragment = TvDialogAllowlistFragment.this;
                tvDialogAllowlistFragment.recyclerAssistant = tvDialogAllowlistFragment.m11651A(recyclerView, holder);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvDialogAllowlistViewModel.Configuration> optionalHolder) {
            m11667a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$d */
    /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4066d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10518a;

        public C4066d(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10518a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10518a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10518a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e */
    /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4067e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TvDialogAllowlistViewModel.Configuration> f10519e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogAllowlistFragment f10520i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$a */
        /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TvDialogAllowlistViewModel.Configuration> f10521e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogAllowlistFragment f10522i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TvDialogAllowlistViewModel.Configuration> optionalHolder, TvDialogAllowlistFragment tvDialogAllowlistFragment) {
                super(1);
                this.f10521e = optionalHolder;
                this.f10522i = tvDialogAllowlistFragment;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                TvDialogAllowlistViewModel.Configuration configurationM26196a = this.f10521e.m26196a();
                if (configurationM26196a == null) {
                    return;
                }
                List<String> listM9829b = configurationM26196a.m9829b();
                List<String> listM9828a = configurationM26196a.m9828a();
                TvDialogAllowlistFragment tvDialogAllowlistFragment = this.f10522i;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9828a, 10));
                for (String str : listM9828a) {
                    arrayList.add(new C4064b(tvDialogAllowlistFragment, str, !listM9829b.contains(str)));
                }
                entities.add(this.f10522i.new C4063a(C5315j.f12649X2));
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$b */
        /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/j;", "Lm6/E;", "a", "(LL3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f10523e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$e$b$a */
            /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f10524e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m11670a(RecyclerEntities3<?> hideIf, int i9) {
                    Intrinsics.m19859f(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
                    return m11670a(recyclerEntities3, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11669a(DividerHandlers2 divider) {
                Intrinsics.m19859f(divider, "$this$divider");
                divider.m3552e(a.f10524e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers2 dividerHandlers2) {
                m11669a(dividerHandlers2);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4067e(OptionalHolder<TvDialogAllowlistViewModel.Configuration> optionalHolder, TvDialogAllowlistFragment tvDialogAllowlistFragment) {
            super(1);
            this.f10519e = optionalHolder;
            this.f10520i = tvDialogAllowlistFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11668a(LinearRecyclerPackager linearRecycler) {
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new a(this.f10519e, this.f10520i));
            linearRecycler.m3511m(b.f10523e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m11668a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4068f extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10525e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4068f(String str) {
            super(0);
            this.f10525e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10525e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4069g extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10526e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4069g(Fragment fragment) {
            super(0);
            this.f10526e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10526e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4070h extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10527e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4070h(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10527e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10527e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4071i extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10528e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4071i(Lazy5 lazy5) {
            super(0);
            this.f10528e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10528e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4072j extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10529e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10530i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4072j(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10529e = interfaceC0107a;
            this.f10530i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10529e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10530i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogAllowlistFragment() {
        C4068f c4068f = new C4068f(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4070h(new C4069g(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogAllowlistViewModel.class), new C4071i(lazy5M21606b), new C4072j(null, lazy5M21606b), c4068f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final RecyclerAssistant m11651A(RecyclerView recyclerView, OptionalHolder<TvDialogAllowlistViewModel.Configuration> holder) {
        return LinearRecyclerPackager2.m3555b(recyclerView, null, new C4067e(holder, this), 2, null);
    }

    /* JADX INFO: renamed from: z */
    public static final void m11659z(TvDialogAllowlistFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        TvDialogFragment.m1724q(this$0, C5310e.f12271M1, null, 2, null);
    }

    /* JADX INFO: renamed from: B */
    public final void m11660B(TvDialogAllowlistViewModel.Configuration configuration) {
        if (!configuration.m9828a().isEmpty()) {
            Button button = this.removeButton;
            if (button != null) {
                VisibilityExtensions.m6346c(button);
                return;
            }
            return;
        }
        Button button2 = this.removeButton;
        if (button2 != null) {
            VisibilityExtensions.m6345b(button2, false, 1, null);
        }
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.recyclerView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12447o, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11661y().m9826h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recyclerView = (RecyclerView) view.findViewById(C5310e.f12350m1);
        Button button = (Button) view.findViewById(C5310e.f12356o1);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: L1.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogAllowlistFragment.m11659z(this.f2834e, view2);
                }
            });
        } else {
            button = null;
        }
        this.removeButton = button;
        RealTimeLiveData<OptionalHolder<TvDialogAllowlistViewModel.Configuration>> realTimeLiveDataM9825f = m11661y().m9825f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9825f.observe(viewLifecycleOwner, new C4066d(new C4065c()));
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ScrollUpFinishHelper(0, 1, null));
        }
    }

    /* JADX INFO: renamed from: y */
    public final TvDialogAllowlistViewModel m11661y() {
        return (TvDialogAllowlistViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b */
    /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment$b;", "LN1/b;", "Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;", "", "host", "Ly4/a;", "", "enabled", "<init>", "(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Ljava/lang/String;Ly4/a;)V", "(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistFragment;Ljava/lang/String;Z)V", "g", "Ljava/lang/String;", "getHost", "()Ljava/lang/String;", "h", "Ly4/a;", "getEnabled", "()Ly4/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4064b extends TvRecyclerEntities2<C4064b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String host;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogAllowlistFragment f10510i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b$a */
        /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITC, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f10511e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f10512i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TvDialogAllowlistFragment f10513j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialogAllowlistFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7784a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f10514e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TvDialogAllowlistFragment f10515i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f10516j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7784a(Holder<Boolean> holder, TvDialogAllowlistFragment tvDialogAllowlistFragment, String str) {
                    super(1);
                    this.f10514e = holder;
                    this.f10515i = tvDialogAllowlistFragment;
                    this.f10516j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m11666a(boolean z9) {
                    this.f10514e.m26195b(Boolean.valueOf(z9));
                    this.f10515i.m11661y().m9827i(this.f10516j, z9);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11666a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Holder<Boolean> holder, TvDialogAllowlistFragment tvDialogAllowlistFragment) {
                super(3);
                this.f10511e = str;
                this.f10512i = holder;
                this.f10513j = tvDialogAllowlistFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11665a(UniversalViewHolder.a aVar, TvConstructITC view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f10511e);
                view.setMiddleTitleSingleLine(true);
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
                view.m12295m(this.f10512i.m26194a().booleanValue(), new C7784a(this.f10512i, this.f10513j, this.f10511e));
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITC tvConstructITC, RecyclerAdapter.b bVar) {
                m11665a(aVar, tvConstructITC, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4064b(TvDialogAllowlistFragment tvDialogAllowlistFragment, String host, Holder<Boolean> enabled) {
            super(new a(host, enabled, tvDialogAllowlistFragment), null, null, null, 14, null);
            Intrinsics.m19859f(host, "host");
            Intrinsics.m19859f(enabled, "enabled");
            this.f10510i = tvDialogAllowlistFragment;
            this.host = host;
            this.enabled = enabled;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C4064b(TvDialogAllowlistFragment tvDialogAllowlistFragment, String host, boolean z9) {
            this(tvDialogAllowlistFragment, host, (Holder<Boolean>) new Holder(Boolean.valueOf(z9)));
            Intrinsics.m19859f(host, "host");
        }
    }
}
