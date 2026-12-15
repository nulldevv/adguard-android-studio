package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

class CollectorBase {
    protected static final Annotation[] NO_ANNOTATIONS = new Annotation[0];
    protected static final AnnotationMap[] NO_ANNOTATION_MAPS = new AnnotationMap[0];
    protected final AnnotationIntrospector _intr;

    public CollectorBase(AnnotationIntrospector annotationIntrospector) {
        this._intr = annotationIntrospector;
    }

    public static AnnotationMap _emptyAnnotationMap() {
        return new AnnotationMap();
    }

    public static AnnotationMap[] _emptyAnnotationMaps(int number) {
        if (number == 0) {
            return NO_ANNOTATION_MAPS;
        } else {
            AnnotationMap[] values = new AnnotationMap[number];

            for (int index = 0; index < number; index++) {
                values[index] = _emptyAnnotationMap();
            }

            return values;
        }
    }

    public static final boolean _ignorableAnnotation(Annotation annotation) {
        boolean flag;
        if (!(annotation instanceof Target) && !(annotation instanceof Retention)) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public final AnnotationCollector collectAnnotations(AnnotationCollector annotationCollector, Annotation[] values) {
        for (Object elementOfvar6 : values) {
            Annotation annotation = (Annotation) elementOfvar6;
            AnnotationCollector annotationCollector2 = annotationCollector.addOrOverride(annotation);
            annotationCollector = annotationCollector2;
            if (this._intr.isAnnotationBundle(annotation)) {
                annotationCollector = this.collectFromBundle(annotationCollector2, annotation);
            }
        }

        return annotationCollector;
    }

    public final AnnotationCollector collectAnnotations(Annotation[] values) {
        AnnotationCollector annotationCollector = AnnotationCollector.emptyCollector();

        for (Object elementOfvar6 : values) {
            Annotation annotation = (Annotation) elementOfvar6;
            AnnotationCollector annotationCollector2 = annotationCollector.addOrOverride(annotation);
            annotationCollector = annotationCollector2;
            if (this._intr.isAnnotationBundle(annotation)) {
                annotationCollector = this.collectFromBundle(annotationCollector2, annotation);
            }
        }

        return annotationCollector;
    }

    public final AnnotationCollector collectDefaultAnnotations(AnnotationCollector annotationCollector, Annotation[] values) {
        int number = values.length;
        int number2 = 0;
        AnnotationCollector annotationCollector2 = annotationCollector;

        while (number2 < number) {
            Annotation annotation = values[number2];
            annotationCollector = annotationCollector2;
            if (!annotationCollector2.isPresent(annotation)) {
                annotationCollector2 = annotationCollector2.addOrOverride(annotation);
                annotationCollector = annotationCollector2;
                if (this._intr.isAnnotationBundle(annotation)) {
                    annotationCollector = this.collectDefaultFromBundle(annotationCollector2, annotation);
                }
            }

            number2++;
            annotationCollector2 = annotationCollector;
        }

        return annotationCollector2;
    }

    public final AnnotationCollector collectDefaultFromBundle(AnnotationCollector annotationCollector, Annotation annotation) {
        Annotation[] values = ClassUtil.findClassAnnotations(annotation.annotationType());
        int number = values.length;
        int number2 = 0;
        AnnotationCollector annotationCollector2 = annotationCollector;

        while (number2 < number) {
            Annotation annotation2 = values[number2];
            if (_ignorableAnnotation(annotation2)) {
                annotationCollector = annotationCollector2;
            } else {
                annotationCollector = annotationCollector2;
                if (!annotationCollector2.isPresent(annotation2)) {
                    AnnotationCollector annotationCollector3 = annotationCollector2.addOrOverride(annotation2);
                    annotationCollector = annotationCollector3;
                    if (this._intr.isAnnotationBundle(annotation2)) {
                        annotationCollector = this.collectFromBundle(annotationCollector3, annotation2);
                    }
                }
            }

            number2++;
            annotationCollector2 = annotationCollector;
        }

        return annotationCollector2;
    }

    public final AnnotationCollector collectFromBundle(AnnotationCollector annotationCollector, Annotation annotation) {
        Annotation[] values = ClassUtil.findClassAnnotations(annotation.annotationType());
        int number = values.length;
        int number2 = 0;
        AnnotationCollector annotationCollector2 = annotationCollector;

        while (number2 < number) {
            Annotation annotation2 = values[number2];
            if (_ignorableAnnotation(annotation2)) {
                annotationCollector = annotationCollector2;
            } else if (this._intr.isAnnotationBundle(annotation2)) {
                annotationCollector = annotationCollector2;
                if (!annotationCollector2.isPresent(annotation2)) {
                    annotationCollector = this.collectFromBundle(annotationCollector2.addOrOverride(annotation2), annotation2);
                }
            } else {
                annotationCollector = annotationCollector2.addOrOverride(annotation2);
            }

            number2++;
            annotationCollector2 = annotationCollector;
        }

        return annotationCollector2;
    }
}
