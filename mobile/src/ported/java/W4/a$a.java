package W4;

/** ApplyConfigExtensions.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.constraintlayout.widget.ConstraintLayout$LayoutParams e;

    public a$a(androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams) {
        super(1);
        this.e = layoutParams;
    }

    public final void a(float value) {
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams = this.e;
        layoutParams.verticalBias = value;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        float value = number.floatValue();
        this.a(value);
        e7.E item = e7.E.a;
        return item;
    }
}
