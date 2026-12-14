package com.adguard.android.storage;

/** PromoNotification.kt */
public enum PromoNotification implements t4.e {
    FirstDay(1),
    SecondDay(2),
    FifthDay(5),
    EighthDay(8),
    TenthDay(10);

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final com.adguard.android.storage.PromoNotification$Companion Companion = new com.adguard.android.storage.PromoNotification$Companion(null);
    private final int code;

    PromoNotification(int code) {
        this.code = code;
    }

    public static u6.a getEntries() {
        return com.adguard.android.storage.PromoNotification.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }

    public final int getDaysAfterInstallation() {
        return this.getCode();
    }
}
