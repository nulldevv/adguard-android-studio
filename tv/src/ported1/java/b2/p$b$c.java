package b2;

/** TvDialogPurchaseViewModel.kt */
public final class p$b$c implements b2.p$b {
    public final String a;

    public p$b$c(String purchaseUrl) {
        kotlin.jvm.internal.p.f((Object) purchaseUrl, "purchaseUrl");
        this.a = purchaseUrl;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.p$b$c;
            if (flag) {
                b2.p$b$c item = (b2.p$b$c) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PurchaseAllowed(purchaseUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
