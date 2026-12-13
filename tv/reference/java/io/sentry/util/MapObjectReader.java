package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.ObjectReader2;
import io.sentry.SentryLevel;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.util.o, reason: use source file name */
/* JADX INFO: compiled from: MapObjectReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MapObjectReader implements ObjectReader2 {

    /* JADX INFO: renamed from: e */
    public final Deque<Map.Entry<String, Object>> f16016e;

    public MapObjectReader(Map<String, Object> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f16016e = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    /* JADX INFO: renamed from: B */
    public final <T> T m18566B(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) {
        Map.Entry<String, Object> entryPeekLast = this.f16016e.peekLast();
        if (entryPeekLast == null) {
            return null;
        }
        T t9 = (T) entryPeekLast.getValue();
        if (jsonDeserializer2 != null && iLogger != null) {
            return jsonDeserializer2.mo15893a(this, iLogger);
        }
        this.f16016e.removeLast();
        return t9;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: C0 */
    public <T> List<T> mo16095C0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m18570o();
            return null;
        }
        try {
            m18567f();
            ArrayList arrayList = new ArrayList();
            if (m18569m()) {
                do {
                    try {
                        arrayList.add(jsonDeserializer2.mo15893a(this, iLogger));
                    } catch (Exception e9) {
                        iLogger.mo15856b(SentryLevel.WARNING, "Failed to deserialize object in list.", e9);
                    }
                } while (peek() == JsonToken2.BEGIN_OBJECT);
            }
            m18568i();
            return arrayList;
        } catch (Exception e10) {
            throw new IOException(e10);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: D */
    public Long mo16096D() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return Long.valueOf(((Number) objM18571u).longValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: L */
    public TimeZone mo16097L(ILogger iLogger) {
        String strMo16100P = mo16100P();
        if (strMo16100P != null) {
            return TimeZone.getTimeZone(strMo16100P);
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: M */
    public float mo16098M() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return ((Number) objM18571u).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: O */
    public double mo16099O() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return ((Number) objM18571u).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: P */
    public String mo16100P() {
        return (String) m18571u();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: U */
    public <T> Map<String, T> mo16101U(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m18570o();
            return null;
        }
        try {
            mo16110l();
            HashMap map = new HashMap();
            if (m18569m()) {
                while (true) {
                    try {
                        map.put(mo16104Z(), jsonDeserializer2.mo15893a(this, iLogger));
                    } catch (Exception e9) {
                        iLogger.mo15856b(SentryLevel.WARNING, "Failed to deserialize object in map.", e9);
                    }
                    if (peek() != JsonToken2.BEGIN_OBJECT && peek() != JsonToken2.NAME) {
                        break;
                    }
                }
            }
            mo16109j();
            return map;
        } catch (Exception e10) {
            throw new IOException(e10);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: V */
    public void mo16102V(ILogger iLogger, Map<String, Object> map, String str) {
        try {
            map.put(str, mo16115w0());
        } catch (Exception e9) {
            iLogger.mo15855a(SentryLevel.ERROR, e9, "Error deserializing unknown key: %s", str);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: Y */
    public Double mo16103Y() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return Double.valueOf(((Number) objM18571u).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: Z */
    public String mo16104Z() throws IOException {
        Map.Entry<String, Object> entryPeekLast = this.f16016e.peekLast();
        if (entryPeekLast != null && entryPeekLast.getKey() != null) {
            return entryPeekLast.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f16016e.clear();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: d0 */
    public Date mo16105d0(ILogger iLogger) {
        return ObjectReader2.m16094B0(mo16100P(), iLogger);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: e0 */
    public int mo16106e0() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return ((Number) objM18571u).intValue();
        }
        throw new IOException("Expected int");
    }

    /* JADX INFO: renamed from: f */
    public void m18567f() throws IOException {
        Map.Entry<String, Object> entryRemoveLast = this.f16016e.removeLast();
        if (entryRemoveLast == null) {
            throw new IOException("No more entries");
        }
        Object value = entryRemoveLast.getValue();
        if (!(value instanceof List)) {
            throw new IOException("Current token is not an object");
        }
        this.f16016e.addLast(new AbstractMap.SimpleEntry(null, JsonToken2.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            this.f16016e.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    /* JADX INFO: renamed from: i */
    public void m18568i() {
        if (this.f16016e.size() > 1) {
            this.f16016e.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: i0 */
    public Boolean mo16108i0() {
        return (Boolean) m18571u();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: j */
    public void mo16109j() {
        if (this.f16016e.size() > 1) {
            this.f16016e.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: l */
    public void mo16110l() throws IOException {
        Map.Entry<String, Object> entryRemoveLast = this.f16016e.removeLast();
        if (entryRemoveLast == null) {
            throw new IOException("No more entries");
        }
        Object value = entryRemoveLast.getValue();
        if (!(value instanceof Map)) {
            throw new IOException("Current token is not an object");
        }
        this.f16016e.addLast(new AbstractMap.SimpleEntry(null, JsonToken2.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            this.f16016e.addLast((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m18569m() {
        return !this.f16016e.isEmpty();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: n0 */
    public Float mo16111n0() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return Float.valueOf(((Number) objM18571u).floatValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public void m18570o() throws IOException {
        if (m18571u() == null) {
            return;
        }
        throw new IOException("Expected null but was " + peek());
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: p0 */
    public <T> T mo16112p0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) {
        return (T) m18566B(iLogger, jsonDeserializer2);
    }

    @Override // io.sentry.ObjectReader2
    public JsonToken2 peek() {
        if (this.f16016e.isEmpty()) {
            return JsonToken2.END_DOCUMENT;
        }
        Map.Entry<String, Object> entryPeekLast = this.f16016e.peekLast();
        if (entryPeekLast == null) {
            return JsonToken2.END_DOCUMENT;
        }
        if (entryPeekLast.getKey() != null) {
            return JsonToken2.NAME;
        }
        Object value = entryPeekLast.getValue();
        if (value instanceof Map) {
            return JsonToken2.BEGIN_OBJECT;
        }
        if (value instanceof List) {
            return JsonToken2.BEGIN_ARRAY;
        }
        if (value instanceof String) {
            return JsonToken2.STRING;
        }
        if (value instanceof Number) {
            return JsonToken2.NUMBER;
        }
        if (value instanceof Boolean) {
            return JsonToken2.BOOLEAN;
        }
        return value instanceof JsonToken2 ? (JsonToken2) value : JsonToken2.END_DOCUMENT;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: q */
    public String mo16113q() throws IOException {
        String str = (String) m18571u();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    /* JADX INFO: renamed from: u */
    public final <T> T m18571u() throws IOException {
        try {
            return (T) m18566B(null, null);
        } catch (Exception e9) {
            throw new IOException(e9);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: w0 */
    public Object mo16115w0() {
        return m18571u();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: x0 */
    public long mo16116x0() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return ((Number) objM18571u).longValue();
        }
        throw new IOException("Expected long");
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: y */
    public Integer mo16117y() throws IOException {
        Object objM18571u = m18571u();
        if (objM18571u instanceof Number) {
            return Integer.valueOf(((Number) objM18571u).intValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: z */
    public <T> Map<String, List<T>> mo16118z(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m18570o();
            return null;
        }
        HashMap map = new HashMap();
        try {
            mo16110l();
            if (m18569m()) {
                while (true) {
                    String strMo16104Z = mo16104Z();
                    List<T> listMo16095C0 = mo16095C0(iLogger, jsonDeserializer2);
                    if (listMo16095C0 != null) {
                        map.put(strMo16104Z, listMo16095C0);
                    }
                    if (peek() != JsonToken2.BEGIN_OBJECT && peek() != JsonToken2.NAME) {
                        break;
                    }
                }
            }
            mo16109j();
            return map;
        } catch (Exception e9) {
            throw new IOException(e9);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: w */
    public void mo16114w() {
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: h */
    public void mo16107h(boolean z9) {
    }
}
