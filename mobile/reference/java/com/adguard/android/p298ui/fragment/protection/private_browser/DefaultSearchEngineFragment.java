package com.adguard.android.p298ui.fragment.protection.private_browser;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.model.private_browser.SearchEngine;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.List;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p554I2.DefaultSearchEngineViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1387y;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0003R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "view", "LC5/b;", "LI2/r$a;", "configurationHolder", "LN4/Q;", "G", "(Landroid/view/View;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "LI2/r;", "m", "Le7/g;", "F", "()LI2/r;", "vm", "n", "LN4/Q;", "recyclerAssistant", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultSearchEngineFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a */
    /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;", "LN4/y;", "Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;", "Lcom/adguard/android/model/private_browser/SearchEngine;", "searchEngine", "LC5/a;", "", "selected", "<init>", "(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;Lcom/adguard/android/model/private_browser/SearchEngine;LC5/a;)V", "g", "Lcom/adguard/android/model/private_browser/SearchEngine;", "h", "LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6252a extends C1387y<C6252a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final SearchEngine searchEngine;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> selected;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DefaultSearchEngineFragment f22792i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$a */
        /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SearchEngine f22793e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f22794i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DefaultSearchEngineFragment f22795j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11458a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f22796e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DefaultSearchEngineFragment f22797i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ SearchEngine f22798j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11458a(Holder<Boolean> holder, DefaultSearchEngineFragment defaultSearchEngineFragment, SearchEngine searchEngine) {
                    super(1);
                    this.f22796e = holder;
                    this.f22797i = defaultSearchEngineFragment;
                    this.f22798j = searchEngine;
                }

                /* JADX INFO: renamed from: a */
                public final void m22109a(boolean z9) {
                    this.f22796e.m1362b(Boolean.valueOf(z9));
                    this.f22797i.m22105F().m6032f(this.f22798j);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22109a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SearchEngine searchEngine, Holder<Boolean> holder, DefaultSearchEngineFragment defaultSearchEngineFragment) {
                super(3);
                this.f22793e = searchEngine;
                this.f22794i = holder;
                this.f22795j = defaultSearchEngineFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22108a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f22793e.name());
                view.m24380v(this.f22794i.m1361a().booleanValue(), new C11458a(this.f22794i, this.f22795j, this.f22793e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m22108a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$b */
        /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;", "Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6252a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SearchEngine f22799e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SearchEngine searchEngine) {
                super(1);
                this.f22799e = searchEngine;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6252a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22799e == it.searchEngine);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$a$c */
        /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;", "Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/private_browser/DefaultSearchEngineFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6252a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f22800e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder) {
                super(1);
                this.f22800e = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6252a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22800e.m1361a().booleanValue() == ((Boolean) it.selected.m1361a()).booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6252a(DefaultSearchEngineFragment defaultSearchEngineFragment, SearchEngine searchEngine, Holder<Boolean> selected) {
            super(new a(searchEngine, selected, defaultSearchEngineFragment), null, new b(searchEngine), new c(selected), false, 18, null);
            Intrinsics3.m34267g(searchEngine, "searchEngine");
            Intrinsics3.m34267g(selected, "selected");
            this.f22792i = defaultSearchEngineFragment;
            this.searchEngine = searchEngine;
            this.selected = selected;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$b */
    /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/r$a;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6253b extends Lambda implements Function1<OptionalHolder<DefaultSearchEngineViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22802i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f22803j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f22804k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6253b(View view, View view2, View view3) {
            super(1);
            this.f22802i = view;
            this.f22803j = view2;
            this.f22804k = view3;
        }

        /* JADX INFO: renamed from: a */
        public final void m22112a(OptionalHolder<DefaultSearchEngineViewModel.Configuration> it) {
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = DefaultSearchEngineFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            DefaultSearchEngineFragment defaultSearchEngineFragment = DefaultSearchEngineFragment.this;
            defaultSearchEngineFragment.recyclerAssistant = defaultSearchEngineFragment.m22104G(this.f22802i, it);
            Animation animation = Animation.f32811a;
            View preloader = this.f22803j;
            Intrinsics3.m34266f(preloader, "$preloader");
            View recycler = this.f22804k;
            Intrinsics3.m34266f(recycler, "$recycler");
            Animation.m29563p(animation, preloader, recycler, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DefaultSearchEngineViewModel.Configuration> optionalHolder) {
            m22112a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$c */
    /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6254c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22805a;

        public C6254c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22805a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22805a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22805a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d */
    /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6255d extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DefaultSearchEngineViewModel.Configuration> f22806e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DefaultSearchEngineFragment f22807i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$d$a */
        /* JADX INFO: compiled from: DefaultSearchEngineFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DefaultSearchEngineViewModel.Configuration> f22808e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DefaultSearchEngineFragment f22809i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DefaultSearchEngineViewModel.Configuration> optionalHolder, DefaultSearchEngineFragment defaultSearchEngineFragment) {
                super(1);
                this.f22808e = optionalHolder;
                this.f22809i = defaultSearchEngineFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                DefaultSearchEngineViewModel.Configuration configurationM1363a = this.f22808e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                List<SearchEngine> listM6033a = configurationM1363a.m6033a();
                DefaultSearchEngineFragment defaultSearchEngineFragment = this.f22809i;
                for (SearchEngine searchEngine : listM6033a) {
                    entities.add(new C6252a(defaultSearchEngineFragment, searchEngine, new Holder(Boolean.valueOf(searchEngine == configurationM1363a.getSelectedEngine()))));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6255d(OptionalHolder<DefaultSearchEngineViewModel.Configuration> optionalHolder, DefaultSearchEngineFragment defaultSearchEngineFragment) {
            super(1);
            this.f22806e = optionalHolder;
            this.f22807i = defaultSearchEngineFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22113a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f22806e, this.f22807i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22113a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$e */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6256e extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22810e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6256e(String str) {
            super(0);
            this.f22810e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22810e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6257f extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22811e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6257f(Fragment fragment) {
            super(0);
            this.f22811e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22811e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6258g extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22812e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6258g(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22812e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22812e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6259h extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22813e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6259h(Lazy5 lazy5) {
            super(0);
            this.f22813e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22813e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.private_browser.DefaultSearchEngineFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6260i extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22814e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22815i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6260i(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22814e = interfaceC10177a;
            this.f22815i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22814e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22815i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public DefaultSearchEngineFragment() {
        C6256e c6256e = new C6256e(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6258g(new C6257f(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DefaultSearchEngineViewModel.class), new C6259h(lazy5M27661a), new C6260i(null, lazy5M27661a), c6256e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final RecyclerAssistant m22104G(View view, OptionalHolder<DefaultSearchEngineViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8585c(view, C7990f.f27788U7, null, new C6255d(configurationHolder, this), 4, null);
    }

    /* JADX INFO: renamed from: F */
    public final DefaultSearchEngineViewModel m22105F() {
        return (DefaultSearchEngineViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28470z0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f28076u7);
        View viewFindViewById2 = view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<DefaultSearchEngineViewModel.Configuration>> realTimeLiveDataM6029c = m22105F().m6029c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6029c.observe(viewLifecycleOwner, new C6254c(new C6253b(view, viewFindViewById, viewFindViewById2)));
        m22105F().m6030d();
    }
}
