package com.adguard.android.p269ui.fragment.p271tv.protection;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.fragment.p271tv.protection.TvDnsProtectionFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import java.util.ArrayList;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p047F1.AddDnsServerData;
import p047F1.DnsServerNavigationEvents2;
import p047F1.DnsServerTypeExtensions;
import p058G3.TvDialog3;
import p184U3.ViewColorStrategyExtensions;
import p202W3.NavigationFragment;
import p251b2.TvDnsProtectionViewModel;
import p261c2.UserFilterType;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p432s2.Subscription2;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010$\u001a\u00020\u0006*\u00020!2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u00104R$\u0010;\u001a\u0012\u0012\u0004\u0012\u00020706j\b\u0012\u0004\u0012\u000207`88\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/TvDnsProtectionFragment;", "LW3/e;", "<init>", "()V", "LF1/a;", "dnsServerData", "Lm6/E;", "u", "(LF1/a;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "LF1/b;", "dnsServerEvent", "v", "(LF1/b;)V", "bundle", "sourceView", "x", "(Landroid/os/Bundle;Landroid/view/View;)V", "t", "(Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "Lb2/v$c;", "selectedServer", "w", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lb2/v$c;)V", "Lb2/v;", "j", "Lm6/g;", "s", "()Lb2/v;", "vm", "LB4/f;", "k", "r", "()LB4/f;", "localization", "Lp2/e;", "l", "q", "()Lp2/e;", "bus", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "subscriptions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDnsProtectionFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a */
    /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/v$b;", "configuration", "Lm6/E;", "c", "(Lb2/v$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4025a extends Lambda implements Function1<TvDnsProtectionViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f10421e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ScrollView f10422i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f10423j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TvConstructITS f10424k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TvConstructITS f10425l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ TvDnsProtectionFragment f10426m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$a */
        /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDnsProtectionFragment f10427e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvConstructITS f10428i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TvConstructITS f10429j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDnsProtectionFragment tvDnsProtectionFragment, TvConstructITS tvConstructITS, TvConstructITS tvConstructITS2) {
                super(1);
                this.f10427e = tvDnsProtectionFragment;
                this.f10428i = tvConstructITS;
                this.f10429j = tvConstructITS2;
            }

            /* JADX INFO: renamed from: a */
            public final void m11617a(boolean z9) {
                this.f10427e.m11607s().m9949l(z9);
                TvConstructITS basicProtectionSwitch = this.f10428i;
                Intrinsics.m19858e(basicProtectionSwitch, "$basicProtectionSwitch");
                ViewColorStrategyExtensions.m6517b(basicProtectionSwitch, ViewColorStrategyExtensions.m6519d(z9));
                TvConstructITS dnsUserRulesSwitch = this.f10429j;
                Intrinsics.m19858e(dnsUserRulesSwitch, "$dnsUserRulesSwitch");
                ViewColorStrategyExtensions.m6517b(dnsUserRulesSwitch, ViewColorStrategyExtensions.m6519d(z9));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11617a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$b */
        /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDnsProtectionFragment f10430e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TvDnsProtectionFragment tvDnsProtectionFragment) {
                super(1);
                this.f10430e = tvDnsProtectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11618a(boolean z9) {
                this.f10430e.m11607s().m9948k(z9);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11618a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$a$c */
        /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDnsProtectionFragment f10431e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(TvDnsProtectionFragment tvDnsProtectionFragment) {
                super(1);
                this.f10431e = tvDnsProtectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11619a(boolean z9) {
                this.f10431e.m11607s().m9950m(z9);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11619a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4025a(AnimationView animationView, ScrollView scrollView, View view, TvConstructITS tvConstructITS, TvConstructITS tvConstructITS2, TvDnsProtectionFragment tvDnsProtectionFragment) {
            super(1);
            this.f10421e = animationView;
            this.f10422i = scrollView;
            this.f10423j = view;
            this.f10424k = tvConstructITS;
            this.f10425l = tvConstructITS2;
            this.f10426m = tvDnsProtectionFragment;
        }

        /* JADX INFO: renamed from: d */
        public static final void m11614d(TvDnsProtectionFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            FragmentActivity activity = this$0.getActivity();
            if (activity == null) {
                return;
            }
            Lifecycle lifecycle = this$0.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            int i9 = C5312g.f12477G;
            Bundle bundle = new Bundle();
            bundle.putSerializable("tv_user_filter_mode", UserFilterType.DnsFilter);
            Unit unit = Unit.f18551a;
            TvDialog3.m1732d("DNS user rules", activity, lifecycle, i9, 0, bundle, view, 16, null);
        }

        /* JADX INFO: renamed from: e */
        public static final void m11615e(TvDnsProtectionFragment this$0, View view) {
            Intrinsics.m19859f(this$0, "this$0");
            TvDnsProtectionFragment.m11606y(this$0, null, view, 1, null);
        }

        /* JADX INFO: renamed from: c */
        public final void m11616c(TvDnsProtectionViewModel.Configuration configuration) {
            Intrinsics.m19859f(configuration, "configuration");
            Animation animation = Animation.f12118a;
            AnimationView progress = this.f10421e;
            Intrinsics.m19858e(progress, "$progress");
            ScrollView scrollView = this.f10422i;
            Intrinsics.m19858e(scrollView, "$scrollView");
            Animation.m14339o(animation, progress, scrollView, null, 4, null);
            boolean dnsProtectionEnabled = configuration.getDnsProtectionEnabled();
            ((TvConstructITS) this.f10423j.findViewById(C5310e.f12352n0)).m12305k(dnsProtectionEnabled, new a(this.f10426m, this.f10424k, this.f10425l));
            TvConstructITS tvConstructITS = this.f10424k;
            TvDnsProtectionFragment tvDnsProtectionFragment = this.f10426m;
            Intrinsics.m19856c(tvConstructITS);
            ViewColorStrategyExtensions.m6518c(tvConstructITS, configuration.getBasicDnsProtectionEnabled(), dnsProtectionEnabled, new b(tvDnsProtectionFragment));
            TvConstructITS tvConstructITS2 = this.f10425l;
            TvDnsProtectionFragment tvDnsProtectionFragment2 = this.f10426m;
            Intrinsics.m19856c(tvConstructITS2);
            ViewColorStrategyExtensions.m6518c(tvConstructITS2, configuration.getDnsUserRulesEnabled(), dnsProtectionEnabled, new c(tvDnsProtectionFragment2));
            View viewFindViewById = this.f10423j.findViewById(C5310e.f12367s0);
            final TvDnsProtectionFragment tvDnsProtectionFragment3 = this.f10426m;
            ((ConstructITI) viewFindViewById).setOnClickListener(new View.OnClickListener() { // from class: K1.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvDnsProtectionFragment.C4025a.m11614d(tvDnsProtectionFragment3, view);
                }
            });
            View viewFindViewById2 = this.f10423j.findViewById(C5310e.f12355o0);
            final TvDnsProtectionFragment tvDnsProtectionFragment4 = this.f10426m;
            ConstructITI constructITI = (ConstructITI) viewFindViewById2;
            Intrinsics.m19856c(constructITI);
            tvDnsProtectionFragment4.m11610w(constructITI, configuration.getSelectedServer());
            constructITI.setOnClickListener(new View.OnClickListener() { // from class: K1.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvDnsProtectionFragment.C4025a.m11615e(tvDnsProtectionFragment4, view);
                }
            });
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvDnsProtectionViewModel.Configuration configuration) {
            m11616c(configuration);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$b */
    /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4026b extends FunctionReferenceImpl implements Function1<AddDnsServerData, Unit> {
        public C4026b(Object obj) {
            super(1, obj, TvDnsProtectionFragment.class, "onAddDnsServerData", "onAddDnsServerData(Lcom/adguard/android/ui/fragment/protection/dns/AddDnsServerData;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddDnsServerData addDnsServerData) {
            m11620t(addDnsServerData);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11620t(AddDnsServerData p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvDnsProtectionFragment) this.receiver).m11605u(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$c */
    /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4027c extends FunctionReferenceImpl implements Function1<DnsServerNavigationEvents2, Unit> {
        public C4027c(Object obj) {
            super(1, obj, TvDnsProtectionFragment.class, "onAddDnsServerEvent", "onAddDnsServerEvent(Lcom/adguard/android/ui/fragment/protection/dns/AddDnsServerEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DnsServerNavigationEvents2 dnsServerNavigationEvents2) {
            m11621t(dnsServerNavigationEvents2);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11621t(DnsServerNavigationEvents2 p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvDnsProtectionFragment) this.receiver).m11609v(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$d */
    /* JADX INFO: compiled from: TvDnsProtectionFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4028d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10432a;

        public C4028d(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10432a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10432a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10432a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4029e extends Lambda implements InterfaceC0107a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10433e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4029e(String str) {
            super(0);
            this.f10433e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B4.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final Localization invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Localization.class), this.f10433e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4030f extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10434e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4030f(String str) {
            super(0);
            this.f10434e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10434e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$g */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4031g extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10435e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4031g(String str) {
            super(0);
            this.f10435e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10435e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4032h extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10436e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4032h(Fragment fragment) {
            super(0);
            this.f10436e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10436e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4033i extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10437e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4033i(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10437e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10437e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4034j extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10438e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4034j(Lazy5 lazy5) {
            super(0);
            this.f10438e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10438e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvDnsProtectionFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4035k extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10439e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10440i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4035k(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10439e = interfaceC0107a;
            this.f10440i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10439e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10440i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDnsProtectionFragment() {
        C4031g c4031g = new C4031g(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4033i(new C4032h(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDnsProtectionViewModel.class), new C4034j(lazy5M21606b), new C4035k(null, lazy5M21606b), c4031g);
        DI di = DI.f21784a;
        this.localization = LazyJVM.m21605a(new C4029e(null));
        this.bus = LazyJVM.m21605a(new C4030f(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: q */
    private final Bus m11603q() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: r */
    private final Localization m11604r() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final void m11605u(AddDnsServerData dnsServerData) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("tv-add-dns-server", true);
        bundle.putString("tv-add-dns-server-name", dnsServerData.getName());
        bundle.putString("tv-add-server-address", dnsServerData.getAddress());
        m11611x(bundle, null);
        m11603q().mo23023e(Reflection.m19809b(AddDnsServerData.class));
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m11606y(TvDnsProtectionFragment tvDnsProtectionFragment, Bundle bundle, View view, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            bundle = null;
        }
        tvDnsProtectionFragment.m11611x(bundle, view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12410R, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Bus.a.m23025b(m11603q(), this.subscriptions, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11607s().m9947i();
        this.subscriptions.add(m11603q().mo23021c(Reflection.m19809b(AddDnsServerData.class), true, true, true, new C4026b(this)));
        this.subscriptions.add(m11603q().mo23021c(Reflection.m19809b(DnsServerNavigationEvents2.class), true, true, true, new C4027c(this)));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m11608t(view);
        m11607s().m9947i();
    }

    /* JADX INFO: renamed from: s */
    public final TvDnsProtectionViewModel m11607s() {
        return (TvDnsProtectionViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: t */
    public final void m11608t(View view) {
        ScrollView scrollView = (ScrollView) view.findViewById(C5310e.f12362q1);
        AnimationView animationView = (AnimationView) view.findViewById(C5310e.f12326e1);
        TvConstructITS tvConstructITS = (TvConstructITS) view.findViewById(C5310e.f12257I);
        TvConstructITS tvConstructITS2 = (TvConstructITS) view.findViewById(C5310e.f12358p0);
        RealTimeLiveData<TvDnsProtectionViewModel.Configuration> realTimeLiveDataM9945g = m11607s().m9945g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9945g.observe(viewLifecycleOwner, new C4028d(new C4025a(animationView, scrollView, view, tvConstructITS, tvConstructITS2, this)));
    }

    /* JADX INFO: renamed from: v */
    public final void m11609v(DnsServerNavigationEvents2 dnsServerEvent) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("tv-add-dns-server", true);
        bundle.putString("tv-add-server-address", m11607s().m9944f(dnsServerEvent.getStamp()));
        m11611x(bundle, null);
        m11603q().mo23023e(Reflection.m19809b(DnsServerNavigationEvents2.class));
    }

    /* JADX INFO: renamed from: w */
    public final void m11610w(ConstructITI constructITI, TvDnsProtectionViewModel.c cVar) {
        String string;
        if (cVar instanceof TvDnsProtectionViewModel.c.a) {
            TvDnsProtectionViewModel.c.a aVar = (TvDnsProtectionViewModel.c.a) cVar;
            string = aVar.getServer().getName() + " (" + constructITI.getContext().getString(DnsServerTypeExtensions.m1486a(aVar.getServer().getType())) + ")";
        } else if (cVar instanceof TvDnsProtectionViewModel.c.b) {
            TvDnsProtectionViewModel.c.b bVar = (TvDnsProtectionViewModel.c.b) cVar;
            string = bVar.getDnsProvider().m3487e(m11604r()) + " (" + constructITI.getContext().getString(DnsServerTypeExtensions.m1486a(bVar.getServer().getType())) + ")";
        } else {
            if (!Intrinsics.m19854a(cVar, TvDnsProtectionViewModel.c.C7767c.f8216a)) {
                throw new NoWhenBranchMatchedException();
            }
            string = constructITI.getContext().getString(C5315j.f12665a3);
            Intrinsics.m19858e(string, "getString(...)");
        }
        constructITI.setMiddleSummary(FragmentExtensions.m12051f(this, C5315j.f12659Z2, new Object[]{string}, null, 4, null));
    }

    /* JADX INFO: renamed from: x */
    public final void m11611x(Bundle bundle, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("dns_servers_list", activity, lifecycle, C5312g.f12491n, 0, bundle, sourceView, 16, null);
    }
}
