package com.adguard.android.p298ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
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
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.StealthModeLevel;
import com.adguard.android.p298ui.activity.SplashActivity;
import com.adguard.android.p298ui.fragment.ApplySettingsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import java.util.ArrayList;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.OptionalHolder;
import p030D.FilterInfo;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.Recycler3;
import p056F5.Localization;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p152P1.ApplySettingsEvent;
import p225W4.ShadowExtensions2;
import p255Z4.NavigationTelemetryTrackingFragment;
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
import p334f7._Arrays;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p351h2.DnsServerTypeExtensions;
import p354h5.Animation;
import p370j.DataToApply;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.CollectionExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.ApplySettingsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1377o;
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
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: ApplySettingsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 f2\u00020\u0001:\u0006ghijklB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010 \u001a\u00020\u001f2\u001e\u0010\u001e\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u001d0\u001c\"\b\u0012\u0002\b\u0003\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010&\u001a\u00020%*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u0004\u0018\u00010(*\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J\u0015\u0010+\u001a\u00020\"*\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020(*\u00020(H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0003Ju\u0010<\u001a\u00020\u0006\"\u000e\b\u0000\u00101*\b\u0012\u0004\u0012\u00028\u0000002\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0000022\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u0000042\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020%062\b\b\u0001\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\t2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000606H\u0002¢\u0006\u0004\b<\u0010=J-\u0010D\u001a\u0004\u0018\u00010\t2\u0006\u0010?\u001a\u00020>2\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ!\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\t2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010\u0003R\u001b\u0010O\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010L\u001a\u0004\bW\u0010XR\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R$\u0010c\u001a\u0012\u0012\u0004\u0012\u00020_0^j\b\u0012\u0004\u0012\u00020_``8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010\u0010¨\u0006m"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "LZ4/m;", "<init>", "()V", "LP1/a;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "U", "(LP1/a;)V", "Landroid/view/View;", "preloader", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "buttonsWrapper", "LI2/j$f;", "configuration", "Z", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LI2/j$f;)V", "b0", "a0", "settingsConfiguration", "LN4/Q;", "Y", "(Landroidx/recyclerview/widget/RecyclerView;LI2/j$f;)LN4/Q;", "Lj/b;", "dataToApply", "V", "(Lj/b;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;)V", "", "LI2/j$c;", "settings", "", "O", "([LI2/j$c;)Z", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "S", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;Landroid/content/Context;)Ljava/lang/String;", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "d0", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)Lcom/adguard/android/management/filtering/StealthModeLevel;", "e0", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;", "Q", "(Lcom/adguard/android/management/filtering/StealthModeLevel;)Lcom/adguard/android/management/filtering/StealthModeLevel;", "P", "", "E", "Lkotlin/Function0;", "selectedItem", "", "items", "Lkotlin/Function1;", "getTitle", "", "dialogTitle", "sourceView", "selectItem", "c0", "(Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "Lm3/e;", "k", "Le7/g;", "w", "()Lm3/e;", "bus", "LI2/j;", "l", "T", "()LI2/j;", "vm", "LF5/f;", "m", "R", "()LF5/f;", "localization", "LC5/b;", "n", "LC5/b;", "stealthModeHolder", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "subscriptions", "p", "shouldNavigateToEula", "q", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApplySettingsFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public OptionalHolder<StealthModeLevel> stealthModeHolder;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean shouldNavigateToEula;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$c */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4629c extends AbstractC1350S<C4629c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$c$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplySettingsFragment f16342e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplySettingsFragment applySettingsFragment) {
                super(3);
                this.f16342e = applySettingsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17446c(ApplySettingsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17429P();
            }

            /* JADX INFO: renamed from: b */
            public final void m17447b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final ApplySettingsFragment applySettingsFragment = this.f16342e;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: P1.d
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ApplySettingsFragment.C4629c.a.m17446c(applySettingsFragment, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17447b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$c$b */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$c;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4629c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16343e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4629c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C4629c() {
            super(C7991g.f28189I2, new a(ApplySettingsFragment.this), null, b.f16343e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$d */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "", "text", "<init>", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;I)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4630d extends AbstractC1350S<C4630d> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$d$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f16345e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f16345e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m17449a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f16345e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17449a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$d$b */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4630d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16346e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4630d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C4630d(int i10) {
            super(C7991g.f28195J2, new a(i10), null, b.f16346e, null, false, 52, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$e */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u00040\u0003BU\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$e;", "", "E", "LN4/S;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "Lkotlin/Function0;", "selectedItem", "", "items", "Lkotlin/Function1;", "", "getTitle", "", "dialogTitle", "Le7/E;", "selectItem", "<init>", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;Lt7/a;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function1;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4631e<E extends Enum<E>> extends AbstractC1350S<C4631e<E>> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ApplySettingsFragment f16347g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$e$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00060\u0002R\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m34209d2 = {"", "E", "LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function1<E, String> f16348e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<E> f16349i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ApplySettingsFragment f16350j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ List<E> f16351k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f16352l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Function1<E, Unit> f16353m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"com/adguard/android/ui/fragment/ApplySettingsFragment$e$a$a", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class ViewOnTouchListenerC11107a implements View.OnTouchListener {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f16354e;

                public ViewOnTouchListenerC11107a(InterfaceC10177a<Unit> interfaceC10177a) {
                    this.f16354e = interfaceC10177a;
                }

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v10, MotionEvent event) {
                    if (event != null && event.getAction() == 1) {
                        this.f16354e.invoke();
                    }
                    return true;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$b */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "E", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f16355e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(0);
                    this.f16355e = interfaceC10177a;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16355e.invoke();
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$c */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "E", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ApplySettingsFragment f16356e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC10177a<E> f16357i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List<E> f16358j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<E, String> f16359k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f16360l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ ConstructLEIT f16361m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ Function1<E, Unit> f16362n;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$e$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ApplySettingsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "E", "it", "Le7/E;", "a", "(Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11108a extends Lambda implements Function1<E, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructLEIT f16363e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Function1<E, String> f16364i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Function1<E, Unit> f16365j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11108a(ConstructLEIT constructLEIT, Function1<? super E, String> function1, Function1<? super E, Unit> function2) {
                        super(1);
                        this.f16363e = constructLEIT;
                        this.f16364i = function1;
                        this.f16365j = function2;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17452a(E it) {
                        Intrinsics3.m34267g(it, "it");
                        this.f16363e.setText(this.f16364i.invoke(it));
                        this.f16365j.invoke(it);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                        m17452a((Enum) obj);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public c(ApplySettingsFragment applySettingsFragment, InterfaceC10177a<? extends E> interfaceC10177a, List<? extends E> list, Function1<? super E, String> function1, int i10, ConstructLEIT constructLEIT, Function1<? super E, Unit> function2) {
                    super(0);
                    this.f16356e = applySettingsFragment;
                    this.f16357i = interfaceC10177a;
                    this.f16358j = list;
                    this.f16359k = function1;
                    this.f16360l = i10;
                    this.f16361m = constructLEIT;
                    this.f16362n = function2;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ApplySettingsFragment applySettingsFragment = this.f16356e;
                    InterfaceC10177a<E> interfaceC10177a = this.f16357i;
                    List<E> list = this.f16358j;
                    Function1<E, String> function1 = this.f16359k;
                    int i10 = this.f16360l;
                    ConstructLEIT constructLEIT = this.f16361m;
                    applySettingsFragment.m17438c0(interfaceC10177a, list, function1, i10, constructLEIT, new C11108a(constructLEIT, function1, this.f16362n));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super E, String> function1, InterfaceC10177a<? extends E> interfaceC10177a, ApplySettingsFragment applySettingsFragment, List<? extends E> list, int i10, Function1<? super E, Unit> function2) {
                super(3);
                this.f16348e = function1;
                this.f16349i = interfaceC10177a;
                this.f16350j = applySettingsFragment;
                this.f16351k = list;
                this.f16352l = i10;
                this.f16353m = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m17451a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27581B9);
                if (constructLEIT != null) {
                    Function1<E, String> function1 = this.f16348e;
                    InterfaceC10177a<E> interfaceC10177a = this.f16349i;
                    c cVar = new c(this.f16350j, interfaceC10177a, this.f16351k, function1, this.f16352l, constructLEIT, this.f16353m);
                    ConstructEditText editTextView = constructLEIT.getEditTextView();
                    if (editTextView != null) {
                        editTextView.setOnTouchListener(new ViewOnTouchListenerC11107a(cVar));
                    }
                    constructLEIT.setEndIconClickListener(new b(cVar));
                    constructLEIT.setText((CharSequence) function1.invoke(interfaceC10177a.invoke()));
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17451a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4631e(ApplySettingsFragment applySettingsFragment, InterfaceC10177a<? extends E> selectedItem, List<? extends E> items, @StringRes Function1<? super E, String> getTitle, int i10, Function1<? super E, Unit> selectItem) {
            super(C7991g.f28201K2, new a(getTitle, selectedItem, applySettingsFragment, items, i10, selectItem), null, null, null, false, 60, null);
            Intrinsics3.m34267g(selectedItem, "selectedItem");
            Intrinsics3.m34267g(items, "items");
            Intrinsics3.m34267g(getTitle, "getTitle");
            Intrinsics3.m34267g(selectItem, "selectItem");
            this.f16347g = applySettingsFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$f */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;", "", "<init>", "(Ljava/lang/String;I)V", "None", "High", "Ultimate", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4632f {
        None,
        High,
        Ultimate;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4632f> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$g */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4633g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16366a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f16367b;

        static {
            int[] iArr = new int[EnumC4632f.values().length];
            try {
                iArr[EnumC4632f.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4632f.High.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4632f.Ultimate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16366a = iArr;
            int[] iArr2 = new int[StealthModeLevel.values().length];
            try {
                iArr2[StealthModeLevel.Standard.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[StealthModeLevel.High.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[StealthModeLevel.Ultimate.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[StealthModeLevel.Custom.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f16367b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$h */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4634h extends FunctionReferenceImpl implements Function1<ApplySettingsEvent, Unit> {
        public C4634h(Object obj) {
            super(1, obj, ApplySettingsFragment.class, "onApplySettingsEvent", "onApplySettingsEvent(Lcom/adguard/android/ui/fragment/ApplySettingsEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m17453b(ApplySettingsEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ApplySettingsFragment) this.receiver).m17433U(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApplySettingsEvent applySettingsEvent) {
            m17453b(applySettingsEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$i */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/j$a;", "it", "Le7/E;", "a", "(LI2/j$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4635i extends Lambda implements Function1<ApplySettingsViewModel.a, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AnimationView f16369i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f16370j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f16371k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4635i(AnimationView animationView, RecyclerView recyclerView, View view) {
            super(1);
            this.f16369i = animationView;
            this.f16370j = recyclerView;
            this.f16371k = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m17454a(ApplySettingsViewModel.a it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof ApplySettingsViewModel.b) {
                ApplySettingsFragment.this.m17423a0();
                return;
            }
            if (it instanceof ApplySettingsViewModel.d) {
                ApplySettingsFragment.this.m17437b0();
                return;
            }
            if (it instanceof ApplySettingsViewModel.e) {
                ApplySettingsFragment.this.m17429P();
                return;
            }
            if (it instanceof ApplySettingsViewModel.f) {
                ApplySettingsFragment applySettingsFragment = ApplySettingsFragment.this;
                AnimationView preloader = this.f16369i;
                Intrinsics3.m34266f(preloader, "$preloader");
                RecyclerView recyclerView = this.f16370j;
                Intrinsics3.m34266f(recyclerView, "$recyclerView");
                View buttonsWrapper = this.f16371k;
                Intrinsics3.m34266f(buttonsWrapper, "$buttonsWrapper");
                applySettingsFragment.m17436Z(preloader, recyclerView, buttonsWrapper, (ApplySettingsViewModel.f) it);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApplySettingsViewModel.a aVar) {
            m17454a(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$j */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4636j implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f16372a;

        public C4636j(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f16372a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f16372a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f16372a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4637k extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecyclerView f16373e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ApplySettingsFragment f16374i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ApplySettingsViewModel.f f16375j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplySettingsFragment f16376e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ApplySettingsViewModel.f f16377i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RecyclerView f16378j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD/a;", "it", "", "a", "(LD/a;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11109a extends Lambda implements Function1<FilterInfo, CharSequence> {

                /* JADX INFO: renamed from: e */
                public static final C11109a f16379e = new C11109a();

                public C11109a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(FilterInfo it) {
                    Intrinsics3.m34267g(it, "it");
                    return it.getTitle();
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$b */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;", "a", "()Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<EnumC4632f> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ApplySettingsFragment f16380e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ApplySettingsFragment applySettingsFragment) {
                    super(0);
                    this.f16380e = applySettingsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final EnumC4632f invoke() {
                    ApplySettingsFragment applySettingsFragment = this.f16380e;
                    OptionalHolder optionalHolder = applySettingsFragment.stealthModeHolder;
                    return applySettingsFragment.m17440e0(optionalHolder != null ? (StealthModeLevel) optionalHolder.m1363a() : null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$c */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<EnumC4632f, String> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ApplySettingsFragment f16381e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ RecyclerView f16382i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(ApplySettingsFragment applySettingsFragment, RecyclerView recyclerView) {
                    super(1);
                    this.f16381e = applySettingsFragment;
                    this.f16382i = recyclerView;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke(EnumC4632f it) {
                    Intrinsics3.m34267g(it, "it");
                    ApplySettingsFragment applySettingsFragment = this.f16381e;
                    Context context = this.f16382i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    return applySettingsFragment.m17431S(it, context);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k$a$d */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<EnumC4632f, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ApplySettingsFragment f16383e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(ApplySettingsFragment applySettingsFragment) {
                    super(1);
                    this.f16383e = applySettingsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m17459a(EnumC4632f it) {
                    Intrinsics3.m34267g(it, "it");
                    OptionalHolder optionalHolder = this.f16383e.stealthModeHolder;
                    if (optionalHolder != null) {
                        optionalHolder.m1367e(this.f16383e.m17439d0(it));
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(EnumC4632f enumC4632f) {
                    m17459a(enumC4632f);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ApplySettingsFragment applySettingsFragment, ApplySettingsViewModel.f fVar, RecyclerView recyclerView) {
                super(1);
                this.f16376e = applySettingsFragment;
                this.f16377i = fVar;
                this.f16378j = recyclerView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                entities.add(this.f16376e.new C4629c());
                if (this.f16376e.m17428O(this.f16377i.getLicense())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30667y2));
                    ApplySettingsViewModel.c.i license = this.f16377i.getLicense();
                    if (license != null) {
                        ApplySettingsFragment applySettingsFragment = this.f16376e;
                        String string = this.f16378j.getContext().getString(C7996l.f30151m2, license.m5815a());
                        Intrinsics3.m34266f(string, "getString(...)");
                        entities.add(new C4627a(applySettingsFragment, license, string, null, 4, null));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getDefaultFilters(), this.f16377i.getCustomFilters(), this.f16377i.getUserRules(), this.f16377i.getDisableYoutubePlayer())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30452t2));
                    ApplySettingsViewModel.c.e defaultFilters = this.f16377i.getDefaultFilters();
                    if (defaultFilters != null) {
                        ApplySettingsFragment applySettingsFragment2 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment2, defaultFilters, FragmentExtensions.m23996e(applySettingsFragment2, C7996l.f29937h2, new Object[0], null, 4, null), _Collections.m28223u0(defaultFilters.m5817b(), ", ", null, null, 0, null, null, 62, null)));
                    }
                    ApplySettingsViewModel.c.k resetDefaultFilters = this.f16377i.getResetDefaultFilters();
                    if (resetDefaultFilters != null) {
                        ApplySettingsFragment applySettingsFragment3 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment3, resetDefaultFilters, FragmentExtensions.m23996e(applySettingsFragment3, C7996l.f30237o2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.d customFilters = this.f16377i.getCustomFilters();
                    if (customFilters != null) {
                        ApplySettingsFragment applySettingsFragment4 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment4, customFilters, FragmentExtensions.m23996e(applySettingsFragment4, C7996l.f29894g2, new Object[0], null, 4, null), _Collections.m28223u0(customFilters.m5815a(), ", ", null, null, 0, null, C11109a.f16379e, 30, null)));
                    }
                    ApplySettingsViewModel.c.j resetCustomFilters = this.f16377i.getResetCustomFilters();
                    if (resetCustomFilters != null) {
                        ApplySettingsFragment applySettingsFragment5 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment5, resetCustomFilters, FragmentExtensions.m23996e(applySettingsFragment5, C7996l.f30194n2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.r userRules = this.f16377i.getUserRules();
                    if (userRules != null) {
                        ApplySettingsFragment applySettingsFragment6 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment6, userRules, FragmentExtensions.m23996e(applySettingsFragment6, C7996l.f28581B2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.n resetUserRules = this.f16377i.getResetUserRules();
                    if (resetUserRules != null) {
                        ApplySettingsFragment applySettingsFragment7 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment7, resetUserRules, FragmentExtensions.m23996e(applySettingsFragment7, C7996l.f30366r2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.f disableYoutubePlayer = this.f16377i.getDisableYoutubePlayer();
                    if (disableYoutubePlayer != null) {
                        ApplySettingsFragment applySettingsFragment8 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment8, disableYoutubePlayer, FragmentExtensions.m23996e(applySettingsFragment8, C7996l.f29980i2, new Object[0], null, 4, null), null, 4, null));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getTrackingProtectionLevel())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30710z2));
                    ApplySettingsViewModel.c.q trackingProtectionLevel = this.f16377i.getTrackingProtectionLevel();
                    if (trackingProtectionLevel != null) {
                        ApplySettingsFragment applySettingsFragment9 = this.f16376e;
                        RecyclerView recyclerView = this.f16378j;
                        if (applySettingsFragment9.stealthModeHolder == null) {
                            StealthModeLevel selectedLevel = trackingProtectionLevel.getSelectedLevel();
                            applySettingsFragment9.stealthModeHolder = new OptionalHolder(selectedLevel != null ? applySettingsFragment9.m17430Q(selectedLevel) : null);
                        } else {
                            OptionalHolder optionalHolder = applySettingsFragment9.stealthModeHolder;
                            if (optionalHolder != null) {
                                StealthModeLevel selectedLevel2 = trackingProtectionLevel.getSelectedLevel();
                                optionalHolder.m1367e(selectedLevel2 != null ? applySettingsFragment9.m17430Q(selectedLevel2) : null);
                            }
                        }
                        entities.add(new C4631e(applySettingsFragment9, new b(applySettingsFragment9), _Arrays.m28519y0(EnumC4632f.values()), new c(applySettingsFragment9, recyclerView), C7996l.f28923J2, new d(applySettingsFragment9)));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getDnsFilters(), this.f16377i.getDnsServer(), this.f16377i.getDnsUserRules())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30624x2));
                    ApplySettingsViewModel.c.o dnsServer = this.f16377i.getDnsServer();
                    if (dnsServer != null) {
                        ApplySettingsFragment applySettingsFragment10 = this.f16376e;
                        RecyclerView recyclerView2 = this.f16378j;
                        StringBuilder sb = new StringBuilder();
                        DnsServer dnsServerM5815a = dnsServer.m5815a();
                        DnsProvider serverProvider = dnsServer.getServerProvider();
                        if (dnsServerM5815a == null || serverProvider == null) {
                            sb.append(recyclerView2.getContext().getString(C7996l.f28965K2));
                        } else {
                            sb.append(serverProvider.m6258f(applySettingsFragment10.m17420R()));
                            Intrinsics3.m34266f(sb, "append(...)");
                            sb.append('\n');
                            Intrinsics3.m34266f(sb, "append(...)");
                            sb.append(recyclerView2.getContext().getString(DnsServerTypeExtensions.m29512a(dnsServerM5815a.getType())));
                        }
                        entities.add(new C4627a(applySettingsFragment10, dnsServer, FragmentExtensions.m23996e(applySettingsFragment10, C7996l.f30065k2, new Object[0], null, 4, null), sb.toString()));
                    }
                    ApplySettingsViewModel.c.g dnsFilters = this.f16377i.getDnsFilters();
                    if (dnsFilters != null) {
                        ApplySettingsFragment applySettingsFragment11 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment11, dnsFilters, FragmentExtensions.m23996e(applySettingsFragment11, C7996l.f30022j2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.l resetDnsFilters = this.f16377i.getResetDnsFilters();
                    if (resetDnsFilters != null) {
                        ApplySettingsFragment applySettingsFragment12 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment12, resetDnsFilters, FragmentExtensions.m23996e(applySettingsFragment12, C7996l.f30280p2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.h dnsUserRules = this.f16377i.getDnsUserRules();
                    if (dnsUserRules != null) {
                        ApplySettingsFragment applySettingsFragment13 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment13, dnsUserRules, FragmentExtensions.m23996e(applySettingsFragment13, C7996l.f30108l2, new Object[0], null, 4, null), null, 4, null));
                    }
                    ApplySettingsViewModel.c.m resetDnsUserRules = this.f16377i.getResetDnsUserRules();
                    if (resetDnsUserRules != null) {
                        ApplySettingsFragment applySettingsFragment14 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment14, resetDnsUserRules, FragmentExtensions.m23996e(applySettingsFragment14, C7996l.f30323q2, new Object[0], null, 4, null), null, 4, null));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getBrowsingSecurity())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30581w2));
                    ApplySettingsViewModel.c.C10926c browsingSecurity = this.f16377i.getBrowsingSecurity();
                    if (browsingSecurity != null) {
                        ApplySettingsFragment applySettingsFragment15 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment15, browsingSecurity, FragmentExtensions.m23996e(applySettingsFragment15, C7996l.f29851f2, new Object[0], null, 4, null), null, 4, null));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getAppsToDisableFiltering())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30538v2));
                    ApplySettingsViewModel.c.b appsToDisableFiltering = this.f16377i.getAppsToDisableFiltering();
                    if (appsToDisableFiltering != null) {
                        ApplySettingsFragment applySettingsFragment16 = this.f16376e;
                        String strM23996e = FragmentExtensions.m23996e(applySettingsFragment16, C7996l.f29808e2, new Object[0], null, 4, null);
                        List list = (List) CollectionExtensions.m39815b(appsToDisableFiltering.m5816b());
                        entities.add(new C4627a(applySettingsFragment16, appsToDisableFiltering, strM23996e, list != null ? _Collections.m28223u0(list, ", ", null, null, 0, null, null, 62, null) : null));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getAllowlist())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f28538A2));
                    ApplySettingsViewModel.c.a allowlist = this.f16377i.getAllowlist();
                    if (allowlist != null) {
                        ApplySettingsFragment applySettingsFragment17 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment17, allowlist, FragmentExtensions.m23996e(applySettingsFragment17, C7996l.f28624C2, new Object[0], null, 4, null), allowlist.m5815a()));
                    }
                }
                if (this.f16376e.m17428O(this.f16377i.getSimplifiedUiMode())) {
                    entities.add(this.f16376e.new C4630d(C7996l.f30495u2));
                    ApplySettingsViewModel.c.p simplifiedUiMode = this.f16377i.getSimplifiedUiMode();
                    if (simplifiedUiMode != null) {
                        ApplySettingsFragment applySettingsFragment18 = this.f16376e;
                        entities.add(new C4627a(applySettingsFragment18, simplifiedUiMode, FragmentExtensions.m23996e(applySettingsFragment18, C7996l.f30409s2, new Object[0], null, 4, null), null, 4, null));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$k$b */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f16384e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17460a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C4630d.class)));
                divider.m8577d().m8766g(Collections4.m28627p(Reflection.m34216b(C4629c.class), Reflection.m34216b(C4630d.class), Reflection.m34216b(C4631e.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m17460a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4637k(RecyclerView recyclerView, ApplySettingsFragment applySettingsFragment, ApplySettingsViewModel.f fVar) {
            super(1);
            this.f16373e = recyclerView;
            this.f16374i = applySettingsFragment;
            this.f16375j = fVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m17455a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            ShadowExtensions2.m13023f(this.f16373e, new View[0], null, 2, null);
            linearRecycler.m8719r(new a(this.f16374i, this.f16375j, this.f16373e));
            linearRecycler.m8718q(b.f16384e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m17455a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$l */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4638l extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$l$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f16386e = new a();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11110a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11110a f16387e = new C11110a();

                public C11110a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17466c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m17467b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28667D2);
                    positive.m1757e(new DialogInterface.b() { // from class: P1.f
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ApplySettingsFragment.C4638l.a.C11110a.m17466c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17467b(buttons2);
                    return Unit.f31232a;
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17464a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(C11110a.f16387e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17464a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4638l() {
            super(1);
        }

        /* JADX INFO: renamed from: c */
        public static final void m17462c(ApplySettingsFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m17429P();
        }

        /* JADX INFO: renamed from: b */
        public final void m17463b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28753F2);
            defaultDialog.m1281o().m1315g(C7996l.f28710E2);
            defaultDialog.m1296A(a.f16386e);
            final ApplySettingsFragment applySettingsFragment = ApplySettingsFragment.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.e
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    ApplySettingsFragment.C4638l.m17462c(applySettingsFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17463b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$m */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4639m extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$m$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f16389e = new a();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11111a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11111a f16390e = new C11111a();

                public C11111a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m17473c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m17474b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28796G2);
                    positive.m1757e(new DialogInterface.b() { // from class: P1.h
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ApplySettingsFragment.C4639m.a.C11111a.m17473c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17474b(buttons2);
                    return Unit.f31232a;
                }
            }

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17471a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(C11111a.f16390e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17471a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4639m() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17469c(ApplySettingsFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m17429P();
        }

        /* JADX INFO: renamed from: b */
        public final void m17470b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28881I2);
            defaultDialog.m1281o().m1315g(C7996l.f28839H2);
            defaultDialog.m1296A(a.f16389e);
            final ApplySettingsFragment applySettingsFragment = ApplySettingsFragment.this;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.g
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    ApplySettingsFragment.C4639m.m17469c(applySettingsFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17470b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$n */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "E", "LC4/k;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4640n<E> extends Lambda implements Function1<SingleChoiceDialogPackager<E>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f16391e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<E> f16392i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<E> f16393j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<E, String> f16394k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1<E, Unit> f16395l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$n$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "E", "LD4/q;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<E>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<E> f16396e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<E> f16397i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<E, String> f16398j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<E, Unit> f16399k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "E", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "item", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Ljava/lang/Enum;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11112a extends Lambda implements Function2<ConstructRTI, E, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<E, String> f16400e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11112a(Function1<? super E, String> function1) {
                    super(2);
                    this.f16400e = function1;
                }

                /* JADX WARN: Incorrect types in method signature: (Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;TE;)V */
                /* JADX INFO: renamed from: a */
                public final void m17477a(ConstructRTI view, Enum item) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(item, "item");
                    view.setMiddleTitle(this.f16400e.invoke(item));
                    view.setCompoundButtonTalkback(this.f16400e.invoke(item));
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, Object obj) {
                    m17477a(constructRTI, (Enum) obj);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$n$a$b */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "E", "item", "Ly4/b;", "dialog", "Le7/E;", "a", "(Ljava/lang/Enum;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<E, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<E, Unit> f16401e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(Function1<? super E, Unit> function1) {
                    super(2);
                    this.f16401e = function1;
                }

                /* JADX WARN: Incorrect types in method signature: (TE;Ly4/b;)V */
                /* JADX INFO: renamed from: a */
                public final void m17478a(Enum item, Dialog dialog) {
                    Intrinsics3.m34267g(item, "item");
                    Intrinsics3.m34267g(dialog, "dialog");
                    this.f16401e.invoke(item);
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(Object obj, Dialog dialog) {
                    m17478a((Enum) obj, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends E> list, InterfaceC10177a<? extends E> interfaceC10177a, Function1<? super E, String> function1, Function1<? super E, Unit> function2) {
                super(1);
                this.f16396e = list;
                this.f16397i = interfaceC10177a;
                this.f16398j = function1;
                this.f16399k = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m17476a(Recycler3<E> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(this.f16396e);
                recycler.m1800e(this.f16397i.invoke());
                recycler.m1798c(new C11112a(this.f16398j));
                recycler.m1799d(new b(this.f16399k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                m17476a((Recycler3) obj);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4640n(int i10, List<? extends E> list, InterfaceC10177a<? extends E> interfaceC10177a, Function1<? super E, String> function1, Function1<? super E, Unit> function2) {
            super(1);
            this.f16391e = i10;
            this.f16392i = list;
            this.f16393j = interfaceC10177a;
            this.f16394k = function1;
            this.f16395l = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m17475a(SingleChoiceDialogPackager<E> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(this.f16391e);
            singleChoiceDialog.m1356A(new a(this.f16392i, this.f16393j, this.f16394k, this.f16395l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m17475a((SingleChoiceDialogPackager) obj);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4641o extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16402e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4641o(String str) {
            super(0);
            this.f16402e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16402e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4642p extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4642p(String str) {
            super(0);
            this.f16403e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f16403e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$q */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4643q extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16404e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4643q(String str) {
            super(0);
            this.f16404e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16404e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4644r extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f16405e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4644r(Fragment fragment) {
            super(0);
            this.f16405e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f16405e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4645s extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16406e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4645s(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f16406e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f16406e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4646t extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f16407e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4646t(Lazy5 lazy5) {
            super(0);
            this.f16407e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f16407e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4647u extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16408e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f16409i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4647u(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f16408e = interfaceC10177a;
            this.f16409i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16408e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f16409i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public ApplySettingsFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4641o(null));
        C4643q c4643q = new C4643q(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4645s(new C4644r(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ApplySettingsViewModel.class), new C4646t(lazy5M27661a), new C4647u(null, lazy5M27661a), c4643q);
        this.localization = LazyJVM.m27662b(new C4642p(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final Localization m17420R() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: W */
    public static final void m17421W(ApplySettingsFragment this$0, DataToApply dataToApply, RecyclerView recyclerView, View preloader, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(dataToApply, "$dataToApply");
        Intrinsics3.m34267g(recyclerView, "$recyclerView");
        Intrinsics3.m34267g(preloader, "$preloader");
        this$0.m17432T().m5804g(dataToApply, this$0.stealthModeHolder);
        Animation.m29565r(Animation.f32811a, new View[]{recyclerView}, true, new View[]{preloader}, true, null, 16, null);
    }

    /* JADX INFO: renamed from: X */
    public static final void m17422X(ApplySettingsFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m17429P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final void m17423a0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Invalid 'apply settings' configuration", null, null, new C4638l(), 4, null);
    }

    /* JADX INFO: renamed from: w */
    private final Bus m17424w() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m17428O(ApplySettingsViewModel.c<?>... settings) {
        for (ApplySettingsViewModel.c<?> cVar : settings) {
            if (cVar != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final void m17429P() {
        if (!this.shouldNavigateToEula) {
            FragmentExtensions.m23999h(this);
            return;
        }
        Navigation2.m29032x(Navigation2.f32346a, getContext(), SplashActivity.class, null, null, null, 0, 60, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final StealthModeLevel m17430Q(StealthModeLevel stealthModeLevel) {
        int i10 = C4633g.f16367b[stealthModeLevel.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return StealthModeLevel.High;
        }
        if (i10 == 3 || i10 == 4) {
            return StealthModeLevel.Ultimate;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: S */
    public final String m17431S(EnumC4632f enumC4632f, Context context) {
        String string;
        int i10 = C4633g.f16366a[enumC4632f.ordinal()];
        if (i10 == 1) {
            string = context.getString(C7996l.f29049M2);
        } else if (i10 == 2) {
            string = context.getString(C7996l.f29007L2);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(C7996l.f29091N2);
        }
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: T */
    public final ApplySettingsViewModel m17432T() {
        return (ApplySettingsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m17433U(ApplySettingsEvent event) {
        m17432T().m5811n(event.getJson());
        m17424w().mo35004d(Reflection.m34216b(ApplySettingsEvent.class));
    }

    /* JADX INFO: renamed from: V */
    public final void m17434V(final DataToApply dataToApply, View buttonsWrapper, final RecyclerView recyclerView, final View preloader) {
        Button button = (Button) buttonsWrapper.findViewById(C7990f.f27927h1);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: P1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ApplySettingsFragment.m17421W(this.f8066e, dataToApply, recyclerView, preloader, view);
                }
            });
        }
        Button button2 = (Button) buttonsWrapper.findViewById(C7990f.f27672K1);
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: P1.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ApplySettingsFragment.m17422X(this.f8072e, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Y */
    public final RecyclerAssistant m17435Y(RecyclerView recyclerView, ApplySettingsViewModel.f settingsConfiguration) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C4637k(recyclerView, this, settingsConfiguration), 2, null);
    }

    /* JADX INFO: renamed from: Z */
    public final void m17436Z(View preloader, RecyclerView recyclerView, View buttonsWrapper, ApplySettingsViewModel.f configuration) {
        Animation.m29564q(Animation.f32811a, preloader, new View[]{recyclerView, buttonsWrapper}, null, 4, null);
        m17435Y(recyclerView, configuration);
        m17434V(configuration.getDataToApply(), buttonsWrapper, recyclerView, preloader);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m17437b0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Failed to activate license during settings apply", null, null, new C4639m(), 4, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final <E extends Enum<E>> void m17438c0(InterfaceC10177a<? extends E> selectedItem, List<? extends E> items, Function1<? super E, String> getTitle, @StringRes int dialogTitle, View sourceView, Function1<? super E, Unit> selectItem) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activity, "Choice for " + selectedItem.getClass() + " on 'apply settings' screen", null, sourceView, new C4640n(dialogTitle, items, selectedItem, getTitle, selectItem), 4, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final StealthModeLevel m17439d0(EnumC4632f enumC4632f) {
        int i10 = C4633g.f16366a[enumC4632f.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            return StealthModeLevel.High;
        }
        if (i10 == 3) {
            return StealthModeLevel.Ultimate;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: e0 */
    public final EnumC4632f m17440e0(StealthModeLevel stealthModeLevel) {
        int i10 = stealthModeLevel == null ? -1 : C4633g.f16367b[stealthModeLevel.ordinal()];
        if (i10 == -1) {
            return EnumC4632f.None;
        }
        if (i10 == 1 || i10 == 2) {
            return EnumC4632f.High;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC4632f.Ultimate;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28365k0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Bus.a.m35008c(m17424w(), this.subscriptions, false, 2, null);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.subscriptions.add(m17424w().mo35002b(Reflection.m34216b(ApplySettingsEvent.class), true, true, true, new C4634h(this)));
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        View viewFindViewById = view.findViewById(C7990f.f27661J1);
        Bundle arguments = getArguments();
        this.shouldNavigateToEula = arguments != null ? arguments.getBoolean("navigate to onboarding") : false;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.remove("navigate to onboarding");
        }
        RealTimeLiveData<ApplySettingsViewModel.a> realTimeLiveDataM5809l = m17432T().m5809l();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5809l.observe(viewLifecycleOwner, new C4636j(new C4635i(animationView, recyclerView, viewFindViewById)));
        ApplySettingsViewModel.m5803o(m17432T(), null, 1, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$a */
    /* JADX INFO: compiled from: ApplySettingsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B'\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;", "LN4/o;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "LI2/j$c;", "settingKey", "", "title", "summary", "<init>", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment;LI2/j$c;Ljava/lang/String;Ljava/lang/String;)V", "g", "LI2/j$c;", IntegerTokenConverter.CONVERTER_KEY, "()LI2/j$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4627a extends C1377o<C4627a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ApplySettingsViewModel.c<?> settingKey;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ ApplySettingsFragment f16333h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$a$a */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f16334e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16335i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ApplySettingsFragment f16336j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ApplySettingsViewModel.c<?> f16337k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ApplySettingsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11106a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ApplySettingsFragment f16338e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ApplySettingsViewModel.c<?> f16339i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11106a(ApplySettingsFragment applySettingsFragment, ApplySettingsViewModel.c<?> cVar) {
                    super(1);
                    this.f16338e = applySettingsFragment;
                    this.f16339i = cVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m17443a(boolean z9) {
                    this.f16338e.m17432T().m5813q(this.f16339i, z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m17443a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, ApplySettingsFragment applySettingsFragment, ApplySettingsViewModel.c<?> cVar) {
                super(3);
                this.f16334e = str;
                this.f16335i = str2;
                this.f16336j = applySettingsFragment;
                this.f16337k = cVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m17442a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f16334e);
                view.setMiddleSummaryMaxLines(4);
                view.setMiddleSummaryEllipsize(Ellipsize.End);
                view.setMiddleSummary(this.f16335i);
                view.m24260t(this.f16336j.m17432T().m5812p(this.f16337k), new C11106a(this.f16336j, this.f16337k));
                view.setCompoundButtonTalkback(this.f16334e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                m17442a(aVar, constructCTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.ApplySettingsFragment$a$b */
        /* JADX INFO: compiled from: ApplySettingsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;", "Lcom/adguard/android/ui/fragment/ApplySettingsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/ApplySettingsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4627a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ApplySettingsViewModel.c<?> f16340e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ApplySettingsViewModel.c<?> cVar) {
                super(1);
                this.f16340e = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4627a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.m17441i().getClass() == this.f16340e.getClass());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4627a(ApplySettingsFragment applySettingsFragment, ApplySettingsViewModel.c<?> settingKey, String title, String str) {
            super(new a(title, str, applySettingsFragment, settingKey), null, new b(settingKey), null, false, 26, null);
            Intrinsics3.m34267g(settingKey, "settingKey");
            Intrinsics3.m34267g(title, "title");
            this.f16333h = applySettingsFragment;
            this.settingKey = settingKey;
        }

        /* JADX INFO: renamed from: i */
        public final ApplySettingsViewModel.c<?> m17441i() {
            return this.settingKey;
        }

        public /* synthetic */ C4627a(ApplySettingsFragment applySettingsFragment, ApplySettingsViewModel.c cVar, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(applySettingsFragment, cVar, str, (i10 & 4) != 0 ? null : str2);
        }
    }
}
