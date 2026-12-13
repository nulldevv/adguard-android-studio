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
/* JADX INFO: loaded from: classes2.dex */
public final class JsonObjectReader implements ObjectReader2 {

    /* JADX INFO: renamed from: e */
    public final JsonReader2 f15562e;

    public JsonObjectReader(Reader reader) {
        this.f15562e = new JsonReader2(reader);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: C0 */
    public <T> List<T> mo16095C0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (this.f15562e.peek() == JsonToken2.NULL) {
            this.f15562e.m18644g0();
            return null;
        }
        this.f15562e.m18643f();
        ArrayList arrayList = new ArrayList();
        if (this.f15562e.m18630J()) {
            do {
                try {
                    arrayList.add(jsonDeserializer2.mo15893a(this, iLogger));
                } catch (Exception e9) {
                    iLogger.mo15856b(SentryLevel.WARNING, "Failed to deserialize object in list.", e9);
                }
            } while (this.f15562e.peek() == JsonToken2.BEGIN_OBJECT);
        }
        this.f15562e.m18654u();
        return arrayList;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: D */
    public Long mo16096D() throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return Long.valueOf(this.f15562e.m18657x0());
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: L */
    public TimeZone mo16097L(ILogger iLogger) throws IOException {
        if (this.f15562e.peek() == JsonToken2.NULL) {
            this.f15562e.m18644g0();
            return null;
        }
        try {
            return TimeZone.getTimeZone(this.f15562e.m18652q());
        } catch (Exception e9) {
            iLogger.mo15856b(SentryLevel.ERROR, "Error when deserializing TimeZone", e9);
            return null;
        }
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: M */
    public float mo16098M() {
        return (float) this.f15562e.m18635O();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: O */
    public double mo16099O() {
        return this.f15562e.m18635O();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: P */
    public String mo16100P() throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return this.f15562e.m18652q();
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: U */
    public <T> Map<String, T> mo16101U(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (this.f15562e.peek() == JsonToken2.NULL) {
            this.f15562e.m18644g0();
            return null;
        }
        this.f15562e.m18648l();
        HashMap map = new HashMap();
        if (this.f15562e.m18630J()) {
            while (true) {
                try {
                    map.put(this.f15562e.m18641Z(), jsonDeserializer2.mo15893a(this, iLogger));
                } catch (Exception e9) {
                    iLogger.mo15856b(SentryLevel.WARNING, "Failed to deserialize object in map.", e9);
                }
                if (this.f15562e.peek() != JsonToken2.BEGIN_OBJECT && this.f15562e.peek() != JsonToken2.NAME) {
                    break;
                }
            }
        }
        this.f15562e.m18647j();
        return map;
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
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return Double.valueOf(this.f15562e.m18635O());
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: Z */
    public String mo16104Z() {
        return this.f15562e.m18641Z();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f15562e.close();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: d0 */
    public Date mo16105d0(ILogger iLogger) throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return ObjectReader2.m16094B0(this.f15562e.m18652q(), iLogger);
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: e0 */
    public int mo16106e0() {
        return this.f15562e.m18642e0();
    }

    /* JADX INFO: renamed from: f */
    public void m17698f() {
        this.f15562e.m18643f();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: h */
    public void mo16107h(boolean z9) {
        this.f15562e.m18645h(z9);
    }

    /* JADX INFO: renamed from: i */
    public void m17699i() {
        this.f15562e.m18654u();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: i0 */
    public Boolean mo16108i0() throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return Boolean.valueOf(this.f15562e.m18639T());
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: j */
    public void mo16109j() {
        this.f15562e.m18647j();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: l */
    public void mo16110l() {
        this.f15562e.m18648l();
    }

    /* JADX INFO: renamed from: m */
    public boolean m17700m() {
        return this.f15562e.m18630J();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: n0 */
    public Float mo16111n0() throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return Float.valueOf(mo16098M());
        }
        this.f15562e.m18644g0();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public boolean m17701o() {
        return this.f15562e.m18639T();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: p0 */
    public <T> T mo16112p0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return jsonDeserializer2.mo15893a(this, iLogger);
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    public JsonToken2 peek() {
        return this.f15562e.peek();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: q */
    public String mo16113q() {
        return this.f15562e.m18652q();
    }

    /* JADX INFO: renamed from: u */
    public void m17702u() {
        this.f15562e.m18644g0();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: w */
    public void mo16114w() throws IOException {
        this.f15562e.m18656w();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: w0 */
    public Object mo16115w0() {
        return new JsonObjectDeserializer().m17666e(this);
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: x0 */
    public long mo16116x0() {
        return this.f15562e.m18657x0();
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: y */
    public Integer mo16117y() throws IOException {
        if (this.f15562e.peek() != JsonToken2.NULL) {
            return Integer.valueOf(this.f15562e.m18642e0());
        }
        this.f15562e.m18644g0();
        return null;
    }

    @Override // io.sentry.ObjectReader2
    /* JADX INFO: renamed from: z */
    public <T> Map<String, List<T>> mo16118z(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2) throws IOException {
        if (peek() == JsonToken2.NULL) {
            m17702u();
            return null;
        }
        HashMap map = new HashMap();
        mo16110l();
        if (m17700m()) {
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
    }
}
