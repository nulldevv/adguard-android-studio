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
/* JADX INFO: loaded from: classes2.dex */
public final class SentryThreadFactory {

    /* JADX INFO: renamed from: a */
    public final SentryStackTraceFactory f16100a;

    /* JADX INFO: renamed from: b */
    public final SentryOptions f16101b;

    public SentryThreadFactory(SentryStackTraceFactory sentryStackTraceFactory, SentryOptions sentryOptions) {
        this.f16100a = (SentryStackTraceFactory) Objects.m18574c(sentryStackTraceFactory, "The SentryStackTraceFactory is required.");
        this.f16101b = (SentryOptions) Objects.m18574c(sentryOptions, "The SentryOptions is required");
    }

    /* JADX INFO: renamed from: a */
    public List<SentryThread> m18729a() {
        HashMap map = new HashMap();
        Thread threadCurrentThread = Thread.currentThread();
        map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        return m18731c(map, null, false);
    }

    /* JADX INFO: renamed from: b */
    public List<SentryThread> m18730b(List<Long> list, boolean z9) {
        return m18731c(Thread.getAllStackTraces(), list, z9);
    }

    /* JADX INFO: renamed from: c */
    public List<SentryThread> m18731c(Map<Thread, StackTraceElement[]> map, List<Long> list, boolean z9) {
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
            arrayList.add(m18732d((key == threadCurrentThread && !z9) || (list != null && list.contains(Long.valueOf(key.getId()))), entry.getValue(), entry.getKey()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final SentryThread m18732d(boolean z9, StackTraceElement[] stackTraceElementArr, Thread thread) {
        SentryThread sentryThread = new SentryThread();
        sentryThread.m18092w(thread.getName());
        sentryThread.m18093x(Integer.valueOf(thread.getPriority()));
        sentryThread.m18090u(Long.valueOf(thread.getId()));
        sentryThread.m18088s(Boolean.valueOf(thread.isDaemon()));
        sentryThread.m18095z(thread.getState().name());
        sentryThread.m18086q(Boolean.valueOf(z9));
        List<SentryStackFrame> listM18694e = this.f16100a.m18694e(stackTraceElementArr, false);
        if (this.f16101b.isAttachStacktrace() && listM18694e != null && !listM18694e.isEmpty()) {
            SentryStackTrace sentryStackTrace = new SentryStackTrace(listM18694e);
            sentryStackTrace.m18066e(Boolean.TRUE);
            sentryThread.m18094y(sentryStackTrace);
        }
        return sentryThread;
    }
}
