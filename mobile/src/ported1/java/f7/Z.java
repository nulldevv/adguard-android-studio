package f7;

/** SlidingWindow.kt */
public final class Z {
    private Z() {}

    public static final void a(int value, int value2) {
        if (value <= 0) {
            if (value == value2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("size ");
                stringBuilder.append(value);
                stringBuilder.append(" must be greater than zero.");
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                throw illegalArgumentException;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Both size ");
            stringBuilder2.append(value);
            stringBuilder2.append(" and step ");
            stringBuilder2.append(value2);
            stringBuilder2.append(" must be greater than zero.");
            String text3 = stringBuilder2.toString();
            String text4 = text3.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
            throw illegalArgumentException2;
        }
        if (value2 <= 0) {
            if (value == value2) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("size ");
                stringBuilder3.append(value);
                stringBuilder3.append(" must be greater than zero.");
                String text5 = stringBuilder3.toString();
                String text6 = text5.toString();
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text6);
                throw illegalArgumentException3;
            }
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Both size ");
            stringBuilder4.append(value);
            stringBuilder4.append(" and step ");
            stringBuilder4.append(value2);
            stringBuilder4.append(" must be greater than zero.");
            String text7 = stringBuilder4.toString();
            String text8 = text7.toString();
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text8);
            throw illegalArgumentException4;
        }
    }

    public static final java.util.Iterator b(java.util.Iterator iterator, int value, int value2, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) iterator, "iterator");
        boolean flag3 = iterator.hasNext();
        if (flag3) {
            f7.Z$a item = new f7.Z$a(value, value2, iterator, flag2, flag, (j7.d) null);
            return M8.k.a((kotlin.jvm.functions.Function2) item);
        }
        f7.B item2 = f7.B.e;
        return item2;
    }
}
