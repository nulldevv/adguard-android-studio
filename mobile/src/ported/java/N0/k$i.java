package N0;

/** PlusState.kt */
public final class k$i implements N0.k {
    public final String e;
    public final N0.k$m i;
    public final int j;
    public final int k;
    public final N0.k$l l;
    public final String m;

    public k$i(String licenseKey, N0.k$m licenseType, int value, int value2, N0.k$l licenseDuration, String text) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.g((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.g((Object) licenseDuration, "licenseDuration");
        this.e = licenseKey;
        this.i = licenseType;
        this.j = value;
        this.k = value2;
        this.l = licenseDuration;
        this.m = text;
    }

    public final int a() {
        return this.j;
    }

    public final N0.k$l b() {
        return this.l;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.m;
    }

    public final int e() {
        return this.k;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$i;
            if (flag) {
                N0.k$i item = (N0.k$i) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    N0.k$m item2 = this.i;
                    N0.k$m item3 = item.i;
                    if (item2 == item3) {
                        int value = this.j;
                        int value2 = item.j;
                        if (value == value2) {
                            int value3 = this.k;
                            int value4 = item.k;
                            if (value3 == value4) {
                                N0.k$l item4 = this.l;
                                N0.k$l item5 = item.l;
                                boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                                if (flag3) {
                                    String text3 = this.m;
                                    String text4 = item.m;
                                    boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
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

    public final N0.k$m f() {
        return this.i;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        N0.k$m item = this.i;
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
        N0.k$l item2 = this.l;
        int value14 = item2.hashCode();
        int value15 = (value13 + value14);
        int value16 = (value15 * 31);
        String text2 = this.m;
        if (text2 != null) {
            int value17 = text2.hashCode();
            return (value16 + value17);
        }
        return (value16 + 0);
    }

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
    }

    public String toString() {
        String text = this.e;
        N0.k$m item = this.i;
        int value = this.j;
        int value2 = this.k;
        N0.k$l item2 = this.l;
        String text2 = this.m;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExpiredLicense(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(", licenseType=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", licenseDevicesCount=");
        stringBuilder.append(value);
        stringBuilder.append(", licenseMaxDevicesCount=");
        stringBuilder.append(value2);
        stringBuilder.append(", licenseDuration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", licenseKeyOwner=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
