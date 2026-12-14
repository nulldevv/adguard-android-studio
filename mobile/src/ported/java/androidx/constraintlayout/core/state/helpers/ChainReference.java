package androidx.constraintlayout.core.state.helpers;

/** ChainReference.java */
public class ChainReference extends androidx.constraintlayout.core.state.HelperReference {
    protected float mBias;
    protected androidx.constraintlayout.core.state.State$Chain mStyle;

    public ChainReference(androidx.constraintlayout.core.state.State state, androidx.constraintlayout.core.state.State$Helper helper) {
        super(state, helper);
        this.mBias = 0.5f;
        androidx.constraintlayout.core.state.State$Chain chain = androidx.constraintlayout.core.state.State$Chain.SPREAD;
        this.mStyle = chain;
    }

    public androidx.constraintlayout.core.state.ConstraintReference bias(float value) {
        androidx.constraintlayout.core.state.helpers.ChainReference chainReference = this.biasTyped(value);
        return chainReference;
    }

    public androidx.constraintlayout.core.state.helpers.ChainReference biasTyped(float value) {
        this.mBias = value;
        return this;
    }

    public float getBias() {
        return this.mBias;
    }

    public androidx.constraintlayout.core.state.State$Chain getStyle() {
        return androidx.constraintlayout.core.state.State$Chain.SPREAD;
    }

    public androidx.constraintlayout.core.state.helpers.ChainReference style(androidx.constraintlayout.core.state.State$Chain chain) {
        this.mStyle = chain;
        return this;
    }
}
