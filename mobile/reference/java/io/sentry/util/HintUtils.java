package io.sentry.util;

import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.hints.ApplyScopeData;
import io.sentry.hints.Backfillable;
import io.sentry.hints.Cached;
import io.sentry.hints.EventDropReason;

/* JADX INFO: renamed from: io.sentry.util.j, reason: use source file name */
/* JADX INFO: compiled from: HintUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HintUtils {

    /* JADX INFO: renamed from: io.sentry.util.j$a */
    /* JADX INFO: compiled from: HintUtils.java */
    @FunctionalInterface
    public interface a<T> {
        void accept(T t10);
    }

    /* JADX INFO: renamed from: io.sentry.util.j$b */
    /* JADX INFO: compiled from: HintUtils.java */
    @FunctionalInterface
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo32605a(Object obj, Class<?> cls);
    }

    /* JADX INFO: renamed from: io.sentry.util.j$c */
    /* JADX INFO: compiled from: HintUtils.java */
    @FunctionalInterface
    public interface c<T> {
        void accept(T t10);
    }

    /* JADX INFO: renamed from: e */
    public static Hint m32721e(Object obj) {
        Hint hint = new Hint();
        m32736t(hint, obj);
        return hint;
    }

    /* JADX INFO: renamed from: f */
    public static EventDropReason m32722f(Hint hint) {
        return (EventDropReason) hint.m30051d("sentry:eventDropReason", EventDropReason.class);
    }

    /* JADX INFO: renamed from: g */
    public static Object m32723g(Hint hint) {
        return hint.m30050c("sentry:typeCheckHint");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m32724h(Hint hint, Class<?> cls) {
        return cls.isInstance(m32723g(hint));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m32725i(Hint hint) {
        return Boolean.TRUE.equals(hint.m30051d("sentry:isFromHybridSdk", Boolean.class));
    }

    /* JADX INFO: renamed from: n */
    public static <T> void m32730n(Hint hint, Class<T> cls, final c<Object> cVar) {
        m32732p(hint, cls, new a() { // from class: io.sentry.util.h
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                HintUtils.m32726j(obj);
            }
        }, new b() { // from class: io.sentry.util.i
            @Override // io.sentry.util.HintUtils.b
            /* JADX INFO: renamed from: a */
            public final void mo32605a(Object obj, Class cls2) {
                cVar.accept(obj);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static <T> void m32731o(Hint hint, Class<T> cls, a<T> aVar) {
        m32732p(hint, cls, aVar, new b() { // from class: io.sentry.util.f
            @Override // io.sentry.util.HintUtils.b
            /* JADX INFO: renamed from: a */
            public final void mo32605a(Object obj, Class cls2) {
                HintUtils.m32728l(obj, cls2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static <T> void m32732p(Hint hint, Class<T> cls, a<T> aVar, b bVar) {
        Object objM32723g = m32723g(hint);
        if (!m32724h(hint, cls) || objM32723g == null) {
            bVar.mo32605a(objM32723g, cls);
        } else {
            aVar.accept(objM32723g);
        }
    }

    /* JADX INFO: renamed from: q */
    public static <T> void m32733q(Hint hint, Class<T> cls, final ILogger iLogger, a<T> aVar) {
        m32732p(hint, cls, aVar, new b() { // from class: io.sentry.util.g
            @Override // io.sentry.util.HintUtils.b
            /* JADX INFO: renamed from: a */
            public final void mo32605a(Object obj, Class cls2) {
                LogUtils.m32745a(cls2, obj, iLogger);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static void m32734r(Hint hint, EventDropReason eventDropReason) {
        hint.m30058k("sentry:eventDropReason", eventDropReason);
    }

    /* JADX INFO: renamed from: s */
    public static void m32735s(Hint hint, String str) {
        if (str.startsWith("sentry.javascript") || str.startsWith("sentry.dart") || str.startsWith("sentry.dotnet")) {
            hint.m30058k("sentry:isFromHybridSdk", Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m32736t(Hint hint, Object obj) {
        hint.m30058k("sentry:typeCheckHint", obj);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m32737u(Hint hint) {
        return !(m32724h(hint, Cached.class) || m32724h(hint, Backfillable.class)) || m32724h(hint, ApplyScopeData.class);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m32726j(Object obj) {
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m32728l(Object obj, Class cls) {
    }
}
