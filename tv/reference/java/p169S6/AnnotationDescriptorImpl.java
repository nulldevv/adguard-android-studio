package p169S6;

import java.util.Map;
import p080I7.KotlinType2;
import p160R6.SourceElement;
import p417q7.FqName;
import p417q7.Name2;
import p447t7.DescriptorRenderer2;
import p477w7.AbstractC7384g;

/* JADX INFO: renamed from: S6.d, reason: use source file name */
/* JADX INFO: compiled from: AnnotationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class AnnotationDescriptorImpl implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    public final KotlinType2 f5332a;

    /* JADX INFO: renamed from: b */
    public final Map<Name2, AbstractC7384g<?>> f5333b;

    /* JADX INFO: renamed from: c */
    public final SourceElement f5334c;

    public AnnotationDescriptorImpl(KotlinType2 kotlinType2, Map<Name2, AbstractC7384g<?>> map, SourceElement sourceElement) {
        if (kotlinType2 == null) {
            m6139b(0);
        }
        if (map == null) {
            m6139b(1);
        }
        if (sourceElement == null) {
            m6139b(2);
        }
        this.f5332a = kotlinType2;
        this.f5333b = map;
        this.f5334c = sourceElement;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m6139b(int i9) {
        String str = (i9 == 3 || i9 == 4 || i9 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 3 || i9 == 4 || i9 == 5) ? 2 : 3];
        if (i9 == 1) {
            objArr[0] = "valueArguments";
        } else if (i9 == 2) {
            objArr[0] = "source";
        } else if (i9 == 3 || i9 == 4 || i9 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i9 == 3) {
            objArr[1] = "getType";
        } else if (i9 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i9 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i9 != 3 && i9 != 4 && i9 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 3 && i9 != 4 && i9 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<?>> mo6136a() {
        Map<Name2, AbstractC7384g<?>> map = this.f5333b;
        if (map == null) {
            m6139b(4);
        }
        return map;
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo6137d() {
        return AnnotationDescriptor.a.m6138a(this);
    }

    @Override // p169S6.AnnotationDescriptor
    public SourceElement getSource() {
        SourceElement sourceElement = this.f5334c;
        if (sourceElement == null) {
            m6139b(5);
        }
        return sourceElement;
    }

    @Override // p169S6.AnnotationDescriptor
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f5332a;
        if (kotlinType2 == null) {
            m6139b(3);
        }
        return kotlinType2;
    }

    public String toString() {
        return DescriptorRenderer2.f20820g.mo24803r(this, null);
    }
}
