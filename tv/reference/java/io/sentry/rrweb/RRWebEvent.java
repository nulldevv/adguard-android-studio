package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.Objects;

/* JADX INFO: renamed from: io.sentry.rrweb.b, reason: use source file name */
/* JADX INFO: compiled from: RRWebEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RRWebEvent {

    /* JADX INFO: renamed from: e */
    public RRWebEventType f15857e;

    /* JADX INFO: renamed from: i */
    public long f15858i;

    /* JADX INFO: renamed from: io.sentry.rrweb.b$a */
    /* JADX INFO: compiled from: RRWebEvent.java */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m18217a(RRWebEvent rRWebEvent, String str, ObjectReader2 objectReader2, ILogger iLogger) {
            str.hashCode();
            if (str.equals("type")) {
                rRWebEvent.f15857e = (RRWebEventType) Objects.m18574c((RRWebEventType) objectReader2.mo16112p0(iLogger, new RRWebEventType.a()), "");
                return true;
            }
            if (!str.equals("timestamp")) {
                return false;
            }
            rRWebEvent.f15858i = objectReader2.mo16116x0();
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.b$b */
    /* JADX INFO: compiled from: RRWebEvent.java */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public void m18218a(RRWebEvent rRWebEvent, ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16133n("type").mo16126g(iLogger, rRWebEvent.f15857e);
            objectWriter2.mo16133n("timestamp").mo16120a(rRWebEvent.f15858i);
        }
    }

    public RRWebEvent(RRWebEventType rRWebEventType) {
        this.f15857e = rRWebEventType;
        this.f15858i = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: e */
    public long m18215e() {
        return this.f15858i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RRWebEvent)) {
            return false;
        }
        RRWebEvent rRWebEvent = (RRWebEvent) obj;
        return this.f15858i == rRWebEvent.f15858i && this.f15857e == rRWebEvent.f15857e;
    }

    /* JADX INFO: renamed from: f */
    public void m18216f(long j9) {
        this.f15858i = j9;
    }

    public int hashCode() {
        return Objects.m18573b(this.f15857e, Long.valueOf(this.f15858i));
    }

    public RRWebEvent() {
        this(RRWebEventType.Custom);
    }
}
