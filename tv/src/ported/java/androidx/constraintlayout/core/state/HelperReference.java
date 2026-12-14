package androidx.constraintlayout.core.state;

/** HelperReference.java */
public class HelperReference extends androidx.constraintlayout.core.state.ConstraintReference implements androidx.constraintlayout.core.state.helpers.Facade {
    private androidx.constraintlayout.core.widgets.HelperWidget mHelperWidget;
    protected java.util.ArrayList mReferences;
    protected final androidx.constraintlayout.core.state.State mState;
    final androidx.constraintlayout.core.state.State$Helper mType;

    public HelperReference(androidx.constraintlayout.core.state.State state, androidx.constraintlayout.core.state.State$Helper helper) {
        super(state);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.mReferences = arrayList;
        this.mState = state;
        this.mType = helper;
    }

    public androidx.constraintlayout.core.state.HelperReference add(Object[] array) {
        java.util.ArrayList arrayList = this.mReferences;
        java.util.Collections.addAll((java.util.Collection) arrayList, array);
        return this;
    }

    public void apply() {

    }

    public androidx.constraintlayout.core.widgets.ConstraintWidget getConstraintWidget() {
        androidx.constraintlayout.core.widgets.HelperWidget helperWidget = this.getHelperWidget();
        return helperWidget;
    }

    public androidx.constraintlayout.core.widgets.HelperWidget getHelperWidget() {
        return this.mHelperWidget;
    }

    public androidx.constraintlayout.core.state.State$Helper getType() {
        return this.mType;
    }

    public void setHelperWidget(androidx.constraintlayout.core.widgets.HelperWidget helperWidget) {
        this.mHelperWidget = helperWidget;
    }
}
