package p337i7;

import java.util.Map;
import p080I7.KotlinType2;
import p160R6.SourceElement;
import p169S6.AnnotationDescriptor;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.AbstractC7384g;

/* JADX INFO: renamed from: i7.b, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement implements AnnotationDescriptor {

    /* JADX INFO: renamed from: a */
    public static final typeEnhancement f13950a = new typeEnhancement();

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<?>> mo6136a() {
        m15681b();
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final Void m15681b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters".toString());
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo6137d() {
        return AnnotationDescriptor.a.m6138a(this);
    }

    @Override // p169S6.AnnotationDescriptor
    public SourceElement getSource() {
        m15681b();
        throw null;
    }

    @Override // p169S6.AnnotationDescriptor
    public KotlinType2 getType() {
        m15681b();
        throw null;
    }

    public String toString() {
        return "[EnhancedType]";
    }
}
