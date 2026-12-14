package ch.qos.logback.core.property;

public class ResourceExistsPropertyDefiner extends ch.qos.logback.core.PropertyDefinerBase {
    String resourceStr;

    public ResourceExistsPropertyDefiner() {
        super();
    }

    public String getPropertyValue() {
        String text = this.resourceStr;
        boolean flag = ch.qos.logback.core.util.OptionHelper.isEmpty(text);
        if (!flag) {
            String text2 = this.resourceStr;
            java.net.URL uRL = ch.qos.logback.core.util.Loader.getResourceBySelfClassLoader(text2);
            if (uRL == null) {
                return ch.qos.logback.core.PropertyDefinerBase.booleanAsStr(false);
            }
            return ch.qos.logback.core.PropertyDefinerBase.booleanAsStr(true);
        }
        this.addError("The \"resource\" property must be set.");
        return null;
    }

    public String getResource() {
        return this.resourceStr;
    }

    public void setResource(String text) {
        this.resourceStr = text;
    }
}
