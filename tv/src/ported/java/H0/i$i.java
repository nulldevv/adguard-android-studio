package H0;

/** PlusState.kt */
public final class i$i implements H0.i {
    public final String e;
    public final H0.i$m i;
    public final int j;
    public final int k;
    public final H0.i$l l;
    public final String m;

    public i$i(String licenseKey, H0.i$m licenseType, int value, int value2, H0.i$l licenseDuration, String text) {
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        kotlin.jvm.internal.p.f((Object) licenseType, "licenseType");
        kotlin.jvm.internal.p.f((Object) licenseDuration, "licenseDuration");
        this.e = licenseKey;
        this.i = licenseType;
        this.j = value;
        this.k = value2;
        this.l = licenseDuration;
        this.m = text;
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$i;
            if (flag) {
                H0.i$i item = (H0.i$i) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    H0.i$m item2 = this.i;
                    H0.i$m item3 = item.i;
                    if (item2 == item3) {
                        int value = this.j;
                        int value2 = item.j;
                        if (value == value2) {
                            int value3 = this.k;
                            int value4 = item.k;
                            if (value3 == value4) {
                                H0.i$l item4 = this.l;
                                H0.i$l item5 = item.l;
                                boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                                if (flag3) {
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

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        H0.i$m item = this.i;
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
        H0.i$l item2 = this.l;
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

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        String text = this.e;
        H0.i$m item = this.i;
        int value = this.j;
        int value2 = this.k;
        H0.i$l item2 = this.l;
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
