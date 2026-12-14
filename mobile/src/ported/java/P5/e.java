package P5;

/** GradientColorKeyframeAnimation.java */
public class e extends P5.g {
    public final T5.d i;

    public e(java.util.List list) {
        super(list);
        Object object = list.get(0);
        Z5.a item = (Z5.a) object;
        Object object2 = item.b;
        T5.d item2 = (T5.d) object2;
        if (item2 != null) {
            int value = item2.c();
            float[] array = new float[value];
            int[] array2 = new int[value];
            T5.d item3 = new T5.d(array, array2);
            this.i = item3;
            return;
        }
        float[] array3 = new float[0];
        int[] array4 = new int[0];
        T5.d item4 = new T5.d(array3, array4);
        this.i = item4;
    }

    public Object i(Z5.a item, float value) {
        T5.d item2 = this.p(item, value);
        return item2;
    }

    public T5.d p(Z5.a item, float value) {
        T5.d item2 = this.i;
        Object object = item.b;
        T5.d item3 = (T5.d) object;
        Object object2 = item.c;
        T5.d item4 = (T5.d) object2;
        item2.d(item3, item4, value);
        return this.i;
    }
}
