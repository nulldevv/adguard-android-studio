package p128M7;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.Variance;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p098J7.SupertypeLoopChecker;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p553z8.StorageManager;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: M7.K, reason: use source file name */
/* JADX INFO: compiled from: TypeParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeParameterDescriptorImpl extends AbstractTypeParameterDescriptor {

    /* JADX INFO: renamed from: r */
    public final Function1<KotlinType2, Void> f6880r;

    /* JADX INFO: renamed from: s */
    public final List<KotlinType2> f6881s;

    /* JADX INFO: renamed from: t */
    public boolean f6882t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypeParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i10, SourceElement sourceElement, Function1<KotlinType2, Void> function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        super(storageManager, declarationDescriptor, annotations3, name2, variance, z9, i10, sourceElement, supertypeLoopChecker);
        if (declarationDescriptor == null) {
            m7974G(19);
        }
        if (annotations3 == null) {
            m7974G(20);
        }
        if (variance == null) {
            m7974G(21);
        }
        if (name2 == null) {
            m7974G(22);
        }
        if (sourceElement == null) {
            m7974G(23);
        }
        if (supertypeLoopChecker == null) {
            m7974G(24);
        }
        if (storageManager == null) {
            m7974G(25);
        }
        this.f6881s = new ArrayList(1);
        this.f6882t = false;
        this.f6880r = function1;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7974G(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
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
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: M0 */
    public static TypeParameterDescriptorImpl m7975M0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i10, SourceElement sourceElement, Function1<KotlinType2, Void> function1, SupertypeLoopChecker supertypeLoopChecker, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m7974G(12);
        }
        if (annotations3 == null) {
            m7974G(13);
        }
        if (variance == null) {
            m7974G(14);
        }
        if (name2 == null) {
            m7974G(15);
        }
        if (sourceElement == null) {
            m7974G(16);
        }
        if (supertypeLoopChecker == null) {
            m7974G(17);
        }
        if (storageManager == null) {
            m7974G(18);
        }
        return new TypeParameterDescriptorImpl(declarationDescriptor, annotations3, z9, variance, name2, i10, sourceElement, function1, supertypeLoopChecker, storageManager);
    }

    /* JADX INFO: renamed from: N0 */
    public static TypeParameterDescriptorImpl m7976N0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i10, SourceElement sourceElement, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m7974G(6);
        }
        if (annotations3 == null) {
            m7974G(7);
        }
        if (variance == null) {
            m7974G(8);
        }
        if (name2 == null) {
            m7974G(9);
        }
        if (sourceElement == null) {
            m7974G(10);
        }
        if (storageManager == null) {
            m7974G(11);
        }
        return m7975M0(declarationDescriptor, annotations3, z9, variance, name2, i10, sourceElement, null, SupertypeLoopChecker.a.f5865a, storageManager);
    }

    /* JADX INFO: renamed from: O0 */
    public static TypeParameterDescriptor m7977O0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, boolean z9, Variance variance, Name2 name2, int i10, StorageManager storageManager) {
        if (declarationDescriptor == null) {
            m7974G(0);
        }
        if (annotations3 == null) {
            m7974G(1);
        }
        if (variance == null) {
            m7974G(2);
        }
        if (name2 == null) {
            m7974G(3);
        }
        if (storageManager == null) {
            m7974G(4);
        }
        TypeParameterDescriptorImpl typeParameterDescriptorImplM7976N0 = m7976N0(declarationDescriptor, annotations3, z9, variance, name2, i10, SourceElement.f5860a, storageManager);
        typeParameterDescriptorImplM7976N0.m7980J0(DescriptorUtils2.m37637j(declarationDescriptor).m4001y());
        typeParameterDescriptorImplM7976N0.m7986S0();
        return typeParameterDescriptorImplM7976N0;
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    public void mo7978H0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m7974G(27);
        }
        Function1<KotlinType2, Void> function1 = this.f6880r;
        if (function1 == null) {
            return;
        }
        function1.invoke(kotlinType2);
    }

    @Override // p128M7.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: I0 */
    public List<KotlinType2> mo7979I0() {
        m7981K0();
        List<KotlinType2> list = this.f6881s;
        if (list == null) {
            m7974G(28);
        }
        return list;
    }

    /* JADX INFO: renamed from: J0 */
    public void m7980J0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m7974G(26);
        }
        m7982L0();
        m7983P0(kotlinType2);
    }

    /* JADX INFO: renamed from: K0 */
    public final void m7981K0() {
        if (this.f6882t) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + m7985R0());
    }

    /* JADX INFO: renamed from: L0 */
    public final void m7982L0() {
        if (this.f6882t) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + m7985R0());
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m7983P0(KotlinType2 kotlinType2) {
        if (KotlinType3.m314a(kotlinType2)) {
            return;
        }
        this.f6881s.add(kotlinType2);
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m7984Q0() {
        return this.f6882t;
    }

    /* JADX INFO: renamed from: R0 */
    public final String m7985R0() {
        return getName() + " declared in " + DescriptorUtils.m35191m(mo1427b());
    }

    /* JADX INFO: renamed from: S0 */
    public void m7986S0() {
        m7982L0();
        this.f6882t = true;
    }
}
