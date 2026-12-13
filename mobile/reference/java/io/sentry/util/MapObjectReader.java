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
/* JADX INFO: loaded from: classes3.dex */
public final class MapObjectReader implements ObjectReader2 {

    /* JADX INFO: renamed from: e */
    public final Deque<Map.Entry<String, Object>> f35868e;

    public MapObjectReader(Map<String, Object> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f35868e = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: B */
    public <T> Map<String, List<T>> mo30275B(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m32750p();
            return null;
        }
        HashMap map = new HashMap();
        try {
            mo30292m();
            if (m32749n()) {
                while (true) {
                    String strMo30286a0 = mo30286a0();
                    List<T> listMo30278H0 = mo30278H0(iLogger, jsonDeserializer2);
                    if (listMo30278H0 != null) {
                        map.put(strMo30286a0, listMo30278H0);
                    }
                    if (peek() != JsonToken2.BEGIN_OBJECT && peek() != JsonToken2.NAME) {
                        break;
                    }
                }
            }
            mo30291k();
            return map;
        } catch (Exception e10) {
            throw new IOException(e10);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: B0 */
    public long mo30276B0() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return ((Number) objM32751v).longValue();
        }
        throw new IOException("Expected long");
    }

    /* JADX INFO: renamed from: D */
    public final <T> T m32746D(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) {
        Map.Entry<String, Object> entryPeekLast = this.f35868e.peekLast();
        if (entryPeekLast == null) {
            return null;
        }
        T t10 = (T) entryPeekLast.getValue();
        if (jsonDeserializer2 != null && iLogger != null) {
            return jsonDeserializer2.mo30073a(this, iLogger);
        }
        this.f35868e.removeLast();
        return t10;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: F */
    public Long mo30277F() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return Long.valueOf(((Number) objM32751v).longValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: H0 */
    public <T> List<T> mo30278H0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m32750p();
            return null;
        }
        try {
            m32747f();
            ArrayList arrayList = new ArrayList();
            if (m32749n()) {
                do {
                    try {
                        arrayList.add(jsonDeserializer2.mo30073a(this, iLogger));
                    } catch (Exception e10) {
                        iLogger.mo30036b(SentryLevel.WARNING, "Failed to deserialize object in list.", e10);
                    }
                } while (peek() == JsonToken2.BEGIN_OBJECT);
            }
            m32748i();
            return arrayList;
        } catch (Exception e11) {
            throw new IOException(e11);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: L */
    public TimeZone mo30279L(ILogger iLogger) {
        String strMo30282P = mo30282P();
        if (strMo30282P != null) {
            return TimeZone.getTimeZone(strMo30282P);
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: M */
    public float mo30280M() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return ((Number) objM32751v).floatValue();
        }
        throw new IOException("Expected float");
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: O */
    public double mo30281O() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return ((Number) objM32751v).doubleValue();
        }
        throw new IOException("Expected double");
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: P */
    public String mo30282P() {
        return (String) m32751v();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: S */
    public <T> Map<String, T> mo30283S(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m32750p();
            return null;
        }
        try {
            mo30292m();
            HashMap map = new HashMap();
            if (m32749n()) {
                while (true) {
                    try {
                        map.put(mo30286a0(), jsonDeserializer2.mo30073a(this, iLogger));
                    } catch (Exception e10) {
                        iLogger.mo30036b(SentryLevel.WARNING, "Failed to deserialize object in map.", e10);
                    }
                    if (peek() != JsonToken2.BEGIN_OBJECT && peek() != JsonToken2.NAME) {
                        break;
                    }
                }
            }
            mo30291k();
            return map;
        } catch (Exception e11) {
            throw new IOException(e11);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: T */
    public void mo30284T(ILogger iLogger, Map<String, Object> map, String str) {
        try {
            map.put(str, mo30297y0());
        } catch (Exception e10) {
            iLogger.mo30035a(SentryLevel.ERROR, e10, "Error deserializing unknown key: %s", str);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: Y */
    public Double mo30285Y() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return Double.valueOf(((Number) objM32751v).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: a0 */
    public String mo30286a0() throws IOException {
        Map.Entry<String, Object> entryPeekLast = this.f35868e.peekLast();
        if (entryPeekLast != null && entryPeekLast.getKey() != null) {
            return entryPeekLast.getKey();
        }
        throw new IOException("Expected a name but was " + peek());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f35868e.clear();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: d0 */
    public Date mo30287d0(ILogger iLogger) {
        return ObjectReader2.m30274F0(mo30282P(), iLogger);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: e0 */
    public int mo30288e0() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return ((Number) objM32751v).intValue();
        }
        throw new IOException("Expected int");
    }

    /* JADX INFO: renamed from: f */
    public void m32747f() throws IOException {
        Map.Entry<String, Object> entryRemoveLast = this.f35868e.removeLast();
        if (entryRemoveLast == null) {
            throw new IOException("No more entries");
        }
        Object value = entryRemoveLast.getValue();
        if (!(value instanceof List)) {
            throw new IOException("Current token is not an object");
        }
        this.f35868e.addLast(new AbstractMap.SimpleEntry(null, JsonToken2.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            this.f35868e.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: h0 */
    public Boolean mo30290h0() {
        return (Boolean) m32751v();
    }

    /* JADX INFO: renamed from: i */
    public void m32748i() {
        if (this.f35868e.size() > 1) {
            this.f35868e.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: k */
    public void mo30291k() {
        if (this.f35868e.size() > 1) {
            this.f35868e.removeLast();
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: m */
    public void mo30292m() throws IOException {
        Map.Entry<String, Object> entryRemoveLast = this.f35868e.removeLast();
        if (entryRemoveLast == null) {
            throw new IOException("No more entries");
        }
        Object value = entryRemoveLast.getValue();
        if (!(value instanceof Map)) {
            throw new IOException("Current token is not an object");
        }
        this.f35868e.addLast(new AbstractMap.SimpleEntry(null, JsonToken2.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            this.f35868e.addLast((Map.Entry) it.next());
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m32749n() {
        return !this.f35868e.isEmpty();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: o0 */
    public Float mo30293o0() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return Float.valueOf(((Number) objM32751v).floatValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public void m32750p() throws IOException {
        if (m32751v() == null) {
            return;
        }
        throw new IOException("Expected null but was " + peek());
    }

    @Override // io.sentry.ObjectReader2
    public JsonToken2 peek() {
        if (this.f35868e.isEmpty()) {
            return JsonToken2.END_DOCUMENT;
        }
        Map.Entry<String, Object> entryPeekLast = this.f35868e.peekLast();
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
    /* JADX INFO: renamed from: q0 */
    public <T> T mo30294q0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) {
        return (T) m32746D(iLogger, jsonDeserializer2);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: s */
    public String mo30295s() throws IOException {
        String str = (String) m32751v();
        if (str != null) {
            return str;
        }
        throw new IOException("Expected string");
    }

    /* JADX INFO: renamed from: v */
    public final <T> T m32751v() throws IOException {
        try {
            return (T) m32746D(null, null);
        } catch (Exception e10) {
            throw new IOException(e10);
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: y0 */
    public Object mo30297y0() {
        return m32751v();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: z */
    public Integer mo30298z() throws IOException {
        Object objM32751v = m32751v();
        if (objM32751v instanceof Number) {
            return Integer.valueOf(((Number) objM32751v).intValue());
        }
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: x */
    public void mo30296x() {
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: h */
    public void mo30289h(boolean z9) {
    }
}
