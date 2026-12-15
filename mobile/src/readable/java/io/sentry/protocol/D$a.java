package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.M0;
import io.sentry.h0;
import io.sentry.vendor.gson.stream.b;
import java.util.HashMap;

/** ViewHierarchyNode.java */
public final class D$a implements h0 {
    public Object a(M0 value, ILogger iLogger) {
        return this.b(value, iLogger);
    }

    public D b(M0 value, ILogger iLogger) {
        D value2 = new D();
        value.m();
        HashMap hashMap = null;

        while (value.peek() == b.NAME) {
            String text = value.a0();
            text.hashCode();
            int number = text.hashCode();
            byte octet = -1;
            switch (number) {
                case -1784982718:
                    if (text.equals("rendering_system")) {
                        octet = 0;
                    }
                    break;
                case -1618432855:
                    if (text.equals("identifier")) {
                        octet = 1;
                    }
                    break;
                case -1221029593:
                    if (text.equals("height")) {
                        octet = 2;
                    }
                    break;
                case 120:
                    if (text.equals("x")) {
                        octet = 3;
                    }
                    break;
                case 121:
                    if (text.equals("y")) {
                        octet = 4;
                    }
                    break;
                case 114586:
                    if (text.equals("tag")) {
                        octet = 5;
                    }
                    break;
                case 3575610:
                    if (text.equals("type")) {
                        octet = 6;
                    }
                    break;
                case 92909918:
                    if (text.equals("alpha")) {
                        octet = 7;
                    }
                    break;
                case 113126854:
                    if (text.equals("width")) {
                        octet = 8;
                    }
                    break;
                case 1659526655:
                    if (text.equals("children")) {
                        octet = 9;
                    }
                    break;
                case 1941332754:
                    if (text.equals("visibility")) {
                        octet = 10;
                    }
            }

            switch (octet) {
                case 0:
                    D.a(value2, value.P());
                    break;
                case 1:
                    D.d(value2, value.P());
                    break;
                case 2:
                    D.g(value2, value.Y());
                    break;
                case 3:
                    D.h(value2, value.Y());
                    break;
                case 4:
                    D.i(value2, value.Y());
                    break;
                case 5:
                    D.e(value2, value.P());
                    break;
                case 6:
                    D.c(value2, value.P());
                    break;
                case 7:
                    D.k(value2, value.Y());
                    break;
                case 8:
                    D.f(value2, value.Y());
                    break;
                case 9:
                    D.b(value2, value.H0(iLogger, this));
                    break;
                case 10:
                    D.j(value2, value.P());
                    break;
                default:
                    HashMap hashMap2 = hashMap;
                    if (hashMap == null) {
                        hashMap2 = new HashMap();
                    }

                    value.T(iLogger, hashMap2, text);
                    hashMap = hashMap2;
            }
        }

        value.k();
        value2.q(hashMap);
        return value2;
    }
}
