package io.sentry;

import io.sentry.vendor.gson.stream.b;
import java.io.Closeable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/** ObjectReader.java */
public interface M0 extends Closeable {
    static Date F0(String text, ILogger iLogger) {
        if (text == null) {
            return null;
        } else {
            try {
                return j.e(text);
            } catch (Exception error) {
                try {
                    return j.f(text);
                } catch (Exception error2) {
                    iLogger.b(h2.ERROR, "Error when deserializing millis timestamp format.", error2);
                    return null;
                }
            }
        }
    }

    Map B(ILogger iLogger, h0 value);

    long B0();

    Long F();

    List H0(ILogger iLogger, h0 value);

    TimeZone L(ILogger iLogger);

    float M();

    double O();

    String P();

    Map S(ILogger iLogger, h0 value);

    void T(ILogger iLogger, Map map, String text);

    Double Y();

    String a0();

    Date d0(ILogger iLogger);

    int e0();

    void h(boolean flag);

    Boolean h0();

    void k();

    void m();

    Float o0();

    b peek();

    Object q0(ILogger iLogger, h0 value);

    String s();

    void x();

    Object y0();

    Integer z();
}
