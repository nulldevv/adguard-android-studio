package b2;

/** TvDialogUpdatesViewModel.kt */
public final class t$e {
    public final b2.t$a a;
    public final b2.t$c b;
    public final b2.t$d c;
    public final b2.t$b d;

    public t$e(b2.t$a item, b2.t$c item2, b2.t$d item3, b2.t$b item4) {
        this.a = item;
        this.b = item2;
        this.c = item3;
        this.d = item4;
    }

    public final b2.t$a a() {
        return this.a;
    }

    public final b2.t$b b() {
        return this.d;
    }

    public final b2.t$c c() {
        return this.b;
    }

    public final b2.t$d d() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.t$e;
            if (flag) {
                b2.t$e item = (b2.t$e) object;
                b2.t$a item2 = this.a;
                b2.t$a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    b2.t$c item4 = this.b;
                    b2.t$c item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
                    if (flag3) {
                        b2.t$d item6 = this.c;
                        b2.t$d item7 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) item6, (Object) item7);
                        if (flag4) {
                            b2.t$b item8 = this.d;
                            b2.t$b item9 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) item8, (Object) item9);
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
        return true;
    }

    public int hashCode() {
        b2.t$a item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            b2.t$c item2 = this.b;
            if (item2 != null) {
                int value3 = item2.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                b2.t$d item3 = this.c;
                if (item3 != null) {
                    int value6 = item3.hashCode();
                    int value7 = (value5 + value6);
                    int value8 = (value7 * 31);
                    b2.t$b item4 = this.d;
                    if (item4 != null) {
                        int value9 = item4.hashCode();
                        return (value8 + value9);
                    }
                    return (value8 + 0);
                }
                int value10 = (value5 + 0);
                int value11 = (value10 * 31);
                b2.t$b item5 = this.d;
                if (item5 != null) {
                    int value12 = item5.hashCode();
                    return (value11 + value12);
                }
                return (value11 + 0);
            }
            int value13 = (value2 + 0);
            int value14 = (value13 * 31);
            b2.t$d item6 = this.c;
            if (item6 != null) {
                int value15 = item6.hashCode();
                int value16 = (value14 + value15);
                int value17 = (value16 * 31);
                b2.t$b item7 = this.d;
                if (item7 != null) {
                    int value18 = item7.hashCode();
                    return (value17 + value18);
                }
                return (value17 + 0);
            }
            int value19 = (value14 + 0);
            int value20 = (value19 * 31);
            b2.t$b item8 = this.d;
            if (item8 != null) {
                int value21 = item8.hashCode();
                return (value20 + value21);
            }
            return (value20 + 0);
        }
        int value22 = (0 * 31);
        b2.t$c item9 = this.b;
        if (item9 != null) {
            int value23 = item9.hashCode();
            int value24 = (value22 + value23);
            int value25 = (value24 * 31);
            b2.t$d item10 = this.c;
            if (item10 != null) {
                int value26 = item10.hashCode();
                int value27 = (value25 + value26);
                int value28 = (value27 * 31);
                b2.t$b item11 = this.d;
                if (item11 != null) {
                    int value29 = item11.hashCode();
                    return (value28 + value29);
                }
                return (value28 + 0);
            }
            int value30 = (value25 + 0);
            int value31 = (value30 * 31);
            b2.t$b item12 = this.d;
            if (item12 != null) {
                int value32 = item12.hashCode();
                return (value31 + value32);
            }
            return (value31 + 0);
        }
        int value33 = (value22 + 0);
        int value34 = (value33 * 31);
        b2.t$d item13 = this.c;
        if (item13 != null) {
            int value35 = item13.hashCode();
            int value36 = (value34 + value35);
            int value37 = (value36 * 31);
            b2.t$b item14 = this.d;
            if (item14 != null) {
                int value38 = item14.hashCode();
                return (value37 + value38);
            }
            return (value37 + 0);
        }
        int value39 = (value34 + 0);
        int value40 = (value39 * 31);
        b2.t$b item15 = this.d;
        if (item15 != null) {
            int value41 = item15.hashCode();
            return (value40 + value41);
        }
        return (value40 + 0);
    }

    public String toString() {
        b2.t$a item = this.a;
        b2.t$c item2 = this.b;
        b2.t$d item3 = this.c;
        b2.t$b item4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpdateConfiguration(appUpdateInfo=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", filtersUpdateInfo=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(", safebrowsingUpdateInfo=");
        stringBuilder.append((Object) item3);
        stringBuilder.append(", dnsFiltersUpdateInfo=");
        stringBuilder.append((Object) item4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
