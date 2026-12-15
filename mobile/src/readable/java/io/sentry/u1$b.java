package io.sentry;

/** SentryBaseEvent.java */
public final class u1$b {
    public void a(u1 value, N0 value2, ILogger iLogger) {
        if (u1.a(value) != null) {
            value2.n("event_id").g(iLogger, u1.a(value));
        }

        value2.n("contexts").g(iLogger, u1.c(value));
        if (u1.l(value) != null) {
            value2.n("sdk").g(iLogger, u1.l(value));
        }

        if (u1.n(value) != null) {
            value2.n("request").g(iLogger, u1.n(value));
        }

        if (u1.p(value) != null && !u1.p(value).isEmpty()) {
            value2.n("tags").g(iLogger, u1.p(value));
        }

        if (u1.r(value) != null) {
            value2.n("release").c(u1.r(value));
        }

        if (u1.t(value) != null) {
            value2.n("environment").c(u1.t(value));
        }

        if (u1.v(value) != null) {
            value2.n("platform").c(u1.v(value));
        }

        if (u1.x(value) != null) {
            value2.n("user").g(iLogger, u1.x(value));
        }

        if (u1.z(value) != null) {
            value2.n("server_name").c(u1.z(value));
        }

        if (u1.d(value) != null) {
            value2.n("dist").c(u1.d(value));
        }

        if (u1.f(value) != null && !u1.f(value).isEmpty()) {
            value2.n("breadcrumbs").g(iLogger, u1.f(value));
        }

        if (u1.h(value) != null) {
            value2.n("debug_meta").g(iLogger, u1.h(value));
        }

        if (u1.j(value) != null && !u1.j(value).isEmpty()) {
            value2.n("extra").g(iLogger, u1.j(value));
        }
    }
}
