package io.sentry.clientreport;

/** ClientReportKey.java */
public final class d {
    public final String a;
    public final String b;

    public d(String text, String text2) {
        this.a = text;
        this.b = text2;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof io.sentry.clientreport.d;
            if (flag) {
                io.sentry.clientreport.d item = (io.sentry.clientreport.d) object;
                String text = this.b();
                String text2 = item.b();
                boolean flag2 = io.sentry.util.p.a((Object) text, (Object) text2);
                if (!flag2) {
                    return false;
                }
                String text3 = this.a();
                String text4 = item.a();
                boolean flag3 = io.sentry.util.p.a((Object) text3, (Object) text4);
                if (!flag3) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.b();
        String text2 = this.a();
        Object[] array = new Object[] {text, text2};
        return io.sentry.util.p.b(array);
    }
}
