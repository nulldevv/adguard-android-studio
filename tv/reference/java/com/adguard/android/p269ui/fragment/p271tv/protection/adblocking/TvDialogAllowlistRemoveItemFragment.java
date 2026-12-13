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
import com.adguard.android.p269ui.fragment.p271tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p058G3.TvDialogFragment;
import p119N1.TvRecyclerEntities3;
import p182U1.ScrollUpFinishHelper;
import p251b2.TvDialogAllowlistRemoveItemViewModel;
import p263c4.RealTimeLiveData;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p344j4.EndImage;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Iterables2;
import p492y2.ViewModelFactory;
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

/* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006+"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;", "LG3/b;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Ly4/b;", "Lb2/k$a;", "holder", "LL3/o;", "z", "(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "onResume", "onDestroyView", "j", "LL3/o;", "recyclerAssistant", "Lb2/k;", "k", "Lm6/g;", "x", "()Lb2/k;", "vm", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "closeButton", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAllowlistRemoveItemFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button closeButton;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$a */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment$a;", "LN1/c;", "Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;", "", "host", "<init>", "(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvDialogAllowlistRemoveItemFragment;Ljava/lang/String;)V", "g", "Ljava/lang/String;", "getHost", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4073a extends TvRecyclerEntities3<C4073a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String host;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ TvDialogAllowlistRemoveItemFragment f10535h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$a$a */
        /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f10536e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogAllowlistRemoveItemFragment f10537i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment) {
                super(3);
                this.f10536e = str;
                this.f10537i = tvDialogAllowlistRemoveItemFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11681c(TvDialogAllowlistRemoveItemFragment this$0, String host, View view) {
                Intrinsics.m19859f(this$0, "this$0");
                Intrinsics.m19859f(host, "$host");
                this$0.m11679x().m9817i(host);
            }

            /* JADX INFO: renamed from: b */
            public final void m11682b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f10536e);
                view.setMiddleTitleSingleLine(true);
                EndImage.a.m18842a(view, C5309d.f12226t, false, 2, null);
                final TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment = this.f10537i;
                final String str = this.f10536e;
                view.setOnClickListener(new View.OnClickListener() { // from class: L1.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TvDialogAllowlistRemoveItemFragment.C4073a.a.m11681c(tvDialogAllowlistRemoveItemFragment, str, view2);
                    }
                });
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m11682b(aVar, constructITI, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4073a(TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment, String host) {
            super(new a(host, tvDialogAllowlistRemoveItemFragment), null, null, null, 14, null);
            Intrinsics.m19859f(host, "host");
            this.f10535h = tvDialogAllowlistRemoveItemFragment;
            this.host = host;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$b */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/k$a;", "holder", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4074b extends Lambda implements Function1<OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f10539i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4074b(RecyclerView recyclerView) {
            super(1);
            this.f10539i = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m11683a(OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> holder) {
            Intrinsics.m19859f(holder, "holder");
            TvDialogAllowlistRemoveItemViewModel.Configuration configurationM26196a = holder.m26196a();
            if (configurationM26196a == null) {
                return;
            }
            if (configurationM26196a.m9818a().isEmpty()) {
                TvDialogAllowlistRemoveItemFragment.this.m1725n();
            }
            RecyclerAssistant recyclerAssistant = TvDialogAllowlistRemoveItemFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m3582a();
                return;
            }
            TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment = TvDialogAllowlistRemoveItemFragment.this;
            RecyclerView recyclerView = this.f10539i;
            Intrinsics.m19858e(recyclerView, "$recyclerView");
            tvDialogAllowlistRemoveItemFragment.recyclerAssistant = tvDialogAllowlistRemoveItemFragment.m11678z(recyclerView, holder);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> optionalHolder) {
            m11683a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$c */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4075c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10540a;

        public C4075c(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10540a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10540a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10540a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$d */
    /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4076d extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> f10541e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogAllowlistRemoveItemFragment f10542i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$d$a */
        /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> f10543e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogAllowlistRemoveItemFragment f10544i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> optionalHolder, TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment) {
                super(1);
                this.f10543e = optionalHolder;
                this.f10544i = tvDialogAllowlistRemoveItemFragment;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                TvDialogAllowlistRemoveItemViewModel.Configuration configurationM26196a = this.f10543e.m26196a();
                if (configurationM26196a == null) {
                    return;
                }
                List<String> listM9818a = configurationM26196a.m9818a();
                TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment = this.f10544i;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9818a, 10));
                Iterator<T> it = listM9818a.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C4073a(tvDialogAllowlistRemoveItemFragment, (String) it.next()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$d$b */
        /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/j;", "Lm6/E;", "a", "(LL3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f10545e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$d$b$a */
            /* JADX INFO: compiled from: TvDialogAllowlistRemoveItemFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f10546e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m11686a(RecyclerEntities3<?> hideIf, int i9) {
                    Intrinsics.m19859f(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
                    return m11686a(recyclerEntities3, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11685a(DividerHandlers2 divider) {
                Intrinsics.m19859f(divider, "$this$divider");
                divider.m3552e(a.f10546e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers2 dividerHandlers2) {
                m11685a(dividerHandlers2);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4076d(OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> optionalHolder, TvDialogAllowlistRemoveItemFragment tvDialogAllowlistRemoveItemFragment) {
            super(1);
            this.f10541e = optionalHolder;
            this.f10542i = tvDialogAllowlistRemoveItemFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11684a(LinearRecyclerPackager linearRecycler) {
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new a(this.f10541e, this.f10542i));
            linearRecycler.m3511m(b.f10545e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m11684a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$e */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4077e extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10547e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4077e(String str) {
            super(0);
            this.f10547e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10547e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4078f extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10548e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4078f(Fragment fragment) {
            super(0);
            this.f10548e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10548e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4079g extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10549e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4079g(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10549e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10549e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4080h extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10550e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4080h(Lazy5 lazy5) {
            super(0);
            this.f10550e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10550e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.adblocking.TvDialogAllowlistRemoveItemFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4081i extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10551e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10552i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4081i(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10551e = interfaceC0107a;
            this.f10552i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10551e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10552i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogAllowlistRemoveItemFragment() {
        C4077e c4077e = new C4077e(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4079g(new C4078f(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogAllowlistRemoveItemViewModel.class), new C4080h(lazy5M21606b), new C4081i(null, lazy5M21606b), c4077e);
    }

    /* JADX INFO: renamed from: y */
    public static final void m11677y(TvDialogAllowlistRemoveItemFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m1725n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final RecyclerAssistant m11678z(RecyclerView recyclerView, OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration> holder) {
        return LinearRecyclerPackager2.m3555b(recyclerView, null, new C4076d(holder, this), 2, null);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.closeButton;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12449p, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11679x().m9816h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Button button = (Button) view.findViewById(C5310e.f12296V);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: L1.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDialogAllowlistRemoveItemFragment.m11677y(this.f2836e, view2);
                }
            });
        } else {
            button = null;
        }
        this.closeButton = button;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C5310e.f12350m1);
        RealTimeLiveData<OptionalHolder<TvDialogAllowlistRemoveItemViewModel.Configuration>> realTimeLiveDataM9814f = m11679x().m9814f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9814f.observe(viewLifecycleOwner, new C4075c(new C4074b(recyclerView)));
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ScrollUpFinishHelper(0, 1, null));
        }
    }

    /* JADX INFO: renamed from: x */
    public final TvDialogAllowlistRemoveItemViewModel m11679x() {
        return (TvDialogAllowlistRemoveItemViewModel) this.vm.getValue();
    }
}
