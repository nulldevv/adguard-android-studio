package e5;

/** StoryPageDescriptor.kt */
public final class b {
    public final String a;
    public final android.os.Bundle b;

    public b(String pageKey, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) pageKey, "pageKey");
        this.a = pageKey;
        this.b = bundle;
    }

    public final android.os.Bundle a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof e5.b;
            if (flag) {
                e5.b item = (e5.b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    android.os.Bundle bundle = this.b;
                    android.os.Bundle bundle2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) bundle, (Object) bundle2);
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
        android.os.Bundle bundle = this.b;
        if (bundle != null) {
            int value3 = bundle.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public String toString() {
        String text = this.a;
        android.os.Bundle bundle = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("StoryPageDescriptor(pageKey=");
        stringBuilder.append(text);
        stringBuilder.append(", arguments=");
        stringBuilder.append((Object) bundle);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
