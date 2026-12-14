package androidx.core.util;

/** DebugUtils.java */
public class DebugUtils {
    private DebugUtils() {}

    public static void buildShortClassTag(Object object, StringBuilder stringBuilder) {
        if (object != null) {
            Class type = object.getClass();
            String text = type.getSimpleName();
            int value = text.length();
            if (value > 0) {
                stringBuilder.append(text);
                stringBuilder.append((char) 123);
                int value2 = System.identityHashCode(object);
                String text2 = Integer.toHexString(value2);
                stringBuilder.append(text2);
                return;
            }
            Class type2 = object.getClass();
            String text3 = type2.getName();
            int value3 = text3.lastIndexOf(46);
            if (value3 <= 0) {
                stringBuilder.append(text3);
                stringBuilder.append((char) 123);
                int value4 = System.identityHashCode(object);
                String text4 = Integer.toHexString(value4);
                stringBuilder.append(text4);
                return;
            }
            int value5 = (value3 + 1);
            String text5 = text3.substring(value5);
            stringBuilder.append(text5);
            stringBuilder.append((char) 123);
            int value6 = System.identityHashCode(object);
            String text6 = Integer.toHexString(value6);
            stringBuilder.append(text6);
            return;
        }
        stringBuilder.append("null");
    }
}
