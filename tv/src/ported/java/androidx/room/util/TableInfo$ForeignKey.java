package androidx.room.util;

/** TableInfo.kt */
public final class TableInfo$ForeignKey {
    public final java.util.List columnNames;
    public final String onDelete;
    public final String onUpdate;
    public final java.util.List referenceColumnNames;
    public final String referenceTable;

    public TableInfo$ForeignKey(String referenceTable, String onDelete, String onUpdate, java.util.List columnNames, java.util.List referenceColumnNames) {
        kotlin.jvm.internal.p.f((Object) referenceTable, "referenceTable");
        kotlin.jvm.internal.p.f((Object) onDelete, "onDelete");
        kotlin.jvm.internal.p.f((Object) onUpdate, "onUpdate");
        kotlin.jvm.internal.p.f((Object) columnNames, "columnNames");
        kotlin.jvm.internal.p.f((Object) referenceColumnNames, "referenceColumnNames");
        this.referenceTable = referenceTable;
        this.onDelete = onDelete;
        this.onUpdate = onUpdate;
        this.columnNames = columnNames;
        this.referenceColumnNames = referenceColumnNames;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.room.util.TableInfo$ForeignKey;
            if (flag) {
                String text = this.referenceTable;
                androidx.room.util.TableInfo$ForeignKey foreignKey = (androidx.room.util.TableInfo$ForeignKey) object;
                String text2 = foreignKey.referenceTable;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.onDelete;
                    String text4 = foreignKey.onDelete;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.onUpdate;
                        String text6 = foreignKey.onUpdate;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                        if (flag4) {
                            java.util.List list = this.columnNames;
                            java.util.List list2 = foreignKey.columnNames;
                            boolean flag5 = kotlin.jvm.internal.p.a((Object) list, (Object) list2);
                            if (flag5) {
                                java.util.List list3 = this.referenceColumnNames;
                                java.util.List list4 = foreignKey.referenceColumnNames;
                                return kotlin.jvm.internal.p.a((Object) list3, (Object) list4);
                            }
                            return false;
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

    public int hashCode() {
        String text = this.referenceTable;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.onDelete;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text3 = this.onUpdate;
        int value6 = text3.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list = this.columnNames;
        int value9 = list.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        java.util.List list2 = this.referenceColumnNames;
        int value12 = list2.hashCode();
        return (value11 + value12);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ForeignKey{referenceTable=\'");
        String text = this.referenceTable;
        stringBuilder.append(text);
        stringBuilder.append("\', onDelete=\'");
        String text2 = this.onDelete;
        stringBuilder.append(text2);
        stringBuilder.append(" +\', onUpdate=\'");
        String text3 = this.onUpdate;
        stringBuilder.append(text3);
        stringBuilder.append("\', columnNames=");
        java.util.List list = this.columnNames;
        stringBuilder.append((Object) list);
        stringBuilder.append(", referenceColumnNames=");
        java.util.List list2 = this.referenceColumnNames;
        stringBuilder.append((Object) list2);
        stringBuilder.append((char) 125);
        return stringBuilder.toString();
    }
}
