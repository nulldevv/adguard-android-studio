package com.adguard.android.p269ui.fragment.p271tv.user_rules;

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
import com.adguard.android.p269ui.fragment.p271tv.user_rules.TvRemoveUserRuleFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p058G3.TvDialogFragment;
import p119N1.TvRecyclerEntities3;
import p182U1.ScrollUpFinishHelper;
import p251b2.TvRemoveUserRuleViewModel;
import p261c2.UserFilterType;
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

/* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u001a\u001a\u00020\u0019*\u00020\n2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "m", "()Landroid/view/View;", "Ly4/b;", "Lb2/C$a;", "configurationHolder", "Lc2/a;", "userRulesType", "LL3/o;", "z", "(Landroid/view/View;Ly4/b;Lc2/a;)LL3/o;", "Lb2/C;", "j", "Lm6/g;", "x", "()Lb2/C;", "vm", "k", "LL3/o;", "recyclerAssistant", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "closeButton", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvRemoveUserRuleFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button closeButton;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b */
    /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment$b;", "LN1/c;", "Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;", "", "rule", "Lc2/a;", "userRulesType", "<init>", "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ljava/lang/String;Lc2/a;)V", "g", "Ljava/lang/String;", "getRule", "()Ljava/lang/String;", "h", "Lc2/a;", "getUserRulesType", "()Lc2/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4095b extends TvRecyclerEntities3<C4095b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String rule;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final UserFilterType userRulesType;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvRemoveUserRuleFragment f10578i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a */
        /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f10579e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvRemoveUserRuleFragment f10580i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserFilterType f10581j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, TvRemoveUserRuleFragment tvRemoveUserRuleFragment, UserFilterType userFilterType) {
                super(3);
                this.f10579e = str;
                this.f10580i = tvRemoveUserRuleFragment;
                this.f10581j = userFilterType;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11707c(TvRemoveUserRuleFragment this$0, String rule, UserFilterType userRulesType, View view) {
                Intrinsics.m19859f(this$0, "this$0");
                Intrinsics.m19859f(rule, "$rule");
                Intrinsics.m19859f(userRulesType, "$userRulesType");
                this$0.m11704x().m9645i(rule, userRulesType);
            }

            /* JADX INFO: renamed from: b */
            public final void m11708b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f10579e);
                view.setMiddleTitleSingleLine(true);
                EndImage.a.m18842a(view, C5309d.f12217k, false, 2, null);
                final TvRemoveUserRuleFragment tvRemoveUserRuleFragment = this.f10580i;
                final String str = this.f10579e;
                final UserFilterType userFilterType = this.f10581j;
                view.setOnClickListener(new View.OnClickListener() { // from class: M1.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TvRemoveUserRuleFragment.C4095b.a.m11707c(tvRemoveUserRuleFragment, str, userFilterType, view2);
                    }
                });
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m11708b(aVar, constructITI, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4095b(TvRemoveUserRuleFragment tvRemoveUserRuleFragment, String rule, UserFilterType userRulesType) {
            super(new a(rule, tvRemoveUserRuleFragment, userRulesType), null, null, null, 14, null);
            Intrinsics.m19859f(rule, "rule");
            Intrinsics.m19859f(userRulesType, "userRulesType");
            this.f10578i = tvRemoveUserRuleFragment;
            this.rule = rule;
            this.userRulesType = userRulesType;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$c */
    /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/C$a;", "configurationHolder", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4096c extends Lambda implements Function1<OptionalHolder<TvRemoveUserRuleViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f10583i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ UserFilterType f10584j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4096c(View view, UserFilterType userFilterType) {
            super(1);
            this.f10583i = view;
            this.f10584j = userFilterType;
        }

        /* JADX INFO: renamed from: a */
        public final void m11709a(OptionalHolder<TvRemoveUserRuleViewModel.Configuration> configurationHolder) {
            List<String> listM9646a;
            Intrinsics.m19859f(configurationHolder, "configurationHolder");
            TvRemoveUserRuleViewModel.Configuration configurationM26196a = configurationHolder.m26196a();
            if (configurationM26196a != null && (listM9646a = configurationM26196a.m9646a()) != null && listM9646a.isEmpty()) {
                TvRemoveUserRuleFragment.this.m1725n();
                return;
            }
            RecyclerAssistant recyclerAssistant = TvRemoveUserRuleFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m3582a();
            } else {
                TvRemoveUserRuleFragment tvRemoveUserRuleFragment = TvRemoveUserRuleFragment.this;
                tvRemoveUserRuleFragment.recyclerAssistant = tvRemoveUserRuleFragment.m11705z(this.f10583i, configurationHolder, this.f10584j);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvRemoveUserRuleViewModel.Configuration> optionalHolder) {
            m11709a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$d */
    /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4097d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10585a;

        public C4097d(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10585a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10585a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10585a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e */
    /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4098e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<TvRemoveUserRuleViewModel.Configuration> f10587i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ UserFilterType f10588j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a */
        /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TvRemoveUserRuleViewModel.Configuration> f10589e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvRemoveUserRuleFragment f10590i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserFilterType f10591j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TvRemoveUserRuleViewModel.Configuration> optionalHolder, TvRemoveUserRuleFragment tvRemoveUserRuleFragment, UserFilterType userFilterType) {
                super(1);
                this.f10589e = optionalHolder;
                this.f10590i = tvRemoveUserRuleFragment;
                this.f10591j = userFilterType;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                TvRemoveUserRuleViewModel.Configuration configurationM26196a = this.f10589e.m26196a();
                if (configurationM26196a == null) {
                    return;
                }
                List<String> listM9646a = configurationM26196a.m9646a();
                TvRemoveUserRuleFragment tvRemoveUserRuleFragment = this.f10590i;
                UserFilterType userFilterType = this.f10591j;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9646a, 10));
                Iterator<T> it = listM9646a.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C4095b(tvRemoveUserRuleFragment, (String) it.next(), userFilterType));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$b */
        /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/j;", "Lm6/E;", "a", "(LL3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f10592e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$b$a */
            /* JADX INFO: compiled from: TvRemoveUserRuleFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f10593e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m11712a(RecyclerEntities3<?> hideIf, int i9) {
                    Intrinsics.m19859f(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
                    return m11712a(recyclerEntities3, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11711a(DividerHandlers2 divider) {
                Intrinsics.m19859f(divider, "$this$divider");
                divider.m3552e(a.f10593e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers2 dividerHandlers2) {
                m11711a(dividerHandlers2);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4098e(OptionalHolder<TvRemoveUserRuleViewModel.Configuration> optionalHolder, UserFilterType userFilterType) {
            super(1);
            this.f10587i = optionalHolder;
            this.f10588j = userFilterType;
        }

        /* JADX INFO: renamed from: a */
        public final void m11710a(LinearRecyclerPackager linearRecycler) {
            RecyclerView recyclerView;
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new a(this.f10587i, TvRemoveUserRuleFragment.this, this.f10588j));
            linearRecycler.m3511m(b.f10592e);
            View view = TvRemoveUserRuleFragment.this.getView();
            if (view == null || (recyclerView = (RecyclerView) view.findViewById(C5310e.f12350m1)) == null) {
                return;
            }
            recyclerView.addOnScrollListener(new ScrollUpFinishHelper(0, 1, null));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m11710a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4099f extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10594e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4099f(String str) {
            super(0);
            this.f10594e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10594e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4100g extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10595e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4100g(Fragment fragment) {
            super(0);
            this.f10595e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10595e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4101h extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10596e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4101h(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10596e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10596e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4102i extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10597e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4102i(Lazy5 lazy5) {
            super(0);
            this.f10597e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10597e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4103j extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10598e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10599i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4103j(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10598e = interfaceC0107a;
            this.f10599i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10598e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10599i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvRemoveUserRuleFragment() {
        C4099f c4099f = new C4099f(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4101h(new C4100g(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvRemoveUserRuleViewModel.class), new C4102i(lazy5M21606b), new C4103j(null, lazy5M21606b), c4099f);
    }

    /* JADX INFO: renamed from: y */
    public static final void m11703y(TvRemoveUserRuleFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m1725n();
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.closeButton;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12428e0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("tv_remove_user_filter_mode") : null;
        UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        Button button = (Button) view.findViewById(C5310e.f12296V);
        button.setOnClickListener(new View.OnClickListener() { // from class: M1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvRemoveUserRuleFragment.m11703y(this.f3280e, view2);
            }
        });
        this.closeButton = button;
        RealTimeLiveData<OptionalHolder<TvRemoveUserRuleViewModel.Configuration>> realTimeLiveDataM9640d = m11704x().m9640d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9640d.observe(viewLifecycleOwner, new C4097d(new C4096c(view, userFilterType)));
        m11704x().m9641e(userFilterType);
    }

    /* JADX INFO: renamed from: x */
    public final TvRemoveUserRuleViewModel m11704x() {
        return (TvRemoveUserRuleViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: z */
    public final RecyclerAssistant m11705z(View view, OptionalHolder<TvRemoveUserRuleViewModel.Configuration> optionalHolder, UserFilterType userFilterType) {
        View viewFindViewById = view.findViewById(C5310e.f12350m1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        return LinearRecyclerPackager2.m3555b((RecyclerView) viewFindViewById, null, new C4098e(optionalHolder, userFilterType), 2, null);
    }
}
