package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.R.styleable;

public abstract class VirtualLayout extends ConstraintHelper {
    private boolean mApplyElevationOnAttach;
    private boolean mApplyVisibilityOnAttach;

    public VirtualLayout(Context context) {
        super(context);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
    }

    public void applyLayoutFeaturesInConstraintSet(ConstraintLayout constraintLayout) {
        this.applyLayoutFeatures(constraintLayout);
    }

    public void init(AttributeSet attributeSet) {
        super.init(attributeSet);
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_Layout);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.ConstraintLayout_Layout_android_visibility) {
                    this.mApplyVisibilityOnAttach = true;
                } else if (index2 == styleable.ConstraintLayout_Layout_android_elevation) {
                    this.mApplyElevationOnAttach = true;
                }
            }

            context.recycle();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mApplyVisibilityOnAttach || this.mApplyElevationOnAttach) {
            ViewParent parent = this.getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout)parent;
                int visibility = this.getVisibility();
                float elevation = this.getElevation();

                for (int index = 0; index < super.mCount; index++) {
                    View viewById = constraintLayout.getViewById(super.mIds[index]);
                    if (viewById != null) {
                        if (this.mApplyVisibilityOnAttach) {
                            viewById.setVisibility(visibility);
                        }

                        if (this.mApplyElevationOnAttach && elevation > 0.0F) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    public void onMeasure(androidx.constraintlayout.core.widgets.VirtualLayout virtualLayout, int number, int number2) {
    }

    public void setElevation(float amount) {
        super.setElevation(amount);
        this.applyLayoutFeatures();
    }

    public void setVisibility(int number) {
        super.setVisibility(number);
        this.applyLayoutFeatures();
    }
}
