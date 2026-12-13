package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AnnotatedWithParams extends AnnotatedMember {
    private static final long serialVersionUID = 1;
    protected final AnnotationMap[] _paramAnnotations;

    public AnnotatedWithParams(TypeResolutionContext typeResolutionContext, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(typeResolutionContext, annotationMap);
        this._paramAnnotations = annotationMapArr;
    }

    public final void addOrOverrideParam(int i9, Annotation annotation) {
        AnnotationMap annotationMap = this._paramAnnotations[i9];
        if (annotationMap == null) {
            annotationMap = new AnnotationMap();
            this._paramAnnotations[i9] = annotationMap;
        }
        annotationMap.add(annotation);
    }

    public abstract Object call();

    public abstract Object call(Object[] objArr);

    public abstract Object call1(Object obj);

    public final int getAnnotationCount() {
        return this._annotations.size();
    }

    @Deprecated
    public abstract Type getGenericParameterType(int i9);

    public final AnnotatedParameter getParameter(int i9) {
        return new AnnotatedParameter(this, getParameterType(i9), this._typeContext, getParameterAnnotations(i9), i9);
    }

    public final AnnotationMap getParameterAnnotations(int i9) {
        AnnotationMap[] annotationMapArr = this._paramAnnotations;
        if (annotationMapArr == null || i9 < 0 || i9 >= annotationMapArr.length) {
            return null;
        }
        return annotationMapArr[i9];
    }

    public abstract int getParameterCount();

    public abstract JavaType getParameterType(int i9);

    public abstract Class<?> getRawParameterType(int i9);

    public AnnotatedParameter replaceParameterAnnotations(int i9, AnnotationMap annotationMap) {
        this._paramAnnotations[i9] = annotationMap;
        return getParameter(i9);
    }

    public AnnotatedWithParams(AnnotatedWithParams annotatedWithParams, AnnotationMap[] annotationMapArr) {
        super(annotatedWithParams);
        this._paramAnnotations = annotationMapArr;
    }
}
