package com.adguard.android.p269ui.fragment.p271tv.user_rules;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.StringRes;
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
import com.adguard.android.p269ui.fragment.p271tv.user_rules.TvUserRulesFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITC;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p058G3.TvDialogFragment;
import p119N1.TvRecyclerEntities2;
import p119N1.TvRecyclerEntities3;
import p175T3.VisibilityExtensions;
import p182U1.FocusUtils;
import p182U1.ScrollUpFinishHelper;
import p251b2.TvUserRulesViewModel;
import p261c2.UserFilterType;
import p263c4.RealTimeLiveData;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p344j4.EndImage;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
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

/* JADX INFO: compiled from: TvUserRulesFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 82\u00020\u0001:\u00039:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0019\u001a\u00020\u0018*\u00020\n2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0016H\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u0006<"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "m", "()Landroid/view/View;", "Ly4/b;", "Lb2/G$a;", "configurationHolder", "LL3/o;", "G", "(Landroid/view/View;Ly4/b;)LL3/o;", "", "C", "(Lb2/G$a;)I", "Lb2/G;", "j", "Lm6/g;", "D", "()Lb2/G;", "vm", "k", "LL3/o;", "recyclerAssistant", "Landroid/widget/Button;", "l", "Landroid/widget/Button;", "syntaxButton", "deleteButton", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "title", "Lc2/a;", "o", "Lc2/a;", "userFilterType", "Landroidx/recyclerview/widget/RecyclerView;", "p", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "q", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvUserRulesFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button syntaxButton;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Button deleteButton;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public UserFilterType userFilterType;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$a */
    /* JADX INFO: compiled from: TvUserRulesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$a;", "LN1/c;", "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4104a extends TvRecyclerEntities3<C4104a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$a$a */
        /* JADX INFO: compiled from: TvUserRulesFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvUserRulesFragment f10609e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvUserRulesFragment tvUserRulesFragment) {
                super(3);
                this.f10609e = tvUserRulesFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11730c(TvUserRulesFragment this$0, View view) {
                Intrinsics.m19859f(this$0, "this$0");
                int i9 = C5310e.f12348m;
                Bundle bundle = new Bundle();
                bundle.putSerializable("tv_add_user_filter_mode", this$0.userFilterType);
                Unit unit = Unit.f18551a;
                this$0.m7334h(i9, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m11731b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C5315j.f12750o4);
                EndImage.a.m18842a(view, C5309d.f12232z, false, 2, null);
                final TvUserRulesFragment tvUserRulesFragment = this.f10609e;
                view.setOnClickListener(new View.OnClickListener() { // from class: M1.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TvUserRulesFragment.C4104a.a.m11730c(tvUserRulesFragment, view2);
                    }
                });
                FocusUtils.m6501b(view);
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m11731b(aVar, constructITI, bVar);
                return Unit.f18551a;
            }
        }

        public C4104a() {
            super(new a(TvUserRulesFragment.this), null, null, null, 14, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c */
    /* JADX INFO: compiled from: TvUserRulesFragment.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;", "LN1/b;", "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;", "Lc2/a;", "type", "", "rule", "", "enabled", "<init>", "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;Lc2/a;Ljava/lang/String;Z)V", "g", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C4106c extends TvRecyclerEntities2<C4106c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String rule;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean enabled;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvUserRulesFragment f10612i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$a */
        /* JADX INFO: compiled from: TvUserRulesFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITC, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f10613e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f10614i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TvUserRulesFragment f10615j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ UserFilterType f10616k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvUserRulesFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7785a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TvUserRulesFragment f10617e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f10618i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ UserFilterType f10619j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7785a(TvUserRulesFragment tvUserRulesFragment, String str, UserFilterType userFilterType) {
                    super(1);
                    this.f10617e = tvUserRulesFragment;
                    this.f10618i = str;
                    this.f10619j = userFilterType;
                }

                /* JADX INFO: renamed from: a */
                public final void m11735a(boolean z9) {
                    this.f10617e.m11727D().m9669i(this.f10618i, z9, this.f10619j);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11735a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z9, TvUserRulesFragment tvUserRulesFragment, UserFilterType userFilterType) {
                super(3);
                this.f10613e = str;
                this.f10614i = z9;
                this.f10615j = tvUserRulesFragment;
                this.f10616k = userFilterType;
            }

            /* JADX INFO: renamed from: a */
            public final void m11734a(UniversalViewHolder.a aVar, TvConstructITC view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f10613e);
                view.setMiddleTitleSingleLine(true);
                FocusUtils.m6501b(view);
                view.m12295m(this.f10614i, new C7785a(this.f10615j, this.f10613e, this.f10616k));
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITC tvConstructITC, RecyclerAdapter.b bVar) {
                m11734a(aVar, tvConstructITC, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$b */
        /* JADX INFO: compiled from: TvUserRulesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;", "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4106c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f10620e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f10620e = str;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4106c it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(Intrinsics.m19854a(it.getRule(), this.f10620e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c$c */
        /* JADX INFO: compiled from: TvUserRulesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;", "Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment$c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4106c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f10621e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f10622i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z9) {
                super(1);
                this.f10621e = str;
                this.f10622i = z9;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4106c it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(Intrinsics.m19854a(it.getRule(), this.f10621e) && it.getEnabled() == this.f10622i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4106c(TvUserRulesFragment tvUserRulesFragment, UserFilterType type, String rule, boolean z9) {
            super(new a(rule, z9, tvUserRulesFragment, type), null, new b(rule), new c(rule, z9), 2, null);
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(rule, "rule");
            this.f10612i = tvUserRulesFragment;
            this.rule = rule;
            this.enabled = z9;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRule() {
            return this.rule;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$d */
    /* JADX INFO: compiled from: TvUserRulesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/G$a;", "configurationHolder", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4107d extends Lambda implements Function1<OptionalHolder<TvUserRulesViewModel.a>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f10624i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4107d(View view) {
            super(1);
            this.f10624i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m11738a(OptionalHolder<TvUserRulesViewModel.a> configurationHolder) {
            Intrinsics.m19859f(configurationHolder, "configurationHolder");
            TvUserRulesViewModel.a aVarM26196a = configurationHolder.m26196a();
            if (aVarM26196a == null) {
                return;
            }
            RecyclerAssistant recyclerAssistant = TvUserRulesFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m3582a();
                return;
            }
            TvUserRulesFragment tvUserRulesFragment = TvUserRulesFragment.this;
            tvUserRulesFragment.recyclerAssistant = tvUserRulesFragment.m11728G(this.f10624i, configurationHolder);
            if (!aVarM26196a.m9670a().isEmpty()) {
                Button button = TvUserRulesFragment.this.deleteButton;
                if (button != null) {
                    VisibilityExtensions.m6346c(button);
                }
            } else {
                Button button2 = TvUserRulesFragment.this.deleteButton;
                if (button2 != null) {
                    VisibilityExtensions.m6345b(button2, false, 1, null);
                }
            }
            TextView textView = TvUserRulesFragment.this.title;
            if (textView == null) {
                return;
            }
            textView.setText(this.f10624i.getContext().getString(TvUserRulesFragment.this.m11726C(aVarM26196a)));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvUserRulesViewModel.a> optionalHolder) {
            m11738a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$e */
    /* JADX INFO: compiled from: TvUserRulesFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4108e implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10625a;

        public C4108e(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10625a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10625a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10625a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f */
    /* JADX INFO: compiled from: TvUserRulesFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4109f extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<TvUserRulesViewModel.a> f10627i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a */
        /* JADX INFO: compiled from: TvUserRulesFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TvUserRulesViewModel.a> f10628e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvUserRulesFragment f10629i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ LinearRecyclerPackager f10630j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvUserRulesFragment.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/j;", "Lm6/E;", "a", "(LL3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7786a extends Lambda implements Function1<DividerHandlers2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C7786a f10631e = new C7786a();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: TvUserRulesFragment.kt */
                @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
                public static final class C7787a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C7787a f10632e = new C7787a();

                    public C7787a() {
                        super(2);
                    }

                    /* JADX INFO: renamed from: a */
                    public final Boolean m11741a(RecyclerEntities3<?> hideIf, int i9) {
                        Intrinsics.m19859f(hideIf, "$this$hideIf");
                        return Boolean.TRUE;
                    }

                    @Override // p522kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
                        return m11741a(recyclerEntities3, num.intValue());
                    }
                }

                public C7786a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m11740a(DividerHandlers2 divider) {
                    Intrinsics.m19859f(divider, "$this$divider");
                    divider.m3552e(C7787a.f10632e);
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers2 dividerHandlers2) {
                    m11740a(dividerHandlers2);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TvUserRulesViewModel.a> optionalHolder, TvUserRulesFragment tvUserRulesFragment, LinearRecyclerPackager linearRecyclerPackager) {
                super(1);
                this.f10628e = optionalHolder;
                this.f10629i = tvUserRulesFragment;
                this.f10630j = linearRecyclerPackager;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                TvUserRulesViewModel.a aVarM26196a = this.f10628e.m26196a();
                if (aVarM26196a == null) {
                    return;
                }
                entities.add(this.f10629i.new C4104a());
                List<String> listM9670a = aVarM26196a.m9670a();
                TvUserRulesFragment tvUserRulesFragment = this.f10629i;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9670a, 10));
                for (String str : listM9670a) {
                    UserFilterType userFilterType = tvUserRulesFragment.userFilterType;
                    if (userFilterType == null) {
                        return;
                    } else {
                        arrayList.add(new C4106c(tvUserRulesFragment, userFilterType, str, !aVarM26196a.m9671b().contains(str)));
                    }
                }
                entities.addAll(arrayList);
                this.f10630j.m3511m(C7786a.f10631e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4109f(OptionalHolder<TvUserRulesViewModel.a> optionalHolder) {
            super(1);
            this.f10627i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m11739a(LinearRecyclerPackager linearRecycler) {
            RecyclerView recyclerView;
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new a(this.f10627i, TvUserRulesFragment.this, linearRecycler));
            View view = TvUserRulesFragment.this.getView();
            if (view == null || (recyclerView = (RecyclerView) view.findViewById(C5310e.f12350m1)) == null) {
                return;
            }
            recyclerView.addOnScrollListener(new ScrollUpFinishHelper(0, 1, null));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m11739a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$g */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4110g extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10633e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4110g(String str) {
            super(0);
            this.f10633e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10633e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4111h extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10634e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4111h(Fragment fragment) {
            super(0);
            this.f10634e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10634e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4112i extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10635e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4112i(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10635e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10635e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4113j extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10636e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4113j(Lazy5 lazy5) {
            super(0);
            this.f10636e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10636e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4114k extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10637e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10638i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4114k(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10637e = interfaceC0107a;
            this.f10638i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10637e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10638i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvUserRulesFragment() {
        C4110g c4110g = new C4110g(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4112i(new C4111h(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvUserRulesViewModel.class), new C4113j(lazy5M21606b), new C4114k(null, lazy5M21606b), c4110g);
    }

    /* JADX INFO: renamed from: E */
    public static final void m11715E(TvUserRulesFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        int i9 = C5310e.f12351n;
        Bundle bundle = new Bundle();
        bundle.putSerializable("tv_remove_user_filter_mode", this$0.userFilterType);
        Unit unit = Unit.f18551a;
        this$0.m7334h(i9, bundle);
    }

    /* JADX INFO: renamed from: F */
    public static final void m11716F(TvUserRulesFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        int i9 = C5310e.f12345l;
        Bundle bundle = new Bundle();
        bundle.putSerializable("tv_about_user_rule_syntax_mode", this$0.userFilterType);
        Unit unit = Unit.f18551a;
        this$0.m7334h(i9, bundle);
    }

    @StringRes
    /* JADX INFO: renamed from: C */
    public final int m11726C(TvUserRulesViewModel.a aVar) {
        if (aVar instanceof TvUserRulesViewModel.a.b) {
            return C5315j.f12756p4;
        }
        if (aVar instanceof TvUserRulesViewModel.a.C7751a) {
            return C5315j.f12743n3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: D */
    public final TvUserRulesViewModel m11727D() {
        return (TvUserRulesViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final RecyclerAssistant m11728G(View view, OptionalHolder<TvUserRulesViewModel.a> optionalHolder) {
        View viewFindViewById = view.findViewById(C5310e.f12350m1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        return LinearRecyclerPackager2.m3555b((RecyclerView) viewFindViewById, null, new C4109f(optionalHolder), 2, null);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.recycler;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12442l0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("tv_user_filter_mode") : null;
        this.userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        TvUserRulesViewModel tvUserRulesViewModelM11727D = m11727D();
        UserFilterType userFilterType = this.userFilterType;
        if (userFilterType == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
        } else {
            tvUserRulesViewModelM11727D.m9668e(userFilterType);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.syntaxButton = (Button) view.findViewById(C5310e.f12238B1);
        this.deleteButton = (Button) view.findViewById(C5310e.f12343k0);
        this.recycler = (RecyclerView) view.findViewById(C5310e.f12350m1);
        this.title = (TextView) view.findViewById(C5310e.f12250F1);
        RealTimeLiveData<OptionalHolder<TvUserRulesViewModel.a>> realTimeLiveDataM9667d = m11727D().m9667d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9667d.observe(viewLifecycleOwner, new C4108e(new C4107d(view)));
        Button button = this.deleteButton;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: M1.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUserRulesFragment.m11715E(this.f3284e, view2);
                }
            });
        }
        Button button2 = this.syntaxButton;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: M1.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvUserRulesFragment.m11716F(this.f3285e, view2);
                }
            });
        }
    }
}
