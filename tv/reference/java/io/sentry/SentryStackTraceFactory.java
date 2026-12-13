package io.sentry;

import io.sentry.protocol.SentryStackFrame;
import io.sentry.util.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.w2, reason: use source file name */
/* JADX INFO: compiled from: SentryStackTraceFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SentryStackTraceFactory {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f16091a;

    public SentryStackTraceFactory(SentryOptions sentryOptions) {
        this.f16091a = sentryOptions;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m18690g(SentryStackFrame sentryStackFrame) {
        return Boolean.TRUE.equals(sentryStackFrame.m18053s());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ boolean m18691h(SentryStackFrame sentryStackFrame) {
        String strM18052r = sentryStackFrame.m18052r();
        boolean z9 = false;
        if (strM18052r != null && (strM18052r.startsWith("sun.") || strM18052r.startsWith("java.") || strM18052r.startsWith("android.") || strM18052r.startsWith("com.android."))) {
            z9 = true;
        }
        return !z9;
    }

    /* JADX INFO: renamed from: c */
    public List<SentryStackFrame> m18692c() {
        return m18693d(new Exception());
    }

    /* JADX INFO: renamed from: d */
    public List<SentryStackFrame> m18693d(Throwable th) {
        List<SentryStackFrame> listM18694e = m18694e(th.getStackTrace(), false);
        if (listM18694e == null) {
            return Collections.emptyList();
        }
        List<SentryStackFrame> listM18524b = CollectionUtils.m18524b(listM18694e, new CollectionUtils.a() { // from class: io.sentry.u2
            @Override // io.sentry.util.CollectionUtils.a
            public final boolean test(Object obj) {
                return SentryStackTraceFactory.m18690g((SentryStackFrame) obj);
            }
        });
        return !listM18524b.isEmpty() ? listM18524b : CollectionUtils.m18524b(listM18694e, new CollectionUtils.a() { // from class: io.sentry.v2
            @Override // io.sentry.util.CollectionUtils.a
            public final boolean test(Object obj) {
                return SentryStackTraceFactory.m18691h((SentryStackFrame) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public List<SentryStackFrame> m18694e(StackTraceElement[] stackTraceElementArr, boolean z9) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z9 || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    SentryStackFrame sentryStackFrame = new SentryStackFrame();
                    sentryStackFrame.m18056v(m18695f(className));
                    sentryStackFrame.m18059y(className);
                    sentryStackFrame.m18055u(stackTraceElement.getMethodName());
                    sentryStackFrame.m18054t(stackTraceElement.getFileName());
                    if (stackTraceElement.getLineNumber() >= 0) {
                        sentryStackFrame.m18057w(Integer.valueOf(stackTraceElement.getLineNumber()));
                    }
                    sentryStackFrame.m18060z(Boolean.valueOf(stackTraceElement.isNativeMethod()));
                    arrayList.add(sentryStackFrame);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public Boolean m18695f(String str) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator<String> it = this.f16091a.getInAppIncludes().iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator<String> it2 = this.f16091a.getInAppExcludes().iterator();
        while (it2.hasNext()) {
            if (str.startsWith(it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
