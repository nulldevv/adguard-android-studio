package o2;

/** SettingConfirmationRequest.kt */
public final class w0$a extends o2.w0 {
    public final int a;

    public w0$a(int value) {
        super((kotlin.jvm.internal.h) null);
        this.a = value;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.w0$a;
            if (flag) {
                o2.w0$a item = (o2.w0$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        return Integer.hashCode(value);
    }

    public String toString() {
        int value = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnnoyanceFilterConsent(filterId=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
