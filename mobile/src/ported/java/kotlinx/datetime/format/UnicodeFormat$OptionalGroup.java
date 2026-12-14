package kotlinx.datetime.format;

/** Unicode.kt */
public final class UnicodeFormat$OptionalGroup implements kotlinx.datetime.format.UnicodeFormat {
    private final kotlinx.datetime.format.UnicodeFormat format;

    public UnicodeFormat$OptionalGroup(kotlinx.datetime.format.UnicodeFormat format) {
        kotlin.jvm.internal.p.g((Object) format, "format");
        this.format = format;
    }

    public static kotlinx.datetime.format.UnicodeFormat$OptionalGroup copy$default(kotlinx.datetime.format.UnicodeFormat$OptionalGroup optionalGroup, kotlinx.datetime.format.UnicodeFormat unicodeFormat, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return optionalGroup.copy(unicodeFormat);
        }
        kotlinx.datetime.format.UnicodeFormat unicodeFormat2 = optionalGroup.format;
        return optionalGroup.copy(unicodeFormat2);
    }

    public final kotlinx.datetime.format.UnicodeFormat component1() {
        return this.format;
    }

    public final kotlinx.datetime.format.UnicodeFormat$OptionalGroup copy(kotlinx.datetime.format.UnicodeFormat format) {
        kotlin.jvm.internal.p.g((Object) format, "format");
        return new kotlinx.datetime.format.UnicodeFormat$OptionalGroup(format);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof kotlinx.datetime.format.UnicodeFormat$OptionalGroup;
            if (flag) {
                kotlinx.datetime.format.UnicodeFormat$OptionalGroup optionalGroup = (kotlinx.datetime.format.UnicodeFormat$OptionalGroup) object;
                kotlinx.datetime.format.UnicodeFormat unicodeFormat = this.format;
                kotlinx.datetime.format.UnicodeFormat unicodeFormat2 = optionalGroup.format;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) unicodeFormat, (Object) unicodeFormat2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final kotlinx.datetime.format.UnicodeFormat getFormat() {
        return this.format;
    }

    public int hashCode() {
        kotlinx.datetime.format.UnicodeFormat unicodeFormat = this.format;
        return unicodeFormat.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 91);
        kotlinx.datetime.format.UnicodeFormat unicodeFormat = this.format;
        stringBuilder.append((Object) unicodeFormat);
        stringBuilder.append((char) 93);
        return stringBuilder.toString();
    }
}
