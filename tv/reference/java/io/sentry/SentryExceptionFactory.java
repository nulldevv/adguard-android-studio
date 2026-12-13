package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.Mechanism;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.b2, reason: use source file name */
/* JADX INFO: compiled from: SentryExceptionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryExceptionFactory {

    /* JADX INFO: renamed from: a */
    public final SentryStackTraceFactory f15319a;

    public SentryExceptionFactory(SentryStackTraceFactory sentryStackTraceFactory) {
        this.f15319a = (SentryStackTraceFactory) Objects.m18574c(sentryStackTraceFactory, "The SentryStackTraceFactory is required.");
    }

    /* JADX INFO: renamed from: a */
    public Deque<SentryException> m17360a(Throwable th) {
        Thread threadCurrentThread;
        Mechanism mechanism;
        boolean zM17538d;
        ArrayDeque arrayDeque = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th != null && hashSet.add(th)) {
            boolean z9 = false;
            if (th instanceof ExceptionMechanismException) {
                ExceptionMechanismException exceptionMechanismException = (ExceptionMechanismException) th;
                Mechanism mechanismM17535a = exceptionMechanismException.m17535a();
                Throwable thM17537c = exceptionMechanismException.m17537c();
                threadCurrentThread = exceptionMechanismException.m17536b();
                zM17538d = exceptionMechanismException.m17538d();
                mechanism = mechanismM17535a;
                th = thM17537c;
            } else {
                threadCurrentThread = Thread.currentThread();
                mechanism = null;
                zM17538d = false;
            }
            if (mechanism != null && Boolean.FALSE.equals(mechanism.m17919h())) {
                z9 = true;
            }
            arrayDeque.addFirst(m17361b(th, mechanism, Long.valueOf(threadCurrentThread.getId()), this.f15319a.m18694e(th.getStackTrace(), z9), zM17538d));
            th = th.getCause();
        }
        return arrayDeque;
    }

    /* JADX INFO: renamed from: b */
    public final SentryException m17361b(Throwable th, Mechanism mechanism, Long l9, List<SentryStackFrame> list, boolean z9) {
        Package r9 = th.getClass().getPackage();
        String name = th.getClass().getName();
        SentryException sentryException = new SentryException();
        String message = th.getMessage();
        if (r9 != null) {
            name = name.replace(r9.getName() + ".", "");
        }
        String name2 = r9 != null ? r9.getName() : null;
        if (list != null && !list.isEmpty()) {
            SentryStackTrace sentryStackTrace = new SentryStackTrace(list);
            if (z9) {
                sentryStackTrace.m18066e(Boolean.TRUE);
            }
            sentryException.m18003n(sentryStackTrace);
        }
        sentryException.m18004o(l9);
        sentryException.m18005p(name);
        sentryException.m18001l(mechanism);
        sentryException.m18002m(name2);
        sentryException.m18007r(message);
        return sentryException;
    }

    /* JADX INFO: renamed from: c */
    public List<SentryException> m17362c(Throwable th) {
        return m17363d(m17360a(th));
    }

    /* JADX INFO: renamed from: d */
    public final List<SentryException> m17363d(Deque<SentryException> deque) {
        return new ArrayList(deque);
    }

    /* JADX INFO: renamed from: e */
    public List<SentryException> m17364e(SentryThread sentryThread, Mechanism mechanism, Throwable th) {
        SentryStackTrace sentryStackTraceM18083n = sentryThread.m18083n();
        if (sentryStackTraceM18083n == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(m17361b(th, mechanism, sentryThread.m18081l(), sentryStackTraceM18083n.m18065d(), true));
        return arrayList;
    }
}
