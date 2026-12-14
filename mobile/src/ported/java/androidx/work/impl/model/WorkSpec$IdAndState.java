package androidx.work.impl.model;

/** WorkSpec.kt */
public final class WorkSpec$IdAndState {
    public String id;
    public androidx.work.WorkInfo$State state;

    public WorkSpec$IdAndState(String id, androidx.work.WorkInfo$State state) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        kotlin.jvm.internal.p.g((Object) state, "state");
        this.id = id;
        this.state = state;
    }

    public static androidx.work.impl.model.WorkSpec$IdAndState copy$default(androidx.work.impl.model.WorkSpec$IdAndState idAndState, String text, androidx.work.WorkInfo$State state, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return idAndState.copy(text, state);
            }
            androidx.work.WorkInfo$State state2 = idAndState.state;
            return idAndState.copy(text, state2);
        }
        String text2 = idAndState.id;
        int value4 = (value & 2);
        if (value4 == 0) {
            return idAndState.copy(text2, state);
        }
        androidx.work.WorkInfo$State state3 = idAndState.state;
        return idAndState.copy(text2, state3);
    }

    public final String component1() {
        return this.id;
    }

    public final androidx.work.WorkInfo$State component2() {
        return this.state;
    }

    public final androidx.work.impl.model.WorkSpec$IdAndState copy(String id, androidx.work.WorkInfo$State state) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        kotlin.jvm.internal.p.g((Object) state, "state");
        return new androidx.work.impl.model.WorkSpec$IdAndState(id, state);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.work.impl.model.WorkSpec$IdAndState;
            if (flag) {
                androidx.work.impl.model.WorkSpec$IdAndState idAndState = (androidx.work.impl.model.WorkSpec$IdAndState) object;
                String text = this.id;
                String text2 = idAndState.id;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    androidx.work.WorkInfo$State state2 = this.state;
                    androidx.work.WorkInfo$State state3 = idAndState.state;
                    if (state2 == state3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.id;
        int value = text.hashCode();
        int value2 = (value * 31);
        androidx.work.WorkInfo$State state2 = this.state;
        int value3 = state2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IdAndState(id=");
        String text = this.id;
        stringBuilder.append(text);
        stringBuilder.append(", state=");
        androidx.work.WorkInfo$State state2 = this.state;
        stringBuilder.append((Object) state2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
