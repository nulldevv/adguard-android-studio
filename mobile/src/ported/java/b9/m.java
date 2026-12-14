package b9;

/** InlineParserContextImpl.java */
public class m implements f9.b {
    public final java.util.List a;
    public final java.util.Map b;

    public m(java.util.List list, java.util.Map map) {
        this.a = list;
        this.b = map;
    }

    public e9.o a(String text) {
        java.util.Map map = this.b;
        Object object = map.get((Object) text);
        return (e9.o) object;
    }

    public java.util.List b() {
        return this.a;
    }
}
