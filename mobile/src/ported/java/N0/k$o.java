package N0;

/** PlusState.kt */
public final class k$o implements N0.k {
    public final String e;
    public final N0.k$r i;
    public final N0.k$q j;
    public final N0.k$l k;
    public final int l;
    public final int m;
    public final java.util.Date n;
    public final String o;

    public k$o(String licenseKey, N0.k$r subscriptionType, N0.k$q subscriptionDuration, N0.k$l licenseDuration, int value, int value2, java.util.Date expirationDate, String text) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.g((Object) subscriptionDuration, "subscriptionDuration");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        kotlin.jvm.internal.p.g((Object) expirationDate, "expirationDate");
        this.e = licenseKey;
        this.i = subscriptionType;
        this.j = subscriptionDuration;
        this.k = licenseDuration;
        this.l = value;
        this.m = value2;
        this.n = expirationDate;
        this.o = text;
    }

    public final int a() {
        return this.l;
    }

    public final N0.k$l b() {
        return this.k;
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
            boolean flag = object instanceof N0.k$o;
            if (flag) {
                N0.k$o item = (N0.k$o) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    N0.k$r item2 = this.i;
                    N0.k$r item3 = item.i;
                    if (item2 == item3) {
                        N0.k$q item4 = this.j;
                        N0.k$q item5 = item.j;
                        if (item4 == item5) {
                            N0.k$l item6 = this.k;
                            N0.k$l item7 = item.k;
                            boolean flag3 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
                            if (flag3) {
                                int value = this.l;
                                int value2 = item.l;
                                if (value == value2) {
                                    int value3 = this.m;
                                    int value4 = item.m;
                                    if (value3 == value4) {
                                        java.util.Date date = this.n;
                                        java.util.Date date2 = item.n;
                                        boolean flag4 = kotlin.jvm.internal.p.b((Object) date, (Object) date2);
                                        if (flag4) {
                                            String text3 = this.o;
                                            String text4 = item.o;
                                            boolean flag5 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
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

    public final N0.k$q f() {
        return this.j;
    }

    public final N0.k$r g() {
        return this.i;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        N0.k$r item = this.i;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        N0.k$q item2 = this.j;
        int value6 = item2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        N0.k$l item3 = this.k;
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

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
    }

    public String toString() {
        String text = this.e;
        N0.k$r item = this.i;
        N0.k$q item2 = this.j;
        N0.k$l item3 = this.k;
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
