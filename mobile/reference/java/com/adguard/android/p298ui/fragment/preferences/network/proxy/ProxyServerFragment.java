package com.adguard.android.p298ui.fragment.preferences.network.proxy;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.network.proxy.ProxyServerFragment;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.OptionalHolder;
import p032D1.Links;
import p081I0.OutboundProxy;
import p139N8.Strings2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p442p5.EndImage;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p554I2.ProxyServerViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1387y;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.SearchTransformHandlers;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ProxyServerFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003ABCB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006D"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/V$a;", "configurationHolder", "LN4/Q;", "O", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Le7/E;", "P", "(LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "v", "()Z", "Lcom/adguard/corelibs/network/OutboundProxyMode;", "", "Q", "(Lcom/adguard/corelibs/network/OutboundProxyMode;)Ljava/lang/String;", "LD1/h;", "m", "Le7/g;", "L", "()LD1/h;", "links", "LI2/V;", "n", "M", "()LI2/V;", "vm", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "Landroid/widget/ImageView;", "p", "Landroid/widget/ImageView;", "infoButton", "q", "LN4/Q;", "recyclerAssistant", "LA2/b;", "r", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyServerFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ImageView infoButton;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$a */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$a;", "LN4/A;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5679a extends C1333A<C5679a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$a$a */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerFragment f20453e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProxyServerFragment proxyServerFragment) {
                super(3);
                this.f20453e = proxyServerFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20480c(ProxyServerFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28069u0, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m20481b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitle(C7996l.f29711br);
                final ProxyServerFragment proxyServerFragment = this.f20453e;
                view.setOnClickListener(new View.OnClickListener() { // from class: a2.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ProxyServerFragment.C5679a.a.m20480c(proxyServerFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20481b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$a$b */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5679a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f20454e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5679a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$a$c */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5679a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f20455e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5679a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5679a() {
            super(C7991g.f28280X3, new a(ProxyServerFragment.this), null, b.f20454e, c.f20455e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;", "LN4/y;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "LI0/c;", "proxy", "", "selected", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LI0/c;ZLX4/a;)V", "g", "LI0/c;", "j", "()LI0/c;", "h", "Z", "k", "()Z", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5680b extends C1387y<C5680b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final OutboundProxy proxy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean selected;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ProxyServerFragment f20459j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OutboundProxy f20460e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ProxyServerFragment f20461i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f20462j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f20463k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProxyServerFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11318a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProxyServerFragment f20464e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ OutboundProxy f20465i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11318a(ProxyServerFragment proxyServerFragment, OutboundProxy outboundProxy) {
                    super(1);
                    this.f20464e = proxyServerFragment;
                    this.f20465i = outboundProxy;
                }

                /* JADX INFO: renamed from: a */
                public final void m20490a(boolean z9) {
                    this.f20464e.m20477M().m5272i(this.f20465i);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20490a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OutboundProxy outboundProxy, ProxyServerFragment proxyServerFragment, ColorStrategy colorStrategy, boolean z9) {
                super(3);
                this.f20460e = outboundProxy;
                this.f20461i = proxyServerFragment;
                this.f20462j = colorStrategy;
                this.f20463k = z9;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20488c(OutboundProxy proxy, ProxyServerFragment this$0, View view) {
                Intrinsics3.m34267g(proxy, "$proxy");
                Intrinsics3.m34267g(this$0, "this$0");
                Integer id = proxy.getId();
                if (id != null) {
                    int iIntValue = id.intValue();
                    int i10 = C7990f.f28069u0;
                    Bundle bundle = new Bundle();
                    bundle.putInt("current_proxy_id", iIntValue);
                    Unit unit = Unit.f31232a;
                    this$0.m14045o(i10, bundle);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m20489b(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.m24379u(this.f20460e.getName(), this.f20461i.m20478Q(this.f20460e.getSettings().getProxyMode()) + " " + this.f20460e.getSettings().getProxyHost() + ":" + this.f20460e.getSettings().getProxyPort());
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                ViewColorStrategyExtensions.m13524e(view, this.f20462j);
                view.m24380v(this.f20463k, new C11318a(this.f20461i, this.f20460e));
                final OutboundProxy outboundProxy = this.f20460e;
                final ProxyServerFragment proxyServerFragment = this.f20461i;
                view.setOnClickListener(new View.OnClickListener() { // from class: a2.k
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ProxyServerFragment.C5680b.a.m20488c(outboundProxy, proxyServerFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m20489b(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$b */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5680b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OutboundProxy f20466e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OutboundProxy outboundProxy) {
                super(1);
                this.f20466e = outboundProxy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5680b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20466e.getId(), it.getProxy().getId()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b$c */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5680b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f20467e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20468i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f20467e = z9;
                this.f20468i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5680b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20467e == it.getSelected() && this.f20468i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5680b(ProxyServerFragment proxyServerFragment, OutboundProxy proxy, boolean z9, ColorStrategy colorStrategy) {
            super(new a(proxy, proxyServerFragment, colorStrategy, z9), null, new b(proxy), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(proxy, "proxy");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20459j = proxyServerFragment;
            this.proxy = proxy;
            this.selected = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final OutboundProxy getProxy() {
            return this.proxy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$c */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5681c extends AbstractC1350S<C5681c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$c$a */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20470e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m20493a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20493a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$c$b */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5681c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f20471e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5681c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$c$c */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5681c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f20472e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5681c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5681c() {
            super(C7991g.f28390n4, a.f20470e, null, b.f20471e, c.f20472e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$d */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5682d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20473a;

        static {
            int[] iArr = new int[OutboundProxyMode.values().length];
            try {
                iArr[OutboundProxyMode.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OutboundProxyMode.HTTP_CONNECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OutboundProxyMode.HTTPS_CONNECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OutboundProxyMode.HTTPS_H2_CONNECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OutboundProxyMode.SOCKS4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OutboundProxyMode.SOCKS5.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f20473a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$e */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/V$a;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5683e extends Lambda implements Function1<OptionalHolder<ProxyServerViewModel.a>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f20474e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProxyServerFragment f20475i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f20476j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnimationView f20477k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f20478l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$e$a */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f20479e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f20479e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f20479e.m24171e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5683e(ImageView imageView, ProxyServerFragment proxyServerFragment, RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f20474e = imageView;
            this.f20475i = proxyServerFragment;
            this.f20476j = recyclerView;
            this.f20477k = animationView;
            this.f20478l = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m20496a(OptionalHolder<ProxyServerViewModel.a> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            ProxyServerViewModel.a aVarM1363a = configurationHolder.m1363a();
            if (aVarM1363a == null) {
                return;
            }
            ImageView icon = this.f20474e;
            Intrinsics3.m34266f(icon, "$icon");
            ViewColorStrategyExtensions.m13526g(icon, aVarM1363a.getColorStrategy());
            this.f20475i.m20476P(configurationHolder);
            RecyclerAssistant recyclerAssistant = this.f20475i.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            ProxyServerFragment proxyServerFragment = this.f20475i;
            RecyclerView recyclerView = this.f20476j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            proxyServerFragment.recyclerAssistant = proxyServerFragment.m20475O(recyclerView, configurationHolder);
            Animation animation = Animation.f32811a;
            AnimationView progress = this.f20477k;
            Intrinsics3.m34266f(progress, "$progress");
            animation.m29573n(progress, new View[]{this.f20476j, this.f20478l}, new a(this.f20477k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<ProxyServerViewModel.a> optionalHolder) {
            m20496a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$f */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5684f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20480a;

        public C5684f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20480a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20480a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20480a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5685g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<ProxyServerViewModel.a> f20482i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ProxyServerViewModel.a> f20483e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ProxyServerFragment f20484i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<ProxyServerViewModel.a> optionalHolder, ProxyServerFragment proxyServerFragment) {
                super(1);
                this.f20483e = optionalHolder;
                this.f20484i = proxyServerFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                ProxyServerViewModel.a aVarM1363a = this.f20483e.m1363a();
                if (aVarM1363a == null) {
                    return;
                }
                entities.add(this.f20484i.new C5679a());
                List<OutboundProxy> listM5276c = aVarM1363a.m5276c();
                ProxyServerFragment proxyServerFragment = this.f20484i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5276c, 10));
                for (OutboundProxy outboundProxy : listM5276c) {
                    OutboundProxy selectedProxy = aVarM1363a.getSelectedProxy();
                    arrayList.add(new C5680b(proxyServerFragment, outboundProxy, Intrinsics3.m34262b(selectedProxy != null ? selectedProxy.getId() : null, outboundProxy.getId()), aVarM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerFragment f20485e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<ProxyServerViewModel.a> f20486i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a */
            /* JADX INFO: compiled from: ProxyServerFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref2 f20487e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ProxyServerFragment f20488i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ OptionalHolder<ProxyServerViewModel.a> f20489j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ProxyServerFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11319a extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref2 f20490e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ProxyServerFragment f20491i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11319a(Ref2 ref2, ProxyServerFragment proxyServerFragment) {
                        super(1);
                        this.f20490e = ref2;
                        this.f20491i = proxyServerFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20500a(AbstractC1350S<?> action) {
                        OutboundProxy proxy;
                        Intrinsics3.m34267g(action, "$this$action");
                        C5680b c5680b = action instanceof C5680b ? (C5680b) action : null;
                        if (c5680b == null || (proxy = c5680b.getProxy()) == null) {
                            return;
                        }
                        this.f20490e.f36705e = this.f20491i.m20477M().m5269f(proxy);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m20500a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ProxyServerFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11320b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ProxyServerFragment f20492e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref2 f20493i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ OptionalHolder<ProxyServerViewModel.a> f20494j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11320b(ProxyServerFragment proxyServerFragment, Ref2 ref2, OptionalHolder<ProxyServerViewModel.a> optionalHolder) {
                        super(1);
                        this.f20492e = proxyServerFragment;
                        this.f20493i = ref2;
                        this.f20494j = optionalHolder;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20501a(AbstractC1350S<?> undo) {
                        OutboundProxy proxy;
                        OutboundProxy selectedProxy;
                        Intrinsics3.m34267g(undo, "$this$undo");
                        Integer id = null;
                        C5680b c5680b = undo instanceof C5680b ? (C5680b) undo : null;
                        if (c5680b == null || (proxy = c5680b.getProxy()) == null) {
                            return;
                        }
                        this.f20492e.m20477M().m5270g(proxy, this.f20493i.f36705e);
                        OptionalHolder<ProxyServerViewModel.a> optionalHolder = this.f20494j;
                        ProxyServerFragment proxyServerFragment = this.f20492e;
                        ProxyServerViewModel.a aVarM1363a = optionalHolder.m1363a();
                        if (aVarM1363a != null && (selectedProxy = aVarM1363a.getSelectedProxy()) != null) {
                            id = selectedProxy.getId();
                        }
                        if (Intrinsics3.m34262b(id, proxy.getId())) {
                            proxyServerFragment.m20477M().m5271h(proxy);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m20501a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$b$a$c */
                /* JADX INFO: compiled from: ProxyServerFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final c f20495e = new c();

                    public c() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof C5680b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref2 ref2, ProxyServerFragment proxyServerFragment, OptionalHolder<ProxyServerViewModel.a> optionalHolder) {
                    super(1);
                    this.f20487e = ref2;
                    this.f20488i = proxyServerFragment;
                    this.f20489j = optionalHolder;
                }

                /* JADX INFO: renamed from: a */
                public final void m20499a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    remove.m8743a(new C11319a(this.f20487e, this.f20488i));
                    remove.m8752j(new C11320b(this.f20488i, this.f20487e, this.f20489j));
                    remove.m8751i(c.f20495e);
                    remove.getSnackMessageText().m29804h(C7996l.f29968hr);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m20499a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ProxyServerFragment proxyServerFragment, OptionalHolder<ProxyServerViewModel.a> optionalHolder) {
                super(1);
                this.f20485e = proxyServerFragment;
                this.f20486i = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m20498a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                Ref2 ref2 = new Ref2();
                ref2.f36705e = -1;
                onSwipe.m8758c(SwipeHandlers2.Left, new a(ref2, this.f20485e, this.f20486i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m20498a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c */
        /* JADX INFO: compiled from: ProxyServerFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProxyServerFragment f20496e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$a */
            /* JADX INFO: compiled from: ProxyServerFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/V;", "Le7/E;", "a", "(LN4/V;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SearchTransformHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f20497e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20504a(SearchTransformHandlers entitiesToFilter) {
                    Intrinsics3.m34267g(entitiesToFilter, "$this$entitiesToFilter");
                    CollectionsJVM.m28616e(Reflection.m34216b(C5680b.class));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SearchTransformHandlers searchTransformHandlers) {
                    m20504a(searchTransformHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$b */
            /* JADX INFO: compiled from: ProxyServerFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final b f20498e = new b();

                public b() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    OutboundProxy proxy;
                    String name;
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    C5680b c5680b = filterWithNormalizedQuery instanceof C5680b ? (C5680b) filterWithNormalizedQuery : null;
                    boolean z9 = false;
                    if (c5680b != null && (proxy = c5680b.getProxy()) != null && (name = proxy.getName()) != null && Strings2.m9018P(name, query, false, 2, null)) {
                        z9 = true;
                    }
                    return Boolean.valueOf(z9);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProxyServerFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11321c extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11321c f20499e = new C11321c();

                public C11321c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20506a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m20506a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ProxyServerFragment proxyServerFragment) {
                super(1);
                this.f20496e = proxyServerFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20503a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                search.m8665a(a.f20497e);
                SearchQueryNormalization.m37725a(search, b.f20498e);
                search.m8672h(this.f20496e.new C5681c(), C11321c.f20499e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m20503a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5685g(OptionalHolder<ProxyServerViewModel.a> optionalHolder) {
            super(1);
            this.f20482i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m20497a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f20482i, ProxyServerFragment.this));
            linearRecycler.m8723v(new b(ProxyServerFragment.this, this.f20482i));
            ConstructLEIT constructLEIT = ProxyServerFragment.this.searchView;
            if (constructLEIT != null) {
                linearRecycler.m8727z(constructLEIT, new c(ProxyServerFragment.this));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20497a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$h */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5686h extends Lambda implements InterfaceC10177a<Unit> {
        public C5686h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TransitiveWarningHandler transitiveWarningHandler = ProxyServerFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$i */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5687i extends Lambda implements InterfaceC10177a<Unit> {
        public C5687i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerFragment.this.m20477M().m5273j(true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$j */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5688j extends Lambda implements InterfaceC10177a<Unit> {
        public C5688j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(ProxyServerFragment.this, C7990f.f27975l5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$k */
    /* JADX INFO: compiled from: ProxyServerFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5689k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<ProxyServerViewModel.a> f20503e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5689k(OptionalHolder<ProxyServerViewModel.a> optionalHolder) {
            super(0);
            this.f20503e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            ProxyServerViewModel.a aVarM1363a = this.f20503e.m1363a();
            boolean z9 = false;
            if (aVarM1363a != null && aVarM1363a.getOutboundProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(!z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5690l extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20504e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5690l(String str) {
            super(0);
            this.f20504e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f20504e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$m */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5691m extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20505e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5691m(String str) {
            super(0);
            this.f20505e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20505e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5692n extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20506e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5692n(Fragment fragment) {
            super(0);
            this.f20506e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20506e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5693o extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20507e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5693o(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20507e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20507e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5694p extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20508e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5694p(Lazy5 lazy5) {
            super(0);
            this.f20508e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20508e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5695q extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20509e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20510i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5695q(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20509e = interfaceC10177a;
            this.f20510i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20509e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20510i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ProxyServerFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5690l(null));
        C5691m c5691m = new C5691m(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5693o(new C5692n(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ProxyServerViewModel.class), new C5694p(lazy5M27661a), new C5695q(null, lazy5M27661a), c5691m);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: L */
    private final Links m20473L() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: N */
    public static final void m20474N(ImageView this_apply, ProxyServerFragment this$0, View view) {
        Intrinsics3.m34267g(this_apply, "$this_apply");
        Intrinsics3.m34267g(this$0, "this$0");
        Context context = this_apply.getContext();
        if (context != null) {
            Navigation2.m29027F(Navigation2.f32346a, context, this$0.m20473L().mo1668y(), this_apply, false, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final RecyclerAssistant m20475O(RecyclerView recyclerView, OptionalHolder<ProxyServerViewModel.a> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5685g(configurationHolder), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final void m20476P(OptionalHolder<ProxyServerViewModel.a> configurationHolder) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        C5686h c5686h = new C5686h();
        if (this.transitiveWarningHandler != null) {
            c5686h.invoke();
            return;
        }
        int i10 = C7996l.f30053jr;
        List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), context.getText(C7996l.f30011ir), (InterfaceC10177a) new C5687i(), (InterfaceC10177a) new C5688j(), (InterfaceC10177a) new C5689k(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null));
        ConstructLEIT constructLEIT = this.searchView;
        this.transitiveWarningHandler = constructLEIT != null ? new TransitiveWarningHandler(constructLEIT, listM28616e) : null;
        c5686h.invoke();
    }

    /* JADX INFO: renamed from: M */
    public final ProxyServerViewModel m20477M() {
        return (ProxyServerViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: Q */
    public final String m20478Q(OutboundProxyMode outboundProxyMode) {
        switch (C5682d.f20473a[outboundProxyMode.ordinal()]) {
            case 1:
                return outboundProxyMode.name();
            case 2:
                return FragmentExtensions.m23996e(this, C7996l.f30139lr, new Object[0], null, 4, null);
            case 3:
                return FragmentExtensions.m23996e(this, C7996l.f30182mr, new Object[0], null, 4, null);
            case 4:
                return FragmentExtensions.m23996e(this, C7996l.f30182mr, new Object[0], null, 4, null);
            case 5:
                return FragmentExtensions.m23996e(this, C7996l.f30225nr, new Object[0], null, 4, null);
            case 6:
                return FragmentExtensions.m23996e(this, C7996l.f30268or, new Object[0], null, 4, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28200K1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        this.searchView = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        this.infoButton = (ImageView) view.findViewById(C7990f.f27877c6);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        final ImageView imageView2 = this.infoButton;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: a2.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ProxyServerFragment.m20474N(imageView2, this, view2);
                }
            });
        }
        RealTimeLiveData<OptionalHolder<ProxyServerViewModel.a>> realTimeLiveDataM5267c = m20477M().m5267c();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5267c.observe(viewLifecycleOwner, new C5684f(new C5683e(imageView, this, recyclerView, animationView, collapsingView)));
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT2, constructLEIT, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28099w8), Integer.valueOf(C7990f.f27990m9)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        m20477M().m5268d();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null || !Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return super.mo14048v();
        }
        return true;
    }
}
