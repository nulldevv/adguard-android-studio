package I7;

import B7.h;
import java.util.List;
import kotlin.jvm.internal.p;

/** KotlinType.kt */
public abstract class y0 extends G {
    public y0() {
        super(null);
    }

    public List H0() {
        return this.N0().H0();
    }

    public d0 I0() {
        return this.N0().I0();
    }

    public h0 J0() {
        return this.N0().J0();
    }

    public boolean K0() {
        return this.N0().K0();
    }

    public final w0 M0() {
        G value = this.N0();

        while (value instanceof y0) {
            value = ((y0)value).N0();
        }

        p.d(value, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (w0)value;
    }

    public abstract G N0();

    public boolean O0() {
        return true;
    }

    public h o() {
        return this.N0().o();
    }

    public String toString() {
        String text;
        if (this.O0()) {
            text = this.N0().toString();
        } else {
            text = "<Not computed yet>";
        }

        return text;
    }
}
