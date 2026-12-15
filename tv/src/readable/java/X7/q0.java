package X7;

/** JobSupport.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00078\u0010X\u0090\u0004\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078PX\u0090\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\t\u00a8\u0006\u0010"},
    d2 = {"LX7/q0;", "LX7/u0;", "LX7/u;", "LX7/n0;", "parent", "<init>", "(LX7/n0;)V", "", "F0", "()Z", "handlesException", "Z", "M", "handlesException", "O", "onCancelComplete", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public class q0 extends u0 implements u {
    public final boolean handlesException;

    public q0(n0 parent) {
        super(true);
        this.X(parent);
        this.handlesException = this.F0();
    }

    public final boolean F0() {
        r value = this.Q();
        s value2;
        if (value instanceof s) {
            value2 = (s)value;
        } else {
            value2 = null;
        }

        if (value2 != null) {
            u0 value3 = value2.u();
            u0 value4 = value3;
            if (value3 != null) {
                do {
                    if (value4.M()) {
                        return true;
                    }

                    value = value4.Q();
                    s value5;
                    if (value instanceof s) {
                        value5 = (s)value;
                    } else {
                        value5 = null;
                    }

                    if (value5 == null) {
                        break;
                    }

                    value3 = value5.u();
                    value4 = value3;
                } while (value3 != null);
            }
        }

        return false;
    }

    public boolean M() {
        return this.handlesException;
    }

    public boolean O() {
        return true;
    }
}
