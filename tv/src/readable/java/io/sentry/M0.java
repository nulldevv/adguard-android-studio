package io.sentry;

import io.sentry.vendor.gson.stream.b;
import java.io.Closeable;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/** ObjectReader.java */
public interface M0 extends Closeable {
    static Date B0(String text, ILogger iLogger) {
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

    List C0(ILogger iLogger, h0 value);

    Long D();

    TimeZone L(ILogger iLogger);

    float M();

    double O();

    String P();

    Map U(ILogger iLogger, h0 value);

    void V(ILogger iLogger, Map map, String text);

    Double Y();

    String Z();

    Date d0(ILogger iLogger);

    int e0();

    void h(boolean flag);

    Boolean i0();

    void j();

    void l();

    Float n0();

    Object p0(ILogger iLogger, h0 value);

    b peek();

    String q();

    void w();

    Object w0();

    long x0();

    Integer y();

    Map z(ILogger iLogger, h0 value);
}
