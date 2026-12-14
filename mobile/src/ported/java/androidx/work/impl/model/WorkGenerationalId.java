package androidx.work.impl.model;

/** WorkSpec.kt */
public final class WorkGenerationalId {
    private final int generation;
    private final String workSpecId;

    public WorkGenerationalId(String workSpecId, int value) {
        kotlin.jvm.internal.p.g((Object) workSpecId, "workSpecId");
        this.workSpecId = workSpecId;
        this.generation = value;
    }

    public static androidx.work.impl.model.WorkGenerationalId copy$default(androidx.work.impl.model.WorkGenerationalId workGenerationalId, String text, int value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            int value4 = (value2 & 2);
            if (value4 == 0) {
                return workGenerationalId.copy(text, value);
            }
            int value5 = workGenerationalId.generation;
            return workGenerationalId.copy(text, value5);
        }
        String text2 = workGenerationalId.workSpecId;
        int value6 = (value2 & 2);
        if (value6 == 0) {
            return workGenerationalId.copy(text2, value);
        }
        int value7 = workGenerationalId.generation;
        return workGenerationalId.copy(text2, value7);
    }

    public final String component1() {
        return this.workSpecId;
    }

    public final int component2() {
        return this.generation;
    }

    public final androidx.work.impl.model.WorkGenerationalId copy(String workSpecId, int value) {
        kotlin.jvm.internal.p.g((Object) workSpecId, "workSpecId");
        return new androidx.work.impl.model.WorkGenerationalId(workSpecId, value);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.work.impl.model.WorkGenerationalId;
            if (flag) {
                androidx.work.impl.model.WorkGenerationalId workGenerationalId = (androidx.work.impl.model.WorkGenerationalId) object;
                String text = this.workSpecId;
                String text2 = workGenerationalId.workSpecId;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    int value = this.generation;
                    int value2 = workGenerationalId.generation;
                    if (value == value2) {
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

    public final int getGeneration() {
        return this.generation;
    }

    public final String getWorkSpecId() {
        return this.workSpecId;
    }

    public int hashCode() {
        String text = this.workSpecId;
        int value = text.hashCode();
        int value2 = (value * 31);
        int value3 = this.generation;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("WorkGenerationalId(workSpecId=");
        String text = this.workSpecId;
        stringBuilder.append(text);
        stringBuilder.append(", generation=");
        int value = this.generation;
        stringBuilder.append(value);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
