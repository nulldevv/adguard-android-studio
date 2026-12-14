package io.sentry.protocol;

/** SentryId.java */
public final class r implements io.sentry.r0 {
    public static final io.sentry.protocol.r i;
    public final java.util.UUID e;

    static {
        java.util.UUID uUID = new java.util.UUID(0L, 0L);
        io.sentry.protocol.r item = new io.sentry.protocol.r(uUID);
        i = item;
    }

    public r() {
        this((java.util.UUID) null);
    }

    public r(String text) {
        String text2 = io.sentry.util.v.f(text);
        java.util.UUID uUID = this.a(text2);
        this.e = uUID;
    }

    public r(java.util.UUID uUID) {
        if (uUID != null) {
            this.e = uUID;
            return;
        }
        java.util.UUID uUID2 = java.util.UUID.randomUUID();
        this.e = uUID2;
    }

    public final java.util.UUID a(String text) {
        int value = text.length();
        if (value != 32) {
            int value2 = text.length();
            if (value2 != 36) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ");
                stringBuilder.append(text);
                String text2 = stringBuilder.toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                throw illegalArgumentException;
            }
            return java.util.UUID.fromString(text);
        }
        StringBuilder stringBuilder2 = new StringBuilder(text);
        StringBuilder stringBuilder3 = stringBuilder2.insert(8, "-");
        StringBuilder stringBuilder4 = stringBuilder3.insert(13, "-");
        StringBuilder stringBuilder5 = stringBuilder4.insert(18, "-");
        StringBuilder stringBuilder6 = stringBuilder5.insert(23, "-");
        String text3 = stringBuilder6.toString();
        int value3 = text3.length();
        if (value3 != 36) {
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: ");
            stringBuilder7.append(text3);
            String text4 = stringBuilder7.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        return java.util.UUID.fromString(text3);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = io.sentry.protocol.r.class;
            if (type2 == type) {
                io.sentry.protocol.r item = (io.sentry.protocol.r) object;
                java.util.UUID uUID = this.e;
                java.util.UUID uUID2 = item.e;
                int value = uUID.compareTo(uUID2);
                if (value != 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.UUID uUID = this.e;
        return uUID.hashCode();
    }

    public void serialize(io.sentry.N0 item, io.sentry.ILogger iLogger) {
        String text = this.toString();
        item.c(text);
    }

    public String toString() {
        java.util.UUID uUID = this.e;
        String text = uUID.toString();
        String text2 = io.sentry.util.v.f(text);
        return text2.replace((CharSequence) "-", (CharSequence) "");
    }
}
