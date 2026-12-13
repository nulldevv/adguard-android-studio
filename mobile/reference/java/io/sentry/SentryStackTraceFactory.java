package io.sentry;

import io.sentry.protocol.SentryStackFrame;
import io.sentry.util.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.w2, reason: use source file name */
/* JADX INFO: compiled from: SentryStackTraceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SentryStackTraceFactory {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f35943a;

    public SentryStackTraceFactory(SentryOptions sentryOptions) {
        this.f35943a = sentryOptions;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m32870g(SentryStackFrame sentryStackFrame) {
        return Boolean.TRUE.equals(sentryStackFrame.m32233s());
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ boolean m32871h(SentryStackFrame sentryStackFrame) {
        String strM32232r = sentryStackFrame.m32232r();
        boolean z9 = false;
        if (strM32232r != null && (strM32232r.startsWith("sun.") || strM32232r.startsWith("java.") || strM32232r.startsWith("android.") || strM32232r.startsWith("com.android."))) {
            z9 = true;
        }
        return !z9;
    }

    /* JADX INFO: renamed from: c */
    public List<SentryStackFrame> m32872c() {
        return m32873d(new Exception());
    }

    /* JADX INFO: renamed from: d */
    public List<SentryStackFrame> m32873d(Throwable th) {
        List<SentryStackFrame> listM32874e = m32874e(th.getStackTrace(), false);
        if (listM32874e == null) {
            return Collections.emptyList();
        }
        List<SentryStackFrame> listM32704b = CollectionUtils.m32704b(listM32874e, new CollectionUtils.a() { // from class: io.sentry.u2
            @Override // io.sentry.util.CollectionUtils.a
            public final boolean test(Object obj) {
                return SentryStackTraceFactory.m32870g((SentryStackFrame) obj);
            }
        });
        return !listM32704b.isEmpty() ? listM32704b : CollectionUtils.m32704b(listM32874e, new CollectionUtils.a() { // from class: io.sentry.v2
            @Override // io.sentry.util.CollectionUtils.a
            public final boolean test(Object obj) {
                return SentryStackTraceFactory.m32871h((SentryStackFrame) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public List<SentryStackFrame> m32874e(StackTraceElement[] stackTraceElementArr, boolean z9) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z9 || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    SentryStackFrame sentryStackFrame = new SentryStackFrame();
                    sentryStackFrame.m32236v(m32875f(className));
                    sentryStackFrame.m32239y(className);
                    sentryStackFrame.m32235u(stackTraceElement.getMethodName());
                    sentryStackFrame.m32234t(stackTraceElement.getFileName());
                    if (stackTraceElement.getLineNumber() >= 0) {
                        sentryStackFrame.m32237w(Integer.valueOf(stackTraceElement.getLineNumber()));
                    }
                    sentryStackFrame.m32240z(Boolean.valueOf(stackTraceElement.isNativeMethod()));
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
    public Boolean m32875f(String str) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator<String> it = this.f35943a.getInAppIncludes().iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator<String> it2 = this.f35943a.getInAppExcludes().iterator();
        while (it2.hasNext()) {
            if (str.startsWith(it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }
}
