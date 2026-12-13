package p412m8;

import java.util.Comparator;
import p098J7.ClassDescriptor;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.TypeAliasDescriptor;

/* JADX INFO: renamed from: m8.i, reason: use source file name */
/* JADX INFO: compiled from: MemberComparator.java */
/* JADX INFO: loaded from: classes3.dex */
public class MemberComparator implements Comparator<DeclarationDescriptor> {

    /* JADX INFO: renamed from: e */
    public static final MemberComparator f37448e = new MemberComparator();

    /* JADX INFO: renamed from: b */
    public static Integer m35216b(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        int iM35217c = m35217c(declarationDescriptor2) - m35217c(declarationDescriptor);
        if (iM35217c != 0) {
            return Integer.valueOf(iM35217c);
        }
        if (DescriptorUtils.m35167B(declarationDescriptor) && DescriptorUtils.m35167B(declarationDescriptor2)) {
            return 0;
        }
        int iCompareTo = declarationDescriptor.getName().compareTo(declarationDescriptor2.getName());
        if (iCompareTo != 0) {
            return Integer.valueOf(iCompareTo);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m35217c(DeclarationDescriptor declarationDescriptor) {
        if (DescriptorUtils.m35167B(declarationDescriptor)) {
            return 8;
        }
        if (declarationDescriptor instanceof ConstructorDescriptor) {
            return 7;
        }
        if (declarationDescriptor instanceof PropertyDescriptor2) {
            return ((PropertyDescriptor2) declarationDescriptor).mo1442e0() == null ? 6 : 5;
        }
        if (declarationDescriptor instanceof FunctionDescriptor) {
            return ((FunctionDescriptor) declarationDescriptor).mo1442e0() == null ? 4 : 3;
        }
        if (declarationDescriptor instanceof ClassDescriptor) {
            return 2;
        }
        return declarationDescriptor instanceof TypeAliasDescriptor ? 1 : 0;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        Integer numM35216b = m35216b(declarationDescriptor, declarationDescriptor2);
        if (numM35216b != null) {
            return numM35216b.intValue();
        }
        return 0;
    }
}
