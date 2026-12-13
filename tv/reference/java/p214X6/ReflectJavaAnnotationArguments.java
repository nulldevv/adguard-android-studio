package p214X6;

import java.lang.annotation.Annotation;
import p327h7.annotationArguments;
import p417q7.Name2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.f, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectJavaAnnotationArguments implements annotationArguments {

    /* JADX INFO: renamed from: b */
    public static final a f6376b = new a(null);

    /* JADX INFO: renamed from: a */
    public final Name2 f6377a;

    /* JADX INFO: renamed from: X6.f$a */
    /* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final ReflectJavaAnnotationArguments m7734a(Object value, Name2 name2) {
            Intrinsics.m19859f(value, "value");
            if (reflectClassUtil.m7725g(value.getClass())) {
                return new ReflectJavaAnnotationArguments5(name2, (Enum) value);
            }
            if (value instanceof Annotation) {
                return new ReflectJavaAnnotationArguments2(name2, (Annotation) value);
            }
            if (value instanceof Object[]) {
                return new ReflectJavaAnnotationArguments3(name2, (Object[]) value);
            }
            return value instanceof Class ? new ReflectJavaAnnotationArguments4(name2, (Class) value) : new ReflectJavaAnnotationArguments6(name2, value);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ ReflectJavaAnnotationArguments(Name2 name2, DefaultConstructorMarker defaultConstructorMarker) {
        this(name2);
    }

    @Override // p327h7.annotationArguments
    public Name2 getName() {
        return this.f6377a;
    }

    public ReflectJavaAnnotationArguments(Name2 name2) {
        this.f6377a = name2;
    }
}
