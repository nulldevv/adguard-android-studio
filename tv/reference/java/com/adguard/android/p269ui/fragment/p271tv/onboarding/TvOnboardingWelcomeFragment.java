package com.adguard.android.p269ui.fragment.p271tv.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ScrollView;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.adguard.android.p269ui.fragment.p271tv.onboarding.TvOnboardingWelcomeFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.TvExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITC;
import p016B6.InterfaceC0107a;
import p111M2.EventsManager;
import p181U0.SettingsManager;
import p202W3.NavigationFragment;
import p289e.C5310e;
import p289e.C5311f;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvOnboardingWelcomeFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\u00170\u00172\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\n \u0018*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\n \u0018*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\n \u0018*\u0004\u0018\u00010\u001c0\u001c2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010 J\u001b\u0010\"\u001a\u00020\u000e*\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010;¨\u0006?"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/onboarding/TvOnboardingWelcomeFragment;", "LW3/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/navigation/NavController;", "currentNavController", "", "destinationId", "p", "(Landroid/view/View;Landroidx/navigation/NavController;I)V", "Landroid/widget/Button;", "kotlin.jvm.PlatformType", "t", "(Landroid/view/View;)Landroid/widget/Button;", "continueButton", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "w", "(Landroid/view/View;Landroid/widget/Button;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "x", "(Landroid/view/View;)Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "v", "q", "(Landroid/view/View;I)V", "LU0/a;", "j", "Lm6/g;", "s", "()LU0/a;", "settingsManager", "LM2/s;", "k", "r", "()LM2/s;", "eventsManager", "l", "Landroid/widget/Button;", "button", "m", "Landroid/view/View;", "topShadow", "n", "bottomShadow", "Landroid/widget/ScrollView;", "o", "Landroid/widget/ScrollView;", "scrollView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITC;", "privacyPolicy", "technicalData", "crashReports", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvOnboardingWelcomeFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 eventsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Button button;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public View topShadow;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public View bottomShadow;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ScrollView scrollView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TvConstructITC privacyPolicy;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TvConstructITC technicalData;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public TvConstructITC crashReports;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$a */
    /* JADX INFO: compiled from: TvOnboardingWelcomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4003a extends Lambda implements Function1<Boolean, Unit> {
        public C4003a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11571a(boolean z9) {
            TvOnboardingWelcomeFragment.this.m11563s().mo6445b1(z9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11571a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$b */
    /* JADX INFO: compiled from: TvOnboardingWelcomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4004b extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Button f10384e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvOnboardingWelcomeFragment f10385i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4004b(Button button, TvOnboardingWelcomeFragment tvOnboardingWelcomeFragment) {
            super(1);
            this.f10384e = button;
            this.f10385i = tvOnboardingWelcomeFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m11572a(boolean z9) {
            Button button = this.f10384e;
            if (button != null) {
                button.setEnabled(z9);
            }
            Button button2 = this.f10384e;
            if (button2 != null) {
                button2.setFocusable(z9);
            }
            this.f10385i.m11563s().mo6462w0(z9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11572a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$c */
    /* JADX INFO: compiled from: TvOnboardingWelcomeFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4005c extends Lambda implements Function1<Boolean, Unit> {
        public C4005c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11573a(boolean z9) {
            TvOnboardingWelcomeFragment.this.m11563s().mo6438Q0(z9);
            if (z9) {
                TvOnboardingWelcomeFragment.this.m11562r().mo4041a();
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11573a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4006d extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10387e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4006d(String str) {
            super(0);
            this.f10387e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f10387e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.onboarding.TvOnboardingWelcomeFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4007e extends Lambda implements InterfaceC0107a<EventsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10388e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4007e(String str) {
            super(0);
            this.f10388e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [M2.s, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final EventsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(EventsManager.class), this.f10388e);
        }
    }

    public TvOnboardingWelcomeFragment() {
        DI di = DI.f21784a;
        this.settingsManager = LazyJVM.m21605a(new C4006d(null));
        this.eventsManager = LazyJVM.m21605a(new C4007e(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final EventsManager m11562r() {
        return (EventsManager) this.eventsManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final SettingsManager m11563s() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: u */
    public static final void m11564u(TvOnboardingWelcomeFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19856c(view);
        this$0.m11566q(view, C5310e.f12339j);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12424c0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.topShadow = view.findViewById(C5310e.f12253G1);
        this.bottomShadow = view.findViewById(C5310e.f12266L);
        this.scrollView = (ScrollView) view.findViewById(C5310e.f12362q1);
        this.privacyPolicy = (TvConstructITC) view.findViewById(C5310e.f12323d1);
        this.technicalData = (TvConstructITC) view.findViewById(C5310e.f12247E1);
        this.crashReports = (TvConstructITC) view.findViewById(C5310e.f12325e0);
        this.button = m11567t(view);
        ScrollView scrollView = this.scrollView;
        if (scrollView != null) {
            TvExtensions.m12069k(scrollView, this.topShadow, this.bottomShadow);
        }
        ScrollView scrollView2 = this.scrollView;
        if (scrollView2 != null) {
            TvExtensions.m12066h(scrollView2, this.privacyPolicy, this.crashReports);
        }
        m11569w(view, this.button);
        m11570x(view);
        m11568v(view);
    }

    /* JADX INFO: renamed from: p */
    public final void m11565p(View view, NavController currentNavController, int destinationId) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null && Intrinsics.m19854a(currentNavController, Navigation.findNavController(view2))) {
            m11565p(view2, currentNavController, destinationId);
        } else {
            Intrinsics.m19857d(view2, "null cannot be cast to non-null type android.view.View");
            Navigation.findNavController(view2).navigate(destinationId);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11566q(View view, int i9) {
        m11565p(view, Navigation.findNavController(view), i9);
    }

    /* JADX INFO: renamed from: t */
    public final Button m11567t(View view) {
        Button button = (Button) view.findViewById(C5310e.f12272N);
        button.setEnabled(m11563s().mo6440T());
        button.setFocusable(m11563s().mo6440T());
        button.setOnClickListener(new View.OnClickListener() { // from class: J1.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvOnboardingWelcomeFragment.m11564u(this.f2430e, view2);
            }
        });
        return button;
    }

    /* JADX INFO: renamed from: v */
    public final TvConstructITC m11568v(View view) {
        TvConstructITC tvConstructITC = (TvConstructITC) view.findViewById(C5310e.f12325e0);
        tvConstructITC.m12295m(m11563s().mo6450f(), new C4003a());
        return tvConstructITC;
    }

    /* JADX INFO: renamed from: w */
    public final TvConstructITC m11569w(View view, Button continueButton) {
        TvConstructITC tvConstructITC = (TvConstructITC) view.findViewById(C5310e.f12323d1);
        tvConstructITC.m12295m(m11563s().mo6440T(), new C4004b(continueButton, this));
        return tvConstructITC;
    }

    /* JADX INFO: renamed from: x */
    public final TvConstructITC m11570x(View view) {
        TvConstructITC tvConstructITC = (TvConstructITC) view.findViewById(C5310e.f12247E1);
        tvConstructITC.m12295m(m11563s().mo6455m(), new C4005c());
        return tvConstructITC;
    }
}
