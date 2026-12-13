package io.sentry.android.ndk;

import io.sentry.Breadcrumb;
import io.sentry.DateUtils2;
import io.sentry.ScopeObserverAdapter;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.ndk.f, reason: use source file name */
/* JADX INFO: compiled from: NdkScopeObserver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NdkScopeObserver extends ScopeObserverAdapter {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f34750a;

    /* JADX INFO: renamed from: b */
    public final INativeScope f34751b;

    public NdkScopeObserver(SentryOptions sentryOptions) {
        this(sentryOptions, new NativeScope());
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: a */
    public void mo30455a(final String str, final String str2) {
        try {
            this.f34750a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34744e.m31177o(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f34750a.getLogger().mo30035a(SentryLevel.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: b */
    public void mo30456b(final String str, final String str2) {
        try {
            this.f34750a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34747e.m31178p(str, str2);
                }
            });
        } catch (Throwable th) {
            this.f34750a.getLogger().mo30035a(SentryLevel.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.ScopeObserverAdapter, io.sentry.IScopeObserver
    /* JADX INFO: renamed from: l */
    public void mo30464l(final Breadcrumb breadcrumb) {
        try {
            this.f34750a.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.ndk.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34742e.m31176n(breadcrumb);
                }
            });
        } catch (Throwable th) {
            this.f34750a.getLogger().mo30035a(SentryLevel.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ void m31176n(Breadcrumb breadcrumb) {
        String strMo30184f = null;
        String lowerCase = breadcrumb.m31697i() != null ? breadcrumb.m31697i().name().toLowerCase(Locale.ROOT) : null;
        String strM31815g = DateUtils2.m31815g(breadcrumb.m31699k());
        try {
            Map<String, Object> mapM31696h = breadcrumb.m31696h();
            if (!mapM31696h.isEmpty()) {
                strMo30184f = this.f34750a.getSerializer().mo30184f(mapM31696h);
            }
        } catch (Throwable th) {
            this.f34750a.getLogger().mo30035a(SentryLevel.ERROR, th, "Breadcrumb data is not serializable.", new Object[0]);
        }
        this.f34751b.mo31171c(lowerCase, breadcrumb.m31698j(), breadcrumb.m31695g(), breadcrumb.m31700l(), strM31815g, strMo30184f);
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m31177o(String str, String str2) {
        this.f34751b.mo31169a(str, str2);
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m31178p(String str, String str2) {
        this.f34751b.mo31170b(str, str2);
    }

    public NdkScopeObserver(SentryOptions sentryOptions, INativeScope iNativeScope) {
        this.f34750a = (SentryOptions) Objects.m32754c(sentryOptions, "The SentryOptions object is required.");
        this.f34751b = (INativeScope) Objects.m32754c(iNativeScope, "The NativeScope object is required.");
    }
}
