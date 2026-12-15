package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.RecyclerView$LayoutParams;
import com.google.android.material.R.dimen;
import com.google.android.material.carousel.KeylineState$Builder;
import com.google.android.material.carousel.MultiBrowseCarouselStrategy$Arrangement;

public final class MultiBrowseCarouselStrategy extends CarouselStrategy {
    private static final int[] MEDIUM_COUNTS = new int[]{1, 0};
    private static final int[] MEDIUM_COUNTS_COMPACT = new int[]{0};
    private static final float MEDIUM_ITEM_FLEX_PERCENTAGE = 0.1F;
    private static final int[] SMALL_COUNTS = new int[]{1};
    private final boolean forceCompactArrangement;

    public MultiBrowseCarouselStrategy() {
        this(false);
    }

    public MultiBrowseCarouselStrategy(boolean forceCompactArrangement) {
        this.forceCompactArrangement = forceCompactArrangement;
    }

    private static MultiBrowseCarouselStrategy$Arrangement findLowestCostArrangement(
        float var0, float var1, float var2, float var3, int[] var4, float var5, int[] var6, float var7, int[] var8
    ) {
        int var15 = var8.length;
        MultiBrowseCarouselStrategy$Arrangement var18 = null;
        int var13 = 1;

        for (int var10 = 0; var10 < var15; var10++) {
            int var16 = var8[var10];

            for (int var17 : var6) {
                int var12 = var4.length;
                int var14 = 0;

                while (var14 < var12) {
                    MultiBrowseCarouselStrategy$Arrangement var19;
                    label46: {
                        MultiBrowseCarouselStrategy$Arrangement var20 = new MultiBrowseCarouselStrategy$Arrangement(var13, var1, var2, var3, var4[var14], var5, var17, var7, var16, var0);
                        if (var18 != null) {
                            var19 = var18;
                            if (!(var20.cost < var18.cost)) {
                                break label46;
                            }
                        }

                        if (var20.cost == 0.0F) {
                            return var20;
                        }

                        var19 = var20;
                    }

                    var13++;
                    var14++;
                    var18 = var19;
                }
            }
        }

        return var18;
    }

    private float getExtraSmallSize(Context context) {
        return context.getResources().getDimension(dimen.m3_carousel_gone_size);
    }

    private float getSmallSizeMax(Context context) {
        return context.getResources().getDimension(dimen.m3_carousel_small_item_size_max);
    }

    private float getSmallSizeMin(Context context) {
        return context.getResources().getDimension(dimen.m3_carousel_small_item_size_min);
    }

    private static int maxValue(int[] indices) {
        int number = indices.length;
        int number2 = Integer.MIN_VALUE;
        int number3 = 0;

        while (number3 < number) {
            int number4 = indices[number3];
            int number5 = number2;
            if (number4 > number2) {
                number5 = number4;
            }

            number3++;
            number2 = number5;
        }

        return number2;
    }

    public KeylineState onFirstChildMeasuredWithMargins(Carousel carousel, View view) {
        float containerWidth = carousel.getContainerWidth();
        RecyclerView$LayoutParams layoutParams = (RecyclerView$LayoutParams)view.getLayoutParams();
        float childMaskPercentage = layoutParams.leftMargin + layoutParams.rightMargin;
        float smallSizeMin = this.getSmallSizeMin(view.getContext());
        float smallSizeMax = this.getSmallSizeMax(view.getContext()) + childMaskPercentage;
        float measuredWidth = view.getMeasuredWidth();
        float amount = Math.min(measuredWidth + childMaskPercentage, containerWidth);
        measuredWidth = MathUtils.clamp(measuredWidth / 3.0F + childMaskPercentage, this.getSmallSizeMin(view.getContext()) + childMaskPercentage, this.getSmallSizeMax(view.getContext()) + childMaskPercentage);
        float containerWidth2 = (amount + measuredWidth) / 2.0F;
        int[] indices = SMALL_COUNTS;
        int[] indices2;
        if (this.forceCompactArrangement) {
            indices2 = MEDIUM_COUNTS_COMPACT;
        } else {
            indices2 = MEDIUM_COUNTS;
        }

        int number = (int)Math.max(1.0, Math.floor((containerWidth - maxValue(indices2) * containerWidth2 - maxValue(indices) * smallSizeMax) / amount));
        int number2 = (int)Math.ceil(containerWidth / amount);
        int number3 = number2 - number + 1;
        int[] indices3 = new int[number3];

        for (int index = 0; index < number3; index++) {
            indices3[index] = number2 - index;
        }

        MultiBrowseCarouselStrategy$Arrangement arrangement = findLowestCostArrangement(containerWidth, measuredWidth, smallSizeMin + childMaskPercentage, smallSizeMax, indices, containerWidth2, indices2, amount, indices3);
        measuredWidth = this.getExtraSmallSize(view.getContext()) + childMaskPercentage;
        amount = measuredWidth / 2.0F;
        containerWidth = arrangement.largeSize / 2.0F + 0.0F;
        smallSizeMin = Math.max(0, arrangement.largeCount - 1);
        smallSizeMax = arrangement.largeSize;
        smallSizeMin = containerWidth + smallSizeMin * smallSizeMax;
        smallSizeMax = smallSizeMax / 2.0F + smallSizeMin;
        number = arrangement.mediumCount;
        if (number > 0) {
            smallSizeMin = arrangement.mediumSize / 2.0F + smallSizeMax;
        }

        if (number > 0) {
            smallSizeMax = arrangement.mediumSize / 2.0F + smallSizeMin;
        }

        if (arrangement.smallCount > 0) {
            smallSizeMax += arrangement.smallSize / 2.0F;
        } else {
            smallSizeMax = smallSizeMin;
        }

        containerWidth2 = carousel.getContainerWidth();
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(measuredWidth, arrangement.largeSize, childMaskPercentage);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(arrangement.smallSize, arrangement.largeSize, childMaskPercentage);
        childMaskPercentage = CarouselStrategy.getChildMaskPercentage(arrangement.mediumSize, arrangement.largeSize, childMaskPercentage);
        KeylineState$Builder builder = new KeylineState$Builder(arrangement.largeSize).addKeyline(0.0F - amount, childMaskPercentage2, measuredWidth).addKeylineRange(containerWidth, 0.0F, arrangement.largeSize, arrangement.largeCount, true);
        if (arrangement.mediumCount > 0) {
            builder.addKeyline(smallSizeMin, childMaskPercentage, arrangement.mediumSize);
        }

        number = arrangement.smallCount;
        if (number > 0) {
            builder.addKeylineRange(smallSizeMax, childMaskPercentage3, arrangement.smallSize, number);
        }

        builder.addKeyline(containerWidth2 + amount, childMaskPercentage2, measuredWidth);
        return builder.build();
    }
}
