package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.JacksonInject$Value;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.deser.impl.CreatorCandidate$Param;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;

public final class CreatorCandidate {
    protected final AnnotatedWithParams _creator;
    protected final AnnotationIntrospector _intr;
    protected final int _paramCount;
    protected final CreatorCandidate$Param[] _params;

    public CreatorCandidate(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, CreatorCandidate$Param[] values, int number) {
        this._intr = annotationIntrospector;
        this._creator = annotatedWithParams;
        this._params = values;
        this._paramCount = number;
    }

    public static CreatorCandidate construct(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, BeanPropertyDefinition[] values) {
        int parameterCount = annotatedWithParams.getParameterCount();
        CreatorCandidate$Param[] values2 = new CreatorCandidate$Param[parameterCount];

        for (int index = 0; index < parameterCount; index++) {
            AnnotatedParameter parameter = annotatedWithParams.getParameter(index);
            JacksonInject$Value value = annotationIntrospector.findInjectableValue(parameter);
            BeanPropertyDefinition beanPropertyDefinition;
            if (values == null) {
                beanPropertyDefinition = null;
            } else {
                beanPropertyDefinition = values[index];
            }

            values2[index] = new CreatorCandidate$Param(parameter, beanPropertyDefinition, value);
        }

        return new CreatorCandidate(annotationIntrospector, annotatedWithParams, values2, parameterCount);
    }

    public AnnotatedWithParams creator() {
        return this._creator;
    }

    public PropertyName explicitParamName(int number) {
        BeanPropertyDefinition beanPropertyDefinition = this._params[number].propDef;
        return beanPropertyDefinition != null && beanPropertyDefinition.isExplicitlyNamed() ? beanPropertyDefinition.getFullName() : null;
    }

    public PropertyName findImplicitParamName(int number) {
        String text = this._intr.findImplicitPropertyName(this._params[number].annotated);
        return text != null && !text.isEmpty() ? PropertyName.construct(text) : null;
    }

    public int findOnlyParamWithoutInjection() {
        int number = 0;
        int number2 = -1;

        while (number < this._paramCount) {
            int number3 = number2;
            if (this._params[number].injection == null) {
                if (number2 >= 0) {
                    return -1;
                }

                number3 = number;
            }

            number++;
            number2 = number3;
        }

        return number2;
    }

    public JacksonInject$Value injection(int number) {
        return this._params[number].injection;
    }

    public int paramCount() {
        return this._paramCount;
    }

    public PropertyName paramName(int number) {
        BeanPropertyDefinition beanPropertyDefinition = this._params[number].propDef;
        return beanPropertyDefinition != null ? beanPropertyDefinition.getFullName() : null;
    }

    public AnnotatedParameter parameter(int number) {
        return this._params[number].annotated;
    }

    public BeanPropertyDefinition propertyDef(int number) {
        return this._params[number].propDef;
    }

    public String toString() {
        return this._creator.toString();
    }
}
