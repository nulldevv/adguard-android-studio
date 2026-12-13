package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.AppsManagementFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDSIIIII;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p046E5.Icon;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p145O4.PrimaryTransformStrategy;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7994j;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.AppExtensions;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p348h.AppsProvider;
import p354h5.Animation;
import p367i7.Comparisons;
import p407m3.Threading;
import p442p5.EndImage;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.ThirdBottomImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p488t7.InterfaceC10192p;
import p506v3.DI;
import p506v3.FragmentExtensions3;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.AppsManagementViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1380r;
import p557N4.C1384v;
import p557N4.CustomSettingsHandler;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RVFastScroller;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppsManagementFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 J2\u00020\u0001:\u0006stuvwxB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0011J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0011J%\u0010\u001c\u001a\u00020\u001b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001b\u0010&\u001a\u00060%R\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00060(R\u00020\u00002\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0012H\u0003¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0012H\u0003¢\u0006\u0004\b.\u0010-J\u0017\u0010/\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0012H\u0003¢\u0006\u0004\b/\u0010-J\u0017\u00100\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0012H\u0003¢\u0006\u0004\b0\u0010-J\u0017\u00101\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u0012H\u0003¢\u0006\u0004\b1\u0010-JM\u00109\u001a\u00020\t2\u0006\u0010\u0005\u001a\u0002022\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u0012032\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u0010:J-\u0010A\u001a\u0004\u0018\u00010\u00042\u0006\u0010<\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010=2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ!\u0010C\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\tH\u0016¢\u0006\u0004\bH\u0010\u0003J\u000f\u0010I\u001a\u00020\tH\u0016¢\u0006\u0004\bI\u0010\u0003J\u000f\u0010J\u001a\u00020\u0012H\u0016¢\u0006\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR'\u0010X\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020T0R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010N\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010N\u001a\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010f\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006y"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "view", "LC5/b;", "LI2/k$e;", "configuration", "Le7/E;", "A0", "(Landroid/view/View;LC5/b;)V", "option", "holder", "x0", "sourceView", "B0", "(Landroid/view/View;)V", "", "fullFunctionalityAvailable", "v0", "(ZLandroid/view/View;)V", "t0", "w0", "u0", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LN4/Q;", "z0", "(LC5/b;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;", "", "uid", "q0", "(I)V", "s0", "LI2/k$c;", "groupToShow", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;", "k0", "(LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "l0", "(LI2/k$c;)Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "enabled", "g0", "(Z)I", "f0", "i0", "j0", "h0", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "LC5/a;", "checkedHolder", "adBlockingEnabled", "httpsFilteringEnabled", "proxyEnabled", "firewallEnabled", "e0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LC5/a;IZZZZ)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "m0", "()Lz/e;", "onDestroyView", "onPause", "v", "()Z", "LI2/k;", "m", "Le7/g;", "p0", "()LI2/k;", "vm", "Lx5/n;", "", "LE5/b;", "n", "n0", "()Lx5/n;", "iconCache", "Lm3/N;", "o", "o0", "()Lm3/N;", "threading", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "q", "Landroidx/recyclerview/widget/RecyclerView;", "r", "LN4/Q;", "recyclerAssistant", "LA2/b;", "s", "LA2/b;", "transitiveWarningHandler", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "t", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "onDestinationChangedListener", "Lg5/q;", "u", "Lg5/q;", "softInputModeAssistant", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppsManagementFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: w */
    public static final Logger2 f17894w = LoggerFactory.f756a.m1215b(Reflection.m34216b(AppsManagementFragment.class));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final NavController.OnDestinationChangedListener onDestinationChangedListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$A */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5103A extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17904e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17905i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5103A(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17904e = interfaceC10177a;
            this.f17905i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17904e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17905i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\t\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b\u001b\u0010)R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b&\u0010)R\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b\"\u0010)R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;", "LN4/r;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/a;", "", "checkedHolder", "LX4/a;", "iconColorStrategy", "trafficRoutingEnabled", "adBlockingEnabled", "httpsFilteringEnabled", "proxyEnabled", "firewallEnabled", "summary", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/a;LX4/a;ZZZZZLjava/lang/Integer;)V", "g", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "h", "o", IntegerTokenConverter.CONVERTER_KEY, "I", "r", "()I", "j", "LC5/a;", "()LC5/a;", "k", "LX4/a;", "m", "()LX4/a;", "l", "Z", "q", "()Z", "p", "Ljava/lang/Integer;", "getSummary", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5104a extends C1380r<C5104a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> checkedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy iconColorStrategy;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final boolean proxyEnabled;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final Integer summary;

        /* JADX INFO: renamed from: r */
        public final /* synthetic */ AppsManagementFragment f17917r;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDSIIIII, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17918e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Integer f17919i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppsManagementFragment f17920j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f17921k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f17922l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Holder<Boolean> f17923m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ int f17924n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ boolean f17925o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ boolean f17926p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ boolean f17927q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ boolean f17928r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Integer num, AppsManagementFragment appsManagementFragment, String str2, ColorStrategy colorStrategy, Holder<Boolean> holder, int i10, boolean z9, boolean z10, boolean z11, boolean z12) {
                super(3);
                this.f17918e = str;
                this.f17919i = num;
                this.f17920j = appsManagementFragment;
                this.f17921k = str2;
                this.f17922l = colorStrategy;
                this.f17923m = holder;
                this.f17924n = i10;
                this.f17925o = z9;
                this.f17926p = z10;
                this.f17927q = z11;
                this.f17928r = z12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18894c(AppsManagementFragment this$0, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m18875q0(i10);
                this$0.m18876s0();
            }

            /* JADX INFO: renamed from: b */
            public final void m18895b(UniversalViewHolder.a aVar, ConstructITDSIIIII view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f17918e);
                Integer num = this.f17919i;
                if (num != null) {
                    view.setMiddleSummary(num.intValue());
                    view.setMiddleSummaryColorByAttr(C7986b.f27271E);
                } else {
                    view.setMiddleSummary((String) null);
                }
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f17920j.m18861n0(), this.f17921k, this.f17922l), false, 2, null);
                this.f17920j.m18865e0(view, this.f17923m, this.f17924n, this.f17925o, this.f17926p, this.f17927q, this.f17928r);
                final AppsManagementFragment appsManagementFragment = this.f17920j;
                final int i10 = this.f17924n;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.D
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppsManagementFragment.C5104a.a.m18894c(appsManagementFragment, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDSIIIII constructITDSIIIII, RecyclerAdapter.b bVar) {
                m18895b(aVar, constructITDSIIIII, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5104a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f17929e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17930i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f17931j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f17932k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f17933l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f17934m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ boolean f17935n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ boolean f17936o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ boolean f17937p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ boolean f17938q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ boolean f17939r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ Integer f17940s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsManagementFragment appsManagementFragment, String str, String str2, int i10, Holder<Boolean> holder, ColorStrategy colorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, Integer num) {
                super(0);
                this.f17929e = appsManagementFragment;
                this.f17930i = str;
                this.f17931j = str2;
                this.f17932k = i10;
                this.f17933l = holder;
                this.f17934m = colorStrategy;
                this.f17935n = z9;
                this.f17936o = z10;
                this.f17937p = z11;
                this.f17938q = z12;
                this.f17939r = z13;
                this.f17940s = num;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5104a invoke() {
                return new C5104a(this.f17929e, this.f17930i, this.f17931j, this.f17932k, new Holder(this.f17933l.m1361a()), this.f17934m, this.f17935n, this.f17936o, this.f17937p, this.f17938q, this.f17939r, this.f17940s);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5104a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17941e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f17941e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5104a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f17941e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$a$d */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5104a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17942e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f17943i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f17944j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f17945k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f17946l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ boolean f17947m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ boolean f17948n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ boolean f17949o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ boolean f17950p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, int i10, Holder<Boolean> holder, ColorStrategy colorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
                super(1);
                this.f17942e = str;
                this.f17943i = i10;
                this.f17944j = holder;
                this.f17945k = colorStrategy;
                this.f17946l = z9;
                this.f17947m = z10;
                this.f17948n = z11;
                this.f17949o = z12;
                this.f17950p = z13;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5104a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f17942e, it.getName()) && this.f17943i == it.getUid() && this.f17944j.m1361a().booleanValue() == it.m18884j().m1361a().booleanValue() && this.f17945k == it.getIconColorStrategy() && this.f17946l == it.getTrafficRoutingEnabled() && this.f17947m == it.getAdBlockingEnabled() && this.f17948n == it.getHttpsFilteringEnabled() && this.f17949o == it.getProxyEnabled() && this.f17950p == it.getFirewallEnabled());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5104a(AppsManagementFragment appsManagementFragment, String name, String packageName, int i10, Holder<Boolean> checkedHolder, ColorStrategy iconColorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, @StringRes boolean z13, Integer num) {
            super(new a(name, num, appsManagementFragment, packageName, iconColorStrategy, checkedHolder, i10, z10, z11, z12, z13), new b(appsManagementFragment, name, packageName, i10, checkedHolder, iconColorStrategy, z9, z10, z11, z12, z13, num), new c(packageName), new d(name, i10, checkedHolder, iconColorStrategy, z9, z10, z11, z12, z13), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(checkedHolder, "checkedHolder");
            Intrinsics3.m34267g(iconColorStrategy, "iconColorStrategy");
            this.f17917r = appsManagementFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.checkedHolder = checkedHolder;
            this.iconColorStrategy = iconColorStrategy;
            this.trafficRoutingEnabled = z9;
            this.adBlockingEnabled = z10;
            this.httpsFilteringEnabled = z11;
            this.proxyEnabled = z12;
            this.firewallEnabled = z13;
            this.summary = num;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m18884j() {
            return this.checkedHolder;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final ColorStrategy getIconColorStrategy() {
            return this.iconColorStrategy;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getProxyEnabled() {
            return this.proxyEnabled;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u007f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\f\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001fR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\"\u0010*R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b$\u0010.\u001a\u0004\b \u00100R\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b(\u00100R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010.\u001a\u0004\b1\u00100R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b&\u00100R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\b3\u00104¨\u00065"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;", "LN4/r;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "", "uid", "", Action.NAME_ATTRIBUTE, "summaryText", "", "packageNames", "firstPackageName", "LC5/a;", "", "checkedHolder", "LX4/a;", "iconColorStrategy", "trafficRoutingEnabled", "adBlockingEnabled", "httpsFilteringEnabled", "proxyEnabled", "firewallEnabled", "note", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LC5/a;LX4/a;ZZZZZLjava/lang/Integer;)V", "g", "I", "s", "()I", "h", "Ljava/lang/String;", "n", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "q", "j", "Ljava/util/List;", "o", "()Ljava/util/List;", "k", "getFirstPackageName", "l", "LC5/a;", "()LC5/a;", "m", "LX4/a;", "()LX4/a;", "Z", "r", "()Z", "p", "Ljava/lang/Integer;", "getNote", "()Ljava/lang/Integer;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5105b extends C1380r<C5105b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String summaryText;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<String> packageNames;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final String firstPackageName;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Holder<Boolean> checkedHolder;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final ColorStrategy iconColorStrategy;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final boolean httpsFilteringEnabled;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final boolean proxyEnabled;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final boolean firewallEnabled;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public final Integer note;

        /* JADX INFO: renamed from: t */
        public final /* synthetic */ AppsManagementFragment f17964t;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDSIIIII, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17965e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17966i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Integer f17967j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AppsManagementFragment f17968k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f17969l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f17970m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Holder<Boolean> f17971n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ int f17972o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ boolean f17973p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ boolean f17974q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ boolean f17975r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ boolean f17976s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, Integer num, AppsManagementFragment appsManagementFragment, String str3, ColorStrategy colorStrategy, Holder<Boolean> holder, int i10, boolean z9, boolean z10, boolean z11, boolean z12) {
                super(3);
                this.f17965e = str;
                this.f17966i = str2;
                this.f17967j = num;
                this.f17968k = appsManagementFragment;
                this.f17969l = str3;
                this.f17970m = colorStrategy;
                this.f17971n = holder;
                this.f17972o = i10;
                this.f17973p = z9;
                this.f17974q = z10;
                this.f17975r = z11;
                this.f17976s = z12;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m18911c(AppsManagementFragment this$0, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m18875q0(i10);
                this$0.m18876s0();
            }

            /* JADX INFO: renamed from: b */
            public final void m18912b(UniversalViewHolder.a aVar, ConstructITDSIIIII view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f17965e);
                view.setMiddleSummary(this.f17966i);
                Integer num = this.f17967j;
                if (num != null) {
                    view.setMiddleNote(num.intValue());
                    view.setMiddleNoteColorByAttr(C7986b.f27271E);
                } else {
                    view.setMiddleNote((String) null);
                }
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f17968k.m18861n0(), this.f17969l, this.f17970m), false, 2, null);
                this.f17968k.m18865e0(view, this.f17971n, this.f17972o, this.f17973p, this.f17974q, this.f17975r, this.f17976s);
                final AppsManagementFragment appsManagementFragment = this.f17968k;
                final int i10 = this.f17972o;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.E
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppsManagementFragment.C5105b.a.m18911c(appsManagementFragment, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDSIIIII constructITDSIIIII, RecyclerAdapter.b bVar) {
                m18912b(aVar, constructITDSIIIII, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5105b> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f17977e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f17978i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f17979j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f17980k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ List<String> f17981l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f17982m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Holder<Boolean> f17983n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ ColorStrategy f17984o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ boolean f17985p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ boolean f17986q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ boolean f17987r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ boolean f17988s;

            /* JADX INFO: renamed from: t */
            public final /* synthetic */ boolean f17989t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ Integer f17990u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsManagementFragment appsManagementFragment, int i10, String str, String str2, List<String> list, String str3, Holder<Boolean> holder, ColorStrategy colorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, Integer num) {
                super(0);
                this.f17977e = appsManagementFragment;
                this.f17978i = i10;
                this.f17979j = str;
                this.f17980k = str2;
                this.f17981l = list;
                this.f17982m = str3;
                this.f17983n = holder;
                this.f17984o = colorStrategy;
                this.f17985p = z9;
                this.f17986q = z10;
                this.f17987r = z11;
                this.f17988s = z12;
                this.f17989t = z13;
                this.f17990u = num;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5105b invoke() {
                return new C5105b(this.f17977e, this.f17978i, this.f17979j, this.f17980k, this.f17981l, this.f17982m, new Holder(this.f17983n.m1361a()), this.f17984o, this.f17985p, this.f17986q, this.f17987r, this.f17988s, this.f17989t, this.f17990u);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5105b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f17991e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f17991e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5105b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f17991e == it.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$b$d */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5105b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f17992e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f17993i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f17994j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f17995k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f17996l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ boolean f17997m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ boolean f17998n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ boolean f17999o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ boolean f18000p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, String str2, Holder<Boolean> holder, ColorStrategy colorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
                super(1);
                this.f17992e = str;
                this.f17993i = str2;
                this.f17994j = holder;
                this.f17995k = colorStrategy;
                this.f17996l = z9;
                this.f17997m = z10;
                this.f17998n = z11;
                this.f17999o = z12;
                this.f18000p = z13;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5105b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f17992e, it.getName()) && Intrinsics3.m34262b(this.f17993i, it.getSummaryText()) && this.f17994j.m1361a().booleanValue() == it.m18900j().m1361a().booleanValue() && this.f17995k == it.getIconColorStrategy() && this.f17996l == it.getTrafficRoutingEnabled() && this.f17997m == it.getAdBlockingEnabled() && this.f17998n == it.getHttpsFilteringEnabled() && this.f17999o == it.getProxyEnabled() && this.f18000p == it.getFirewallEnabled());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5105b(AppsManagementFragment appsManagementFragment, int i10, String name, String summaryText, List<String> packageNames, String firstPackageName, Holder<Boolean> checkedHolder, ColorStrategy iconColorStrategy, boolean z9, boolean z10, boolean z11, boolean z12, @StringRes boolean z13, Integer num) {
            super(new a(name, summaryText, num, appsManagementFragment, firstPackageName, iconColorStrategy, checkedHolder, i10, z10, z11, z12, z13), new b(appsManagementFragment, i10, name, summaryText, packageNames, firstPackageName, checkedHolder, iconColorStrategy, z9, z10, z11, z12, z13, num), new c(i10), new d(name, summaryText, checkedHolder, iconColorStrategy, z9, z10, z11, z12, z13), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(summaryText, "summaryText");
            Intrinsics3.m34267g(packageNames, "packageNames");
            Intrinsics3.m34267g(firstPackageName, "firstPackageName");
            Intrinsics3.m34267g(checkedHolder, "checkedHolder");
            Intrinsics3.m34267g(iconColorStrategy, "iconColorStrategy");
            this.f17964t = appsManagementFragment;
            this.uid = i10;
            this.name = name;
            this.summaryText = summaryText;
            this.packageNames = packageNames;
            this.firstPackageName = firstPackageName;
            this.checkedHolder = checkedHolder;
            this.iconColorStrategy = iconColorStrategy;
            this.trafficRoutingEnabled = z9;
            this.adBlockingEnabled = z10;
            this.httpsFilteringEnabled = z11;
            this.proxyEnabled = z12;
            this.firewallEnabled = z13;
            this.note = num;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m18900j() {
            return this.checkedHolder;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getFirewallEnabled() {
            return this.firewallEnabled;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final boolean getHttpsFilteringEnabled() {
            return this.httpsFilteringEnabled;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final ColorStrategy getIconColorStrategy() {
            return this.iconColorStrategy;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o */
        public final List<String> m18905o() {
            return this.packageNames;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getProxyEnabled() {
            return this.proxyEnabled;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final String getSummaryText() {
            return this.summaryText;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final boolean getTrafficRoutingEnabled() {
            return this.trafficRoutingEnabled;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/b;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "appGroupHolder", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;)V", "g", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "h", IntegerTokenConverter.CONVERTER_KEY, "I", "getUid", "()I", "j", "LC5/b;", "getAppGroupHolder", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5107d extends C1384v<C5107d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<C5109f> appGroupHolder;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AppsManagementFragment f18005k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18006e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18007i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f18008j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, AppsManagementFragment appsManagementFragment, String str2) {
                super(3);
                this.f18006e = str;
                this.f18007i = appsManagementFragment;
                this.f18008j = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m18917a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f18006e);
                Icon icon = (Icon) this.f18007i.m18861n0().m39907i(this.f18008j);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
                view.setClickable(false);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18917a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5107d> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18009e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f18010i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f18011j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f18012k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<C5109f> f18013l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsManagementFragment appsManagementFragment, String str, String str2, int i10, OptionalHolder<C5109f> optionalHolder) {
                super(0);
                this.f18009e = appsManagementFragment;
                this.f18010i = str;
                this.f18011j = str2;
                this.f18012k = i10;
                this.f18013l = optionalHolder;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5107d invoke() {
                return new C5107d(this.f18009e, this.f18010i, this.f18011j, this.f18012k, new OptionalHolder(this.f18013l.m1363a()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$d$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5107d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18014e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f18014e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5107d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f18014e, it.getPackageName()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5107d(AppsManagementFragment appsManagementFragment, String name, String packageName, int i10, OptionalHolder<C5109f> appGroupHolder) {
            super(new a(name, appsManagementFragment, packageName), new b(appsManagementFragment, name, packageName, i10, appGroupHolder), new c(packageName), null, false, 24, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            this.f18005k = appsManagementFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.appGroupHolder = appGroupHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$e */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5108e extends AbstractC1350S<C5108e> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$e$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f18016e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m18920a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m18920a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$e$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5108e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18017e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5108e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$e$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5108e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f18018e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5108e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5108e() {
            super(C7991g.f28390n4, a.f18016e, null, b.f18017e, c.f18018e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "", "id", "", Action.NAME_ATTRIBUTE, "summary", "", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$d;", "inGroupApps", "LC5/a;", "", "openedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;LC5/a;)V", "g", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "h", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "l", "Ljava/util/List;", "getInGroupApps", "()Ljava/util/List;", "k", "LC5/a;", "()LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5109f extends C1384v<C5109f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int id;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<C5107d> inGroupApps;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AppsManagementFragment f18024l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18025e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f18026i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppsManagementFragment f18027j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ List<C5107d> f18028k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f18029l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11174a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITI f18030e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11174a(ConstructITI constructITI) {
                    super(1);
                    this.f18030e = constructITI;
                }

                /* JADX INFO: renamed from: a */
                public final void m18930a(boolean z9) {
                    EndImage.a.m37252a(this.f18030e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m18930a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, AppsManagementFragment appsManagementFragment, List<C5107d> list, Holder<Boolean> holder) {
                super(3);
                this.f18025e = str;
                this.f18026i = str2;
                this.f18027j = appsManagementFragment;
                this.f18028k = list;
                this.f18029l = holder;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18928c(Holder openedHolder, Function1 setEndIcon, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, List inGroupApps, View view) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(setEndIcon, "$setEndIcon");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(inGroupApps, "$inGroupApps");
                boolean zBooleanValue = ((Boolean) openedHolder.m1361a()).booleanValue();
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                setEndIcon.invoke(openedHolder.m1361a());
                if (zBooleanValue) {
                    assistant.m8640m(this_null, inGroupApps.size());
                } else {
                    assistant.m8631d(this_null, inGroupApps);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m18929b(final UniversalViewHolder.a aVar, ConstructITI view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.m24298s(this.f18025e, this.f18026i);
                view.setEndImageTalkback(FragmentExtensions.m23996e(this.f18027j, C7996l.f29745cj, new Object[]{this.f18025e}, null, 4, null));
                List<C5107d> list = this.f18028k;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C5107d) it.next()).getPackageName());
                }
                String str = (String) _Collections.m28216n0(_Collections.m28183Q0(arrayList));
                if (str != null) {
                    Icon icon = (Icon) this.f18027j.m18861n0().m39907i(str);
                    StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                }
                final C11174a c11174a = new C11174a(view);
                c11174a.invoke(this.f18029l.m1361a());
                final Holder<Boolean> holder = this.f18029l;
                final List<C5107d> list2 = this.f18028k;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppsManagementFragment.C5109f.a.m18928c(holder, c11174a, assistant, aVar, list2, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m18929b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5109f> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18031e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f18032i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f18033j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f18034k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ List<C5107d> f18035l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsManagementFragment appsManagementFragment, int i10, String str, String str2, List<C5107d> list) {
                super(0);
                this.f18031e = appsManagementFragment;
                this.f18032i = i10;
                this.f18033j = str;
                this.f18034k = str2;
                this.f18035l = list;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5109f invoke() {
                return new C5109f(this.f18031e, this.f18032i, this.f18033j, this.f18034k, this.f18035l, new Holder(Boolean.FALSE));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5109f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f18036e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f18036e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5109f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f18036e == it.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$f$d */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5109f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18037e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f18038i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f18039j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, String str2, Holder<Boolean> holder) {
                super(1);
                this.f18037e = str;
                this.f18038i = str2;
                this.f18039j = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5109f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f18037e, it.getName()) && Intrinsics3.m34262b(this.f18038i, it.getSummary()) && this.f18039j.m1361a().booleanValue() == it.m18925k().m1361a().booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5109f(AppsManagementFragment appsManagementFragment, int i10, String name, String summary, List<C5107d> inGroupApps, Holder<Boolean> openedHolder) {
            super(new a(name, summary, appsManagementFragment, inGroupApps, openedHolder), new b(appsManagementFragment, i10, name, summary, inGroupApps), new c(i10), new d(name, summary, openedHolder), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(summary, "summary");
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            this.f18024l = appsManagementFragment;
            this.id = i10;
            this.name = name;
            this.summary = summary;
            this.inGroupApps = inGroupApps;
            this.openedHolder = openedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m18925k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$g */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "isChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5110g extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Holder<Boolean> f18040e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f18041i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AppsManagementFragment f18042j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f18043k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5110g(Holder<Boolean> holder, Function1<? super Boolean, Unit> function1, AppsManagementFragment appsManagementFragment, int i10) {
            super(1);
            this.f18040e = holder;
            this.f18041i = function1;
            this.f18042j = appsManagementFragment;
            this.f18043k = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m18934a(boolean z9) {
            this.f18040e.m1362b(Boolean.valueOf(z9));
            this.f18041i.invoke(Boolean.valueOf(z9));
            this.f18042j.m18874p0().m5885J(CollectionsJVM.m28616e(Integer.valueOf(this.f18043k)), z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18934a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$h */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "routed", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5111h extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITDSIIIII f18044e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsManagementFragment f18045i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f18046j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f18047k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ boolean f18048l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ boolean f18049m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5111h(ConstructITDSIIIII constructITDSIIIII, AppsManagementFragment appsManagementFragment, boolean z9, boolean z10, boolean z11, boolean z12) {
            super(1);
            this.f18044e = constructITDSIIIII;
            this.f18045i = appsManagementFragment;
            this.f18046j = z9;
            this.f18047k = z10;
            this.f18048l = z11;
            this.f18049m = z12;
        }

        /* JADX INFO: renamed from: a */
        public final void m18935a(boolean z9) {
            FirstBottomImage.a.m37256a(this.f18044e, this.f18045i.m18867g0(z9), false, 2, null);
            SecondBottomImage.a.m37259a(this.f18044e, this.f18045i.m18866f0(z9 && this.f18046j), false, 2, null);
            ThirdBottomImage.a.m37262a(this.f18044e, this.f18045i.m18869i0(z9 && this.f18047k), false, 2, null);
            FourthBottomImage.a.m37257a(this.f18044e, this.f18045i.m18870j0(z9 && this.f18048l), false, 2, null);
            FifthBottomImage.a.m37255a(this.f18044e, this.f18045i.m18868h0(z9 && this.f18049m), false, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18935a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/k$e;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5112i extends Lambda implements Function1<OptionalHolder<AppsManagementViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f18050e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsManagementFragment f18051i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f18052j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ImageView f18053k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AnimationView f18054l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CollapsingView f18055m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Parcelable f18056n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ConstructLEIT f18057o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f18058e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageView imageView) {
                super(0);
                this.f18058e = imageView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ImageView imageView = this.f18058e;
                if (imageView == null) {
                    return;
                }
                imageView.setEnabled(true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$i$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CollapsingView f18059e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollapsingView collapsingView) {
                super(0);
                this.f18059e = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CollapsingView collapsingView = this.f18059e;
                if (collapsingView != null) {
                    collapsingView.setExpanded(false);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5112i(ImageView imageView, AppsManagementFragment appsManagementFragment, View view, ImageView imageView2, AnimationView animationView, CollapsingView collapsingView, Parcelable parcelable, ConstructLEIT constructLEIT) {
            super(1);
            this.f18050e = imageView;
            this.f18051i = appsManagementFragment;
            this.f18052j = view;
            this.f18053k = imageView2;
            this.f18054l = animationView;
            this.f18055m = collapsingView;
            this.f18056n = parcelable;
            this.f18057o = constructLEIT;
        }

        /* JADX INFO: renamed from: a */
        public final void m18936a(OptionalHolder<AppsManagementViewModel.Configuration> configurationHolder) {
            NavBackStackEntry currentBackStackEntry;
            SavedStateHandle savedStateHandle;
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            AppsManagementViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ImageView icon = this.f18050e;
            Intrinsics3.m34266f(icon, "$icon");
            ViewColorStrategyExtensions.m13526g(icon, configurationM1363a.getColorStrategy());
            this.f18051i.m18830A0(this.f18052j, configurationHolder);
            TransitiveWarningHandler transitiveWarningHandler = this.f18051i.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            RecyclerAssistant recyclerAssistant = this.f18051i.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            RecyclerView recyclerView = this.f18051i.recyclerView;
            if (recyclerView != null) {
                AppsManagementFragment appsManagementFragment = this.f18051i;
                AnimationView animationView = this.f18054l;
                ImageView imageView = this.f18053k;
                CollapsingView collapsingView = this.f18055m;
                View view = this.f18052j;
                Parcelable parcelable = this.f18056n;
                ConstructLEIT constructLEIT = this.f18057o;
                appsManagementFragment.recyclerAssistant = appsManagementFragment.m18882z0(configurationHolder, recyclerView);
                Animation animation = Animation.f32811a;
                Intrinsics3.m34264d(animationView);
                animation.m29573n(animationView, new View[]{recyclerView, imageView, collapsingView}, new a(imageView));
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                new RVFastScroller(recyclerView, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new b(collapsingView));
                if (parcelable != null) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.onRestoreInstanceState(parcelable);
                    }
                    NavController navControllerM23994c = FragmentExtensions.m23994c(appsManagementFragment);
                    if (navControllerM23994c != null && (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) != null && (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) != null && Intrinsics3.m34262b(savedStateHandle.get("is_collapsing_view_collapsed"), Boolean.TRUE)) {
                        if (collapsingView != null) {
                            collapsingView.setExpanded(false, false);
                        }
                        if (constructLEIT != null) {
                            VisibilityExtensions.m13036c(constructLEIT);
                        }
                    }
                }
            }
            AppsManagementFragment appsManagementFragment2 = this.f18051i;
            ImageView option = this.f18053k;
            Intrinsics3.m34266f(option, "$option");
            appsManagementFragment2.m18881x0(option, configurationHolder);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder) {
            m18936a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$j */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5113j implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18060a;

        public C5113j(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18060a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18060a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18060a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5114k extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18062e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11175a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18063e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11176a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppsManagementFragment f18064e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DialogProgressAnimation f18065i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f18066j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$k$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppsManagementFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11177a extends Lambda implements Function1<View, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11177a f18067e = new C11177a();

                        public C11177a() {
                            super(1);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: a */
                        public final void m18942a(View view) {
                            Intrinsics3.m34267g(view, "view");
                            ((Snack) new Snack(view).m14362r(C7996l.f30003ij)).m14369y();
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(View view) {
                            m18942a(view);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11176a(AppsManagementFragment appsManagementFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                        super(0);
                        this.f18064e = appsManagementFragment;
                        this.f18065i = dialogProgressAnimation;
                        this.f18066j = dialog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f18064e.m18874p0().m5890t();
                        this.f18065i.stop();
                        this.f18066j.dismiss();
                        FragmentExtensions3.m39304a(this.f18064e, AppsManagementFragment.f17894w, C11177a.f18067e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11175a(AppsManagementFragment appsManagementFragment) {
                    super(1);
                    this.f18063e = appsManagementFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m18940c(AppsManagementFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    progress.start();
                    this$0.m18862o0().getBackground().mo34931d(new C11176a(this$0, progress, dialog));
                }

                /* JADX INFO: renamed from: b */
                public final void m18941b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f28775Fi);
                    final AppsManagementFragment appsManagementFragment = this.f18063e;
                    negative.m1757e(new DialogInterface.b() { // from class: W1.G
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AppsManagementFragment.C5114k.a.C11175a.m18940c(appsManagementFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18941b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18062e = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18938a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11175a(this.f18062e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18938a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5114k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18937a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29788dj);
            defaultDialog.m1281o().m1315g(C7996l.f28689Di);
            defaultDialog.m1296A(new a(AppsManagementFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18937a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5115l extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18069e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11178a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18070e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11179a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppsManagementFragment f18071e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DialogProgressAnimation f18072i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f18073j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$l$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppsManagementFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11180a extends Lambda implements Function1<View, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11180a f18074e = new C11180a();

                        public C11180a() {
                            super(1);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: a */
                        public final void m18948a(View view) {
                            Intrinsics3.m34267g(view, "view");
                            ((Snack) new Snack(view).m14362r(C7996l.f28818Gi)).m14369y();
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(View view) {
                            m18948a(view);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11179a(AppsManagementFragment appsManagementFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                        super(0);
                        this.f18071e = appsManagementFragment;
                        this.f18072i = dialogProgressAnimation;
                        this.f18073j = dialog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f18071e.m18874p0().m5891u();
                        this.f18072i.stop();
                        this.f18073j.dismiss();
                        FragmentExtensions3.m39304a(this.f18071e, AppsManagementFragment.f17894w, C11180a.f18074e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11178a(AppsManagementFragment appsManagementFragment) {
                    super(1);
                    this.f18070e = appsManagementFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m18946c(AppsManagementFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    progress.start();
                    this$0.m18862o0().getBackground().mo34931d(new C11179a(this$0, progress, dialog));
                }

                /* JADX INFO: renamed from: b */
                public final void m18947b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f28775Fi);
                    final AppsManagementFragment appsManagementFragment = this.f18070e;
                    negative.m1757e(new DialogInterface.b() { // from class: W1.H
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AppsManagementFragment.C5115l.a.C11178a.m18946c(appsManagementFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18947b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18069e = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18944a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11178a(this.f18069e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18944a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5115l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18943a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28902Ii);
            defaultDialog.m1281o().m1315g(C7996l.f28860Hi);
            defaultDialog.m1296A(new a(AppsManagementFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18943a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5116m extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f18076i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18077e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18078i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f18079j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f18080k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f18081l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11181a extends Lambda implements Function1<View, Integer> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18082e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsManagementFragment f18083i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f18084j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f18085k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f18086l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11181a(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment, boolean z9, int i10, int i11) {
                    super(1);
                    this.f18082e = ref4;
                    this.f18083i = appsManagementFragment;
                    this.f18084j = z9;
                    this.f18085k = i10;
                    this.f18086l = i11;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [I2.k$f, T] */
                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(View it) {
                    Intrinsics3.m34267g(it, "it");
                    this.f18082e.f36707e = this.f18083i.m18874p0().m5882G();
                    return Integer.valueOf(this.f18084j ? this.f18085k : this.f18086l);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment, boolean z9, int i10, int i11) {
                super(1);
                this.f18077e = ref4;
                this.f18078i = appsManagementFragment;
                this.f18079j = z9;
                this.f18080k = i10;
                this.f18081l = i11;
            }

            /* JADX INFO: renamed from: a */
            public final void m18950a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                onStart.m3175b(new C11181a(this.f18077e, this.f18078i, this.f18079j, this.f18080k, this.f18081l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m18950a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18087e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18088i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppsManagementFragment f18089j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18090e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18091i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AppsManagementFragment f18092j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11182a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18093e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18094i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11182a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4) {
                        super(1);
                        this.f18093e = interfaceC10192p;
                        this.f18094i = ref4;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m18955c(InterfaceC10192p applyBlockAdsAllowedSync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyBlockAdsAllowedSync, "$applyBlockAdsAllowedSync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyBlockAdsAllowedSync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToBlockAds) bundle.f36707e).m5919b(), Integer.valueOf(C7996l.f29532Xi));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18956b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29406Ui);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18093e;
                        final Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4 = this.f18094i;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.I
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5116m.b.a.C11182a.m18955c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18956b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11183b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppsManagementFragment f18095e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11183b(AppsManagementFragment appsManagementFragment) {
                        super(1);
                        this.f18095e = appsManagementFragment;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m18958c(AppsManagementFragment this$0, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                        Navigation2.m29032x(Navigation2.f32346a, this$0.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), null, null, 0, 56, null);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18959b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29448Vi);
                        final AppsManagementFragment appsManagementFragment = this.f18095e;
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.J
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5116m.b.a.C11183b.m18958c(appsManagementFragment, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18959b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment) {
                    super(1);
                    this.f18090e = interfaceC10192p;
                    this.f18091i = ref4;
                    this.f18092j = appsManagementFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18953a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11182a(this.f18090e, this.f18091i));
                    buttons.m2883o(new C11183b(this.f18092j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m18953a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18087e = interfaceC10192p;
                this.f18088i = ref4;
                this.f18089j = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18952a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29574Yi);
                defaultAct.m3169h().m1315g(C7996l.f29490Wi);
                defaultAct.m3165d(new a(this.f18087e, this.f18088i, this.f18089j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m18952a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18096e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18097i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f18098j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18099e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18100i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f18101j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11184a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18102e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18103i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11184a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4) {
                        super(1);
                        this.f18102e = interfaceC10192p;
                        this.f18103i = ref4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m18963c(InterfaceC10192p applyBlockAdsAllowedSync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyBlockAdsAllowedSync, "$applyBlockAdsAllowedSync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyBlockAdsAllowedSync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToBlockAds) bundle.f36707e).m5919b(), Integer.valueOf(C7996l.f29917gj));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18964b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29616Zi);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18102e;
                        final Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4 = this.f18103i;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.K
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5116m.c.a.C11184a.m18963c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18964b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$c$a$b */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18104e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18105i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f18106j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public b(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, int i10) {
                        super(1);
                        this.f18104e = ref4;
                        this.f18105i = interfaceC10192p;
                        this.f18106j = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m18966c(Ref4 bundle, InterfaceC10192p applyBlockAdsAllowedSync, int i10, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(applyBlockAdsAllowedSync, "$applyBlockAdsAllowedSync");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        if (((AppsManagementViewModel.DisabledAppsToBlockAds) bundle.f36707e).getUnsafeAppsExist()) {
                            dialog.mo23881e(i10);
                        } else {
                            applyBlockAdsAllowedSync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToBlockAds) bundle.f36707e).m5919b(), Integer.valueOf(C7996l.f29874fj));
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18967b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29660aj);
                        final Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4 = this.f18104e;
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18105i;
                        final int i10 = this.f18106j;
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.L
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5116m.c.a.b.m18966c(ref4, interfaceC10192p, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18967b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, int i10) {
                    super(1);
                    this.f18099e = interfaceC10192p;
                    this.f18100i = ref4;
                    this.f18101j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m18961a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11184a(this.f18099e, this.f18100i));
                    buttons.m2883o(new b(this.f18100i, this.f18099e, this.f18101j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m18961a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, int i10) {
                super(1);
                this.f18096e = interfaceC10192p;
                this.f18097i = ref4;
                this.f18098j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m18960a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f28944Ji);
                defaultAct.m3169h().m1315g(C7996l.f29112Ni);
                defaultAct.m3165d(new a(this.f18096e, this.f18097i, this.f18098j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m18960a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18107e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18108i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18109j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f18110k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18111e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsManagementFragment f18112i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11185a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18113e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AppsManagementFragment f18114i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppsManagementFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11186a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18115e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ AppsManagementFragment f18116i;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: Comparisons.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11187a<T> implements Comparator {
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return Comparisons.m29845d(((C5109f) t10).getName(), ((C5109f) t11).getName());
                            }
                        }

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a$a$b */
                        /* JADX INFO: compiled from: Comparisons.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class b<T> implements Comparator {
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return Comparisons.m29845d(((b) t10).getName(), ((b) t11).getName());
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11186a(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment) {
                            super(1);
                            this.f18115e = ref4;
                            this.f18116i = appsManagementFragment;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Intrinsics3.m34267g(entities, "$this$entities");
                            List<AppsManagementViewModel.AppGroupToShow> listM5920c = this.f18115e.f36707e.m5920c();
                            AppsManagementFragment appsManagementFragment = this.f18116i;
                            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5920c, 10));
                            Iterator<T> it = listM5920c.iterator();
                            while (it.hasNext()) {
                                arrayList.add(appsManagementFragment.m18872l0((AppsManagementViewModel.AppGroupToShow) it.next()));
                            }
                            entities.addAll(_Collections.m28185S0(arrayList, new C11187a()));
                            List<AppsManagementViewModel.AppToShow> listM5922e = this.f18115e.f36707e.m5922e();
                            AppsManagementFragment appsManagementFragment2 = this.f18116i;
                            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM5922e, 10));
                            for (AppsManagementViewModel.AppToShow appToShow : listM5922e) {
                                arrayList2.add(new b(appsManagementFragment2, appToShow.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow.getApp().getPackageName()));
                            }
                            entities.addAll(_Collections.m28185S0(arrayList2, new b()));
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a$b */
                    /* JADX INFO: compiled from: AppsManagementFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"com/adguard/android/ui/fragment/preferences/AppsManagementFragment$m$d$a$a$b", "LN4/v;", "", Action.NAME_ATTRIBUTE, "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                    public static final class b extends C1384v<b> {

                        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                        public final String name;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$a$a$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AppsManagementFragment.kt */
                        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11188a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ String f18118e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ AppsManagementFragment f18119i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ String f18120j;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11188a(String str, AppsManagementFragment appsManagementFragment, String str2) {
                                super(3);
                                this.f18118e = str;
                                this.f18119i = appsManagementFragment;
                                this.f18120j = str2;
                            }

                            /* JADX INFO: renamed from: a */
                            public final void m18974a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                                Intrinsics3.m34267g(aVar, "$this$null");
                                Intrinsics3.m34267g(view, "view");
                                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                                view.setMiddleTitle(this.f18118e);
                                view.setMiddleTitleSingleLine(true);
                                Icon icon = (Icon) this.f18119i.m18861n0().m39907i(this.f18120j);
                                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                                view.setClickable(false);
                            }

                            @Override // p488t7.InterfaceC10191o
                            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                                m18974a(aVar, constructITI, bVar);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(AppsManagementFragment this$0, String name, String packageName) {
                            super(new C11188a(name, this$0, packageName), null, null, null, false, 30, null);
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(name, "name");
                            Intrinsics3.m34267g(packageName, "packageName");
                            this.name = name;
                        }

                        /* JADX INFO: renamed from: i, reason: from getter */
                        public final String getName() {
                            return this.name;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11185a(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment) {
                        super(1);
                        this.f18113e = ref4;
                        this.f18114i = appsManagementFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m18972a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8719r(new C11186a(this.f18113e, this.f18114i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m18972a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment) {
                    super(1);
                    this.f18111e = ref4;
                    this.f18112i = appsManagementFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m18970c(Ref4 bundle, AppsManagementFragment this$0, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(bundle, "$bundle");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null) {
                        return;
                    }
                    LinearRecyclerPackager2.m8586d(recyclerView, null, new C11185a(bundle, this$0), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m18971b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(true);
                    final Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4 = this.f18111e;
                    final AppsManagementFragment appsManagementFragment = this.f18112i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: W1.M
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            AppsManagementFragment.C5116m.d.a.m18970c(ref4, appsManagementFragment, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m18971b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$b */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18121e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18122i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f18123j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$b$a */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18124e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> f18125i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4) {
                        super(1);
                        this.f18124e = interfaceC10192p;
                        this.f18125i = ref4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m18977c(InterfaceC10192p applyBlockAdsAllowedSync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyBlockAdsAllowedSync, "$applyBlockAdsAllowedSync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyBlockAdsAllowedSync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToBlockAds) bundle.f36707e).m5918a(), Integer.valueOf(C7996l.f29874fj));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18978b(ActButtons3 negative) {
                        Intrinsics3.m34267g(negative, "$this$negative");
                        negative.getText().m29804h(C7996l.f29703bj);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18124e;
                        final Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4 = this.f18125i;
                        negative.m2910d(new DialogInterface.b() { // from class: W1.N
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5116m.d.b.a.m18977c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18978b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$d$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11189b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f18126e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11189b(int i10) {
                        super(1);
                        this.f18126e = i10;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m18980c(int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23881e(i10);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18981b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29238Qi);
                        final int i10 = this.f18126e;
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.O
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5116m.d.b.C11189b.m18980c(i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18981b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, int i10) {
                    super(1);
                    this.f18121e = interfaceC10192p;
                    this.f18122i = ref4;
                    this.f18123j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m18975a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2886u(true);
                    buttons.m2887w(true);
                    buttons.m2882m(new a(this.f18121e, this.f18122i));
                    buttons.m2883o(new C11189b(this.f18123j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m18975a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public d(Ref4<AppsManagementViewModel.DisabledAppsToBlockAds> ref4, AppsManagementFragment appsManagementFragment, InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, int i10) {
                super(1);
                this.f18107e = ref4;
                this.f18108i = appsManagementFragment;
                this.f18109j = interfaceC10192p;
                this.f18110k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m18968a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29364Ti);
                defaultAct.m3169h().m1315g(C7996l.f28646Ci);
                defaultAct.m3166e(C7991g.f28398o5, new a(this.f18107e, this.f18108i));
                defaultAct.m3165d(new b(this.f18109j, this.f18107e, this.f18110k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m18968a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m34209d2 = {"Ly4/p;", "dialog", "LD4/j;", "progress", "", "Lh/d$d;", "apps", "", "snackMessageId", "Le7/E;", "a", "(Ly4/p;LD4/j;Ljava/util/List;I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<? extends AppsProvider.d>, Integer, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18127e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18128e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<AppsProvider.d> f18129i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DialogProgressAnimation f18130j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ SceneDialog f18131k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f18132l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11190a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f18133e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11190a(int i10) {
                        super(1);
                        this.f18133e = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m18983a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        ((Snack) new Snack(view).m14362r(this.f18133e)).m14369y();
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m18983a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppsManagementFragment appsManagementFragment, List<AppsProvider.d> list, DialogProgressAnimation dialogProgressAnimation, SceneDialog sceneDialog, int i10) {
                    super(0);
                    this.f18128e = appsManagementFragment;
                    this.f18129i = list;
                    this.f18130j = dialogProgressAnimation;
                    this.f18131k = sceneDialog;
                    this.f18132l = i10;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AppsManagementViewModel appsManagementViewModelM18874p0 = this.f18128e.m18874p0();
                    List<AppsProvider.d> list = this.f18129i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
                    }
                    appsManagementViewModelM18874p0.m5888r(arrayList, true);
                    this.f18130j.stop();
                    this.f18131k.dismiss();
                    FragmentExtensions3.m39304a(this.f18128e, AppsManagementFragment.f17894w, new C11190a(this.f18132l));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(AppsManagementFragment appsManagementFragment) {
                super(4);
                this.f18127e = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18982a(SceneDialog dialog, DialogProgressAnimation progress, List<AppsProvider.d> apps, int i10) {
                Intrinsics3.m34267g(dialog, "dialog");
                Intrinsics3.m34267g(progress, "progress");
                Intrinsics3.m34267g(apps, "apps");
                progress.start();
                this.f18127e.m18862o0().getBackground().mo34931d(new a(this.f18127e, apps, progress, dialog, i10));
            }

            @Override // p488t7.InterfaceC10192p
            public /* bridge */ /* synthetic */ Unit invoke(SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation, List<? extends AppsProvider.d> list, Integer num) {
                m18982a(sceneDialog, dialogProgressAnimation, list, num.intValue());
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5116m(boolean z9) {
            super(1);
            this.f18076i = z9;
        }

        /* JADX WARN: Type inference failed for: r10v0, types: [I2.k$f, T] */
        /* JADX INFO: renamed from: a */
        public final void m18949a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            int iM1333e3 = sceneDialog.m1333e();
            Ref4 ref4 = new Ref4();
            ref4.f36707e = new AppsManagementViewModel.DisabledAppsToBlockAds(Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), false);
            e eVar = new e(AppsManagementFragment.this);
            sceneDialog.m1338j(new a(ref4, AppsManagementFragment.this, this.f18076i, iM1333e2, iM1333e));
            sceneDialog.m1329a(iM1333e, "Ad Blocking: enable for all apps (free version)", new b(eVar, ref4, AppsManagementFragment.this));
            sceneDialog.m1329a(iM1333e2, "Ad Blocking: enable for all apps, act 1", new c(eVar, ref4, iM1333e3));
            sceneDialog.m1329a(iM1333e3, "Ad Blocking: enable for all apps, act 2", new d(ref4, AppsManagementFragment.this, eVar, iM1333e2));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m18949a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5117n extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18135e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18136i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f18137j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11191a extends Lambda implements Function1<View, Integer> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18138e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsManagementFragment f18139i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f18140j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11191a(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, AppsManagementFragment appsManagementFragment, int i10) {
                    super(1);
                    this.f18138e = ref4;
                    this.f18139i = appsManagementFragment;
                    this.f18140j = i10;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [I2.k$g, T] */
                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(View it) {
                    Intrinsics3.m34267g(it, "it");
                    this.f18138e.f36707e = this.f18139i.m18874p0().m5883H();
                    return Integer.valueOf(this.f18140j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, AppsManagementFragment appsManagementFragment, int i10) {
                super(1);
                this.f18135e = ref4;
                this.f18136i = appsManagementFragment;
                this.f18137j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m18985a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                onStart.m3175b(new C11191a(this.f18135e, this.f18136i, this.f18137j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m18985a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18141e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18142i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f18143j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18144e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18145i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f18146j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11192a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18147e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18148i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11192a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4) {
                        super(1);
                        this.f18147e = interfaceC10192p;
                        this.f18148i = ref4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m18990c(InterfaceC10192p applyFilterTrafficAllowedAndNotifySync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyFilterTrafficAllowedAndNotifySync, "$applyFilterTrafficAllowedAndNotifySync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyFilterTrafficAllowedAndNotifySync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToFilterTraffic) bundle.f36707e).m5924b(), Integer.valueOf(C7996l.f29070Mi));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18991b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29028Li);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18147e;
                        final Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4 = this.f18148i;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.P
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5117n.b.a.C11192a.m18990c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18991b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11193b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18149e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18150i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f18151j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11193b(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, int i10) {
                        super(1);
                        this.f18149e = ref4;
                        this.f18150i = interfaceC10192p;
                        this.f18151j = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m18993c(Ref4 bundle, InterfaceC10192p applyFilterTrafficAllowedAndNotifySync, int i10, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(applyFilterTrafficAllowedAndNotifySync, "$applyFilterTrafficAllowedAndNotifySync");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        if (((AppsManagementViewModel.DisabledAppsToFilterTraffic) bundle.f36707e).getUnsafeAppsExist()) {
                            dialog.mo23881e(i10);
                        } else {
                            applyFilterTrafficAllowedAndNotifySync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToFilterTraffic) bundle.f36707e).m5924b(), Integer.valueOf(C7996l.f29280Ri));
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m18994b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28986Ki);
                        final Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4 = this.f18149e;
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18150i;
                        final int i10 = this.f18151j;
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.Q
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5117n.b.a.C11193b.m18993c(ref4, interfaceC10192p, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m18994b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, int i10) {
                    super(1);
                    this.f18144e = interfaceC10192p;
                    this.f18145i = ref4;
                    this.f18146j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m18988a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11192a(this.f18144e, this.f18145i));
                    buttons.m2883o(new C11193b(this.f18145i, this.f18144e, this.f18146j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m18988a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, int i10) {
                super(1);
                this.f18141e = interfaceC10192p;
                this.f18142i = ref4;
                this.f18143j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m18987a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29154Oi);
                defaultAct.m3169h().m1315g(C7996l.f29112Ni);
                defaultAct.m3165d(new a(this.f18141e, this.f18142i, this.f18143j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m18987a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18152e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18153i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18154j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f18155k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18156e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsManagementFragment f18157i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11194a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18158e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AppsManagementFragment f18159i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppsManagementFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11195a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18160e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ AppsManagementFragment f18161i;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: Comparisons.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11196a<T> implements Comparator {
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return Comparisons.m29845d(((C5109f) t10).getName(), ((C5109f) t11).getName());
                            }
                        }

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a$a$a$b */
                        /* JADX INFO: compiled from: Comparisons.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class b<T> implements Comparator {
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return Comparisons.m29845d(((b) t10).getName(), ((b) t11).getName());
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11195a(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, AppsManagementFragment appsManagementFragment) {
                            super(1);
                            this.f18160e = ref4;
                            this.f18161i = appsManagementFragment;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Intrinsics3.m34267g(entities, "$this$entities");
                            List<AppsManagementViewModel.AppGroupToShow> listM5925c = this.f18160e.f36707e.m5925c();
                            AppsManagementFragment appsManagementFragment = this.f18161i;
                            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5925c, 10));
                            Iterator<T> it = listM5925c.iterator();
                            while (it.hasNext()) {
                                arrayList.add(appsManagementFragment.m18872l0((AppsManagementViewModel.AppGroupToShow) it.next()));
                            }
                            entities.addAll(_Collections.m28185S0(arrayList, new C11196a()));
                            List<AppsManagementViewModel.AppToShow> listM5927e = this.f18160e.f36707e.m5927e();
                            AppsManagementFragment appsManagementFragment2 = this.f18161i;
                            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM5927e, 10));
                            for (AppsManagementViewModel.AppToShow appToShow : listM5927e) {
                                arrayList2.add(new b(appsManagementFragment2, appToShow.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow.getApp().getPackageName()));
                            }
                            entities.addAll(_Collections.m28185S0(arrayList2, new b()));
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a$a$b */
                    /* JADX INFO: compiled from: AppsManagementFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"com/adguard/android/ui/fragment/preferences/AppsManagementFragment$n$c$a$a$b", "LN4/v;", "", Action.NAME_ATTRIBUTE, "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;Ljava/lang/String;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                    public static final class b extends C1384v<b> {

                        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                        public final String name;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$a$a$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AppsManagementFragment.kt */
                        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11197a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ String f18163e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ AppsManagementFragment f18164i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ String f18165j;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11197a(String str, AppsManagementFragment appsManagementFragment, String str2) {
                                super(3);
                                this.f18163e = str;
                                this.f18164i = appsManagementFragment;
                                this.f18165j = str2;
                            }

                            /* JADX INFO: renamed from: a */
                            public final void m19001a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                                Intrinsics3.m34267g(aVar, "$this$null");
                                Intrinsics3.m34267g(view, "view");
                                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                                view.setMiddleTitle(this.f18163e);
                                view.setMiddleTitleSingleLine(true);
                                Icon icon = (Icon) this.f18164i.m18861n0().m39907i(this.f18165j);
                                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                                view.setClickable(false);
                            }

                            @Override // p488t7.InterfaceC10191o
                            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                                m19001a(aVar, constructITI, bVar);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(AppsManagementFragment this$0, String name, String packageName) {
                            super(new C11197a(name, this$0, packageName), null, null, null, false, 30, null);
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(name, "name");
                            Intrinsics3.m34267g(packageName, "packageName");
                            this.name = name;
                        }

                        /* JADX INFO: renamed from: i, reason: from getter */
                        public final String getName() {
                            return this.name;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11194a(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, AppsManagementFragment appsManagementFragment) {
                        super(1);
                        this.f18158e = ref4;
                        this.f18159i = appsManagementFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m18999a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8719r(new C11195a(this.f18158e, this.f18159i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m18999a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, AppsManagementFragment appsManagementFragment) {
                    super(1);
                    this.f18156e = ref4;
                    this.f18157i = appsManagementFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m18997c(Ref4 bundle, AppsManagementFragment this$0, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(bundle, "$bundle");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null) {
                        return;
                    }
                    LinearRecyclerPackager2.m8586d(recyclerView, null, new C11194a(bundle, this$0), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m18998b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4 = this.f18156e;
                    final AppsManagementFragment appsManagementFragment = this.f18157i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: W1.S
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            AppsManagementFragment.C5117n.c.a.m18997c(ref4, appsManagementFragment, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m18998b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$b */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18166e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18167i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f18168j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$b$a */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f18169e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> f18170i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4) {
                        super(1);
                        this.f18169e = interfaceC10192p;
                        this.f18170i = ref4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19004c(InterfaceC10192p applyFilterTrafficAllowedAndNotifySync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyFilterTrafficAllowedAndNotifySync, "$applyFilterTrafficAllowedAndNotifySync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyFilterTrafficAllowedAndNotifySync.invoke(dialog, progress, ((AppsManagementViewModel.DisabledAppsToFilterTraffic) bundle.f36707e).m5923a(), Integer.valueOf(C7996l.f29280Ri));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19005b(ActButtons3 negative) {
                        Intrinsics3.m34267g(negative, "$this$negative");
                        negative.getText().m29804h(C7996l.f29196Pi);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f18169e;
                        final Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4 = this.f18170i;
                        negative.m2910d(new DialogInterface.b() { // from class: W1.T
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5117n.c.b.a.m19004c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19005b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$c$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11198b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f18171e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11198b(int i10) {
                        super(1);
                        this.f18171e = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m19007c(int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23881e(i10);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19008b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29238Qi);
                        final int i10 = this.f18171e;
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.U
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                AppsManagementFragment.C5117n.c.b.C11198b.m19007c(i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19008b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, int i10) {
                    super(1);
                    this.f18166e = interfaceC10192p;
                    this.f18167i = ref4;
                    this.f18168j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m19002a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2886u(true);
                    buttons.m2887w(true);
                    buttons.m2882m(new a(this.f18166e, this.f18167i));
                    buttons.m2883o(new C11198b(this.f18168j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19002a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Ref4<AppsManagementViewModel.DisabledAppsToFilterTraffic> ref4, AppsManagementFragment appsManagementFragment, InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, int i10) {
                super(1);
                this.f18152e = ref4;
                this.f18153i = appsManagementFragment;
                this.f18154j = interfaceC10192p;
                this.f18155k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m18995a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29364Ti);
                defaultAct.m3169h().m1315g(C7996l.f29322Si);
                defaultAct.m3166e(C7991g.f28398o5, new a(this.f18152e, this.f18153i));
                defaultAct.m3165d(new b(this.f18154j, this.f18152e, this.f18155k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m18995a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m34209d2 = {"Ly4/p;", "dialog", "LD4/j;", "progress", "", "Lh/d$d;", "apps", "", "snackMessageId", "Le7/E;", "a", "(Ly4/p;LD4/j;Ljava/util/List;I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<? extends AppsProvider.d>, Integer, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18172e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18173e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<AppsProvider.d> f18174i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DialogProgressAnimation f18175j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ SceneDialog f18176k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f18177l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$n$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11199a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f18178e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11199a(int i10) {
                        super(1);
                        this.f18178e = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m19010a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        ((Snack) new Snack(view).m14362r(this.f18178e)).m14369y();
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m19010a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppsManagementFragment appsManagementFragment, List<AppsProvider.d> list, DialogProgressAnimation dialogProgressAnimation, SceneDialog sceneDialog, int i10) {
                    super(0);
                    this.f18173e = appsManagementFragment;
                    this.f18174i = list;
                    this.f18175j = dialogProgressAnimation;
                    this.f18176k = sceneDialog;
                    this.f18177l = i10;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AppsManagementViewModel appsManagementViewModelM18874p0 = this.f18173e.m18874p0();
                    List<AppsProvider.d> list = this.f18174i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((AppsProvider.d) it.next()).getUid()));
                    }
                    appsManagementViewModelM18874p0.m5889s(arrayList, true);
                    this.f18175j.stop();
                    this.f18176k.dismiss();
                    FragmentExtensions3.m39304a(this.f18173e, AppsManagementFragment.f17894w, new C11199a(this.f18177l));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AppsManagementFragment appsManagementFragment) {
                super(4);
                this.f18172e = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19009a(SceneDialog dialog, DialogProgressAnimation progress, List<AppsProvider.d> apps, int i10) {
                Intrinsics3.m34267g(dialog, "dialog");
                Intrinsics3.m34267g(progress, "progress");
                Intrinsics3.m34267g(apps, "apps");
                progress.start();
                this.f18172e.m18862o0().getBackground().mo34931d(new a(this.f18172e, apps, progress, dialog, i10));
            }

            @Override // p488t7.InterfaceC10192p
            public /* bridge */ /* synthetic */ Unit invoke(SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation, List<? extends AppsProvider.d> list, Integer num) {
                m19009a(sceneDialog, dialogProgressAnimation, list, num.intValue());
                return Unit.f31232a;
            }
        }

        public C5117n() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r9v0, types: [I2.k$g, T] */
        /* JADX INFO: renamed from: a */
        public final void m18984a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            Ref4 ref4 = new Ref4();
            ref4.f36707e = new AppsManagementViewModel.DisabledAppsToFilterTraffic(Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), false);
            sceneDialog.m1338j(new a(ref4, AppsManagementFragment.this, iM1333e));
            d dVar = new d(AppsManagementFragment.this);
            sceneDialog.m1329a(iM1333e, "Filter Traffic: enable for all apps with unsafe and safe routing, act 1", new b(dVar, ref4, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "Filter Traffic: enable for all apps, act 2", new c(ref4, AppsManagementFragment.this, dVar, iM1333e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m18984a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5118o extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18180i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ OptionalHolder<AppsManagementViewModel.Configuration> f18181j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18182e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f18183i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11200a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18184e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f18185i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11200a(AppsManagementFragment appsManagementFragment, View view) {
                    super(0);
                    this.f18184e = appsManagementFragment;
                    this.f18185i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18184e.m18880w0(this.f18185i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppsManagementFragment appsManagementFragment, View view) {
                super(1);
                this.f18182e = appsManagementFragment;
                this.f18183i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m19012a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11200a(this.f18182e, this.f18183i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19012a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18186e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f18187i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$b$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18188e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f18189i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppsManagementFragment appsManagementFragment, View view) {
                    super(0);
                    this.f18188e = appsManagementFragment;
                    this.f18189i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18188e.m18878u0(this.f18189i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsManagementFragment appsManagementFragment, View view) {
                super(1);
                this.f18186e = appsManagementFragment;
                this.f18187i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m19013a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f18186e, this.f18187i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19013a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AppsManagementViewModel.Configuration> f18190e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18191i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f18192j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$c$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<AppsManagementViewModel.Configuration> f18193e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsManagementFragment f18194i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f18195j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder, AppsManagementFragment appsManagementFragment, View view) {
                    super(0);
                    this.f18193e = optionalHolder;
                    this.f18194i = appsManagementFragment;
                    this.f18195j = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AppsManagementViewModel.Configuration configurationM1363a = this.f18193e.m1363a();
                    if (configurationM1363a == null) {
                        return;
                    }
                    this.f18194i.m18879v0(configurationM1363a.getFullFunctionalityAvailable(), this.f18195j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder, AppsManagementFragment appsManagementFragment, View view) {
                super(1);
                this.f18190e = optionalHolder;
                this.f18191i = appsManagementFragment;
                this.f18192j = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m19014a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f18190e, this.f18191i, this.f18192j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19014a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$d */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18196e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f18197i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$d$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18198e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f18199i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppsManagementFragment appsManagementFragment, View view) {
                    super(0);
                    this.f18198e = appsManagementFragment;
                    this.f18199i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18198e.m18877t0(this.f18199i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AppsManagementFragment appsManagementFragment, View view) {
                super(1);
                this.f18196e = appsManagementFragment;
                this.f18197i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m19015a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f18196e, this.f18197i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19015a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$e */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f18200e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18201i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$o$e$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18202e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f18203i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppsManagementFragment appsManagementFragment, View view) {
                    super(0);
                    this.f18202e = appsManagementFragment;
                    this.f18203i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18202e.m18832B0(this.f18203i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(View view, AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18200e = view;
                this.f18201i = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19016a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f18200e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f18201i, this.f18200e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19016a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5118o(View view, OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder) {
            super(1);
            this.f18180i = view;
            this.f18181j = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m19011a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28039r3, new a(AppsManagementFragment.this, this.f18180i));
            popup.m7708c(C7990f.f27805W2, new b(AppsManagementFragment.this, this.f18180i));
            popup.m7708c(C7990f.f28017p3, new c(this.f18181j, AppsManagementFragment.this, this.f18180i));
            popup.m7708c(C7990f.f27783U2, new d(AppsManagementFragment.this, this.f18180i));
            popup.m7708c(C7990f.f27989m8, new e(this.f18180i, AppsManagementFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m19011a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5119p extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AppsManagementViewModel.Configuration> f18205i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AppsManagementViewModel.Configuration> f18206e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsManagementFragment f18207i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11201a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5105b) t10).getName(), ((C5105b) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$a$b */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5104a) t10).getName(), ((C5104a) t11).getName());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder, AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18206e = optionalHolder;
                this.f18207i = appsManagementFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AppsManagementViewModel.Configuration configurationM1363a = this.f18206e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                List<AppsManagementViewModel.AppGroupToShow> listM5914a = configurationM1363a.m5914a();
                AppsManagementFragment appsManagementFragment = this.f18207i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5914a, 10));
                Iterator<T> it = listM5914a.iterator();
                while (it.hasNext()) {
                    arrayList.add(appsManagementFragment.m18871k0((AppsManagementViewModel.AppGroupToShow) it.next()));
                }
                entities.addAll(_Collections.m28185S0(arrayList, new C11201a()));
                List<AppsManagementViewModel.AppToShow> listM5915b = configurationM1363a.m5915b();
                AppsManagementFragment appsManagementFragment2 = this.f18207i;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM5915b, 10));
                for (AppsManagementViewModel.AppToShow appToShow : listM5915b) {
                    arrayList2.add(new C5104a(appsManagementFragment2, appToShow.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow.getApp().getPackageName(), appToShow.getApp().getUid(), new Holder(Boolean.valueOf(appToShow.getFilterTrafficAllowed())), appToShow.getIconColorStrategy(), appToShow.getTrafficRoutingEnabled(), appToShow.getAdBlockingEnabled(), appToShow.getHttpsFilteringEnabled(), appToShow.getProxyEnabled(), appToShow.getFirewallEnabled(), !appToShow.getTrafficRoutingEnabled() ? Integer.valueOf(C7996l.f30045jj) : null));
                }
                entities.addAll(_Collections.m28185S0(arrayList2, new b()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsManagementFragment f18208e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f18209e = new a();

                public a() {
                    super(2);
                }

                /* JADX WARN: Code duplicated, block: B:8:0x0026 A[EDGE_INSN: B:8:0x0026->B:24:0x005e BREAK  A[LOOP:0: B:19:0x004b->B:28:?]] */
                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    boolean z9 = false;
                    if (!(filterWithNormalizedQuery instanceof C5104a)) {
                        if (filterWithNormalizedQuery instanceof C5105b) {
                            C5105b c5105b = (C5105b) filterWithNormalizedQuery;
                            if (Strings2.m9014N(c5105b.getName(), query, true)) {
                                z9 = true;
                                break;
                            }
                            List<String> listM18905o = c5105b.m18905o();
                            if (!(listM18905o instanceof Collection) || !listM18905o.isEmpty()) {
                                Iterator<T> it = listM18905o.iterator();
                                while (it.hasNext()) {
                                    if (Strings2.m9014N((String) it.next(), query, true)) {
                                        z9 = true;
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        C5104a c5104a = (C5104a) filterWithNormalizedQuery;
                        if (Strings2.m9014N(c5104a.getName(), query, true) || Strings2.m9014N(c5104a.getPackageName(), query, true)) {
                            z9 = true;
                            break;
                        }
                    }
                    return Boolean.valueOf(z9);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11202b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11202b f18210e = new C11202b();

                public C11202b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19020a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m19020a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18208e = appsManagementFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19018a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, a.f18209e);
                search.m8672h(this.f18208e.new C5108e(), C11202b.f18210e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m19018a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$c */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f18211e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$p$c$a */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f18212e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19022a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimary);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m19022a(aVar);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19021a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimary);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f18212e);
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m19021a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5119p(OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder) {
            super(1);
            this.f18205i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m19017a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f18205i, AppsManagementFragment.this));
            ConstructLEIT constructLEIT = AppsManagementFragment.this.searchView;
            if (constructLEIT != null) {
                linearRecycler.m8727z(constructLEIT, new b(AppsManagementFragment.this));
            }
            linearRecycler.m8717p(c.f18211e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19017a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$q */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5120q extends Lambda implements InterfaceC10177a<Unit> {
        public C5120q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29032x(Navigation2.f32346a, AppsManagementFragment.this.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), AppsManagementFragment.this.mo9433c()), null, null, 0, 56, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$r */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5121r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f18215i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5121r(InterfaceC10177a<Unit> interfaceC10177a) {
            super(0);
            this.f18215i = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsManagementFragment.this.m18874p0().m7880a(EventName2.PurchaseClick, EventRefererPage.FullVersionRequiredToastNotification);
            this.f18215i.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$s */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5122s extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AppsManagementViewModel.Configuration> f18216e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5122s(OptionalHolder<AppsManagementViewModel.Configuration> optionalHolder) {
            super(0);
            this.f18216e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            AppsManagementViewModel.Configuration configurationM1363a = this.f18216e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getFullFunctionalityAvailable()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t */
    /* JADX INFO: compiled from: AppsManagementFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5123t extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a */
        /* JADX INFO: compiled from: AppsManagementFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f18218e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref f18219i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f18220j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f18221k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref f18222l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ AppsManagementFragment f18223m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11203a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f18224e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Button f18225i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f18226j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f18227k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f18228l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f18229m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11203a(Ref ref, Button button, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f18224e = ref;
                    this.f18225i = button;
                    this.f18226j = ref2;
                    this.f18227k = ref3;
                    this.f18228l = ref4;
                    this.f18229m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m19029a(boolean z9) {
                    this.f18224e.f36704e = z9;
                    this.f18225i.setEnabled(z9 || this.f18226j.f36704e || this.f18227k.f36704e || this.f18228l.f36704e || this.f18229m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19029a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$b */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f18230e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Button f18231i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f18232j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f18233k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f18234l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f18235m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref ref, Button button, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f18230e = ref;
                    this.f18231i = button;
                    this.f18232j = ref2;
                    this.f18233k = ref3;
                    this.f18234l = ref4;
                    this.f18235m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m19030a(boolean z9) {
                    this.f18230e.f36704e = z9;
                    this.f18231i.setEnabled(this.f18232j.f36704e || z9 || this.f18233k.f36704e || this.f18234l.f36704e || this.f18235m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19030a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$c */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f18236e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Button f18237i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f18238j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f18239k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f18240l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f18241m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Ref ref, Button button, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f18236e = ref;
                    this.f18237i = button;
                    this.f18238j = ref2;
                    this.f18239k = ref3;
                    this.f18240l = ref4;
                    this.f18241m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m19031a(boolean z9) {
                    this.f18236e.f36704e = z9;
                    this.f18237i.setEnabled(this.f18238j.f36704e || this.f18239k.f36704e || z9 || this.f18240l.f36704e || this.f18241m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19031a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$d */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f18242e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Button f18243i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f18244j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f18245k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f18246l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f18247m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(Ref ref, Button button, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f18242e = ref;
                    this.f18243i = button;
                    this.f18244j = ref2;
                    this.f18245k = ref3;
                    this.f18246l = ref4;
                    this.f18247m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m19032a(boolean z9) {
                    this.f18242e.f36704e = z9;
                    this.f18243i.setEnabled(this.f18244j.f36704e || this.f18245k.f36704e || this.f18246l.f36704e || z9 || this.f18247m.f36704e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19032a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$e */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class e extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f18248e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Button f18249i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f18250j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f18251k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f18252l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f18253m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(Ref ref, Button button, Ref ref2, Ref ref3, Ref ref4, Ref ref5) {
                    super(1);
                    this.f18248e = ref;
                    this.f18249i = button;
                    this.f18250j = ref2;
                    this.f18251k = ref3;
                    this.f18252l = ref4;
                    this.f18253m = ref5;
                }

                /* JADX INFO: renamed from: a */
                public final void m19033a(boolean z9) {
                    this.f18248e.f36704e = z9;
                    this.f18249i.setEnabled(this.f18250j.f36704e || this.f18251k.f36704e || this.f18252l.f36704e || this.f18253m.f36704e || z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19033a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$f */
            /* JADX INFO: compiled from: AppsManagementFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class f extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsManagementFragment f18254e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref f18255i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f18256j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Ref f18257k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref f18258l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref f18259m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ Dialog f18260n;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$t$a$f$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsManagementFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11204a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11204a f18261e = new C11204a();

                    public C11204a() {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m19034a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        ((Snack) new Snack(view).m14362r(C7996l.f29960hj)).m14369y();
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m19034a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(AppsManagementFragment appsManagementFragment, Ref ref, Ref ref2, Ref ref3, Ref ref4, Ref ref5, Dialog dialog) {
                    super(0);
                    this.f18254e = appsManagementFragment;
                    this.f18255i = ref;
                    this.f18256j = ref2;
                    this.f18257k = ref3;
                    this.f18258l = ref4;
                    this.f18259m = ref5;
                    this.f18260n = dialog;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18254e.m18874p0().m5884I(this.f18255i.f36704e, this.f18256j.f36704e, this.f18257k.f36704e, this.f18258l.f36704e, this.f18259m.f36704e);
                    this.f18260n.dismiss();
                    FragmentExtensions3.m39304a(this.f18254e, AppsManagementFragment.f17894w, C11204a.f18261e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref ref, Ref ref2, Ref ref3, Ref ref4, Ref ref5, AppsManagementFragment appsManagementFragment) {
                super(1);
                this.f18218e = ref;
                this.f18219i = ref2;
                this.f18220j = ref3;
                this.f18221k = ref4;
                this.f18222l = ref5;
                this.f18223m = appsManagementFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m19026d(final Ref routing, final Ref filtering, final Ref httpsFiltering, final Ref proxyRouting, final Ref firewall, final AppsManagementFragment this$0, View view, final Dialog dialog) {
                Intrinsics3.m34267g(routing, "$routing");
                Intrinsics3.m34267g(filtering, "$filtering");
                Intrinsics3.m34267g(httpsFiltering, "$httpsFiltering");
                Intrinsics3.m34267g(proxyRouting, "$proxyRouting");
                Intrinsics3.m34267g(firewall, "$firewall");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                ((ConstructITS) view.findViewById(C7990f.f27978l8)).m24350w(routing.f36704e, new C11203a(routing, button, filtering, httpsFiltering, proxyRouting, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27923g8)).m24350w(filtering.f36704e, new b(filtering, button, routing, httpsFiltering, proxyRouting, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27945i8)).m24350w(httpsFiltering.f36704e, new c(httpsFiltering, button, routing, filtering, proxyRouting, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27967k8)).m24350w(proxyRouting.f36704e, new d(proxyRouting, button, routing, filtering, httpsFiltering, firewall));
                ((ConstructITS) view.findViewById(C7990f.f27934h8)).m24350w(firewall.f36704e, new e(firewall, button, routing, filtering, httpsFiltering, proxyRouting));
                button.setOnClickListener(new View.OnClickListener() { // from class: W1.W
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppsManagementFragment.C5123t.a.m19027e(this$0, routing, filtering, httpsFiltering, proxyRouting, firewall, dialog, view2);
                    }
                });
            }

            /* JADX INFO: renamed from: e */
            public static final void m19027e(AppsManagementFragment this$0, Ref routing, Ref filtering, Ref httpsFiltering, Ref proxyRouting, Ref firewall, Dialog dialog, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(routing, "$routing");
                Intrinsics3.m34267g(filtering, "$filtering");
                Intrinsics3.m34267g(httpsFiltering, "$httpsFiltering");
                Intrinsics3.m34267g(proxyRouting, "$proxyRouting");
                Intrinsics3.m34267g(firewall, "$firewall");
                Intrinsics3.m34267g(dialog, "$dialog");
                this$0.m18862o0().getBackground().mo34931d(new f(this$0, routing, filtering, httpsFiltering, proxyRouting, firewall, dialog));
            }

            /* JADX INFO: renamed from: c */
            public final void m19028c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref ref = this.f18218e;
                final Ref ref2 = this.f18219i;
                final Ref ref3 = this.f18220j;
                final Ref ref4 = this.f18221k;
                final Ref ref5 = this.f18222l;
                final AppsManagementFragment appsManagementFragment = this.f18223m;
                customView.m1806a(new ViewConfiguration() { // from class: W1.V
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AppsManagementFragment.C5123t.a.m19026d(ref, ref2, ref3, ref4, ref5, appsManagementFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m19028c(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        public C5123t() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19023a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref ref = new Ref();
            ref.f36704e = true;
            Ref ref2 = new Ref();
            ref2.f36704e = true;
            Ref ref3 = new Ref();
            ref3.f36704e = true;
            Ref ref4 = new Ref();
            ref4.f36704e = true;
            Ref ref5 = new Ref();
            ref5.f36704e = true;
            defaultDialog.getTitle().m29804h(C7996l.f29831ej);
            defaultDialog.m1281o().m1315g(C7996l.f28732Ei);
            defaultDialog.m1298C(C7991g.f28328e5, new a(ref, ref2, ref3, ref4, ref5, AppsManagementFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19023a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$u */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5124u extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18262e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5124u(String str) {
            super(0);
            this.f18262e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f18262e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5125v extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18263e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5125v(String str) {
            super(0);
            this.f18263e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f18263e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$w */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5126w extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18264e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5126w(String str) {
            super(0);
            this.f18264e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18264e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5127x extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18265e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5127x(Fragment fragment) {
            super(0);
            this.f18265e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18265e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5128y extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18266e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5128y(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18266e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18266e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.AppsManagementFragment$z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5129z extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18267e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5129z(Lazy5 lazy5) {
            super(0);
            this.f18267e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18267e).getViewModelStore();
        }
    }

    public AppsManagementFragment() {
        C5126w c5126w = new C5126w(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5128y(new C5127x(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AppsManagementViewModel.class), new C5129z(lazy5M27661a), new C5103A(null, lazy5M27661a), c5126w);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C5124u(null));
        this.threading = LazyJVM.m27662b(new C5125v(null));
        this.onDestinationChangedListener = new NavController.OnDestinationChangedListener() { // from class: W1.C
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController, NavDestination navDestination, Bundle bundle) {
                AppsManagementFragment.m18863r0(this.f11413a, navController, navDestination, bundle);
            }
        };
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public final void m18830A0(View view, OptionalHolder<AppsManagementViewModel.Configuration> configuration) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C5120q c5120q = new C5120q();
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle(view.getContext().getText(C7996l.f30088kj), view.getContext().getText(C7996l.f28805GB), (InterfaceC10177a) new C5121r(c5120q), (InterfaceC10177a) c5120q, (InterfaceC10177a) new C5122s(configuration), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public final void m18832B0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset to default filtering", null, sourceView, new C5123t(), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final MemCache<String, Icon> m18861n0() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final Threading m18862o0() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: r0 */
    public static final void m18863r0(AppsManagementFragment this$0, NavController navController, NavDestination destination, Bundle bundle) {
        NavController navControllerM23994c;
        NavBackStackEntry currentBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(navController, "<anonymous parameter 0>");
        Intrinsics3.m34267g(destination, "destination");
        if (!Collections4.m28627p(Integer.valueOf(C7990f.f27741Q4), Integer.valueOf(C7990f.f27964k5), Integer.valueOf(C7990f.f28030q5), Integer.valueOf(C7990f.f27909f5)).contains(Integer.valueOf(destination.getId())) || (navControllerM23994c = FragmentExtensions.m23994c(this$0)) == null || (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public static final void m18864y0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m18865e0(ConstructITDSIIIII view, Holder<Boolean> checkedHolder, int uid, boolean adBlockingEnabled, boolean httpsFilteringEnabled, boolean proxyEnabled, boolean firewallEnabled) {
        C5111h c5111h = new C5111h(view, this, adBlockingEnabled, httpsFilteringEnabled, proxyEnabled, firewallEnabled);
        Boolean boolM1361a = checkedHolder.m1361a();
        view.m24287s(boolM1361a.booleanValue(), new C5110g(checkedHolder, c5111h, this, uid));
        c5111h.invoke(boolM1361a);
    }

    @DrawableRes
    /* JADX INFO: renamed from: f0 */
    public final int m18866f0(boolean enabled) {
        return enabled ? C7989e.f27455f : C7989e.f27460g;
    }

    @DrawableRes
    /* JADX INFO: renamed from: g0 */
    public final int m18867g0(boolean enabled) {
        return enabled ? C7989e.f27480k : C7989e.f27485l;
    }

    @DrawableRes
    /* JADX INFO: renamed from: h0 */
    public final int m18868h0(boolean enabled) {
        return enabled ? C7989e.f27522s1 : C7989e.f27527t1;
    }

    @DrawableRes
    /* JADX INFO: renamed from: i0 */
    public final int m18869i0(boolean enabled) {
        return enabled ? C7989e.f27349H1 : C7989e.f27354I1;
    }

    @DrawableRes
    /* JADX INFO: renamed from: j0 */
    public final int m18870j0(boolean enabled) {
        return enabled ? C7989e.f27488l2 : C7989e.f27493m2;
    }

    /* JADX INFO: renamed from: k0 */
    public final C5105b m18871k0(AppsManagementViewModel.AppGroupToShow groupToShow) {
        String strM40389c;
        String strM28726a = AppExtensions.m28726a(groupToShow.m5898b(), getContext());
        Context context = getContext();
        String str = (context == null || (strM40389c = StringExtensions4.m40389c(context, C7994j.f28509c, groupToShow.m5898b().size(), 0, Integer.valueOf(groupToShow.m5898b().size()))) == null) ? "" : strM40389c;
        List<AppsProvider.d> listM5898b = groupToShow.m5898b();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5898b, 10));
        Iterator<T> it = listM5898b.iterator();
        while (it.hasNext()) {
            arrayList.add(((AppsProvider.d) it.next()).getPackageName());
        }
        String str2 = (String) _Collections.m28216n0(_Collections.m28183Q0(arrayList));
        String str3 = str2 == null ? "" : str2;
        int uid = groupToShow.getUid();
        List<AppsProvider.d> listM5898b2 = groupToShow.m5898b();
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM5898b2, 10));
        Iterator<T> it2 = listM5898b2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((AppsProvider.d) it2.next()).getPackageName());
        }
        return new C5105b(this, uid, strM28726a, str, arrayList2, str3, new Holder(Boolean.valueOf(groupToShow.getFilterTrafficAllowed())), groupToShow.getIconColorStrategy(), groupToShow.getTrafficRoutingEnabled(), groupToShow.getAdBlockingEnabled(), groupToShow.getHttpsFilteringEnabled(), groupToShow.getProxyEnabled(), groupToShow.getFirewallEnabled(), !groupToShow.getTrafficRoutingEnabled() ? Integer.valueOf(C7996l.f30045jj) : null);
    }

    /* JADX INFO: renamed from: l0 */
    public final C5109f m18872l0(AppsManagementViewModel.AppGroupToShow groupToShow) {
        String strM40389c;
        String strM28726a = AppExtensions.m28726a(groupToShow.m5898b(), getContext());
        Context context = getContext();
        if (context == null || (strM40389c = StringExtensions4.m40389c(context, C7994j.f28509c, groupToShow.m5898b().size(), 0, Integer.valueOf(groupToShow.m5898b().size()))) == null) {
            strM40389c = "";
        }
        String str = strM40389c;
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        List<AppsProvider.d> listM5898b = groupToShow.m5898b();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5898b, 10));
        for (AppsProvider.d dVar : listM5898b) {
            arrayList.add(new C5107d(this, dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName(), dVar.getUid(), optionalHolder));
        }
        C5109f c5109f = new C5109f(this, groupToShow.getUid(), strM28726a, str, arrayList, new Holder(Boolean.FALSE));
        optionalHolder.m1367e(c5109f);
        return c5109f;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AppManagementScreen;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28422s1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        super.onDestroyView();
        this.recyclerAssistant = null;
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null) {
            navControllerM23994c.removeOnDestinationChangedListener(this.onDestinationChangedListener);
        }
        NavController navControllerM23994c2 = FragmentExtensions.m23994c(this);
        if (navControllerM23994c2 == null || (previousBackStackEntry = navControllerM23994c2.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        savedStateHandle.set("recent_list_state", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        CollapsingView collapsingView;
        super.onPause();
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        View view = getView();
        savedStateHandle.set("is_collapsing_view_collapsed", Boolean.valueOf((view == null || (collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2)) == null) ? false : collapsingView.m24229o()));
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null) {
            navControllerM23994c.addOnDestinationChangedListener(this.onDestinationChangedListener);
        }
        NavController navControllerM23994c2 = FragmentExtensions.m23994c(this);
        Parcelable parcelable = (navControllerM23994c2 == null || (previousBackStackEntry = navControllerM23994c2.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) ? null : (Parcelable) savedStateHandle.get("recent_list_state");
        this.searchView = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27944i7);
        imageView.setEnabled(false);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27797V5);
        RealTimeLiveData<OptionalHolder<AppsManagementViewModel.Configuration>> realTimeLiveDataM5892v = m18874p0().m5892v();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5892v.observe(viewLifecycleOwner, new C5113j(new C5112i(imageView2, this, view, imageView, animationView, collapsingView, parcelable, constructLEIT)));
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT2 = this.searchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT2, constructLEIT, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28132z8), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27820X6)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        m18874p0().m5893w();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18874p0(), null, 1, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final AppsManagementViewModel m18874p0() {
        return (AppsManagementViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: q0 */
    public final void m18875q0(int uid) {
        int i10 = C7990f.f27925h;
        Bundle bundle = new Bundle();
        bundle.putInt("uid", uid);
        BundleExtensions.m39803i(bundle, mo9433c());
        Unit unit = Unit.f31232a;
        m14045o(i10, bundle);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m18876s0() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        RecyclerView.LayoutManager layoutManager;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        RecyclerView recyclerView = this.recyclerView;
        savedStateHandle.set("recent_list_state", (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.onSaveInstanceState());
    }

    /* JADX INFO: renamed from: t0 */
    public final void m18877t0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Disable ad blocking for all apps", null, sourceView, new C5114k(), 4, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m18878u0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Disable traffic filtering for all apps", null, sourceView, new C5115l(), 4, null);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null && (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.remove("recent_list_state");
            savedStateHandle.remove("is_collapsing_view_collapsed");
        }
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null || !Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return super.mo14048v();
        }
        return true;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m18879v0(boolean fullFunctionalityAvailable, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Enable ad blocking for all apps", null, sourceView, new C5116m(fullFunctionalityAvailable), 4, null);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m18880w0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Enable traffic filtering for all apps", null, sourceView, new C5117n(), 4, null);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m18881x0(View option, OptionalHolder<AppsManagementViewModel.Configuration> holder) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28497v, new C5118o(option, holder));
        option.setOnClickListener(new View.OnClickListener() { // from class: W1.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppsManagementFragment.m18864y0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: z0 */
    public final RecyclerAssistant m18882z0(OptionalHolder<AppsManagementViewModel.Configuration> holder, RecyclerView recyclerView) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5119p(holder), 2, null);
    }
}
