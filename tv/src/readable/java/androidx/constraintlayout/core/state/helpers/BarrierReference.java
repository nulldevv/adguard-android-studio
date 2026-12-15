package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.state.State$Direction;
import androidx.constraintlayout.core.state.State$Helper;
import androidx.constraintlayout.core.state.helpers.BarrierReference$1;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.HelperWidget;

public class BarrierReference extends HelperReference {
    private Barrier mBarrierWidget;
    private State$Direction mDirection;
    private int mMargin;

    public BarrierReference(State state) {
        super(state, State$Helper.BARRIER);
    }

    public void apply() {
        this.getHelperWidget();
        int n2 = BarrierReference$1.$SwitchMap$androidx$constraintlayout$core$state$State$Direction[this.mDirection.ordinal()];
        int n3 = 3;
        if (n2 != 3 && n2 != 4) {
            if (n2 != 5) {
                if (n2 != 6) {
                    n3 = 0;
                }
            } else {
                n3 = 2;
            }
        } else {
            n3 = 1;
        }
        this.mBarrierWidget.setBarrierType(n3);
        this.mBarrierWidget.setMargin(this.mMargin);
    }

    public HelperWidget getHelperWidget() {
        if (this.mBarrierWidget == null) {
            this.mBarrierWidget = new Barrier();
        }
        return this.mBarrierWidget;
    }

    public ConstraintReference margin(int n2) {
        this.mMargin = n2;
        return this;
    }

    public ConstraintReference margin(Object object) {
        this.margin(this.mState.convertDimension(object));
        return this;
    }

    public void setBarrierDirection(State$Direction state$Direction) {
        this.mDirection = state$Direction;
    }
}
