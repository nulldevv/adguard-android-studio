package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.Resources.NotFoundException;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewGroup.LayoutParams;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintSet$Constraint;
import androidx.constraintlayout.widget.ConstraintSet$Layout;
import androidx.constraintlayout.widget.R.id;
import androidx.constraintlayout.widget.R.styleable;
import io.sentry.android.core.w0;
import java.util.Arrays;
import java.util.HashMap;

public abstract class ConstraintHelper extends View {
    protected int mCount;
    protected Helper mHelperWidget;
    protected int[] mIds = new int[32];
    protected HashMap mMap;
    protected String mReferenceIds;
    protected String mReferenceTags;
    protected boolean mUseViewMeasure = false;
    private View[] mViews = null;
    protected Context myContext;

    public ConstraintHelper(Context myContext) {
        super(myContext);
        this.mMap = new HashMap();
        this.myContext = myContext;
        this.init(null);
    }

    public ConstraintHelper(Context myContext, AttributeSet attributeSet) {
        super(myContext, attributeSet);
        this.mMap = new HashMap();
        this.myContext = myContext;
        this.init(attributeSet);
    }

    public ConstraintHelper(Context myContext, AttributeSet attributeSet, int number) {
        super(myContext, attributeSet, number);
        this.mMap = new HashMap();
        this.myContext = myContext;
        this.init(attributeSet);
    }

