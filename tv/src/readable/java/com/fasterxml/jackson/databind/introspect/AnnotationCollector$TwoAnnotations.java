package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.Annotations;
import java.io.Serializable;
import java.lang.annotation.Annotation;

/** AnnotationCollector.java */
public class AnnotationCollector$TwoAnnotations implements Annotations, Serializable {
    private static final long serialVersionUID = 1L;
    private final Class _type1;
    private final Class _type2;
    private final Annotation _value1;
    private final Annotation _value2;

    public AnnotationCollector$TwoAnnotations(Class type, Annotation annotation, Class type2, Annotation annotation2) {
        this._type1 = type;
        this._value1 = annotation;
        this._type2 = type2;
        this._value2 = annotation2;
    }

    public Annotation get(Class type) {
        if (this._type1 == type) {
            return this._value1;
        } else {
            return this._type2 == type ? this._value2 : null;
        }
    }

    public boolean has(Class type) {
        boolean flag;
        if (this._type1 != type && this._type2 != type) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean hasOneOf(Class[] values) {
        for (Object elementOfvar4 : values) {
            Class type = (Class) elementOfvar4;
            if (type == this._type1 || type == this._type2) {
                return true;
            }
        }

        return false;
    }

    public int size() {
        return 2;
    }
}
