package A8;

/** TypeParameterUpperBoundEraser.kt */
public final class k0$c extends kotlin.jvm.internal.r implements t7.a {
    public final A8.k0 e;

    public k0$c(A8.k0 item) {
        super(0);
        this.e = item;
    }

    public final C8.h a() {
        C8.j item = C8.j.CANNOT_COMPUTE_ERASED_BOUND;
        A8.k0 item2 = this.e;
        String text = item2.toString();
        String[] array = new String[] {text};
        return C8.k.d(item, array);
    }

    public Object invoke() {
        C8.h item = this.a();
        return item;
    }
}
