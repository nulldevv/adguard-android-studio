package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline$1;
import java.util.HashMap;

public class Guideline extends ConstraintWidget {
    public static final int HORIZONTAL = 0;
    public static final int RELATIVE_BEGIN = 1;
    public static final int RELATIVE_END = 2;
    public static final int RELATIVE_PERCENT = 0;
    public static final int RELATIVE_UNKNOWN = -1;
    public static final int VERTICAL = 1;
    private ConstraintAnchor mAnchor = this.mTop;
    private int mMinimumPosition = 0;
    private int mOrientation = 0;
    protected int mRelativeBegin = -1;
    protected int mRelativeEnd = -1;
    protected float mRelativePercent = -1.0f;
    private boolean resolved;

    public Guideline() {
        this.mAnchors.clear();
        this.mAnchors.add(this.mAnchor);
        int n2 = this.mListAnchors.length;
        for (int i3 = 0; i3 < n2; ++i3) {
            this.mListAnchors[i3] = this.mAnchor;
        }
    }

    public void addToSolver(LinearSystem linearSystem, boolean bl) {
        Object object = (ConstraintWidgetContainer)this.getParent();
        if (object == null) {
            return;
        }
        ConstraintAnchor constraintAnchor = ((ConstraintWidget)object).getAnchor(ConstraintAnchor$Type.LEFT);
        Object object2 = ((ConstraintWidget)object).getAnchor(ConstraintAnchor$Type.RIGHT);
        ConstraintWidget constraintWidget = this.mParent;
        boolean bl2 = true;
        boolean bl3 = constraintWidget != null && constraintWidget.mListDimensionBehaviors[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (this.mOrientation == 0) {
            constraintAnchor = ((ConstraintWidget)object).getAnchor(ConstraintAnchor$Type.TOP);
            object2 = ((ConstraintWidget)object).getAnchor(ConstraintAnchor$Type.BOTTOM);
            object = this.mParent;
            bl3 = object != null && ((ConstraintWidget)object).mListDimensionBehaviors[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT ? bl2 : false;
        }
        if (this.resolved && this.mAnchor.hasFinalValue()) {
            object = linearSystem.createObjectVariable(this.mAnchor);
            linearSystem.addEquality((SolverVariable)object, this.mAnchor.getFinalValue());
            if (this.mRelativeBegin != -1) {
                if (bl3) {
                    linearSystem.addGreaterThan(linearSystem.createObjectVariable(object2), (SolverVariable)object, 0, 5);
                }
            } else if (this.mRelativeEnd != -1 && bl3) {
                object2 = linearSystem.createObjectVariable(object2);
                linearSystem.addGreaterThan((SolverVariable)object, linearSystem.createObjectVariable(constraintAnchor), 0, 5);
                linearSystem.addGreaterThan((SolverVariable)object2, (SolverVariable)object, 0, 5);
            }
            this.resolved = false;
            return;
        }
        if (this.mRelativeBegin != -1) {
            object = linearSystem.createObjectVariable(this.mAnchor);
            linearSystem.addEquality((SolverVariable)object, linearSystem.createObjectVariable(constraintAnchor), this.mRelativeBegin, 8);
            if (bl3) {
                linearSystem.addGreaterThan(linearSystem.createObjectVariable(object2), (SolverVariable)object, 0, 5);
            }
        } else if (this.mRelativeEnd != -1) {
            object = linearSystem.createObjectVariable(this.mAnchor);
            object2 = linearSystem.createObjectVariable(object2);
            linearSystem.addEquality((SolverVariable)object, (SolverVariable)object2, -this.mRelativeEnd, 8);
            if (bl3) {
                linearSystem.addGreaterThan((SolverVariable)object, linearSystem.createObjectVariable(constraintAnchor), 0, 5);
                linearSystem.addGreaterThan((SolverVariable)object2, (SolverVariable)object, 0, 5);
            }
        } else if (this.mRelativePercent != -1.0f) {
            linearSystem.addConstraint(LinearSystem.createRowDimensionPercent(linearSystem, linearSystem.createObjectVariable(this.mAnchor), linearSystem.createObjectVariable(object2), this.mRelativePercent));
        }
    }

    public boolean allowedInBarrier() {
        return true;
    }

    public void copy(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.copy(constraintWidget, hashMap);
        constraintWidget = (Guideline)constraintWidget;
        this.mRelativePercent = ((Guideline)constraintWidget).mRelativePercent;
        this.mRelativeBegin = ((Guideline)constraintWidget).mRelativeBegin;
        this.mRelativeEnd = ((Guideline)constraintWidget).mRelativeEnd;
        this.setOrientation(((Guideline)constraintWidget).mOrientation);
    }

    public void cyclePosition() {
        if (this.mRelativeBegin != -1) {
            this.inferRelativePercentPosition();
        } else if (this.mRelativePercent != -1.0f) {
            this.inferRelativeEndPosition();
        } else if (this.mRelativeEnd != -1) {
            this.inferRelativeBeginPosition();
        }
    }

    public ConstraintAnchor getAnchor() {
        return this.mAnchor;
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor$Type constraintAnchor$Type) {
        int n2 = Guideline$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[constraintAnchor$Type.ordinal()];
        if (n2 != 1 && n2 != 2 ? (n2 == 3 || n2 == 4) && this.mOrientation == 0 : this.mOrientation == 1) {
            return this.mAnchor;
        }
        return null;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getRelativeBegin() {
        return this.mRelativeBegin;
    }

    public int getRelativeBehaviour() {
        if (this.mRelativePercent != -1.0f) {
            return 0;
        }
        if (this.mRelativeBegin != -1) {
            return 1;
        }
        if (this.mRelativeEnd != -1) {
            return 2;
        }
        return -1;
    }

    public int getRelativeEnd() {
        return this.mRelativeEnd;
    }

    public float getRelativePercent() {
        return this.mRelativePercent;
    }

    public String getType() {
        return "Guideline";
    }

    public void inferRelativeBeginPosition() {
        int n2 = this.getX();
        if (this.mOrientation == 0) {
            n2 = this.getY();
        }
        this.setGuideBegin(n2);
    }

    public void inferRelativeEndPosition() {
        int n2 = this.getParent().getWidth() - this.getX();
        if (this.mOrientation == 0) {
            n2 = this.getParent().getHeight() - this.getY();
        }
        this.setGuideEnd(n2);
    }

    public void inferRelativePercentPosition() {
        float f3 = (float)this.getX() / (float)this.getParent().getWidth();
        if (this.mOrientation == 0) {
            f3 = (float)this.getY() / (float)this.getParent().getHeight();
        }
        this.setGuidePercent(f3);
    }

    public boolean isPercent() {
        boolean bl = this.mRelativePercent != -1.0f && this.mRelativeBegin == -1 && this.mRelativeEnd == -1;
        return bl;
    }

    public boolean isResolvedHorizontally() {
        return this.resolved;
    }

    public boolean isResolvedVertically() {
        return this.resolved;
    }

    public void setFinalValue(int n2) {
        this.mAnchor.setFinalValue(n2);
        this.resolved = true;
    }

    public void setGuideBegin(int n2) {
        if (n2 > -1) {
            this.mRelativePercent = -1.0f;
            this.mRelativeBegin = n2;
            this.mRelativeEnd = -1;
        }
    }

    public void setGuideEnd(int n2) {
        if (n2 > -1) {
            this.mRelativePercent = -1.0f;
            this.mRelativeBegin = -1;
            this.mRelativeEnd = n2;
        }
    }

    public void setGuidePercent(float f3) {
        if (f3 > -1.0f) {
            this.mRelativePercent = f3;
            this.mRelativeBegin = -1;
            this.mRelativeEnd = -1;
        }
    }

    public void setGuidePercent(int n2) {
        this.setGuidePercent((float)n2 / 100.0f);
    }

    public void setMinimumPosition(int n2) {
        this.mMinimumPosition = n2;
    }

    public void setOrientation(int n2) {
        if (this.mOrientation == n2) {
            return;
        }
        this.mOrientation = n2;
        this.mAnchors.clear();
        this.mAnchor = this.mOrientation == 1 ? this.mLeft : this.mTop;
        this.mAnchors.add(this.mAnchor);
        int n3 = this.mListAnchors.length;
        for (n2 = 0; n2 < n3; ++n2) {
            this.mListAnchors[n2] = this.mAnchor;
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean bl) {
        if (this.getParent() == null) {
            return;
        }
        int n2 = linearSystem.getObjectVariableValue(this.mAnchor);
        if (this.mOrientation == 1) {
            this.setX(n2);
            this.setY(0);
            this.setHeight(this.getParent().getHeight());
            this.setWidth(0);
        } else {
            this.setX(0);
            this.setY(n2);
            this.setWidth(this.getParent().getWidth());
            this.setHeight(0);
        }
    }
}
