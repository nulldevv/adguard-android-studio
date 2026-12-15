package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.R.styleable;
import org.xmlpull.v1.XmlPullParser;

/** ConstraintLayoutStates.java */
class ConstraintLayoutStates$Variant {
    int mConstraintID;
    ConstraintSet mConstraintSet;
    int mId;
    float mMaxHeight;
    float mMaxWidth;
    float mMinHeight;
    float mMinWidth = Float.NaN;

    public ConstraintLayoutStates$Variant(Context context, XmlPullParser xmlPullParser) {
        this.mMinHeight = Float.NaN;
        this.mMaxWidth = Float.NaN;
        this.mMaxHeight = Float.NaN;
        this.mConstraintID = -1;
        TypedArray typedArray = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), styleable.Variant);
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            if (index2 == styleable.Variant_constraints) {
                this.mConstraintID = typedArray.getResourceId(index2, this.mConstraintID);
                String resources = context.getResources().getResourceTypeName(this.mConstraintID);
                context.getResources().getResourceName(this.mConstraintID);
                if ("layout".equals(resources)) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    this.mConstraintSet = constraintSet;
                    constraintSet.clone(context, this.mConstraintID);
                }
            } else if (index2 == styleable.Variant_region_heightLessThan) {
                this.mMaxHeight = typedArray.getDimension(index2, this.mMaxHeight);
            } else if (index2 == styleable.Variant_region_heightMoreThan) {
                this.mMinHeight = typedArray.getDimension(index2, this.mMinHeight);
            } else if (index2 == styleable.Variant_region_widthLessThan) {
                this.mMaxWidth = typedArray.getDimension(index2, this.mMaxWidth);
            } else if (index2 == styleable.Variant_region_widthMoreThan) {
                this.mMinWidth = typedArray.getDimension(index2, this.mMinWidth);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }

        typedArray.recycle();
    }

    public boolean match(float amount, float amount2) {
        if (!Float.isNaN(this.mMinWidth) && amount < this.mMinWidth) {
            return false;
        } else if (!Float.isNaN(this.mMinHeight) && amount2 < this.mMinHeight) {
            return false;
        } else {
            return !Float.isNaN(this.mMaxWidth) && amount > this.mMaxWidth ? false : Float.isNaN(this.mMaxHeight) || !(amount2 > this.mMaxHeight);
        }
    }
}
