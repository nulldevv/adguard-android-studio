package p187U6;

import ch.qos.logback.core.joran.action.Action;
import p160R6.DeclarationDescriptor;
import p169S6.AnnotatedImpl;
import p169S6.Annotations3;
import p417q7.Name2;
import p447t7.DescriptorRenderer2;

/* JADX INFO: renamed from: U6.j, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor {

    /* JADX INFO: renamed from: i */
    public final Name2 f5743i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclarationDescriptorImpl(Annotations3 annotations3, Name2 name2) {
        super(annotations3);
        if (annotations3 == null) {
            m6727E(0);
        }
        if (name2 == null) {
            m6727E(1);
        }
        this.f5743i = name2;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6727E(int i9) {
        String str = (i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6) ? 2 : 3];
        switch (i9) {
            case 1:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i9 == 2) {
            objArr[1] = "getName";
        } else if (i9 == 3) {
            objArr[1] = "getOriginal";
        } else if (i9 == 5 || i9 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i9 != 2 && i9 != 3) {
            if (i9 == 4) {
                objArr[2] = "toString";
            } else if (i9 != 5 && i9 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i9 != 2 && i9 != 3 && i9 != 5 && i9 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: n0 */
    public static String m6728n0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m6727E(4);
        }
        try {
            String str = DescriptorRenderer2.f20823j.mo24802q(declarationDescriptor) + "[" + declarationDescriptor.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(declarationDescriptor)) + "]";
            if (str == null) {
                m6727E(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = declarationDescriptor.getClass().getSimpleName() + " " + declarationDescriptor.getName();
            if (str2 == null) {
                m6727E(6);
            }
            return str2;
        }
    }

    @Override // p160R6.Named2
    public Name2 getName() {
        Name2 name2 = this.f5743i;
        if (name2 == null) {
            m6727E(2);
        }
        return name2;
    }

    public String toString() {
        return m6728n0(this);
    }

    /* JADX INFO: renamed from: a */
    public DeclarationDescriptor mo3423a() {
        return this;
    }
}
