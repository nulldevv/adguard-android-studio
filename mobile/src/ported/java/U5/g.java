package U5;

/** ShapeLayer.java */
public class g extends U5.b {
    public final O5.d D;
    public final U5.c E;

    public g(com.airbnb.lottie.D item, U5.e item2, U5.c item3) {
        super(item, item2);
        this.E = item3;
        java.util.List list = item2.n();
        T5.p item4 = new T5.p("__container", list, false);
        O5.d item5 = new O5.d(item, (U5.b) this, item4);
        this.D = item5;
        java.util.List list2 = java.util.Collections.emptyList();
        java.util.List list3 = java.util.Collections.emptyList();
        item5.b(list2, list3);
    }

    public void H(R5.e item, int value, java.util.List list, R5.e item2) {
        O5.d item3 = this.D;
        item3.c(item, value, list, item2);
    }

    public void e(android.graphics.RectF rectF, android.graphics.Matrix matrix, boolean flag) {
        super.e(rectF, matrix, flag);
        O5.d item = this.D;
        android.graphics.Matrix matrix2 = this.o;
        item.e(rectF, matrix2, flag);
    }

    public void t(android.graphics.Canvas canvas, android.graphics.Matrix matrix, int value) {
        O5.d item = this.D;
        item.h(canvas, matrix, value);
    }

    public T5.a v() {
        T5.a item = super.v();
        if (item == null) {
            U5.c item2 = this.E;
            return ((U5.b) item2).v();
        }
        return item;
    }

    public W5.j x() {
        W5.j item = super.x();
        if (item == null) {
            U5.c item2 = this.E;
            return ((U5.b) item2).x();
        }
        return item;
    }
}
