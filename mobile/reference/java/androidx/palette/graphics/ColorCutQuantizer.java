package androidx.palette.graphics;

import android.graphics.Color;
import android.util.TimingLogger;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
final class ColorCutQuantizer {
    static final int COMPONENT_BLUE = -1;
    static final int COMPONENT_GREEN = -2;
    static final int COMPONENT_RED = -3;
    private static final String LOG_TAG = "ColorCutQuantizer";
    private static final boolean LOG_TIMINGS = false;
    private static final int QUANTIZE_WORD_MASK = 31;
    private static final int QUANTIZE_WORD_WIDTH = 5;
    private static final Comparator<Vbox> VBOX_COMPARATOR_VOLUME = new Comparator<Vbox>() { // from class: androidx.palette.graphics.ColorCutQuantizer.1
        @Override // java.util.Comparator
        public int compare(Vbox vbox, Vbox vbox2) {
            return vbox2.getVolume() - vbox.getVolume();
        }
    };
    final int[] mColors;
    final Palette.Filter[] mFilters;
    final int[] mHistogram;
    final List<Palette.Swatch> mQuantizedColors;
    private final float[] mTempHsl = new float[3];

    @Nullable
    final TimingLogger mTimingLogger = null;

    public class Vbox {
        private int mLowerIndex;
        private int mMaxBlue;
        private int mMaxGreen;
        private int mMaxRed;
        private int mMinBlue;
        private int mMinGreen;
        private int mMinRed;
        private int mPopulation;
        private int mUpperIndex;

        public Vbox(int i10, int i11) {
            this.mLowerIndex = i10;
            this.mUpperIndex = i11;
            fitBox();
        }

        public final boolean canSplit() {
            return getColorCount() > 1;
        }

        public final int findSplitPoint() {
            int longestColorDimension = getLongestColorDimension();
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            ColorCutQuantizer.modifySignificantOctet(iArr, longestColorDimension, this.mLowerIndex, this.mUpperIndex);
            Arrays.sort(iArr, this.mLowerIndex, this.mUpperIndex + 1);
            ColorCutQuantizer.modifySignificantOctet(iArr, longestColorDimension, this.mLowerIndex, this.mUpperIndex);
            int i10 = this.mPopulation / 2;
            int i11 = this.mLowerIndex;
            int i12 = 0;
            while (true) {
                int i13 = this.mUpperIndex;
                if (i11 > i13) {
                    return this.mLowerIndex;
                }
                i12 += iArr2[iArr[i11]];
                if (i12 >= i10) {
                    return Math.min(i13 - 1, i11);
                }
                i11++;
            }
        }

        public final void fitBox() {
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            int i10 = Integer.MAX_VALUE;
            int i11 = Integer.MIN_VALUE;
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE;
            int i14 = 0;
            int i15 = Integer.MAX_VALUE;
            int i16 = Integer.MAX_VALUE;
            for (int i17 = this.mLowerIndex; i17 <= this.mUpperIndex; i17++) {
                int i18 = iArr[i17];
                i14 += iArr2[i18];
                int iQuantizedRed = ColorCutQuantizer.quantizedRed(i18);
                int iQuantizedGreen = ColorCutQuantizer.quantizedGreen(i18);
                int iQuantizedBlue = ColorCutQuantizer.quantizedBlue(i18);
                if (iQuantizedRed > i11) {
                    i11 = iQuantizedRed;
                }
                if (iQuantizedRed < i10) {
                    i10 = iQuantizedRed;
                }
                if (iQuantizedGreen > i12) {
                    i12 = iQuantizedGreen;
                }
                if (iQuantizedGreen < i15) {
                    i15 = iQuantizedGreen;
                }
                if (iQuantizedBlue > i13) {
                    i13 = iQuantizedBlue;
                }
                if (iQuantizedBlue < i16) {
                    i16 = iQuantizedBlue;
                }
            }
            this.mMinRed = i10;
            this.mMaxRed = i11;
            this.mMinGreen = i15;
            this.mMaxGreen = i12;
            this.mMinBlue = i16;
            this.mMaxBlue = i13;
            this.mPopulation = i14;
        }

        public final Palette.Swatch getAverageColor() {
            ColorCutQuantizer colorCutQuantizer = ColorCutQuantizer.this;
            int[] iArr = colorCutQuantizer.mColors;
            int[] iArr2 = colorCutQuantizer.mHistogram;
            int iQuantizedRed = 0;
            int i10 = 0;
            int iQuantizedGreen = 0;
            int iQuantizedBlue = 0;
            for (int i11 = this.mLowerIndex; i11 <= this.mUpperIndex; i11++) {
                int i12 = iArr[i11];
                int i13 = iArr2[i12];
                i10 += i13;
                iQuantizedRed += ColorCutQuantizer.quantizedRed(i12) * i13;
                iQuantizedGreen += ColorCutQuantizer.quantizedGreen(i12) * i13;
                iQuantizedBlue += i13 * ColorCutQuantizer.quantizedBlue(i12);
            }
            float f10 = i10;
            return new Palette.Swatch(ColorCutQuantizer.approximateToRgb888(Math.round(iQuantizedRed / f10), Math.round(iQuantizedGreen / f10), Math.round(iQuantizedBlue / f10)), i10);
        }

        public final int getColorCount() {
            return (this.mUpperIndex + 1) - this.mLowerIndex;
        }

        public final int getLongestColorDimension() {
            int i10 = this.mMaxRed - this.mMinRed;
            int i11 = this.mMaxGreen - this.mMinGreen;
            int i12 = this.mMaxBlue - this.mMinBlue;
            if (i10 < i11 || i10 < i12) {
                return (i11 < i10 || i11 < i12) ? -1 : -2;
            }
            return -3;
        }

