package com.adguard.android.p298ui.fragment.protection.tracking_protection;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p139N8.StringNumberConversions;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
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
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.TrackingProtectionProtectAgainstDpiViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1334B;
import p557N4.C1379q;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00042345B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J)\u0010#\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00066"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/a0$b;", "configurationHolder", "LN4/Q;", "J", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/View;", "configuration", "Le7/E;", "K", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "", "currentValue", "", "error", "sourceView", "L", "(ILjava/lang/String;Landroid/view/View;)V", "LI2/a0;", "m", "Le7/g;", "I", "()LI2/a0;", "vm", "n", "LN4/Q;", "assistant", "LA2/b;", "o", "LA2/b;", "transitiveWarningHandler", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionProtectAgainstDpiFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B]\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "", "title", "summary", "mainSwitchTitle", "Lkotlin/Function1;", "LI2/a0$b;", "", "switchState", "Le7/E;", "onCheckChanged", "configuration", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;IIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LI2/a0$b;LX4/a;)V", "g", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6302a extends AbstractC1350S<C6302a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f22962h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22963e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22964i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f22965j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> f22966k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ TrackingProtectionProtectAgainstDpiViewModel.b f22967l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Function1<Boolean, Unit> f22968m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ColorStrategy f22969n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f22970o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, int i12, Function1<? super TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> function1, TrackingProtectionProtectAgainstDpiViewModel.b bVar, Function1<? super Boolean, Unit> function2, ColorStrategy colorStrategy, TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                super(3);
                this.f22963e = i10;
                this.f22964i = i11;
                this.f22965j = i12;
                this.f22966k = function1;
                this.f22967l = bVar;
                this.f22968m = function2;
                this.f22969n = colorStrategy;
                this.f22970o = trackingProtectionProtectAgainstDpiFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22193c(TrackingProtectionProtectAgainstDpiFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m22194b(UniversalViewHolder.a bindViewHolder, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
                TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
                ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
                View viewFindViewById = view.findViewById(C7990f.f27993n1);
                final TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment = this.f22970o;
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: k2.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionProtectAgainstDpiFragment.C6302a.a.m22193c(trackingProtectionProtectAgainstDpiFragment, view2);
                    }
                });
                Context context = view.getContext();
                if (textView != null) {
                    textView.setText(context.getString(this.f22963e));
                }
                if (textView2 != null) {
                    textView2.setText(context.getString(this.f22964i));
                }
                if (constructITS != null) {
                    constructITS.setMiddleTitle(context.getString(this.f22965j));
                }
                if (constructITS != null) {
                    constructITS.m24350w(this.f22966k.invoke(this.f22967l).booleanValue(), this.f22968m);
                }
                if (constructITS != null) {
                    ViewColorStrategyExtensions.m13527h(constructITS, this.f22969n);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22194b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$b */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$a;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6302a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22971e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6302a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$a$c */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$a;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6302a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f22972e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f22972e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6302a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22972e == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6302a(@StringRes TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, @StringRes int i10, @StringRes int i11, int i12, Function1<? super TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> switchState, Function1<? super Boolean, Unit> onCheckChanged, TrackingProtectionProtectAgainstDpiViewModel.b configuration, ColorStrategy colorStrategy) {
            super(C7991g.f28197J4, new a(i10, i11, i12, switchState, configuration, onCheckChanged, colorStrategy, trackingProtectionProtectAgainstDpiFragment), null, b.f22971e, new c(colorStrategy), false, 36, null);
            Intrinsics3.m34267g(switchState, "switchState");
            Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
            Intrinsics3.m34267g(configuration, "configuration");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22962h = trackingProtectionProtectAgainstDpiFragment;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BY\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\u001b\u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$b;", "LN4/q;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "", "title", "", "summary", "note", "", "checked", "Lkotlin/Function1;", "Le7/E;", "onCheckedChanged", "Landroid/view/View;", "onClick", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;ILjava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LX4/a;)V", "g", "I", "l", "()I", "h", "Ljava/lang/String;", "k", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "j", "Z", "getChecked", "()Z", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6303b extends C1379q<C6303b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String note;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean checked;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f22978l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22979e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22980i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22981j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f22982k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f22983l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f22984m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Function1<View, Unit> f22985n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, String str, String str2, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy, Function1<? super View, Unit> function2) {
                super(3);
                this.f22979e = i10;
                this.f22980i = str;
                this.f22981j = str2;
                this.f22982k = z9;
                this.f22983l = function1;
                this.f22984m = colorStrategy;
                this.f22985n = function2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22202c(Function1 onClick, View view) {
                Intrinsics3.m34267g(onClick, "$onClick");
                Intrinsics3.m34264d(view);
                onClick.invoke(view);
            }

            /* JADX INFO: renamed from: b */
            public final void m22203b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                int i10 = this.f22979e;
                String str = this.f22980i;
                String str2 = this.f22981j;
                boolean z9 = this.f22982k;
                Function1<Boolean, Unit> function1 = this.f22983l;
                ColorStrategy colorStrategy = this.f22984m;
                final Function1<View, Unit> function2 = this.f22985n;
                view.setMiddleTitle(i10);
                view.setMiddleSummary(str);
                view.setMiddleNote(str2);
                view.setMiddleNoteColorByAttr(C7986b.f27299t);
                view.m24276u(z9, function1);
                view.setOnClickListener(new View.OnClickListener() { // from class: k2.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionProtectAgainstDpiFragment.C6303b.a.m22202c(function2, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, colorStrategy);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m22203b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$b */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$b;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6303b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22986e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f22986e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6303b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22986e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$b$c */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$b;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6303b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22987e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22988i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22989j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, ColorStrategy colorStrategy) {
                super(1);
                this.f22987e = str;
                this.f22988i = str2;
                this.f22989j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6303b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22987e, it.getSummary()) && Intrinsics3.m34262b(this.f22988i, it.getNote()) && this.f22989j == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6303b(@StringRes TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, int i10, String summary, String note, boolean z9, Function1<? super Boolean, Unit> onCheckedChanged, Function1<? super View, Unit> onClick, ColorStrategy colorStrategy) {
            super(new a(i10, summary, note, z9, onCheckedChanged, colorStrategy, onClick), null, new b(i10), new c(summary, note, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(summary, "summary");
            Intrinsics3.m34267g(note, "note");
            Intrinsics3.m34267g(onCheckedChanged, "onCheckedChanged");
            Intrinsics3.m34267g(onClick, "onClick");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22978l = trackingProtectionProtectAgainstDpiFragment;
            this.title = i10;
            this.summary = summary;
            this.note = note;
            this.checked = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$c */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B7\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "", "title", "", "summary", "note", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "onClick", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "g", "I", "k", "()I", "h", "Ljava/lang/String;", "j", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6304c extends C1384v<C6304c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String note;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f22993j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$c$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22994e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22995i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22996j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<View, Unit> f22997k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, String str, String str2, Function1<? super View, Unit> function1) {
                super(3);
                this.f22994e = i10;
                this.f22995i = str;
                this.f22996j = str2;
                this.f22997k = function1;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22210c(Function1 onClick, View view) {
                Intrinsics3.m34267g(onClick, "$onClick");
                Intrinsics3.m34264d(view);
                onClick.invoke(view);
            }

            /* JADX INFO: renamed from: b */
            public final void m22211b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                int i10 = this.f22994e;
                String str = this.f22995i;
                String str2 = this.f22996j;
                final Function1<View, Unit> function1 = this.f22997k;
                view.setMiddleTitle(i10);
                view.setMiddleSummary(str);
                view.setMiddleNote(str2);
                if (str2 != null) {
                    view.setMiddleNoteColorByAttr(C7986b.f27271E);
                }
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setOnClickListener(new View.OnClickListener() { // from class: k2.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionProtectAgainstDpiFragment.C6304c.a.m22210c(function1, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22211b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$c$b */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$c;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6304c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22998e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f22998e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6304c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22998e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$c$c */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$c;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6304c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22999e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f23000i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2) {
                super(1);
                this.f22999e = str;
                this.f23000i = str2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6304c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22999e, it.getSummary()) && Intrinsics3.m34262b(this.f23000i, it.getNote()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6304c(@StringRes TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, int i10, String summary, String str, Function1<? super View, Unit> onClick) {
            super(new a(i10, summary, str, onClick), null, new b(i10), new c(summary, str), false, 18, null);
            Intrinsics3.m34267g(summary, "summary");
            Intrinsics3.m34267g(onClick, "onClick");
            this.f22993j = trackingProtectionProtectAgainstDpiFragment;
            this.title = i10;
            this.summary = summary;
            this.note = str;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$e */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/a0$b;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6306e extends Lambda implements Function1<OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f23014i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f23015j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnimationView f23016k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$e$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f23017e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f23017e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f23017e;
                if (animationView != null) {
                    animationView.m24171e();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6306e(View view, RecyclerView recyclerView, AnimationView animationView) {
            super(1);
            this.f23014i = view;
            this.f23015j = recyclerView;
            this.f23016k = animationView;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: a */
        public final void m22219a(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionProtectAgainstDpiFragment.this.m22189K(this.f23014i, it);
            RecyclerAssistant recyclerAssistant = TrackingProtectionProtectAgainstDpiFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment = TrackingProtectionProtectAgainstDpiFragment.this;
            RecyclerView recyclerView = this.f23015j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            trackingProtectionProtectAgainstDpiFragment.assistant = trackingProtectionProtectAgainstDpiFragment.m22188J(recyclerView, it);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f23016k;
            animation.m29574o(new View[]{animationView}, true, new View[]{this.f23015j}, true, new a(animationView));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
            m22219a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$f */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6307f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f23018a;

        public C6307f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f23018a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f23018a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f23018a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6308g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f23019e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23020i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f23021e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23022i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/a0$b;", "", "a", "(LI2/a0$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11465a extends Lambda implements Function1<TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final C11465a f23023e = new C11465a();

                public C11465a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(TrackingProtectionProtectAgainstDpiViewModel.b $receiver) {
                    Intrinsics3.m34267g($receiver, "$this$$receiver");
                    return Boolean.valueOf($receiver.getIncreaseFirstPacketSize());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$b */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23024e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23024e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22222a(boolean z9) {
                    this.f23024e.m22187I().m5380l(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22222a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$c */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/a0$b;", "", "a", "(LI2/a0$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final c f23025e = new c();

                public c() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(TrackingProtectionProtectAgainstDpiViewModel.b $receiver) {
                    Intrinsics3.m34267g($receiver, "$this$$receiver");
                    return Boolean.valueOf($receiver.getProtectFromDpi());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$d */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23026e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23026e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22224a(boolean z9) {
                    this.f23026e.m22187I().m5381m(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22224a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$e */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class e extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23027e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23027e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22225a(boolean z9) {
                    this.f23027e.m22187I().m5377i(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22225a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$f */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class f extends Lambda implements Function1<View, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23028e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23028e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22226a(View it) {
                    Intrinsics3.m34267g(it, "it");
                    NavigationFragment.m14040p(this.f23028e, C7990f.f27948j0, null, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    m22226a(view);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$g */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class g extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23029e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public g(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23029e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22227a(boolean z9) {
                    this.f23029e.m22187I().m5379k(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22227a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$h */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class h extends Lambda implements Function1<View, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23030e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public h(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23030e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22228a(View it) {
                    Intrinsics3.m34267g(it, "it");
                    NavigationFragment.m14040p(this.f23030e, C7990f.f27959k0, null, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    m22228a(view);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$i */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class i extends Lambda implements Function1<View, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23031e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiViewModel.b f23032i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f23033j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public i(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, TrackingProtectionProtectAgainstDpiViewModel.b bVar, String str) {
                    super(1);
                    this.f23031e = trackingProtectionProtectAgainstDpiFragment;
                    this.f23032i = bVar;
                    this.f23033j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m22229a(View it) {
                    Intrinsics3.m34267g(it, "it");
                    this.f23031e.m22190L(this.f23032i.getSplitDelayMs(), this.f23033j, it);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    m22229a(view);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$j */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LI2/a0$b;", "", "a", "(LI2/a0$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class j extends Lambda implements Function1<TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final j f23034e = new j();

                public j() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(TrackingProtectionProtectAgainstDpiViewModel.b $receiver) {
                    Intrinsics3.m34267g($receiver, "$this$$receiver");
                    return Boolean.valueOf($receiver.getHttpSpaceJuggling());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$k */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class k extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23035e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public k(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                    super(1);
                    this.f23035e = trackingProtectionProtectAgainstDpiFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22231a(boolean z9) {
                    this.f23035e.m22187I().m5378j(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22231a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$a$l */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class l {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f23036a;

                static {
                    int[] iArr = new int[ClientHelloSplitStrategy.values().length];
                    try {
                        iArr[ClientHelloSplitStrategy.TcpFixed.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ClientHelloSplitStrategy.Fixed.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ClientHelloSplitStrategy.SniStart.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[ClientHelloSplitStrategy.SniEnd.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[ClientHelloSplitStrategy.SniMiddle.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[ClientHelloSplitStrategy.SniRandom.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    f23036a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                super(1);
                this.f23021e = optionalHolder;
                this.f23022i = trackingProtectionProtectAgainstDpiFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                String strM23996e;
                Intrinsics3.m34267g(entities, "$this$entities");
                TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a = this.f23021e.m1363a();
                if (bVarM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f23022i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment = this.f23022i;
                entities.add(new C6302a(trackingProtectionProtectAgainstDpiFragment, C7996l.f30505uC, C7996l.f30462tC, C7996l.f30419sC, c.f23025e, new d(trackingProtectionProtectAgainstDpiFragment), bVarM1363a, bVarM1363a.getProtectDpiColorStrategy()));
                TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment2 = this.f23022i;
                int i10 = C7996l.f30247oC;
                String strM23996e2 = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment2, C7996l.f30204nC, new Object[]{Integer.valueOf(bVarM1363a.getClientHelloSplitFragmentSize())}, null, 4, null);
                switch (l.f23036a[bVarM1363a.getClientHelloSplitStrategy().ordinal()]) {
                    case 1:
                        TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment3 = this.f23022i;
                        strM23996e = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment3, C7996l.f29904gC, new Object[]{FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment3, C7996l.f30161mC, new Object[0], null, 4, null), Integer.valueOf(bVarM1363a.getClientHelloSplitFragmentSize())}, null, 4, null);
                        break;
                    case 2:
                        TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment4 = this.f23022i;
                        strM23996e = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment4, C7996l.f29904gC, new Object[]{FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment4, C7996l.f29947hC, new Object[0], null, 4, null), Integer.valueOf(bVarM1363a.getClientHelloSplitFragmentSize())}, null, 4, null);
                        break;
                    case 3:
                        TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment5 = this.f23022i;
                        strM23996e = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment5, C7996l.f29861fC, new Object[]{FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment5, C7996l.f30118lC, new Object[0], null, 4, null)}, null, 4, null);
                        break;
                    case 4:
                        TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment6 = this.f23022i;
                        strM23996e = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment6, C7996l.f29861fC, new Object[]{FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment6, C7996l.f29990iC, new Object[0], null, 4, null)}, null, 4, null);
                        break;
                    case 5:
                        TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment7 = this.f23022i;
                        strM23996e = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment7, C7996l.f29861fC, new Object[]{FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment7, C7996l.f30032jC, new Object[0], null, 4, null)}, null, 4, null);
                        break;
                    case 6:
                        TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment8 = this.f23022i;
                        strM23996e = FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment8, C7996l.f29861fC, new Object[]{FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment8, C7996l.f30075kC, new Object[0], null, 4, null)}, null, 4, null);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                entities.add(new C6303b(trackingProtectionProtectAgainstDpiFragment2, i10, strM23996e2, strM23996e, bVarM1363a.getClientHelloSplitFragmentEnabled(), new e(this.f23022i), new f(this.f23022i), bVarM1363a.getProtectDpiColorStrategy()));
                TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment9 = this.f23022i;
                entities.add(new C6303b(trackingProtectionProtectAgainstDpiFragment9, C7996l.f30376rC, FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment9, C7996l.f30333qC, new Object[0], null, 4, null), FragmentExtensions.m23996e(this.f23022i, C7996l.f30290pC, new Object[]{Integer.valueOf(bVarM1363a.getHttpSplitFragmentSize())}, null, 4, null), bVarM1363a.getHttpSplitFragmentEnabled(), new g(this.f23022i), new h(this.f23022i), bVarM1363a.getProtectDpiColorStrategy()));
                String string = (bVarM1363a.getClientHelloSplitFragmentEnabled() || bVarM1363a.getHttpSplitFragmentEnabled()) ? null : this.f23022i.getString(C7996l.f30548vC);
                TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment10 = this.f23022i;
                entities.add(new C6304c(trackingProtectionProtectAgainstDpiFragment10, C7996l.f30634xC, FragmentExtensions.m23996e(trackingProtectionProtectAgainstDpiFragment10, C7996l.f30591wC, new Object[]{Integer.valueOf(bVarM1363a.getSplitDelayMs())}, null, 4, null), string, new i(this.f23022i, bVarM1363a, string)));
                entities.add(new C6305d(this.f23022i, C7996l.f29647aC, C7996l.f29562YB, Integer.valueOf(C7996l.f29604ZB), j.f23034e, new k(this.f23022i), bVarM1363a, bVarM1363a.getProtectDpiColorStrategy()));
                TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment11 = this.f23022i;
                entities.add(new C6305d(trackingProtectionProtectAgainstDpiFragment11, C7996l.f29732cC, C7996l.f29690bC, null, C11465a.f23023e, new b(trackingProtectionProtectAgainstDpiFragment11), bVarM1363a, bVarM1363a.getProtectDpiColorStrategy(), 4, null));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$g$b */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f23037e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22232a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6302a.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22232a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6308g(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
            super(1);
            this.f23019e = optionalHolder;
            this.f23020i = trackingProtectionProtectAgainstDpiFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22220a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f23019e, this.f23020i));
            linearRecycler.m8718q(b.f23037e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22220a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$h */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6309h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f23038e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23039i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f23040j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6309h(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, View view) {
            super(0);
            this.f23038e = optionalHolder;
            this.f23039i = trackingProtectionProtectAgainstDpiFragment;
            this.f23040j = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a = this.f23038e.m1363a();
            if (bVarM1363a == null || !bVarM1363a.getFullFunctionalityAvailable()) {
                Navigation2.m29032x(Navigation2.f32346a, this.f23040j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            } else {
                this.f23039i.m22187I().m5383o(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$i */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6310i extends Lambda implements InterfaceC10177a<Unit> {
        public C6310i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(TrackingProtectionProtectAgainstDpiFragment.this, C7990f.f28107x5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$j */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6311j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f23042e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6311j(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
            super(0);
            this.f23042e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a;
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a2 = this.f23042e.m1363a();
            return Boolean.valueOf(((bVarM1363a2 == null || bVarM1363a2.getTrackingProtectionEnabled()) && ((bVarM1363a = this.f23042e.m1363a()) == null || bVarM1363a.getFullFunctionalityAvailable())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$k */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6312k extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23043e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f23044i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23045j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$k$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f23046e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f23047i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23048j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, int i10, TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
                super(1);
                this.f23046e = str;
                this.f23047i = i10;
                this.f23048j = trackingProtectionProtectAgainstDpiFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m22236d(String str, int i10, final TrackingProtectionProtectAgainstDpiFragment this$0, View view, final Dialog dialog) {
                TextView textView;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                final ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(String.valueOf(i10));
                } else {
                    constructLEIT = null;
                }
                if (str != null && (textView = (TextView) view.findViewById(C7990f.f28105x3)) != null) {
                    Intrinsics3.m34264d(textView);
                    textView.setText(str);
                    textView.setVisibility(0);
                }
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                if (button != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: k2.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TrackingProtectionProtectAgainstDpiFragment.C6312k.a.m22237e(constructLEIT, this$0, dialog, view2);
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: e */
            public static final void m22237e(ConstructLEIT constructLEIT, TrackingProtectionProtectAgainstDpiFragment this$0, Dialog dialog, View view) {
                String trimmedText;
                Integer numM8974m;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null || (numM8974m = StringNumberConversions.m8974m(trimmedText)) == null) {
                    return;
                }
                this$0.m22187I().m5382n(numM8974m);
                dialog.dismiss();
                View view2 = this$0.getView();
                if (view2 == null) {
                    return;
                }
                ((Snack) ((Snack) new Snack(view2).m14362r(C7996l.f28890IB)).m14356k(-1)).m14369y();
            }

            /* JADX INFO: renamed from: c */
            public final void m22238c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final String str = this.f23046e;
                final int i10 = this.f23047i;
                final TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment = this.f23048j;
                customView.m1806a(new ViewConfiguration() { // from class: k2.f
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TrackingProtectionProtectAgainstDpiFragment.C6312k.a.m22236d(str, i10, trackingProtectionProtectAgainstDpiFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m22238c(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6312k(String str, int i10, TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment) {
            super(1);
            this.f23043e = str;
            this.f23044i = i10;
            this.f23045j = trackingProtectionProtectAgainstDpiFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22233a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28234Q, new a(this.f23043e, this.f23044i, this.f23045j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m22233a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$l */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6313l extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f23049e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6313l(String str) {
            super(0);
            this.f23049e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f23049e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6314m extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f23050e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6314m(Fragment fragment) {
            super(0);
            this.f23050e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f23050e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6315n extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23051e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6315n(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f23051e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f23051e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6316o extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f23052e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6316o(Lazy5 lazy5) {
            super(0);
            this.f23052e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f23052e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6317p extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f23053e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f23054i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6317p(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f23053e = interfaceC10177a;
            this.f23054i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f23053e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f23054i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TrackingProtectionProtectAgainstDpiFragment() {
        C6313l c6313l = new C6313l(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6315n(new C6314m(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(TrackingProtectionProtectAgainstDpiViewModel.class), new C6316o(lazy5M27661a), new C6317p(null, lazy5M27661a), c6313l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final TrackingProtectionProtectAgainstDpiViewModel m22187I() {
        return (TrackingProtectionProtectAgainstDpiViewModel) this.vm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final RecyclerAssistant m22188J(RecyclerView recyclerView, OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6308g(configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m22189K(View view, OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29394UB;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
        if (spannedFromHtml == null) {
            return;
        }
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, view.getContext().getText(C7996l.f30720zC), (InterfaceC10177a) new C6309h(optionalHolder, this, view), (InterfaceC10177a) new C6310i(), (InterfaceC10177a) new C6311j(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: L */
    public final void m22190L(int currentValue, String error, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Split Delay", null, sourceView, new C6312k(error, currentValue, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28374l2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        this.assistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m22187I().m5376g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RealTimeLiveData<OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b>> realTimeLiveDataM5375f = m22187I().m5375f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5375f.observe(viewLifecycleOwner, new C6307f(new C6306e(view, recyclerView, animationView)));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d */
    /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B_\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$d;", "LN4/B;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "", "title", "description", "note", "Lkotlin/Function1;", "LI2/a0$b;", "", "switchState", "Le7/E;", "onCheckChanged", "configuration", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;IILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LI2/a0$b;LX4/a;)V", "g", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6305d extends C1334B<C6305d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ TrackingProtectionProtectAgainstDpiFragment f23002h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f23003e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f23004i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Integer f23005j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f23006k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> f23007l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ TrackingProtectionProtectAgainstDpiViewModel.b f23008m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Function1<Boolean, Unit> f23009n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11464a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<Boolean, Unit> f23010e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11464a(Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f23010e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m22216a(boolean z9) {
                    this.f23010e.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22216a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, Integer num, ColorStrategy colorStrategy, Function1<? super TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> function1, TrackingProtectionProtectAgainstDpiViewModel.b bVar, Function1<? super Boolean, Unit> function2) {
                super(3);
                this.f23003e = i10;
                this.f23004i = i11;
                this.f23005j = num;
                this.f23006k = colorStrategy;
                this.f23007l = function1;
                this.f23008m = bVar;
                this.f23009n = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m22215a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                int i10 = this.f23003e;
                int i11 = this.f23004i;
                Integer num = this.f23005j;
                ColorStrategy colorStrategy = this.f23006k;
                Function1<TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> function1 = this.f23007l;
                TrackingProtectionProtectAgainstDpiViewModel.b bVar2 = this.f23008m;
                Function1<Boolean, Unit> function2 = this.f23009n;
                view.m24349v(i10, i11);
                if (num != null) {
                    view.setMiddleNote(num.intValue());
                } else {
                    view.setMiddleNote((String) null);
                }
                ViewColorStrategyExtensions.m13527h(view, colorStrategy);
                view.m24350w(function1.invoke(bVar2).booleanValue(), new C11464a(function2));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m22215a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$b */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$d;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6305d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f23011e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6305d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionProtectAgainstDpiFragment$d$c */
        /* JADX INFO: compiled from: TrackingProtectionProtectAgainstDpiFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$d;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionProtectAgainstDpiFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6305d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f23012e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f23012e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6305d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f23012e == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6305d(@StringRes TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, @StringRes int i10, @StringRes int i11, Integer num, Function1<? super TrackingProtectionProtectAgainstDpiViewModel.b, Boolean> switchState, Function1<? super Boolean, Unit> onCheckChanged, TrackingProtectionProtectAgainstDpiViewModel.b configuration, ColorStrategy colorStrategy) {
            super(C7991g.f28203K4, new a(i10, i11, num, colorStrategy, switchState, configuration, onCheckChanged), null, b.f23011e, new c(colorStrategy), false, 36, null);
            Intrinsics3.m34267g(switchState, "switchState");
            Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
            Intrinsics3.m34267g(configuration, "configuration");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f23002h = trackingProtectionProtectAgainstDpiFragment;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        public /* synthetic */ C6305d(TrackingProtectionProtectAgainstDpiFragment trackingProtectionProtectAgainstDpiFragment, int i10, int i11, Integer num, Function1 function1, Function1 function2, TrackingProtectionProtectAgainstDpiViewModel.b bVar, ColorStrategy colorStrategy, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(trackingProtectionProtectAgainstDpiFragment, i10, i11, (i12 & 4) != 0 ? null : num, function1, function2, bVar, colorStrategy);
        }
    }
}
