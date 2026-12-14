package androidx.work.impl.model;

/** SystemIdInfo.kt */
public final class SystemIdInfo {
    private final int generation;
    public final int systemId;
    public final String workSpecId;

    public SystemIdInfo(String workSpecId, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        this.workSpecId = workSpecId;
        this.generation = value;
        this.systemId = value2;
    }

    public static androidx.work.impl.model.SystemIdInfo copy$default(androidx.work.impl.model.SystemIdInfo systemIdInfo, String text, int value, int value2, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 2);
            if (value5 == 0) {
                int value6 = (value3 & 4);
                if (value6 == 0) {
                    return systemIdInfo.copy(text, value, value2);
                }
                int value7 = systemIdInfo.systemId;
                return systemIdInfo.copy(text, value, value7);
            }
            int value8 = systemIdInfo.generation;
            int value9 = (value3 & 4);
            if (value9 == 0) {
                return systemIdInfo.copy(text, value8, value2);
            }
            int value10 = systemIdInfo.systemId;
            return systemIdInfo.copy(text, value8, value10);
        }
        String text2 = systemIdInfo.workSpecId;
        int value11 = (value3 & 2);
        if (value11 == 0) {
            int value12 = (value3 & 4);
            if (value12 == 0) {
                return systemIdInfo.copy(text2, value, value2);
            }
            int value13 = systemIdInfo.systemId;
            return systemIdInfo.copy(text2, value, value13);
        }
        int value14 = systemIdInfo.generation;
        int value15 = (value3 & 4);
        if (value15 == 0) {
            return systemIdInfo.copy(text2, value14, value2);
        }
        int value16 = systemIdInfo.systemId;
        return systemIdInfo.copy(text2, value14, value16);
    }

    public final String component1() {
        return this.workSpecId;
    }

    public final int component2() {
        return this.generation;
    }

    public final int component3() {
        return this.systemId;
    }

    public final androidx.work.impl.model.SystemIdInfo copy(String workSpecId, int value, int value2) {
        kotlin.jvm.internal.p.f((Object) workSpecId, "workSpecId");
        return new androidx.work.impl.model.SystemIdInfo(workSpecId, value, value2);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.work.impl.model.SystemIdInfo;
            if (flag) {
                androidx.work.impl.model.SystemIdInfo systemIdInfo = (androidx.work.impl.model.SystemIdInfo) object;
                String text = this.workSpecId;
                String text2 = systemIdInfo.workSpecId;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    int value = this.generation;
                    int value2 = systemIdInfo.generation;
                    if (value == value2) {
                        int value3 = this.systemId;
                        int value4 = systemIdInfo.systemId;
                        if (value3 == value4) {
                            return true;
                        }
                        return false;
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

    public int hashCode() {
        String text = this.workSpecId;
        int value = text.hashCode();
        int value2 = (value * 31);
        int value3 = this.generation;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        int value7 = this.systemId;
        int value8 = Integer.hashCode(value7);
        return (value6 + value8);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SystemIdInfo(workSpecId=");
        String text = this.workSpecId;
        stringBuilder.append(text);
        stringBuilder.append(", generation=");
        int value = this.generation;
        stringBuilder.append(value);
        stringBuilder.append(", systemId=");
        int value2 = this.systemId;
        stringBuilder.append(value2);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
