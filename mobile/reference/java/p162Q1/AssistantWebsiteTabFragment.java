package p162Q1;

import android.graphics.drawable.Drawable;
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
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Unit;
import p334f7.Iterables2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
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

/* JADX INFO: renamed from: Q1.p, reason: use source file name */
/* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m34209d2 = {"LQ1/p;", "LQ1/i;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "LI2/m$c;", "websites", "LN4/Q;", "C", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "LI2/m;", "k", "Le7/g;", "B", "()LI2/m;", "vm", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantWebsiteTabFragment extends AssistantFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AssistantViewModel.class), new g(this), new h(null, this), new f(null));

    /* JADX INFO: renamed from: Q1.p$a */
    /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"LQ1/p$a;", "LN4/S;", "LQ1/p;", "<init>", "(LQ1/p;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a extends AbstractC1350S<a> {

        /* JADX INFO: renamed from: Q1.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10967a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C10967a f8621e = new C10967a();

            public C10967a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m10142a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m10142a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public a() {
            super(C7991g.f28207L2, C10967a.f8621e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: Q1.p$b */
    /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LQ1/p$b;", "LN4/v;", "LQ1/p;", "LI2/m$c;", "website", "<init>", "(LQ1/p;LI2/m$c;)V", "g", "LI2/m$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends C1384v<b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AssistantViewModel.Website website;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AssistantWebsiteTabFragment f8623h;

        /* JADX INFO: renamed from: Q1.p$b$a */
        /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AssistantViewModel.Website f8624e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AssistantWebsiteTabFragment f8625i;

            /* JADX INFO: renamed from: Q1.p$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10968a extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITI f8626e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10968a(ConstructITI constructITI) {
                    super(1);
                    this.f8626e = constructITI;
                }

                /* JADX INFO: renamed from: a */
                public final void m10146a(Drawable drawable) {
                    StartImage.a.m37261b(this.f8626e, drawable, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m10146a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AssistantViewModel.Website website, AssistantWebsiteTabFragment assistantWebsiteTabFragment) {
                super(3);
                this.f8624e = website;
                this.f8625i = assistantWebsiteTabFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m10144c(AssistantWebsiteTabFragment this$0, AssistantViewModel.Website website, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(website, "$website");
                this$0.m10138B().m5983H(website);
                int i10 = C7990f.f27582C;
                Bundle bundle = new Bundle();
                Bundle arguments = this$0.getArguments();
                bundle.putSerializable("navigate strategy", arguments != null ? arguments.getSerializable("navigate strategy") : null);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m10145b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f8624e.getDomain());
                view.setMiddleSummary(FragmentExtensions.m23996e(this.f8625i, this.f8624e.getBlocked() ? C7996l.f30109l3 : C7996l.f29809e3, new Object[]{this.f8625i.m10136x(this.f8624e.getTime())}, null, 4, null));
                view.setMiddleSummaryColorByAttr(this.f8624e.getBlocked() ? C7986b.f27273G : C7986b.f27299t);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                this.f8625i.m10138B().m5980E(this.f8624e.getNormalizedDomain(), this.f8624e.getCompany(), new C10968a(view));
                final AssistantWebsiteTabFragment assistantWebsiteTabFragment = this.f8625i;
                final AssistantViewModel.Website website = this.f8624e;
                view.setOnClickListener(new View.OnClickListener() { // from class: Q1.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AssistantWebsiteTabFragment.b.a.m10144c(assistantWebsiteTabFragment, website, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m10145b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AssistantWebsiteTabFragment assistantWebsiteTabFragment, AssistantViewModel.Website website) {
            super(new a(website, assistantWebsiteTabFragment), null, null, null, false, 30, null);
            Intrinsics3.m34267g(website, "website");
            this.f8623h = assistantWebsiteTabFragment;
            this.website = website;
        }
    }

    /* JADX INFO: renamed from: Q1.p$c */
    /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/m$b;", "it", "Le7/E;", "a", "(LI2/m$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<AssistantViewModel.b, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f8628i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnimationView f8629j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RecyclerView recyclerView, AnimationView animationView) {
            super(1);
            this.f8628i = recyclerView;
            this.f8629j = animationView;
        }

        /* JADX INFO: renamed from: a */
        public final void m10147a(AssistantViewModel.b it) {
            Intrinsics3.m34267g(it, "it");
            AssistantWebsiteTabFragment assistantWebsiteTabFragment = AssistantWebsiteTabFragment.this;
            RecyclerView recycler = this.f8628i;
            Intrinsics3.m34266f(recycler, "$recycler");
            assistantWebsiteTabFragment.m10139C(recycler, it.m6001b());
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f8629j;
            Intrinsics3.m34266f(preloader, "$preloader");
            RecyclerView recycler2 = this.f8628i;
            Intrinsics3.m34266f(recycler2, "$recycler");
            Animation.m29563p(animation, preloader, recycler2, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AssistantViewModel.b bVar) {
            m10147a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Q1.p$d */
    /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f8630a;

        public d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f8630a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f8630a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f8630a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: Q1.p$e */
    /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<AssistantViewModel.Website> f8631e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AssistantWebsiteTabFragment f8632i;

        /* JADX INFO: renamed from: Q1.p$e$a */
        /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Shadows, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f8633e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10149a(Shadows shadows) {
                Intrinsics3.m34267g(shadows, "$this$shadows");
                shadows.m8682d(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                m10149a(shadows);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: Q1.p$e$b */
        /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<AssistantViewModel.Website> f8634e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LinearRecyclerPackager f8635i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AssistantWebsiteTabFragment f8636j;

            /* JADX INFO: renamed from: Q1.p$e$b$a */
            /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f8637e = new a();

                /* JADX INFO: renamed from: Q1.p$e$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AssistantWebsiteTabFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C10969a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C10969a f8638e = new C10969a();

                    public C10969a() {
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
                public final void m10150a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                    placeholder.m8589c(C10969a.f8638e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m10150a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List<AssistantViewModel.Website> list, LinearRecyclerPackager linearRecyclerPackager, AssistantWebsiteTabFragment assistantWebsiteTabFragment) {
                super(1);
                this.f8634e = list;
                this.f8635i = linearRecyclerPackager;
                this.f8636j = assistantWebsiteTabFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                List<AssistantViewModel.Website> list = this.f8634e;
                AssistantWebsiteTabFragment assistantWebsiteTabFragment = this.f8636j;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new b(assistantWebsiteTabFragment, (AssistantViewModel.Website) it.next()));
                }
                entities.addAll(arrayList);
                this.f8635i.m8725x(this.f8636j.new a(), a.f8637e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<AssistantViewModel.Website> list, AssistantWebsiteTabFragment assistantWebsiteTabFragment) {
            super(1);
            this.f8631e = list;
            this.f8632i = assistantWebsiteTabFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m10148a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8708N(a.f8633e);
            linearRecycler.m8719r(new b(this.f8631e, linearRecycler, this.f8632i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m10148a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Q1.p$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8639e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f8639e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f8639e, false);
        }
    }

    /* JADX INFO: renamed from: Q1.p$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f8640e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment) {
            super(0);
            this.f8640e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f8640e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: Q1.p$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f8641e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f8642i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f8641e = interfaceC10177a;
            this.f8642i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f8641e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f8642i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final AssistantViewModel m10138B() {
        return (AssistantViewModel) this.vm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final RecyclerAssistant m10139C(RecyclerView recyclerView, List<AssistantViewModel.Website> websites) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new e(websites, this), 2, null);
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
        RealTimeLiveData<AssistantViewModel.b> realTimeLiveDataM5988t = m10138B().m5988t();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5988t.observe(viewLifecycleOwner, new d(new c(recyclerView, animationView)));
        m10138B().m5979D();
    }
}
