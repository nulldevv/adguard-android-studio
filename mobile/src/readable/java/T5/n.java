package T5;

import R5.a;
import Y5.d;
import Y5.g;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/** ShapeData.java */
public class n {
    public final List a;
    public PointF b;
    public boolean c;

    public n() {
        this.a = new ArrayList();
    }

    public n(PointF pointF, boolean flag, List list) {
        this.b = pointF;
        this.c = flag;
        this.a = new ArrayList(list);
    }

    public List a() {
        return this.a;
    }

    public PointF b() {
        return this.b;
    }

    public void c(n value, n value2, float amount) {
        if (this.b == null) {
            this.b = new PointF();
        }

        boolean flag;
        if (!value.d() && !value2.d()) {
            flag = false;
        } else {
            flag = true;
        }

        this.c = flag;
        if (value.a().size() != value2.a().size()) {
            StringBuilder builder = new StringBuilder();
            builder.append("Curves must have the same number of control points. Shape 1: ");
            builder.append(value.a().size());
            builder.append("\tShape 2: ");
            builder.append(value2.a().size());
            d.c(builder.toString());
        }

        int number = Math.min(value.a().size(), value2.a().size());
        if (this.a.size() < number) {
            for (int index = this.a.size(); index < number; index++) {
                this.a.add(new a());
            }
        } else if (this.a.size() > number) {
            for (int index2 = this.a.size() - 1; index2 >= number; index2--) {
                List list = this.a;
                list.remove(list.size() - 1);
            }
        }

        PointF pointF = value.b();
        PointF pointF2 = value2.b();
        this.f(g.i(pointF.x, pointF2.x, amount), g.i(pointF.y, pointF2.y, amount));

        for (int index3 = this.a.size() - 1; index3 >= 0; index3--) {
            a value3 = (a)value.a().get(index3);
            a value4 = (a)value2.a().get(index3);
            pointF2 = value3.a();
            pointF = value3.b();
            PointF pointF3 = value3.c();
            PointF pointF4 = value4.a();
            PointF pointF5 = value4.b();
            PointF pointF6 = value4.c();
            ((a)this.a.get(index3)).d(g.i(pointF2.x, pointF4.x, amount), g.i(pointF2.y, pointF4.y, amount));
            ((a)this.a.get(index3)).e(g.i(pointF.x, pointF5.x, amount), g.i(pointF.y, pointF5.y, amount));
            ((a)this.a.get(index3)).f(g.i(pointF3.x, pointF6.x, amount), g.i(pointF3.y, pointF6.y, amount));
        }
    }

    public boolean d() {
        return this.c;
    }

    public void e(boolean flag) {
        this.c = flag;
    }

    public void f(float amount, float amount2) {
        if (this.b == null) {
            this.b = new PointF();
        }

        this.b.set(amount, amount2);
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("ShapeData{numCurves=");
        builder.append(this.a.size());
        builder.append("closed=");
        builder.append(this.c);
        builder.append('}');
        return builder.toString();
    }
}
