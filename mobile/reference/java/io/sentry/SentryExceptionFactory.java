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
/* JADX INFO: loaded from: classes3.dex */
public final class SentryExceptionFactory {

    /* JADX INFO: renamed from: a */
    public final SentryStackTraceFactory f35171a;

    public SentryExceptionFactory(SentryStackTraceFactory sentryStackTraceFactory) {
        this.f35171a = (SentryStackTraceFactory) Objects.m32754c(sentryStackTraceFactory, "The SentryStackTraceFactory is required.");
    }

    /* JADX INFO: renamed from: a */
    public Deque<SentryException> m31540a(Throwable th) {
        Thread threadCurrentThread;
        Mechanism mechanism;
        boolean zM31718d;
        ArrayDeque arrayDeque = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (th != null && hashSet.add(th)) {
            boolean z9 = false;
            if (th instanceof ExceptionMechanismException) {
                ExceptionMechanismException exceptionMechanismException = (ExceptionMechanismException) th;
                Mechanism mechanismM31715a = exceptionMechanismException.m31715a();
                Throwable thM31717c = exceptionMechanismException.m31717c();
                threadCurrentThread = exceptionMechanismException.m31716b();
                zM31718d = exceptionMechanismException.m31718d();
                mechanism = mechanismM31715a;
                th = thM31717c;
            } else {
                threadCurrentThread = Thread.currentThread();
                mechanism = null;
                zM31718d = false;
            }
            if (mechanism != null && Boolean.FALSE.equals(mechanism.m32099h())) {
                z9 = true;
            }
            arrayDeque.addFirst(m31541b(th, mechanism, Long.valueOf(threadCurrentThread.getId()), this.f35171a.m32874e(th.getStackTrace(), z9), zM31718d));
            th = th.getCause();
        }
        return arrayDeque;
    }

    /* JADX INFO: renamed from: b */
    public final SentryException m31541b(Throwable th, Mechanism mechanism, Long l10, List<SentryStackFrame> list, boolean z9) {
        Package r10 = th.getClass().getPackage();
        String name = th.getClass().getName();
        SentryException sentryException = new SentryException();
        String message = th.getMessage();
        if (r10 != null) {
            name = name.replace(r10.getName() + ".", "");
        }
        String name2 = r10 != null ? r10.getName() : null;
        if (list != null && !list.isEmpty()) {
            SentryStackTrace sentryStackTrace = new SentryStackTrace(list);
            if (z9) {
                sentryStackTrace.m32246e(Boolean.TRUE);
            }
            sentryException.m32183n(sentryStackTrace);
        }
        sentryException.m32184o(l10);
        sentryException.m32185p(name);
        sentryException.m32181l(mechanism);
        sentryException.m32182m(name2);
        sentryException.m32187r(message);
        return sentryException;
    }

    /* JADX INFO: renamed from: c */
    public List<SentryException> m31542c(Throwable th) {
        return m31543d(m31540a(th));
    }

    /* JADX INFO: renamed from: d */
    public final List<SentryException> m31543d(Deque<SentryException> deque) {
        return new ArrayList(deque);
    }

    /* JADX INFO: renamed from: e */
    public List<SentryException> m31544e(SentryThread sentryThread, Mechanism mechanism, Throwable th) {
        SentryStackTrace sentryStackTraceM32263n = sentryThread.m32263n();
        if (sentryStackTraceM32263n == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(m31541b(th, mechanism, sentryThread.m32261l(), sentryStackTraceM32263n.m32245d(), true));
        return arrayList;
    }
}
