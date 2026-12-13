package p128M7;

import ch.qos.logback.core.joran.action.Action;
import p098J7.DeclarationDescriptor;
import p108K7.AnnotatedImpl;
import p108K7.Annotations3;
import p368i8.Name2;
import p401l8.DescriptorRenderer2;

/* JADX INFO: renamed from: M7.j, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor {

    /* JADX INFO: renamed from: i */
    public final Name2 f6940i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclarationDescriptorImpl(Annotations3 annotations3, Name2 name2) {
        super(annotations3);
        if (annotations3 == null) {
            m8033G(0);
        }
        if (name2 == null) {
            m8033G(1);
        }
        this.f6940i = name2;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8033G(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: u0 */
    public static String m8034u0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m8033G(4);
        }
        try {
            String str = DescriptorRenderer2.f37029j.mo34403q(declarationDescriptor) + "[" + declarationDescriptor.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(declarationDescriptor)) + "]";
            if (str == null) {
                m8033G(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = declarationDescriptor.getClass().getSimpleName() + " " + declarationDescriptor.getName();
            if (str2 == null) {
                m8033G(6);
            }
            return str2;
        }
    }

    @Override // p098J7.Named2
    public Name2 getName() {
        Name2 name2 = this.f6940i;
        if (name2 == null) {
            m8033G(2);
        }
        return name2;
    }

    public String toString() {
        return m8034u0(this);
    }

    /* JADX INFO: renamed from: a */
    public DeclarationDescriptor mo1426a() {
        return this;
    }
}
