package g5;

/** MarketRedirectFallback.kt */
public final class d$a implements g5.d {
    public final String a;
    public final android.view.View b;
    public final boolean c;

    public d$a(String url, android.view.View view, boolean flag) {
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.a = url;
        this.b = view;
        this.c = flag;
    }

    public d$a(String text, android.view.View view, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(text, ((value & 2) != 0 ? null : view), ((value & 4) != 0 ? false : flag));
    }

    public final boolean a() {
        return this.c;
    }

    public final android.view.View b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof g5.d$a;
            if (flag) {
                g5.d$a item = (g5.d$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    android.view.View view = this.b;
                    android.view.View view2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) view, (Object) view2);
                    if (flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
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
        android.view.View view = this.b;
        if (view != null) {
            int value3 = view.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            boolean flag = this.c;
            int value6 = Boolean.hashCode(flag);
            return (value5 + value6);
        }
        int value7 = (value2 + 0);
        int value8 = (value7 * 31);
        boolean flag2 = this.c;
        int value9 = Boolean.hashCode(flag2);
        return (value8 + value9);
    }

    public String toString() {
        String text = this.a;
        android.view.View view = this.b;
        boolean flag = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CustomTab(url=");
        stringBuilder.append(text);
        stringBuilder.append(", rootView=");
        stringBuilder.append((Object) view);
        stringBuilder.append(", noHistory=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
