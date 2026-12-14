package i0;

/** ProtectionFunctionalityState.kt */
public final class e {
    public final boolean a;
    public final com.adguard.kit.integration.WorkState b;
    public final int c;
    public final String d;
    public final String e;

    public e(boolean flag, com.adguard.kit.integration.WorkState workState, int value, String proxyUsername, String proxyPassword) {
        kotlin.jvm.internal.p.f((Object) workState, "workState");
        kotlin.jvm.internal.p.f((Object) proxyUsername, "proxyUsername");
        kotlin.jvm.internal.p.f((Object) proxyPassword, "proxyPassword");
        this.a = flag;
        this.b = workState;
        this.c = value;
        this.d = proxyUsername;
        this.e = proxyPassword;
    }

    public final boolean a() {
        return this.a;
    }

    public final String b() {
        return this.e;
    }

    public final int c() {
        return this.c;
    }

    public final String d() {
        return this.d;
    }

    public final com.adguard.kit.integration.WorkState e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i0.e;
            if (flag) {
                i0.e item = (i0.e) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    com.adguard.kit.integration.WorkState workState = this.b;
                    com.adguard.kit.integration.WorkState workState2 = item.b;
                    if (workState == workState2) {
                        int value = this.c;
                        int value2 = item.c;
                        if (value == value2) {
                            String text = this.d;
                            String text2 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                            if (flag4) {
                                String text3 = this.e;
                                String text4 = item.e;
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
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        com.adguard.kit.integration.WorkState workState = this.b;
        int value3 = workState.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.c;
        int value7 = Integer.hashCode(value6);
        int value8 = (value5 + value7);
        int value9 = (value8 * 31);
        String text = this.d;
        int value10 = text.hashCode();
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        String text2 = this.e;
        int value13 = text2.hashCode();
        return (value12 + value13);
    }

    public String toString() {
        boolean flag = this.a;
        com.adguard.kit.integration.WorkState workState = this.b;
        int value = this.c;
        String text = this.d;
        boolean flag2 = V7.o.y((CharSequence) text);
        boolean flag3 = (flag2 ^ true);
        String text2 = this.e;
        boolean flag4 = V7.o.y((CharSequence) text2);
        boolean flag5 = (flag4 ^ true);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[integrationEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(" workState=");
        stringBuilder.append((Object) workState);
        stringBuilder.append(" proxyPort=");
        stringBuilder.append(value);
        stringBuilder.append(" proxyUsernameSet=");
        stringBuilder.append(flag3);
        stringBuilder.append(" proxyPasswordSet=");
        stringBuilder.append(flag5);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
