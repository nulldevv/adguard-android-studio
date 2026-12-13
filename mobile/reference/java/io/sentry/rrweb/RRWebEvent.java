package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.rrweb.b, reason: use source file name */
/* JADX INFO: compiled from: RRWebEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class RRWebEvent {

    /* JADX INFO: renamed from: e */
    public RRWebEventType f35709e;

    /* JADX INFO: renamed from: i */
    public long f35710i;

    /* JADX INFO: renamed from: io.sentry.rrweb.b$a */
    /* JADX INFO: compiled from: RRWebEvent.java */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m32397a(RRWebEvent rRWebEvent, String str, ObjectReader2 objectReader2, ILogger iLogger) {
            str.hashCode();
            if (str.equals("type")) {
                rRWebEvent.f35709e = (RRWebEventType) Objects.m32754c((RRWebEventType) objectReader2.mo30294q0(iLogger, new RRWebEventType.a()), "");
                return true;
            }
            if (!str.equals("timestamp")) {
                return false;
            }
            rRWebEvent.f35710i = objectReader2.mo30276B0();
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.b$b */
    /* JADX INFO: compiled from: RRWebEvent.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public void m32398a(RRWebEvent rRWebEvent, ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo30313n("type").mo30306g(iLogger, rRWebEvent.f35709e);
            objectWriter2.mo30313n("timestamp").mo30300a(rRWebEvent.f35710i);
        }
    }

    public RRWebEvent(RRWebEventType rRWebEventType) {
        this.f35709e = rRWebEventType;
        this.f35710i = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: e */
    public long m32395e() {
        return this.f35710i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RRWebEvent)) {
            return false;
        }
        RRWebEvent rRWebEvent = (RRWebEvent) obj;
        return this.f35710i == rRWebEvent.f35710i && this.f35709e == rRWebEvent.f35709e;
    }

    /* JADX INFO: renamed from: f */
    public void m32396f(long j10) {
        this.f35710i = j10;
    }

    public int hashCode() {
        return Objects.m32753b(this.f35709e, Long.valueOf(this.f35710i));
    }

    public RRWebEvent() {
        this(RRWebEventType.Custom);
    }
}
