package com.adguard.android.management;

/** SupportManager.kt */
public enum SupportManager$FeedbackType implements x5.e {
    BugReport(0, "BUG_REPORT"),
    FeatureRequest(1, "FEATURE_REQUEST");

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final com.adguard.android.management.SupportManager$FeedbackType$Companion Companion = new com.adguard.android.management.SupportManager$FeedbackType$Companion(null);
    private final int code;
    private final String type;

    SupportManager$FeedbackType(int code, String type) {
        this.code = code;
        this.type = type;
    }

    public static m7.a getEntries() {
        return com.adguard.android.management.SupportManager$FeedbackType.$ENTRIES;
    }

    public int getCode() {
        return this.code;
    }

    public final String getType() {
        return this.type;
    }
}
