package ch.qos.logback.classic.spi;

public class StackTraceElementProxy implements java.io.Serializable {
    private static final long serialVersionUID = -2374374378980555982L;
    private ch.qos.logback.classic.spi.ClassPackagingData cpd;
    final StackTraceElement ste;
    private transient String steAsString;

    public StackTraceElementProxy(StackTraceElement stackTraceElement) {
        if (stackTraceElement == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("ste cannot be null");
            throw illegalArgumentException;
        }
        this.ste = stackTraceElement;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = this.getClass();
                Class type2 = object.getClass();
                if (type == type2) {
                    ch.qos.logback.classic.spi.StackTraceElementProxy stackTraceElementProxy = (ch.qos.logback.classic.spi.StackTraceElementProxy) object;
                    StackTraceElement stackTraceElement = this.ste;
                    StackTraceElement stackTraceElement2 = stackTraceElementProxy.ste;
                    boolean flag = stackTraceElement.equals((Object) stackTraceElement2);
                    if (flag) {
                        ch.qos.logback.classic.spi.ClassPackagingData classPackagingData = this.cpd;
                        ch.qos.logback.classic.spi.ClassPackagingData classPackagingData2 = stackTraceElementProxy.cpd;
                        if (classPackagingData != null) {
                            boolean flag2 = classPackagingData.equals((Object) classPackagingData2);
                            if (flag2) {
                                return true;
                            }
                            return false;
                        }
                        if (classPackagingData2 == null) {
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

    public ch.qos.logback.classic.spi.ClassPackagingData getClassPackagingData() {
        return this.cpd;
    }

    public String getSTEAsString() {
        String text = this.steAsString;
        if (text != null) {
            return this.steAsString;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("at ");
        StackTraceElement stackTraceElement = this.ste;
        String text2 = stackTraceElement.toString();
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        this.steAsString = text3;
        return this.steAsString;
    }

    public StackTraceElement getStackTraceElement() {
        return this.ste;
    }

    public int hashCode() {
        StackTraceElement stackTraceElement = this.ste;
        return stackTraceElement.hashCode();
    }

    public void setClassPackagingData(ch.qos.logback.classic.spi.ClassPackagingData classPackagingData) {
        ch.qos.logback.classic.spi.ClassPackagingData classPackagingData2 = this.cpd;
        if (classPackagingData2 != null) {
            IllegalStateException illegalStateException = new IllegalStateException("Packaging data has been already set");
            throw illegalStateException;
        }
        this.cpd = classPackagingData;
    }

    public String toString() {
        return this.getSTEAsString();
    }
}
