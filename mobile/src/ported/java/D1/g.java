package D1;

/** FilteringExclusion.kt */
public final class g implements X3.b {
    public static final D1.g$a k;
    public final String e;
    public final String i;
    public final String j;

    static {
        D1.g$a item = new D1.g$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public g(String packageName, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        this.e = packageName;
        this.i = text;
        this.j = text2;
    }

    public final String a() {
        return this.e;
    }

    public final String b() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof D1.g;
            if (flag) {
                D1.g item = (D1.g) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.i;
                    String text4 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.j;
                        String text6 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                        if (flag4) {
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
        return true;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.i;
        if (text2 != null) {
            int value3 = text2.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            String text3 = this.j;
            if (text3 != null) {
                int value6 = text3.hashCode();
                return (value5 + value6);
            }
            return (value5 + 0);
        }
        int value7 = (value2 + 0);
        int value8 = (value7 * 31);
        String text4 = this.j;
        if (text4 != null) {
            int value9 = text4.hashCode();
            return (value8 + value9);
        }
        return (value8 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("package_name", text);
        String text2 = this.i;
        view.e("public_issue_url", text2);
        String text3 = this.j;
        view.e("private_issue_id", text3);
    }

    public String toString() {
        String text = this.e;
        String text2 = this.i;
        String text3 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilteringExclusion(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", publicIssueUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(", privateIssueId=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
