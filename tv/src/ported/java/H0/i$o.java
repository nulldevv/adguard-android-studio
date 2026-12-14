package H0;

/** PlusState.kt */
public final class i$o implements H0.i {
    public final String e;
    public final H0.i$r i;
    public final H0.i$q j;
    public final H0.i$l k;
    public final int l;
    public final int m;
    public final java.util.Date n;
    public final String o;

    public i$o(String licenseKey, H0.i$r subscriptionType, H0.i$q subscriptionDuration, H0.i$l licenseDuration, int value, int value2, java.util.Date expirationDate, String text) {
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.f((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.f((Object) subscriptionDuration, "subscriptionDuration");
        kotlin.jvm.internal.p.f((Object) licenseDuration, "licenseDuration");
        kotlin.jvm.internal.p.f((Object) expirationDate, "expirationDate");
        this.e = licenseKey;
        this.i = subscriptionType;
        this.j = subscriptionDuration;
        this.k = licenseDuration;
        this.l = value;
        this.m = value2;
        this.n = expirationDate;
        this.o = text;
    }

    public final java.util.Date a() {
        return this.n;
    }

    public final int b() {
        return this.l;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.o;
    }

    public final int e() {
        return this.m;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$o;
            if (flag) {
                H0.i$o item = (H0.i$o) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    H0.i$r item2 = this.i;
                    H0.i$r item3 = item.i;
                    if (item2 == item3) {
                        H0.i$q item4 = this.j;
                        H0.i$q item5 = item.j;
                        if (item4 == item5) {
                            H0.i$l item6 = this.k;
                            H0.i$l item7 = item.k;
                            boolean flag3 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                            if (flag3) {
                                int value = this.l;
                                int value2 = item.l;
                                if (value == value2) {
                                    int value3 = this.m;
                                    int value4 = item.m;
                                    if (value3 == value4) {
                                        java.util.Date date = this.n;
                                        java.util.Date date2 = item.n;
                                        boolean flag4 = kotlin.jvm.internal.p.a((Object) date, (Object) date2);
                                        if (flag4) {
                                            String text3 = this.o;
                                            String text4 = item.o;
                                            boolean flag5 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                                            if (flag5) {
                                                return true;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final H0.i$q f() {
        return this.j;
    }

    public final H0.i$r g() {
        return this.i;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        H0.i$r item = this.i;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        H0.i$q item2 = this.j;
        int value6 = item2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        H0.i$l item3 = this.k;
        int value9 = item3.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        int value12 = this.l;
        int value13 = Integer.hashCode(value12);
        int value14 = (value11 + value13);
        int value15 = (value14 * 31);
        int value16 = this.m;
        int value17 = Integer.hashCode(value16);
        int value18 = (value15 + value17);
        int value19 = (value18 * 31);
        java.util.Date date = this.n;
        int value20 = date.hashCode();
        int value21 = (value19 + value20);
        int value22 = (value21 * 31);
        String text2 = this.o;
        if (text2 != null) {
            int value23 = text2.hashCode();
            return (value22 + value23);
        }
        return (value22 + 0);
    }

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        String text = this.e;
        H0.i$r item = this.i;
        H0.i$q item2 = this.j;
        H0.i$l item3 = this.k;
        int value = this.l;
        int value2 = this.m;
        java.util.Date date = this.n;
        String text2 = this.o;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PaidSubscription(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(", subscriptionType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", subscriptionDuration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", licenseDuration=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", licenseDevicesCount=");
        stringBuilder.append(value);
        stringBuilder.append(", licenseMaxDevicesCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", expirationDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", licenseKeyOwner=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
