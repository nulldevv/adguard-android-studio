package N5;

/** RenderPropsImpl.java */
public class r implements N5.q {
    public final java.util.Map a;

    public r() {
        java.util.HashMap hashMap = new java.util.HashMap(3);
        this.a = hashMap;
    }

    public Object a(N5.o item) {
        java.util.Map map = this.a;
        return map.get((Object) item);
    }

    public void b(N5.o item, Object object) {
        if (object != null) {
            java.util.Map map = this.a;
            map.put((Object) item, object);
            return;
        }
        java.util.Map map2 = this.a;
        map2.remove((Object) item);
    }
}
