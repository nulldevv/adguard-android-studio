package io.sentry.protocol;

/** TransactionNameSource.java */
public enum A {
    CUSTOM,
    URL,
    ROUTE,
    VIEW,
    COMPONENT,
    TASK;

    public String apiName() {
        String text = this.name();
        java.util.Locale locale = java.util.Locale.ROOT;
        return text.toLowerCase(locale);
    }
}
