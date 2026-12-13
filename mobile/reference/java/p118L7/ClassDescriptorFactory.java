package p118L7;

import java.util.Collection;
import p098J7.ClassDescriptor;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;

/* JADX INFO: renamed from: L7.b, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptorFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassDescriptorFactory {
    /* JADX INFO: renamed from: a */
    Collection<ClassDescriptor> mo4411a(FqName fqName);

    /* JADX INFO: renamed from: b */
    boolean mo4412b(FqName fqName, Name2 name2);

    /* JADX INFO: renamed from: c */
    ClassDescriptor mo4413c(ClassId classId);
}
