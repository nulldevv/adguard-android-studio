package N0;

/** PlusState.kt */
public final class k$p implements N0.k {
    public final String e;
    public final N0.k$r i;
    public final int j;
    public final int k;
    public final java.util.Date l;
    public final N0.k$q m;
    public final N0.k$l n;
    public final String o;

    public k$p(String licenseKey, N0.k$r subscriptionType, int value, int value2, java.util.Date nextBillDate, N0.k$q subscriptionDuration, N0.k$l licenseDuration, String text) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) subscriptionType, "subscriptionType");
        kotlin.jvm.internal.p.g((Object) nextBillDate, "nextBillDate");
        kotlin.jvm.internal.p.g((Object) subscriptionDuration, "subscriptionDuration");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        this.e = licenseKey;
        this.i = subscriptionType;
        this.j = value;
        this.k = value2;
        this.l = nextBillDate;
        this.m = subscriptionDuration;
        this.n = licenseDuration;
        this.o = text;
    }

    public final int a() {
        return this.j;
    }

    public final N0.k$l b() {
        return this.n;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.o;
    }

    public final int e() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$p;
            if (flag) {
                N0.k$p item = (N0.k$p) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    N0.k$r item2 = this.i;
                    N0.k$r item3 = item.i;
                    if (item2 == item3) {
                        int value = this.j;
                        int value2 = item.j;
                        if (value == value2) {
                            int value3 = this.k;
                            int value4 = item.k;
                            if (value3 == value4) {
                                java.util.Date date = this.l;
                                java.util.Date date2 = item.l;
                                boolean flag3 = kotlin.jvm.internal.p.b((Object) date, (Object) date2);
                                if (flag3) {
                                    N0.k$q item4 = this.m;
                                    N0.k$q item5 = item.m;
                                    if (item4 == item5) {
                                        N0.k$l item6 = this.n;
                                        N0.k$l item7 = item.n;
                                        boolean flag4 = kotlin.jvm.internal.p.b((Object) item6, (Object) item7);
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
        return this.m;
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
        int value6 = this.j;
        int value7 = Integer.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        int value10 = this.k;
        int value11 = Integer.hashCode(value10);
        int value12 = (value9 + value11);
        int value13 = (value12 * 31);
        java.util.Date date = this.l;
        int value14 = date.hashCode();
        int value15 = (value13 + value14);
        int value16 = (value15 * 31);
        N0.k$q item2 = this.m;
        int value17 = item2.hashCode();
        int value18 = (value16 + value17);
        int value19 = (value18 * 31);
        N0.k$l item3 = this.n;
        int value20 = item3.hashCode();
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
        int value = this.j;
        int value2 = this.k;
        java.util.Date date = this.l;
        N0.k$q item2 = this.m;
        N0.k$l item3 = this.n;
        String text2 = this.o;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PastDueSubscription(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(", subscriptionType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", licenseDevicesCount=");
        stringBuilder.append(value);
        stringBuilder.append(", licenseMaxDevicesCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", nextBillDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", subscriptionDuration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", licenseDuration=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", licenseKeyOwner=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
