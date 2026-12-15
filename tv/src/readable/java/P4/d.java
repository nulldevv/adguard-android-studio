package P4;

import U4.b;

/** GradientColor.java */
public class d {
    public final float[] a;
    public final int[] b;

    public d(float[] values, int[] indices) {
        this.a = values;
        this.b = indices;
    }

    public int[] a() {
        return this.b;
    }

    public float[] b() {
        return this.a;
    }

    public int c() {
        return this.b.length;
    }

    public void d(d value, d value2, float amount) {
        if (value.b.length != value2.b.length) {
            StringBuilder builder = new StringBuilder();
            builder.append("Cannot interpolate between gradients. Lengths vary (");
            builder.append(value.b.length);
            builder.append(" vs ");
            builder.append(value2.b.length);
            builder.append(")");
            throw new IllegalArgumentException(builder.toString());
        } else {
            for (int index = 0; index < value.b.length; index++) {
                this.a[index] = U4.g.i(value.a[index], value2.a[index], amount);
                this.b[index] = U4.b.c(amount, value.b[index], value2.b[index]);
            }
        }
    }
}
