package io.sentry.util;

import io.sentry.Baggage;
import io.sentry.IHub;
import io.sentry.IScope;
import io.sentry.PropagationContext;
import io.sentry.Scope2;
import io.sentry.ScopeCallback;
import io.sentry.SentryOptions;

/* JADX INFO: renamed from: io.sentry.util.z, reason: use source file name */
/* JADX INFO: compiled from: TracingUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TracingUtils {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m18607d(SentryOptions sentryOptions, IScope iScope, PropagationContext propagationContext) {
        Baggage baggageM16312b = propagationContext.m16312b();
        if (baggageM16312b == null) {
            baggageM16312b = new Baggage(sentryOptions.getLogger());
            propagationContext.m16317g(baggageM16312b);
        }
        if (baggageM16312b.m17498r()) {
            baggageM16312b.m17481F(iScope, sentryOptions);
            baggageM16312b.m17484a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m18608e(IScope iScope, PropagationContext propagationContext) {
        iScope.mo16206D(new PropagationContext());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m18609f(final IScope iScope) {
        iScope.mo16226u(new Scope2.a() { // from class: io.sentry.util.y
            @Override // io.sentry.Scope2.a
            /* JADX INFO: renamed from: a */
            public final void mo17531a(PropagationContext propagationContext) {
                TracingUtils.m18608e(iScope, propagationContext);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static PropagationContext m18610g(final IScope iScope, final SentryOptions sentryOptions) {
        return iScope.mo16226u(new Scope2.a() { // from class: io.sentry.util.w
            @Override // io.sentry.Scope2.a
            /* JADX INFO: renamed from: a */
            public final void mo17531a(PropagationContext propagationContext) {
                TracingUtils.m18607d(sentryOptions, iScope, propagationContext);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static void m18611h(IHub iHub) {
        iHub.mo16033s(new ScopeCallback() { // from class: io.sentry.util.x
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo15867a(IScope iScope) {
                TracingUtils.m18609f(iScope);
            }
        });
    }
}
