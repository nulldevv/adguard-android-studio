package p009A8;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p068G7.KotlinBuiltIns;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p109K8.SmartList;
import p456q8.DescriptorUtils2;
import p553z8.StorageManager;

/* JADX INFO: renamed from: A8.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractClassTypeConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor implements TypeConstructor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClassTypeConstructor(StorageManager storageManager) {
        super(storageManager);
        if (storageManager == null) {
            m383v(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: v */
    private static /* synthetic */ void m383v(int i10) {
        String str = (i10 == 1 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i10 == 2) {
            objArr[0] = "classifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p009A8.ClassifierBasedTypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo384e(ClassifierDescriptor classifierDescriptor) {
        if (classifierDescriptor == null) {
            m383v(2);
        }
        return (classifierDescriptor instanceof ClassDescriptor) && m514c(mo290r(), classifierDescriptor);
    }

    @Override // p009A8.AbstractTypeConstructor
    /* JADX INFO: renamed from: i */
    public KotlinType2 mo385i() {
        if (KotlinBuiltIns.m3953u0(mo290r())) {
            return null;
        }
        return mo287o().m3985i();
    }

    @Override // p009A8.AbstractTypeConstructor
    /* JADX INFO: renamed from: j */
    public Collection<KotlinType2> mo386j(boolean z9) {
        DeclarationDescriptor declarationDescriptorMo1427b = mo290r().mo1427b();
        if (!(declarationDescriptorMo1427b instanceof ClassDescriptor)) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m383v(3);
            }
            return listEmptyList;
        }
        SmartList smartList = new SmartList();
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorMo1427b;
        smartList.add(classDescriptor.mo6912r());
        ClassDescriptor classDescriptorMo4429Q = classDescriptor.mo4429Q();
        if (z9 && classDescriptorMo4429Q != null) {
            smartList.add(classDescriptorMo4429Q.mo6912r());
        }
        return smartList;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        KotlinBuiltIns kotlinBuiltInsM37637j = DescriptorUtils2.m37637j(mo290r());
        if (kotlinBuiltInsM37637j == null) {
            m383v(1);
        }
        return kotlinBuiltInsM37637j;
    }

    @Override // p009A8.ClassifierBasedTypeConstructor, p009A8.TypeConstructor
    /* JADX INFO: renamed from: w */
    public abstract ClassDescriptor mo290r();
}
