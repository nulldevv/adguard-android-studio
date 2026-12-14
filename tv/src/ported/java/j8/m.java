package j8;

/** InlineParserContextImpl.java */
public class m implements n8.b {
    public final java.util.List a;
    public final java.util.Map b;

    public m(java.util.List list, java.util.Map map) {
        this.a = list;
        this.b = map;
    }

    public m8.o a(String text) {
        java.util.Map map = this.b;
        Object object = map.get((Object) text);
        return (m8.o) object;
    }

    public java.util.List b() {
        return this.a;
    }
}
