package Q4;

/** ShapeLayer.java */
public class g extends Q4.b {
    public final K4.d D;
    public final Q4.c E;

    public g(com.airbnb.lottie.D item, Q4.e item2, Q4.c item3) {
        super(item, item2);
        this.E = item3;
        java.util.List list = item2.n();
        P4.p item4 = new P4.p("__container", list, false);
        K4.d item5 = new K4.d(item, (Q4.b) this, item4);
        this.D = item5;
        java.util.List list2 = java.util.Collections.emptyList();
        java.util.List list3 = java.util.Collections.emptyList();
        item5.b(list2, list3);
    }

    public void H(N4.e item, int value, java.util.List list, N4.e item2) {
        K4.d item3 = this.D;
        item3.c(item, value, list, item2);
    }

    public void e(android.graphics.RectF rectF, android.graphics.Matrix matrix, boolean flag) {
        super.e(rectF, matrix, flag);
        K4.d item = this.D;
        android.graphics.Matrix matrix2 = this.o;
        item.e(rectF, matrix2, flag);
    }

    public void t(android.graphics.Canvas canvas, android.graphics.Matrix matrix, int value) {
        K4.d item = this.D;
        item.h(canvas, matrix, value);
    }

    public P4.a v() {
        P4.a item = super.v();
        if (item == null) {
            Q4.c item2 = this.E;
            return ((Q4.b) item2).v();
        }
        return item;
    }

    public S4.j x() {
        S4.j item = super.x();
        if (item == null) {
            Q4.c item2 = this.E;
            return ((Q4.b) item2).x();
        }
        return item;
    }
}
