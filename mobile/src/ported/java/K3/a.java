package K3;

/** ExperimentAssignment.kt */
public final class a {
    public final String a;
    public final String b;
    public final int c;

    public a(String experimentName, String versionName, int value) {
        kotlin.jvm.internal.p.g((Object) experimentName, "experimentName");
        kotlin.jvm.internal.p.g((Object) versionName, "versionName");
        this.a = experimentName;
        this.b = versionName;
        this.c = value;
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K3.a;
            if (flag) {
                K3.a item = (K3.a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        int value = this.c;
                        int value2 = item.c;
                        if (value == value2) {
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        int value6 = this.c;
        int value7 = Integer.hashCode(value6);
        return (value5 + value7);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        int value = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExperimentAssignment(experimentName=");
        stringBuilder.append(text);
        stringBuilder.append(", versionName=");
        stringBuilder.append(text2);
        stringBuilder.append(", slot=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
