package F0;

/** SubscriptionStatusResponse.kt */
public final class g implements a3.b {
    public static final F0.g$a k;
    public final F0.g$c e;
    public final java.util.Date i;
    public final F0.g$b j;

    static {
        F0.g$a item = new F0.g$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public g(F0.g$c item, java.util.Date date, F0.g$b item2) {
        this.e = item;
        this.i = date;
        this.j = item2;
    }

    public final F0.g$b a() {
        return this.j;
    }

    public final java.util.Date b() {
        return this.i;
    }

    public final F0.g$c c() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F0.g;
            if (flag) {
                F0.g item = (F0.g) object;
                F0.g$c item2 = this.e;
                F0.g$c item3 = item.e;
                if (item2 == item3) {
                    java.util.Date date = this.i;
                    java.util.Date date2 = item.i;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) date, (Object) date2);
                    if (flag2) {
                        F0.g$b item4 = this.j;
                        F0.g$b item5 = item.j;
                        if (item4 == item5) {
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
        return true;
    }

    public int hashCode() {
        F0.g$c item = this.e;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            java.util.Date date = this.i;
            if (date != null) {
                int value3 = date.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                F0.g$b item2 = this.j;
                if (item2 != null) {
                    int value6 = item2.hashCode();
                    return (value5 + value6);
                }
                return (value5 + 0);
            }
            int value7 = (value2 + 0);
            int value8 = (value7 * 31);
            F0.g$b item3 = this.j;
            if (item3 != null) {
                int value9 = item3.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (0 * 31);
        java.util.Date date2 = this.i;
        if (date2 != null) {
            int value11 = date2.hashCode();
            int value12 = (value10 + value11);
            int value13 = (value12 * 31);
            F0.g$b item4 = this.j;
            if (item4 != null) {
                int value14 = item4.hashCode();
                return (value13 + value14);
            }
            return (value13 + 0);
        }
        int value15 = (value10 + 0);
        int value16 = (value15 * 31);
        F0.g$b item5 = this.j;
        if (item5 != null) {
            int value17 = item5.hashCode();
            return (value16 + value17);
        }
        return (value16 + 0);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        F0.g$c item = this.e;
        if (item == null) {
            view.b("status", (String) null);
            java.util.Date date = this.i;
            if (date == null) {
                view.c("next_bill_time_millis", (Long) null);
                F0.g$b item2 = this.j;
                if (item2 == null) {
                    view.b("duration", (String) null);
                    return;
                }
                String text = item2.getWire();
                view.b("duration", text);
                return;
            }
            long value = date.getTime();
            Long item3 = Long.valueOf(value);
            view.c("next_bill_time_millis", item3);
            F0.g$b item4 = this.j;
            if (item4 == null) {
                view.b("duration", (String) null);
                return;
            }
            String text2 = item4.getWire();
            view.b("duration", text2);
            return;
        }
        String text3 = item.getWire();
        view.b("status", text3);
        java.util.Date date2 = this.i;
        if (date2 == null) {
            view.c("next_bill_time_millis", (Long) null);
            F0.g$b item5 = this.j;
            if (item5 == null) {
                view.b("duration", (String) null);
                return;
            }
            String text4 = item5.getWire();
            view.b("duration", text4);
            return;
        }
        long value2 = date2.getTime();
        Long item6 = Long.valueOf(value2);
        view.c("next_bill_time_millis", item6);
        F0.g$b item7 = this.j;
        if (item7 == null) {
            view.b("duration", (String) null);
            return;
        }
        String text5 = item7.getWire();
        view.b("duration", text5);
    }

    public String toString() {
        F0.g$c item = this.e;
        java.util.Date date = this.i;
        F0.g$b item2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SubscriptionStatusResponse(status=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", nextBillDate=");
        stringBuilder.append((Object) date);
        stringBuilder.append(", duration=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
