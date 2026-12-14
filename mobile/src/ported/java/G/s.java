package G;

/** TlsInfo.kt */
public final class s implements X3.b {
    public static final G.s$a m;
    public static final byte[] n;
    public final byte[] e;
    public final int i;
    public final String j;
    public final boolean k;
    public final boolean l;

    static {
        G.s$a item = new G.s$a((kotlin.jvm.internal.h) null);
        m = item;
        byte[] array = new byte[0];
        n = array;
    }

    public s(byte[] cert, int value, String cipher, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) cert, "cert");
        kotlin.jvm.internal.p.g((Object) cipher, "cipher");
        this.e = cert;
        this.i = value;
        this.j = cipher;
        this.k = flag;
        this.l = flag2;
    }

    public static final byte[] a() {
        return G.s.n;
    }

    public final byte[] b() {
        return this.e;
    }

    public final String c() {
        return this.j;
    }

    public final boolean d() {
        return this.k;
    }

    public final boolean e() {
        return this.l;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G.s;
            if (flag) {
                G.s item = (G.s) object;
                byte[] array = this.e;
                byte[] array2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) array, (Object) array2);
                if (flag2) {
                    int value = this.i;
                    int value2 = item.i;
                    if (value == value2) {
                        String text = this.j;
                        String text2 = item.j;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                        if (flag3) {
                            boolean flag4 = this.k;
                            boolean flag5 = item.k;
                            if (flag4 == flag5) {
                                boolean flag6 = this.l;
                                boolean flag7 = item.l;
                                if (flag6 == flag7) {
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
                return false;
            }
            return false;
        }
        return true;
    }

    public final int f() {
        return this.i;
    }

    public int hashCode() {
        byte[] array = this.e;
        int value = java.util.Arrays.hashCode(array);
        int value2 = (value * 31);
        int value3 = this.i;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        String text = this.j;
        int value7 = text.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        boolean flag = this.k;
        int value10 = Boolean.hashCode(flag);
        int value11 = (value9 + value10);
        int value12 = (value11 * 31);
        boolean flag2 = this.l;
        int value13 = Boolean.hashCode(flag2);
        return (value12 + value13);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        byte[] array = this.e;
        int length = array.length;
        if (length != 0) {
            int value = (0 ^ 1);
            if (value == 0) {
                view.e("cert", "");
                int value2 = this.i;
                Integer integer = Integer.valueOf(value2);
                view.j("tlsVersion", integer);
                String text = this.j;
                view.e("cipher", text);
                boolean flag = this.k;
                Boolean item = Boolean.valueOf(flag);
                view.o("ech", item);
                boolean flag2 = this.l;
                Boolean item2 = Boolean.valueOf(flag2);
                view.o("quic", item2);
                return;
            }
            String text2 = android.util.Base64.encodeToString(array, 2);
            view.e("cert", text2);
            int value3 = this.i;
            Integer integer2 = Integer.valueOf(value3);
            view.j("tlsVersion", integer2);
            String text3 = this.j;
            view.e("cipher", text3);
            boolean flag3 = this.k;
            Boolean item3 = Boolean.valueOf(flag3);
            view.o("ech", item3);
            boolean flag4 = this.l;
            Boolean item4 = Boolean.valueOf(flag4);
            view.o("quic", item4);
            return;
        }
        int value4 = (1 ^ 1);
        if (value4 == 0) {
            view.e("cert", "");
            int value5 = this.i;
            Integer integer3 = Integer.valueOf(value5);
            view.j("tlsVersion", integer3);
            String text4 = this.j;
            view.e("cipher", text4);
            boolean flag5 = this.k;
            Boolean item5 = Boolean.valueOf(flag5);
            view.o("ech", item5);
            boolean flag6 = this.l;
            Boolean item6 = Boolean.valueOf(flag6);
            view.o("quic", item6);
            return;
        }
        String text5 = android.util.Base64.encodeToString(array, 2);
        view.e("cert", text5);
        int value6 = this.i;
        Integer integer4 = Integer.valueOf(value6);
        view.j("tlsVersion", integer4);
        String text6 = this.j;
        view.e("cipher", text6);
        boolean flag7 = this.k;
        Boolean item7 = Boolean.valueOf(flag7);
        view.o("ech", item7);
        boolean flag8 = this.l;
        Boolean item8 = Boolean.valueOf(flag8);
        view.o("quic", item8);
    }

    public String toString() {
        byte[] array = this.e;
        String text = java.util.Arrays.toString(array);
        int value = this.i;
        String text2 = this.j;
        boolean flag = this.k;
        boolean flag2 = this.l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TlsInfo(cert=");
        stringBuilder.append(text);
        stringBuilder.append(", tlsVersion=");
        stringBuilder.append(value);
        stringBuilder.append(", cipher=");
        stringBuilder.append(text2);
        stringBuilder.append(", ech=");
        stringBuilder.append(flag);
        stringBuilder.append(", quic=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
