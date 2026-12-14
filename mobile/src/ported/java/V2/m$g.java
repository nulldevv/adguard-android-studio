package V2;

/** StatisticsViewModel.kt */
public final class m$g {
    public final java.util.Collection a;
    public final java.util.Collection b;
    public final java.util.Collection c;
    public final z7.k d;

    public m$g(java.util.Collection savedDnsPoints, java.util.Collection uploadedDnsPoints, java.util.Collection downloadedDnsPoints, z7.k range) {
        kotlin.jvm.internal.p.g((Object) savedDnsPoints, "savedDnsPoints");
        kotlin.jvm.internal.p.g((Object) uploadedDnsPoints, "uploadedDnsPoints");
        kotlin.jvm.internal.p.g((Object) downloadedDnsPoints, "downloadedDnsPoints");
        kotlin.jvm.internal.p.g((Object) range, "range");
        this.a = savedDnsPoints;
        this.b = uploadedDnsPoints;
        this.c = downloadedDnsPoints;
        this.d = range;
    }

    public final java.util.Collection a() {
        return this.c;
    }

    public final z7.k b() {
        return this.d;
    }

    public final java.util.Collection c() {
        return this.a;
    }

    public final java.util.Collection d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V2.m$g;
            if (flag) {
                V2.m$g item = (V2.m$g) object;
                java.util.Collection collection = this.a;
                java.util.Collection collection2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) collection, (Object) collection2);
                if (flag2) {
                    java.util.Collection collection3 = this.b;
                    java.util.Collection collection4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) collection3, (Object) collection4);
                    if (flag3) {
                        java.util.Collection collection5 = this.c;
                        java.util.Collection collection6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) collection5, (Object) collection6);
                        if (flag4) {
                            z7.k item2 = this.d;
                            z7.k item3 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                            if (flag5) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.Collection collection = this.a;
        int value = collection.hashCode();
        int value2 = (value * 31);
        java.util.Collection collection2 = this.b;
        int value3 = collection2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.Collection collection3 = this.c;
        int value6 = collection3.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        z7.k item = this.d;
        int value9 = item.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        java.util.Collection collection = this.a;
        java.util.Collection collection2 = this.b;
        java.util.Collection collection3 = this.c;
        z7.k item = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BundleForDnsRequestsCharts(savedDnsPoints=");
        stringBuilder.append((Object) collection);
        stringBuilder.append(", uploadedDnsPoints=");
        stringBuilder.append((Object) collection2);
        stringBuilder.append(", downloadedDnsPoints=");
        stringBuilder.append((Object) collection3);
        stringBuilder.append(", range=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
