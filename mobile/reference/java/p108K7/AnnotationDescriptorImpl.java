package p108K7;

import java.util.Map;
import p009A8.KotlinType2;
import p098J7.SourceElement;
import p368i8.FqName;
import p368i8.Name2;
import p401l8.DescriptorRenderer2;
import p434o8.AbstractC9874g;

/* JADX INFO: renamed from: K7.d, reason: use source file name */
/* JADX INFO: compiled from: AnnotationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class AnnotationDescriptorImpl implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    public final KotlinType2 f6123a;

    /* JADX INFO: renamed from: b */
    public final Map<Name2, AbstractC9874g<?>> f6124b;

    /* JADX INFO: renamed from: c */
    public final SourceElement f6125c;

    public AnnotationDescriptorImpl(KotlinType2 kotlinType2, Map<Name2, AbstractC9874g<?>> map, SourceElement sourceElement) {
        if (kotlinType2 == null) {
            m7211b(0);
        }
        if (map == null) {
            m7211b(1);
        }
        if (sourceElement == null) {
            m7211b(2);
        }
        this.f6123a = kotlinType2;
        this.f6124b = map;
        this.f6125c = sourceElement;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7211b(int i10) {
        String str = (i10 == 3 || i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "valueArguments";
        } else if (i10 == 2) {
            objArr[0] = "source";
        } else if (i10 == 3 || i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i10 == 3) {
            objArr[1] = "getType";
        } else if (i10 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        Map<Name2, AbstractC9874g<?>> map = this.f6124b;
        if (map == null) {
            m7211b(4);
        }
        return map;
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo7209d() {
        return AnnotationDescriptor.a.m7210a(this);
    }

    @Override // p108K7.AnnotationDescriptor
    public SourceElement getSource() {
        SourceElement sourceElement = this.f6125c;
        if (sourceElement == null) {
            m7211b(5);
        }
        return sourceElement;
    }

    @Override // p108K7.AnnotationDescriptor
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f6123a;
        if (kotlinType2 == null) {
            m7211b(3);
        }
        return kotlinType2;
    }

    public String toString() {
        return DescriptorRenderer2.f37026g.mo34404r(this, null);
    }
}
