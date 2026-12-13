package p098J7;

import p009A8.TypeSubstitutor;
import p500u8.ReceiverValue;

/* JADX INFO: renamed from: J7.Y, reason: use source file name */
/* JADX INFO: compiled from: ReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ReceiverParameterDescriptor extends ParameterDescriptor {
    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    ReceiverParameterDescriptor mo1395c(TypeSubstitutor typeSubstitutor);

    ReceiverValue getValue();
}
