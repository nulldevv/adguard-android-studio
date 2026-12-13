package com.adguard.android.p269ui.fragment.p271tv.protection;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.NavController;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvNavigationTabView;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p047F1.AddDnsServerData;
import p056G1.TvFocusableNavigationFragment;
import p175T3.NavigationExtensions;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p432s2.Subscription2;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvProtectionFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00122\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010'\u001a\u0012\u0012\u0004\u0012\u00020#0\"j\b\u0012\u0004\u0012\u00020#`$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/TvProtectionFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "m", "()Landroid/view/View;", "LF1/a;", "dnsServerData", "p", "(LF1/a;)V", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "j", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;", "tabNavigation", "Lp2/e;", "k", "Lm6/g;", "o", "()Lp2/e;", "bus", "Ljava/util/ArrayList;", "Ls2/a;", "Lkotlin/collections/ArrayList;", "l", "Ljava/util/ArrayList;", "subscriptions", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvProtectionFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TvNavigationTabView tabNavigation;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$b */
    /* JADX INFO: compiled from: TvProtectionFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4037b extends FunctionReferenceImpl implements Function1<AddDnsServerData, Unit> {
        public C4037b(Object obj) {
            super(1, obj, TvProtectionFragment.class, "onAddDnsServerData", "onAddDnsServerData(Lcom/adguard/android/ui/fragment/protection/dns/AddDnsServerData;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddDnsServerData addDnsServerData) {
            m11625t(addDnsServerData);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11625t(AddDnsServerData p9) {
            Intrinsics.m19859f(p9, "p0");
            ((TvProtectionFragment) this.receiver).m11624p(p9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvProtectionFragment$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4038c extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10445e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4038c(String str) {
            super(0);
            this.f10445e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10445e);
        }
    }

    public TvProtectionFragment() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C4038c(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: o */
    private final Bus m11623o() {
        return (Bus) this.bus.getValue();
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View mo1672m() {
        return this.tabNavigation;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12426d0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Bus.a.m23025b(m11623o(), this.subscriptions, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TvNavigationTabView tvNavigationTabView;
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C5310e.f12329f1);
        if (viewFindViewById == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        NavController navControllerM6318a = NavigationExtensions.m6318a(viewFindViewById);
        if (navControllerM6318a == null) {
            FragmentExtensions.m12048c(this, false, null, 3, null);
            return;
        }
        this.subscriptions.add(m11623o().mo23021c(Reflection.m19809b(AddDnsServerData.class), true, true, true, new C4037b(this)));
        this.tabNavigation = (TvNavigationTabView) view.findViewById(C5310e.f12241C1);
        navControllerM6318a.setGraph(C5312g.f12473C);
        TvNavigationTabView tvNavigationTabView2 = this.tabNavigation;
        if (tvNavigationTabView2 != null) {
            tvNavigationTabView2.m12457x(navControllerM6318a);
        }
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("tv-add-dns-server") || (tvNavigationTabView = this.tabNavigation) == null) {
            return;
        }
        tvNavigationTabView.m12450A(C5310e.f12277O1);
    }

    /* JADX INFO: renamed from: p */
    public final void m11624p(AddDnsServerData dnsServerData) {
        TvNavigationTabView tvNavigationTabView = this.tabNavigation;
        if (tvNavigationTabView != null) {
            tvNavigationTabView.m12450A(C5310e.f12277O1);
        }
    }
}
