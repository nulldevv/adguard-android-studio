package p457u7;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.TypeConstructor;
import p080I7.TypeUtils;
import p089J7.KotlinTypeChecker;
import p098K7.ErrorUtils;
import p133O6.KotlinBuiltIns;
import p133O6.UnsignedType3;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorWithSource;
import p160R6.DeclarationDescriptorWithVisibility;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.InterfaceC1318c0;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageViewDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.VariableDescriptor;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.SpecialNames;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: u7.f, reason: use source file name */
/* JADX INFO: compiled from: DescriptorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorUtils {

    /* JADX INFO: renamed from: a */
    public static final FqName f21019a = new FqName("kotlin.jvm.JvmName");

    /* JADX INFO: renamed from: A */
    public static boolean m25293A(DeclarationDescriptor declarationDescriptor) {
        return m25296D(declarationDescriptor, ClassKind.ENUM_CLASS);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m25294B(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(36);
        }
        return m25296D(declarationDescriptor, ClassKind.ENUM_ENTRY);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m25295C(DeclarationDescriptor declarationDescriptor) {
        return m25296D(declarationDescriptor, ClassKind.INTERFACE);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m25296D(DeclarationDescriptor declarationDescriptor, ClassKind classKind) {
        if (classKind == null) {
            m25306a(37);
        }
        return (declarationDescriptor instanceof ClassDescriptor) && ((ClassDescriptor) declarationDescriptor).mo1812j() == classKind;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m25297E(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(1);
        }
        while (declarationDescriptor != null) {
            if (m25326u(declarationDescriptor) || m25330y(declarationDescriptor)) {
                return true;
            }
            declarationDescriptor = declarationDescriptor.mo1806b();
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m25298F(KotlinType2 kotlinType2, DeclarationDescriptor declarationDescriptor) {
        if (kotlinType2 == null) {
            m25306a(30);
        }
        if (declarationDescriptor == null) {
            m25306a(31);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        if (classifierDescriptorMo1837q == null) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo3423a = classifierDescriptorMo1837q.mo3423a();
        return (declarationDescriptorMo3423a instanceof ClassifierDescriptor) && (declarationDescriptor instanceof ClassifierDescriptor) && ((ClassifierDescriptor) declarationDescriptor).mo1811h().equals(((ClassifierDescriptor) declarationDescriptorMo3423a).mo1811h());
    }

    /* JADX INFO: renamed from: G */
    public static boolean m25299G(DeclarationDescriptor declarationDescriptor) {
        return (m25296D(declarationDescriptor, ClassKind.CLASS) || m25296D(declarationDescriptor, ClassKind.INTERFACE)) && ((ClassDescriptor) declarationDescriptor).mo1813k() == Modality.SEALED;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m25300H(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m25306a(28);
        }
        if (classDescriptor2 == null) {
            m25306a(29);
        }
        return m25301I(classDescriptor.mo1936r(), classDescriptor2.mo3423a());
    }

    /* JADX INFO: renamed from: I */
    public static boolean m25301I(KotlinType2 kotlinType2, DeclarationDescriptor declarationDescriptor) {
        if (kotlinType2 == null) {
            m25306a(32);
        }
        if (declarationDescriptor == null) {
            m25306a(33);
        }
        if (m25298F(kotlinType2, declarationDescriptor)) {
            return true;
        }
        Iterator<KotlinType2> it = kotlinType2.mo2485J0().mo2520o().iterator();
        while (it.hasNext()) {
            if (m25301I(it.next(), declarationDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m25302J(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor != null && (declarationDescriptor.mo1806b() instanceof PackageFragmentDescriptor);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m25303K(VariableDescriptor variableDescriptor, KotlinType2 kotlinType2) {
        if (variableDescriptor == null) {
            m25306a(66);
        }
        if (kotlinType2 == null) {
            m25306a(67);
        }
        if (variableDescriptor.mo3435f0() || KotlinType3.m2544a(kotlinType2)) {
            return false;
        }
        if (TypeUtils.m2797b(kotlinType2)) {
            return true;
        }
        KotlinBuiltIns kotlinBuiltInsM26262j = DescriptorUtils2.m26262j(variableDescriptor);
        if (!KotlinBuiltIns.m4892s0(kotlinType2)) {
            KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f2458a;
            if (!kotlinTypeChecker.mo3044b(kotlinBuiltInsM26262j.m4919W(), kotlinType2) && !kotlinTypeChecker.mo3044b(kotlinBuiltInsM26262j.m4910K().mo1936r(), kotlinType2) && !kotlinTypeChecker.mo3044b(kotlinBuiltInsM26262j.m4926i(), kotlinType2) && !UnsignedType3.m4971d(kotlinType2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    public static <D extends CallableMemberDescriptor> D m25304L(D d9) {
        if (d9 == null) {
            m25306a(59);
        }
        while (d9.mo3439j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
            Collection<? extends CallableMemberDescriptor> collectionMo3434e = d9.mo3434e();
            if (collectionMo3434e.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d9);
            }
            d9 = (D) collectionMo3434e.iterator().next();
        }
        return d9;
    }

    /* JADX INFO: renamed from: M */
    public static <D extends DeclarationDescriptorWithVisibility> D m25305M(D d9) {
        if (d9 == null) {
            m25306a(64);
        }
        if (d9 instanceof CallableMemberDescriptor) {
            return m25304L((CallableMemberDescriptor) d9);
        }
        if (d9 == null) {
            m25306a(65);
        }
        return d9;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25306a(int i9) {
        String str;
        int i10;
        switch (i9) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case 60:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SyslogConstants.LOG_NTP /* 96 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i9) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case 60:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SyslogConstants.LOG_NTP /* 96 */:
                i10 = 2;
                break;
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 59:
            case 61:
            case 64:
            case 82:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case 60:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SyslogConstants.LOG_NTP /* 96 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case 68:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                objArr[0] = "innerClassName";
                break;
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[0] = "location";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                objArr[0] = "variable";
                break;
            case 71:
                objArr[0] = "f";
                break;
            case 73:
                objArr[0] = "current";
                break;
            case 74:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = Action.SCOPE_ATTRIBUTE;
                break;
            case SyslogConstants.LOG_FTP /* 88 */:
            case 91:
            case 93:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i9) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 60:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 83:
            case 84:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case 89:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case SyslogConstants.LOG_NTP /* 96 */:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i9) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case 60:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SyslogConstants.LOG_NTP /* 96 */:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 71:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 73:
            case 74:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 82:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i9) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case 60:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 76:
            case 83:
            case 84:
            case 86:
            case 89:
            case 94:
            case SyslogConstants.LOG_NTP /* 96 */:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25307b(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m25306a(16);
        }
        if (declarationDescriptor2 == null) {
            m25306a(17);
        }
        return m25312g(declarationDescriptor).equals(m25312g(declarationDescriptor2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static <D extends CallableDescriptor> void m25308c(D d9, Set<D> set) {
        if (d9 == null) {
            m25306a(73);
        }
        if (set == 0) {
            m25306a(74);
        }
        if (set.contains(d9)) {
            return;
        }
        Iterator<? extends CallableDescriptor> it = d9.mo3423a().mo3434e().iterator();
        while (it.hasNext()) {
            CallableDescriptor callableDescriptorMo3423a = it.next().mo3423a();
            m25308c(callableDescriptorMo3423a, set);
            set.add(callableDescriptorMo3423a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static <D extends CallableDescriptor> Set<D> m25309d(D d9) {
        if (d9 == null) {
            m25306a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m25308c(d9.mo3423a(), linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public static ClassDescriptor m25310e(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m25306a(45);
        }
        return m25311f(kotlinType2.mo2485J0());
    }

    /* JADX INFO: renamed from: f */
    public static ClassDescriptor m25311f(TypeConstructor typeConstructor) {
        if (typeConstructor == null) {
            m25306a(46);
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) typeConstructor.mo1837q();
        if (classDescriptor == null) {
            m25306a(47);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: g */
    public static ModuleDescriptor m25312g(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(21);
        }
        ModuleDescriptor moduleDescriptorM25314i = m25314i(declarationDescriptor);
        if (moduleDescriptorM25314i == null) {
            m25306a(22);
        }
        return moduleDescriptorM25314i;
    }

    /* JADX INFO: renamed from: h */
    public static ModuleDescriptor m25313h(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m25306a(20);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        if (classifierDescriptorMo1837q == null) {
            return null;
        }
        return m25314i(classifierDescriptorMo1837q);
    }

    /* JADX INFO: renamed from: i */
    public static ModuleDescriptor m25314i(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(23);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof ModuleDescriptor) {
                return (ModuleDescriptor) declarationDescriptor;
            }
            if (declarationDescriptor instanceof PackageViewDescriptor) {
                return ((PackageViewDescriptor) declarationDescriptor).mo5776s0();
            }
            declarationDescriptor = declarationDescriptor.mo1806b();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC1318c0 m25315j(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(82);
        }
        if (declarationDescriptor instanceof PropertySetterDescriptor) {
            declarationDescriptor = ((PropertySetterDescriptor) declarationDescriptor).mo5781z0();
        }
        if (declarationDescriptor instanceof DeclarationDescriptorWithSource) {
            InterfaceC1318c0 interfaceC1318c0Mo5789a = ((DeclarationDescriptorWithSource) declarationDescriptor).getSource().mo5789a();
            if (interfaceC1318c0Mo5789a == null) {
                m25306a(83);
            }
            return interfaceC1318c0Mo5789a;
        }
        InterfaceC1318c0 interfaceC1318c0 = InterfaceC1318c0.f5101a;
        if (interfaceC1318c0 == null) {
            m25306a(84);
        }
        return interfaceC1318c0;
    }

    /* JADX INFO: renamed from: k */
    public static DescriptorVisibility2 m25316k(ClassDescriptor classDescriptor, boolean z9) {
        if (classDescriptor == null) {
            m25306a(48);
        }
        ClassKind classKindMo1812j = classDescriptor.mo1812j();
        if (classKindMo1812j == ClassKind.ENUM_CLASS || classKindMo1812j.isSingleton()) {
            DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5122a;
            if (descriptorVisibility2 == null) {
                m25306a(49);
            }
            return descriptorVisibility2;
        }
        if (m25299G(classDescriptor)) {
            if (z9) {
                DescriptorVisibility2 descriptorVisibility3 = DescriptorVisibilities.f5124c;
                if (descriptorVisibility3 == null) {
                    m25306a(50);
                }
                return descriptorVisibility3;
            }
            DescriptorVisibility2 descriptorVisibility4 = DescriptorVisibilities.f5122a;
            if (descriptorVisibility4 == null) {
                m25306a(51);
            }
            return descriptorVisibility4;
        }
        if (m25326u(classDescriptor)) {
            DescriptorVisibility2 descriptorVisibility5 = DescriptorVisibilities.f5133l;
            if (descriptorVisibility5 == null) {
                m25306a(52);
            }
            return descriptorVisibility5;
        }
        DescriptorVisibility2 descriptorVisibility6 = DescriptorVisibilities.f5126e;
        if (descriptorVisibility6 == null) {
            m25306a(53);
        }
        return descriptorVisibility6;
    }

    /* JADX INFO: renamed from: l */
    public static ReceiverParameterDescriptor m25317l(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(0);
        }
        if (declarationDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptor).mo5798F0();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static FqNameUnsafe m25318m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(2);
        }
        FqName fqNameM25320o = m25320o(declarationDescriptor);
        return fqNameM25320o != null ? fqNameM25320o.m23570j() : m25321p(declarationDescriptor);
    }

    /* JADX INFO: renamed from: n */
    public static FqName m25319n(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(3);
        }
        FqName fqNameM25320o = m25320o(declarationDescriptor);
        if (fqNameM25320o == null) {
            fqNameM25320o = m25321p(declarationDescriptor).m23583l();
        }
        if (fqNameM25320o == null) {
            m25306a(4);
        }
        return fqNameM25320o;
    }

    /* JADX INFO: renamed from: o */
    public static FqName m25320o(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(5);
        }
        if ((declarationDescriptor instanceof ModuleDescriptor) || ErrorUtils.m3456m(declarationDescriptor)) {
            return FqName.f19896c;
        }
        if (declarationDescriptor instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor) declarationDescriptor).mo5774d();
        }
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor) declarationDescriptor).mo5767d();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static FqNameUnsafe m25321p(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(6);
        }
        FqNameUnsafe fqNameUnsafeM23574c = m25318m(declarationDescriptor.mo1806b()).m23574c(declarationDescriptor.getName());
        if (fqNameUnsafeM23574c == null) {
            m25306a(7);
        }
        return fqNameUnsafeM23574c;
    }

    /* JADX INFO: renamed from: q */
    public static <D extends DeclarationDescriptor> D m25322q(DeclarationDescriptor declarationDescriptor, Class<D> cls) {
        if (cls == null) {
            m25306a(18);
        }
        return (D) m25323r(declarationDescriptor, cls, true);
    }

    /* JADX INFO: renamed from: r */
    public static <D extends DeclarationDescriptor> D m25323r(DeclarationDescriptor declarationDescriptor, Class<D> cls, boolean z9) {
        if (cls == null) {
            m25306a(19);
        }
        if (declarationDescriptor == null) {
            return null;
        }
        if (z9) {
            declarationDescriptor = (D) declarationDescriptor.mo1806b();
        }
        while (declarationDescriptor != null) {
            if (cls.isInstance(declarationDescriptor)) {
                return (D) declarationDescriptor;
            }
            declarationDescriptor = (D) declarationDescriptor.mo1806b();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static ClassDescriptor m25324s(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m25306a(44);
        }
        Iterator<KotlinType2> it = classDescriptor.mo1811h().mo2520o().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorM25310e = m25310e(it.next());
            if (classDescriptorM25310e.mo1812j() != ClassKind.INTERFACE) {
                return classDescriptorM25310e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m25325t(DeclarationDescriptor declarationDescriptor) {
        return m25296D(declarationDescriptor, ClassKind.ANNOTATION_CLASS);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m25326u(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m25306a(34);
        }
        return m25327v(declarationDescriptor) && declarationDescriptor.getName().equals(SpecialNames.f19913b);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m25327v(DeclarationDescriptor declarationDescriptor) {
        return m25296D(declarationDescriptor, ClassKind.CLASS);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m25328w(DeclarationDescriptor declarationDescriptor) {
        return m25327v(declarationDescriptor) || m25293A(declarationDescriptor);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m25329x(DeclarationDescriptor declarationDescriptor) {
        return m25296D(declarationDescriptor, ClassKind.OBJECT) && ((ClassDescriptor) declarationDescriptor).mo1817v();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m25330y(DeclarationDescriptor declarationDescriptor) {
        return (declarationDescriptor instanceof DeclarationDescriptorWithVisibility) && ((DeclarationDescriptorWithVisibility) declarationDescriptor).getVisibility() == DescriptorVisibilities.f5127f;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m25331z(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m25306a(26);
        }
        if (classDescriptor2 == null) {
            m25306a(27);
        }
        Iterator<KotlinType2> it = classDescriptor.mo1811h().mo2520o().iterator();
        while (it.hasNext()) {
            if (m25298F(it.next(), classDescriptor2.mo3423a())) {
                return true;
            }
        }
        return false;
    }
}
