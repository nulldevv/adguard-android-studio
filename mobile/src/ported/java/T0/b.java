package T0;

/** NetworkRule.kt */
public final class b {
    public final T0.b$a a;
    public final com.adguard.corelibs.network.Protocol b;
    public final String c;
    public final z1.o d;
    public java.net.InetSocketAddress e;

    public b(T0.b$a action, com.adguard.corelibs.network.Protocol protocol, String text, z1.o destinationPortRange, String text2, int value) {
        kotlin.jvm.internal.p.g((Object) action, "action");
        kotlin.jvm.internal.p.g((Object) protocol, "protocol");
        kotlin.jvm.internal.p.g((Object) destinationPortRange, "destinationPortRange");
        this.a = action;
        this.b = protocol;
        this.c = text;
        this.d = destinationPortRange;
        if (text2 == null) {
            this.e = null;
            return;
        }
        if (value <= 0) {
            this.e = null;
            return;
        }
        java.net.InetSocketAddress inetSocketAddress = new java.net.InetSocketAddress(text2, value);
        this.e = inetSocketAddress;
    }

    public final boolean a(String remoteHost, int value, com.adguard.corelibs.network.Protocol protocol) {
        kotlin.jvm.internal.p.g((Object) remoteHost, "remoteHost");
        kotlin.jvm.internal.p.g((Object) protocol, "protocol");
        String text = this.c;
        if (text == null) {
            z1.o item = this.d;
            boolean flag = item.a(value);
            if (!flag) {
                return false;
            }
            com.adguard.corelibs.network.Protocol protocol2 = this.b;
            if (protocol2 != protocol) {
                return false;
            }
            return true;
        }
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) remoteHost);
        if (!flag2) {
            return false;
        }
        z1.o item2 = this.d;
        boolean flag3 = item2.a(value);
        if (!flag3) {
            return false;
        }
        com.adguard.corelibs.network.Protocol protocol3 = this.b;
        if (protocol3 != protocol) {
            return false;
        }
        return true;
    }

    public final T0.b$a b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public final z1.o d() {
        return this.d;
    }

    public final com.adguard.corelibs.network.Protocol e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof T0.b;
            if (flag) {
                T0.b$a item = this.a;
                T0.b item2 = (T0.b) object;
                T0.b$a item3 = item2.a;
                if (item == item3) {
                    com.adguard.corelibs.network.Protocol protocol = this.b;
                    com.adguard.corelibs.network.Protocol protocol2 = item2.b;
                    if (protocol == protocol2) {
                        String text = this.c;
                        String text2 = item2.c;
                        boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag2) {
                            z1.o item4 = this.d;
                            z1.o item5 = item2.d;
                            boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                            if (flag3) {
                                java.net.InetSocketAddress inetSocketAddress = this.e;
                                java.net.InetSocketAddress inetSocketAddress2 = item2.e;
                                boolean flag4 = kotlin.jvm.internal.p.b((Object) inetSocketAddress, (Object) inetSocketAddress2);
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
        return true;
    }

    public final java.net.InetSocketAddress f() {
        return this.e;
    }

    public int hashCode() {
        T0.b$a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        com.adguard.corelibs.network.Protocol protocol = this.b;
        int value3 = protocol.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text = this.c;
        if (text == null) {
            int value6 = (value5 + 0);
            int value7 = (value6 * 31);
            z1.o item2 = this.d;
            int value8 = item2.hashCode();
            int value9 = (value7 + value8);
            int value10 = (value9 * 31);
            java.net.InetSocketAddress inetSocketAddress = this.e;
            if (inetSocketAddress == null) {
                return (value10 + 0);
            }
            int value11 = inetSocketAddress.hashCode();
            return (value10 + value11);
        }
        int value12 = text.hashCode();
        int value13 = (value5 + value12);
        int value14 = (value13 * 31);
        z1.o item3 = this.d;
        int value15 = item3.hashCode();
        int value16 = (value14 + value15);
        int value17 = (value16 * 31);
        java.net.InetSocketAddress inetSocketAddress2 = this.e;
        if (inetSocketAddress2 == null) {
            return (value17 + 0);
        }
        int value18 = inetSocketAddress2.hashCode();
        return (value17 + value18);
    }
}
