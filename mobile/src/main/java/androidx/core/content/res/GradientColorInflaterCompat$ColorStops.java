package androidx.core.content.res;

import java.util.List;

/** GradientColorInflaterCompat.java */
final class GradientColorInflaterCompat$ColorStops {
    final int[] mColors;
    final float[] mOffsets;

    public GradientColorInflaterCompat$ColorStops(int number, int number2) {
        this.mColors = new int[]{number, number2};
        this.mOffsets = new float[]{0.0F, 1.0F};
    }

    public GradientColorInflaterCompat$ColorStops(int number, int number2, int number3) {
        this.mColors = new int[]{number, number2, number3};
        this.mOffsets = new float[]{0.0F, 0.5F, 1.0F};
    }

    public GradientColorInflaterCompat$ColorStops(List list, List list2) {
        int number = list.size();
        this.mColors = new int[number];
        this.mOffsets = new float[number];

        for (int index = 0; index < number; index++) {
            this.mColors[index] = (Integer)list.get(index);
            this.mOffsets[index] = (Float)list2.get(index);
        }
    }
}
