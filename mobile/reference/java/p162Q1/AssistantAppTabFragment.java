package p162Q1;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p046E5.Icon;
import p070H.AbstractC0712w;
import p070H.C0700k;
import p070H.C0701l;
import p070H.C0702m;
import p070H.C0703n;
import p070H.C0704o;
import p070H.C0705p;
import p070H.C0706q;
import p070H.C0707r;
import p070H.C0708s;
import p070H.C0709t;
import p225W4.MakeRoundedExtensions;
import p225W4.MakeRoundedExtensions2;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p530x5.MemCache;
import p538y3.DimensionExtensions;
import p544z.EventRefererPage;
import p554I2.AssistantViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.Shadows;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q1.h, reason: use source file name */
/* JADX INFO: compiled from: AssistantAppTabFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002&'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010$¨\u0006("}, m34209d2 = {"LQ1/h;", "LQ1/i;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "LI2/m$a;", "apps", "LN4/Q;", "E", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q;", "LI2/m;", "k", "Le7/g;", "D", "()LI2/m;", "vm", "Lx5/n;", "", "LE5/b;", "l", "C", "()Lx5/n;", "iconCache", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantAppTabFragment extends AssistantFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AssistantViewModel.class), new g(this), new h(null, this), new f(null));

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: Q1.h$a */
    /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LQ1/h$a;", "LN4/v;", "LQ1/h;", "LI2/m$a;", "app", "<init>", "(LQ1/h;LI2/m$a;)V", "g", "LI2/m$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a extends C1384v<a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AssistantViewModel.App app;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AssistantAppTabFragment f8584h;

        /* JADX INFO: renamed from: Q1.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10965a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantAppTabFragment f8585e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AssistantViewModel.App f8586i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10965a(AssistantAppTabFragment assistantAppTabFragment, AssistantViewModel.App app) {
                super(3);
                this.f8585e = assistantAppTabFragment;
                this.f8586i = app;
            }

            /* JADX INFO: renamed from: c */
            public static final void m10128c(AssistantAppTabFragment this$0, AssistantViewModel.App app, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(app, "$app");
                this$0.m10123D().m5982G(app);
                int i10 = C7990f.f27571B;
                Bundle bundle = new Bundle();
                Bundle arguments = this$0.getArguments();
                bundle.putSerializable("navigate strategy", arguments != null ? arguments.getSerializable("navigate strategy") : null);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m10129b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                int i10;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f8585e.m10122C().m39907i(this.f8586i.getPackageName());
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleTitle(this.f8586i.getAppName());
                AssistantAppTabFragment assistantAppTabFragment = this.f8585e;
                AbstractC0712w firewallBlockingStrategy = this.f8586i.getFirewallBlockingStrategy();
                if ((firewallBlockingStrategy instanceof C0704o) || (firewallBlockingStrategy instanceof C0703n) || (firewallBlockingStrategy instanceof C0709t) || (firewallBlockingStrategy instanceof C0708s) || (firewallBlockingStrategy instanceof C0700k) || (firewallBlockingStrategy instanceof C0701l) || (firewallBlockingStrategy instanceof C0702m) || (firewallBlockingStrategy instanceof C0705p) || (firewallBlockingStrategy instanceof C0706q) || (firewallBlockingStrategy instanceof C0707r)) {
                    i10 = C7996l.f29553Y2;
                } else {
                    if (firewallBlockingStrategy != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i10 = C7996l.f29595Z2;
                }
                view.setMiddleSummary(FragmentExtensions.m23996e(assistantAppTabFragment, i10, new Object[]{this.f8585e.m10136x(this.f8586i.getTime())}, null, 4, null));
                view.setMiddleSummaryColorByAttr(this.f8586i.getFirewallBlockingStrategy() != null ? C7986b.f27273G : C7986b.f27299t);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final AssistantAppTabFragment assistantAppTabFragment2 = this.f8585e;
                final AssistantViewModel.App app = this.f8586i;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantAppTabFragment.a.C10965a.m10128c(assistantAppTabFragment2, app, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m10129b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AssistantAppTabFragment assistantAppTabFragment, AssistantViewModel.App app) {
            super(new C10965a(assistantAppTabFragment, app), null, null, null, false, 30, null);
            Intrinsics3.m34267g(app, "app");
            this.f8584h = assistantAppTabFragment;
            this.app = app;
        }
    }

    /* JADX INFO: renamed from: Q1.h$b */
    /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LQ1/h$b;", "LN4/S;", "LQ1/h;", "<init>", "(LQ1/h;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends AbstractC1350S<b> {

        /* JADX INFO: renamed from: Q1.h$b$a */
        /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f8588e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m10130a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m10130a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public b() {
            super(C7991g.f28207L2, a.f8588e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: Q1.h$c */
    /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/m$b;", "it", "Le7/E;", "a", "(LI2/m$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<AssistantViewModel.b, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnimationView f8590i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f8591j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AnimationView animationView, RecyclerView recyclerView) {
            super(1);
            this.f8590i = animationView;
            this.f8591j = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m10131a(AssistantViewModel.b it) {
            Intrinsics3.m34267g(it, "it");
            if (it.m6000a().isEmpty()) {
                AssistantAppTabFragment assistantAppTabFragment = AssistantAppTabFragment.this;
                assistantAppTabFragment.mo9434i(assistantAppTabFragment.m10123D(), EventRefererPage.AssistantEmpty);
            }
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f8590i;
            Intrinsics3.m34266f(preloader, "$preloader");
            RecyclerView recycler = this.f8591j;
            Intrinsics3.m34266f(recycler, "$recycler");
            Animation.m29563p(animation, preloader, recycler, null, 4, null);
            AssistantAppTabFragment assistantAppTabFragment2 = AssistantAppTabFragment.this;
            RecyclerView recycler2 = this.f8591j;
            Intrinsics3.m34266f(recycler2, "$recycler");
            assistantAppTabFragment2.m10126E(recycler2, it.m6000a());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AssistantViewModel.b bVar) {
            m10131a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Q1.h$d */
    /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f8592a;

        public d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f8592a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f8592a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f8592a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: Q1.h$e */
    /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<AssistantViewModel.App> f8593e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AssistantAppTabFragment f8594i;

        /* JADX INFO: renamed from: Q1.h$e$a */
        /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Shadows, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f8595e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10133a(Shadows shadows) {
                Intrinsics3.m34267g(shadows, "$this$shadows");
                shadows.m8682d(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                m10133a(shadows);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: Q1.h$e$b */
        /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<AssistantViewModel.App> f8596e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LinearRecyclerPackager f8597i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AssistantAppTabFragment f8598j;

            /* JADX INFO: renamed from: Q1.h$e$b$a */
            /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f8599e = new a();

                /* JADX INFO: renamed from: Q1.h$e$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AssistantAppTabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C10966a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C10966a f8600e = new C10966a();

                    public C10966a() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                        Intrinsics3.m34267g(list, "list");
                        return Boolean.valueOf(list.isEmpty());
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m10134a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                    placeholder.m8589c(C10966a.f8600e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m10134a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<AssistantViewModel.App> list, LinearRecyclerPackager linearRecyclerPackager, AssistantAppTabFragment assistantAppTabFragment) {
                super(1);
                this.f8596e = list;
                this.f8597i = linearRecyclerPackager;
                this.f8598j = assistantAppTabFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                List<AssistantViewModel.App> list = this.f8596e;
                AssistantAppTabFragment assistantAppTabFragment = this.f8598j;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new a(assistantAppTabFragment, (AssistantViewModel.App) it.next()));
                }
                entities.addAll(arrayList);
                this.f8597i.m8725x(this.f8598j.new b(), a.f8599e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<AssistantViewModel.App> list, AssistantAppTabFragment assistantAppTabFragment) {
            super(1);
            this.f8593e = list;
            this.f8594i = assistantAppTabFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m10132a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8708N(a.f8595e);
            linearRecycler.m8719r(new b(this.f8593e, linearRecycler, this.f8594i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m10132a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Q1.h$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8601e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f8601e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f8601e, false);
        }
    }

    /* JADX INFO: renamed from: Q1.h$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f8602e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment) {
            super(0);
            this.f8602e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f8602e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: Q1.h$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f8603e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f8604i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f8603e = interfaceC10177a;
            this.f8604i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f8603e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f8604i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: Q1.h$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8605e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f8605e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f8605e);
        }
    }

    public AssistantAppTabFragment() {
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new i(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final MemCache<String, Icon> m10122C() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final AssistantViewModel m10123D() {
        return (AssistantViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: E */
    public final RecyclerAssistant m10126E(RecyclerView recyclerView, List<AssistantViewModel.App> apps) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new e(apps, this), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28393o0, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        RealTimeLiveData<AssistantViewModel.b> realTimeLiveDataM5988t = m10123D().m5988t();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5988t.observe(viewLifecycleOwner, new d(new c(animationView, recyclerView)));
        m10123D().m5979D();
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        MakeRoundedExtensions.m13003b(view, DimensionExtensions.m40373b(context, C7986b.f27282c), MakeRoundedExtensions2.Bottom);
    }
}
