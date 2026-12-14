package T3;

/** ApplyConfigExtensions.kt */
public final class a$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final androidx.constraintlayout.widget.ConstraintLayout$LayoutParams e;

    public a$d(androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams) {
        super(1);
        this.e = layoutParams;
    }

    public final void a(int value) {
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams = this.e;
        layoutParams.bottomToTop = value;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        this.a(value);
        m6.E item = m6.E.a;
        return item;
    }
}
