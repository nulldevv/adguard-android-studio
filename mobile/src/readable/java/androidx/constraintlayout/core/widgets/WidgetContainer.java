package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import java.util.ArrayList;

public class WidgetContainer extends ConstraintWidget {
    public ArrayList mChildren = new ArrayList();

    public WidgetContainer() {
    }

    public WidgetContainer(int number, int number2) {
        super(number, number2);
    }

    public WidgetContainer(int number, int number2, int number3, int number4) {
        super(number, number2, number3, number4);
    }

    public void add(ConstraintWidget constraintWidget) {
        this.mChildren.add(constraintWidget);
        if (constraintWidget.getParent() != null) {
            ((WidgetContainer)constraintWidget.getParent()).remove(constraintWidget);
        }

        constraintWidget.setParent(this);
    }

    public void add(ConstraintWidget... value) {
        int number = value.length;

        for (int index = 0; index < number; index++) {
            this.add(value[index]);
        }
    }

    public ArrayList getChildren() {
        return this.mChildren;
    }

    public ConstraintWidgetContainer getRootConstraintContainer() {
        ConstraintWidget parent = this.getParent();
        ConstraintWidgetContainer constraintWidgetContainer;
        if (this instanceof ConstraintWidgetContainer) {
            constraintWidgetContainer = (ConstraintWidgetContainer)this;
        } else {
            constraintWidgetContainer = null;
        }

        while (parent != null) {
            ConstraintWidget parent2 = parent.getParent();
            if (parent instanceof ConstraintWidgetContainer) {
                constraintWidgetContainer = (ConstraintWidgetContainer)parent;
            }

            parent = parent2;
        }

        return constraintWidgetContainer;
    }

    public void layout() {
        ArrayList mChildren = this.mChildren;
        if (mChildren != null) {
            int number = mChildren.size();

            for (int index = 0; index < number; index++) {
                ConstraintWidget constraintWidget = (ConstraintWidget)this.mChildren.get(index);
                if (constraintWidget instanceof WidgetContainer) {
                    ((WidgetContainer)constraintWidget).layout();
                }
            }
        }
    }

    public void remove(ConstraintWidget constraintWidget) {
        this.mChildren.remove(constraintWidget);
        constraintWidget.reset();
    }

    public void removeAllChildren() {
        this.mChildren.clear();
    }

    public void reset() {
        this.mChildren.clear();
        super.reset();
    }

    public void resetSolverVariables(Cache cache) {
        super.resetSolverVariables(cache);
        int number = this.mChildren.size();

        for (int index = 0; index < number; index++) {
            ((ConstraintWidget)this.mChildren.get(index)).resetSolverVariables(cache);
        }
    }

    public void setOffset(int number, int number2) {
        super.setOffset(number, number2);
        number2 = this.mChildren.size();

        for (int index = 0; index < number2; index++) {
            ((ConstraintWidget)this.mChildren.get(index)).setOffset(this.getRootX(), this.getRootY());
        }
    }
}
