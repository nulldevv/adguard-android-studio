package com.adguard.android.p269ui.fragment.p271tv;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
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
import com.adguard.android.p269ui.fragment.p271tv.TvAppsManagementFragment;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p005A4.Icon;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p056G1.TvFocusableNavigationFragment;
import p119N1.TvRecyclerEntities;
import p182U1.ScrollUpFinishHelper;
import p251b2.TvAppsManagementViewModel;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p309g.AppExtensions;
import p319h.AppsProvider;
import p344j4.StartImage;
import p362l2.C6504d;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6._Collections;
import p444t4.MemCache;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p494y4.Holder;
import p494y4.OptionalHolder;
import p511L3.CustomSettingsHandler2;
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

/* JADX INFO: compiled from: TvAppsManagementFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0003,-.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR'\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010+¨\u0006/"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Ly4/b;", "Lb2/e$d;", "configurationHolder", "LL3/o;", "v", "(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;", "Lb2/e;", "j", "Lm6/g;", "u", "()Lb2/e;", "vm", "Lt4/n;", "", "LA4/b;", "k", "t", "()Lt4/n;", "iconCache", "l", "LL3/o;", "recyclerAssistant", "Landroidx/recyclerview/widget/RecyclerView;", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAppsManagementFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a */
    /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;", "LN1/a;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "Lb2/e$c;", "app", "Ly4/a;", "", "enabled", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$c;Ly4/a;)V", "g", "Lb2/e$c;", "h", "Ly4/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3765a extends TvRecyclerEntities<C3765a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final TvAppsManagementViewModel.AppToShow app;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAppsManagementFragment f9781i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAppsManagementViewModel.AppToShow f9782e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvAppsManagementFragment f9783i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f9784j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7779a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TvAppsManagementFragment f9785e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TvAppsManagementViewModel.AppToShow f9786i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Holder<Boolean> f9787j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7779a(TvAppsManagementFragment tvAppsManagementFragment, TvAppsManagementViewModel.AppToShow appToShow, Holder<Boolean> holder) {
                    super(1);
                    this.f9785e = tvAppsManagementFragment;
                    this.f9786i = appToShow;
                    this.f9787j = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m11183a(boolean z9) {
                    this.f9785e.m11176u().m9774k(this.f9786i.getApp().getUid(), z9);
                    this.f9787j.m26195b(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11183a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvAppsManagementViewModel.AppToShow appToShow, TvAppsManagementFragment tvAppsManagementFragment, Holder<Boolean> holder) {
                super(3);
                this.f9782e = appToShow;
                this.f9783i = tvAppsManagementFragment;
                this.f9784j = holder;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11181c(UniversalViewHolder.a this_bind, TvAppsManagementFragment this$0, View view, boolean z9) {
                RecyclerView recyclerView;
                Intrinsics.m19859f(this_bind, "$this_bind");
                Intrinsics.m19859f(this$0, "this$0");
                if (this_bind.m3596a() == 2 && z9 && (recyclerView = this$0.recyclerView) != null) {
                    recyclerView.smoothScrollToPosition(0);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m11182b(final UniversalViewHolder.a bind, TvConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(bind, "$this$bind");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f9782e.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                Icon icon = (Icon) this.f9783i.m11175t().m24723b(this.f9782e.getApp().getPackageName());
                StartImage.a.m18845b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.m12305k(this.f9782e.getTrafficRoutingEnabled(), new C7779a(this.f9783i, this.f9782e, this.f9784j));
                final TvAppsManagementFragment tvAppsManagementFragment = this.f9783i;
                view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: G1.g
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z9) {
                        TvAppsManagementFragment.C3765a.a.m11181c(bind, tvAppsManagementFragment, view2, z9);
                    }
                });
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITS tvConstructITS, RecyclerAdapter.b bVar) {
                m11182b(aVar, tvConstructITS, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$b */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3765a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAppsManagementViewModel.AppToShow f9788e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TvAppsManagementViewModel.AppToShow appToShow) {
                super(1);
                this.f9788e = appToShow;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3765a it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(this.f9788e.getApp().getUid() == it.app.getApp().getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$a$c */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3765a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f9789e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvAppsManagementViewModel.AppToShow f9790i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, TvAppsManagementViewModel.AppToShow appToShow) {
                super(1);
                this.f9789e = holder;
                this.f9790i = appToShow;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3765a it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(this.f9789e.m26194a().booleanValue() == ((Boolean) it.enabled.m26194a()).booleanValue() && Intrinsics.m19854a(this.f9790i.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), it.app.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3765a(TvAppsManagementFragment tvAppsManagementFragment, TvAppsManagementViewModel.AppToShow app, Holder<Boolean> enabled) {
            super(C5311f.f12444m0, new a(app, tvAppsManagementFragment, enabled), null, new b(app), new c(enabled, app), 4, null);
            Intrinsics.m19859f(app, "app");
            Intrinsics.m19859f(enabled, "enabled");
            this.f9781i = tvAppsManagementFragment;
            this.app = app;
            this.enabled = enabled;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b */
    /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;", "LN1/a;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "Lb2/e$b;", "appGroup", "Ly4/a;", "", "enabled", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;Lb2/e$b;Ly4/a;)V", "g", "Lb2/e$b;", "h", "Ly4/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3766b extends TvRecyclerEntities<C3766b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final TvAppsManagementViewModel.AppGroupToShow appGroup;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAppsManagementFragment f9793i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAppsManagementViewModel.AppGroupToShow f9794e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f9795i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TvAppsManagementFragment f9796j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7780a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TvAppsManagementFragment f9797e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TvAppsManagementViewModel.AppGroupToShow f9798i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Holder<Boolean> f9799j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7780a(TvAppsManagementFragment tvAppsManagementFragment, TvAppsManagementViewModel.AppGroupToShow appGroupToShow, Holder<Boolean> holder) {
                    super(1);
                    this.f9797e = tvAppsManagementFragment;
                    this.f9798i = appGroupToShow;
                    this.f9799j = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m11191a(boolean z9) {
                    this.f9797e.m11176u().m9774k(this.f9798i.getUid(), z9);
                    this.f9799j.m26195b(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11191a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvAppsManagementViewModel.AppGroupToShow appGroupToShow, Holder<Boolean> holder, TvAppsManagementFragment tvAppsManagementFragment) {
                super(3);
                this.f9794e = appGroupToShow;
                this.f9795i = holder;
                this.f9796j = tvAppsManagementFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11189c(UniversalViewHolder.a this_bind, TvAppsManagementFragment this$0, View view, boolean z9) {
                RecyclerView recyclerView;
                Intrinsics.m19859f(this_bind, "$this_bind");
                Intrinsics.m19859f(this$0, "this$0");
                if (this_bind.m3596a() == 2 && z9 && (recyclerView = this$0.recyclerView) != null) {
                    recyclerView.smoothScrollToPosition(0);
                }
            }

            /* JADX WARN: Code duplicated, block: B:11:0x004c  */
            /* JADX INFO: renamed from: b */
            public final void m11190b(final UniversalViewHolder.a bind, TvConstructITS view, RecyclerAdapter.b bVar) {
                Drawable drawable;
                String packageName;
                Intrinsics.m19859f(bind, "$this$bind");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(AppExtensions.m14992a(this.f9794e.m9776a(), view.getContext()));
                AppsProvider.d dVar = (AppsProvider.d) _Collections.m21925o0(this.f9794e.m9776a());
                if (dVar == null || (packageName = dVar.getPackageName()) == null) {
                    drawable = ContextCompat.getDrawable(view.getContext(), C6504d.f16998a);
                } else {
                    Icon icon = (Icon) this.f9796j.m11175t().m24723b(packageName);
                    drawable = icon != null ? icon.getDrawable() : null;
                    if (drawable == null) {
                        drawable = ContextCompat.getDrawable(view.getContext(), C6504d.f16998a);
                    }
                }
                StartImage.a.m18845b(view, drawable, false, 2, null);
                view.m12305k(this.f9795i.m26194a().booleanValue(), new C7780a(this.f9796j, this.f9794e, this.f9795i));
                final TvAppsManagementFragment tvAppsManagementFragment = this.f9796j;
                view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: G1.h
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view2, boolean z9) {
                        TvAppsManagementFragment.C3766b.a.m11189c(bind, tvAppsManagementFragment, view2, z9);
                    }
                });
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITS tvConstructITS, RecyclerAdapter.b bVar) {
                m11190b(aVar, tvConstructITS, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$b */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3766b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvAppsManagementViewModel.AppGroupToShow f9800e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TvAppsManagementViewModel.AppGroupToShow appGroupToShow) {
                super(1);
                this.f9800e = appGroupToShow;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3766b it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(this.f9800e.getUid() == it.appGroup.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$b$c */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$b;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3766b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f9801e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvAppsManagementViewModel.AppGroupToShow f9802i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, TvAppsManagementViewModel.AppGroupToShow appGroupToShow) {
                super(1);
                this.f9801e = holder;
                this.f9802i = appGroupToShow;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x007b  */
            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3766b it) {
                boolean z9;
                Intrinsics.m19859f(it, "it");
                if (this.f9801e.m26194a().booleanValue() == ((Boolean) it.enabled.m26194a()).booleanValue()) {
                    List<AppsProvider.d> listM9776a = this.f9802i.m9776a();
                    ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9776a, 10));
                    Iterator<T> it2 = listM9776a.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((AppsProvider.d) it2.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                    }
                    List<AppsProvider.d> listM9776a2 = it.appGroup.m9776a();
                    ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM9776a2, 10));
                    Iterator<T> it3 = listM9776a2.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((AppsProvider.d) it3.next()).getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                    }
                    if (Intrinsics.m19854a(arrayList, arrayList2)) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3766b(TvAppsManagementFragment tvAppsManagementFragment, TvAppsManagementViewModel.AppGroupToShow appGroup, Holder<Boolean> enabled) {
            super(C5311f.f12444m0, new a(appGroup, enabled, tvAppsManagementFragment), null, new b(appGroup), new c(enabled, appGroup), 4, null);
            Intrinsics.m19859f(appGroup, "appGroup");
            Intrinsics.m19859f(enabled, "enabled");
            this.f9793i = tvAppsManagementFragment;
            this.appGroup = appGroup;
            this.enabled = enabled;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$c */
    /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;", "LL3/p;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3767c extends RecyclerEntities3<C3767c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$c$a */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Landroid/view/View;", "<anonymous parameter 0>", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f9804e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m11194a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "<anonymous parameter 0>");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m11194a(aVar, view, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$c$b */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3767c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9805e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3767c it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$c$c */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;", "Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvAppsManagementFragment$c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3767c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f9806e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3767c it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        public C3767c() {
            super(C5311f.f12446n0, a.f9804e, null, b.f9805e, c.f9806e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$d */
    /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/e$d;", "it", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3768d extends Lambda implements Function1<OptionalHolder<TvAppsManagementViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnimationView f9808i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f9809j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$d$a */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f9810e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f9810e = animationView;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f9810e.m12132e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3768d(AnimationView animationView, RecyclerView recyclerView) {
            super(1);
            this.f9808i = animationView;
            this.f9809j = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m11197a(OptionalHolder<TvAppsManagementViewModel.Configuration> it) {
            Intrinsics.m19859f(it, "it");
            RecyclerAssistant recyclerAssistant = TvAppsManagementFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m3582a();
                return;
            }
            Animation animation = Animation.f12118a;
            AnimationView progress = this.f9808i;
            Intrinsics.m19858e(progress, "$progress");
            RecyclerView recyclerView = this.f9809j;
            Intrinsics.m19858e(recyclerView, "$recyclerView");
            animation.m14347m(progress, recyclerView, new a(this.f9808i));
            TvAppsManagementFragment tvAppsManagementFragment = TvAppsManagementFragment.this;
            RecyclerView recyclerView2 = this.f9809j;
            Intrinsics.m19858e(recyclerView2, "$recyclerView");
            tvAppsManagementFragment.recyclerAssistant = tvAppsManagementFragment.m11177v(recyclerView2, it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvAppsManagementViewModel.Configuration> optionalHolder) {
            m11197a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$e */
    /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3769e implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f9811a;

        public C3769e(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f9811a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9811a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9811a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f */
    /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3770f extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TvAppsManagementViewModel.Configuration> f9812e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAppsManagementFragment f9813i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$a */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TvAppsManagementViewModel.Configuration> f9814e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvAppsManagementFragment f9815i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TvAppsManagementViewModel.Configuration> optionalHolder, TvAppsManagementFragment tvAppsManagementFragment) {
                super(1);
                this.f9814e = optionalHolder;
                this.f9815i = tvAppsManagementFragment;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                TvAppsManagementViewModel.Configuration configurationM26196a = this.f9814e.m26196a();
                if (configurationM26196a == null) {
                    return;
                }
                entities.add(this.f9815i.new C3767c());
                List<TvAppsManagementViewModel.AppGroupToShow> listM9781a = configurationM26196a.m9781a();
                TvAppsManagementFragment tvAppsManagementFragment = this.f9815i;
                ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9781a, 10));
                for (TvAppsManagementViewModel.AppGroupToShow appGroupToShow : listM9781a) {
                    arrayList.add(new C3766b(tvAppsManagementFragment, appGroupToShow, new Holder(Boolean.valueOf(appGroupToShow.getTrafficRoutingEnabled()))));
                }
                entities.addAll(arrayList);
                List<TvAppsManagementViewModel.AppToShow> listM9782b = configurationM26196a.m9782b();
                TvAppsManagementFragment tvAppsManagementFragment2 = this.f9815i;
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM9782b, 10));
                for (TvAppsManagementViewModel.AppToShow appToShow : listM9782b) {
                    arrayList2.add(new C3765a(tvAppsManagementFragment2, appToShow, new Holder(Boolean.valueOf(appToShow.getTrafficRoutingEnabled()))));
                }
                entities.addAll(arrayList2);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$b */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/j;", "Lm6/E;", "a", "(LL3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f9816e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$b$a */
            /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f9817e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m11200a(RecyclerEntities3<?> hideIf, int i9) {
                    Intrinsics.m19859f(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
                    return m11200a(recyclerEntities3, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11199a(DividerHandlers2 divider) {
                Intrinsics.m19859f(divider, "$this$divider");
                divider.m3552e(a.f9817e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers2 dividerHandlers2) {
                m11199a(dividerHandlers2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$f$c */
        /* JADX INFO: compiled from: TvAppsManagementFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/i;", "Lm6/E;", "a", "(LL3/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f9818e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11201a(CustomSettingsHandler2 customSettings) {
                Intrinsics.m19859f(customSettings, "$this$customSettings");
                customSettings.m3545g(true);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler2 customSettingsHandler2) {
                m11201a(customSettingsHandler2);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3770f(OptionalHolder<TvAppsManagementViewModel.Configuration> optionalHolder, TvAppsManagementFragment tvAppsManagementFragment) {
            super(1);
            this.f9812e = optionalHolder;
            this.f9813i = tvAppsManagementFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11198a(LinearRecyclerPackager linearRecycler) {
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new a(this.f9812e, this.f9813i));
            linearRecycler.m3511m(b.f9816e);
            linearRecycler.m3510l(c.f9818e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m11198a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3771g extends Lambda implements InterfaceC0107a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9819e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3771g(String str) {
            super(0);
            this.f9819e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, t4.n<java.lang.String, A4.b>] */
        @Override // p016B6.InterfaceC0107a
        public final MemCache<String, Icon> invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(MemCache.class), this.f9819e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3772h extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9820e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3772h(String str) {
            super(0);
            this.f9820e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f9820e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3773i extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f9821e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3773i(Fragment fragment) {
            super(0);
            this.f9821e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f9821e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3774j extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9822e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3774j(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f9822e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f9822e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3775k extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f9823e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3775k(Lazy5 lazy5) {
            super(0);
            this.f9823e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f9823e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAppsManagementFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3776l extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9824e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f9825i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3776l(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f9824e = interfaceC0107a;
            this.f9825i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f9824e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f9825i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvAppsManagementFragment() {
        C3772h c3772h = new C3772h(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3774j(new C3773i(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvAppsManagementViewModel.class), new C3775k(lazy5M21606b), new C3776l(null, lazy5M21606b), c3772h);
        DI di = DI.f21784a;
        this.iconCache = LazyJVM.m21605a(new C3771g(null));
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View getPrivacyPolicy() {
        return this.recyclerView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12403K, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C5310e.f12350m1);
        this.recyclerView = recyclerView;
        AnimationView animationView = (AnimationView) view.findViewById(C5310e.f12326e1);
        RealTimeLiveData<OptionalHolder<TvAppsManagementViewModel.Configuration>> realTimeLiveDataM9769f = m11176u().m9769f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9769f.observe(viewLifecycleOwner, new C3769e(new C3768d(animationView, recyclerView)));
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ScrollUpFinishHelper(0, 1, null));
        }
        m11176u().m9772i();
    }

    /* JADX INFO: renamed from: t */
    public final MemCache<String, Icon> m11175t() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final TvAppsManagementViewModel m11176u() {
        return (TvAppsManagementViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: v */
    public final RecyclerAssistant m11177v(RecyclerView recyclerView, OptionalHolder<TvAppsManagementViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m3555b(recyclerView, null, new C3770f(configurationHolder, this), 2, null);
    }
}
