package x3;

/** MutableMapExtensions.kt */
public final class p {
    private p() {}

    public static final Object a(java.util.Map map, Object object, t7.a block) {
        kotlin.jvm.internal.p.g((Object) map, "<this>");
        kotlin.jvm.internal.p.g((Object) block, "block");
        Object object2 = map.get(object);
        if (object2 != null) {
            return object2;
        }
        Object object3 = block.invoke();
        map.put(object, object3);
        return object3;
    }
}
