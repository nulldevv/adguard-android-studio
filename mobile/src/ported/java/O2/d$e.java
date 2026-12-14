package O2;

/** ExportUiState.kt */
public final class d$e implements O2.d {
    public final L.a a;
    public final boolean b;

    public d$e(L.a category, boolean flag) {
        kotlin.jvm.internal.p.g((Object) category, "category");
        this.a = category;
        this.b = flag;
    }

    public final L.a a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.d$e;
            if (flag) {
                O2.d$e item = (O2.d$e) object;
                L.a item2 = this.a;
                L.a item3 = item.a;
                if (item2 == item3) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
                        return true;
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
        L.a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        L.a item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ToggleCategory(category=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", checked=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
