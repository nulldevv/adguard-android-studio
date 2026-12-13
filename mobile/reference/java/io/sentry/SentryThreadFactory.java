package io.sentry;

import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import io.sentry.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.x2, reason: use source file name */
/* JADX INFO: compiled from: SentryThreadFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryThreadFactory {

    /* JADX INFO: renamed from: a */
    public final SentryStackTraceFactory f35952a;

    /* JADX INFO: renamed from: b */
    public final SentryOptions f35953b;

    public SentryThreadFactory(SentryStackTraceFactory sentryStackTraceFactory, SentryOptions sentryOptions) {
        this.f35952a = (SentryStackTraceFactory) Objects.m32754c(sentryStackTraceFactory, "The SentryStackTraceFactory is required.");
        this.f35953b = (SentryOptions) Objects.m32754c(sentryOptions, "The SentryOptions is required");
    }

    /* JADX INFO: renamed from: a */
    public List<SentryThread> m32909a() {
        HashMap map = new HashMap();
        Thread threadCurrentThread = Thread.currentThread();
        map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        return m32911c(map, null, false);
    }

    /* JADX INFO: renamed from: b */
    public List<SentryThread> m32910b(List<Long> list, boolean z9) {
        return m32911c(Thread.getAllStackTraces(), list, z9);
    }

    /* JADX INFO: renamed from: c */
    public List<SentryThread> m32911c(Map<Thread, StackTraceElement[]> map, List<Long> list, boolean z9) {
        Thread threadCurrentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(threadCurrentThread)) {
            map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        }
        for (Map.Entry<Thread, StackTraceElement[]> entry : map.entrySet()) {
            Thread key = entry.getKey();
            arrayList.add(m32912d((key == threadCurrentThread && !z9) || (list != null && list.contains(Long.valueOf(key.getId()))), entry.getValue(), entry.getKey()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final SentryThread m32912d(boolean z9, StackTraceElement[] stackTraceElementArr, Thread thread) {
        SentryThread sentryThread = new SentryThread();
        sentryThread.m32272w(thread.getName());
        sentryThread.m32273x(Integer.valueOf(thread.getPriority()));
        sentryThread.m32270u(Long.valueOf(thread.getId()));
        sentryThread.m32268s(Boolean.valueOf(thread.isDaemon()));
        sentryThread.m32275z(thread.getState().name());
        sentryThread.m32266q(Boolean.valueOf(z9));
        List<SentryStackFrame> listM32874e = this.f35952a.m32874e(stackTraceElementArr, false);
        if (this.f35953b.isAttachStacktrace() && listM32874e != null && !listM32874e.isEmpty()) {
            SentryStackTrace sentryStackTrace = new SentryStackTrace(listM32874e);
            sentryStackTrace.m32246e(Boolean.TRUE);
            sentryThread.m32274y(sentryStackTrace);
        }
        return sentryThread;
    }
}
