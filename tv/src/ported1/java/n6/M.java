package n6;

/** MapWithDefault.kt */
public class M {
    public M() {}

    public static final Object a(java.util.Map map, Object object) {
        kotlin.jvm.internal.p.f((Object) map, "<this>");
        boolean flag = map instanceof n6.K;
        if (!flag) {
            Object object2 = map.get(object);
            if (object2 != null) {
                return object2;
            }
            boolean flag2 = map.containsKey(object);
            if (!flag2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Key ");
                stringBuilder.append(object);
                stringBuilder.append(" is missing in the map.");
                String text = stringBuilder.toString();
                java.util.NoSuchElementException noSuchElementException = new java.util.NoSuchElementException(text);
                throw noSuchElementException;
            }
            return object2;
        }
        n6.K item = (n6.K) map;
        return item.J(object);
    }
}
