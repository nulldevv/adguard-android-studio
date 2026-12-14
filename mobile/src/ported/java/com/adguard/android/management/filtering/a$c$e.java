package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$c$e {
    public final boolean a;
    public final int b;
    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy c;
    public final int d;
    public final boolean e;
    public final boolean f;

    public a$c$e(boolean flag, int value, com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy, int value2, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.g((Object) clientHelloSplitStrategy, "clientHelloSplitStrategy");
        this.a = flag;
        this.b = value;
        this.c = clientHelloSplitStrategy;
        this.d = value2;
        this.e = flag2;
        this.f = flag3;
    }

    public final int a() {
        return this.b;
    }

    public final com.adguard.android.management.filtering.ClientHelloSplitStrategy b() {
        return this.c;
    }

    public final boolean c() {
        return this.e;
    }

    public final int d() {
        return this.d;
    }

    public final boolean e() {
        return this.f;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$c$e;
            if (flag) {
                com.adguard.android.management.filtering.a$c$e item = (com.adguard.android.management.filtering.a$c$e) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
                        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = this.c;
                        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy2 = item.c;
                        if (clientHelloSplitStrategy == clientHelloSplitStrategy2) {
                            int value3 = this.d;
                            int value4 = item.d;
                            if (value3 == value4) {
                                boolean flag4 = this.e;
                                boolean flag5 = item.e;
                                if (flag4 == flag5) {
                                    boolean flag6 = this.f;
                                    boolean flag7 = item.f;
                                    if (flag6 == flag7) {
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

    public final boolean f() {
        return this.a;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = this.c;
        int value7 = clientHelloSplitStrategy.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        int value10 = this.d;
        int value11 = Integer.hashCode(value10);
        int value12 = (value9 + value11);
        int value13 = (value12 * 31);
        boolean flag2 = this.e;
        int value14 = Boolean.hashCode(flag2);
        int value15 = (value13 + value14);
        int value16 = (value15 * 31);
        boolean flag3 = this.f;
        int value17 = Boolean.hashCode(flag3);
        return (value16 + value17);
    }

    public String toString() {
        boolean flag = this.a;
        int value = this.b;
        com.adguard.android.management.filtering.ClientHelloSplitStrategy clientHelloSplitStrategy = this.c;
        int value2 = this.d;
        boolean flag2 = this.e;
        boolean flag3 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProtectAgainstDPIParams(protectFromDpi=");
        stringBuilder.append(flag);
        stringBuilder.append(", clientHelloSplitFragmentSize=");
        stringBuilder.append(value);
        stringBuilder.append(", clientHelloSplitStrategy=");
        stringBuilder.append((Object) clientHelloSplitStrategy);
        stringBuilder.append(", httpSplitFragmentSize=");
        stringBuilder.append(value2);
        stringBuilder.append(", httpSpaceJuggling=");
        stringBuilder.append(flag2);
        stringBuilder.append(", increaseFirstPacketSize=");
        stringBuilder.append(flag3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
