package io.sentry;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.C, reason: use source file name */
/* JADX INFO: compiled from: Hint.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Hint {

    /* JADX INFO: renamed from: g */
    public static final Map<String, Class<?>> f14073g;

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f14074a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List<Attachment> f14075b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public Attachment f14076c = null;

    /* JADX INFO: renamed from: d */
    public Attachment f14077d = null;

    /* JADX INFO: renamed from: e */
    public Attachment f14078e = null;

    /* JADX INFO: renamed from: f */
    public ReplayRecording f14079f = null;

    static {
        HashMap map = new HashMap();
        f14073g = map;
        map.put(TypedValues.Custom.S_BOOLEAN, Boolean.class);
        map.put("char", Character.class);
        map.put("byte", Byte.class);
        map.put("short", Short.class);
        map.put("int", Integer.class);
        map.put("long", Long.class);
        map.put(TypedValues.Custom.S_FLOAT, Float.class);
        map.put("double", Double.class);
    }

    /* JADX INFO: renamed from: a */
    public void m15868a(List<Attachment> list) {
        if (list != null) {
            this.f14075b.addAll(list);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m15869b() {
        try {
            Iterator<Map.Entry<String, Object>> it = this.f14074a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, Object> next = it.next();
                if (next.getKey() == null || !next.getKey().startsWith("sentry:")) {
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized Object m15870c(String str) {
        return this.f14074a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public synchronized <T> T m15871d(String str, Class<T> cls) {
        T t9 = (T) this.f14074a.get(str);
        if (cls.isInstance(t9)) {
            return t9;
        }
        if (m15877j(t9, cls)) {
            return t9;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public List<Attachment> m15872e() {
        return new ArrayList(this.f14075b);
    }

    /* JADX INFO: renamed from: f */
    public ReplayRecording m15873f() {
        return this.f14079f;
    }

    /* JADX INFO: renamed from: g */
    public Attachment m15874g() {
        return this.f14076c;
    }

    /* JADX INFO: renamed from: h */
    public Attachment m15875h() {
        return this.f14078e;
    }

    /* JADX INFO: renamed from: i */
    public Attachment m15876i() {
        return this.f14077d;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m15877j(Object obj, Class<?> cls) {
        Class<?> cls2 = f14073g.get(cls.getCanonicalName());
        return obj != null && cls.isPrimitive() && cls2 != null && cls2.isInstance(obj);
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m15878k(String str, Object obj) {
        this.f14074a.put(str, obj);
    }

    /* JADX INFO: renamed from: l */
    public void m15879l(ReplayRecording replayRecording) {
        this.f14079f = replayRecording;
    }

    /* JADX INFO: renamed from: m */
    public void m15880m(Attachment attachment) {
        this.f14076c = attachment;
    }

    /* JADX INFO: renamed from: n */
    public void m15881n(Attachment attachment) {
        this.f14078e = attachment;
    }

    /* JADX INFO: renamed from: o */
    public void m15882o(Attachment attachment) {
        this.f14077d = attachment;
    }
}
