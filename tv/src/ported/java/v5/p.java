package v5;

/** UPCAWriter.java */
public final class p implements o5.g {
    public final v5.j a;

    public p() {
        v5.j item = new v5.j();
        this.a = item;
    }

    public r5.b a(String text, o5.a item, int value, int value2, java.util.Map map) {
        o5.a item2 = o5.a.UPC_A;
        if (item != item2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Can only encode UPC-A, but got ");
            stringBuilder.append((Object) item);
            String text2 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
            throw illegalArgumentException;
        }
        v5.j item3 = this.a;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append((char) 48);
        stringBuilder2.append(text);
        String text3 = stringBuilder2.toString();
        o5.a item4 = o5.a.EAN_13;
        return ((v5.o) item3).a(text3, item4, value, value2, map);
    }
}
