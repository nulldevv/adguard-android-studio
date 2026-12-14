package ch.qos.logback.core.pattern.parser;

public class FormattingNode extends ch.qos.logback.core.pattern.parser.Node {
    ch.qos.logback.core.pattern.FormatInfo formatInfo;

    public FormattingNode(int value) {
        super(value);
    }

    public FormattingNode(int value, Object object) {
        super(value, object);
    }

    public boolean equals(Object object) {
        boolean flag = super.equals(object);
        if (flag) {
            boolean flag2 = object instanceof ch.qos.logback.core.pattern.parser.FormattingNode;
            if (flag2) {
                ch.qos.logback.core.pattern.parser.FormattingNode formattingNode = (ch.qos.logback.core.pattern.parser.FormattingNode) object;
                ch.qos.logback.core.pattern.FormatInfo formatInfo2 = this.formatInfo;
                ch.qos.logback.core.pattern.FormatInfo formatInfo3 = formattingNode.formatInfo;
                if (formatInfo2 == null) {
                    if (formatInfo3 != null) {
                        return false;
                    }
                    return true;
                }
                boolean flag3 = formatInfo2.equals((Object) formatInfo3);
                return flag3;
            }
            return false;
        }
        return false;
    }

    public ch.qos.logback.core.pattern.FormatInfo getFormatInfo() {
        return this.formatInfo;
    }

    public int hashCode() {
        int value = super.hashCode();
        int value2 = (value * 31);
        ch.qos.logback.core.pattern.FormatInfo formatInfo2 = this.formatInfo;
        if (formatInfo2 == null) {
            return (value2 + 0);
        }
        int value3 = formatInfo2.hashCode();
        return (value2 + value3);
    }

    public void setFormatInfo(ch.qos.logback.core.pattern.FormatInfo formatInfo) {
        this.formatInfo = formatInfo;
    }
}
