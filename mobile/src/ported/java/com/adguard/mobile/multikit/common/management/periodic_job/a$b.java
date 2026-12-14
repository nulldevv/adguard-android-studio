package com.adguard.mobile.multikit.common.management.periodic_job;

/** JobRunResult.kt */
public final class a$b implements com.adguard.mobile.multikit.common.management.periodic_job.a {
    public static final com.adguard.mobile.multikit.common.management.periodic_job.a$b a;

    static {
        com.adguard.mobile.multikit.common.management.periodic_job.a$b item = new com.adguard.mobile.multikit.common.management.periodic_job.a$b();
        a = item;
    }

    public a$b() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.mobile.multikit.common.management.periodic_job.a$b;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x2f2c6e;
    }

    public String toString() {
        return "Interrupted";
    }
}
