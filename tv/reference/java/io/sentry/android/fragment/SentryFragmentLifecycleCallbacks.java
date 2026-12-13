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
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref3;

/* JADX INFO: renamed from: io.sentry.android.fragment.d, reason: use source file name */
/* JADX INFO: compiled from: SentryFragmentLifecycleCallbacks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u00011B'\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J1\u0010\u001c\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u001f\u0010#\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u001f\u0010%\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b%\u0010\u001fJ\u001f\u0010'\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\b8\u00109R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020;0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010<R\u0014\u0010?\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u00109¨\u0006@"}, m19802d2 = {"Lio/sentry/android/fragment/d;", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "Lio/sentry/O;", "hub", "", "Lio/sentry/android/fragment/a;", "filterFragmentLifecycleBreadcrumbs", "", "enableAutoFragmentLifecycleTracing", "<init>", "(Lio/sentry/O;Ljava/util/Set;Z)V", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/Fragment;", "fragment", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "onFragmentAttached", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/content/Context;)V", "Landroid/os/Bundle;", "outState", "onFragmentSaveInstanceState", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V", "savedInstanceState", "onFragmentCreated", "Landroid/view/View;", "view", "onFragmentViewCreated", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/view/View;Landroid/os/Bundle;)V", "onFragmentStarted", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;)V", "onFragmentResumed", "onFragmentPaused", "onFragmentStopped", "onFragmentViewDestroyed", "onFragmentDestroyed", "onFragmentDetached", "state", "c", "(Landroidx/fragment/app/Fragment;Lio/sentry/android/fragment/a;)V", "", DateTokenConverter.CONVERTER_KEY, "(Landroidx/fragment/app/Fragment;)Ljava/lang/String;", "f", "(Landroidx/fragment/app/Fragment;)Z", "h", "(Landroidx/fragment/app/Fragment;)V", "j", "a", "Lio/sentry/O;", "b", "Ljava/util/Set;", "getFilterFragmentLifecycleBreadcrumbs", "()Ljava/util/Set;", "Z", "getEnableAutoFragmentLifecycleTracing", "()Z", "Ljava/util/WeakHashMap;", "Lio/sentry/a0;", "Ljava/util/WeakHashMap;", "fragmentsWithOngoingTransactions", "e", "isPerformanceEnabled", "sentry-android-fragment_release"}, m19803k = 1, m19804mv = {1, 8, 0})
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
        Intrinsics.m19859f(hub, "hub");
        Intrinsics.m19859f(filterFragmentLifecycleBreadcrumbs, "filterFragmentLifecycleBreadcrumbs");
        this.hub = hub;
        this.filterFragmentLifecycleBreadcrumbs = filterFragmentLifecycleBreadcrumbs;
        this.enableAutoFragmentLifecycleTracing = z9;
        this.fragmentsWithOngoingTransactions = new WeakHashMap<>();
    }

    /* JADX INFO: renamed from: g */
    public static final void m16982g(SentryFragmentLifecycleCallbacks this$0, Fragment fragment, IScope it) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(fragment, "$fragment");
        Intrinsics.m19859f(it, "it");
        it.mo16222q(this$0.m16985d(fragment));
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, io.sentry.b0] */
    /* JADX INFO: renamed from: i */
    public static final void m16983i(Ref3 transaction, IScope it) {
        Intrinsics.m19859f(transaction, "$transaction");
        Intrinsics.m19859f(it, "it");
        transaction.f16745e = it.mo16216k();
    }

    /* JADX INFO: renamed from: c */
    public final void m16984c(Fragment fragment, FragmentLifecycleState state) {
        if (this.filterFragmentLifecycleBreadcrumbs.contains(state)) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.m17525q(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.m17522n("state", state.getBreadcrumbName());
            breadcrumb.m17522n("screen", m16985d(fragment));
            breadcrumb.m17521m("ui.fragment.lifecycle");
            breadcrumb.m17523o(SentryLevel.INFO);
            Hint hint = new Hint();
            hint.m15878k("android:fragment", fragment);
            this.hub.mo16024h(breadcrumb, hint);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m16985d(Fragment fragment) {
        String canonicalName = fragment.getClass().getCanonicalName();
        if (canonicalName != null) {
            return canonicalName;
        }
        String simpleName = fragment.getClass().getSimpleName();
        Intrinsics.m19858e(simpleName, "fragment.javaClass.simpleName");
        return simpleName;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m16986e() {
        return this.hub.mo16036v().isTracingEnabled() && this.enableAutoFragmentLifecycleTracing;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m16987f(Fragment fragment) {
        return this.fragmentsWithOngoingTransactions.containsKey(fragment);
    }

    /* JADX INFO: renamed from: h */
    public final void m16988h(Fragment fragment) {
        if (!m16986e() || m16987f(fragment)) {
            return;
        }
        final Ref3 ref3 = new Ref3();
        this.hub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.fragment.c
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                SentryFragmentLifecycleCallbacks.m16983i(ref3, iScope);
            }
        });
        String strM16985d = m16985d(fragment);
        ISpan iSpan = (ISpan) ref3.f16745e;
        ISpan iSpanMo15955v = iSpan != null ? iSpan.mo15955v("ui.load", strM16985d) : null;
        if (iSpanMo15955v != null) {
            this.fragmentsWithOngoingTransactions.put(fragment, iSpanMo15955v);
            iSpanMo15955v.mo15950q().m16088m("auto.ui.fragment");
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m16989j(Fragment fragment) {
        ISpan iSpan;
        if (m16986e() && m16987f(fragment) && (iSpan = this.fragmentsWithOngoingTransactions.get(fragment)) != null) {
            SpanStatus spanStatusMo15951r = iSpan.mo15951r();
            if (spanStatusMo15951r == null) {
                spanStatusMo15951r = SpanStatus.OK;
            }
            iSpan.mo15938h(spanStatusMo15951r);
            this.fragmentsWithOngoingTransactions.remove(fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        Intrinsics.m19859f(context, "context");
        m16984c(fragment, FragmentLifecycleState.ATTACHED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentCreated(FragmentManager fragmentManager, final Fragment fragment, Bundle savedInstanceState) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.CREATED);
        if (fragment.isAdded()) {
            if (this.hub.mo16036v().isEnableScreenTracking()) {
                this.hub.mo16033s(new ScopeCallback() { // from class: io.sentry.android.fragment.b
                    @Override // io.sentry.ScopeCallback
                    /* JADX INFO: renamed from: a */
                    public final void mo15867a(IScope iScope) {
                        SentryFragmentLifecycleCallbacks.m16982g(this.f14879a, fragment, iScope);
                    }
                });
            }
            m16988h(fragment);
        }
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.DESTROYED);
        m16989j(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.DETACHED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.PAUSED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.RESUMED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle outState) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        Intrinsics.m19859f(outState, "outState");
        m16984c(fragment, FragmentLifecycleState.SAVE_INSTANCE_STATE);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.STARTED);
        m16989j(fragment);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.STOPPED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        Intrinsics.m19859f(view, "view");
        m16984c(fragment, FragmentLifecycleState.VIEW_CREATED);
    }

    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
    public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        Intrinsics.m19859f(fragmentManager, "fragmentManager");
        Intrinsics.m19859f(fragment, "fragment");
        m16984c(fragment, FragmentLifecycleState.VIEW_DESTROYED);
    }
}
