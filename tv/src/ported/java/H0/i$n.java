package H0;

/** PlusState.kt */
public final class i$n implements H0.i {
    public final String e;
    public final H0.i$m i;
    public final H0.i$l j;
    public final int k;
    public final int l;
    public final String m;

    public i$n(String licenseKey, H0.i$m licenseType, H0.i$l licenseDuration, int value, int value2, String text) {
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.f((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.f((Object) licenseDuration, "licenseDuration");
        this.e = licenseKey;
        this.i = licenseType;
        this.j = licenseDuration;
        this.k = value;
        this.l = value2;
        this.m = text;
    }

    public final int a() {
        return this.k;
    }

    public final H0.i$l b() {
        return this.j;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.m;
    }

    public final int e() {
        return this.l;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$n;
            if (flag) {
                H0.i$n item = (H0.i$n) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    H0.i$m item2 = this.i;
                    H0.i$m item3 = item.i;
                    if (item2 == item3) {
                        H0.i$l item4 = this.j;
                        H0.i$l item5 = item.j;
                        boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                        if (flag3) {
                            int value = this.k;
                            int value2 = item.k;
                            if (value == value2) {
                                int value3 = this.l;
                                int value4 = item.l;
                                if (value3 == value4) {
                                    String text3 = this.m;
                                    String text4 = item.m;
                                    boolean flag4 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                                    if (flag4) {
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
        return true;
    }

    public final H0.i$m f() {
        return this.i;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        H0.i$m item = this.i;
        int value3 = item.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        H0.i$l item2 = this.j;
        int value6 = item2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        int value9 = this.k;
        int value10 = Integer.hashCode(value9);
        int value11 = (value8 + value10);
        int value12 = (value11 * 31);
        int value13 = this.l;
        int value14 = Integer.hashCode(value13);
        int value15 = (value12 + value14);
        int value16 = (value15 * 31);
        String text2 = this.m;
        if (text2 != null) {
            int value17 = text2.hashCode();
            return (value16 + value17);
        }
        return (value16 + 0);
    }

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        String text = this.e;
        H0.i$m item = this.i;
        H0.i$l item2 = this.j;
        int value = this.k;
        int value2 = this.l;
        String text2 = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PaidLicense(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(", licenseType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", licenseDuration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", licenseDevicesCount=");
        stringBuilder.append(value);
        stringBuilder.append(", licenseMaxDevicesCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", licenseKeyOwner=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
