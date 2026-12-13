package io.sentry.util;

import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.hints.ApplyScopeData;
import io.sentry.hints.Backfillable;
import io.sentry.hints.Cached;
import io.sentry.hints.EventDropReason;

/* JADX INFO: renamed from: io.sentry.util.j, reason: use source file name */
/* JADX INFO: compiled from: HintUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HintUtils {

    /* JADX INFO: renamed from: io.sentry.util.j$a */
    /* JADX INFO: compiled from: HintUtils.java */
    @FunctionalInterface
    public interface a<T> {
        void accept(T t9);
    }

    /* JADX INFO: renamed from: io.sentry.util.j$b */
    /* JADX INFO: compiled from: HintUtils.java */
    @FunctionalInterface
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo18425a(Object obj, Class<?> cls);
    }

    /* JADX INFO: renamed from: io.sentry.util.j$c */
    /* JADX INFO: compiled from: HintUtils.java */
    @FunctionalInterface
    public interface c<T> {
        void accept(T t9);
    }

    /* JADX INFO: renamed from: e */
    public static Hint m18541e(Object obj) {
        Hint hint = new Hint();
        m18556t(hint, obj);
        return hint;
    }

    /* JADX INFO: renamed from: f */
    public static EventDropReason m18542f(Hint hint) {
        return (EventDropReason) hint.m15871d("sentry:eventDropReason", EventDropReason.class);
    }

    /* JADX INFO: renamed from: g */
    public static Object m18543g(Hint hint) {
        return hint.m15870c("sentry:typeCheckHint");
    }

    /* JADX INFO: renamed from: h */
    public static boolean m18544h(Hint hint, Class<?> cls) {
        return cls.isInstance(m18543g(hint));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m18545i(Hint hint) {
        return Boolean.TRUE.equals(hint.m15871d("sentry:isFromHybridSdk", Boolean.class));
    }

    /* JADX INFO: renamed from: n */
    public static <T> void m18550n(Hint hint, Class<T> cls, final c<Object> cVar) {
        m18552p(hint, cls, new a() { // from class: io.sentry.util.h
            @Override // io.sentry.util.HintUtils.a
            public final void accept(Object obj) {
                HintUtils.m18546j(obj);
            }
        }, new b() { // from class: io.sentry.util.i
            @Override // io.sentry.util.HintUtils.b
            /* JADX INFO: renamed from: a */
            public final void mo18425a(Object obj, Class cls2) {
                cVar.accept(obj);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public static <T> void m18551o(Hint hint, Class<T> cls, a<T> aVar) {
        m18552p(hint, cls, aVar, new b() { // from class: io.sentry.util.f
            @Override // io.sentry.util.HintUtils.b
            /* JADX INFO: renamed from: a */
            public final void mo18425a(Object obj, Class cls2) {
                HintUtils.m18548l(obj, cls2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public static <T> void m18552p(Hint hint, Class<T> cls, a<T> aVar, b bVar) {
        Object objM18543g = m18543g(hint);
        if (!m18544h(hint, cls) || objM18543g == null) {
            bVar.mo18425a(objM18543g, cls);
        } else {
            aVar.accept(objM18543g);
        }
    }

    /* JADX INFO: renamed from: q */
    public static <T> void m18553q(Hint hint, Class<T> cls, final ILogger iLogger, a<T> aVar) {
        m18552p(hint, cls, aVar, new b() { // from class: io.sentry.util.g
            @Override // io.sentry.util.HintUtils.b
            /* JADX INFO: renamed from: a */
            public final void mo18425a(Object obj, Class cls2) {
                LogUtils.m18565a(cls2, obj, iLogger);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static void m18554r(Hint hint, EventDropReason eventDropReason) {
        hint.m15878k("sentry:eventDropReason", eventDropReason);
    }

    /* JADX INFO: renamed from: s */
    public static void m18555s(Hint hint, String str) {
        if (str.startsWith("sentry.javascript") || str.startsWith("sentry.dart") || str.startsWith("sentry.dotnet")) {
            hint.m15878k("sentry:isFromHybridSdk", Boolean.TRUE);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m18556t(Hint hint, Object obj) {
        hint.m15878k("sentry:typeCheckHint", obj);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m18557u(Hint hint) {
        return !(m18544h(hint, Cached.class) || m18544h(hint, Backfillable.class)) || m18544h(hint, ApplyScopeData.class);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m18546j(Object obj) {
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m18548l(Object obj, Class cls) {
    }
}
