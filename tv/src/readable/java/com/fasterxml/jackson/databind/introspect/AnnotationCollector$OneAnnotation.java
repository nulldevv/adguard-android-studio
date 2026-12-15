package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.Annotations;
import java.io.Serializable;
import java.lang.annotation.Annotation;

/** AnnotationCollector.java */
public class AnnotationCollector$OneAnnotation implements Annotations, Serializable {
    private static final long serialVersionUID = 1L;
    private final Class _type;
    private final Annotation _value;

    public AnnotationCollector$OneAnnotation(Class type, Annotation annotation) {
        this._type = type;
        this._value = annotation;
    }

    public Annotation get(Class type) {
        return this._type == type ? this._value : null;
    }

    public boolean has(Class type) {
        boolean flag = this._type == type;

        return flag;
    }

    public boolean hasOneOf(Class[] values) {
        int number = values.length;

        for (int index = 0; index < number; index++) {
            if (values[index] == this._type) {
                return true;
            }
        }

        return false;
    }

    public int size() {
        return 1;
    }
}
