package com.fasterxml.jackson.databind.introspect;

/** Annotated.java */
public abstract class Annotated {
    public Annotated() {}

    public abstract Iterable annotations();

    public abstract boolean equals(Object object);

    public abstract java.lang.reflect.AnnotatedElement getAnnotated();

    public abstract java.lang.annotation.Annotation getAnnotation(Class type);

    public abstract int getModifiers();

    public abstract String getName();

    public abstract Class getRawType();

    public abstract com.fasterxml.jackson.databind.JavaType getType();

    public abstract boolean hasAnnotation(Class type);

    public abstract boolean hasOneOf(Class[] array);

    public abstract int hashCode();

    public boolean isPublic() {
        int value = this.getModifiers();
        return java.lang.reflect.Modifier.isPublic(value);
    }

    public abstract String toString();
}
