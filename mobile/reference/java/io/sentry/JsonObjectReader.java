package io.sentry;

import io.sentry.vendor.gson.stream.JsonReader2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.n0, reason: use source file name */
/* JADX INFO: compiled from: JsonObjectReader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JsonObjectReader implements ObjectReader2 {

    /* JADX INFO: renamed from: e */
    public final JsonReader2 f35414e;

    public JsonObjectReader(Reader reader) {
        this.f35414e = new JsonReader2(reader);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: B */
    public <T> Map<String, List<T>> mo30275B(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m31882v();
            return null;
        }
        HashMap map = new HashMap();
        mo30292m();
        if (m31880n()) {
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
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: B0 */
    public long mo30276B0() {
        return this.f35414e.m32806B0();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: F */
    public Long mo30277F() throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return Long.valueOf(this.f35414e.m32806B0());
        }
        this.f35414e.m32828l0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: H0 */
    public <T> List<T> mo30278H0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (this.f35414e.peek() == JsonToken2.NULL) {
            this.f35414e.m32828l0();
            return null;
        }
        this.f35414e.m32823f();
        ArrayList arrayList = new ArrayList();
        if (this.f35414e.m32810K()) {
            do {
                try {
                    arrayList.add(jsonDeserializer2.mo30073a(this, iLogger));
                } catch (Exception e10) {
                    iLogger.mo30036b(SentryLevel.WARNING, "Failed to deserialize object in list.", e10);
                }
            } while (this.f35414e.peek() == JsonToken2.BEGIN_OBJECT);
        }
        this.f35414e.m32835v();
        return arrayList;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: L */
    public TimeZone mo30279L(ILogger iLogger) throws IOException {
        if (this.f35414e.peek() == JsonToken2.NULL) {
            this.f35414e.m32828l0();
            return null;
        }
        try {
            return TimeZone.getTimeZone(this.f35414e.m32833s());
        } catch (Exception e10) {
            iLogger.mo30036b(SentryLevel.ERROR, "Error when deserializing TimeZone", e10);
            return null;
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: M */
    public float mo30280M() {
        return (float) this.f35414e.m32812O();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: O */
    public double mo30281O() {
        return this.f35414e.m32812O();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: P */
    public String mo30282P() throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return this.f35414e.m32833s();
        }
        this.f35414e.m32828l0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: S */
    public <T> Map<String, T> mo30283S(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (this.f35414e.peek() == JsonToken2.NULL) {
            this.f35414e.m32828l0();
            return null;
        }
        this.f35414e.m32829m();
        HashMap map = new HashMap();
        if (this.f35414e.m32810K()) {
            while (true) {
                try {
                    map.put(this.f35414e.m32821a0(), jsonDeserializer2.mo30073a(this, iLogger));
                } catch (Exception e10) {
                    iLogger.mo30036b(SentryLevel.WARNING, "Failed to deserialize object in map.", e10);
                }
                if (this.f35414e.peek() != JsonToken2.BEGIN_OBJECT && this.f35414e.peek() != JsonToken2.NAME) {
                    break;
                }
            }
        }
        this.f35414e.m32827k();
        return map;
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
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return Double.valueOf(this.f35414e.m32812O());
        }
        this.f35414e.m32828l0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: a0 */
    public String mo30286a0() {
        return this.f35414e.m32821a0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f35414e.close();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: d0 */
    public Date mo30287d0(ILogger iLogger) throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return ObjectReader2.m30274F0(this.f35414e.m32833s(), iLogger);
        }
        this.f35414e.m32828l0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: e0 */
    public int mo30288e0() {
        return this.f35414e.m32822e0();
    }

    /* JADX INFO: renamed from: f */
    public void m31878f() {
        this.f35414e.m32823f();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: h */
    public void mo30289h(boolean z9) {
        this.f35414e.m32825h(z9);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: h0 */
    public Boolean mo30290h0() throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return Boolean.valueOf(this.f35414e.m32820X());
        }
        this.f35414e.m32828l0();
        return null;
    }

    /* JADX INFO: renamed from: i */
    public void m31879i() {
        this.f35414e.m32835v();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: k */
    public void mo30291k() {
        this.f35414e.m32827k();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: m */
    public void mo30292m() {
        this.f35414e.m32829m();
    }

    /* JADX INFO: renamed from: n */
    public boolean m31880n() {
        return this.f35414e.m32810K();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: o0 */
    public Float mo30293o0() throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return Float.valueOf(mo30280M());
        }
        this.f35414e.m32828l0();
        return null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m31881p() {
        return this.f35414e.m32820X();
    }

    @Override // io.sentry.ObjectReader2
    public JsonToken2 peek() {
        return this.f35414e.peek();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: q0 */
    public <T> T mo30294q0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return jsonDeserializer2.mo30073a(this, iLogger);
        }
        this.f35414e.m32828l0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: s */
    public String mo30295s() {
        return this.f35414e.m32833s();
    }

    /* JADX INFO: renamed from: v */
    public void m31882v() {
        this.f35414e.m32828l0();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: x */
    public void mo30296x() throws IOException {
        this.f35414e.m32836x();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: y0 */
    public Object mo30297y0() {
        return new JsonObjectDeserializer().m31846e(this);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: z */
    public Integer mo30298z() throws IOException {
        if (this.f35414e.peek() != JsonToken2.NULL) {
            return Integer.valueOf(this.f35414e.m32822e0());
        }
        this.f35414e.m32828l0();
        return null;
    }
}