    private void addID(String text) {
        if (text != null && text.length() != 0) {
            if (this.myContext == null) {
                return;
            }

            text = text.trim();
            if (this.getParent() instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout)this.getParent();
            }

            int number = this.findId(text);
            if (number != 0) {
                this.mMap.put(number, text);
                this.addRscID(number);
            } else {
                StringBuilder builder = new StringBuilder();
                builder.append("Could not find id of \"");
                builder.append(text);
                builder.append("\"");
                w0.f("ConstraintHelper", builder.toString());
            }
        }
    }

    private void addRscID(int number) {
        if (number != this.getId()) {
            int mCount = this.mCount;
            int[] mIds = this.mIds;
            if (mCount + 1 > mIds.length) {
                this.mIds = Arrays.copyOf(mIds, mIds.length * 2);
            }

            mIds = this.mIds;
            mCount = this.mCount;
            mIds[mCount] = number;
            this.mCount = mCount + 1;
        }
    }

    private void addTag(String text) {
        if (text != null && text.length() != 0) {
            if (this.myContext == null) {
                return;
            }

            String text2 = text.trim();
            ConstraintLayout constraintLayout;
            if (this.getParent() instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout)this.getParent();
            } else {
                constraintLayout = null;
            }

            if (constraintLayout == null) {
                w0.f("ConstraintHelper", "Parent not a ConstraintLayout");
                return;
            }

            int childCount = constraintLayout.getChildCount();

            for (int index = 0; index < childCount; index++) {
                View childAt = constraintLayout.getChildAt(index);
                LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
                    && text2.equals(((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams)layoutParams).constraintTag)) {
                    if (childAt.getId() == -1) {
                        StringBuilder builder = new StringBuilder();
                        builder.append("to use ConstraintTag view ");
                        builder.append(childAt.getClass().getSimpleName());
                        builder.append(" must have an ID");
                        w0.f("ConstraintHelper", builder.toString());
                    } else {
                        this.addRscID(childAt.getId());
                    }
                }
            }
        }
    }

    private int[] convertReferenceString(View view, String text) {
        String[] strings = text.split(",");
        view.getContext();
        int[] indices = new int[strings.length];
        int number = 0;
        int number2 = 0;

        while (number < strings.length) {
            int number3 = this.findId(strings[number].trim());
            int number4 = number2;
            if (number3 != 0) {
                indices[number2] = number3;
                number4 = number2 + 1;
            }

            number++;
            number2 = number4;
        }

        int[] indices2 = indices;
        if (number2 != strings.length) {
            indices2 = Arrays.copyOf(indices, number2);
        }

        return indices2;
    }

    private int findId(ConstraintLayout constraintLayout, String text) {
        if (text != null && constraintLayout != null) {
            Resources resources = this.myContext.getResources();
            if (resources == null) {
                return 0;
            }

            int childCount = constraintLayout.getChildCount();

            for (int index = 0; index < childCount; index++) {
                View childAt = constraintLayout.getChildAt(index);
                if (childAt.getId() != -1) {
                    String resourceEntryName;
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (NotFoundException notFoundException) {
                        resourceEntryName = null;
                    }

                    if (text.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }

        return 0;
    }

    private int findId(String text) {
        ConstraintLayout constraintLayout;
        if (this.getParent() instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout)this.getParent();
        } else {
            constraintLayout = null;
        }

        boolean flag = this.isInEditMode();
        int resources = 0;
        int field = resources;
        if (flag) {
            field = resources;
            if (constraintLayout != null) {
                Object designInformation = constraintLayout.getDesignInformation(0, text);
                field = resources;
                if (designInformation instanceof Integer) {
                    field = (Integer)designInformation;
                }
            }
        }

        resources = field;
        if (field == 0) {
            resources = field;
            if (constraintLayout != null) {
                resources = this.findId(constraintLayout, text);
            }
        }

        field = resources;
        if (resources == 0) {
            try {
                field = id.class.getField(text).getInt(null);
            } catch (Exception error) {
                field = resources;
            }
        }

        resources = field;
        if (field == 0) {
            resources = this.myContext.getResources().getIdentifier(text, "id", this.myContext.getPackageName());
        }

        return resources;
    }

    public void addView(View view) {
        if (view != this) {
            if (view.getId() == -1) {
                w0.d("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
            } else if (view.getParent() == null) {
                w0.d("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
            } else {
                this.mReferenceIds = null;
                this.addRscID(view.getId());
                this.requestLayout();
            }
        }
    }

    public void applyLayoutFeatures() {
        ViewParent parent = this.getParent();
        if (parent != null && parent instanceof ConstraintLayout) {
            this.applyLayoutFeatures((ConstraintLayout)parent);
        }
    }

    public void applyLayoutFeatures(ConstraintLayout constraintLayout) {
        int visibility = this.getVisibility();
        float elevation = this.getElevation();

        for (int index = 0; index < this.mCount; index++) {
            View viewById = constraintLayout.getViewById(this.mIds[index]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0F) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void applyLayoutFeaturesInConstraintSet(ConstraintLayout constraintLayout) {
    }

    public boolean containsId(int number) {
        int[] mIds = this.mIds;
        int number2 = mIds.length;
        boolean flag = false;
        int number3 = 0;

        boolean flag2;
        while (true) {
            flag2 = flag;
            if (number3 >= number2) {
                break;
            }

            if (mIds[number3] == number) {
                flag2 = true;
                break;
            }

            number3++;
        }

        return flag2;
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.mIds, this.mCount);
    }

    public View[] getViews(ConstraintLayout constraintLayout) {
        View[] mViews = this.mViews;
        if (mViews == null || mViews.length != this.mCount) {
            this.mViews = new View[this.mCount];
        }

        for (int index = 0; index < this.mCount; index++) {
            int number = this.mIds[index];
            this.mViews[index] = constraintLayout.getViewById(number);
        }

        return this.mViews;
    }

    public int indexFromId(int number) {
        int[] mIds = this.mIds;
        int number2 = mIds.length;
        int number3 = -1;

        for (int index = 0; index < number2; index++) {
            int number4 = mIds[index];
            number3++;
            if (number4 == number) {
                return number3;
            }
        }

        return number3;
    }

    public void init(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray context = this.getContext().obtainStyledAttributes(attributeSet, styleable.ConstraintLayout_Layout);
            int indexCount = context.getIndexCount();

            for (int index = 0; index < indexCount; index++) {
                int index2 = context.getIndex(index);
                if (index2 == styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = context.getString(index2);
                    this.mReferenceIds = string;
                    this.setIds(string);
                } else if (index2 == styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = context.getString(index2);
                    this.mReferenceTags = string2;
                    this.setReferenceTags(string2);
                }
            }

            context.recycle();
        }
    }

    public void loadParameters(ConstraintSet$Constraint constraint, HelperWidget helperWidget, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams, SparseArray sparseArray) {
        ConstraintSet$Layout layout = constraint.layout;
        int[] indices = layout.mReferenceIds;
        if (indices != null) {
            this.setReferencedIds(indices);
        } else {
            String text = layout.mReferenceIdString;
            if (text != null && text.length() > 0) {
                ConstraintSet$Layout layout2 = constraint.layout;
                layout2.mReferenceIds = this.convertReferenceString(this, layout2.mReferenceIdString);
            }
        }

        helperWidget.removeAllIds();
        if (constraint.layout.mReferenceIds != null) {
            int number = 0;

            while (true) {
                int[] indices2 = constraint.layout.mReferenceIds;
                if (number >= indices2.length) {
                    break;
                }

                ConstraintWidget constraintWidget = (ConstraintWidget)sparseArray.get(indices2[number]);
                if (constraintWidget != null) {
                    helperWidget.add(constraintWidget);
                }

                number++;
            }
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String mReferenceIds = this.mReferenceIds;
        if (mReferenceIds != null) {
            this.setIds(mReferenceIds);
        }

        mReferenceIds = this.mReferenceTags;
        if (mReferenceIds != null) {
            this.setReferenceTags(mReferenceIds);
        }
    }

    public void onDraw(Canvas canvas) {
    }

    public void onMeasure(int number, int number2) {
        if (this.mUseViewMeasure) {
            super.onMeasure(number, number2);
        } else {
            this.setMeasuredDimension(0, 0);
        }
    }

    public int removeView(View view) {
        int id = view.getId();
        int mCount = -1;
        if (id == -1) {
            return -1;
        } else {
            this.mReferenceIds = null;
            int number = 0;

            int number2;
            label28:
            while (true) {
                number2 = mCount;
                if (number >= this.mCount) {
                    break;
                }

                if (this.mIds[number] == id) {
                    number2 = number;

                    while (true) {
                        mCount = this.mCount;
                        if (number2 >= mCount - 1) {
                            this.mIds[mCount - 1] = 0;
                            this.mCount = mCount - 1;
                            number2 = number;
                            break label28;
                        }

                        int[] mIds = this.mIds;
                        mCount = number2 + 1;
                        mIds[number2] = mIds[mCount];
                        number2 = mCount;
                    }
                }

                number++;
            }

            this.requestLayout();
            return number2;
        }
    }

    public void resolveRtl(ConstraintWidget constraintWidget, boolean flag) {
    }

    public void setIds(String mReferenceIds) {
        this.mReferenceIds = mReferenceIds;
        if (mReferenceIds != null) {
            int number = 0;
            this.mCount = 0;

            while (true) {
                int number2 = mReferenceIds.indexOf(44, number);
                if (number2 == -1) {
                    this.addID(mReferenceIds.substring(number));
                    return;
                }

                this.addID(mReferenceIds.substring(number, number2));
                number = number2 + 1;
            }
        }
    }

    public void setReferenceTags(String mReferenceTags) {
        this.mReferenceTags = mReferenceTags;
        if (mReferenceTags != null) {
            int number = 0;
            this.mCount = 0;

            while (true) {
                int number2 = mReferenceTags.indexOf(44, number);
                if (number2 == -1) {
                    this.addTag(mReferenceTags.substring(number));
                    return;
                }

                this.addTag(mReferenceTags.substring(number, number2));
                number = number2 + 1;
            }
        }
    }

    public void setReferencedIds(int[] indices) {
        this.mReferenceIds = null;
        int number = 0;

        for (this.mCount = 0; number < indices.length; number++) {
            this.addRscID(indices[number]);
        }
    }

    public void setTag(int number, Object value) {
        super.setTag(number, value);
        if (value == null && this.mReferenceIds == null) {
            this.addRscID(number);
        }
    }

    public void updatePostConstraints(ConstraintLayout constraintLayout) {
    }

    public void updatePostLayout(ConstraintLayout constraintLayout) {
    }

    public void updatePostMeasure(ConstraintLayout constraintLayout) {
    }

    public void updatePreDraw(ConstraintLayout constraintLayout) {
    }

    public void updatePreLayout(ConstraintWidgetContainer constraintWidgetContainer, Helper helper, SparseArray sparseArray) {
        helper.removeAllIds();

        for (int index = 0; index < this.mCount; index++) {
            helper.add((ConstraintWidget)sparseArray.get(this.mIds[index]));
        }
    }

    public void updatePreLayout(ConstraintLayout constraintLayout) {
        if (this.isInEditMode()) {
            this.setIds(this.mReferenceIds);
        }

        Helper mHelperWidget = this.mHelperWidget;
        if (mHelperWidget != null) {
            mHelperWidget.removeAllIds();

            for (int index = 0; index < this.mCount; index++) {
                int number = this.mIds[index];
                View viewById = constraintLayout.getViewById(number);
                View viewById2 = viewById;
                if (viewById == null) {
                    String text = (String)this.mMap.get(number);
                    number = this.findId(constraintLayout, text);
                    viewById2 = viewById;
                    if (number != 0) {
                        this.mIds[index] = number;
                        this.mMap.put(number, text);
                        viewById2 = constraintLayout.getViewById(number);
                    }
                }

                if (viewById2 != null) {
                    this.mHelperWidget.add(constraintLayout.getViewWidget(viewById2));
                }
            }

            this.mHelperWidget.updateConstraints(constraintLayout.mLayoutWidget);
        }
    }

    public void validateParams() {
        if (this.mHelperWidget != null) {
            LayoutParams layoutParams = this.getLayoutParams();
            if (layoutParams instanceof androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) {
                ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams)layoutParams).widget = (ConstraintWidget)this.mHelperWidget;
            }
        }
    }
}
