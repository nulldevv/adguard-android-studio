package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.android.p298ui.fragment.preferences.AdGuardVPNIntegrationFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.List;
import java.util.Locale;
import p026C5.OptionalHolder;
import p032D1.Configurations;
import p032D1.Links;
import p255Z4.NavigationTelemetryTrackingFragment;
import p278b2.AdGuardVPNIntegrationSupport;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.AdGuardVPNIntegrationViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003<=>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0019\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\"\u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "LZ4/m;", "<init>", "()V", "LC5/b;", "LI2/e$b;", "configurationHolder", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "LN4/Q;", "N", "(LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "J", "()Lz/e;", "onResume", "M", "Q", "sourceView", "O", "(Landroid/view/View;)V", "P", "LI2/e;", "k", "Le7/g;", "L", "()LI2/e;", "vm", "LD1/a;", "l", "I", "()LD1/a;", "configurations", "LD1/h;", "m", "K", "()LD1/h;", "links", "n", "LN4/Q;", "assistant", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "p", "Landroidx/recyclerview/widget/RecyclerView;", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardVPNIntegrationFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 configurations;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerView recycler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "LI2/e$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;LI2/e$b;)V", "g", "LI2/e$b;", "getConfiguration", "()LI2/e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5046b extends C1384v<C5046b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AdGuardVPNIntegrationViewModel.b configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AdGuardVPNIntegrationFragment f17670h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AdGuardVPNIntegrationViewModel.b f17671e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AdGuardVPNIntegrationViewModel.b bVar) {
                super(3);
                this.f17671e = bVar;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18698c(ConstructITI view, View view2) {
                Intrinsics3.m34267g(view, "$view");
                view.setEnabled(true);
                AdGuardVPNIntegrationSupport adGuardVPNIntegrationSupport = AdGuardVPNIntegrationSupport.f13745a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                adGuardVPNIntegrationSupport.m15245a(context);
            }

            /* JADX INFO: renamed from: b */
            public final void m18699b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27382O, false, 2, null);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setMiddleTitle(C7996l.f29743ch);
                AdGuardVPNIntegrationViewModel.b bVar2 = this.f17671e;
                if ((bVar2 instanceof AdGuardVPNIntegrationViewModel.b.g) || (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.a) || (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.h) || (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.i)) {
                    view.setEnabled(false);
                } else {
                    view.setOnClickListener(new View.OnClickListener() { // from class: W1.o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            AdGuardVPNIntegrationFragment.C5046b.a.m18698c(view, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18699b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$b$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5046b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17672e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5046b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5046b(AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment, AdGuardVPNIntegrationViewModel.b configuration) {
            super(new a(configuration), null, b.f17672e, null, false, 26, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f17670h = adGuardVPNIntegrationFragment;
            this.configuration = configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "", "enableIcon", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;Z)V", "g", "Z", "getEnableIcon", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5047c extends AbstractC1350S<C5047c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean enableIcon;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f17675e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AdGuardVPNIntegrationFragment f17676i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                super(3);
                this.f17675e = z9;
                this.f17676i = adGuardVPNIntegrationFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18702c(AdGuardVPNIntegrationFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m18703b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    imageView.setImageResource(this.f17675e ? C7989e.f27367L : C7989e.f27362K);
                }
                ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27993n1);
                if (imageView2 != null) {
                    final AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.f17676i;
                    imageView2.setOnClickListener(new View.OnClickListener() { // from class: W1.p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            AdGuardVPNIntegrationFragment.C5047c.a.m18702c(adGuardVPNIntegrationFragment, view2);
                        }
                    });
                }
                TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(C7996l.f29572Yg);
                }
                TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
                if (textView2 != null) {
                    textView2.setText(C7996l.f29530Xg);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18703b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$c$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5047c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17677e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5047c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5047c(boolean z9) {
            super(C7991g.f28458x2, new a(z9, AdGuardVPNIntegrationFragment.this), null, b.f17677e, null, false, 52, null);
            this.enableIcon = z9;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$d */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/e$c;", "effect", "Le7/E;", "a", "(LI2/e$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5048d extends Lambda implements Function1<AdGuardVPNIntegrationViewModel.c, Unit> {
        public C5048d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18705a(AdGuardVPNIntegrationViewModel.c effect) {
            Intrinsics3.m34267g(effect, "effect");
            Context context = AdGuardVPNIntegrationFragment.this.getContext();
            if (context == null) {
                return;
            }
            if (effect instanceof AdGuardVPNIntegrationViewModel.c.RedirectToMarket) {
                AdGuardVPNIntegrationViewModel.c.RedirectToMarket redirectToMarket = (AdGuardVPNIntegrationViewModel.c.RedirectToMarket) effect;
                Navigation2.f32346a.m29034C(context, redirectToMarket.getPackageName(), redirectToMarket.getFallback());
            } else if (effect instanceof AdGuardVPNIntegrationViewModel.c.RedirectToWebSite) {
                Navigation2.m29027F(Navigation2.f32346a, context, ((AdGuardVPNIntegrationViewModel.c.RedirectToWebSite) effect).getUrl(), null, false, 12, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AdGuardVPNIntegrationViewModel.c cVar) {
            m18705a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$e */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/e$b;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5049e extends Lambda implements Function1<OptionalHolder<AdGuardVPNIntegrationViewModel.b>, Unit> {
        public C5049e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18706a(OptionalHolder<AdGuardVPNIntegrationViewModel.b> holder) {
            Intrinsics3.m34267g(holder, "holder");
            AdGuardVPNIntegrationFragment.this.m18683Q();
            RecyclerAssistant recyclerAssistant = AdGuardVPNIntegrationFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            RecyclerView recyclerView = AdGuardVPNIntegrationFragment.this.recycler;
            if (recyclerView != null) {
                AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = AdGuardVPNIntegrationFragment.this;
                adGuardVPNIntegrationFragment.assistant = adGuardVPNIntegrationFragment.m18674N(holder, recyclerView);
            }
            AdGuardVPNIntegrationViewModel.b bVarM1363a = holder.m1363a();
            if (Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.h.f4627a)) {
                AdGuardVPNIntegrationFragment.this.m18681O(null);
            } else if (bVarM1363a instanceof AdGuardVPNIntegrationViewModel.b.i) {
                AdGuardVPNIntegrationFragment.this.m18682P(null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AdGuardVPNIntegrationViewModel.b> optionalHolder) {
            m18706a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$f */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5050f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17680a;

        public C5050f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17680a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17680a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17680a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5051g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AdGuardVPNIntegrationViewModel.b> f17681e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AdGuardVPNIntegrationFragment f17682i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AdGuardVPNIntegrationViewModel.b> f17683e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AdGuardVPNIntegrationFragment f17684i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AdGuardVPNIntegrationViewModel.b> optionalHolder, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                super(1);
                this.f17683e = optionalHolder;
                this.f17684i = adGuardVPNIntegrationFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AdGuardVPNIntegrationViewModel.b bVarM1363a = this.f17683e.m1363a();
                if (bVarM1363a == null) {
                    return;
                }
                AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment = this.f17684i;
                boolean z9 = true;
                if ((((bVarM1363a instanceof AdGuardVPNIntegrationViewModel.b.a) || Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.C10924b.f4621a) || Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.c.f4622a)) ? true : Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.g.f4626a)) || Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.h.f4627a) || (bVarM1363a instanceof AdGuardVPNIntegrationViewModel.b.i)) {
                    z9 = false;
                } else if (!Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.e.f4624a) && !Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.f.f4625a) && !Intrinsics3.m34262b(bVarM1363a, AdGuardVPNIntegrationViewModel.b.d.f4623a)) {
                    throw new NoWhenBranchMatchedException();
                }
                entities.add(adGuardVPNIntegrationFragment.new C5047c(z9));
                entities.add(new C5045a(this.f17684i, bVarM1363a));
                entities.add(new C5046b(this.f17684i, bVarM1363a));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f17685e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$g$b$a */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f17686e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m18709a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.valueOf(hideIf instanceof C5047c);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m18709a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18708a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f17686e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m18708a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5051g(OptionalHolder<AdGuardVPNIntegrationViewModel.b> optionalHolder, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
            super(1);
            this.f17681e = optionalHolder;
            this.f17682i = adGuardVPNIntegrationFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18707a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f17681e, this.f17682i));
            linearRecycler.m8718q(b.f17685e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m18707a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$h */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5052h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f17687e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AdGuardVPNIntegrationFragment f17688i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5052h(FragmentActivity fragmentActivity, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
            super(0);
            this.f17687e = fragmentActivity;
            this.f17688i = adGuardVPNIntegrationFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            FragmentActivity it = this.f17687e;
            Intrinsics3.m34266f(it, "$it");
            Links linksM18673K = this.f17688i.m18673K();
            String lowerCase = this.f17688i.m18672I().getFlavorBuildChannel().name().toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            Navigation2.m29027F(navigation2, it, linksM18673K.mo1634X("adguard_vpn_integration_screen", lowerCase), null, false, 12, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$i */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5053i extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C5053i(Object obj) {
            super(0, obj, AdGuardVPNIntegrationViewModel.class, "onUpdateAdGuardVpnConfirmed", "onUpdateAdGuardVpnConfirmed()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((AdGuardVPNIntegrationViewModel) this.receiver).m5636m();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5054j extends Lambda implements InterfaceC10177a<Configurations> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17689e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5054j(String str) {
            super(0);
            this.f17689e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Configurations invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Configurations.class), this.f17689e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5055k extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17690e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5055k(String str) {
            super(0);
            this.f17690e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f17690e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$l */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5056l extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17691e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5056l(String str) {
            super(0);
            this.f17691e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17691e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5057m extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17692e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5057m(Fragment fragment) {
            super(0);
            this.f17692e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17692e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5058n extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17693e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5058n(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17693e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17693e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5059o extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17694e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5059o(Lazy5 lazy5) {
            super(0);
            this.f17694e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17694e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5060p extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17695e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17696i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5060p(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17695e = interfaceC10177a;
            this.f17696i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17695e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17696i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$q */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5061q extends Lambda implements InterfaceC10177a<Unit> {
        public C5061q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = AdGuardVPNIntegrationFragment.this.preloader;
            if (animationView != null) {
                animationView.m24171e();
            }
        }
    }

    public AdGuardVPNIntegrationFragment() {
        C5056l c5056l = new C5056l(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5058n(new C5057m(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AdGuardVPNIntegrationViewModel.class), new C5059o(lazy5M27661a), new C5060p(null, lazy5M27661a), c5056l);
        DI di = DI.f41138a;
        this.configurations = LazyJVM.m27662b(new C5054j(null));
        this.links = LazyJVM.m27662b(new C5055k(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final Configurations m18672I() {
        return (Configurations) this.configurations.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final Links m18673K() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final RecyclerAssistant m18674N(OptionalHolder<AdGuardVPNIntegrationViewModel.b> configurationHolder, RecyclerView recycler) {
        return LinearRecyclerPackager2.m8586d(recycler, null, new C5051g(configurationHolder, this), 2, null);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.VpnScreen;
    }

    /* JADX INFO: renamed from: L */
    public final AdGuardVPNIntegrationViewModel m18679L() {
        return (AdGuardVPNIntegrationViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m18680M() {
        RealTimeLiveData<AdGuardVPNIntegrationViewModel.c> realTimeLiveDataM5634k = m18679L().m5634k();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5634k.observe(viewLifecycleOwner, new C5050f(new C5048d()));
        RealTimeLiveData<OptionalHolder<AdGuardVPNIntegrationViewModel.b>> realTimeLiveDataM5633j = m18679L().m5633j();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5633j.observe(viewLifecycleOwner2, new C5050f(new C5049e()));
    }

    /* JADX INFO: renamed from: O */
    public final void m18681O(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AdGuardVPNIntegrationSupport.m15244e(AdGuardVPNIntegrationSupport.f13745a, activity, AdGuardVPNIntegrationSupport.a.C11032a.f13750e, sourceView, new C5052h(activity, this), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m18682P(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AdGuardVPNIntegrationSupport.m15244e(AdGuardVPNIntegrationSupport.f13745a, activity, AdGuardVPNIntegrationSupport.a.b.f13751e, sourceView, new C5053i(m18679L()), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m18683Q() {
        Animation.f32811a.m29574o(new View[]{this.preloader}, true, new View[]{this.recycler}, true, new C5061q());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28309c0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m18679L().m5637n();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recycler = (RecyclerView) view.findViewById(C7990f.f27788U7);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28076u7);
        m18680M();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18679L(), null, 1, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;", "LN4/x;", "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "LI2/e$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;LI2/e$b;)V", "g", "LI2/e$b;", "getConfiguration", "()LI2/e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5045a extends C1386x<C5045a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final AdGuardVPNIntegrationViewModel.b configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AdGuardVPNIntegrationFragment f17654h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AdGuardVPNIntegrationFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5045a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f17668e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5045a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5045a(AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment, AdGuardVPNIntegrationViewModel.b configuration) {
            super(new a(configuration, adGuardVPNIntegrationFragment), null, b.f17668e, null, false, 26, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f17654h = adGuardVPNIntegrationFragment;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AdGuardVPNIntegrationViewModel.b f17655e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AdGuardVPNIntegrationFragment f17656i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11165a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITS f17657e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AdGuardVPNIntegrationFragment f17658i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11166a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AdGuardVPNIntegrationFragment f17659e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11166a(AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                        super(0);
                        this.f17659e = adGuardVPNIntegrationFragment;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f17659e.m18679L().m7881b(EventRefererPage.DoubleUpProtectionVpnDialog, this.f17659e.mo9433c());
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$a$b */
                /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AdGuardVPNIntegrationFragment f17660e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                        super(0);
                        this.f17660e = adGuardVPNIntegrationFragment;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f17660e.m18679L().m5635l(this.f17660e.mo9433c());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11165a(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                    super(1);
                    this.f17657e = constructITS;
                    this.f17658i = adGuardVPNIntegrationFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18692a(boolean z9) {
                    this.f17657e.setCheckedQuietly(false);
                    FragmentActivity activity = this.f17658i.getActivity();
                    if (activity != null) {
                        AdGuardVPNIntegrationSupport.f13745a.m15247c(activity, this.f17657e, new C11166a(this.f17658i), new b(this.f17658i));
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18692a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$b */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AdGuardVPNIntegrationFragment f17661e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f17662i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11167a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AdGuardVPNIntegrationFragment f17663e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11167a(AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                        super(0);
                        this.f17663e = adGuardVPNIntegrationFragment;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f17663e.m18679L().m5638o(false);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment, ConstructITS constructITS) {
                    super(1);
                    this.f17661e = adGuardVPNIntegrationFragment;
                    this.f17662i = constructITS;
                }

                /* JADX INFO: renamed from: a */
                public final void m18693a(boolean z9) {
                    FragmentActivity activity;
                    if (z9) {
                        this.f17661e.m18679L().m5638o(z9);
                    } else {
                        if (z9 || (activity = this.f17661e.getActivity()) == null) {
                            return;
                        }
                        AdGuardVPNIntegrationSupport.f13745a.m15246b(activity, this.f17662i, new C11167a(this.f17661e));
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18693a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$c */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITS f17664e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AdGuardVPNIntegrationFragment f17665i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                    super(1);
                    this.f17664e = constructITS;
                    this.f17665i = adGuardVPNIntegrationFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18694a(boolean z9) {
                    this.f17664e.setCheckedQuietly(false);
                    this.f17665i.m18681O(this.f17664e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18694a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AdGuardVPNIntegrationFragment$a$a$d */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITS f17666e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AdGuardVPNIntegrationFragment f17667i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                    super(1);
                    this.f17666e = constructITS;
                    this.f17667i = adGuardVPNIntegrationFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18695a(boolean z9) {
                    this.f17666e.setCheckedQuietly(false);
                    this.f17667i.m18682P(this.f17666e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18695a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AdGuardVPNIntegrationViewModel.b bVar, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                super(3);
                this.f17655e = bVar;
                this.f17656i = adGuardVPNIntegrationFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18685c(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                constructITS.setMiddleNote((String) null);
                constructITS.setCheckedQuietly(false);
                constructITS.setSwitchCustomEnabled(null);
                constructITS.setOnSwitchCheckedChangeListener(new C11165a(constructITS, adGuardVPNIntegrationFragment));
            }

            /* JADX INFO: renamed from: d */
            public static final void m18686d(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment, boolean z9) {
                constructITS.setMiddleNote((String) null);
                constructITS.setCheckedQuietly(z9);
                constructITS.setSwitchCustomEnabled(null);
                constructITS.setOnSwitchCheckedChangeListener(new b(adGuardVPNIntegrationFragment, constructITS));
            }

            /* JADX INFO: renamed from: e */
            public static final void m18687e(ConstructITS constructITS) {
                constructITS.setMiddleNote(C7996l.f29658ah);
                constructITS.setMiddleNoteColorByAttr(C7986b.f27271E);
                constructITS.setCheckedQuietly(false);
                constructITS.setSwitchCustomEnabled(Boolean.FALSE);
                constructITS.setOnClickListener(new View.OnClickListener() { // from class: W1.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AdGuardVPNIntegrationFragment.C5045a.a.m18688f(view);
                    }
                });
            }

            /* JADX INFO: renamed from: g */
            public static final void m18689g(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                constructITS.setMiddleNote(C7996l.f29614Zg);
                constructITS.setCheckedQuietly(false);
                constructITS.setSwitchCustomEnabled(null);
                constructITS.setOnSwitchCheckedChangeListener(new c(constructITS, adGuardVPNIntegrationFragment));
            }

            /* JADX INFO: renamed from: h */
            public static final void m18690h(ConstructITS constructITS, AdGuardVPNIntegrationFragment adGuardVPNIntegrationFragment) {
                constructITS.setMiddleNote(C7996l.f29614Zg);
                constructITS.setCheckedQuietly(false);
                constructITS.setSwitchCustomEnabled(null);
                constructITS.setOnSwitchCheckedChangeListener(new d(constructITS, adGuardVPNIntegrationFragment));
            }

            /* JADX INFO: renamed from: b */
            public final void m18691b(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setActiveStartIcon(C7989e.f27329D1);
                view.setNonActiveStartIcon(C7989e.f27339F1);
                view.setMiddleTitle(C7996l.f29786dh);
                view.setMiddleSummary(C7996l.f29701bh);
                AdGuardVPNIntegrationViewModel.b bVar2 = this.f17655e;
                if (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.c) {
                    m18686d(view, this.f17656i, false);
                    return;
                }
                if ((bVar2 instanceof AdGuardVPNIntegrationViewModel.b.e) || (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.f) || (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.d)) {
                    m18686d(view, this.f17656i, true);
                    return;
                }
                if (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.a) {
                    m18685c(view, this.f17656i);
                    return;
                }
                if (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.g) {
                    m18687e(view);
                    return;
                }
                if (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.h) {
                    m18689g(view, this.f17656i);
                } else if (bVar2 instanceof AdGuardVPNIntegrationViewModel.b.i) {
                    m18690h(view, this.f17656i);
                } else {
                    Intrinsics3.m34262b(bVar2, AdGuardVPNIntegrationViewModel.b.C10924b.f4621a);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m18691b(aVar, constructITS, bVar);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: f */
            public static final void m18688f(View view) {
            }
        }
    }
}
