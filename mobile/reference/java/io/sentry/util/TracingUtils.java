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
/* JADX INFO: loaded from: classes3.dex */
public final class TracingUtils {
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m32787d(SentryOptions sentryOptions, IScope iScope, PropagationContext propagationContext) {
        Baggage baggageM30492b = propagationContext.m30492b();
        if (baggageM30492b == null) {
            baggageM30492b = new Baggage(sentryOptions.getLogger());
            propagationContext.m30497g(baggageM30492b);
        }
        if (baggageM30492b.m31678r()) {
            baggageM30492b.m31661F(iScope, sentryOptions);
            baggageM30492b.m31664a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m32788e(IScope iScope, PropagationContext propagationContext) {
        iScope.mo30386D(new PropagationContext());
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m32789f(final IScope iScope) {
        iScope.mo30406u(new Scope2.a() { // from class: io.sentry.util.y
            @Override // io.sentry.Scope2.a
            /* JADX INFO: renamed from: a */
            public final void mo31711a(PropagationContext propagationContext) {
                TracingUtils.m32788e(iScope, propagationContext);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static PropagationContext m32790g(final IScope iScope, final SentryOptions sentryOptions) {
        return iScope.mo30406u(new Scope2.a() { // from class: io.sentry.util.w
            @Override // io.sentry.Scope2.a
            /* JADX INFO: renamed from: a */
            public final void mo31711a(PropagationContext propagationContext) {
                TracingUtils.m32787d(sentryOptions, iScope, propagationContext);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static void m32791h(IHub iHub) {
        iHub.mo30213s(new ScopeCallback() { // from class: io.sentry.util.x
            @Override // io.sentry.ScopeCallback
            /* JADX INFO: renamed from: a */
            public final void mo30047a(IScope iScope) {
                TracingUtils.m32789f(iScope);
            }
        });
    }
}
