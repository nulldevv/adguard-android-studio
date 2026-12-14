package A;

/** SessionStartResponseDto.kt */
public final class j {
    public final String a;
    public final String b;

    public j(String experimentName, String versionName) {
        kotlin.jvm.internal.p.g((Object) experimentName, "experimentName");
        kotlin.jvm.internal.p.g((Object) versionName, "versionName");
        this.a = experimentName;
        this.b = versionName;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof A.j;
            if (flag) {
                A.j item = (A.j) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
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
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VersionInfoDto(experimentName=");
        stringBuilder.append(text);
        stringBuilder.append(", versionName=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
