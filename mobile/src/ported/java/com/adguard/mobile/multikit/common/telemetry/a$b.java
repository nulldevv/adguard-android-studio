package com.adguard.mobile.multikit.common.telemetry;

/** TelemetryAssistant.kt */
public final class a$b {
    public final J3.k a;

    public a$b(J3.k refPage) {
        kotlin.jvm.internal.p.g((Object) refPage, "refPage");
        this.a = refPage;
    }

    public final J3.k a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.mobile.multikit.common.telemetry.a$b;
            if (flag) {
                com.adguard.mobile.multikit.common.telemetry.a$b item = (com.adguard.mobile.multikit.common.telemetry.a$b) object;
                J3.k item2 = this.a;
                J3.k item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        J3.k item = this.a;
        return item.hashCode();
    }

    public String toString() {
        J3.k item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TelemetryTrackingPage(refPage=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
