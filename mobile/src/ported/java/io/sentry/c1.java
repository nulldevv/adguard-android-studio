package io.sentry;

/** RequestDetailsResolver.java */
public final class c1 {
    public final io.sentry.q2 a;

    public c1(io.sentry.q2 item) {
        Object object = io.sentry.util.p.c((Object) item, "options is required");
        io.sentry.q2 item2 = (io.sentry.q2) object;
        this.a = item2;
    }

    public io.sentry.b1 a() {
        io.sentry.q2 item = this.a;
        io.sentry.r item2 = item.retrieveParsedDsn();
        java.net.URI uRI = item2.c();
        StringBuilder stringBuilder = new StringBuilder();
        String text = uRI.getPath();
        stringBuilder.append(text);
        stringBuilder.append("/envelope/");
        String text2 = stringBuilder.toString();
        java.net.URI uRI2 = uRI.resolve(text2);
        String text3 = uRI2.toString();
        String text4 = item2.a();
        String text5 = item2.b();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Sentry sentry_version=7,sentry_client=");
        io.sentry.q2 item3 = this.a;
        String text6 = item3.getSentryClientName();
        stringBuilder2.append(text6);
        stringBuilder2.append(",sentry_key=");
        stringBuilder2.append(text4);
        if (text5 == null) {
            stringBuilder2.append("");
            String text7 = stringBuilder2.toString();
            io.sentry.q2 item4 = this.a;
            String text8 = item4.getSentryClientName();
            java.util.HashMap hashMap = new java.util.HashMap();
            ((java.util.Map) hashMap).put((Object) "User-Agent", (Object) text8);
            ((java.util.Map) hashMap).put((Object) "X-Sentry-Auth", (Object) text7);
            return new io.sentry.b1(text3, (java.util.Map) hashMap);
        }
        int value = text5.length();
        if (value <= 0) {
            stringBuilder2.append("");
            String text9 = stringBuilder2.toString();
            io.sentry.q2 item5 = this.a;
            String text10 = item5.getSentryClientName();
            java.util.HashMap hashMap2 = new java.util.HashMap();
            ((java.util.Map) hashMap2).put((Object) "User-Agent", (Object) text10);
            ((java.util.Map) hashMap2).put((Object) "X-Sentry-Auth", (Object) text9);
            return new io.sentry.b1(text3, (java.util.Map) hashMap2);
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(",sentry_secret=");
        stringBuilder3.append(text5);
        String text11 = stringBuilder3.toString();
        stringBuilder2.append(text11);
        String text12 = stringBuilder2.toString();
        io.sentry.q2 item6 = this.a;
        String text13 = item6.getSentryClientName();
        java.util.HashMap hashMap3 = new java.util.HashMap();
        ((java.util.Map) hashMap3).put((Object) "User-Agent", (Object) text13);
        ((java.util.Map) hashMap3).put((Object) "X-Sentry-Auth", (Object) text12);
        return new io.sentry.b1(text3, (java.util.Map) hashMap3);
    }
}
