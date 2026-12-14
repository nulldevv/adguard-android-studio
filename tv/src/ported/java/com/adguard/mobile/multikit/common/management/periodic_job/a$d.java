package com.adguard.mobile.multikit.common.management.periodic_job;

/** JobRunResult.kt */
public final class a$d implements com.adguard.mobile.multikit.common.management.periodic_job.a {
    public static final com.adguard.mobile.multikit.common.management.periodic_job.a$d a;

    static {
        com.adguard.mobile.multikit.common.management.periodic_job.a$d item = new com.adguard.mobile.multikit.common.management.periodic_job.a$d();
        a = item;
    }

    public a$d() {}

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.mobile.multikit.common.management.periodic_job.a$d;
            if (flag) {
                return true;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 0x66a3418d;
    }

    public String toString() {
        return "Timeout";
    }
}
