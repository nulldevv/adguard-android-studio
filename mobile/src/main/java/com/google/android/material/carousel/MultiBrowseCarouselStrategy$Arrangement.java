package com.google.android.material.carousel;

import androidx.core.math.MathUtils;

/** MultiBrowseCarouselStrategy.java */
final class MultiBrowseCarouselStrategy$Arrangement {
    final float cost;
    final int largeCount;
    float largeSize;
    final int mediumCount;
    float mediumSize;
    final int priority;
    final int smallCount;
    float smallSize;

    public MultiBrowseCarouselStrategy$Arrangement(
        int var1, float var2, float var3, float var4, int var5, float var6, int var7, float var8, int var9, float var10
    ) {
        this.priority = var1;
        this.smallSize = MathUtils.clamp(var2, var3, var4);
        this.smallCount = var5;
        this.mediumSize = var6;
        this.mediumCount = var7;
        this.largeSize = var8;
        this.largeCount = var9;
        this.fit(var10, var3, var4, var8);
        this.cost = this.cost(var8);
    }

    private float calculateLargeSize(float amount, int number, float amount2, int number2, int number3) {
        if (number <= 0) {
            amount2 = 0.0F;
        }

        float amount3 = number;
        float amount4 = number2 / 2.0F;
        return (amount - (amount3 + amount4) * amount2) / (number3 + amount4);
    }

    private float cost(float amount) {
        return !this.isValid() ? Float.MAX_VALUE : Math.abs(amount - this.largeSize) * this.priority;
    }

    private void fit(float mediumSize, float largeSize, float smallSize, float amount) {
        float amount2 = mediumSize - this.getSpace();
        int smallCount = this.smallCount;
        if (smallCount > 0 && amount2 > 0.0F) {
            largeSize = this.smallSize;
            this.smallSize = largeSize + Math.min(amount2 / smallCount, smallSize - largeSize);
        } else if (smallCount > 0 && amount2 < 0.0F) {
            smallSize = this.smallSize;
            this.smallSize = smallSize + Math.max(amount2 / smallCount, largeSize - smallSize);
        }

        largeSize = this.calculateLargeSize(mediumSize, this.smallCount, this.smallSize, this.mediumCount, this.largeCount);
        this.largeSize = largeSize;
        mediumSize = (this.smallSize + largeSize) / 2.0F;
        this.mediumSize = mediumSize;
        smallCount = this.mediumCount;
        if (smallCount > 0 && largeSize != amount) {
            largeSize = (amount - largeSize) * this.largeCount;
            smallSize = smallCount;
            mediumSize = Math.min(Math.abs(largeSize), mediumSize * 0.1F * smallSize);
            if (largeSize > 0.0F) {
                this.mediumSize = this.mediumSize - mediumSize / this.mediumCount;
                this.largeSize = this.largeSize + mediumSize / this.largeCount;
            } else {
                this.mediumSize = this.mediumSize + mediumSize / this.mediumCount;
                this.largeSize = this.largeSize - mediumSize / this.largeCount;
            }
        }
    }

    private float getSpace() {
        return this.largeSize * this.largeCount + this.mediumSize * this.mediumCount + this.smallSize * this.smallCount;
    }

    private boolean isValid() {
        int largeCount = this.largeCount;
        boolean flag = false;
        boolean flag2 = false;
        if (largeCount > 0 && this.smallCount > 0 && this.mediumCount > 0) {
            float largeSize = this.largeSize;
            float mediumSize = this.mediumSize;
            flag = flag2;
            if (largeSize > mediumSize) {
                flag = flag2;
                if (mediumSize > this.smallSize) {
                    flag = true;
                }
            }

            return flag;
        } else if (largeCount > 0 && this.smallCount > 0) {
            if (this.largeSize > this.smallSize) {
                flag = true;
            }

            return flag;
        } else {
            return true;
        }
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Arrangement [priority=");
        builder.append(this.priority);
        builder.append(", smallCount=");
        builder.append(this.smallCount);
        builder.append(", smallSize=");
        builder.append(this.smallSize);
        builder.append(", mediumCount=");
        builder.append(this.mediumCount);
        builder.append(", mediumSize=");
        builder.append(this.mediumSize);
        builder.append(", largeCount=");
        builder.append(this.largeCount);
        builder.append(", largeSize=");
        builder.append(this.largeSize);
        builder.append(", cost=");
        builder.append(this.cost);
        builder.append("]");
        return builder.toString();
    }
}
