package io.sentry.android.core;

/** AndroidTransportGate.java */
public final class E implements io.sentry.transport.r {
    public final io.sentry.q2 a;

    public E(io.sentry.q2 item) {
        this.a = item;
    }

    public boolean a() {
        io.sentry.q2 item = this.a;
        io.sentry.L item2 = item.getConnectionStatusProvider();
        io.sentry.L$a item3 = item2.b();
        return this.b(item3);
    }

    public boolean b(io.sentry.L$a item) {
        int[] array = io.sentry.android.core.E$a.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return true;
        }
        if (value2 == 2) {
            return true;
        }
        if (value2 == 3) {
            return true;
        }
        return false;
    }
}
