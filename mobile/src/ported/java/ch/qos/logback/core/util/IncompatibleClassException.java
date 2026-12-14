package ch.qos.logback.core.util;

public class IncompatibleClassException extends Exception {
    private static final long serialVersionUID = -5823372159561159549L;
    Class obtainedClass;
    Class requestedClass;

    public IncompatibleClassException(Class type, Class type2) {
        super();
        this.requestedClass = type;
        this.obtainedClass = type2;
    }
}
