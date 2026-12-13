package com.adguard.android.p269ui.fragment.p271tv;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.adguard.android.p269ui.fragment.p271tv.TvDialogQuitFragment;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p058G3.TvDialogFragment;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p319h.ApplicationExitManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvDialogQuitFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvDialogQuitFragment;", "LG3/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "m", "()Landroid/view/View;", "Lh/a;", "j", "Lm6/g;", "t", "()Lh/a;", "exitManager", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "quit", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogQuitFragment extends TvDialogFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 exitManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public ConstructITI quit;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogQuitFragment$a */
    /* JADX INFO: compiled from: TvDialogQuitFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3870a extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f10034e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3870a(AnimationView animationView) {
            super(0);
            this.f10034e = animationView;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f10034e.m12131d();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvDialogQuitFragment$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3871b extends Lambda implements InterfaceC0107a<ApplicationExitManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10035e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3871b(String str) {
            super(0);
            this.f10035e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [h.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ApplicationExitManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ApplicationExitManager.class), this.f10035e);
        }
    }

    public TvDialogQuitFragment() {
        DI di = DI.f21784a;
        this.exitManager = LazyJVM.m21605a(new C3871b(null));
    }

    /* JADX INFO: renamed from: u */
    public static final void m11355u(TvDialogQuitFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.dismiss();
    }

    /* JADX INFO: renamed from: v */
    public static final void m11356v(TvDialogQuitFragment this$0, ConstructITI constructITI, AnimationView animationView, View view) {
        List<ActivityManager.AppTask> appTasks;
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Animation.m14340p(Animation.f12118a, new View[]{view, constructITI}, false, new View[]{animationView}, false, new C3870a(animationView), 10, null);
        Object systemService = activity.getSystemService("activity");
        Unit unit = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
            Iterator<T> it = appTasks.iterator();
            while (it.hasNext()) {
                ((ActivityManager.AppTask) it.next()).finishAndRemoveTask();
            }
            unit = Unit.f18551a;
        }
        if (unit == null) {
            activity.finishAndRemoveTask();
        }
        ApplicationExitManager applicationExitManagerM11357t = this$0.m11357t();
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
        applicationExitManagerM11357t.mo15248a(applicationContext);
    }

    @Override // p193V3.TvFocusableNavigationFragment2
    /* JADX INFO: renamed from: m */
    public View getDisable() {
        return this.quit;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12457t, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final AnimationView animationView = (AnimationView) view.findViewById(C5310e.f12326e1);
        final ConstructITI constructITI = (ConstructITI) view.findViewById(C5310e.f12284R);
        constructITI.setOnClickListener(new View.OnClickListener() { // from class: G1.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvDialogQuitFragment.m11355u(this.f1360e, view2);
            }
        });
        ConstructITI constructITI2 = (ConstructITI) view.findViewById(C5310e.f12347l1);
        constructITI2.setOnClickListener(new View.OnClickListener() { // from class: G1.B
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvDialogQuitFragment.m11356v(this.f1361e, constructITI, animationView, view2);
            }
        });
        this.quit = constructITI2;
    }

    /* JADX INFO: renamed from: t */
    public final ApplicationExitManager m11357t() {
        return (ApplicationExitManager) this.exitManager.getValue();
    }
}
