package p080I7;

import p169S6.Annotations3;
import p169S6.Annotations4;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: I7.j, reason: use source file name */
/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationsTypeAttribute extends TypeAttributes<AnnotationsTypeAttribute> {

    /* JADX INFO: renamed from: a */
    public final Annotations3 f2303a;

    public AnnotationsTypeAttribute(Annotations3 annotations) {
        Intrinsics.m19859f(annotations, "annotations");
        this.f2303a = annotations;
    }

    @Override // p080I7.TypeAttributes
    /* JADX INFO: renamed from: b */
    public KClass<? extends AnnotationsTypeAttribute> mo2618b() {
        return Reflection.m19809b(AnnotationsTypeAttribute.class);
    }

    @Override // p080I7.TypeAttributes
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AnnotationsTypeAttribute mo2617a(AnnotationsTypeAttribute annotationsTypeAttribute) {
        return annotationsTypeAttribute == null ? this : new AnnotationsTypeAttribute(Annotations4.m6148a(this.f2303a, annotationsTypeAttribute.f2303a));
    }

    /* JADX INFO: renamed from: e */
    public final Annotations3 m2723e() {
        return this.f2303a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AnnotationsTypeAttribute) {
            return Intrinsics.m19854a(((AnnotationsTypeAttribute) obj).f2303a, this.f2303a);
        }
        return false;
    }

    @Override // p080I7.TypeAttributes
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AnnotationsTypeAttribute mo2619c(AnnotationsTypeAttribute annotationsTypeAttribute) {
        if (Intrinsics.m19854a(annotationsTypeAttribute, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f2303a.hashCode();
    }
}
