package Y5;

import O5.k;
import R5.a;
import R5.e;
import T5.n;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/** MiscUtils.java */
public class g {
    public static final PointF a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float amount, float amount2, float amount3) {
        return Math.max(amount2, Math.min(amount3, amount));
    }

    public static int c(int number, int number2, int number3) {
        return Math.max(number2, Math.min(number3, number));
    }

    public static boolean d(float amount, float amount2, float amount3) {
        boolean flag = amount >= amount2 && amount <= amount3;

        return flag;
    }

    public static int e(int number, int number2) {
        int number3 = number / number2;
        boolean flag = (number ^ number2) >= 0;

        int number4 = number3;
        if (!flag) {
            number4 = number3;
            if (number % number2 != 0) {
                number4 = number3 - 1;
            }
        }

        return number4;
    }

    public static int f(float amount, float amount2) {
        return g((int)amount, (int)amount2);
    }

    public static int g(int number, int number2) {
        return number - number2 * e(number, number2);
    }

    public static void h(n value, Path path) {
        path.reset();
        PointF pointF = value.b();
        path.moveTo(pointF.x, pointF.y);
        a.set(pointF.x, pointF.y);

        for (int index = 0; index < value.a().size(); index++) {
            a value2 = (a)value.a().get(index);
            pointF = value2.a();
            PointF pointF2 = value2.b();
            PointF pointF3 = value2.c();
            PointF pointF4 = a;
            if (pointF.equals(pointF4) && pointF2.equals(pointF3)) {
                path.lineTo(pointF3.x, pointF3.y);
            } else {
                path.cubicTo(pointF.x, pointF.y, pointF2.x, pointF2.y, pointF3.x, pointF3.y);
            }

            pointF4.set(pointF3.x, pointF3.y);
        }

        if (value.d()) {
            path.close();
        }
    }

    public static float i(float amount, float amount2, float amount3) {
        return amount + amount3 * (amount2 - amount);
    }

    public static int j(int number, int number2, float amount) {
        return (int)(number + amount * (number2 - number));
    }

    public static void k(e value, int number, List list, e value2, k value3) {
        if (value.c(value3.getName(), number)) {
            list.add(value2.a(value3.getName()).i(value3));
        }
    }
}
