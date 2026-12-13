package p457u7;

import java.util.Comparator;
import p160R6.ClassDescriptor;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.TypeAliasDescriptor;

/* JADX INFO: renamed from: u7.i, reason: use source file name */
/* JADX INFO: compiled from: MemberComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class MemberComparator implements Comparator<DeclarationDescriptor> {

    /* JADX INFO: renamed from: e */
    public static final MemberComparator f21022e = new MemberComparator();

    /* JADX INFO: renamed from: b */
    public static Integer m25343b(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        int iM25344c = m25344c(declarationDescriptor2) - m25344c(declarationDescriptor);
        if (iM25344c != 0) {
            return Integer.valueOf(iM25344c);
        }
        if (DescriptorUtils.m25294B(declarationDescriptor) && DescriptorUtils.m25294B(declarationDescriptor2)) {
            return 0;
        }
        int iCompareTo = declarationDescriptor.getName().compareTo(declarationDescriptor2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m25344c(DeclarationDescriptor declarationDescriptor) {
        if (DescriptorUtils.m25294B(declarationDescriptor)) {
            return 8;
        }
        if (declarationDescriptor instanceof ConstructorDescriptor) {
            return 7;
        }
        if (declarationDescriptor instanceof PropertyDescriptor2) {
            return ((PropertyDescriptor2) declarationDescriptor).mo3436h0() == null ? 6 : 5;
        }
        if (declarationDescriptor instanceof FunctionDescriptor) {
            return ((FunctionDescriptor) declarationDescriptor).mo3436h0() == null ? 4 : 3;
        }
        if (declarationDescriptor instanceof ClassDescriptor) {
            return 2;
        }
        return declarationDescriptor instanceof TypeAliasDescriptor ? 1 : 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        Integer numM25343b = m25343b(declarationDescriptor, declarationDescriptor2);
        if (numM25343b != null) {
            return numM25343b.intValue();
        }
        return 0;
    }
}
