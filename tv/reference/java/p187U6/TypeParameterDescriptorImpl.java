package p187U6;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.List;
import p071H7.StorageManager;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.Variance;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p160R6.SupertypeLoopChecker;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: U6.K, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {

    /* JADX INFO: renamed from: r */
    public final Function1<KotlinType2, Void> f5683r;

    /* JADX INFO: renamed from: s */
    public final List<KotlinType2> f5684s;

    /* JADX INFO: renamed from: t */
    public boolean f5685t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i9, SourceElement sourceElement, Function1<KotlinType2, Void> function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, annotations3, name2, variance, z9, i9, sourceElement, supertypeLoopChecker);
        if (declarationDescriptor == null) {
            m6672E(19);
        }
        if (annotations3 == null) {
            m6672E(20);
        }
        if (variance == null) {
            m6672E(21);
        }
        if (name2 == null) {
            m6672E(22);
        }
        if (sourceElement == null) {
            m6672E(23);
        }
        if (supertypeLoopChecker == null) {
            m6672E(24);
        }
        if (storageManager == null) {
            m6672E(25);
        }
        this.f5684s = new ArrayList(1);
        this.f5685t = false;
        this.f5683r = function1;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6672E(int i9) {
        String str = (i9 == 5 || i9 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 5 || i9 == 28) ? 2 : 3];
        switch (i9) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i9 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i9 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i9) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 5 && i9 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: M0 */
    public static TypeParameterDescriptorImpl m6673M0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i9, SourceElement sourceElement, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m6672E(6);
        }
        if (annotations3 == null) {
            m6672E(7);
        }
        if (variance == null) {
            m6672E(8);
        }
        if (name2 == null) {
            m6672E(9);
        }
        if (sourceElement == null) {
            m6672E(10);
        }
        if (storageManager == null) {
            m6672E(11);
        }
        return m6674N0(declarationDescriptor, annotations3, z9, variance, name2, i9, sourceElement, null, SupertypeLoopChecker.a.f5102a, storageManager);
    }

    /* JADX INFO: renamed from: N0 */
    public static TypeParameterDescriptorImpl m6674N0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i9, SourceElement sourceElement, Function1<KotlinType2, Void> function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m6672E(12);
        }
        if (annotations3 == null) {
            m6672E(13);
        }
        if (variance == null) {
            m6672E(14);
        }
        if (name2 == null) {
            m6672E(15);
        }
        if (sourceElement == null) {
            m6672E(16);
        }
        if (supertypeLoopChecker == null) {
            m6672E(17);
        }
        if (storageManager == null) {
            m6672E(18);
        }
        return new TypeParameterDescriptorImpl(declarationDescriptor, annotations3, z9, variance, name2, i9, sourceElement, function1, supertypeLoopChecker, storageManager);
    }

    /* JADX INFO: renamed from: O0 */
    public static TypeParameterDescriptor m6675O0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i9, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m6672E(0);
        }
        if (annotations3 == null) {
            m6672E(1);
        }
        if (variance == null) {
            m6672E(2);
        }
        if (name2 == null) {
            m6672E(3);
        }
        if (storageManager == null) {
            m6672E(4);
        }
        TypeParameterDescriptorImpl typeParameterDescriptorImplM6673M0 = m6673M0(declarationDescriptor, annotations3, z9, variance, name2, i9, SourceElement.f5097a, storageManager);
        typeParameterDescriptorImplM6673M0.m6676J0(DescriptorUtils2.m26262j(declarationDescriptor).m4942y());
        typeParameterDescriptorImplM6673M0.m6682S0();
        return typeParameterDescriptorImplM6673M0;
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    public void mo1938H0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m6672E(27);
        }
        Function1<KotlinType2, Void> function1 = this.f5683r;
        if (function1 == null) {
            return;
        }
        function1.invoke(kotlinType2);
    }

    @Override // p187U6.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: I0 */
    public List<KotlinType2> mo1939I0() {
        m6677K0();
        List<KotlinType2> list = this.f5684s;
        if (list == null) {
            m6672E(28);
        }
        return list;
    }

    /* JADX INFO: renamed from: J0 */
    public void m6676J0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m6672E(26);
        }
        m6678L0();
        m6679P0(kotlinType2);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m6677K0() {
        if (this.f5685t) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + m6681R0());
    }

    /* JADX INFO: renamed from: L0 */
    public final void m6678L0() {
        if (this.f5685t) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m6681R0());
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m6679P0(KotlinType2 kotlinType2) {
        if (KotlinType3.m2544a(kotlinType2)) {
            return;
        }
        this.f5684s.add(kotlinType2);
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m6680Q0() {
        return this.f5685t;
    }

    /* JADX INFO: renamed from: R0 */
    public final String m6681R0() {
        return getName() + " declared in " + DescriptorUtils.m25318m(mo1806b());
    }

    /* JADX INFO: renamed from: S0 */
    public void m6682S0() {
        m6678L0();
        this.f5685t = true;
    }
}
