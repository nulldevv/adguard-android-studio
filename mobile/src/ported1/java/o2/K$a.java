package o2;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$a implements o2.n0 {
    public final boolean a;

    public K$a(boolean flag) {
        this.a = flag;
    }

    public void a(android.view.ViewGroup container, o2.z0 host, android.view.View rowView) {
        kotlin.jvm.internal.p.g((Object) container, "container");
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) rowView, "rowView");
        boolean flag = this.a;
        boolean flag2 = (flag ^ true);
        rowView.setEnabled(flag2);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.K$a;
            if (flag) {
                o2.K$a item = (o2.K$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DisabledRowContent(disabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
