package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken2;
import java.io.Closeable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.M0, reason: use source file name */
/* JADX INFO: compiled from: ObjectReader.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ObjectReader2 extends Closeable {
    /* JADX INFO: renamed from: F0 */
    static Date m30274F0(String str, ILogger iLogger) {
        if (str == null) {
            return null;
        }
        try {
            try {
                return DateUtils2.m31813e(str);
            } catch (Exception e10) {
                iLogger.mo30036b(SentryLevel.ERROR, "Error when deserializing millis timestamp format.", e10);
                return null;
            }
        } catch (Exception unused) {
            return DateUtils2.m31814f(str);
        }
    }

    /* JADX INFO: renamed from: B */
    <T> Map<String, List<T>> mo30275B(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    /* JADX INFO: renamed from: B0 */
    long mo30276B0();

    /* JADX INFO: renamed from: F */
    Long mo30277F();

    /* JADX INFO: renamed from: H0 */
    <T> List<T> mo30278H0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    /* JADX INFO: renamed from: L */
    TimeZone mo30279L(ILogger iLogger);

    /* JADX INFO: renamed from: M */
    float mo30280M();

    /* JADX INFO: renamed from: O */
    double mo30281O();

    /* JADX INFO: renamed from: P */
    String mo30282P();

    /* JADX INFO: renamed from: S */
    <T> Map<String, T> mo30283S(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    /* JADX INFO: renamed from: T */
    void mo30284T(ILogger iLogger, Map<String, Object> map, String str);

    /* JADX INFO: renamed from: Y */
    Double mo30285Y();

    /* JADX INFO: renamed from: a0 */
    String mo30286a0();

    /* JADX INFO: renamed from: d0 */
    Date mo30287d0(ILogger iLogger);

    /* JADX INFO: renamed from: e0 */
    int mo30288e0();

    /* JADX INFO: renamed from: h */
    void mo30289h(boolean z9);

    /* JADX INFO: renamed from: h0 */
    Boolean mo30290h0();

    /* JADX INFO: renamed from: k */
    void mo30291k();

    /* JADX INFO: renamed from: m */
    void mo30292m();

    /* JADX INFO: renamed from: o0 */
    Float mo30293o0();

    JsonToken2 peek();

    /* JADX INFO: renamed from: q0 */
    <T> T mo30294q0(ILogger iLogger, JsonDeserializer2<T> jsonDeserializer2);

    /* JADX INFO: renamed from: s */
    String mo30295s();

    /* JADX INFO: renamed from: x */
    void mo30296x();

    /* JADX INFO: renamed from: y0 */
    Object mo30297y0();

    /* JADX INFO: renamed from: z */
    Integer mo30298z();
}
