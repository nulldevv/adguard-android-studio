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
import com.adguard.android.management.filtering.ClientHelloSplitStrategy;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.Arrays;
import java.util.Iterator;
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
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p411m7.EnumEntries;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.ViewModelFactory;
import p554I2.TrackingProtectionClientHelloViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1336D;
import p557N4.C1387y;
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

/* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u000e*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00063"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "LP1/j;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/Z$b;", "configurationHolder", "LN4/Q;", "K", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/View;", "configuration", "Le7/E;", "L", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "strategy", "", "I", "(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Ljava/lang/String;", "LI2/Z;", "m", "Le7/g;", "J", "()LI2/Z;", "vm", "n", "LN4/Q;", "assistant", "LA2/b;", "o", "LA2/b;", "transitiveWarningHandler", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionClientHelloFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$a */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BI\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "", "title", "summary", "mainSwitchTitle", "", "switchState", "Lkotlin/Function1;", "Le7/E;", "onCheckChanged", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;IIIZLkotlin/jvm/functions/Function1;LX4/a;)V", "g", "Z", "j", "()Z", "h", "LX4/a;", IntegerTokenConverter.CONVERTER_KEY, "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6268a extends AbstractC1350S<C6268a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean switchState;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionClientHelloFragment f22836i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$a$a */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22837e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22838i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f22839j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f22840k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f22841l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f22842m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ TrackingProtectionClientHelloFragment f22843n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, int i12, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy, TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment) {
                super(3);
                this.f22837e = i10;
                this.f22838i = i11;
                this.f22839j = i12;
                this.f22840k = z9;
                this.f22841l = function1;
                this.f22842m = colorStrategy;
                this.f22843n = trackingProtectionClientHelloFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22135c(TrackingProtectionClientHelloFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m22136b(UniversalViewHolder.a bindViewHolder, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
                TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
                ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
                View viewFindViewById = view.findViewById(C7990f.f27993n1);
                final TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment = this.f22843n;
                viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: k2.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionClientHelloFragment.C6268a.a.m22135c(trackingProtectionClientHelloFragment, view2);
                    }
                });
                Context context = view.getContext();
                if (textView != null) {
                    textView.setText(context.getString(this.f22837e));
                }
                if (textView2 != null) {
                    textView2.setText(context.getString(this.f22838i));
                }
                if (constructITS != null) {
                    constructITS.setMiddleTitle(context.getString(this.f22839j));
                }
                if (constructITS != null) {
                    constructITS.m24350w(this.f22840k, this.f22841l);
                }
                if (constructITS != null) {
                    ViewColorStrategyExtensions.m13527h(constructITS, this.f22842m);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22136b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$a$b */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$a;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6268a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22844e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6268a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$a$c */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$a;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6268a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22845e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22846i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f22845e = z9;
                this.f22846i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6268a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22845e == it.getSwitchState() && this.f22846i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6268a(@StringRes TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, @StringRes int i10, @StringRes int i11, int i12, boolean z9, Function1<? super Boolean, Unit> onCheckChanged, ColorStrategy colorStrategy) {
            super(C7991g.f28197J4, new a(i10, i11, i12, z9, onCheckChanged, colorStrategy, trackingProtectionClientHelloFragment), null, b.f22844e, new c(z9, colorStrategy), false, 36, null);
            Intrinsics3.m34267g(onCheckChanged, "onCheckChanged");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22836i = trackingProtectionClientHelloFragment;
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;", "LN4/y;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "strategy", "", "selected", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;ZLX4/a;)V", "g", "Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6270c extends C1387y<C6270c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ClientHelloSplitStrategy strategy;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean selected;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TrackingProtectionClientHelloFragment f22861j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$a */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TrackingProtectionClientHelloFragment f22862e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ClientHelloSplitStrategy f22863i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22864j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f22865k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11460a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionClientHelloFragment f22866e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ClientHelloSplitStrategy f22867i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11460a(TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, ClientHelloSplitStrategy clientHelloSplitStrategy) {
                    super(1);
                    this.f22866e = trackingProtectionClientHelloFragment;
                    this.f22867i = clientHelloSplitStrategy;
                }

                /* JADX INFO: renamed from: a */
                public final void m22147a(boolean z9) {
                    this.f22866e.m22131J().m5353j(this.f22867i);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22147a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, ClientHelloSplitStrategy clientHelloSplitStrategy, boolean z9, ColorStrategy colorStrategy) {
                super(3);
                this.f22862e = trackingProtectionClientHelloFragment;
                this.f22863i = clientHelloSplitStrategy;
                this.f22864j = z9;
                this.f22865k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m22146a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                String strM22130I = this.f22862e.m22130I(this.f22863i);
                view.setMiddleTitle(strM22130I);
                view.setCompoundButtonTalkback(strM22130I);
                view.m24380v(this.f22864j, new C11460a(this.f22862e, this.f22863i));
                ViewColorStrategyExtensions.m13524e(view, this.f22865k);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m22146a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$b */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6270c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ClientHelloSplitStrategy f22868e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ClientHelloSplitStrategy clientHelloSplitStrategy) {
                super(1);
                this.f22868e = clientHelloSplitStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6270c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22868e == it.strategy);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$c$c */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6270c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22869e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22870i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f22869e = z9;
                this.f22870i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6270c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22869e == it.selected && this.f22870i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6270c(TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, ClientHelloSplitStrategy strategy, boolean z9, ColorStrategy colorStrategy) {
            super(new a(trackingProtectionClientHelloFragment, strategy, z9, colorStrategy), null, new b(strategy), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(strategy, "strategy");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22861j = trackingProtectionClientHelloFragment;
            this.strategy = strategy;
            this.selected = z9;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$d */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6271d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22871a;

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
            f22871a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$e */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/Z$b;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6272e extends Lambda implements Function1<OptionalHolder<TrackingProtectionClientHelloViewModel.b>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22873i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f22874j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnimationView f22875k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$e$a */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f22876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f22876e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f22876e;
                if (animationView != null) {
                    animationView.m24171e();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6272e(View view, RecyclerView recyclerView, AnimationView animationView) {
            super(1);
            this.f22873i = view;
            this.f22874j = recyclerView;
            this.f22875k = animationView;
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
        public final void m22150a(OptionalHolder<TrackingProtectionClientHelloViewModel.b> it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionClientHelloFragment.this.m22129L(this.f22873i, it);
            RecyclerAssistant recyclerAssistant = TrackingProtectionClientHelloFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment = TrackingProtectionClientHelloFragment.this;
            RecyclerView recyclerView = this.f22874j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            trackingProtectionClientHelloFragment.assistant = trackingProtectionClientHelloFragment.m22128K(recyclerView, it);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f22875k;
            animation.m29574o(new View[]{animationView}, true, new View[]{this.f22874j}, true, new a(animationView));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder) {
            m22150a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$f */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6273f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22877a;

        public C6273f(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22877a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22877a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22877a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6274g extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionClientHelloViewModel.b> f22878e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionClientHelloFragment f22879i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TrackingProtectionClientHelloViewModel.b> f22880e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionClientHelloFragment f22881i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11461a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionClientHelloFragment f22882e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11461a(TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment) {
                    super(1);
                    this.f22882e = trackingProtectionClientHelloFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22152a(boolean z9) {
                    this.f22882e.m22131J().m5352i(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22152a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$b */
            /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "size", "Le7/E;", "a", "(Ljava/lang/Integer;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Integer, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionClientHelloFragment f22883e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment) {
                    super(1);
                    this.f22883e = trackingProtectionClientHelloFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m22153a(Integer num) {
                    this.f22883e.m22131J().m5356m(num);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                    m22153a(num);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$a$c */
            /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class c {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f22884a;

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
                    f22884a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder, TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment) {
                super(1);
                this.f22880e = optionalHolder;
                this.f22881i = trackingProtectionClientHelloFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                TrackingProtectionClientHelloViewModel.b bVarM1363a = this.f22880e.m1363a();
                if (bVarM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f22881i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                entities.add(new C6268a(this.f22881i, C7996l.f29352TB, C7996l.f29310SB, C7996l.f29016LB, bVarM1363a.getClientHelloSplitFragmentEnabled(), new C11461a(this.f22881i), bVarM1363a.getClientHelloSplitColorStrategy()));
                EnumEntries<ClientHelloSplitStrategy> entries = ClientHelloSplitStrategy.getEntries();
                TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment = this.f22881i;
                Iterator<ClientHelloSplitStrategy> it = entries.iterator();
                while (it.hasNext()) {
                    ClientHelloSplitStrategy next = it.next();
                    entities.add(new C6270c(trackingProtectionClientHelloFragment, next, bVarM1363a.getClientHelloSplitStrategy() == next, bVarM1363a.getClientHelloSplitColorStrategy()));
                    if (bVarM1363a.getClientHelloSplitStrategy() == next) {
                        switch (c.f22884a[next.ordinal()]) {
                            case 1:
                            case 2:
                                entities.add(new C6269b(trackingProtectionClientHelloFragment, bVarM1363a.getClientHelloSplitFragmentSize(), bVarM1363a.m5363g(), new b(trackingProtectionClientHelloFragment)));
                                break;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$g$b */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f22885e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22154a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6268a.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6269b.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22154a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6274g(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder, TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment) {
            super(1);
            this.f22878e = optionalHolder;
            this.f22879i = trackingProtectionClientHelloFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22151a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f22878e, this.f22879i));
            linearRecycler.m8718q(b.f22885e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22151a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$h */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6275h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionClientHelloViewModel.b> f22886e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionClientHelloFragment f22887i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f22888j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6275h(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder, TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, View view) {
            super(0);
            this.f22886e = optionalHolder;
            this.f22887i = trackingProtectionClientHelloFragment;
            this.f22888j = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionClientHelloViewModel.b bVarM1363a = this.f22886e.m1363a();
            if (bVarM1363a == null || !bVarM1363a.getFullFunctionalityAvailable()) {
                Navigation2.m29032x(Navigation2.f32346a, this.f22888j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            } else {
                this.f22887i.m22131J().m5355l(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$i */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6276i extends Lambda implements InterfaceC10177a<Unit> {
        public C6276i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(TrackingProtectionClientHelloFragment.this, C7990f.f28107x5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$j */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6277j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionClientHelloViewModel.b> f22890e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6277j(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder) {
            super(0);
            this.f22890e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            TrackingProtectionClientHelloViewModel.b bVarM1363a;
            TrackingProtectionClientHelloViewModel.b bVarM1363a2 = this.f22890e.m1363a();
            return Boolean.valueOf(((bVarM1363a2 == null || bVarM1363a2.getTrackingProtectionEnabled()) && ((bVarM1363a = this.f22890e.m1363a()) == null || bVarM1363a.getFullFunctionalityAvailable())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$k */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6278k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionClientHelloViewModel.b> f22891e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionClientHelloFragment f22892i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f22893j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6278k(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder, TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, View view) {
            super(0);
            this.f22891e = optionalHolder;
            this.f22892i = trackingProtectionClientHelloFragment;
            this.f22893j = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TrackingProtectionClientHelloViewModel.b bVarM1363a = this.f22891e.m1363a();
            if (bVarM1363a == null || !bVarM1363a.getFullFunctionalityAvailable()) {
                Navigation2.m29032x(Navigation2.f32346a, this.f22893j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            } else {
                this.f22892i.m22131J().m5354k(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$l */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6279l extends Lambda implements InterfaceC10177a<Unit> {
        public C6279l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(TrackingProtectionClientHelloFragment.this, C7990f.f28118y5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$m */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6280m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionClientHelloViewModel.b> f22895e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6280m(OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder) {
            super(0);
            this.f22895e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            TrackingProtectionClientHelloViewModel.b bVarM1363a;
            TrackingProtectionClientHelloViewModel.b bVarM1363a2 = this.f22895e.m1363a();
            return Boolean.valueOf(((bVarM1363a2 == null || bVarM1363a2.getProtectFromDpiEnabled()) && ((bVarM1363a = this.f22895e.m1363a()) == null || bVarM1363a.getFullFunctionalityAvailable())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$n */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6281n extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22896e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6281n(String str) {
            super(0);
            this.f22896e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22896e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6282o extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22897e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6282o(Fragment fragment) {
            super(0);
            this.f22897e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22897e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6283p extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22898e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6283p(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22898e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22898e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6284q extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22899e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6284q(Lazy5 lazy5) {
            super(0);
            this.f22899e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22899e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6285r extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22900e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22901i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6285r(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22900e = interfaceC10177a;
            this.f22901i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22900e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22901i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TrackingProtectionClientHelloFragment() {
        C6281n c6281n = new C6281n(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6283p(new C6282o(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(TrackingProtectionClientHelloViewModel.class), new C6284q(lazy5M27661a), new C6285r(null, lazy5M27661a), c6281n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final RecyclerAssistant m22128K(RecyclerView recyclerView, OptionalHolder<TrackingProtectionClientHelloViewModel.b> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6274g(configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m22129L(View view, OptionalHolder<TrackingProtectionClientHelloViewModel.b> optionalHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29394UB;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30720zC), (InterfaceC10177a) new C6275h(optionalHolder, this, view), (InterfaceC10177a) new C6276i(), (InterfaceC10177a) new C6277j(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f29775dC;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, new TransitiveWarningBundle((CharSequence) (i11 != 0 ? HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63) : null), view.getContext().getText(C7996l.f30720zC), (InterfaceC10177a) new C6278k(optionalHolder, this, view), (InterfaceC10177a) new C6279l(), (InterfaceC10177a) new C6280m(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: I */
    public final String m22130I(ClientHelloSplitStrategy strategy) {
        int i10;
        switch (C6271d.f22871a[strategy.ordinal()]) {
            case 1:
                i10 = C7996l.f29268RB;
                break;
            case 2:
                i10 = C7996l.f29058MB;
                break;
            case 3:
                i10 = C7996l.f29226QB;
                break;
            case 4:
                i10 = C7996l.f29100NB;
                break;
            case 5:
                i10 = C7996l.f29142OB;
                break;
            case 6:
                i10 = C7996l.f29184PB;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return FragmentExtensions.m23996e(this, i10, new Object[0], null, 4, null);
    }

    /* JADX INFO: renamed from: J */
    public final TrackingProtectionClientHelloViewModel m22131J() {
        return (TrackingProtectionClientHelloViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28367k2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m22131J().m5348e();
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
        m22131J().m5350g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RealTimeLiveData<OptionalHolder<TrackingProtectionClientHelloViewModel.b>> realTimeLiveDataM5349f = m22131J().m5349f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5349f.observe(viewLifecycleOwner, new C6273f(new C6272e(view, recyclerView, animationView)));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b */
    /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$b;", "LN4/D;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "", "inputValue", "Landroid/util/Range;", "range", "Lkotlin/Function1;", "Le7/E;", "onTextChanged", "<init>", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;ILandroid/util/Range;Lkotlin/jvm/functions/Function1;)V", "g", "I", "h", "Landroid/util/Range;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6269b extends C1336D<C6269b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int inputValue;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public Range<Integer> range;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionClientHelloFragment f22849i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b$b */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$b;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6269b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22856e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6269b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b$c */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$b;", "Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6269b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22857e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f22857e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6269b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22857e == it.inputValue);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6269b(TrackingProtectionClientHelloFragment trackingProtectionClientHelloFragment, int i10, Range<Integer> range, Function1<? super Integer, Unit> onTextChanged) {
            super(C7991g.f28191I4, new a(i10, range, onTextChanged), null, b.f22856e, new c(i10), false, 36, null);
            Intrinsics3.m34267g(range, "range");
            Intrinsics3.m34267g(onTextChanged, "onTextChanged");
            this.f22849i = trackingProtectionClientHelloFragment;
            this.inputValue = i10;
            this.range = range;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b$a */
        /* JADX INFO: compiled from: TrackingProtectionClientHelloFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructLEIT, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22850e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Range<Integer> f22851i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Integer, Unit> f22852j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, Range<Integer> range, Function1<? super Integer, Unit> function1) {
                super(3);
                this.f22850e = i10;
                this.f22851i = range;
                this.f22852j = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m22140a(UniversalViewHolder.a bindViewHolder, ConstructLEIT view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setText(String.valueOf(this.f22850e));
                String string = view.getContext().getString(C7996l.f28974KB, this.f22851i.getLower(), this.f22851i.getUpper());
                Intrinsics3.m34266f(string, "getString(...)");
                view.setLabelText(string);
                view.mo23417k(new C11459a(view, this.f22852j, this.f22851i));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructLEIT constructLEIT, RecyclerAdapter.b bVar) {
                m22140a(aVar, constructLEIT, bVar);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.tracking_protection.TrackingProtectionClientHelloFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: InputExtensions.kt */
            @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/protection/tracking_protection/TrackingProtectionClientHelloFragment$b$a$a", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11459a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f22853e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Function1 f22854i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Range f22855j;

                public C11459a(ConstructLEIT constructLEIT, Function1 function1, Range range) {
                    this.f22853e = constructLEIT;
                    this.f22854i = function1;
                    this.f22855j = range;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                    Integer numM8974m;
                    String trimmedText = this.f22853e.getTrimmedText();
                    Integer num = null;
                    if (trimmedText != null && (numM8974m = StringNumberConversions.m8974m(trimmedText)) != null) {
                        if (this.f22855j.contains(Integer.valueOf(numM8974m.intValue()))) {
                            num = numM8974m;
                        }
                    }
                    this.f22854i.invoke(num);
                    ConstructLEIT constructLEIT = this.f22853e;
                    if (num != null) {
                        constructLEIT.m24364v();
                        return;
                    }
                    String string = constructLEIT.getContext().getString(C7996l.f28932JB, this.f22855j.getLower(), this.f22855j.getUpper());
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
