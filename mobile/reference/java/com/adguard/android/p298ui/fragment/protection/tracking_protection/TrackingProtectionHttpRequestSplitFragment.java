package com.adguard.android.p298ui.fragment.protection.tracking_protection;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.StringRes;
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
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.OptionalHolder;
import p139N8.StringNumberConversions;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p554I2.TrackingProtectionProtectAgainstDpiViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1336D;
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

/* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/a0$b;", "configurationHolder", "LN4/Q;", "I", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/View;", "configuration", "Le7/E;", "J", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "LI2/a0;", "m", "Le7/g;", "H", "()LI2/a0;", "vm", "n", "LN4/Q;", "assistant", "LA2/b;", "o", "LA2/b;", "transitiveWarningHandler", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionHttpRequestSplitFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BI\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "", "title", "summary", "mainSwitchTitle", "", "switchState", "Lkotlin/Function1;", "Le7/E;", "onCheckChanged", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;IIIZLkotlin/jvm/functions/Function1;LX4/a;)V", "g", "Z", "j", "()Z", "h", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6286a extends AbstractC1350S<C6286a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean switchState;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22907i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$a */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22908e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22909i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f22910j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f22911k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f22912l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f22913m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22914n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, int i12, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy, TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment) {
                super(3);
                this.f22908e = i10;
                this.f22909i = i11;
                this.f22910j = i12;
                this.f22911k = z9;
                this.f22912l = function1;
                this.f22913m = colorStrategy;
                this.f22914n = trackingProtectionHttpRequestSplitFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22167c(TrackingProtectionHttpRequestSplitFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m22168b(UniversalViewHolder.a bindViewHolder, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
                TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
                ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
                View viewFindViewById = view.findViewById(C7990f.f27993n1);
                final TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment = this.f22914n;
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: k2.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionHttpRequestSplitFragment.C6286a.a.m22167c(trackingProtectionHttpRequestSplitFragment, view2);
                    }
                });
                Context context = view.getContext();
                if (textView != null) {
                    textView.setText(context.getString(this.f22908e));
                }
                if (textView2 != null) {
                    textView2.setText(context.getString(this.f22909i));
                }
                if (constructITS != null) {
                    constructITS.setMiddleTitle(context.getString(this.f22910j));
                }
                if (constructITS != null) {
                    constructITS.m24350w(this.f22911k, this.f22912l);
                }
                if (constructITS != null) {
                    ViewColorStrategyExtensions.m13527h(constructITS, this.f22913m);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22168b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$b */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6286a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22915e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6286a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$a$c */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6286a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22916e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22917i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f22916e = z9;
                this.f22917i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6286a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22916e == it.getSwitchState() && this.f22917i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6286a(@StringRes TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment, @StringRes int i10, @StringRes int i11, int i12, boolean z9, Function1<? super Boolean, Unit> onCheckChanged, ColorStrategy colorStrategy) {
            super(C7991g.f28197J4, new a(i10, i11, i12, z9, onCheckChanged, colorStrategy, trackingProtectionHttpRequestSplitFragment), null, b.f22915e, new c(z9, colorStrategy), false, 36, null);
            Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22907i = trackingProtectionHttpRequestSplitFragment;
            this.switchState = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getSwitchState() {
            return this.switchState;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$c */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/a0$b;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6288c extends Lambda implements Function1<OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22930i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f22931j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnimationView f22932k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$c$a */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f22933e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f22933e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f22933e;
                if (animationView != null) {
                    animationView.m24171e();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6288c(View view, RecyclerView recyclerView, AnimationView animationView) {
            super(1);
            this.f22930i = view;
            this.f22931j = recyclerView;
            this.f22932k = animationView;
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
        public final void m22175a(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionHttpRequestSplitFragment.this.m22162J(this.f22930i, it);
            RecyclerAssistant recyclerAssistant = TrackingProtectionHttpRequestSplitFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment = TrackingProtectionHttpRequestSplitFragment.this;
            RecyclerView recyclerView = this.f22931j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            trackingProtectionHttpRequestSplitFragment.assistant = trackingProtectionHttpRequestSplitFragment.m22161I(recyclerView, it);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f22932k;
            animation.m29574o(new View[]{animationView}, true, new View[]{this.f22931j}, true, new a(animationView));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
            m22175a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$d */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6289d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22934a;

        public C6289d(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22934a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22934a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22934a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$e */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6290e extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f22935e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22936i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$e$a */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f22937e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22938i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11463a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22939e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11463a(TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment) {
                    super(1);
                    this.f22939e = trackingProtectionHttpRequestSplitFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22177a(boolean z9) {
                    this.f22939e.m22163H().m5379k(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22177a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$e$a$b */
            /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "size", "Le7/E;", "a", "(Ljava/lang/Integer;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Integer, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22940e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment) {
                    super(1);
                    this.f22940e = trackingProtectionHttpRequestSplitFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22178a(Integer num) {
                    this.f22940e.m22163H().m5384p(num);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    m22178a(num);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment) {
                super(1);
                this.f22937e = optionalHolder;
                this.f22938i = trackingProtectionHttpRequestSplitFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a = this.f22937e.m1363a();
                if (bVarM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f22938i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment = this.f22938i;
                int i10 = C7996l.f30376rC;
                entities.add(new C6286a(trackingProtectionHttpRequestSplitFragment, i10, C7996l.f30333qC, i10, bVarM1363a.getHttpSplitFragmentEnabled(), new C11463a(this.f22938i), bVarM1363a.getProtectDpiColorStrategy()));
                entities.add(new C6287b(this.f22938i, bVarM1363a.getHttpSplitFragmentSize(), bVarM1363a.m5395k(), new b(this.f22938i)));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$e$b */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f22941e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22179a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6286a.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22179a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6290e(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment) {
            super(1);
            this.f22935e = optionalHolder;
            this.f22936i = trackingProtectionHttpRequestSplitFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22176a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f22935e, this.f22936i));
            linearRecycler.m8718q(b.f22941e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22176a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$f */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6291f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f22942e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22943i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f22944j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6291f(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment, View view) {
            super(0);
            this.f22942e = optionalHolder;
            this.f22943i = trackingProtectionHttpRequestSplitFragment;
            this.f22944j = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a = this.f22942e.m1363a();
            if (bVarM1363a == null || !bVarM1363a.getFullFunctionalityAvailable()) {
                Navigation2.m29032x(Navigation2.f32346a, this.f22944j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            } else {
                this.f22943i.m22163H().m5383o(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$g */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6292g extends Lambda implements InterfaceC10177a<Unit> {
        public C6292g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(TrackingProtectionHttpRequestSplitFragment.this, C7990f.f28107x5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$h */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6293h extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f22946e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6293h(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
            super(0);
            this.f22946e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a;
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a2 = this.f22946e.m1363a();
            return Boolean.valueOf(((bVarM1363a2 == null || bVarM1363a2.getTrackingProtectionEnabled()) && ((bVarM1363a = this.f22946e.m1363a()) == null || bVarM1363a.getFullFunctionalityAvailable())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$i */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6294i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f22947e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22948i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f22949j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6294i(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder, TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment, View view) {
            super(0);
            this.f22947e = optionalHolder;
            this.f22948i = trackingProtectionHttpRequestSplitFragment;
            this.f22949j = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a = this.f22947e.m1363a();
            if (bVarM1363a == null || !bVarM1363a.getFullFunctionalityAvailable()) {
                Navigation2.m29032x(Navigation2.f32346a, this.f22949j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            } else {
                this.f22948i.m22163H().m5381m(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$j */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6295j extends Lambda implements InterfaceC10177a<Unit> {
        public C6295j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(TrackingProtectionHttpRequestSplitFragment.this, C7990f.f28118y5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$k */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6296k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> f22951e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6296k(OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
            super(0);
            this.f22951e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a;
            TrackingProtectionProtectAgainstDpiViewModel.b bVarM1363a2 = this.f22951e.m1363a();
            return Boolean.valueOf(((bVarM1363a2 == null || bVarM1363a2.getProtectFromDpi()) && ((bVarM1363a = this.f22951e.m1363a()) == null || bVarM1363a.getFullFunctionalityAvailable())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$l */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6297l extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22952e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6297l(String str) {
            super(0);
            this.f22952e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22952e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6298m extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22953e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6298m(Fragment fragment) {
            super(0);
            this.f22953e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22953e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6299n extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22954e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6299n(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22954e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22954e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6300o extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22955e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6300o(Lazy5 lazy5) {
            super(0);
            this.f22955e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22955e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6301p extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22956e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22957i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6301p(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22956e = interfaceC10177a;
            this.f22957i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22956e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22957i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TrackingProtectionHttpRequestSplitFragment() {
        C6297l c6297l = new C6297l(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6299n(new C6298m(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(TrackingProtectionProtectAgainstDpiViewModel.class), new C6300o(lazy5M27661a), new C6301p(null, lazy5M27661a), c6297l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final RecyclerAssistant m22161I(RecyclerView recyclerView, OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6290e(configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final void m22162J(View view, OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b> optionalHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29394UB;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30720zC), (InterfaceC10177a) new C6291f(optionalHolder, this, view), (InterfaceC10177a) new C6292g(), (InterfaceC10177a) new C6293h(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f29775dC;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, new TransitiveWarningBundle((CharSequence) (i11 != 0 ? HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63) : null), view.getContext().getText(C7996l.f30720zC), (InterfaceC10177a) new C6294i(optionalHolder, this, view), (InterfaceC10177a) new C6295j(), (InterfaceC10177a) new C6296k(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: H */
    public final TrackingProtectionProtectAgainstDpiViewModel m22163H() {
        return (TrackingProtectionProtectAgainstDpiViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28381m2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m22163H().m5374e();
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
        m22163H().m5376g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RealTimeLiveData<OptionalHolder<TrackingProtectionProtectAgainstDpiViewModel.b>> realTimeLiveDataM5375f = m22163H().m5375f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5375f.observe(viewLifecycleOwner, new C6289d(new C6288c(view, recyclerView, animationView)));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b */
    /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;", "LN4/D;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "", "inputValue", "Landroid/util/Range;", "range", "Lkotlin/Function1;", "Le7/E;", "onTextChanged", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;ILandroid/util/Range;Lkotlin/jvm/functions/Function1;)V", "g", "I", "h", "Landroid/util/Range;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6287b extends C1336D<C6287b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int inputValue;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public Range<Integer> range;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionHttpRequestSplitFragment f22920i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$b */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6287b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22927e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6287b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$c */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6287b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22928e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f22928e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6287b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22928e == it.inputValue);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6287b(TrackingProtectionHttpRequestSplitFragment trackingProtectionHttpRequestSplitFragment, int i10, Range<Integer> range, Function1<? super Integer, Unit> onTextChanged) {
            super(C7991g.f28209L4, new a(i10, range, onTextChanged), null, b.f22927e, new c(i10), false, 36, null);
            Intrinsics3.m34267g(range, "range");
            Intrinsics3.m34267g(onTextChanged, "onTextChanged");
            this.f22920i = trackingProtectionHttpRequestSplitFragment;
            this.inputValue = i10;
            this.range = range;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$a */
        /* JADX INFO: compiled from: TrackingProtectionHttpRequestSplitFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructLEIT, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22921e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Range<Integer> f22922i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Integer, Unit> f22923j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, Range<Integer> range, Function1<? super Integer, Unit> function1) {
                super(3);
                this.f22921e = i10;
                this.f22922i = range;
                this.f22923j = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m22172a(UniversalViewHolder.a bindViewHolder, ConstructLEIT view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setText(String.valueOf(this.f22921e));
                String string = view.getContext().getString(C7996l.f29520XB, this.f22922i.getLower(), this.f22922i.getUpper());
                Intrinsics3.m34266f(string, "getString(...)");
                view.setLabelText(string);
                view.mo23417k(new C11462a(view, this.f22923j, this.f22922i));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructLEIT constructLEIT, RecyclerAdapter.b bVar) {
                m22172a(aVar, constructLEIT, bVar);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionHttpRequestSplitFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: InputExtensions.kt */
            @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionHttpRequestSplitFragment$b$a$a", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11462a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f22924e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Function1 f22925i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Range f22926j;

                public C11462a(ConstructLEIT constructLEIT, Function1 function1, Range range) {
                    this.f22924e = constructLEIT;
                    this.f22925i = function1;
                    this.f22926j = range;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                    Integer numM8974m;
                    String trimmedText = this.f22924e.getTrimmedText();
                    Integer num = null;
                    if (trimmedText != null && (numM8974m = StringNumberConversions.m8974m(trimmedText)) != null) {
                        if (this.f22926j.contains(Integer.valueOf(numM8974m.intValue()))) {
                            num = numM8974m;
                        }
                    }
                    this.f22925i.invoke(num);
                    ConstructLEIT constructLEIT = this.f22924e;
                    if (num != null) {
                        constructLEIT.m24364v();
                        return;
                    }
                    String string = constructLEIT.getContext().getString(C7996l.f29818eC, this.f22926j.getLower(), this.f22926j.getUpper());
                    Intrinsics3.m34266f(string, "getString(...)");
                    constructLEIT.m24368z(string, 1);
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            }
        }
    }
}
