package ch.qos.logback.core.joran.util;

public class MethodDescriptor {
    private java.lang.reflect.Method method;
    private String name;

    public MethodDescriptor(String text, java.lang.reflect.Method method) {
        this.name = text;
        this.method = method;
    }

    public java.lang.reflect.Method getMethod() {
        return this.method;
    }

    public String getName() {
        return this.name;
    }
}
