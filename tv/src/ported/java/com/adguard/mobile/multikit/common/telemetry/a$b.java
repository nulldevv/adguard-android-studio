package com.adguard.mobile.multikit.common.telemetry;

/** TelemetryAssistant.kt */
public final class a$b {
    public final M2.j a;

    public a$b(M2.j refPage) {
        kotlin.jvm.internal.p.f((Object) refPage, "refPage");
        this.a = refPage;
    }

    public final M2.j a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.mobile.multikit.common.telemetry.a$b;
            if (flag) {
                com.adguard.mobile.multikit.common.telemetry.a$b item = (com.adguard.mobile.multikit.common.telemetry.a$b) object;
                M2.j item2 = this.a;
                M2.j item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
        M2.j item = this.a;
        return item.hashCode();
    }

    public String toString() {
        M2.j item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TelemetryTrackingPage(refPage=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
