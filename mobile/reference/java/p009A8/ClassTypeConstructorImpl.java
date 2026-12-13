package p009A8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p098J7.ClassDescriptor;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p412m8.DescriptorUtils;
import p553z8.StorageManager;

/* JADX INFO: renamed from: A8.l, reason: use source file name */
/* JADX INFO: compiled from: ClassTypeConstructorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: d */
    public final ClassDescriptor f401d;

    /* JADX INFO: renamed from: e */
    public final List<TypeParameterDescriptor> f402e;

    /* JADX INFO: renamed from: f */
    public final Collection<KotlinType2> f403f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassTypeConstructorImpl(ClassDescriptor classDescriptor, List<? extends TypeParameterDescriptor> list, Collection<KotlinType2> collection, StorageManager storageManager) {
        super(storageManager);
        if (classDescriptor == null) {
            m513v(0);
        }
        if (list == null) {
            m513v(1);
        }
        if (collection == null) {
            m513v(2);
        }
        if (storageManager == null) {
            m513v(3);
        }
        this.f401d = classDescriptor;
        this.f402e = Collections.unmodifiableList(new ArrayList(list));
        this.f403f = Collections.unmodifiableCollection(collection);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m513v(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 4) {
            objArr[1] = "getParameters";
        } else if (i10 == 5) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i10 == 6) {
            objArr[1] = "computeSupertypes";
        } else if (i10 != 7) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
        } else {
            objArr[1] = "getSupertypeLoopChecker";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        List<TypeParameterDescriptor> list = this.f402e;
        if (list == null) {
            m513v(4);
        }
        return list;
    }

    @Override // p009A8.AbstractTypeConstructor
    /* JADX INFO: renamed from: h */
    public Collection<KotlinType2> mo444h() {
        Collection<KotlinType2> collection = this.f403f;
        if (collection == null) {
            m513v(6);
        }
        return collection;
    }

    @Override // p009A8.AbstractTypeConstructor
    /* JADX INFO: renamed from: l */
    public SupertypeLoopChecker mo446l() {
        SupertypeLoopChecker.a aVar = SupertypeLoopChecker.a.f5865a;
        if (aVar == null) {
            m513v(7);
        }
        return aVar;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: s */
    public boolean mo291s() {
        return true;
    }

    public String toString() {
        return DescriptorUtils.m35191m(this.f401d).m29876b();
    }

    @Override // p009A8.AbstractClassTypeConstructor, p009A8.ClassifierBasedTypeConstructor, p009A8.TypeConstructor
    /* JADX INFO: renamed from: w */
    public ClassDescriptor mo290r() {
        ClassDescriptor classDescriptor = this.f401d;
        if (classDescriptor == null) {
            m513v(5);
        }
        return classDescriptor;
    }
}
