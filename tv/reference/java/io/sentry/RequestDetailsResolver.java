package io.sentry;

import io.sentry.util.Objects;
import java.net.URI;
import java.util.HashMap;

/* JADX INFO: renamed from: io.sentry.c1, reason: use source file name */
/* JADX INFO: compiled from: RequestDetailsResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestDetailsResolver {

    /* JADX INFO: renamed from: a */
    public final SentryOptions f15324a;

    public RequestDetailsResolver(SentryOptions sentryOptions) {
        this.f15324a = (SentryOptions) Objects.m18574c(sentryOptions, "options is required");
    }

    /* JADX INFO: renamed from: a */
    public RequestDetails m17370a() {
        String str;
        Dsn dsnRetrieveParsedDsn = this.f15324a.retrieveParsedDsn();
        URI uriM18141c = dsnRetrieveParsedDsn.m18141c();
        String string = uriM18141c.resolve(uriM18141c.getPath() + "/envelope/").toString();
        String strM18139a = dsnRetrieveParsedDsn.m18139a();
        String strM18140b = dsnRetrieveParsedDsn.m18140b();
        StringBuilder sb = new StringBuilder();
        sb.append("Sentry sentry_version=7,sentry_client=");
        sb.append(this.f15324a.getSentryClientName());
        sb.append(",sentry_key=");
        sb.append(strM18139a);
        if (strM18140b == null || strM18140b.length() <= 0) {
            str = "";
        } else {
            str = ",sentry_secret=" + strM18140b;
        }
        sb.append(str);
        String string2 = sb.toString();
        String sentryClientName = this.f15324a.getSentryClientName();
        HashMap map = new HashMap();
        map.put("User-Agent", sentryClientName);
        map.put("X-Sentry-Auth", string2);
        return new RequestDetails(string, map);
    }
}
