package com.adguard.android.management.filtering;

/** FilteringManager.kt */
public final class a$f$a implements M3.d$a, com.adguard.android.management.filtering.a$f {
    public final com.adguard.android.management.filtering.a$e a;

    public a$f$a(com.adguard.android.management.filtering.a$e safebrowsingDBUpdate) {
        kotlin.jvm.internal.p.g((Object) safebrowsingDBUpdate, "safebrowsingDBUpdate");
        this.a = safebrowsingDBUpdate;
    }

    public final com.adguard.android.management.filtering.a$e a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof com.adguard.android.management.filtering.a$f$a;
            if (flag) {
                com.adguard.android.management.filtering.a$f$a item = (com.adguard.android.management.filtering.a$f$a) object;
                com.adguard.android.management.filtering.a$e item2 = this.a;
                com.adguard.android.management.filtering.a$e item3 = item.a;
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
        com.adguard.android.management.filtering.a$e item = this.a;
        return item.hashCode();
    }

    public String toString() {
        com.adguard.android.management.filtering.a$e item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Finished(safebrowsingDBUpdate=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
