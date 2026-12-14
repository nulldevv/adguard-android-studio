package ch.qos.logback.core.sift;

public class DefaultDiscriminator extends ch.qos.logback.core.sift.AbstractDiscriminator {
    public static final String DEFAULT = "default";

    public DefaultDiscriminator() {
        super();
    }

    public String getDiscriminatingValue(Object object) {
        return "default";
    }

    public String getKey() {
        return "default";
    }
}
