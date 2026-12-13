package p160R6;

import p026C7.ReceiverValue;
import p080I7.TypeSubstitutor;

/* JADX INFO: renamed from: R6.Y, reason: use source file name */
/* JADX INFO: compiled from: ReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ReceiverParameterDescriptor extends ParameterDescriptor {
    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    ReceiverParameterDescriptor mo1933c(TypeSubstitutor typeSubstitutor);

    ReceiverValue getValue();
}
