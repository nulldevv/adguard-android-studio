package io.sentry.android.core;

import android.net.NetworkCapabilities;
import io.sentry.j;
import io.sentry.android.core.internal.util.a;
import io.sentry.util.p;

/** NetworkBreadcrumbsIntegration.java */
public class NetworkBreadcrumbsIntegration$b {
    public final int a;
    public final int b;
    public final int c;
    public long d;
    public final boolean e;
    public final String f;

    public NetworkBreadcrumbsIntegration$b(NetworkCapabilities networkCapabilities, T value, long number) {
        p.c(networkCapabilities, "NetworkCapabilities is required");
        p.c(value, "BuildInfoProvider is required");
        this.a = networkCapabilities.getLinkDownstreamBandwidthKbps();
        this.b = networkCapabilities.getLinkUpstreamBandwidthKbps();
        int number2 = value.d();
        int number3 = 0;
        if (number2 >= 29) {
            number2 = l0.a(networkCapabilities);
        } else {
            number2 = 0;
        }

        if (number2 > -100) {
            number3 = number2;
        }

        this.c = number3;
        this.e = networkCapabilities.hasTransport(4);
        String text = io.sentry.android.core.internal.util.a.g(networkCapabilities, value);
        if (text == null) {
            text = "";
        }

        this.f = text;
        this.d = number;
    }

    public boolean a(NetworkBreadcrumbsIntegration$b value) {
        int number = Math.abs(this.c - value.c);
        int number2 = Math.abs(this.a - value.a);
        int number3 = Math.abs(this.b - value.b);
        double amount = j.k(Math.abs(this.d - value.d));
        boolean flag = false;
        boolean flag2 = amount < 5000.0;

        boolean flag3;
        if (!flag2 && number > 5) {
            flag3 = false;
        } else {
            flag3 = true;
        }

        boolean flag4;
        if (!flag2 && !(number2 <= Math.max(1000.0, Math.abs(this.a) * 0.1))) {
            flag4 = false;
        } else {
            flag4 = true;
        }

        if (!flag2 && !(number3 <= Math.max(1000.0, Math.abs(this.b) * 0.1))) {
            flag2 = false;
        } else {
            flag2 = true;
        }

        boolean flag5 = flag;
        if (this.e == value.e) {
            flag5 = flag;
            if (this.f.equals(value.f)) {
                flag5 = flag;
                if (flag3) {
                    flag5 = flag;
                    if (flag4) {
                        flag5 = flag;
                        if (flag2) {
                            flag5 = true;
                        }
                    }
                }
            }
        }

        return flag5;
    }
}
