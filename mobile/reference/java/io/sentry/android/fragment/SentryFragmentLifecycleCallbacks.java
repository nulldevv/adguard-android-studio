package io.sentry.android.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.ISpan;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import java.util.Set;
import java.util.WeakHashMap;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: io.sentry.android.fragment.d, reason: use source file name */
/* JADX INFO: compiled from: SentryFragmentLifecycleCallbacks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u00011B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J1\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u001f\u0010%\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010\u001fJ\u001f\u0010'\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010<R\u0014\u0010?\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u00109¨\u0006@"}, m34209d2 = {"Lio/sentry/android/fragment/d;", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "Lio/sentry/O;", "hub", "", "Lio/sentry/android/fragment/a;", "filterFragmentLifecycleBreadcrumbs", "", "enableAutoFragmentLifecycleTracing", "<init>", "(Lio/sentry/O;Ljava/util/Set;Z)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "onFragmentAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Landroid/os/Bundle;", "outState", "onFragmentSaveInstanceState", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "savedInstanceState", "onFragmentCreated", "Landroid/view/View;", "view", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "onFragmentStarted", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "onFragmentResumed", "onFragmentPaused", "onFragmentStopped", "onFragmentViewDestroyed", "onFragmentDestroyed", "onFragmentDetached", "state", "c", "(Landroidx/fragment/app/Fragment;Lio/sentry/android/fragment/a;)V", "", DateTokenConverter.CONVERTER_KEY, "(Landroidx/fragment/app/Fragment;)Ljava/lang/String;", "f", "(Landroidx/fragment/app/Fragment;)Z", "h", "(Landroidx/fragment/app/Fragment;)V", "j", "a", "Lio/sentry/O;", "b", "Ljava/util/Set;", "getFilterFragmentLifecycleBreadcrumbs", "()Ljava/util/Set;", "Z", "getEnableAutoFragmentLifecycleTracing", "()Z", "Ljava/util/WeakHashMap;", "Lio/sentry/a0;", "Ljava/util/WeakHashMap;", "fragmentsWithOngoingTransactions", "e", "isPerformanceEnabled", "sentry-android-fragment_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class SentryFragmentLifecycleCallbacks extends FragmentManager.FragmentLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final IHub hub;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<FragmentLifecycleState> filterFragmentLifecycleBreadcrumbs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean enableAutoFragmentLifecycleTracing;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final WeakHashMap<Fragment, ISpan> fragmentsWithOngoingTransactions;

    /* JADX WARN: Multi-variable type inference failed */
    public SentryFragmentLifecycleCallbacks(IHub hub, Set<? extends FragmentLifecycleState> filterFragmentLifecycleBreadcrumbs, boolean z9) {
        Intrinsics3.m34267g(hub, "hub");
        Intrinsics3.m34267g(filterFragmentLifecycleBreadcrumbs, "filterFragmentLifecycleBreadcrumbs");
        this.hub = hub;
        this.filterFragmentLifecycleBreadcrumbs = filterFragmentLifecycleBreadcrumbs;
        this.enableAutoFragmentLifecycleTracing = z9;
        this.fragmentsWithOngoingTransactions = new WeakHashMap<>();
    }

    /* JADX INFO: renamed from: g */
    public static final void m31161g(SentryFragmentLifecycleCallbacks this$0, Fragment fragment, IScope it) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(fragment, "$fragment");
        Intrinsics3.m34267g(it, "it");
        it.mo30402q(this$0.m31164d(fragment));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, io.sentry.b0] */
    /* JADX INFO: renamed from: i */
    public static final void m31162i(Ref4 transaction, IScope it) {
        Intrinsics3.m34267g(transaction, "$transaction");
        Intrinsics3.m34267g(it, "it");
        transaction.f36707e = it.mo30396k();
    }

    /* JADX INFO: renamed from: c */
    public final void m31163c(Fragment fragment, FragmentLifecycleState state) {
        if (this.filterFragmentLifecycleBreadcrumbs.contains(state)) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.m31705q(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.m31702n("state", state.getBreadcrumbName());
            breadcrumb.m31702n("screen", m31164d(fragment));
            breadcrumb.m31701m("ui.fragment.lifecycle");
            breadcrumb.m31703o(SentryLevel.INFO);
            Hint hint = new Hint();
            hint.m30058k("android:fragment", fragment);
            this.hub.mo30204h(breadcrumb, hint);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m31164d(Fragment fragment) {
        String canonicalName = fragment.getClass().getCanonicalName();
        if (canonicalName != null) {
            return canonicalName;
        }
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics3.m34266f(simpleName, "fragment.javaClass.simpleName");
        return simpleName;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m31165e() {
        return this.hub.mo30216v().isTracingEnabled() && this.enableAutoFragmentLifecycleTracing;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m31166f(Fragment fragment) {
        return this.fragmentsWithOngoingTransactions.containsKey(fragment);
    }

    /* JADX INFO: renamed from: h */
    public final void m31167h(Fragment fragment) {
        if (!m31165e() || m31166f(fragment)) {
            return;
        }
        final Ref4 ref4 = new Ref4();
        this.hub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.fragment.c
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                SentryFragmentLifecycleCallbacks.m31162i(ref4, iScope);
            }
        });
        String strM31164d = m31164d(fragment);
        ISpan iSpan = (ISpan) ref4.f36707e;
        ISpan iSpanMo30135v = iSpan != null ? iSpan.mo30135v("ui.load", strM31164d) : null;
        if (iSpanMo30135v != null) {
            this.fragmentsWithOngoingTransactions.put(fragment, iSpanMo30135v);
            iSpanMo30135v.mo30130q().m30268m("auto.ui.fragment");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m31168j(Fragment fragment) {
        ISpan iSpan;
        if (m31165e() && m31166f(fragment) && (iSpan = this.fragmentsWithOngoingTransactions.get(fragment)) != null) {
            SpanStatus spanStatusMo30131r = iSpan.mo30131r();
            if (spanStatusMo30131r == null) {
                spanStatusMo30131r = SpanStatus.OK;
            }
            iSpan.mo30118h(spanStatusMo30131r);
            this.fragmentsWithOngoingTransactions.remove(fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(context, "context");
        m31163c(fragment, FragmentLifecycleState.ATTACHED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentCreated(FragmentManager fragmentManager, final Fragment fragment, Bundle savedInstanceState) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.CREATED);
        if (fragment.isAdded()) {
            if (this.hub.mo30216v().isEnableScreenTracking()) {
                this.hub.mo30213s(new ScopeCallback() { // from class: io.sentry.android.fragment.b
                    @Override // io.sentry.ScopeCallback
                    /* JADX INFO: renamed from: a */
                    public final void mo30047a(IScope iScope) {
                        SentryFragmentLifecycleCallbacks.m31161g(this.f34731a, fragment, iScope);
                    }
                });
            }
            m31167h(fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.DESTROYED);
        m31168j(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.DETACHED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.PAUSED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.RESUMED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle outState) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(outState, "outState");
        m31163c(fragment, FragmentLifecycleState.SAVE_INSTANCE_STATE);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.STARTED);
        m31168j(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.STOPPED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(view, "view");
        m31163c(fragment, FragmentLifecycleState.VIEW_CREATED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics3.m34267g(fragmentManager, "fragmentManager");
        Intrinsics3.m34267g(fragment, "fragment");
        m31163c(fragment, FragmentLifecycleState.VIEW_DESTROYED);
    }
}
