package ch.qos.logback.core.joran.util;

public class PropertyDescriptor {
    private String name;
    private java.lang.reflect.Method readMethod;
    private Class type;
    private java.lang.reflect.Method writeMethod;

    public PropertyDescriptor(String text) {
        this.name = text;
    }

    public String getName() {
        return this.name;
    }

    public Class getPropertyType() {
        return this.type;
    }

    public java.lang.reflect.Method getReadMethod() {
        return this.readMethod;
    }

    public java.lang.reflect.Method getWriteMethod() {
        return this.writeMethod;
    }

    public void setPropertyType(Class type) {
        this.type = type;
    }

    public void setReadMethod(java.lang.reflect.Method method) {
        this.readMethod = method;
    }

    public void setWriteMethod(java.lang.reflect.Method method) {
        this.writeMethod = method;
    }
}
