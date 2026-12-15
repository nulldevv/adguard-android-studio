package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayoutStates$Variant;
import androidx.constraintlayout.widget.R.styleable;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/** ConstraintLayoutStates.java */
class ConstraintLayoutStates$State {
    int mConstraintID;
    ConstraintSet mConstraintSet;
    int mId;
    ArrayList mVariants = new ArrayList();

    public ConstraintLayoutStates$State(Context context, XmlPullParser xmlPullParser) {
        this.mConstraintID = -1;
        TypedArray typedArray = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), styleable.State);
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            if (index2 == styleable.State_android_id) {
                this.mId = typedArray.getResourceId(index2, this.mId);
            } else if (index2 == styleable.State_constraints) {
                this.mConstraintID = typedArray.getResourceId(index2, this.mConstraintID);
                String resources = context.getResources().getResourceTypeName(this.mConstraintID);
                context.getResources().getResourceName(this.mConstraintID);
                if ("layout".equals(resources)) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    this.mConstraintSet = constraintSet;
                    constraintSet.clone(context, this.mConstraintID);
                }
            }
        }

        typedArray.recycle();
    }

    public void add(ConstraintLayoutStates$Variant variant) {
        this.mVariants.add(variant);
    }

    public int findMatch(float amount, float amount2) {
        for (int index = 0; index < this.mVariants.size(); index++) {
            if (((ConstraintLayoutStates$Variant)this.mVariants.get(index)).match(amount, amount2)) {
                return index;
            }
        }

        return -1;
    }
}
