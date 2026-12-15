package io.sentry;

import io.sentry.vendor.gson.stream.b;
import java.util.concurrent.ConcurrentHashMap;

/** SentryAppStartProfilingOptions.java */
public final class s1$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public s1 b(M0 value, ILogger iLogger) {
        value.m();
        s1 value2 = new s1();
        ConcurrentHashMap concurrentHashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -566246656:
                    if (text.equals("trace_sampled")) {
                        octet = 0;
                    }
                    break;
                case -450071601:
                    if (text.equals("profiling_traces_dir_path")) {
                        octet = 1;
                    }
                    break;
                case -116896685:
                    if (text.equals("is_profiling_enabled")) {
                        octet = 2;
                    }
                    break;
                case -69617820:
                    if (text.equals("profile_sampled")) {
                        octet = 3;
                    }
                    break;
                case 1583866442:
                    if (text.equals("profiling_traces_hz")) {
                        octet = 4;
                    }
                    break;
                case 1653938779:
                    if (text.equals("trace_sample_rate")) {
                        octet = 5;
                    }
                    break;
                case 2140552383:
                    if (text.equals("profile_sample_rate")) {
                        octet = 6;
                    }
            }

            switch (octet) {
                case 0:
                    Boolean value3 = value.h0();
                    if (value3 != null) {
                        value2.j = value3;
                    }
                    break;
                case 1:
                    String text2 = value.P();
                    if (text2 != null) {
                        value2.l = text2;
                    }
                    break;
                case 2:
                    Boolean value4 = value.h0();
                    if (value4 != null) {
                        value2.m = value4;
                    }
                    break;
                case 3:
                    Boolean value5 = value.h0();
                    if (value5 != null) {
                        value2.e = value5;
                    }
                    break;
                case 4:
                    Integer integer = value.z();
                    if (integer != null) {
                        value2.n = integer;
                    }
                    break;
                case 5:
                    Double value6 = value.Y();
                    if (value6 != null) {
                        value2.k = value6;
                    }
                    break;
                case 6:
                    Double value7 = value.Y();
                    if (value7 != null) {
                        value2.i = value7;
                    }
                    break;
                default:
                    ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
                    if (concurrentHashMap == null) {
                        concurrentHashMap2 = new ConcurrentHashMap();
                    }

                    value.T(iLogger, concurrentHashMap2, text);
                    concurrentHashMap = concurrentHashMap2;
            }
        }

        value2.h(concurrentHashMap);
        value.k();
        return value2;
    }
}
