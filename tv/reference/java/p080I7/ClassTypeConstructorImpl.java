package p080I7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p071H7.StorageManager;
import p160R6.ClassDescriptor;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p457u7.DescriptorUtils;

/* JADX INFO: renamed from: I7.l, reason: use source file name */
/* JADX INFO: compiled from: ClassTypeConstructorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor f2318d;

    /* JADX INFO: renamed from: e */
    public final List<TypeParameterDescriptor> f2319e;

    /* JADX INFO: renamed from: f */
    public final Collection<KotlinType2> f2320f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassTypeConstructorImpl(ClassDescriptor classDescriptor, List<? extends TypeParameterDescriptor> list, Collection<KotlinType2> collection, StorageManager storageManager) {
        super(storageManager);
        if (classDescriptor == null) {
            m2740v(0);
        }
        if (list == null) {
            m2740v(1);
        }
        if (collection == null) {
            m2740v(2);
        }
        if (storageManager == null) {
            m2740v(3);
        }
        this.f2318d = classDescriptor;
        this.f2319e = Collections.unmodifiableList(new ArrayList(list));
        this.f2320f = Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m2740v(int i9) {
        String str = (i9 == 4 || i9 == 5 || i9 == 6 || i9 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 4 || i9 == 5 || i9 == 6 || i9 == 7) ? 2 : 3];
        switch (i9) {
            case 1:
                objArr[0] = "parameters";
                break;
            case 2:
                objArr[0] = "supertypes";
                break;
            case 3:
                objArr[0] = "storageManager";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            default:
                objArr[0] = "classDescriptor";
                break;
        }
        if (i9 == 4) {
            objArr[1] = "getParameters";
        } else if (i9 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i9 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i9 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i9 != 4 && i9 != 5 && i9 != 6 && i9 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 4 && i9 != 5 && i9 != 6 && i9 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        List<TypeParameterDescriptor> list = this.f2319e;
        if (list == null) {
            m2740v(4);
        }
        return list;
    }

    @Override // p080I7.AbstractTypeConstructor
    /* JADX INFO: renamed from: h */
    public Collection<KotlinType2> mo1835h() {
        Collection<KotlinType2> collection = this.f2320f;
        if (collection == null) {
            m2740v(6);
        }
        return collection;
    }

    @Override // p080I7.AbstractTypeConstructor
    /* JADX INFO: renamed from: l */
    public SupertypeLoopChecker mo1836l() {
        SupertypeLoopChecker.a aVar = SupertypeLoopChecker.a.f5102a;
        if (aVar == null) {
            m2740v(7);
        }
        return aVar;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: r */
    public boolean mo1838r() {
        return true;
    }

    public String toString() {
        return DescriptorUtils.m25318m(this.f2318d).m23573b();
    }

    @Override // p080I7.AbstractClassTypeConstructor, p080I7.ClassifierBasedTypeConstructor, p080I7.TypeConstructor
    /* JADX INFO: renamed from: w */
    public ClassDescriptor mo1839w() {
        ClassDescriptor classDescriptor = this.f2318d;
        if (classDescriptor == null) {
            m2740v(5);
        }
        return classDescriptor;
    }
}
