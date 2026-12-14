package androidx.constraintlayout.core.state;

/** Reference.java */
public interface Reference {
    void apply();

    androidx.constraintlayout.core.widgets.ConstraintWidget getConstraintWidget();

    androidx.constraintlayout.core.state.helpers.Facade getFacade();

    Object getKey();

    void setConstraintWidget(androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget);

    void setKey(Object object);
}
