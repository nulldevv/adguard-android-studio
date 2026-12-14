package i5;

/** MonitoringKeysetInfo.java */
public final class c$c {
    public final X4.k a;
    public final int b;
    public final String c;
    public final String d;

    public c$c(X4.k item, int value, String text, String text2) {
        this.a = item;
        this.b = value;
        this.c = text;
        this.d = text2;
    }

    public c$c(X4.k item, int value, String text, String text2, i5.c$a item2) {
        this(item, value, text, text2);
    }

    public int a() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof i5.c$c;
        if (flag) {
            i5.c$c item = (i5.c$c) object;
            X4.k item2 = this.a;
            X4.k item3 = item.a;
            if (item2 != item3) {
                return false;
            }
            int value = this.b;
            int value2 = item.b;
            if (value != value2) {
                return false;
            }
            String text = this.c;
            String text2 = item.c;
            boolean flag2 = text.equals((Object) text2);
            if (!flag2) {
                return false;
            }
            String text3 = this.d;
            String text4 = item.d;
            boolean flag3 = text3.equals((Object) text4);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        X4.k item = this.a;
        int value = this.b;
        Integer integer = Integer.valueOf(value);
        String text = this.c;
        String text2 = this.d;
        Object[] array = new Object[] {item, integer, text, text2};
        return java.util.Objects.hash(array);
    }

    public String toString() {
        X4.k item = this.a;
        int value = this.b;
        Integer integer = Integer.valueOf(value);
        String text = this.c;
        String text2 = this.d;
        Object[] array = new Object[] {item, integer, text, text2};
        return String.format("(status=%s, keyId=%s, keyType=\'%s\', keyPrefix=\'%s\')", array);
    }
}
