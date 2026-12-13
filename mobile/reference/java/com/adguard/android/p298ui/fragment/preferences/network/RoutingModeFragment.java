package com.adguard.android.p298ui.fragment.preferences.network;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.network.RoutingModeFragment;
import com.adguard.android.storage.RoutingMode;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.ArrayList;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p139N8.StringNumberConversions;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.RoutingModeViewModel;
import p242Y1.RoutingModeFragment2;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.MutableCollections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1387y;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: RoutingModeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0003-./B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u001f\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00060"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LS2/h$b;", "configurationHolder", "LN4/Q;", "K", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "value", "sourceView", "L", "(ILandroid/view/View;)V", "LD1/h;", "m", "Le7/g;", "I", "()LD1/h;", "links", "LS2/h;", "n", "J", "()LS2/h;", "vm", "o", "LN4/Q;", "recyclerAssistant", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RoutingModeFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a */
    /* JADX INFO: compiled from: RoutingModeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5480a extends AbstractC1350S<C5480a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a$a */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RoutingModeFragment f19386e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RoutingModeFragment routingModeFragment) {
                super(3);
                this.f19386e = routingModeFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m19808d(RoutingModeFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.mo18055y();
            }

            /* JADX INFO: renamed from: e */
            public static final void m19809e(View view, RoutingModeFragment this$0, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(this$0, "this$0");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, this$0.m19802I().mo1625O(), null, false, 12, null);
            }

            /* JADX INFO: renamed from: c */
            public final void m19810c(UniversalViewHolder.a aVar, final View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final RoutingModeFragment routingModeFragment = this.f19386e;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: Y1.a
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RoutingModeFragment.C5480a.a.m19808d(routingModeFragment, view2);
                        }
                    });
                }
                View viewM8778b2 = aVar.m8778b(C7990f.f27608E3);
                if (viewM8778b2 != null) {
                    final RoutingModeFragment routingModeFragment2 = this.f19386e;
                    viewM8778b2.setOnClickListener(new View.OnClickListener() { // from class: Y1.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RoutingModeFragment.C5480a.a.m19809e(view, routingModeFragment2, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19810c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$a$b */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5480a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19387e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5480a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5480a() {
            super(C7991g.f28262U3, new a(RoutingModeFragment.this), null, b.f19387e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b */
    /* JADX INFO: compiled from: RoutingModeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;", "LN4/A;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "", "enabled", "", "value", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;ZI)V", "g", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "I", "j", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5481b extends C1333A<C5481b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean enabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int value;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$a */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19391e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f19392i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RoutingModeFragment f19393j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, boolean z9, RoutingModeFragment routingModeFragment) {
                super(3);
                this.f19391e = i10;
                this.f19392i = z9;
                this.f19393j = routingModeFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19815c(RoutingModeFragment this$0, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34264d(view);
                this$0.m19805L(i10, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m19816b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleSummary(String.valueOf(this.f19391e));
                view.setEnabled(this.f19392i);
                final RoutingModeFragment routingModeFragment = this.f19393j;
                final int i10 = this.f19391e;
                view.setOnClickListener(new View.OnClickListener() { // from class: Y1.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RoutingModeFragment.C5481b.a.m19815c(routingModeFragment, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19816b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$b$b */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5481b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f19394e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19395i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z9, int i10) {
                super(1);
                this.f19394e = z9;
                this.f19395i = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5481b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19394e == it.getEnabled() && this.f19395i == it.getValue());
            }
        }

        public C5481b(boolean z9, int i10) {
            super(C7991g.f28244R3, new a(i10, z9, RoutingModeFragment.this), null, new b(z9, i10), null, false, 52, null);
            this.enabled = z9;
            this.value = i10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c */
    /* JADX INFO: compiled from: RoutingModeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c;", "LN4/y;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "LS2/h$c;", "modeToShow", "", "androidPieAndLower", "isRooted", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;LS2/h$c;ZZ)V", "g", "LS2/h$c;", IntegerTokenConverter.CONVERTER_KEY, "()LS2/h$c;", "h", "Z", "getAndroidPieAndLower", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5482c extends C1387y<C5482c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final RoutingModeViewModel.ModeToShow modeToShow;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean androidPieAndLower;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean isRooted;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RoutingModeFragment f19399j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RoutingModeViewModel.ModeToShow f19400e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f19401i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RoutingModeFragment f19402j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f19403k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RoutingModeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11255a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RoutingModeFragment f19404e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ RoutingModeViewModel.ModeToShow f19405i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11255a(RoutingModeFragment routingModeFragment, RoutingModeViewModel.ModeToShow modeToShow) {
                    super(1);
                    this.f19404e = routingModeFragment;
                    this.f19405i = modeToShow;
                }

                /* JADX INFO: renamed from: a */
                public final void m19820a(boolean z9) {
                    this.f19404e.m19804J().m10681g(this.f19405i.getMode());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19820a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$a$b */
            /* JADX INFO: compiled from: RoutingModeFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class b {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f19406a;

                static {
                    int[] iArr = new int[RoutingMode.values().length];
                    try {
                        iArr[RoutingMode.LocalVpn.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[RoutingMode.AutoProxy.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[RoutingMode.ManualProxy.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f19406a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RoutingModeViewModel.ModeToShow modeToShow, boolean z9, RoutingModeFragment routingModeFragment, boolean z10) {
                super(3);
                this.f19400e = modeToShow;
                this.f19401i = z9;
                this.f19402j = routingModeFragment;
                this.f19403k = z10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19819a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b assistant) {
                Context context;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                int i10 = b.f19406a[this.f19400e.getMode().ordinal()];
                String string = null;
                if (i10 == 1) {
                    view.m24378t(C7996l.f28834Gy, C7996l.f28876Hy);
                    view.setMiddleNote((String) null);
                    view.setCompoundButtonTalkback(C7996l.f28834Gy);
                } else if (i10 == 2) {
                    view.m24378t(C7996l.f28705Dy, C7996l.f28791Fy);
                    if (!this.f19401i && (context = this.f19402j.getContext()) != null) {
                        string = context.getString(C7996l.f28748Ey);
                    }
                    view.setMiddleNote(string);
                    view.setMiddleNoteColorByAttr(C7986b.f27271E);
                    view.setCompoundButtonTalkback(C7996l.f28705Dy);
                } else if (i10 == 3) {
                    view.m24378t(C7996l.f28918Iy, C7996l.f29044Ly);
                    if (this.f19403k || this.f19401i) {
                        view.setMiddleNote(C7996l.f29002Ky);
                        view.setMiddleNoteColorByAttr(C7986b.f27271E);
                    } else {
                        view.setMiddleNote(C7996l.f28960Jy);
                        view.setMiddleNoteColorByAttr(C7986b.f27271E);
                        view.setCompoundButtonTalkback(C7996l.f28918Iy);
                    }
                }
                view.setEnabled(this.f19400e.getEnabled());
                view.m24380v(this.f19400e.getSelected(), new C11255a(this.f19402j, this.f19400e));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m19819a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$b */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5482c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RoutingModeViewModel.ModeToShow f19407e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(RoutingModeViewModel.ModeToShow modeToShow) {
                super(1);
                this.f19407e = modeToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5482c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19407e.getMode() == it.getModeToShow().getMode());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$c$c */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5482c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RoutingModeViewModel.ModeToShow f19408e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(RoutingModeViewModel.ModeToShow modeToShow) {
                super(1);
                this.f19408e = modeToShow;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5482c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19408e.getSelected() == it.getModeToShow().getSelected() && this.f19408e.getEnabled() == it.getModeToShow().getEnabled());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5482c(RoutingModeFragment routingModeFragment, RoutingModeViewModel.ModeToShow modeToShow, boolean z9, boolean z10) {
            super(new a(modeToShow, z10, routingModeFragment, z9), null, new b(modeToShow), new c(modeToShow), false, 18, null);
            Intrinsics3.m34267g(modeToShow, "modeToShow");
            this.f19399j = routingModeFragment;
            this.modeToShow = modeToShow;
            this.androidPieAndLower = z9;
            this.isRooted = z10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final RoutingModeViewModel.ModeToShow getModeToShow() {
            return this.modeToShow;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$d */
    /* JADX INFO: compiled from: RoutingModeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LS2/h$b;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5483d extends Lambda implements Function1<OptionalHolder<RoutingModeViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f19410i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f19411j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5483d(RecyclerView recyclerView, View view) {
            super(1);
            this.f19410i = recyclerView;
            this.f19411j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m19823a(OptionalHolder<RoutingModeViewModel.Configuration> it) {
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = RoutingModeFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            RoutingModeFragment routingModeFragment = RoutingModeFragment.this;
            RecyclerView recycler = this.f19410i;
            Intrinsics3.m34266f(recycler, "$recycler");
            routingModeFragment.recyclerAssistant = routingModeFragment.m19803K(recycler, it);
            Animation animation = Animation.f32811a;
            View preloader = this.f19411j;
            Intrinsics3.m34266f(preloader, "$preloader");
            RecyclerView recycler2 = this.f19410i;
            Intrinsics3.m34266f(recycler2, "$recycler");
            Animation.m29563p(animation, preloader, recycler2, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<RoutingModeViewModel.Configuration> optionalHolder) {
            m19823a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e */
    /* JADX INFO: compiled from: RoutingModeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5484e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<RoutingModeViewModel.Configuration> f19412e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RoutingModeFragment f19413i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$a */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<RoutingModeViewModel.Configuration> f19414e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RoutingModeFragment f19415i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<RoutingModeViewModel.Configuration> optionalHolder, RoutingModeFragment routingModeFragment) {
                super(1);
                this.f19414e = optionalHolder;
                this.f19415i = routingModeFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                RoutingModeViewModel.Configuration configurationM1363a = this.f19414e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                entities.add(this.f19415i.new C5480a());
                C5481b c5481b = this.f19415i.new C5481b(configurationM1363a.getPortEntityEnabled(), configurationM1363a.getManualProxyPortValue());
                List<RoutingModeViewModel.ModeToShow> listM10684c = configurationM1363a.m10684c();
                RoutingModeFragment routingModeFragment = this.f19415i;
                ArrayList arrayList = new ArrayList();
                for (RoutingModeViewModel.ModeToShow modeToShow : listM10684c) {
                    MutableCollections.m28640C(arrayList, Collections4.m28629r(new C5482c(routingModeFragment, modeToShow, configurationM1363a.getAndroidPieAndLower(), configurationM1363a.getIsRooted()), modeToShow.getMode() == RoutingMode.ManualProxy ? c5481b : null));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$e$b */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f19416e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19825a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5481b.class)));
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5480a.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m19825a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5484e(OptionalHolder<RoutingModeViewModel.Configuration> optionalHolder, RoutingModeFragment routingModeFragment) {
            super(1);
            this.f19412e = optionalHolder;
            this.f19413i = routingModeFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19824a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f19412e, this.f19413i));
            linearRecycler.m8718q(b.f19416e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19824a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f */
    /* JADX INFO: compiled from: RoutingModeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5485f extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f19417e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RoutingModeFragment f19418i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$a */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f19419e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19420i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ConstructLEIT> ref4, int i10) {
                super(1);
                this.f19419e = ref4;
                this.f19420i = i10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public static final void m19828c(Ref4 input, int i10, View view, Dialog dialog) {
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                T t10 = 0;
                ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                if (constructLEIT != null) {
                    constructLEIT.setText(String.valueOf(i10));
                    t10 = constructLEIT;
                }
                input.f36707e = t10;
            }

            /* JADX INFO: renamed from: b */
            public final void m19829b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f19419e;
                final int i10 = this.f19420i;
                customView.m1806a(new ViewConfiguration() { // from class: Y1.d
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RoutingModeFragment.C5485f.a.m19828c(ref4, i10, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m19829b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$b */
        /* JADX INFO: compiled from: RoutingModeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f19421e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RoutingModeFragment f19422i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$f$b$a */
            /* JADX INFO: compiled from: RoutingModeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f19423e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ RoutingModeFragment f19424i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ConstructLEIT> ref4, RoutingModeFragment routingModeFragment) {
                    super(1);
                    this.f19423e = ref4;
                    this.f19424i = routingModeFragment;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19832c(Ref4 input, RoutingModeFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    String trimmedText;
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    Integer numM8974m = (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) ? null : StringNumberConversions.m8974m(trimmedText);
                    if (this$0.m19804J().m10677c(numM8974m)) {
                        if (numM8974m != null) {
                            this$0.m19804J().m10680f(numM8974m.intValue());
                        }
                        dialog.dismiss();
                    } else {
                        ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT2 != null) {
                            constructLEIT2.m24368z(FragmentExtensions.m23996e(this$0, C7996l.f29320Sg, new Object[]{81L, 65535L}, null, 4, null), 1);
                        }
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m19833b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29362Tg);
                    final Ref4<ConstructLEIT> ref4 = this.f19423e;
                    final RoutingModeFragment routingModeFragment = this.f19424i;
                    positive.m1757e(new DialogInterface.b() { // from class: Y1.e
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RoutingModeFragment.C5485f.b.a.m19832c(ref4, routingModeFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19833b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref4<ConstructLEIT> ref4, RoutingModeFragment routingModeFragment) {
                super(1);
                this.f19421e = ref4;
                this.f19422i = routingModeFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19830a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f19421e, this.f19422i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19830a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5485f(int i10, RoutingModeFragment routingModeFragment) {
            super(1);
            this.f19417e = i10;
            this.f19418i = routingModeFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19826a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref4 ref4 = new Ref4();
            defaultDialog.getTitle().m29804h(C7996l.f29404Ug);
            defaultDialog.m1298C(C7991g.f28192J, new a(ref4, this.f19417e));
            defaultDialog.m1296A(new b(ref4, this.f19418i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19826a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5486g extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19425e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5486g(String str) {
            super(0);
            this.f19425e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f19425e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$h */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5487h extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19426e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5487h(String str) {
            super(0);
            this.f19426e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19426e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5488i extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19427e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5488i(Fragment fragment) {
            super(0);
            this.f19427e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19427e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5489j extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19428e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5489j(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19428e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19428e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5490k extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19429e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5490k(Lazy5 lazy5) {
            super(0);
            this.f19429e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19429e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.RoutingModeFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5491l extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19430e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19431i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5491l(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19430e = interfaceC10177a;
            this.f19431i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19430e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19431i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public RoutingModeFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5486g(null));
        C5487h c5487h = new C5487h(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5489j(new C5488i(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(RoutingModeViewModel.class), new C5490k(lazy5M27661a), new C5491l(null, lazy5M27661a), c5487h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final Links m19802I() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final RecyclerAssistant m19803K(RecyclerView recyclerView, OptionalHolder<RoutingModeViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5484e(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: J */
    public final RoutingModeViewModel m19804J() {
        return (RoutingModeViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final void m19805L(int value, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Save a local proxy port", null, sourceView, new C5485f(value, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28212M1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m19804J().m10679e();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f28076u7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<RoutingModeViewModel.Configuration>> realTimeLiveDataM10678d = m19804J().m10678d();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10678d.observe(viewLifecycleOwner, new RoutingModeFragment2(new C5483d(recyclerView, viewFindViewById)));
    }
}
