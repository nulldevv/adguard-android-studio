package com.adguard.android.p269ui.fragment.p271tv;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p269ui.activity.p270tv.TvAuthActivity;
import com.adguard.android.p269ui.activity.p270tv.TvLicenseOrTrialExpiredActivity;
import com.adguard.android.p269ui.view.p272tv.TvAnimatedMainSwitch;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import p012B2.ColorExtensions;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p046F0.FullFunctionalityStrategy;
import p050F4.StateBox;
import p050F4.StateBoxBuilder;
import p056G1.TvFocusableNavigationFragment;
import p058G3.TvDialog3;
import p118N0.StateInfo;
import p251b2.TvHomeViewModel;
import p263c4.Navigation2;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5307b;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p292e2.DataConverters;
import p309g.TupleDoubleDataUnitExtensions;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p454u4.DataConverter;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p464v4.InformationQuantityConverter;
import p482x2.DataHashable;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p494y4.Holder;
import p494y4.OptionalHolder;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvHomeFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003+,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010%R\u001c\u0010*\u001a\b\u0018\u00010'R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "m", "()Landroid/view/View;", "", "navGraphId", "v", "(I)V", "Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;", "expiredType", "u", "(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V", "Lb2/w;", "j", "Lm6/g;", "t", "()Lb2/w;", "vm", "LB4/f;", "k", "s", "()LB4/f;", "localization", "Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;", "l", "Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;", "protectionsStatusViewsWrapper", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvHomeFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public C3911a protectionsStatusViewsWrapper;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\t0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 ¨\u0006\""}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$a;", "", "Landroid/view/View;", "view", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Landroid/view/View;)V", "Ly4/a;", "LN0/i;", "statusInfoHolder", "Lm6/E;", "e", "(Ly4/a;)V", "LF4/a;", "Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b;", "f", "()LF4/a;", "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;", "a", "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;", "mainSwitch", "b", "LF4/a;", "stateBox", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "title", "summary", "Lkotlin/Function1;", "", "Lkotlin/jvm/functions/Function1;", "onCheckedChangeListener", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3911a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final TvAnimatedMainSwitch mainSwitch;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public StateBox<Object, EnumC3912b> stateBox;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final TextView title;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final TextView summary;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Function1<Boolean, Unit> onCheckedChangeListener;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ TvHomeFragment f10121f;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$a */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f10122a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Paused.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f10122a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$b */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "checked", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TvHomeFragment f10123e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(TvHomeFragment tvHomeFragment) {
                super(1);
                this.f10123e = tvHomeFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m11437a(boolean z9) {
                if (z9) {
                    this.f10123e.m11428t().m9980v();
                } else {
                    this.f10123e.m11428t().m9981w();
                }
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m11437a(bool.booleanValue());
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$c */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Object, Unit> {
            public c() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics.m19859f(it, "it");
                C3911a.this.getMainSwitch().setAlpha(0.0f);
                C3911a.this.title.setAlpha(0.0f);
                C3911a.this.summary.setAlpha(0.0f);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$d */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Object, Unit> {
            public d() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics.m19859f(it, "it");
                Animation.m14335h(Animation.f12118a, new View[]{C3911a.this.getMainSwitch(), C3911a.this.title, C3911a.this.summary}, false, 0L, 6, null);
                C3911a.this.title.setText(C5315j.f12551G0);
                C3911a.this.summary.setText(C5315j.f12533D0);
                C3911a.this.getMainSwitch().m11747e(false, false, C3911a.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$e */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<Object, Unit> {
            public e() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics.m19859f(it, "it");
                Animation.m14335h(Animation.f12118a, new View[]{C3911a.this.getMainSwitch(), C3911a.this.title, C3911a.this.summary}, false, 0L, 6, null);
                C3911a.this.title.setText(C5315j.f12569J0);
                C3911a.this.summary.setText(C5315j.f12539E0);
                C3911a.this.getMainSwitch().m11747e(true, false, C3911a.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$f */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<Object, Unit> {
            public f() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics.m19859f(it, "it");
                Animation.m14335h(Animation.f12118a, new View[]{C3911a.this.getMainSwitch(), C3911a.this.title, C3911a.this.summary}, false, 0L, 6, null);
                C3911a.this.title.setText(C5315j.f12557H0);
                C3911a.this.summary.setText(C5315j.f12803x3);
                C3911a.this.getMainSwitch().m11747e(true, true, C3911a.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$g */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<Object, Unit> {
            public g() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics.m19859f(it, "it");
                Animation.m14335h(Animation.f12118a, new View[]{C3911a.this.getMainSwitch(), C3911a.this.title, C3911a.this.summary}, false, 0L, 6, null);
                C3911a.this.title.setText(C5315j.f12563I0);
                C3911a.this.summary.setText(C5315j.f12533D0);
                C3911a.this.getMainSwitch().m11747e(false, true, C3911a.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$a$h */
        /* JADX INFO: compiled from: TvHomeFragment.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<Object, Unit> {
            public h() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics.m19859f(it, "it");
                Animation.m14335h(Animation.f12118a, new View[]{C3911a.this.getMainSwitch(), C3911a.this.title, C3911a.this.summary}, false, 0L, 6, null);
                C3911a.this.title.setText(C5315j.f12563I0);
                C3911a.this.summary.setText(C5315j.f12545F0);
                C3911a.this.getMainSwitch().m11747e(false, true, C3911a.this.onCheckedChangeListener);
            }
        }

        public C3911a(TvHomeFragment tvHomeFragment, View view) {
            Intrinsics.m19859f(view, "view");
            this.f10121f = tvHomeFragment;
            View viewFindViewById = view.findViewById(C5310e.f12294U0);
            Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
            this.mainSwitch = (TvAnimatedMainSwitch) viewFindViewById;
            View viewFindViewById2 = view.findViewById(C5310e.f12250F1);
            Intrinsics.m19858e(viewFindViewById2, "findViewById(...)");
            this.title = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(C5310e.f12389z1);
            Intrinsics.m19858e(viewFindViewById3, "findViewById(...)");
            this.summary = (TextView) viewFindViewById3;
            this.onCheckedChangeListener = new b(tvHomeFragment);
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final TvAnimatedMainSwitch getMainSwitch() {
            return this.mainSwitch;
        }

        /* JADX INFO: renamed from: e */
        public final void m11435e(Holder<StateInfo> statusInfoHolder) {
            Intrinsics.m19859f(statusInfoHolder, "statusInfoHolder");
            StateBox<Object, EnumC3912b> stateBoxM11436f = this.stateBox;
            if (stateBoxM11436f == null) {
                stateBoxM11436f = m11436f();
            }
            StateInfo stateInfoM26194a = statusInfoHolder.m26194a();
            int i9 = a.f10122a[stateInfoM26194a.getState().ordinal()];
            if (i9 == 1) {
                stateBoxM11436f.m1634a(EnumC3912b.Disabled);
                return;
            }
            if (i9 != 2) {
                if (i9 != 3) {
                    stateBoxM11436f.m1634a(EnumC3912b.Enabled);
                    return;
                } else {
                    stateBoxM11436f.m1634a(EnumC3912b.Enabling);
                    return;
                }
            }
            if (Intrinsics.m19854a(stateInfoM26194a.getPauseReason(), StateInfo.c.C7701c.f3761a)) {
                stateBoxM11436f.m1634a(EnumC3912b.PausedDueToThirdPartyVpn);
            } else {
                stateBoxM11436f.m1634a(EnumC3912b.Paused);
            }
        }

        /* JADX INFO: renamed from: f */
        public final StateBox<Object, EnumC3912b> m11436f() {
            StateBoxBuilder stateBoxBuilder = new StateBoxBuilder(new Object());
            EnumC3912b enumC3912b = EnumC3912b.Initial;
            return stateBoxBuilder.m1636a(enumC3912b, new c()).m1636a(EnumC3912b.Disabled, new d()).m1636a(EnumC3912b.Enabling, new e()).m1636a(EnumC3912b.Enabled, new f()).m1636a(EnumC3912b.Paused, new g()).m1636a(EnumC3912b.PausedDueToThirdPartyVpn, new h()).m1638c(enumC3912b);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$b */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$b;", "", "Lx2/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Initial", "Disabled", "Enabling", "Enabled", "Paused", "PausedDueToThirdPartyVpn", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3912b implements DataHashable {
        Initial,
        Disabled,
        Enabling,
        Enabled,
        Paused,
        PausedDueToThirdPartyVpn;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3912b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$c */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0012\u001a\u00020\b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvHomeFragment$c;", "", "Landroid/view/View;", "view", "<init>", "(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Landroid/view/View;)V", "Lb2/w$c;", "configuration", "Lm6/E;", "a", "(Lb2/w$c;)V", "Landroidx/cardview/widget/CardView;", "", "nameStatistic", "", "valueStatistic", TypedValues.Custom.S_COLOR, "drawable", "b", "(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V", "Landroidx/cardview/widget/CardView;", "totalRequests", "adsBlocked", "c", "trackersBlocked", DateTokenConverter.CONVERTER_KEY, "dataSaved", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "e", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class C3913c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final CardView totalRequests;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final CardView adsBlocked;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final CardView trackersBlocked;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final CardView dataSaved;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public AnimationView progress;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ TvHomeFragment f10135f;

        public C3913c(TvHomeFragment tvHomeFragment, View view) {
            Intrinsics.m19859f(view, "view");
            this.f10135f = tvHomeFragment;
            View viewFindViewById = view.findViewById(C5310e.f12256H1);
            Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
            this.totalRequests = (CardView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(C5310e.f12387z);
            Intrinsics.m19858e(viewFindViewById2, "findViewById(...)");
            this.adsBlocked = (CardView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(C5310e.f12259I1);
            Intrinsics.m19858e(viewFindViewById3, "findViewById(...)");
            this.trackersBlocked = (CardView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(C5310e.f12334h0);
            Intrinsics.m19858e(viewFindViewById4, "findViewById(...)");
            this.dataSaved = (CardView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(C5310e.f12326e1);
            Intrinsics.m19858e(viewFindViewById5, "findViewById(...)");
            this.progress = (AnimationView) viewFindViewById5;
        }

        /* JADX INFO: renamed from: a */
        public final void m11438a(TvHomeViewModel.StatisticsConfiguration configuration) {
            Intrinsics.m19859f(configuration, "configuration");
            Context context = this.f10135f.getContext();
            if (context == null) {
                return;
            }
            CardView cardView = this.totalRequests;
            int i9 = C5315j.f12791v3;
            DataConverters dataConverters = DataConverters.f12864a;
            Localization localizationM11427s = this.f10135f.m11427s();
            DataConverters.a aVar = DataConverters.a.SinceMillions;
            m11439b(cardView, i9, TupleDoubleDataUnitExtensions.m15004b(DataConverter.m25125b(dataConverters.m14483a(localizationM11427s, aVar), configuration.getTotalRequests(), 0, 2, null), context), C5307b.f12204m, C5309d.f12224r);
            m11439b(this.adsBlocked, C5315j.f12779t3, TupleDoubleDataUnitExtensions.m15004b(DataConverter.m25125b(dataConverters.m14483a(this.f10135f.m11427s(), aVar), configuration.getAdsBlocked(), 0, 2, null), context), C5307b.f12203l, C5309d.f12220n);
            m11439b(this.trackersBlocked, C5315j.f12797w3, TupleDoubleDataUnitExtensions.m15004b(DataConverter.m25125b(dataConverters.m14483a(this.f10135f.m11427s(), aVar), configuration.getTrackersBlocked(), 0, 2, null), context), C5307b.f12205n, C5309d.f12225s);
            m11439b(this.dataSaved, C5315j.f12785u3, TupleDoubleDataUnitExtensions.m15006d(DataConverter.m25125b(new InformationQuantityConverter(), configuration.getSavedDataUsage(), 0, 2, null), context), C5307b.f12201j, C5309d.f12216j);
            Animation.m14340p(Animation.f12118a, new View[]{this.progress}, false, new View[]{this.totalRequests, this.adsBlocked, this.trackersBlocked, this.dataSaved}, false, null, 26, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m11439b(CardView cardView, int i9, String str, int i10, int i11) {
            TextView textView = (TextView) cardView.findViewById(C5310e.f12316b0);
            textView.setText(str);
            Context context = cardView.getContext();
            Intrinsics.m19858e(context, "getContext(...)");
            textView.setTextColor(ColorExtensions.m275a(context, i10));
            ((TextView) cardView.findViewById(C5310e.f12380w1)).setText(FragmentExtensions.m12051f(this.f10135f, i9, new Object[0], null, 4, null));
            ((ImageView) cardView.findViewById(C5310e.f12243D0)).setImageDrawable(ContextCompat.getDrawable(cardView.getContext(), i11));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$d */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/b;", "Lb2/w$c;", "it", "Lm6/E;", "a", "(Ly4/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3914d extends Lambda implements Function1<OptionalHolder<TvHomeViewModel.StatisticsConfiguration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3913c f10136e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3914d(C3913c c3913c) {
            super(1);
            this.f10136e = c3913c;
        }

        /* JADX INFO: renamed from: a */
        public final void m11440a(OptionalHolder<TvHomeViewModel.StatisticsConfiguration> it) {
            Intrinsics.m19859f(it, "it");
            C3913c c3913c = this.f10136e;
            TvHomeViewModel.StatisticsConfiguration statisticsConfigurationM26196a = it.m26196a();
            if (statisticsConfigurationM26196a == null) {
                return;
            }
            c3913c.m11438a(statisticsConfigurationM26196a);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TvHomeViewModel.StatisticsConfiguration> optionalHolder) {
            m11440a(optionalHolder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$e */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LF0/b;", "it", "Lm6/E;", "a", "(LF0/b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3915e extends Lambda implements Function1<FullFunctionalityStrategy, Unit> {
        public C3915e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11441a(FullFunctionalityStrategy it) {
            Intrinsics.m19859f(it, "it");
            if (it.getFullFunctionality()) {
                return;
            }
            if (it instanceof FullFunctionalityStrategy.a) {
                FragmentActivity activity = TvHomeFragment.this.getActivity();
                if (activity == null) {
                    return;
                }
                Navigation2.m10260i(Navigation2.f8517a, activity, TvAuthActivity.class, null, null, null, 0, 60, null);
                activity.finish();
                return;
            }
            if (it instanceof FullFunctionalityStrategy.d) {
                TvHomeFragment.this.m11429u(TvLicenseOrTrialExpiredActivity.EnumC3711b.Trial);
            } else if (it instanceof FullFunctionalityStrategy.b) {
                TvHomeFragment.this.m11429u(TvLicenseOrTrialExpiredActivity.EnumC3711b.License);
            } else {
                boolean z9 = it instanceof FullFunctionalityStrategy.c;
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(FullFunctionalityStrategy fullFunctionalityStrategy) {
            m11441a(fullFunctionalityStrategy);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$f */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly4/a;", "LN0/i;", "it", "Lm6/E;", "a", "(Ly4/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3916f extends Lambda implements Function1<Holder<StateInfo>, Unit> {
        public C3916f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11442a(Holder<StateInfo> it) {
            Intrinsics.m19859f(it, "it");
            C3911a c3911a = TvHomeFragment.this.protectionsStatusViewsWrapper;
            if (c3911a != null) {
                c3911a.m11435e(it);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Holder<StateInfo> holder) {
            m11442a(holder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$g */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/w$d;", "effect", "Lm6/E;", "a", "(Lb2/w$d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3917g extends Lambda implements Function1<TvHomeViewModel.d, Unit> {
        public C3917g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11443a(TvHomeViewModel.d effect) {
            Intrinsics.m19859f(effect, "effect");
            if (Intrinsics.m19854a(effect, TvHomeViewModel.d.a.f8251a)) {
                TvHomeFragment.this.m11430v(C5312g.f12499v);
            } else if (Intrinsics.m19854a(effect, TvHomeViewModel.d.b.f8252a)) {
                TvHomeFragment.this.m11430v(C5312g.f12500w);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvHomeViewModel.d dVar) {
            m11443a(dVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$h */
    /* JADX INFO: compiled from: TvHomeFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3918h implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10140a;

        public C3918h(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10140a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10140a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10140a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3919i extends Lambda implements InterfaceC0107a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10141e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3919i(String str) {
            super(0);
            this.f10141e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B4.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final Localization invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Localization.class), this.f10141e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$j */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3920j extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10142e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3920j(String str) {
            super(0);
            this.f10142e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10142e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3921k extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10143e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3921k(Fragment fragment) {
            super(0);
            this.f10143e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10143e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3922l extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10144e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3922l(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10144e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10144e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3923m extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10145e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3923m(Lazy5 lazy5) {
            super(0);
            this.f10145e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10145e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvHomeFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3924n extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10146e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10147i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3924n(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10146e = interfaceC0107a;
            this.f10147i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10146e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10147i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvHomeFragment() {
        C3920j c3920j = new C3920j(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3922l(new C3921k(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvHomeViewModel.class), new C3923m(lazy5M21606b), new C3924n(null, lazy5M21606b), c3920j);
        DI di = DI.f21784a;
        this.localization = LazyJVM.m21605a(new C3919i(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final Localization m11427s() {
        return (Localization) this.localization.getValue();
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View getPrivacyPolicy() {
        C3911a c3911a = this.protectionsStatusViewsWrapper;
        if (c3911a != null) {
            return c3911a.getMainSwitch();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12412T, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11428t().m9978t();
        m11428t().m9979u();
        m11428t().m9977s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C3913c c3913c = new C3913c(this, view);
        this.protectionsStatusViewsWrapper = new C3911a(this, view);
        RealTimeLiveData<OptionalHolder<TvHomeViewModel.StatisticsConfiguration>> realTimeLiveDataM9973o = m11428t().m9973o();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9973o.observe(viewLifecycleOwner, new C3918h(new C3914d(c3913c)));
        RealTimeLiveData<FullFunctionalityStrategy> realTimeLiveDataM9970l = m11428t().m9970l();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9970l.observe(viewLifecycleOwner2, new C3918h(new C3915e()));
        C3911a c3911a = this.protectionsStatusViewsWrapper;
        if (c3911a != null) {
            c3911a.m11435e(m11428t().m9969k());
        }
        RealTimeLiveData<Holder<StateInfo>> realTimeLiveDataM9971m = m11428t().m9971m();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9971m.observe(viewLifecycleOwner3, new C3918h(new C3916f()));
        m11428t().m9976r();
        RealTimeLiveData<TvHomeViewModel.d> realTimeLiveDataM9974p = m11428t().m9974p();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9974p.observe(viewLifecycleOwner4, new C3918h(new C3917g()));
    }

    /* JADX INFO: renamed from: t */
    public final TvHomeViewModel m11428t() {
        return (TvHomeViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final void m11429u(TvLicenseOrTrialExpiredActivity.EnumC3711b expiredType) {
        Navigation2 navigation2 = Navigation2.f8517a;
        Context context = getContext();
        Bundle bundle = new Bundle();
        bundle.putSerializable("expired_type_key", expiredType);
        Unit unit = Unit.f18551a;
        Navigation2.m10260i(navigation2, context, TvLicenseOrTrialExpiredActivity.class, bundle, null, null, 0, 56, null);
        m11428t().m9981w();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m11430v(int navGraphId) {
        FragmentActivity activity;
        if (m11428t().m9968j() && (activity = getActivity()) != null) {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            TvDialog3.m1732d("Stale integration update", activity, lifecycle, navGraphId, 0, null, getPrivacyPolicy(), 48, null);
        }
    }
}
