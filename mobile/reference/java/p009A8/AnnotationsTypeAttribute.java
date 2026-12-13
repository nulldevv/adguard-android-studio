package p009A8;

import p108K7.Annotations3;
import p108K7.Annotations4;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: A8.j, reason: use source file name */
/* JADX INFO: compiled from: AnnotationsTypeAttribute.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AnnotationsTypeAttribute extends TypeAttributes<AnnotationsTypeAttribute> {

    /* JADX INFO: renamed from: a */
    public final Annotations3 f386a;

    public AnnotationsTypeAttribute(Annotations3 annotations) {
        Intrinsics3.m34267g(annotations, "annotations");
        this.f386a = annotations;
    }

    @Override // p009A8.TypeAttributes
    /* JADX INFO: renamed from: b */
    public KClass<? extends AnnotationsTypeAttribute> mo389b() {
        return Reflection.m34216b(AnnotationsTypeAttribute.class);
    }

    @Override // p009A8.TypeAttributes
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AnnotationsTypeAttribute mo388a(AnnotationsTypeAttribute annotationsTypeAttribute) {
        return annotationsTypeAttribute == null ? this : new AnnotationsTypeAttribute(Annotations4.m7222a(this.f386a, annotationsTypeAttribute.f386a));
    }

    /* JADX INFO: renamed from: e */
    public final Annotations3 m496e() {
        return this.f386a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof AnnotationsTypeAttribute) {
            return Intrinsics3.m34262b(((AnnotationsTypeAttribute) obj).f386a, this.f386a);
        }
        return false;
    }

    @Override // p009A8.TypeAttributes
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AnnotationsTypeAttribute mo390c(AnnotationsTypeAttribute annotationsTypeAttribute) {
        if (Intrinsics3.m34262b(annotationsTypeAttribute, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f386a.hashCode();
    }
}
