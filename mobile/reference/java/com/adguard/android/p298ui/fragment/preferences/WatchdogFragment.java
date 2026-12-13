package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentActivity;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p139N8.StringNumberConversions;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p262a1.SettingsManager;
import p266a5.Snack;
import p278b2.RelatedToWatchdog;
import p278b2.RelatedToWatchdogExtension;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p425o.AndroidPermissionManager;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: WatchdogFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J'\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00104\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/WatchdogFragment;", "LP1/j;", "Lb2/m0;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "I", "H", "", TypedValues.Cycle.S_WAVE_PERIOD, "Le7/n;", "", "", "K", "(Ljava/lang/String;)Le7/n;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "watchdog", "J", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V", "La1/a;", "m", "Le7/g;", "G", "()La1/a;", "settingsManager", "Lo/a;", "n", "F", "()Lo/a;", "androidPermissionManager", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "q", "Z", "scheduledExactAlarmsAccess", "r", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WatchdogFragment extends BackButtonTelemetryTrackingFragment implements RelatedToWatchdog {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 androidPermissionManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructITS watchdog;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public boolean scheduledExactAlarmsAccess;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$b */
    /* JADX INFO: compiled from: WatchdogFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5404b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f18982e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5404b(View view) {
            super(0);
            this.f18982e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            new Snack(this.f18982e).m14362r(C7996l.f28828Gs);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$d */
    /* JADX INFO: compiled from: WatchdogFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5406d extends Lambda implements InterfaceC10177a<Unit> {
        public C5406d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            WatchdogFragment.this.m19572H();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$e */
    /* JADX INFO: compiled from: WatchdogFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5407e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5407e f18986e = new C5407e();

        public C5407e() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$f */
    /* JADX INFO: compiled from: WatchdogFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5408f extends Lambda implements InterfaceC10177a<Boolean> {
        public C5408f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(!WatchdogFragment.this.scheduledExactAlarmsAccess);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$g */
    /* JADX INFO: compiled from: WatchdogFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "enabled", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5409g extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructITS f18989i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a */
        /* JADX INFO: compiled from: WatchdogFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f18990e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ConstructITS f18991i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WatchdogFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11240a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITS f18992e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11240a(ConstructITS constructITS) {
                    super(0);
                    this.f18992e = constructITS;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    new Snack(this.f18992e).m14362r(C7996l.f28828Gs);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FragmentActivity fragmentActivity, ConstructITS constructITS) {
                super(0);
                this.f18990e = fragmentActivity;
                this.f18991i = constructITS;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29029i(Navigation2.f32346a, this.f18990e, new C11240a(this.f18991i), null, 4, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5409g(ConstructITS constructITS) {
            super(1);
            this.f18989i = constructITS;
        }

        /* JADX INFO: renamed from: a */
        public final void m19576a(boolean z9) {
            if (WatchdogFragment.this.scheduledExactAlarmsAccess) {
                WatchdogFragment.this.m19570G().mo14254M9(z9);
                return;
            }
            this.f18989i.setCheckedQuietly(false);
            FragmentActivity activity = WatchdogFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            WatchdogFragment watchdogFragment = WatchdogFragment.this;
            ConstructITS constructITS = this.f18989i;
            RelatedToWatchdogExtension.m15305a(watchdogFragment, activity, constructITS, new a(activity, constructITS));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m19576a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5410h extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18993e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5410h(String str) {
            super(0);
            this.f18993e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f18993e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5411i extends Lambda implements InterfaceC10177a<AndroidPermissionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18994e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5411i(String str) {
            super(0);
            this.f18994e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, o.a] */
        @Override // p488t7.InterfaceC10177a
        public final AndroidPermissionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(AndroidPermissionManager.class), this.f18994e);
        }
    }

    public WatchdogFragment() {
        DI di = DI.f41138a;
        this.settingsManager = LazyJVM.m27662b(new C5410h(null));
        this.androidPermissionManager = LazyJVM.m27662b(new C5411i(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final SettingsManager m19570G() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final AndroidPermissionManager m19571F() {
        return (AndroidPermissionManager) this.androidPermissionManager.getValue();
    }

    /* JADX INFO: renamed from: H */
    public final void m19572H() {
        View view;
        FragmentActivity activity = getActivity();
        if (activity == null || (view = getView()) == null) {
            return;
        }
        Navigation2.m29029i(Navigation2.f32346a, activity, new C5404b(view), null, 4, null);
    }

    /* JADX INFO: renamed from: I */
    public final void m19573I() {
        Context context;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle(context.getText(C7996l.f28870Hs), context.getText(C7996l.f28699Ds), (InterfaceC10177a) new C5406d(), (InterfaceC10177a) C5407e.f18986e, (InterfaceC10177a) new C5408f(), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null));
            View view = getView();
            this.transitiveWarningHandler = view != null ? new TransitiveWarningHandler(view, listM28616e) : null;
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m19574J(ConstructITS watchdog) {
        watchdog.m24350w(m19570G().mo14257P2() && this.scheduledExactAlarmsAccess, new C5409g(watchdog));
    }

    /* JADX INFO: renamed from: K */
    public final Tuples<Boolean, Integer> m19575K(String period) {
        Tuples<Boolean, Integer> tuples;
        if (period != null) {
            if (StringsJVM.m8997y(period)) {
                tuples = new Tuples<>(Boolean.TRUE, null);
            } else {
                Integer numM8974m = StringNumberConversions.m8974m(period);
                if (numM8974m != null) {
                    int iIntValue = numM8974m.intValue();
                    boolean z9 = false;
                    if (10 <= iIntValue && iIntValue < 301) {
                        z9 = true;
                    }
                    tuples = new Tuples<>(Boolean.valueOf(z9), Integer.valueOf(iIntValue));
                } else {
                    tuples = null;
                }
            }
            if (tuples != null) {
                return tuples;
            }
        }
        return new Tuples<>(Boolean.FALSE, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28236Q1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.scheduledExactAlarmsAccess = m19571F().mo35461a();
        ConstructITS constructITS = this.watchdog;
        if (constructITS != null) {
            m19574J(constructITS);
        }
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m105c();
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.watchdog = (ConstructITS) view.findViewById(C7990f.f27790U9);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f28032q7);
        constructLEIT.setText(String.valueOf(m19570G().mo14247I1()));
        Intrinsics3.m34264d(constructLEIT);
        constructLEIT.mo23417k(new C5405c(constructLEIT));
        m19573I();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.WatchdogFragment$c */
    /* JADX INFO: compiled from: InputExtensions.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/preferences/WatchdogFragment$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5405c implements TextWatcher {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f18984i;

        public C5405c(ConstructLEIT constructLEIT) {
            this.f18984i = constructLEIT;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Tuples tuplesM19575K = WatchdogFragment.this.m19575K(this.f18984i.getTrimmedText());
            boolean zBooleanValue = ((Boolean) tuplesM19575K.m27664a()).booleanValue();
            Integer num = (Integer) tuplesM19575K.m27665b();
            if (zBooleanValue) {
                WatchdogFragment.this.m19570G().mo14269c3(num);
            } else {
                this.f18984i.m24367y(C7996l.f28912Is, 1);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }
}
