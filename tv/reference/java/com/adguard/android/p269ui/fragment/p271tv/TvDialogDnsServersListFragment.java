package com.adguard.android.p269ui.fragment.p271tv;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.OneShotPreDrawListener;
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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogDnsServersListFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITR;
import java.util.ArrayList;
import java.util.List;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p058G3.TvDialogFragment;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p202W3.NavigationFragment;
import p251b2.TvDialogDnsServersListViewModel;
import p263c4.RealTimeLiveData;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p494y4.Holder;
import p494y4.OptionalHolder;
import p511L3.DividerHandlers2;
import p511L3.LinearRecyclerPackager;
import p511L3.LinearRecyclerPackager2;
import p511L3.RecyclerAdapter;
import p511L3.RecyclerAssistant;
import p511L3.RecyclerEntities2;
import p511L3.RecyclerEntities3;
import p511L3.Shadows;
import p511L3.UniversalViewHolder;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 92\u00020\u0001:\n:;<=>?@AB+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u001f\u0010!\u001a\u00060 R\u00020\u0000*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\f\u0012\b\u0012\u00060$R\u00020\u00000#*\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\f\u0012\b\u0012\u00060$R\u00020\u00000#*\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010&J\u001d\u0010)\u001a\f\u0012\b\u0012\u00060(R\u00020\u00000#*\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010&R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00107¨\u0006C"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "LG3/b;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Ly4/b;", "Lb2/o$c;", "configurationHolder", "LL3/o;", "J", "(Landroidx/recyclerview/widget/RecyclerView;Ly4/b;)LL3/o;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "m", "()Landroid/view/View;", "I", "", "isFirstFocusableItem", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;", "G", "(Lb2/o$c;Z)Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;", "", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;", "C", "(Lb2/o$c;)Ljava/util/List;", "F", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;", "D", "Lb2/o;", "j", "Lm6/g;", "H", "()Lb2/o;", "vm", "LB4/f;", "k", "E", "()LB4/f;", "localization", "l", "Landroidx/recyclerview/widget/RecyclerView;", "LL3/o;", "assistant", "n", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogDnsServersListFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;", "LL3/h;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3830a extends RecyclerEntities2<C3830a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogDnsServersListFragment f9917e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
                super(3);
                this.f9917e = tvDialogDnsServersListFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11274c(TvDialogDnsServersListFragment this$0, View view) {
                Intrinsics.m19859f(this$0, "this$0");
                NavigationFragment.m7331i(this$0, C5310e.f12357p, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m11275b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C5315j.f12695f3);
                final TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.f9917e;
                view.setOnClickListener(new View.OnClickListener() { // from class: G1.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TvDialogDnsServersListFragment.C3830a.a.m11274c(tvDialogDnsServersListFragment, view2);
                    }
                });
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m11275b(aVar, constructITI, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3830a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9918e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3830a it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$a$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3830a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f9919e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3830a it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        public C3830a() {
            super(C5311f.f12452q0, new a(TvDialogDnsServersListFragment.this), null, b.f9918e, c.f9919e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\b\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "LL2/a;", "provider", "Ly4/a;", "", "selected", "isLastProvider", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL2/a;Ly4/a;Z)V", "g", "LL2/a;", "()LL2/a;", "h", "Ly4/a;", "()Ly4/a;", IntegerTokenConverter.CONVERTER_KEY, "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3832c extends C3839j<C3832c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsProvider provider;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> selected;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean isLastProvider;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TvDialogDnsServersListFragment f9923j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITR, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProvider f9924e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogDnsServersListFragment f9925i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f9926j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f9927k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7781a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TvDialogDnsServersListFragment f9928e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsProvider f9929i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Holder<Boolean> f9930j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7781a(TvDialogDnsServersListFragment tvDialogDnsServersListFragment, DnsProvider dnsProvider, Holder<Boolean> holder) {
                    super(1);
                    this.f9928e = tvDialogDnsServersListFragment;
                    this.f9929i = dnsProvider;
                    this.f9930j = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m11283a(boolean z9) {
                    this.f9928e.m11271H().m9847l(this.f9929i);
                    this.f9930j.m26195b(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11283a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsProvider dnsProvider, TvDialogDnsServersListFragment tvDialogDnsServersListFragment, Holder<Boolean> holder, boolean z9) {
                super(3);
                this.f9924e = dnsProvider;
                this.f9925i = tvDialogDnsServersListFragment;
                this.f9926j = holder;
                this.f9927k = z9;
            }

            /* JADX INFO: renamed from: c */
            public static final boolean m11281c(TvDialogDnsServersListFragment this$0, UniversalViewHolder.a this_null, View view, int i9, KeyEvent keyEvent) {
                RecyclerView recyclerView;
                RecyclerView.LayoutManager layoutManager;
                Intrinsics.m19859f(this$0, "this$0");
                Intrinsics.m19859f(this_null, "$this_null");
                if (i9 != 20 || keyEvent.getAction() != 0 || (recyclerView = this$0.recyclerView) == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
                    return false;
                }
                layoutManager.scrollToPosition(this_null.m3596a() + 1);
                return false;
            }

            /* JADX INFO: renamed from: b */
            public final void m11282b(final UniversalViewHolder.a aVar, TvConstructITR view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f9924e.m3487e(this.f9925i.m11256E()));
                view.setMiddleSummary(this.f9924e.m3486d(this.f9925i.m11256E()));
                view.m12301m(this.f9926j.m26194a().booleanValue(), new C7781a(this.f9925i, this.f9924e, this.f9926j));
                view.setCompoundButtonTalkback(this.f9924e.m3487e(this.f9925i.m11256E()));
                if (!this.f9927k) {
                    view.setOnKeyListener(null);
                } else {
                    final TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.f9925i;
                    view.setOnKeyListener(new View.OnKeyListener() { // from class: G1.u
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view2, int i9, KeyEvent keyEvent) {
                            return TvDialogDnsServersListFragment.C3832c.a.m11281c(tvDialogDnsServersListFragment, aVar, view2, i9, keyEvent);
                        }
                    });
                }
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITR tvConstructITR, RecyclerAdapter.b bVar) {
                m11282b(aVar, tvConstructITR, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3832c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProvider f9931e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsProvider dnsProvider) {
                super(1);
                this.f9931e = dnsProvider;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3832c it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(it.getProvider().getId() == this.f9931e.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$c$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$c;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3832c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f9932e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder) {
                super(1);
                this.f9932e = holder;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3832c it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(it.m11279h().m26194a().booleanValue() == this.f9932e.m26194a().booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3832c(TvDialogDnsServersListFragment tvDialogDnsServersListFragment, DnsProvider provider, Holder<Boolean> selected, boolean z9) {
            super(new a(provider, tvDialogDnsServersListFragment, selected, z9), null, new b(provider), new c(selected), 2, null);
            Intrinsics.m19859f(provider, "provider");
            Intrinsics.m19859f(selected, "selected");
            this.f9923j = tvDialogDnsServersListFragment;
            this.provider = provider;
            this.selected = selected;
            this.isLastProvider = z9;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final DnsProvider getProvider() {
            return this.provider;
        }

        /* JADX INFO: renamed from: h */
        public final Holder<Boolean> m11279h() {
            return this.selected;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;", "LL3/p;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3833d extends RecyclerEntities3<C3833d> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvDialogDnsServersListFragment f9934e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
                super(3);
                this.f9934e = tvDialogDnsServersListFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m11287c(TvDialogDnsServersListFragment this$0, View view) {
                Intrinsics.m19859f(this$0, "this$0");
                NavigationFragment.m7331i(this$0, C5310e.f12360q, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m11288b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                Button button = (Button) view.findViewById(C5310e.f12356o1);
                final TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.f9934e;
                button.setOnClickListener(new View.OnClickListener() { // from class: G1.v
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TvDialogDnsServersListFragment.C3833d.a.m11287c(tvDialogDnsServersListFragment, view2);
                    }
                });
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m11288b(aVar, view, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3833d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9935e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3833d it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$d$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$d;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3833d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f9936e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3833d it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        public C3833d() {
            super(C5311f.f12454r0, new a(TvDialogDnsServersListFragment.this), null, b.f9935e, c.f9936e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "LL2/b;", "server", "Ly4/a;", "", "selected", "newCustomDnsServer", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;LL2/b;Ly4/a;Ly4/a;)V", "g", "LL2/b;", "h", "()LL2/b;", "setServer", "(LL2/b;)V", "Ly4/a;", "()Ly4/a;", IntegerTokenConverter.CONVERTER_KEY, "getNewCustomDnsServer", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3834e extends C3839j<C3834e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public DnsServer server;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> selected;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Holder<Boolean> newCustomDnsServer;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TvDialogDnsServersListFragment f9940j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITR, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f9941e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsServer f9942i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f9943j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TvDialogDnsServersListFragment f9944k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7782a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TvDialogDnsServersListFragment f9945e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsServer f9946i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Holder<Boolean> f9947j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7782a(TvDialogDnsServersListFragment tvDialogDnsServersListFragment, DnsServer dnsServer, Holder<Boolean> holder) {
                    super(1);
                    this.f9945e = tvDialogDnsServersListFragment;
                    this.f9946i = dnsServer;
                    this.f9947j = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m11294a(boolean z9) {
                    this.f9945e.m11271H().m9848m(this.f9946i);
                    this.f9947j.m26195b(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11294a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$a$b */
            /* JADX INFO: compiled from: View.kt */
            @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m19802d2 = {"Lm6/E;", "run", "()V", "androidx/core/view/ViewKt$doOnPreDraw$1", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class b implements Runnable {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f9948e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TvConstructITR f9949i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TvDialogDnsServersListFragment f9950j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Holder f9951k;

                public b(View view, TvConstructITR tvConstructITR, TvDialogDnsServersListFragment tvDialogDnsServersListFragment, Holder holder) {
                    this.f9948e = view;
                    this.f9949i = tvConstructITR;
                    this.f9950j = tvDialogDnsServersListFragment;
                    this.f9951k = holder;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f9949i.requestFocus();
                    RecyclerView recyclerView = this.f9950j.recyclerView;
                    if (recyclerView != null) {
                        recyclerView.stopScroll();
                    }
                    this.f9951k.m26195b(Boolean.FALSE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Holder<Boolean> holder, DnsServer dnsServer, Holder<Boolean> holder2, TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
                super(3);
                this.f9941e = holder;
                this.f9942i = dnsServer;
                this.f9943j = holder2;
                this.f9944k = tvDialogDnsServersListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11293a(UniversalViewHolder.a aVar, TvConstructITR view, RecyclerAdapter.b bVar) {
                String strM21932v0;
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                if (this.f9941e.m26194a().booleanValue()) {
                    OneShotPreDrawListener.add(view, new b(view, view, this.f9944k, this.f9941e));
                }
                view.setMiddleTitle(this.f9942i.getName());
                List<String> listM3492d = this.f9942i.m3492d();
                if (listM3492d == null || (strM21932v0 = _Collections.m21932v0(listM3492d, "\n", null, null, 0, null, null, 62, null)) == null) {
                    strM21932v0 = "";
                }
                view.setMiddleSummary(strM21932v0);
                view.m12301m(this.f9943j.m26194a().booleanValue(), new C7782a(this.f9944k, this.f9942i, this.f9943j));
                view.setCompoundButtonTalkback(this.f9942i.getName());
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITR tvConstructITR, RecyclerAdapter.b bVar) {
                m11293a(aVar, tvConstructITR, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3834e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f9952e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsServer dnsServer) {
                super(1);
                this.f9952e = dnsServer;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3834e it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(it.getServer().getId() == this.f9952e.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$e$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$e;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3834e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f9953e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f9954i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsServer dnsServer, Holder<Boolean> holder) {
                super(1);
                this.f9953e = dnsServer;
                this.f9954i = holder;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3834e it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(Intrinsics.m19854a(it.getServer().getName(), this.f9953e.getName()) && Intrinsics.m19854a(it.getServer().m3492d(), this.f9953e.m3492d()) && it.m11291g().m26194a().booleanValue() == this.f9954i.m26194a().booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3834e(TvDialogDnsServersListFragment tvDialogDnsServersListFragment, DnsServer server, Holder<Boolean> selected, Holder<Boolean> newCustomDnsServer) {
            super(new a(newCustomDnsServer, server, selected, tvDialogDnsServersListFragment), null, new b(server), new c(server, selected), 2, null);
            Intrinsics.m19859f(server, "server");
            Intrinsics.m19859f(selected, "selected");
            Intrinsics.m19859f(newCustomDnsServer, "newCustomDnsServer");
            this.f9940j = tvDialogDnsServersListFragment;
            this.server = server;
            this.selected = selected;
            this.newCustomDnsServer = newCustomDnsServer;
        }

        /* JADX INFO: renamed from: g */
        public final Holder<Boolean> m11291g() {
            return this.selected;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final DnsServer getServer() {
            return this.server;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$f */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;", "LL3/p;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "", "subtitleId", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V", "g", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3835f extends RecyclerEntities3<C3835f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int subtitleId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$f$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f9957e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9) {
                super(3);
                this.f9957e = i9;
            }

            /* JADX INFO: renamed from: a */
            public final void m11297a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f9957e);
                }
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m11297a(aVar, view, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$f$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3835f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9958e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3835f it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$f$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$f;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3835f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f9959e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3835f it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        public C3835f(int i9) {
            super(C5311f.f12456s0, new a(i9), null, b.f9958e, c.f9959e, false, 36, null);
            this.subtitleId = i9;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$g */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;", "LL3/p;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "", "summaryId", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V", "g", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3836g extends RecyclerEntities3<C3836g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int summaryId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$g$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f9962e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9) {
                super(3);
                this.f9962e = i9;
            }

            /* JADX INFO: renamed from: a */
            public final void m11300a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f9962e);
                }
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m11300a(aVar, view, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$g$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3836g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9963e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3836g it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$g$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$g;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3836g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f9964e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3836g it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        public C3836g(int i9) {
            super(C5311f.f12458t0, new a(i9), null, b.f9963e, c.f9964e, false, 36, null);
            this.summaryId = i9;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "Ly4/a;", "", "selected", "isFirstFocusableItem", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Ly4/a;Z)V", "g", "Ly4/a;", "()Ly4/a;", "h", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3837h extends C3839j<C3837h> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Holder<Boolean> selected;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean isFirstFocusableItem;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogDnsServersListFragment f9967i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "b", "(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, TvConstructITR, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f9968e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f9969i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TvDialogDnsServersListFragment f9970j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7783a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TvDialogDnsServersListFragment f9971e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Holder<Boolean> f9972i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7783a(TvDialogDnsServersListFragment tvDialogDnsServersListFragment, Holder<Boolean> holder) {
                    super(1);
                    this.f9971e = tvDialogDnsServersListFragment;
                    this.f9972i = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m11307a(boolean z9) {
                    this.f9971e.m11271H().m9849n();
                    this.f9972i.m26195b(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m11307a(bool.booleanValue());
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Holder<Boolean> holder, boolean z9, TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
                super(3);
                this.f9968e = holder;
                this.f9969i = z9;
                this.f9970j = tvDialogDnsServersListFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m11305c(TvDialogDnsServersListFragment this$0, View view, boolean z9) {
                RecyclerView recyclerView;
                Intrinsics.m19859f(this$0, "this$0");
                if (!z9 || (recyclerView = this$0.recyclerView) == null) {
                    return;
                }
                recyclerView.scrollToPosition(0);
            }

            /* JADX INFO: renamed from: b */
            public final void m11306b(UniversalViewHolder.a aVar, TvConstructITR view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C5315j.f12731l3);
                view.setMiddleSummary(C5315j.f12725k3);
                view.m12301m(this.f9968e.m26194a().booleanValue(), new C7783a(this.f9970j, this.f9968e));
                view.setCompoundButtonTalkback(C5315j.f12731l3);
                if (this.f9969i) {
                    final TvDialogDnsServersListFragment tvDialogDnsServersListFragment = this.f9970j;
                    view.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: G1.w
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view2, boolean z9) {
                            TvDialogDnsServersListFragment.C3837h.a.m11305c(tvDialogDnsServersListFragment, view2, z9);
                        }
                    });
                }
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, TvConstructITR tvConstructITR, RecyclerAdapter.b bVar) {
                m11306b(aVar, tvConstructITR, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3837h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9973e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3837h it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$h;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3837h, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f9974e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder) {
                super(1);
                this.f9974e = holder;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3837h it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.valueOf(it.m11303g().m26194a().booleanValue() == this.f9974e.m26194a().booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3837h(TvDialogDnsServersListFragment tvDialogDnsServersListFragment, Holder<Boolean> selected, boolean z9) {
            super(new a(selected, z9, tvDialogDnsServersListFragment), null, b.f9973e, new c(selected), 2, null);
            Intrinsics.m19859f(selected, "selected");
            this.f9967i = tvDialogDnsServersListFragment;
            this.selected = selected;
            this.isFirstFocusableItem = z9;
        }

        /* JADX INFO: renamed from: g */
        public final Holder<Boolean> m11303g() {
            return this.selected;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;", "LL3/p;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;I)V", "g", "I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3838i extends RecyclerEntities3<C3838i> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "<anonymous parameter 1>", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f9977e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i9) {
                super(3);
                this.f9977e = i9;
            }

            /* JADX INFO: renamed from: a */
            public final void m11310a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f9977e);
                }
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m11310a(aVar, view, bVar);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C3838i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f9978e = new b();

            public b() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3838i it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;", "Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$i;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C3838i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f9979e = new c();

            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C3838i it) {
                Intrinsics.m19859f(it, "it");
                return Boolean.TRUE;
            }
        }

        public C3838i(int i9) {
            super(C5311f.f12460u0, new a(i9), null, b.f9978e, c.f9979e, false, 36, null);
            this.titleId = i9;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002Bq\u0012&\u0010\n\u001a\"\u0012\b\u0012\u00060\u0004R\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060\u0007R\u00020\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;", "T", "LL3/p;", "Lkotlin/Function3;", "LL3/v$a;", "LL3/v;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;", "LL3/n$b;", "LL3/n;", "Lm6/E;", "bindViewHolder", "Lkotlin/Function0;", "copy", "Lkotlin/Function1;", "", "areItemsTheSame", "areContentsTheSame", "<init>", "(LB6/o;LB6/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static class C3839j<T extends C3839j<T>> extends RecyclerEntities3<T> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$j$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment$j;", "T", "LL3/v$a;", "LL3/v;", "Landroid/view/View;", "view", "LL3/n$b;", "LL3/n;", "assistant", "Lm6/E;", "a", "(LL3/v$a;Landroid/view/View;LL3/n$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0121o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC0121o<UniversalViewHolder.a, TvConstructITR, RecyclerAdapter.b, Unit> f9980e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC0121o<? super UniversalViewHolder.a, ? super TvConstructITR, ? super RecyclerAdapter.b, Unit> interfaceC0121o) {
                super(3);
                this.f9980e = interfaceC0121o;
            }

            /* JADX INFO: renamed from: a */
            public final void m11313a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
                Intrinsics.m19859f(aVar, "$this$null");
                Intrinsics.m19859f(view, "view");
                Intrinsics.m19859f(assistant, "assistant");
                TvConstructITR tvConstructITR = view instanceof TvConstructITR ? (TvConstructITR) view : null;
                if (tvConstructITR != null) {
                    this.f9980e.invoke(aVar, tvConstructITR, assistant);
                }
            }

            @Override // p016B6.InterfaceC0121o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m11313a(aVar, view, bVar);
                return Unit.f18551a;
            }
        }

        public /* synthetic */ C3839j(InterfaceC0121o interfaceC0121o, InterfaceC0107a interfaceC0107a, Function1 function1, Function1 function2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC0121o, (i9 & 2) != 0 ? null : interfaceC0107a, (i9 & 4) != 0 ? null : function1, (i9 & 8) != 0 ? null : function2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3839j(InterfaceC0121o<? super UniversalViewHolder.a, ? super TvConstructITR, ? super RecyclerAdapter.b, Unit> bindViewHolder, InterfaceC0107a<? extends T> interfaceC0107a, Function1<? super T, Boolean> function1, Function1<? super T, Boolean> function2) {
            super(C5311f.f12462v0, new a(bindViewHolder), interfaceC0107a, function1, function2, false, 32, null);
            Intrinsics.m19859f(bindViewHolder, "bindViewHolder");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$k */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/o$c;", "configurationHolder", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3840k extends Lambda implements Function1<OptionalHolder<TvDialogDnsServersListViewModel.Configuration>, Unit> {
        public C3840k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11314a(OptionalHolder<TvDialogDnsServersListViewModel.Configuration> configurationHolder) {
            Intrinsics.m19859f(configurationHolder, "configurationHolder");
            RecyclerAssistant recyclerAssistant = TvDialogDnsServersListFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m3582a();
                return;
            }
            TvDialogDnsServersListFragment tvDialogDnsServersListFragment = TvDialogDnsServersListFragment.this;
            RecyclerView recyclerView = tvDialogDnsServersListFragment.recyclerView;
            tvDialogDnsServersListFragment.assistant = recyclerView != null ? TvDialogDnsServersListFragment.this.m11257J(recyclerView, configurationHolder) : null;
            TvDialogDnsServersListViewModel.Configuration configurationM26196a = configurationHolder.m26196a();
            if ((configurationM26196a != null ? configurationM26196a.getNewCustomDnsServer() : null) != null) {
                TvDialogDnsServersListFragment.this.m11272I();
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvDialogDnsServersListViewModel.Configuration> optionalHolder) {
            m11314a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$l */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3841l implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f9982a;

        public C3841l(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f9982a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9982a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9982a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m */
    /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/k;", "Lm6/E;", "a", "(LL3/k;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3842m extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TvDialogDnsServersListViewModel.Configuration> f9983e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogDnsServersListFragment f9984i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m$a */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL3/p;", "Lm6/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<RecyclerEntities3<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TvDialogDnsServersListViewModel.Configuration> f9985e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TvDialogDnsServersListFragment f9986i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TvDialogDnsServersListViewModel.Configuration> optionalHolder, TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
                super(1);
                this.f9985e = optionalHolder;
                this.f9986i = tvDialogDnsServersListFragment;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<RecyclerEntities3<?>> list) {
                invoke2(list);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<RecyclerEntities3<?>> entities) {
                Intrinsics.m19859f(entities, "$this$entities");
                TvDialogDnsServersListViewModel.Configuration configurationM26196a = this.f9985e.m26196a();
                if (configurationM26196a == null) {
                    FragmentExtensions.m12048c(this.f9986i, false, null, 3, null);
                    return;
                }
                if (!configurationM26196a.m9854c().isEmpty()) {
                    entities.add(this.f9986i.new C3833d());
                }
                entities.add(this.f9986i.new C3838i(C5315j.f12737m3));
                entities.add(this.f9986i.new C3836g(C5315j.f12701g3));
                entities.add(this.f9986i.m11270G(configurationM26196a, configurationM26196a.m9854c().isEmpty()));
                entities.add(this.f9986i.new C3835f(C5315j.f12707h3));
                entities.addAll(this.f9986i.m11267C(configurationM26196a));
                entities.add(this.f9986i.new C3835f(C5315j.f12719j3));
                entities.addAll(this.f9986i.m11269F(configurationM26196a));
                entities.add(this.f9986i.new C3835f(C5315j.f12713i3));
                entities.add(this.f9986i.new C3830a());
                entities.addAll(this.f9986i.m11268D(configurationM26196a));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m$b */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/j;", "Lm6/E;", "a", "(LL3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f9987e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m$b$a */
            /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
            @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LL3/p;", "", "it", "", "a", "(LL3/p;I)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<RecyclerEntities3<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f9988e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m11317a(RecyclerEntities3<?> hideIf, int i9) {
                    Intrinsics.m19859f(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo26418invoke(RecyclerEntities3<?> recyclerEntities3, Integer num) {
                    return m11317a(recyclerEntities3, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11316a(DividerHandlers2 divider) {
                Intrinsics.m19859f(divider, "$this$divider");
                divider.m3552e(a.f9988e);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers2 dividerHandlers2) {
                m11316a(dividerHandlers2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$m$c */
        /* JADX INFO: compiled from: TvDialogDnsServersListFragment.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL3/s;", "Lm6/E;", "a", "(LL3/s;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Shadows, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f9989e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m11318a(Shadows shadows) {
                Intrinsics.m19859f(shadows, "$this$shadows");
                shadows.m3591c(false);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                m11318a(shadows);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3842m(OptionalHolder<TvDialogDnsServersListViewModel.Configuration> optionalHolder, TvDialogDnsServersListFragment tvDialogDnsServersListFragment) {
            super(1);
            this.f9983e = optionalHolder;
            this.f9984i = tvDialogDnsServersListFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11315a(LinearRecyclerPackager linearRecycler) {
            Intrinsics.m19859f(linearRecycler, "$this$linearRecycler");
            linearRecycler.m3512n(new a(this.f9983e, this.f9984i));
            linearRecycler.m3511m(b.f9987e);
            linearRecycler.m3522x(c.f9989e);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m11315a(linearRecyclerPackager);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$n */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3843n extends Lambda implements InterfaceC0107a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9990e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3843n(String str) {
            super(0);
            this.f9990e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B4.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final Localization invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Localization.class), this.f9990e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$o */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3844o extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9991e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3844o(String str) {
            super(0);
            this.f9991e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f9991e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3845p extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f9992e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3845p(Fragment fragment) {
            super(0);
            this.f9992e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f9992e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3846q extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9993e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3846q(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f9993e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f9993e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3847r extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f9994e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3847r(Lazy5 lazy5) {
            super(0);
            this.f9994e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f9994e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3848s extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9995e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f9996i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3848s(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f9995e = interfaceC0107a;
            this.f9996i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f9995e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f9996i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvDialogDnsServersListFragment() {
        C3844o c3844o = new C3844o(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3846q(new C3845p(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvDialogDnsServersListViewModel.class), new C3847r(lazy5M21606b), new C3848s(null, lazy5M21606b), c3844o);
        DI di = DI.f21784a;
        this.localization = LazyJVM.m21605a(new C3843n(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final Localization m11256E() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final RecyclerAssistant m11257J(RecyclerView recyclerView, OptionalHolder<TvDialogDnsServersListViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m3555b(recyclerView, null, new C3842m(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: C */
    public final List<C3832c> m11267C(TvDialogDnsServersListViewModel.Configuration configuration) {
        List<TvDialogDnsServersListViewModel.ProviderItem> listM9852a = configuration.m9852a();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9852a, 10));
        int i9 = 0;
        for (Object obj : listM9852a) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            TvDialogDnsServersListViewModel.ProviderItem providerItem = (TvDialogDnsServersListViewModel.ProviderItem) obj;
            DnsProvider provider = providerItem.getProvider();
            Holder holder = new Holder(Boolean.valueOf(providerItem.getSelected()));
            boolean z9 = true;
            if (i9 != configuration.m9852a().size() - 1) {
                z9 = false;
            }
            arrayList.add(new C3832c(this, provider, holder, z9));
            i9 = i10;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: D */
    public final List<C3834e> m11268D(TvDialogDnsServersListViewModel.Configuration configuration) {
        List<TvDialogDnsServersListViewModel.DnsServerItem> listM9854c = configuration.m9854c();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9854c, 10));
        for (TvDialogDnsServersListViewModel.DnsServerItem dnsServerItem : listM9854c) {
            arrayList.add(new C3834e(this, dnsServerItem.getServer(), new Holder(Boolean.valueOf(dnsServerItem.getSelected())), new Holder(Boolean.valueOf(Intrinsics.m19854a(dnsServerItem.getServer(), configuration.getNewCustomDnsServer())))));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public final List<C3832c> m11269F(TvDialogDnsServersListViewModel.Configuration configuration) {
        List<TvDialogDnsServersListViewModel.ProviderItem> listM9856e = configuration.m9856e();
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM9856e, 10));
        int i9 = 0;
        for (Object obj : listM9856e) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            TvDialogDnsServersListViewModel.ProviderItem providerItem = (TvDialogDnsServersListViewModel.ProviderItem) obj;
            DnsProvider provider = providerItem.getProvider();
            Holder holder = new Holder(Boolean.valueOf(providerItem.getSelected()));
            boolean z9 = true;
            if (i9 != configuration.m9856e().size() - 1) {
                z9 = false;
            }
            arrayList.add(new C3832c(this, provider, holder, z9));
            i9 = i10;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public final C3837h m11270G(TvDialogDnsServersListViewModel.Configuration configuration, boolean z9) {
        return new C3837h(this, new Holder(Boolean.valueOf(configuration.getAutomaticDnsServerItem().getSelected())), z9);
    }

    /* JADX INFO: renamed from: H */
    public final TvDialogDnsServersListViewModel m11271H() {
        return (TvDialogDnsServersListViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: I */
    public final void m11272I() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.scrollToPosition(itemCount - 1);
        }
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.recyclerView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12455s, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.assistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11271H().m9846j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("tv-add-dns-server")) : null;
        this.recyclerView = (RecyclerView) view.findViewById(C5310e.f12350m1);
        RealTimeLiveData<OptionalHolder<TvDialogDnsServersListViewModel.Configuration>> realTimeLiveDataM9844h = m11271H().m9844h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9844h.observe(viewLifecycleOwner, new C3841l(new C3840k()));
        if (Intrinsics.m19854a(boolValueOf, Boolean.TRUE)) {
            m7334h(C5310e.f12357p, new Bundle(getArguments()));
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.clear();
            }
        }
    }
}
