package Q0;

/** ProxyServerEventsListener.kt */
public final class a$k extends kotlin.jvm.internal.r implements B6.a {
    public final com.adguard.corelibs.proxy.DnsMessageEvent e;

    public a$k(com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent) {
        super(0);
        this.e = dnsMessageEvent;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent = this.e;
        if (dnsMessageEvent == null) {
            com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent2 = this.e;
            if (dnsMessageEvent2 == null) {
                com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent3 = this.e;
                if (dnsMessageEvent3 == null) {
                    String text = java.util.Arrays.toString((byte[]) null);
                    kotlin.jvm.internal.p.e((Object) text, "toString(...)");
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("\'DnsMessage\': sessionId=");
                    stringBuilder.append((Object) null);
                    stringBuilder.append(" requestId=");
                    stringBuilder.append((Object) null);
                    stringBuilder.append(" message=");
                    stringBuilder.append(text);
                    stringBuilder.append(", the session not found, do nothing");
                    return stringBuilder.toString();
                }
                byte[] array = dnsMessageEvent3.message;
                String text2 = java.util.Arrays.toString(array);
                kotlin.jvm.internal.p.e((Object) text2, "toString(...)");
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("\'DnsMessage\': sessionId=");
                stringBuilder2.append((Object) null);
                stringBuilder2.append(" requestId=");
                stringBuilder2.append((Object) null);
                stringBuilder2.append(" message=");
                stringBuilder2.append(text2);
                stringBuilder2.append(", the session not found, do nothing");
                return stringBuilder2.toString();
            }
            short value = dnsMessageEvent2.requestId;
            Short item = Short.valueOf(value);
            com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent4 = this.e;
            if (dnsMessageEvent4 == null) {
                String text3 = java.util.Arrays.toString((byte[]) null);
                kotlin.jvm.internal.p.e((Object) text3, "toString(...)");
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("\'DnsMessage\': sessionId=");
                stringBuilder3.append((Object) null);
                stringBuilder3.append(" requestId=");
                stringBuilder3.append((Object) item);
                stringBuilder3.append(" message=");
                stringBuilder3.append(text3);
                stringBuilder3.append(", the session not found, do nothing");
                return stringBuilder3.toString();
            }
            byte[] array2 = dnsMessageEvent4.message;
            String text4 = java.util.Arrays.toString(array2);
            kotlin.jvm.internal.p.e((Object) text4, "toString(...)");
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("\'DnsMessage\': sessionId=");
            stringBuilder4.append((Object) null);
            stringBuilder4.append(" requestId=");
            stringBuilder4.append((Object) item);
            stringBuilder4.append(" message=");
            stringBuilder4.append(text4);
            stringBuilder4.append(", the session not found, do nothing");
            return stringBuilder4.toString();
        }
        long value2 = dnsMessageEvent.sessionId;
        Long item2 = Long.valueOf(value2);
        com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent5 = this.e;
        if (dnsMessageEvent5 == null) {
            com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent6 = this.e;
            if (dnsMessageEvent6 == null) {
                String text5 = java.util.Arrays.toString((byte[]) null);
                kotlin.jvm.internal.p.e((Object) text5, "toString(...)");
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("\'DnsMessage\': sessionId=");
                stringBuilder5.append((Object) item2);
                stringBuilder5.append(" requestId=");
                stringBuilder5.append((Object) null);
                stringBuilder5.append(" message=");
                stringBuilder5.append(text5);
                stringBuilder5.append(", the session not found, do nothing");
                return stringBuilder5.toString();
            }
            byte[] array3 = dnsMessageEvent6.message;
            String text6 = java.util.Arrays.toString(array3);
            kotlin.jvm.internal.p.e((Object) text6, "toString(...)");
            StringBuilder stringBuilder6 = new StringBuilder();
            stringBuilder6.append("\'DnsMessage\': sessionId=");
            stringBuilder6.append((Object) item2);
            stringBuilder6.append(" requestId=");
            stringBuilder6.append((Object) null);
            stringBuilder6.append(" message=");
            stringBuilder6.append(text6);
            stringBuilder6.append(", the session not found, do nothing");
            return stringBuilder6.toString();
        }
        short value3 = dnsMessageEvent5.requestId;
        Short item3 = Short.valueOf(value3);
        com.adguard.corelibs.proxy.DnsMessageEvent dnsMessageEvent7 = this.e;
        if (dnsMessageEvent7 == null) {
            String text7 = java.util.Arrays.toString((byte[]) null);
            kotlin.jvm.internal.p.e((Object) text7, "toString(...)");
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("\'DnsMessage\': sessionId=");
            stringBuilder7.append((Object) item2);
            stringBuilder7.append(" requestId=");
            stringBuilder7.append((Object) item3);
            stringBuilder7.append(" message=");
            stringBuilder7.append(text7);
            stringBuilder7.append(", the session not found, do nothing");
            return stringBuilder7.toString();
        }
        byte[] array4 = dnsMessageEvent7.message;
        String text8 = java.util.Arrays.toString(array4);
        kotlin.jvm.internal.p.e((Object) text8, "toString(...)");
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append("\'DnsMessage\': sessionId=");
        stringBuilder8.append((Object) item2);
        stringBuilder8.append(" requestId=");
        stringBuilder8.append((Object) item3);
        stringBuilder8.append(" message=");
        stringBuilder8.append(text8);
        stringBuilder8.append(", the session not found, do nothing");
        return stringBuilder8.toString();
    }
}
