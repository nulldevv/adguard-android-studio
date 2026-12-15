package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.R.styleable;
import org.xmlpull.v1.XmlPullParser;

/** StateSet.java */
class StateSet$Variant {
    int mConstraintID;
    int mId;
    boolean mIsLayout;
    float mMaxHeight;
    float mMaxWidth;
    float mMinHeight;
    float mMinWidth = Float.NaN;

    public StateSet$Variant(Context context, XmlPullParser xmlPullParser) {
        this.mMinHeight = Float.NaN;
        this.mMaxWidth = Float.NaN;
        this.mMaxHeight = Float.NaN;
        this.mConstraintID = -1;
        int number = 0;
        this.mIsLayout = false;
        TypedArray typedArray = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), styleable.Variant);

        for (int indexCount = typedArray.getIndexCount(); number < indexCount; number++) {
            int index = typedArray.getIndex(number);
            if (index == styleable.Variant_constraints) {
                this.mConstraintID = typedArray.getResourceId(index, this.mConstraintID);
                String resources = context.getResources().getResourceTypeName(this.mConstraintID);
                context.getResources().getResourceName(this.mConstraintID);
                if ("layout".equals(resources)) {
                    this.mIsLayout = true;
                }
            } else if (index == styleable.Variant_region_heightLessThan) {
                this.mMaxHeight = typedArray.getDimension(index, this.mMaxHeight);
            } else if (index == styleable.Variant_region_heightMoreThan) {
                this.mMinHeight = typedArray.getDimension(index, this.mMinHeight);
            } else if (index == styleable.Variant_region_widthLessThan) {
                this.mMaxWidth = typedArray.getDimension(index, this.mMaxWidth);
            } else if (index == styleable.Variant_region_widthMoreThan) {
                this.mMinWidth = typedArray.getDimension(index, this.mMinWidth);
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
