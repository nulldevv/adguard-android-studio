package androidx.room.util;

/** TableInfo.kt */
public final class TableInfo$ForeignKeyWithSequence implements Comparable {
    private final String from;
    private final int id;
    private final int sequence;
    private final String to;

    public TableInfo$ForeignKeyWithSequence(int value, int value2, String from, String to) {
        kotlin.jvm.internal.p.g((Object) from, "from");
        kotlin.jvm.internal.p.g((Object) to, "to");
        this.id = value;
        this.sequence = value2;
        this.from = from;
        this.to = to;
    }

    public int compareTo(androidx.room.util.TableInfo$ForeignKeyWithSequence other) {
        kotlin.jvm.internal.p.g((Object) other, "other");
        int value = this.id;
        int value2 = other.id;
        int value3 = (value - value2);
        if (value3 != 0) {
            return value3;
        }
        int value4 = this.sequence;
        int value5 = other.sequence;
        return (value4 - value5);
    }

    public int compareTo(Object object) {
        androidx.room.util.TableInfo$ForeignKeyWithSequence foreignKeyWithSequence = (androidx.room.util.TableInfo$ForeignKeyWithSequence) object;
        return this.compareTo(foreignKeyWithSequence);
    }

    public final String getFrom() {
        return this.from;
    }

    public final int getId() {
        return this.id;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final String getTo() {
        return this.to;
    }
}
