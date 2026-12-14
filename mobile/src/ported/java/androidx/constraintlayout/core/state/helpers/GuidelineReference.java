package androidx.constraintlayout.core.state.helpers;

/** GuidelineReference.java */
public class GuidelineReference implements androidx.constraintlayout.core.state.helpers.Facade, androidx.constraintlayout.core.state.Reference {
    private Object key;
    private int mEnd;
    private androidx.constraintlayout.core.widgets.Guideline mGuidelineWidget;
    private int mOrientation;
    private float mPercent;
    private int mStart;
    final androidx.constraintlayout.core.state.State mState;

    public GuidelineReference(androidx.constraintlayout.core.state.State state) {
        this.mStart = -1;
        this.mEnd = -1;
        this.mPercent = 0.0f;
        this.mState = state;
    }

    public void apply() {
        androidx.constraintlayout.core.widgets.Guideline guideline = this.mGuidelineWidget;
        int value = this.mOrientation;
        guideline.setOrientation(value);
        int value2 = this.mStart;
        if (value2 == -1) {
            int value3 = this.mEnd;
            if (value3 == -1) {
                androidx.constraintlayout.core.widgets.Guideline guideline2 = this.mGuidelineWidget;
                float value4 = this.mPercent;
                guideline2.setGuidePercent(value4);
                return;
            }
            androidx.constraintlayout.core.widgets.Guideline guideline3 = this.mGuidelineWidget;
            guideline3.setGuideEnd(value3);
            return;
        }
        androidx.constraintlayout.core.widgets.Guideline guideline4 = this.mGuidelineWidget;
        guideline4.setGuideBegin(value2);
    }

    public androidx.constraintlayout.core.state.helpers.GuidelineReference end(Object object) {
        this.mStart = -1;
        androidx.constraintlayout.core.state.State state = this.mState;
        int value = state.convertDimension(object);
        this.mEnd = value;
        this.mPercent = 0.0f;
        return this;
    }

    public androidx.constraintlayout.core.widgets.ConstraintWidget getConstraintWidget() {
        androidx.constraintlayout.core.widgets.Guideline guideline = this.mGuidelineWidget;
        if (guideline != null) {
            androidx.constraintlayout.core.widgets.Guideline guideline2 = this.mGuidelineWidget;
            return guideline2;
        }
        androidx.constraintlayout.core.widgets.Guideline guideline3 = new androidx.constraintlayout.core.widgets.Guideline();
        this.mGuidelineWidget = guideline3;
        androidx.constraintlayout.core.widgets.Guideline guideline4 = this.mGuidelineWidget;
        return guideline4;
    }

    public androidx.constraintlayout.core.state.helpers.Facade getFacade() {
        return null;
    }

    public Object getKey() {
        return this.key;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public androidx.constraintlayout.core.state.helpers.GuidelineReference percent(float value) {
        this.mStart = -1;
        this.mEnd = -1;
        this.mPercent = value;
        return this;
    }

    public void setConstraintWidget(androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget) {
        boolean flag = constraintWidget instanceof androidx.constraintlayout.core.widgets.Guideline;
        if (!flag) {
            this.mGuidelineWidget = null;
            return;
        }
        androidx.constraintlayout.core.widgets.Guideline guideline = (androidx.constraintlayout.core.widgets.Guideline) constraintWidget;
        this.mGuidelineWidget = guideline;
    }

    public void setKey(Object object) {
        this.key = object;
    }

    public void setOrientation(int value) {
        this.mOrientation = value;
    }

    public androidx.constraintlayout.core.state.helpers.GuidelineReference start(Object object) {
        androidx.constraintlayout.core.state.State state = this.mState;
        int value = state.convertDimension(object);
        this.mStart = value;
        this.mEnd = -1;
        this.mPercent = 0.0f;
        return this;
    }
}
