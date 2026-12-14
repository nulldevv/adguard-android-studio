package I2;

/** AdGuardVPNIntegrationViewModel.kt */
public final class e$c$a implements I2.e$c {
    public final String a;
    public final g5.d b;

    public e$c$a(String packageName, g5.d fallback) {
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        kotlin.jvm.internal.p.g((Object) fallback, "fallback");
        this.a = packageName;
        this.b = fallback;
    }

    public final g5.d a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.e$c$a;
            if (flag) {
                I2.e$c$a item = (I2.e$c$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    g5.d item2 = this.b;
                    g5.d item3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        g5.d item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        g5.d item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RedirectToMarket(packageName=");
        stringBuilder.append(text);
        stringBuilder.append(", fallback=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
