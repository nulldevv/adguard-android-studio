package I7;

/** TypeParameterUpperBoundEraser.kt */
public final class k0$c extends kotlin.jvm.internal.r implements B6.a {
    public final I7.k0 e;

    public k0$c(I7.k0 item) {
        super(0);
        this.e = item;
    }

    public final K7.h a() {
        K7.j item = K7.j.CANNOT_COMPUTE_ERASED_BOUND;
        I7.k0 item2 = this.e;
        String text = item2.toString();
        String[] array = new String[] {text};
        return K7.k.d(item, array);
    }

    public Object invoke() {
        K7.h item = this.a();
        return item;
    }
}
