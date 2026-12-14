package E7;

public class b implements java.lang.reflect.InvocationHandler {
    public final Class a;
    public final java.util.Map b;
    public final e7.g c;
    public final e7.g d;
    public final java.util.List e;

    public b(Class type, java.util.Map map, e7.g item, e7.g item2, java.util.List list) {
        this.a = type;
        this.b = map;
        this.c = item;
        this.d = item2;
        this.e = list;
    }

    public Object invoke(Object object, java.lang.reflect.Method method, Object[] array) {
        Class type = this.a;
        java.util.Map map = this.b;
        e7.g item = this.c;
        e7.g item2 = this.d;
        java.util.List list = this.e;
        return E7.c.c(type, map, item, item2, list, object, method, array);
    }
}
