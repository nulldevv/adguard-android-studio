package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$Sequence implements kotlinx.datetime.format.UnicodeFormat {
    private final java.util.List formats;

    public UnicodeFormat$Sequence(java.util.List formats) {
        kotlin.jvm.internal.p.g((Object) formats, "formats");
        this.formats = formats;
    }

    public static kotlinx.datetime.format.UnicodeFormat$Sequence copy$default(kotlinx.datetime.format.UnicodeFormat$Sequence sequence, java.util.List list, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return sequence.copy(list);
        }
        java.util.List list2 = sequence.formats;
        return sequence.copy(list2);
    }

    public final java.util.List component1() {
        return this.formats;
    }

    public final kotlinx.datetime.format.UnicodeFormat$Sequence copy(java.util.List formats) {
        kotlin.jvm.internal.p.g((Object) formats, "formats");
        return new kotlinx.datetime.format.UnicodeFormat$Sequence(formats);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof kotlinx.datetime.format.UnicodeFormat$Sequence;
            if (flag) {
                kotlinx.datetime.format.UnicodeFormat$Sequence sequence = (kotlinx.datetime.format.UnicodeFormat$Sequence) object;
                java.util.List list = this.formats;
                java.util.List list2 = sequence.formats;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final java.util.List getFormats() {
        return this.formats;
    }

    public int hashCode() {
        java.util.List list = this.formats;
        return list.hashCode();
    }

    public String toString() {
        java.util.List list = this.formats;
        return f7.q.u0((Iterable) list, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
    }
}
