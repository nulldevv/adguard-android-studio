package io.sentry;

/** Baggage.java */
public final class d$a {
    public static final java.util.List a;

    static {
        String[] array = new String[] {"sentry-trace_id", "sentry-public_key", "sentry-release", "sentry-user_id", "sentry-environment", "sentry-user_segment", "sentry-transaction", "sentry-sample_rate", "sentry-sampled", "sentry-replay_id"};
        java.util.List list = java.util.Arrays.asList((Object[]) array);
        a = list;
    }

    public d$a() {}
}
