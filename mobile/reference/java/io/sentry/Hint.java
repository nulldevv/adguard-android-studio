package io.sentry;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.C, reason: use source file name */
/* JADX INFO: compiled from: Hint.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Hint {

    /* JADX INFO: renamed from: g */
    public static final Map<String, Class<?>> f33925g;

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f33926a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List<Attachment> f33927b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public Attachment f33928c = null;

    /* JADX INFO: renamed from: d */
    public Attachment f33929d = null;

    /* JADX INFO: renamed from: e */
    public Attachment f33930e = null;

    /* JADX INFO: renamed from: f */
    public ReplayRecording f33931f = null;

    static {
        HashMap map = new HashMap();
        f33925g = map;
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
    public void m30048a(List<Attachment> list) {
        if (list != null) {
            this.f33927b.addAll(list);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m30049b() {
        try {
            Iterator<Map.Entry<String, Object>> it = this.f33926a.entrySet().iterator();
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
    public synchronized Object m30050c(String str) {
        return this.f33926a.get(str);
    }

    /* JADX INFO: renamed from: d */
    public synchronized <T> T m30051d(String str, Class<T> cls) {
        T t10 = (T) this.f33926a.get(str);
        if (cls.isInstance(t10)) {
            return t10;
        }
        if (m30057j(t10, cls)) {
            return t10;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public List<Attachment> m30052e() {
        return new ArrayList(this.f33927b);
    }

    /* JADX INFO: renamed from: f */
    public ReplayRecording m30053f() {
        return this.f33931f;
    }

    /* JADX INFO: renamed from: g */
    public Attachment m30054g() {
        return this.f33928c;
    }

    /* JADX INFO: renamed from: h */
    public Attachment m30055h() {
        return this.f33930e;
    }

    /* JADX INFO: renamed from: i */
    public Attachment m30056i() {
        return this.f33929d;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m30057j(Object obj, Class<?> cls) {
        Class<?> cls2 = f33925g.get(cls.getCanonicalName());
        return obj != null && cls.isPrimitive() && cls2 != null && cls2.isInstance(obj);
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m30058k(String str, Object obj) {
        this.f33926a.put(str, obj);
    }

    /* JADX INFO: renamed from: l */
    public void m30059l(ReplayRecording replayRecording) {
        this.f33931f = replayRecording;
    }

    /* JADX INFO: renamed from: m */
    public void m30060m(Attachment attachment) {
        this.f33928c = attachment;
    }

    /* JADX INFO: renamed from: n */
    public void m30061n(Attachment attachment) {
        this.f33930e = attachment;
    }

    /* JADX INFO: renamed from: o */
    public void m30062o(Attachment attachment) {
        this.f33929d = attachment;
    }
}
