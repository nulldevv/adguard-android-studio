package com.adguard.android.p269ui.fragment.p271tv.dev_only;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.p269ui.fragment.p271tv.dev_only.TvDevOnlyFragment;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import p016B6.InterfaceC0107a;
import p056G1.TvFocusableNavigationFragment;
import p058G3.TvDialog3;
import p181U0.SettingsManager;
import p263c4.Clipboard;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p439t.DevSettingsManager;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDevOnlyFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010 R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010 ¨\u0006+"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/dev_only/TvDevOnlyFragment;", "LG1/J;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lt/a;", "j", "Lm6/g;", "s", "()Lt/a;", "devSettingsManager", "LU0/a;", "k", "t", "()LU0/a;", "settingsManager", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "l", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "developerNameView", "customTelemetryUrlView", "n", "crashAppView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "showSettingsView", "p", "applicationIdView", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDevOnlyFragment extends TvFocusableNavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 devSettingsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public ConstructITI developerNameView;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ConstructITI customTelemetryUrlView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstructITI crashAppView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TvConstructITS showSettingsView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructITI applicationIdView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$a */
    /* JADX INFO: compiled from: TvDevOnlyFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3979a extends Lambda implements Function1<Boolean, Unit> {
        public C3979a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11542a(boolean z9) {
            TvDevOnlyFragment.this.m11541s().m24262f(z9);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11542a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3980b extends Lambda implements InterfaceC0107a<DevSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10324e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3980b(String str) {
            super(0);
            this.f10324e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, t.a] */
        @Override // p016B6.InterfaceC0107a
        public final DevSettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(DevSettingsManager.class), this.f10324e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.dev_only.TvDevOnlyFragment$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3981c extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10325e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3981c(String str) {
            super(0);
            this.f10325e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f10325e);
        }
    }

    public TvDevOnlyFragment() {
        DI di = DI.f21784a;
        this.devSettingsManager = LazyJVM.m21605a(new C3980b(null));
        this.settingsManager = LazyJVM.m21605a(new C3981c(null));
    }

    /* JADX INFO: renamed from: t */
    private final SettingsManager m11536t() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: u */
    public static final void m11537u(TvDevOnlyFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            Lifecycle lifecycle = this$0.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            TvDialog3.m1732d("TV dev name fragment", activity, lifecycle, C5312g.f12489l, 0, null, view, 48, null);
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m11538v(TvDevOnlyFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            Lifecycle lifecycle = this$0.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            TvDialog3.m1732d("TV custom telemetry url", activity, lifecycle, C5312g.f12488k, 0, null, view, 48, null);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m11539w(TvDevOnlyFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            Lifecycle lifecycle = this$0.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            TvDialog3.m1732d("TV crash app fragment", activity, lifecycle, C5312g.f12487j, 0, null, view, 48, null);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m11540x(View view, TvDevOnlyFragment this$0, View view2) {
        Intrinsics.m19859f(view, "$view");
        Intrinsics.m19859f(this$0, "this$0");
        Clipboard clipboard = Clipboard.f8510a;
        Context applicationContext = view.getContext().getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        Intrinsics.m19856c(view2);
        Clipboard.m10250b(clipboard, applicationContext, view2, this$0.m11536t().mo6427A0(), 0, 8, null);
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View mo1672m() {
        return this.developerNameView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12409Q, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.developerNameView = (ConstructITI) view.findViewById(C5310e.f12346l0);
        this.customTelemetryUrlView = (ConstructITI) view.findViewById(C5310e.f12331g0);
        this.crashAppView = (ConstructITI) view.findViewById(C5310e.f12319c0);
        this.showSettingsView = (TvConstructITS) view.findViewById(C5310e.f12371t1);
        this.applicationIdView = (ConstructITI) view.findViewById(C5310e.f12251G);
        ConstructITI constructITI = this.developerNameView;
        if (constructITI != null) {
            constructITI.setOnClickListener(new View.OnClickListener() { // from class: I1.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDevOnlyFragment.m11537u(this.f1996e, view2);
                }
            });
        }
        ConstructITI constructITI2 = this.customTelemetryUrlView;
        if (constructITI2 != null) {
            constructITI2.setOnClickListener(new View.OnClickListener() { // from class: I1.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDevOnlyFragment.m11538v(this.f1997e, view2);
                }
            });
        }
        ConstructITI constructITI3 = this.crashAppView;
        if (constructITI3 != null) {
            constructITI3.setOnClickListener(new View.OnClickListener() { // from class: I1.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDevOnlyFragment.m11539w(this.f1998e, view2);
                }
            });
        }
        TvConstructITS tvConstructITS = this.showSettingsView;
        if (tvConstructITS != null) {
            tvConstructITS.m12305k(m11541s().m24259c(), new C3979a());
        }
        ConstructITI constructITI4 = this.applicationIdView;
        if (constructITI4 != null) {
            constructITI4.setOnClickListener(new View.OnClickListener() { // from class: I1.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvDevOnlyFragment.m11540x(view, this, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: s */
    public final DevSettingsManager m11541s() {
        return (DevSettingsManager) this.devSettingsManager.getValue();
    }
}
