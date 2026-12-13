package io.sentry;

import io.sentry.util.Objects;
import java.net.URI;
import java.util.HashMap;

/* JADX INFO: renamed from: io.sentry.c1, reason: use source file name */
/* JADX INFO: compiled from: RequestDetailsResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestDetailsResolver {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f35176a;

    public RequestDetailsResolver(SentryOptions sentryOptions) {
        this.f35176a = (SentryOptions) Objects.m32754c(sentryOptions, "options is required");
    }

    /* JADX INFO: renamed from: a */
    public RequestDetails m31550a() {
        String str;
        Dsn dsnRetrieveParsedDsn = this.f35176a.retrieveParsedDsn();
        URI uriM32321c = dsnRetrieveParsedDsn.m32321c();
        String string = uriM32321c.resolve(uriM32321c.getPath() + "/envelope/").toString();
        String strM32319a = dsnRetrieveParsedDsn.m32319a();
        String strM32320b = dsnRetrieveParsedDsn.m32320b();
        StringBuilder sb = new StringBuilder();
        sb.append("Sentry sentry_version=7,sentry_client=");
        sb.append(this.f35176a.getSentryClientName());
        sb.append(",sentry_key=");
        sb.append(strM32319a);
        if (strM32320b == null || strM32320b.length() <= 0) {
            str = "";
        } else {
            str = ",sentry_secret=" + strM32320b;
        }
        sb.append(str);
        String string2 = sb.toString();
        String sentryClientName = this.f35176a.getSentryClientName();
        HashMap map = new HashMap();
        map.put("User-Agent", sentryClientName);
        map.put("X-Sentry-Auth", string2);
        return new RequestDetails(string, map);
    }
}
