package p128M7;

import p098J7.FieldDescriptor;
import p098J7.PropertyDescriptor2;
import p108K7.AnnotatedImpl;
import p108K7.Annotations3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M7.o, reason: use source file name */
/* JADX INFO: compiled from: FieldDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldDescriptorImpl extends AnnotatedImpl implements FieldDescriptor {

    /* JADX INFO: renamed from: i */
    public final PropertyDescriptor2 f6959i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FieldDescriptorImpl(Annotations3 annotations, PropertyDescriptor2 correspondingProperty) {
        super(annotations);
        Intrinsics3.m34267g(annotations, "annotations");
        Intrinsics3.m34267g(correspondingProperty, "correspondingProperty");
        this.f6959i = correspondingProperty;
    }
}
