package p080I7;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p071H7.StorageManager;
import p133O6.KotlinBuiltIns;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p170S7.SmartList;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: I7.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractClassTypeConstructor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor implements TypeConstructor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClassTypeConstructor(StorageManager storageManager) {
        super(storageManager);
        if (storageManager == null) {
            m2613v(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    /* JADX INFO: renamed from: v */
    private static /* synthetic */ void m2613v(int i9) {
        String str = (i9 == 1 || i9 == 3 || i9 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 1 || i9 == 3 || i9 == 4) ? 2 : 3];
        if (i9 == 1) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else if (i9 == 2) {
            objArr[0] = "classifier";
        } else if (i9 == 3 || i9 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        } else {
            objArr[0] = "storageManager";
        }
        if (i9 == 1) {
            objArr[1] = "getBuiltIns";
        } else if (i9 == 3 || i9 == 4) {
            objArr[1] = "getAdditionalNeighboursInSupertypeGraph";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/AbstractClassTypeConstructor";
        }
        if (i9 != 1) {
            if (i9 == 2) {
                objArr[2] = "isSameClassifier";
            } else if (i9 != 3 && i9 != 4) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i9 != 1 && i9 != 3 && i9 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p080I7.ClassifierBasedTypeConstructor
    /* JADX INFO: renamed from: e */
    public boolean mo2614e(ClassifierDescriptor classifierDescriptor) {
        if (classifierDescriptor == null) {
            m2613v(2);
        }
        return (classifierDescriptor instanceof ClassDescriptor) && m2741c(mo1839w(), classifierDescriptor);
    }

    @Override // p080I7.AbstractTypeConstructor
    /* JADX INFO: renamed from: i */
    public KotlinType2 mo2615i() {
        if (KotlinBuiltIns.m4894u0(mo1839w())) {
            return null;
        }
        return mo2519n().m4926i();
    }

    @Override // p080I7.AbstractTypeConstructor
    /* JADX INFO: renamed from: j */
    public Collection<KotlinType2> mo2616j(boolean z9) {
        DeclarationDescriptor declarationDescriptorMo1806b = mo1839w().mo1806b();
        if (!(declarationDescriptorMo1806b instanceof ClassDescriptor)) {
            List listEmptyList = Collections.emptyList();
            if (listEmptyList == null) {
                m2613v(3);
            }
            return listEmptyList;
        }
        SmartList smartList = new SmartList();
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorMo1806b;
        smartList.add(classDescriptor.mo1936r());
        ClassDescriptor classDescriptorMo1795R = classDescriptor.mo1795R();
        if (z9 && classDescriptorMo1795R != null) {
            smartList.add(classDescriptorMo1795R.mo1936r());
        }
        return smartList;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        KotlinBuiltIns kotlinBuiltInsM26262j = DescriptorUtils2.m26262j(mo1839w());
        if (kotlinBuiltInsM26262j == null) {
            m2613v(1);
        }
        return kotlinBuiltInsM26262j;
    }

    @Override // p080I7.ClassifierBasedTypeConstructor, p080I7.TypeConstructor
    /* JADX INFO: renamed from: w */
    public abstract ClassDescriptor mo1839w();
}
