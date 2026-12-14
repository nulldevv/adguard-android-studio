package e5;

/** StoryViewerContent.kt */
public final class e {
    public final java.util.List a;
    public final int b;

    public e(java.util.List groups, int value) {
        kotlin.jvm.internal.p.g((Object) groups, "groups");
        this.a = groups;
        this.b = value;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof e5.e;
            if (flag) {
                e5.e item = (e5.e) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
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
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        java.util.List list = this.a;
        int value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StoryViewerContent(groups=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", initialGroupIndex=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
