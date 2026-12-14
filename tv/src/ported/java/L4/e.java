package L4;

/** GradientColorKeyframeAnimation.java */
public class e extends L4.g {
    public final P4.d i;

    public e(java.util.List list) {
        super(list);
        Object object = list.get(0);
        V4.a item = (V4.a) object;
        Object object2 = item.b;
        P4.d item2 = (P4.d) object2;
        if (item2 != null) {
            int value = item2.c();
            float[] array = new float[value];
            int[] array2 = new int[value];
            P4.d item3 = new P4.d(array, array2);
            this.i = item3;
            return;
        }
        float[] array3 = new float[0];
        int[] array4 = new int[0];
        P4.d item4 = new P4.d(array3, array4);
        this.i = item4;
    }

    public Object i(V4.a item, float value) {
        P4.d item2 = this.p(item, value);
        return item2;
    }

    public P4.d p(V4.a item, float value) {
        P4.d item2 = this.i;
        Object object = item.b;
        P4.d item3 = (P4.d) object;
        Object object2 = item.c;
        P4.d item4 = (P4.d) object2;
        item2.d(item3, item4, value);
        return this.i;
    }
}
