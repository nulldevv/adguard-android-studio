package p412m8;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.TypeConstructor;
import p009A8.TypeUtils;
import p019B8.KotlinTypeChecker;
import p029C8.ErrorUtils;
import p068G7.KotlinBuiltIns;
import p068G7.UnsignedType3;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorWithSource;
import p098J7.DeclarationDescriptorWithVisibility;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.InterfaceC1011c0;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageViewDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.VariableDescriptor;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.SpecialNames;
import p456q8.DescriptorUtils2;

/* JADX INFO: renamed from: m8.f, reason: use source file name */
/* JADX INFO: compiled from: DescriptorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorUtils {

    /* JADX INFO: renamed from: a */
    public static final FqName f37445a = new FqName("kotlin.jvm.JvmName");

    /* JADX INFO: renamed from: A */
    public static boolean m35166A(DeclarationDescriptor declarationDescriptor) {
        return m35169D(declarationDescriptor, ClassKind.ENUM_CLASS);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m35167B(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(36);
        }
        return m35169D(declarationDescriptor, ClassKind.ENUM_ENTRY);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m35168C(DeclarationDescriptor declarationDescriptor) {
        return m35169D(declarationDescriptor, ClassKind.INTERFACE);
    }

    /* JADX INFO: renamed from: D */
    public static boolean m35169D(DeclarationDescriptor declarationDescriptor, ClassKind classKind) {
        if (classKind == null) {
            m35179a(37);
        }
        return (declarationDescriptor instanceof ClassDescriptor) && ((ClassDescriptor) declarationDescriptor).mo4438j() == classKind;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m35170E(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(1);
        }
        while (declarationDescriptor != null) {
            if (m35199u(declarationDescriptor) || m35203y(declarationDescriptor)) {
                return true;
            }
            declarationDescriptor = declarationDescriptor.mo1427b();
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m35171F(KotlinType2 kotlinType2, DeclarationDescriptor declarationDescriptor) {
        if (kotlinType2 == null) {
            m35179a(30);
        }
        if (declarationDescriptor == null) {
            m35179a(31);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r == null) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo1426a = classifierDescriptorMo290r.mo1426a();
        return (declarationDescriptorMo1426a instanceof ClassifierDescriptor) && (declarationDescriptor instanceof ClassifierDescriptor) && ((ClassifierDescriptor) declarationDescriptor).mo4437h().equals(((ClassifierDescriptor) declarationDescriptorMo1426a).mo4437h());
    }

    /* JADX INFO: renamed from: G */
    public static boolean m35172G(DeclarationDescriptor declarationDescriptor) {
        return (m35169D(declarationDescriptor, ClassKind.CLASS) || m35169D(declarationDescriptor, ClassKind.INTERFACE)) && ((ClassDescriptor) declarationDescriptor).mo1448k() == Modality.SEALED;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m35173H(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m35179a(28);
        }
        if (classDescriptor2 == null) {
            m35179a(29);
        }
        return m35174I(classDescriptor.mo6912r(), classDescriptor2.mo1426a());
    }

    /* JADX INFO: renamed from: I */
    public static boolean m35174I(KotlinType2 kotlinType2, DeclarationDescriptor declarationDescriptor) {
        if (kotlinType2 == null) {
            m35179a(32);
        }
        if (declarationDescriptor == null) {
            m35179a(33);
        }
        if (m35171F(kotlinType2, declarationDescriptor)) {
            return true;
        }
        Iterator<KotlinType2> it = kotlinType2.mo253J0().mo288p().iterator();
        while (it.hasNext()) {
            if (m35174I(it.next(), declarationDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m35175J(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor != null && (declarationDescriptor.mo1427b() instanceof PackageFragmentDescriptor);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m35176K(VariableDescriptor variableDescriptor, KotlinType2 kotlinType2) {
        if (variableDescriptor == null) {
            m35179a(66);
        }
        if (kotlinType2 == null) {
            m35179a(67);
        }
        if (variableDescriptor.mo1440c0() || KotlinType3.m314a(kotlinType2)) {
            return false;
        }
        if (TypeUtils.m570b(kotlinType2)) {
            return true;
        }
        KotlinBuiltIns kotlinBuiltInsM37637j = DescriptorUtils2.m37637j(variableDescriptor);
        if (!KotlinBuiltIns.m3951s0(kotlinType2)) {
            KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f560a;
            if (!kotlinTypeChecker.mo859c(kotlinBuiltInsM37637j.m3978W(), kotlinType2) && !kotlinTypeChecker.mo859c(kotlinBuiltInsM37637j.m3969K().mo6912r(), kotlinType2) && !kotlinTypeChecker.mo859c(kotlinBuiltInsM37637j.m3985i(), kotlinType2) && !UnsignedType3.m4030d(kotlinType2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    public static <D extends CallableMemberDescriptor> D m35177L(D d10) {
        if (d10 == null) {
            m35179a(59);
        }
        while (d10.mo1446j() == CallableMemberDescriptor.a.FAKE_OVERRIDE) {
            Collection<? extends CallableMemberDescriptor> collectionMo1441e = d10.mo1441e();
            if (collectionMo1441e.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + d10);
            }
            d10 = (D) collectionMo1441e.iterator().next();
        }
        return d10;
    }

    /* JADX INFO: renamed from: M */
    public static <D extends DeclarationDescriptorWithVisibility> D m35178M(D d10) {
        if (d10 == null) {
            m35179a(64);
        }
        if (d10 instanceof CallableMemberDescriptor) {
            return m35177L((CallableMemberDescriptor) d10);
        }
        if (d10 == null) {
            m35179a(65);
        }
        return d10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m35179a(int i10) {
        String str;
        int i11;
        switch (i10) {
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
        switch (i10) {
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
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
    public static boolean m35180b(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m35179a(16);
        }
        if (declarationDescriptor2 == null) {
            m35179a(17);
        }
        return m35185g(declarationDescriptor).equals(m35185g(declarationDescriptor2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static <D extends CallableDescriptor> void m35181c(D d10, Set<D> set) {
        if (d10 == null) {
            m35179a(73);
        }
        if (set == 0) {
            m35179a(74);
        }
        if (set.contains(d10)) {
            return;
        }
        Iterator<? extends CallableDescriptor> it = d10.mo1426a().mo1441e().iterator();
        while (it.hasNext()) {
            CallableDescriptor callableDescriptorMo1426a = it.next().mo1426a();
            m35181c(callableDescriptorMo1426a, set);
            set.add(callableDescriptorMo1426a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static <D extends CallableDescriptor> Set<D> m35182d(D d10) {
        if (d10 == null) {
            m35179a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m35181c(d10.mo1426a(), linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public static ClassDescriptor m35183e(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m35179a(45);
        }
        return m35184f(kotlinType2.mo253J0());
    }

    /* JADX INFO: renamed from: f */
    public static ClassDescriptor m35184f(TypeConstructor typeConstructor) {
        if (typeConstructor == null) {
            m35179a(46);
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) typeConstructor.mo290r();
        if (classDescriptor == null) {
            m35179a(47);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: g */
    public static ModuleDescriptor m35185g(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(21);
        }
        ModuleDescriptor moduleDescriptorM35187i = m35187i(declarationDescriptor);
        if (moduleDescriptorM35187i == null) {
            m35179a(22);
        }
        return moduleDescriptorM35187i;
    }

    /* JADX INFO: renamed from: h */
    public static ModuleDescriptor m35186h(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m35179a(20);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r == null) {
            return null;
        }
        return m35187i(classifierDescriptorMo290r);
    }

    /* JADX INFO: renamed from: i */
    public static ModuleDescriptor m35187i(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(23);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof ModuleDescriptor) {
                return (ModuleDescriptor) declarationDescriptor;
            }
            if (declarationDescriptor instanceof PackageViewDescriptor) {
                return ((PackageViewDescriptor) declarationDescriptor).mo6891o0();
            }
            declarationDescriptor = declarationDescriptor.mo1427b();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC1011c0 m35188j(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(82);
        }
        if (declarationDescriptor instanceof PropertySetterDescriptor) {
            declarationDescriptor = ((PropertySetterDescriptor) declarationDescriptor).mo6897v0();
        }
        if (declarationDescriptor instanceof DeclarationDescriptorWithSource) {
            InterfaceC1011c0 interfaceC1011c0Mo6905a = ((DeclarationDescriptorWithSource) declarationDescriptor).getSource().mo6905a();
            if (interfaceC1011c0Mo6905a == null) {
                m35179a(83);
            }
            return interfaceC1011c0Mo6905a;
        }
        InterfaceC1011c0 interfaceC1011c0 = InterfaceC1011c0.f5864a;
        if (interfaceC1011c0 == null) {
            m35179a(84);
        }
        return interfaceC1011c0;
    }

    /* JADX INFO: renamed from: k */
    public static DescriptorVisibility2 m35189k(ClassDescriptor classDescriptor, boolean z9) {
        if (classDescriptor == null) {
            m35179a(48);
        }
        ClassKind classKindMo4438j = classDescriptor.mo4438j();
        if (classKindMo4438j == ClassKind.ENUM_CLASS || classKindMo4438j.isSingleton()) {
            DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5885a;
            if (descriptorVisibility2 == null) {
                m35179a(49);
            }
            return descriptorVisibility2;
        }
        if (m35172G(classDescriptor)) {
            if (z9) {
                DescriptorVisibility2 descriptorVisibility3 = DescriptorVisibilities.f5887c;
                if (descriptorVisibility3 == null) {
                    m35179a(50);
                }
                return descriptorVisibility3;
            }
            DescriptorVisibility2 descriptorVisibility4 = DescriptorVisibilities.f5885a;
            if (descriptorVisibility4 == null) {
                m35179a(51);
            }
            return descriptorVisibility4;
        }
        if (m35199u(classDescriptor)) {
            DescriptorVisibility2 descriptorVisibility5 = DescriptorVisibilities.f5896l;
            if (descriptorVisibility5 == null) {
                m35179a(52);
            }
            return descriptorVisibility5;
        }
        DescriptorVisibility2 descriptorVisibility6 = DescriptorVisibilities.f5889e;
        if (descriptorVisibility6 == null) {
            m35179a(53);
        }
        return descriptorVisibility6;
    }

    /* JADX INFO: renamed from: l */
    public static ReceiverParameterDescriptor m35190l(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(0);
        }
        if (declarationDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptor).mo6914F0();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static FqNameUnsafe m35191m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(2);
        }
        FqName fqNameM35193o = m35193o(declarationDescriptor);
        return fqNameM35193o != null ? fqNameM35193o.m29873j() : m35194p(declarationDescriptor);
    }

    /* JADX INFO: renamed from: n */
    public static FqName m35192n(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(3);
        }
        FqName fqNameM35193o = m35193o(declarationDescriptor);
        if (fqNameM35193o == null) {
            fqNameM35193o = m35194p(declarationDescriptor).m29886l();
        }
        if (fqNameM35193o == null) {
            m35179a(4);
        }
        return fqNameM35193o;
    }

    /* JADX INFO: renamed from: o */
    public static FqName m35193o(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(5);
        }
        if ((declarationDescriptor instanceof ModuleDescriptor) || ErrorUtils.m1471m(declarationDescriptor)) {
            return FqName.f33758c;
        }
        if (declarationDescriptor instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor) declarationDescriptor).mo6890d();
        }
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor) declarationDescriptor).mo6879d();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static FqNameUnsafe m35194p(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(6);
        }
        FqNameUnsafe fqNameUnsafeM29877c = m35191m(declarationDescriptor.mo1427b()).m29877c(declarationDescriptor.getName());
        if (fqNameUnsafeM29877c == null) {
            m35179a(7);
        }
        return fqNameUnsafeM29877c;
    }

    /* JADX INFO: renamed from: q */
    public static <D extends DeclarationDescriptor> D m35195q(DeclarationDescriptor declarationDescriptor, Class<D> cls) {
        if (cls == null) {
            m35179a(18);
        }
        return (D) m35196r(declarationDescriptor, cls, true);
    }

    /* JADX INFO: renamed from: r */
    public static <D extends DeclarationDescriptor> D m35196r(DeclarationDescriptor declarationDescriptor, Class<D> cls, boolean z9) {
        if (cls == null) {
            m35179a(19);
        }
        if (declarationDescriptor == null) {
            return null;
        }
        if (z9) {
            declarationDescriptor = (D) declarationDescriptor.mo1427b();
        }
        while (declarationDescriptor != null) {
            if (cls.isInstance(declarationDescriptor)) {
                return (D) declarationDescriptor;
            }
            declarationDescriptor = (D) declarationDescriptor.mo1427b();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static ClassDescriptor m35197s(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m35179a(44);
        }
        Iterator<KotlinType2> it = classDescriptor.mo4437h().mo288p().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorM35183e = m35183e(it.next());
            if (classDescriptorM35183e.mo4438j() != ClassKind.INTERFACE) {
                return classDescriptorM35183e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m35198t(DeclarationDescriptor declarationDescriptor) {
        return m35169D(declarationDescriptor, ClassKind.ANNOTATION_CLASS);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m35199u(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m35179a(34);
        }
        return m35200v(declarationDescriptor) && declarationDescriptor.getName().equals(SpecialNames.f33775b);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m35200v(DeclarationDescriptor declarationDescriptor) {
        return m35169D(declarationDescriptor, ClassKind.CLASS);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m35201w(DeclarationDescriptor declarationDescriptor) {
        return m35200v(declarationDescriptor) || m35166A(declarationDescriptor);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m35202x(DeclarationDescriptor declarationDescriptor) {
        return m35169D(declarationDescriptor, ClassKind.OBJECT) && ((ClassDescriptor) declarationDescriptor).mo4443w();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m35203y(DeclarationDescriptor declarationDescriptor) {
        return (declarationDescriptor instanceof DeclarationDescriptorWithVisibility) && ((DeclarationDescriptorWithVisibility) declarationDescriptor).getVisibility() == DescriptorVisibilities.f5890f;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m35204z(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m35179a(26);
        }
        if (classDescriptor2 == null) {
            m35179a(27);
        }
        Iterator<KotlinType2> it = classDescriptor.mo4437h().mo288p().iterator();
        while (it.hasNext()) {
            if (m35171F(it.next(), classDescriptor2.mo1426a())) {
                return true;
            }
        }
        return false;
    }
}
