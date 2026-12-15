package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import androidx.constraintlayout.widget.R.styleable;
import androidx.constraintlayout.widget.StateSet$Variant;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/** StateSet.java */
class StateSet$State {
    int mConstraintID;
    int mId;
    boolean mIsLayout;
    ArrayList mVariants = new ArrayList();

    public StateSet$State(Context context, XmlPullParser xmlPullParser) {
        this.mConstraintID = -1;
        int number = 0;
        this.mIsLayout = false;
        TypedArray typedArray = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), styleable.State);

        for (int indexCount = typedArray.getIndexCount(); number < indexCount; number++) {
            int index = typedArray.getIndex(number);
            if (index == styleable.State_android_id) {
                this.mId = typedArray.getResourceId(index, this.mId);
            } else if (index == styleable.State_constraints) {
                this.mConstraintID = typedArray.getResourceId(index, this.mConstraintID);
                String resources = context.getResources().getResourceTypeName(this.mConstraintID);
                context.getResources().getResourceName(this.mConstraintID);
                if ("layout".equals(resources)) {
                    this.mIsLayout = true;
                }
            }
        }

        typedArray.recycle();
    }

    public void add(StateSet$Variant variant) {
        this.mVariants.add(variant);
    }

    public int findMatch(float amount, float amount2) {
        for (int index = 0; index < this.mVariants.size(); index++) {
            if (((StateSet$Variant)this.mVariants.get(index)).match(amount, amount2)) {
                return index;
            }
        }

        return -1;
    }
}