        public final int getVolume() {
            return ((this.mMaxRed - this.mMinRed) + 1) * ((this.mMaxGreen - this.mMinGreen) + 1) * ((this.mMaxBlue - this.mMinBlue) + 1);
        }

        public final Vbox splitBox() {
            if (!canSplit()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iFindSplitPoint = findSplitPoint();
            Vbox vbox = ColorCutQuantizer.this.new Vbox(iFindSplitPoint + 1, this.mUpperIndex);
            this.mUpperIndex = iFindSplitPoint;
            fitBox();
            return vbox;
        }
    }

    public ColorCutQuantizer(int[] iArr, int i10, Palette.Filter[] filterArr) {
        this.mFilters = filterArr;
        int[] iArr2 = new int[32768];
        this.mHistogram = iArr2;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            int iQuantizeFromRgb888 = quantizeFromRgb888(iArr[i11]);
            iArr[i11] = iQuantizeFromRgb888;
            iArr2[iQuantizeFromRgb888] = iArr2[iQuantizeFromRgb888] + 1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < 32768; i13++) {
            if (iArr2[i13] > 0 && shouldIgnoreColor(i13)) {
                iArr2[i13] = 0;
            }
            if (iArr2[i13] > 0) {
                i12++;
            }
        }
        int[] iArr3 = new int[i12];
        this.mColors = iArr3;
        int i14 = 0;
        for (int i15 = 0; i15 < 32768; i15++) {
            if (iArr2[i15] > 0) {
                iArr3[i14] = i15;
                i14++;
            }
        }
        if (i12 > i10) {
            this.mQuantizedColors = quantizePixels(i10);
            return;
        }
        this.mQuantizedColors = new ArrayList();
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = iArr3[i16];
            this.mQuantizedColors.add(new Palette.Swatch(approximateToRgb888(i17), iArr2[i17]));
        }
    }

    public static int approximateToRgb888(int i10, int i11, int i12) {
        return Color.rgb(modifyWordWidth(i10, 5, 8), modifyWordWidth(i11, 5, 8), modifyWordWidth(i12, 5, 8));
    }

    private List<Palette.Swatch> generateAverageColors(Collection<Vbox> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<Vbox> it = collection.iterator();
        while (it.hasNext()) {
            Palette.Swatch averageColor = it.next().getAverageColor();
            if (!shouldIgnoreColor(averageColor)) {
                arrayList.add(averageColor);
            }
        }
        return arrayList;
    }

    public static void modifySignificantOctet(int[] iArr, int i10, int i11, int i12) {
        if (i10 == -2) {
            while (i11 <= i12) {
                int i13 = iArr[i11];
                iArr[i11] = quantizedBlue(i13) | (quantizedGreen(i13) << 10) | (quantizedRed(i13) << 5);
                i11++;
            }
            return;
        }
        if (i10 != -1) {
            return;
        }
        while (i11 <= i12) {
            int i14 = iArr[i11];
            iArr[i11] = quantizedRed(i14) | (quantizedBlue(i14) << 10) | (quantizedGreen(i14) << 5);
            i11++;
        }
    }

    private static int modifyWordWidth(int i10, int i11, int i12) {
        return (i12 > i11 ? i10 << (i12 - i11) : i10 >> (i11 - i12)) & ((1 << i12) - 1);
    }

    private static int quantizeFromRgb888(int i10) {
        return modifyWordWidth(Color.blue(i10), 8, 5) | (modifyWordWidth(Color.red(i10), 8, 5) << 10) | (modifyWordWidth(Color.green(i10), 8, 5) << 5);
    }

    private List<Palette.Swatch> quantizePixels(int i10) {
        PriorityQueue<Vbox> priorityQueue = new PriorityQueue<>(i10, VBOX_COMPARATOR_VOLUME);
        priorityQueue.offer(new Vbox(0, this.mColors.length - 1));
        splitBoxes(priorityQueue, i10);
        return generateAverageColors(priorityQueue);
    }

    public static int quantizedBlue(int i10) {
        return i10 & 31;
    }

    public static int quantizedGreen(int i10) {
        return (i10 >> 5) & 31;
    }

    public static int quantizedRed(int i10) {
        return (i10 >> 10) & 31;
    }

    private boolean shouldIgnoreColor(int i10) {
        int iApproximateToRgb888 = approximateToRgb888(i10);
        ColorUtils.colorToHSL(iApproximateToRgb888, this.mTempHsl);
        return shouldIgnoreColor(iApproximateToRgb888, this.mTempHsl);
    }

    private void splitBoxes(PriorityQueue<Vbox> priorityQueue, int i10) {
        Vbox vboxPoll;
        while (priorityQueue.size() < i10 && (vboxPoll = priorityQueue.poll()) != null && vboxPoll.canSplit()) {
            priorityQueue.offer(vboxPoll.splitBox());
            priorityQueue.offer(vboxPoll);
        }
    }

    public List<Palette.Swatch> getQuantizedColors() {
        return this.mQuantizedColors;
    }

    private boolean shouldIgnoreColor(Palette.Swatch swatch) {
        return shouldIgnoreColor(swatch.getRgb(), swatch.getHsl());
    }

    private static int approximateToRgb888(int i10) {
        return approximateToRgb888(quantizedRed(i10), quantizedGreen(i10), quantizedBlue(i10));
    }

    private boolean shouldIgnoreColor(int i10, float[] fArr) {
        Palette.Filter[] filterArr = this.mFilters;
        if (filterArr != null && filterArr.length > 0) {
            int length = filterArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (!this.mFilters[i11].isAllowed(i10, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }
}
