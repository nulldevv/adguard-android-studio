package ch.qos.logback.core.property;

public class FileExistsPropertyDefiner extends ch.qos.logback.core.PropertyDefinerBase {
    String path;

    public FileExistsPropertyDefiner() {
        super();
    }

    public String getPath() {
        return this.path;
    }

    public String getPropertyValue() {
        String text = this.path;
        boolean flag = ch.qos.logback.core.util.OptionHelper.isEmpty(text);
        if (!flag) {
            String text2 = this.path;
            java.io.File file = new java.io.File(text2);
            boolean flag2 = file.exists();
            return ch.qos.logback.core.PropertyDefinerBase.booleanAsStr(flag2);
        }
        this.addError("The \"path\" property must be set.");
        return null;
    }

    public void setPath(String text) {
        this.path = text;
    }
}
