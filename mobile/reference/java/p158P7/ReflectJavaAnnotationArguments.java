package p158P7;

import java.lang.annotation.Annotation;
import p258Z7.annotationArguments;
import p368i8.Name2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.f, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectJavaAnnotationArguments implements annotationArguments {

    /* JADX INFO: renamed from: b */
    public static final a f8429b = new a(null);

    /* JADX INFO: renamed from: a */
    public final Name2 f8430a;

    /* JADX INFO: renamed from: P7.f$a */
    /* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final ReflectJavaAnnotationArguments m9745a(Object value, Name2 name2) {
            Intrinsics3.m34267g(value, "value");
            if (reflectClassUtil.m9736g(value.getClass())) {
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

    @Override // p258Z7.annotationArguments
    public Name2 getName() {
        return this.f8430a;
    }

    public ReflectJavaAnnotationArguments(Name2 name2) {
        this.f8430a = name2;
    }
}
