package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken2;
import java.io.Closeable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.M0, reason: use source file name */
/* JADX INFO: compiled from: ObjectReader.java */
/* JADX INFO: loaded from: classes2.dex */
public interface ObjectReader2 extends Closeable {
    /* JADX INFO: renamed from: B0 */
    static Date m16094B0(String str, ILogger iLogger) {
        if (str == null) {
            return null;
        }
        try {
            try {
                return DateUtils.m17633e(str);
            } catch (Exception e9) {
                iLogger.mo15856b(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", e9);
                return null;
            }
        } catch (Exception unused) {
            return DateUtils.m17634f(str);
        }
    }

    /* JADX INFO: renamed from: C0 */
    <T> List<T> mo16095C0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    /* JADX INFO: renamed from: D */
    Long mo16096D();

    /* JADX INFO: renamed from: L */
    TimeZone mo16097L(ILogger iLogger);

    /* JADX INFO: renamed from: M */
    float mo16098M();

    /* JADX INFO: renamed from: O */
    double mo16099O();

    /* JADX INFO: renamed from: P */
    String mo16100P();

    /* JADX INFO: renamed from: U */
    <T> Map<String, T> mo16101U(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    /* JADX INFO: renamed from: V */
    void mo16102V(ILogger iLogger, Map<String, Object> map, String str);

    /* JADX INFO: renamed from: Y */
    Double mo16103Y();

    /* JADX INFO: renamed from: Z */
    String mo16104Z();

    /* JADX INFO: renamed from: d0 */
    Date mo16105d0(ILogger iLogger);

    /* JADX INFO: renamed from: e0 */
    int mo16106e0();

    /* JADX INFO: renamed from: h */
    void mo16107h(boolean z9);

    /* JADX INFO: renamed from: i0 */
    Boolean mo16108i0();

    /* JADX INFO: renamed from: j */
    void mo16109j();

    /* JADX INFO: renamed from: l */
    void mo16110l();

    /* JADX INFO: renamed from: n0 */
    Float mo16111n0();

    /* JADX INFO: renamed from: p0 */
    <T> T mo16112p0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    JsonToken2 peek();

    /* JADX INFO: renamed from: q */
    String mo16113q();

    /* JADX INFO: renamed from: w */
    void mo16114w();

    /* JADX INFO: renamed from: w0 */
    Object mo16115w0();

    /* JADX INFO: renamed from: x0 */
    long mo16116x0();

    /* JADX INFO: renamed from: y */
    Integer mo16117y();

    /* JADX INFO: renamed from: z */
    <T> Map<String, List<T>> mo16118z(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);
}
