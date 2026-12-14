package androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt */
public final class ConstraintsState$ConstraintsNotMet extends androidx.work.impl.constraints.ConstraintsState {
    private final int reason;

    public ConstraintsState$ConstraintsNotMet(int value) {
        super((kotlin.jvm.internal.h) null);
        this.reason = value;
    }

    public static androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet copy$default(androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet constraintsNotMet, int value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            return constraintsNotMet.copy(value);
        }
        int value4 = constraintsNotMet.reason;
        return constraintsNotMet.copy(value4);
    }

    public final int component1() {
        return this.reason;
    }

    public final androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet copy(int value) {
        return new androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet(value);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet;
            if (flag) {
                androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet constraintsNotMet = (androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet) object;
                int value = this.reason;
                int value2 = constraintsNotMet.reason;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int getReason() {
        return this.reason;
    }

    public int hashCode() {
        int value = this.reason;
        return Integer.hashCode(value);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ConstraintsNotMet(reason=");
        int value = this.reason;
        stringBuilder.append(value);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
