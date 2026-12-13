package p269a8;

import java.util.Map;
import p009A8.KotlinType2;
import p098J7.SourceElement;
import p108K7.AnnotationDescriptor;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.AbstractC9874g;

/* JADX INFO: renamed from: a8.b, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    public static final typeEnhancement f12943a = new typeEnhancement();

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        m14446b();
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final Void m14446b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters".toString());
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo7209d() {
        return AnnotationDescriptor.a.m7210a(this);
    }

    @Override // p108K7.AnnotationDescriptor
    public SourceElement getSource() {
        m14446b();
        throw null;
    }

    @Override // p108K7.AnnotationDescriptor
    public KotlinType2 getType() {
        m14446b();
        throw null;
    }

    public String toString() {
        return "[EnhancedType]";
    }
}
