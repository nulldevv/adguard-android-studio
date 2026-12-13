package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C4606R;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiBrowseCarouselStrategy extends CarouselStrategy {
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1f;
    private final boolean forceCompactArrangement;
    private static final int[] SMALL_COUNTS = {1};
    private static final int[] MEDIUM_COUNTS = {1, 0};
    private static final int[] MEDIUM_COUNTS_COMPACT = {0};

    @VisibleForTesting
    public static final class Arrangement {
        final float cost;
        final int largeCount;
        float largeSize;
        final int mediumCount;
        float mediumSize;
        final int priority;
        final int smallCount;
        float smallSize;

        public Arrangement(int i9, float f9, float f10, float f11, int i10, float f12, int i11, float f13, int i12, float f14) {
            this.priority = i9;
            this.smallSize = MathUtils.clamp(f9, f10, f11);
            this.smallCount = i10;
            this.mediumSize = f12;
            this.mediumCount = i11;
            this.largeSize = f13;
            this.largeCount = i12;
            fit(f14, f10, f11, f13);
            this.cost = cost(f13);
        }

        private float calculateLargeSize(float f9, int i9, float f10, int i10, int i11) {
            if (i9 <= 0) {
                f10 = 0.0f;
            }
            float f11 = i10 / 2.0f;
            return (f9 - ((i9 + f11) * f10)) / (i11 + f11);
        }

        private float cost(float f9) {
            if (isValid()) {
                return Math.abs(f9 - this.largeSize) * this.priority;
            }
            return Float.MAX_VALUE;
        }

        private void fit(float f9, float f10, float f11, float f12) {
            float space = f9 - getSpace();
            int i9 = this.smallCount;
            if (i9 > 0 && space > 0.0f) {
                float f13 = this.smallSize;
                this.smallSize = f13 + Math.min(space / i9, f11 - f13);
            } else if (i9 > 0 && space < 0.0f) {
                float f14 = this.smallSize;
                this.smallSize = f14 + Math.max(space / i9, f10 - f14);
            }
            float fCalculateLargeSize = calculateLargeSize(f9, this.smallCount, this.smallSize, this.mediumCount, this.largeCount);
            this.largeSize = fCalculateLargeSize;
            float f15 = (this.smallSize + fCalculateLargeSize) / 2.0f;
            this.mediumSize = f15;
            int i10 = this.mediumCount;
            if (i10 <= 0 || fCalculateLargeSize == f12) {
                return;
            }
            float f16 = (f12 - fCalculateLargeSize) * this.largeCount;
            float fMin = Math.min(Math.abs(f16), f15 * 0.1f * i10);
            if (f16 > 0.0f) {
                this.mediumSize -= fMin / this.mediumCount;
                this.largeSize += fMin / this.largeCount;
            } else {
                this.mediumSize += fMin / this.mediumCount;
                this.largeSize -= fMin / this.largeCount;
            }
        }

        private float getSpace() {
            return (this.largeSize * this.largeCount) + (this.mediumSize * this.mediumCount) + (this.smallSize * this.smallCount);
        }

        private boolean isValid() {
            int i9 = this.largeCount;
            if (i9 <= 0 || this.smallCount <= 0 || this.mediumCount <= 0) {
                return i9 <= 0 || this.smallCount <= 0 || this.largeSize > this.smallSize;
            }
            float f9 = this.largeSize;
            float f10 = this.mediumSize;
            return f9 > f10 && f10 > this.smallSize;
        }

        @NonNull
        public String toString() {
            return "Arrangement [priority=" + this.priority + ", smallCount=" + this.smallCount + ", smallSize=" + this.smallSize + ", mediumCount=" + this.mediumCount + ", mediumSize=" + this.mediumSize + ", largeCount=" + this.largeCount + ", largeSize=" + this.largeSize + ", cost=" + this.cost + "]";
        }
    }

    public MultiBrowseCarouselStrategy() {
        this(false);
    }

    private static Arrangement findLowestCostArrangement(float f9, float f10, float f11, float f12, int[] iArr, float f13, int[] iArr2, float f14, int[] iArr3) {
        Arrangement arrangement = null;
        int i9 = 1;
        for (int i10 : iArr3) {
            int length = iArr2.length;
            int i11 = 0;
            while (i11 < length) {
                int i12 = iArr2[i11];
                int length2 = iArr.length;
                int i13 = 0;
                while (i13 < length2) {
                    int i14 = i13;
                    int i15 = length2;
                    int i16 = i11;
                    int i17 = length;
                    Arrangement arrangement2 = new Arrangement(i9, f10, f11, f12, iArr[i13], f13, i12, f14, i10, f9);
                    if (arrangement == null || arrangement2.cost < arrangement.cost) {
                        if (arrangement2.cost == 0.0f) {
                            return arrangement2;
                        }
                        arrangement = arrangement2;
                    }
                    i9++;
                    i13 = i14 + 1;
                    length2 = i15;
                    i11 = i16;
                    length = i17;
                }
                i11++;
            }
        }
        return arrangement;
    }

    private float getExtraSmallSize(@NonNull Context context) {
        return context.getResources().getDimension(C4606R.dimen.m3_carousel_gone_size);
    }

    private float getSmallSizeMax(@NonNull Context context) {
        return context.getResources().getDimension(C4606R.dimen.m3_carousel_small_item_size_max);
    }

    private float getSmallSizeMin(@NonNull Context context) {
        return context.getResources().getDimension(C4606R.dimen.m3_carousel_small_item_size_min);
    }

    private static int maxValue(int[] iArr) {
        int i9 = Integer.MIN_VALUE;
        for (int i10 : iArr) {
            if (i10 > i9) {
                i9 = i10;
            }
        }
        return i9;
    }

    @Override // com.google.android.material.carousel.CarouselStrategy
    @NonNull
    public KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view) {
        float containerWidth = carousel.getContainerWidth();
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        float f9 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        float smallSizeMin = getSmallSizeMin(view.getContext()) + f9;
        float smallSizeMax = getSmallSizeMax(view.getContext()) + f9;
        float measuredWidth = view.getMeasuredWidth();
        float fMin = Math.min(measuredWidth + f9, containerWidth);
        float fClamp = MathUtils.clamp((measuredWidth / 3.0f) + f9, getSmallSizeMin(view.getContext()) + f9, getSmallSizeMax(view.getContext()) + f9);
        float f10 = (fMin + fClamp) / 2.0f;
        int[] iArr = SMALL_COUNTS;
        int[] iArr2 = this.forceCompactArrangement ? MEDIUM_COUNTS_COMPACT : MEDIUM_COUNTS;
        int iMax = (int) Math.max(1.0d, Math.floor(((containerWidth - (maxValue(iArr2) * f10)) - (maxValue(iArr) * smallSizeMax)) / fMin));
        int iCeil = (int) Math.ceil(containerWidth / fMin);
        int i9 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            iArr3[i10] = iCeil - i10;
        }
        Arrangement arrangementFindLowestCostArrangement = findLowestCostArrangement(containerWidth, fClamp, smallSizeMin, smallSizeMax, iArr, f10, iArr2, fMin, iArr3);
        float extraSmallSize = getExtraSmallSize(view.getContext()) + f9;
        float f11 = extraSmallSize / 2.0f;
        float f12 = 0.0f - f11;
        float f13 = (arrangementFindLowestCostArrangement.largeSize / 2.0f) + 0.0f;
        float fMax = Math.max(0, arrangementFindLowestCostArrangement.largeCount - 1);
        float f14 = arrangementFindLowestCostArrangement.largeSize;
        float f15 = f13 + (fMax * f14);
        float f16 = (f14 / 2.0f) + f15;
        int i11 = arrangementFindLowestCostArrangement.mediumCount;
        if (i11 > 0) {
            f15 = (arrangementFindLowestCostArrangement.mediumSize / 2.0f) + f16;
        }
        if (i11 > 0) {
            f16 = (arrangementFindLowestCostArrangement.mediumSize / 2.0f) + f15;
        }
        float f17 = arrangementFindLowestCostArrangement.smallCount > 0 ? f16 + (arrangementFindLowestCostArrangement.smallSize / 2.0f) : f15;
        float containerWidth2 = carousel.getContainerWidth() + f11;
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(extraSmallSize, arrangementFindLowestCostArrangement.largeSize, f9);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(arrangementFindLowestCostArrangement.smallSize, arrangementFindLowestCostArrangement.largeSize, f9);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(arrangementFindLowestCostArrangement.mediumSize, arrangementFindLowestCostArrangement.largeSize, f9);
        KeylineState.Builder builderAddKeylineRange = new KeylineState.Builder(arrangementFindLowestCostArrangement.largeSize).addKeyline(f12, childMaskPercentage, extraSmallSize).addKeylineRange(f13, 0.0f, arrangementFindLowestCostArrangement.largeSize, arrangementFindLowestCostArrangement.largeCount, true);
        if (arrangementFindLowestCostArrangement.mediumCount > 0) {
            builderAddKeylineRange.addKeyline(f15, childMaskPercentage3, arrangementFindLowestCostArrangement.mediumSize);
        }
        int i12 = arrangementFindLowestCostArrangement.smallCount;
        if (i12 > 0) {
            builderAddKeylineRange.addKeylineRange(f17, childMaskPercentage2, arrangementFindLowestCostArrangement.smallSize, i12);
        }
        builderAddKeylineRange.addKeyline(containerWidth2, childMaskPercentage, extraSmallSize);
        return builderAddKeylineRange.build();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public MultiBrowseCarouselStrategy(boolean z9) {
        this.forceCompactArrangement = z9;
    }
}
