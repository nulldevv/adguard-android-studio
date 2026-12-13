package p187U6;

import p160R6.FieldDescriptor;
import p160R6.PropertyDescriptor2;
import p169S6.AnnotatedImpl;
import p169S6.Annotations3;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U6.o, reason: use source file name */
/* JADX INFO: compiled from: FieldDescriptorImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class FieldDescriptorImpl extends AnnotatedImpl implements FieldDescriptor {

    /* JADX INFO: renamed from: i */
    public final PropertyDescriptor2 f5762i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FieldDescriptorImpl(Annotations3 annotations, PropertyDescriptor2 correspondingProperty) {
        super(annotations);
        Intrinsics.m19859f(annotations, "annotations");
        Intrinsics.m19859f(correspondingProperty, "correspondingProperty");
        this.f5762i = correspondingProperty;
    }
}
