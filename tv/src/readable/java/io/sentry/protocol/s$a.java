package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.h2;
import java.util.HashMap;

/** SentryPackage.java */
public final class s$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public s b(M0 value, ILogger iLogger) {
        value.l();
        String text = null;
        String text2 = null;
        HashMap hashMap = null;

        while (value.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String text3 = value.Z();
            text3.hashCode();
            if (!text3.equals("name")) {
                if (!text3.equals("version")) {
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }

                    value.V(iLogger, hashMap2, text3);
                    hashMap = hashMap2;
                } else {
                    text2 = value.q();
                }
            } else {
                text = value.q();
            }
        }

        value.j();
        if (text == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"name\"");
            iLogger.b(h2.ERROR, "Missing required field \"name\"", illegalStateException);
            throw illegalStateException;
        } else if (text2 != null) {
            s value2 = new s(text, text2);
            value2.a(hashMap);
            return value2;
        } else {
            IllegalStateException illegalStateException2 = new IllegalStateException("Missing required field \"version\"");
            iLogger.b(h2.ERROR, "Missing required field \"version\"", illegalStateException2);
            throw illegalStateException2;
        }
    }
}
