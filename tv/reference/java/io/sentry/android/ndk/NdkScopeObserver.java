package io.sentry.android.ndk;

import io.sentry.Breadcrumb;
import io.sentry.DateUtils;
import io.sentry.ScopeObserverAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.ndk.f, reason: use source file name */
/* JADX INFO: compiled from: NdkScopeObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NdkScopeObserver extends ScopeObserverAdapter {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f14898a;

    /* JADX INFO: renamed from: b */
    public final INativeScope f14899b;

    public NdkScopeObserver(SentryOptions sentryOptions) {
        this(sentryOptions, new NativeScope());
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: a */
    public void mo16275a(final String str, final String str2) {
        try {
            this.f14898a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14892e.m16998o(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f14898a.getLogger().mo15855a(SentryLevel.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: b */
    public void mo16276b(final String str, final String str2) {
        try {
            this.f14898a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14895e.m16999p(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f14898a.getLogger().mo15855a(SentryLevel.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: l */
    public void mo16284l(final Breadcrumb breadcrumb) {
        try {
            this.f14898a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14890e.m16997n(breadcrumb);
                }
            });
        } catch (Throwable th) {
            this.f14898a.getLogger().mo15855a(SentryLevel.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m16997n(Breadcrumb breadcrumb) {
        String strMo16004f = null;
        String lowerCase = breadcrumb.m17517i() != null ? breadcrumb.m17517i().name().toLowerCase(Locale.ROOT) : null;
        String strM17635g = DateUtils.m17635g(breadcrumb.m17519k());
        try {
            Map<String, Object> mapM17516h = breadcrumb.m17516h();
            if (!mapM17516h.isEmpty()) {
                strMo16004f = this.f14898a.getSerializer().mo16004f(mapM17516h);
            }
        } catch (Throwable th) {
            this.f14898a.getLogger().mo15855a(SentryLevel.ERROR, th, "Breadcrumb data is not serializable.", new Object[0]);
        }
        this.f14899b.mo16992c(lowerCase, breadcrumb.m17518j(), breadcrumb.m17515g(), breadcrumb.m17520l(), strM17635g, strMo16004f);
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m16998o(String str, String str2) {
        this.f14899b.mo16990a(str, str2);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m16999p(String str, String str2) {
        this.f14899b.mo16991b(str, str2);
    }

    public NdkScopeObserver(SentryOptions sentryOptions, INativeScope iNativeScope) {
        this.f14898a = (SentryOptions) Objects.m18574c(sentryOptions, "The SentryOptions object is required.");
        this.f14899b = (INativeScope) Objects.m18574c(iNativeScope, "The NativeScope object is required.");
    }
}
