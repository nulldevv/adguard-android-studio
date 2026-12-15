package androidx.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/** EdgeEffectCompat.java */
class EdgeEffectCompat$Api31Impl {
    private EdgeEffectCompat$Api31Impl() {
    }

    public static EdgeEffect create(Context context, AttributeSet attributeSet) {
        try {
            return new EdgeEffect(context, attributeSet);
        } finally {
            return new EdgeEffect(context);
        }
    }

    public static float getDistance(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } finally {
            ;
        }
    }

    public static float onPullDistance(EdgeEffect edgeEffect, float amount, float amount2) {
        try {
            return edgeEffect.onPullDistance(amount, amount2);
        } finally {
            edgeEffect.onPull(amount, amount2);
            return 0.0F;
        }
    }
}
