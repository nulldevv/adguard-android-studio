package p133O6;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.location.LocationRequestCompat;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p071H7.StorageManager;
import p071H7.storage3;
import p071H7.storage5;
import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes3;
import p080I7.TypeConstructor;
import p080I7.TypeProjectionImpl;
import p080I7.TypeUtils;
import p080I7.Variance;
import p142P6.BuiltInFictitiousFunctionClassFactory;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentDescriptor;
import p160R6.PackageViewDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.descriptorUtil;
import p160R6.findClassInModule;
import p169S6.Annotations3;
import p178T6.AdditionalClassPartsProvider;
import p178T6.ClassDescriptorFactory;
import p178T6.PlatformDependentDeclarationFilter;
import p187U6.ModuleDescriptorImpl3;
import p232Z6.LookupLocation3;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: O6.h, reason: use source file name */
/* JADX INFO: compiled from: KotlinBuiltIns.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinBuiltIns {

    /* JADX INFO: renamed from: g */
    public static final Name2 f4025g = Name2.m23596m("<built-ins module>");

    /* JADX INFO: renamed from: a */
    public ModuleDescriptorImpl3 f4026a;

    /* JADX INFO: renamed from: b */
    public storage5<ModuleDescriptorImpl3> f4027b;

    /* JADX INFO: renamed from: c */
    public final storage5<e> f4028c;

    /* JADX INFO: renamed from: d */
    public final storage5<Collection<PackageViewDescriptor>> f4029d;

    /* JADX INFO: renamed from: e */
    public final storage3<Name2, ClassDescriptor> f4030e;

    /* JADX INFO: renamed from: f */
    public final StorageManager f4031f;

    /* JADX INFO: renamed from: O6.h$a */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class a implements InterfaceC0107a<Collection<PackageViewDescriptor>> {
        public a() {
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<PackageViewDescriptor> invoke() {
            return Arrays.asList(KotlinBuiltIns.this.m4935r().mo3427r0(StandardNames.f4086y), KotlinBuiltIns.this.m4935r().mo3427r0(StandardNames.f4056A), KotlinBuiltIns.this.m4935r().mo3427r0(StandardNames.f4057B), KotlinBuiltIns.this.m4935r().mo3427r0(StandardNames.f4087z));
        }
    }

    /* JADX INFO: renamed from: O6.h$b */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class b implements InterfaceC0107a<e> {
        public b() {
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(PrimitiveType.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                KotlinType4 kotlinType4M4934q = KotlinBuiltIns.this.m4934q(primitiveType.getTypeName().m23597e());
                KotlinType4 kotlinType4M4934q2 = KotlinBuiltIns.this.m4934q(primitiveType.getArrayTypeName().m23597e());
                enumMap.put(primitiveType, kotlinType4M4934q2);
                map.put(kotlinType4M4934q, kotlinType4M4934q2);
                map2.put(kotlinType4M4934q2, kotlinType4M4934q);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* JADX INFO: renamed from: O6.h$c */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class c implements Function1<Name2, ClassDescriptor> {
        public c() {
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor invoke(Name2 name2) {
            ClassifierDescriptor classifierDescriptorMo386e = KotlinBuiltIns.this.m4936s().mo386e(name2, LookupLocation3.FROM_BUILTINS);
            if (classifierDescriptorMo386e == null) {
                throw new AssertionError("Built-in class " + StandardNames.f4086y.m23563c(name2) + " is not found");
            }
            if (classifierDescriptorMo386e instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo386e;
            }
            throw new AssertionError("Must be a class descriptor " + name2 + ", but was " + classifierDescriptorMo386e);
        }
    }

    /* JADX INFO: renamed from: O6.h$d */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class d implements InterfaceC0107a<Void> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ModuleDescriptorImpl3 f4035e;

        public d(ModuleDescriptorImpl3 moduleDescriptorImpl3) {
            this.f4035e = moduleDescriptorImpl3;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (KotlinBuiltIns.this.f4026a == null) {
                KotlinBuiltIns.this.f4026a = this.f4035e;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + KotlinBuiltIns.this.f4026a + " (attempting to reset to " + this.f4035e + ")");
        }
    }

    /* JADX INFO: renamed from: O6.h$e */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final Map<PrimitiveType, KotlinType4> f4037a;

        /* JADX INFO: renamed from: b */
        public final Map<KotlinType2, KotlinType4> f4038b;

        /* JADX INFO: renamed from: c */
        public final Map<KotlinType4, KotlinType4> f4039c;

        public /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m4948a(int i9) {
            Object[] objArr = new Object[3];
            if (i9 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i9 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public e(Map<PrimitiveType, KotlinType4> map, Map<KotlinType2, KotlinType4> map2, Map<KotlinType4, KotlinType4> map3) {
            if (map == null) {
                m4948a(0);
            }
            if (map2 == null) {
                m4948a(1);
            }
            if (map3 == null) {
                m4948a(2);
            }
            this.f4037a = map;
            this.f4038b = map2;
            this.f4039c = map3;
        }
    }

    public KotlinBuiltIns(StorageManager storageManager) {
        if (storageManager == null) {
            m4869a(0);
        }
        this.f4031f = storageManager;
        this.f4029d = storageManager.mo2302a(new a());
        this.f4028c = storageManager.mo2302a(new b());
        this.f4030e = storageManager.mo2308g(new c());
    }

    /* JADX INFO: renamed from: A */
    public static KotlinType2 m4861A(KotlinType2 kotlinType2, ModuleDescriptor moduleDescriptor) {
        ClassId classIdM26263k;
        ClassId classIdM4972a;
        ClassDescriptor classDescriptorM5866a;
        if (kotlinType2 == null) {
            m4869a(72);
        }
        if (moduleDescriptor == null) {
            m4869a(73);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        if (classifierDescriptorMo1837q == null) {
            return null;
        }
        UnsignedType3 unsignedType3 = UnsignedType3.f4179a;
        if (!unsignedType3.m4973b(classifierDescriptorMo1837q.getName()) || (classIdM26263k = DescriptorUtils2.m26263k(classifierDescriptorMo1837q)) == null || (classIdM4972a = unsignedType3.m4972a(classIdM26263k)) == null || (classDescriptorM5866a = findClassInModule.m5866a(moduleDescriptor, classIdM4972a)) == null) {
            return null;
        }
        return classDescriptorM5866a.mo1936r();
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m4862A0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(130);
        }
        return m4882i0(kotlinType2, StandardNames.a.f4099F0.m23570j());
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m4863B0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m4869a(10);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor) declarationDescriptor).mo5767d().m23569i(StandardNames.f4085x);
            }
            declarationDescriptor = declarationDescriptor.mo1806b();
        }
        return false;
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m4864C0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(143);
        }
        return m4886m0(kotlinType2, StandardNames.a.f4136f);
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m4865D0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(133);
        }
        return m4897x0(kotlinType2) || m4862A0(kotlinType2) || m4898y0(kotlinType2) || m4899z0(kotlinType2);
    }

    /* JADX INFO: renamed from: N */
    public static PrimitiveType m4866N(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(93);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        if (classifierDescriptorMo1837q == null) {
            return null;
        }
        return m4867P(classifierDescriptorMo1837q);
    }

    /* JADX INFO: renamed from: P */
    public static PrimitiveType m4867P(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m4869a(78);
        }
        if (StandardNames.a.f4107J0.contains(declarationDescriptor.getName())) {
            return StandardNames.a.f4111L0.get(DescriptorUtils.m25318m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public static PrimitiveType m4868S(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m4869a(77);
        }
        if (StandardNames.a.f4105I0.contains(declarationDescriptor.getName())) {
            return StandardNames.a.f4109K0.get(DescriptorUtils.m25318m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m4869a(int i9) {
        String str;
        int i10;
        switch (i9) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case 68:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i9) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
                i10 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case 68:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
            case 73:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 77:
            case 78:
            case 90:
            case 97:
            case 104:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
            case 147:
            case 148:
            case 150:
            case 158:
            case 159:
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
            case 161:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 99:
            case TypedValues.TYPE_TARGET /* 101 */:
            case 103:
            case 105:
            case 107:
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case 89:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case SyslogConstants.LOG_NTP /* 96 */:
            case 98:
            case 100:
            case 106:
            case 110:
            case 111:
            case SyslogConstants.LOG_ALERT /* 112 */:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case SyslogConstants.LOG_CLOCK /* 120 */:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 143:
            case 145:
            case 146:
            case 149:
            case 151:
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 163:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
                objArr[0] = "arrayType";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
                objArr[0] = "notNullArrayType";
                break;
            case 74:
                objArr[0] = "primitiveType";
                break;
            case 76:
                objArr[0] = "kotlinType";
                break;
            case 79:
            case 83:
                objArr[0] = "projectionType";
                break;
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 84:
            case 86:
                objArr[0] = "argument";
                break;
            case 81:
                objArr[0] = "annotations";
                break;
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
                objArr[0] = "typeConstructor";
                break;
            case 113:
                objArr[0] = "classDescriptor";
                break;
            case 162:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i9) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case 68:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKType";
                break;
            case 23:
                objArr[1] = "getKCallable";
                break;
            case 24:
                objArr[1] = "getKProperty";
                break;
            case 25:
                objArr[1] = "getKProperty0";
                break;
            case 26:
                objArr[1] = "getKProperty1";
                break;
            case 27:
                objArr[1] = "getKProperty2";
                break;
            case 28:
                objArr[1] = "getKMutableProperty0";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[1] = "getKMutableProperty1";
                break;
            case 30:
                objArr[1] = "getKMutableProperty2";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[1] = "getIterator";
                break;
            case 32:
                objArr[1] = "getIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterable";
                break;
            case 34:
                objArr[1] = "getMutableIterator";
                break;
            case 35:
                objArr[1] = "getCollection";
                break;
            case 36:
                objArr[1] = "getMutableCollection";
                break;
            case 37:
                objArr[1] = "getList";
                break;
            case 38:
                objArr[1] = "getMutableList";
                break;
            case 39:
                objArr[1] = "getSet";
                break;
            case 40:
                objArr[1] = "getMutableSet";
                break;
            case 41:
                objArr[1] = "getMap";
                break;
            case 42:
                objArr[1] = "getMutableMap";
                break;
            case 43:
                objArr[1] = "getMapEntry";
                break;
            case 44:
                objArr[1] = "getMutableMapEntry";
                break;
            case 45:
                objArr[1] = "getListIterator";
                break;
            case 46:
                objArr[1] = "getMutableListIterator";
                break;
            case 48:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                objArr[1] = "getNothingType";
                break;
            case 50:
                objArr[1] = "getNullableNothingType";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                objArr[1] = "getAnyType";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                objArr[1] = "getNullableAnyType";
                break;
            case 53:
                objArr[1] = "getDefaultBound";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case SyslogConstants.LOG_NEWS /* 56 */:
                objArr[1] = "getNumberType";
                break;
            case 57:
                objArr[1] = "getByteType";
                break;
            case 58:
                objArr[1] = "getShortType";
                break;
            case 59:
                objArr[1] = "getIntType";
                break;
            case 60:
                objArr[1] = "getLongType";
                break;
            case 61:
                objArr[1] = "getFloatType";
                break;
            case 62:
                objArr[1] = "getDoubleType";
                break;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                objArr[1] = "getCharType";
                break;
            case 64:
                objArr[1] = "getBooleanType";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                objArr[1] = "getUnitType";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
                objArr[1] = "getStringType";
                break;
            case 67:
                objArr[1] = "getIterableType";
                break;
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
                objArr[1] = "getArrayElementType";
                break;
            case 75:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case 82:
            case 85:
                objArr[1] = "getArrayType";
                break;
            case 87:
                objArr[1] = "getEnumType";
                break;
            case SyslogConstants.LOG_FTP /* 88 */:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i9) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 74:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 76:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 77:
            case 94:
                objArr[2] = "getPrimitiveType";
                break;
            case 78:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 83:
            case 84:
                objArr[2] = "getArrayType";
                break;
            case 86:
                objArr[2] = "getEnumType";
                break;
            case 89:
                objArr[2] = "isArray";
                break;
            case 90:
            case 91:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 92:
                objArr[2] = "isPrimitiveArray";
                break;
            case 93:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 95:
                objArr[2] = "isPrimitiveType";
                break;
            case SyslogConstants.LOG_NTP /* 96 */:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 97:
                objArr[2] = "isPrimitiveClass";
                break;
            case 98:
            case 99:
            case 100:
            case TypedValues.TYPE_TARGET /* 101 */:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY /* 102 */:
            case 103:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 104:
            case 105:
                objArr[2] = "classFqNameEquals";
                break;
            case 106:
            case 107:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
            case 110:
                objArr[2] = "isAny";
                break;
            case 111:
            case 113:
                objArr[2] = "isBoolean";
                break;
            case SyslogConstants.LOG_ALERT /* 112 */:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 114:
                objArr[2] = "isNumber";
                break;
            case 115:
                objArr[2] = "isChar";
                break;
            case 116:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 117:
                objArr[2] = "isInt";
                break;
            case 118:
                objArr[2] = "isByte";
                break;
            case 119:
                objArr[2] = "isLong";
                break;
            case SyslogConstants.LOG_CLOCK /* 120 */:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 121:
                objArr[2] = "isShort";
                break;
            case 122:
                objArr[2] = "isFloat";
                break;
            case 123:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 124:
                objArr[2] = "isDouble";
                break;
            case 125:
                objArr[2] = "isUByte";
                break;
            case 126:
                objArr[2] = "isUShort";
                break;
            case 127:
                objArr[2] = "isUInt";
                break;
            case 128:
                objArr[2] = "isULong";
                break;
            case 129:
                objArr[2] = "isUByteArray";
                break;
            case 130:
                objArr[2] = "isUShortArray";
                break;
            case 131:
                objArr[2] = "isUIntArray";
                break;
            case 132:
                objArr[2] = "isULongArray";
                break;
            case 133:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 134:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 135:
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 137:
                objArr[2] = "isNothing";
                break;
            case 138:
                objArr[2] = "isNullableNothing";
                break;
            case 139:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 140:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 141:
                objArr[2] = "isNullableAny";
                break;
            case 142:
                objArr[2] = "isDefaultBound";
                break;
            case 143:
                objArr[2] = "isUnit";
                break;
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 145:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 146:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 147:
                objArr[2] = "isMemberOfAny";
                break;
            case 148:
            case 149:
                objArr[2] = "isEnum";
                break;
            case 150:
            case 151:
                objArr[2] = "isComparable";
                break;
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 153:
                objArr[2] = "isListOrNullableList";
                break;
            case 154:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 155:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 156:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 157:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 158:
                objArr[2] = "isThrowable";
                break;
            case 159:
                objArr[2] = "isKClass";
                break;
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 161:
                objArr[2] = "isCloneable";
                break;
            case 162:
                objArr[2] = "isDeprecated";
                break;
            case 163:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i9) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case 53:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
            case 64:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_WRAP_BEHAVIOR_IN_PARENT /* 66 */:
            case 67:
            case 69:
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
            case 71:
            case 75:
            case 82:
            case 85:
            case 87:
            case SyslogConstants.LOG_FTP /* 88 */:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case 68:
            case SyslogConstants.LOG_CRON /* 72 */:
            case 73:
            case 74:
            case 76:
            case 77:
            case 78:
            case 79:
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
            case 81:
            case 83:
            case 84:
            case 86:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m4870a0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m4869a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY);
        }
        return m4877e(classDescriptor, StandardNames.a.f4128b);
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m4872b0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(140);
        }
        return m4881h0(kotlinType2, StandardNames.a.f4128b);
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m4874c0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(89);
        }
        return m4881h0(kotlinType2, StandardNames.a.f4142i);
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m4876d0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(91);
        }
        return m4874c0(kotlinType2) || m4890q0(kotlinType2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m4877e(ClassifierDescriptor classifierDescriptor, FqNameUnsafe fqNameUnsafe) {
        if (classifierDescriptor == null) {
            m4869a(104);
        }
        if (fqNameUnsafe == null) {
            m4869a(105);
        }
        return classifierDescriptor.getName().equals(fqNameUnsafe.m23580i()) && fqNameUnsafe.equals(DescriptorUtils.m25318m(classifierDescriptor));
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m4878e0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m4869a(90);
        }
        return m4877e(classDescriptor, StandardNames.a.f4142i) || m4867P(classDescriptor) != null;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m4879f0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(111);
        }
        return m4882i0(kotlinType2, StandardNames.a.f4144j);
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m4880g0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m4869a(9);
        }
        return DescriptorUtils.m25323r(declarationDescriptor, BuiltInsPackageFragment.class, false) != null;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m4881h0(KotlinType2 kotlinType2, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType2 == null) {
            m4869a(98);
        }
        if (fqNameUnsafe == null) {
            m4869a(99);
        }
        return m4896w0(kotlinType2.mo2485J0(), fqNameUnsafe);
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m4882i0(KotlinType2 kotlinType2, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType2 == null) {
            m4869a(135);
        }
        if (fqNameUnsafe == null) {
            m4869a(SyslogConstants.LOG_LOCAL1);
        }
        return m4881h0(kotlinType2, fqNameUnsafe) && !kotlinType2.mo2486K0();
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m4883j0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(142);
        }
        return m4889p0(kotlinType2);
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m4884k0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m4869a(162);
        }
        if (declarationDescriptor.mo3423a().getAnnotations().mo1765T(StandardNames.a.f4174y)) {
            return true;
        }
        if (!(declarationDescriptor instanceof PropertyDescriptor2)) {
            return false;
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) declarationDescriptor;
        boolean zMo3435f0 = propertyDescriptor2.mo3435f0();
        PropertyGetterDescriptor getter = propertyDescriptor2.getGetter();
        PropertySetterDescriptor setter = propertyDescriptor2.getSetter();
        if (getter != null && m4884k0(getter)) {
            if (!zMo3435f0) {
                return true;
            }
            if (setter != null && m4884k0(setter)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m4885l0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m4869a(159);
        }
        return m4877e(classDescriptor, StandardNames.a.f4145j0);
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m4886m0(KotlinType2 kotlinType2, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType2 == null) {
            m4869a(106);
        }
        if (fqNameUnsafe == null) {
            m4869a(107);
        }
        return !kotlinType2.mo2486K0() && m4881h0(kotlinType2, fqNameUnsafe);
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m4887n0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(137);
        }
        return m4888o0(kotlinType2) && !TypeUtils.m2807l(kotlinType2);
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m4888o0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(139);
        }
        return m4881h0(kotlinType2, StandardNames.a.f4130c);
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m4889p0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(141);
        }
        return m4872b0(kotlinType2) && kotlinType2.mo2486K0();
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m4890q0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(92);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        return (classifierDescriptorMo1837q == null || m4867P(classifierDescriptorMo1837q) == null) ? false : true;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m4891r0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m4869a(97);
        }
        return m4868S(classDescriptor) != null;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m4892s0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(95);
        }
        return !kotlinType2.mo2486K0() && m4893t0(kotlinType2);
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m4893t0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(96);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        return (classifierDescriptorMo1837q instanceof ClassDescriptor) && m4891r0((ClassDescriptor) classifierDescriptorMo1837q);
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m4894u0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m4869a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        return m4877e(classDescriptor, StandardNames.a.f4128b) || m4877e(classDescriptor, StandardNames.a.f4130c);
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m4895v0(KotlinType2 kotlinType2) {
        return kotlinType2 != null && m4886m0(kotlinType2, StandardNames.a.f4140h);
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m4896w0(TypeConstructor typeConstructor, FqNameUnsafe fqNameUnsafe) {
        if (typeConstructor == null) {
            m4869a(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
        }
        if (fqNameUnsafe == null) {
            m4869a(103);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = typeConstructor.mo1837q();
        return (classifierDescriptorMo1837q instanceof ClassDescriptor) && m4877e(classifierDescriptorMo1837q, fqNameUnsafe);
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m4897x0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(129);
        }
        return m4882i0(kotlinType2, StandardNames.a.f4097E0.m23570j());
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m4898y0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(131);
        }
        return m4882i0(kotlinType2, StandardNames.a.f4101G0.m23570j());
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m4899z0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m4869a(132);
        }
        return m4882i0(kotlinType2, StandardNames.a.f4103H0.m23570j());
    }

    /* JADX INFO: renamed from: B */
    public KotlinType4 m4900B() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.FLOAT);
        if (kotlinType4M4915R == null) {
            m4869a(61);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: C */
    public ClassDescriptor m4901C(int i9) {
        return m4933p(StandardNames.m4959b(i9));
    }

    /* JADX INFO: renamed from: D */
    public KotlinType4 m4902D() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.INT);
        if (kotlinType4M4915R == null) {
            m4869a(59);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: E */
    public ClassDescriptor m4903E() {
        ClassDescriptor classDescriptorM4932o = m4932o(StandardNames.a.f4145j0.m23583l());
        if (classDescriptorM4932o == null) {
            m4869a(21);
        }
        return classDescriptorM4932o;
    }

    /* JADX INFO: renamed from: E0 */
    public void m4904E0(ModuleDescriptorImpl3 moduleDescriptorImpl3) {
        if (moduleDescriptorImpl3 == null) {
            m4869a(1);
        }
        this.f4031f.mo2309h(new d(moduleDescriptorImpl3));
    }

    /* JADX INFO: renamed from: F */
    public KotlinType4 m4905F() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.LONG);
        if (kotlinType4M4915R == null) {
            m4869a(60);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: G */
    public ClassDescriptor m4906G() {
        return m4933p("Nothing");
    }

    /* JADX INFO: renamed from: H */
    public KotlinType4 m4907H() {
        KotlinType4 kotlinType4Mo1936r = m4906G().mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(49);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: I */
    public KotlinType4 m4908I() {
        KotlinType4 kotlinType4Mo2554Q0 = m4926i().mo2493N0(true);
        if (kotlinType4Mo2554Q0 == null) {
            m4869a(52);
        }
        return kotlinType4Mo2554Q0;
    }

    /* JADX INFO: renamed from: J */
    public KotlinType4 m4909J() {
        KotlinType4 kotlinType4Mo2554Q0 = m4907H().mo2493N0(true);
        if (kotlinType4Mo2554Q0 == null) {
            m4869a(50);
        }
        return kotlinType4Mo2554Q0;
    }

    /* JADX INFO: renamed from: K */
    public ClassDescriptor m4910K() {
        return m4933p("Number");
    }

    /* JADX INFO: renamed from: L */
    public KotlinType4 m4911L() {
        KotlinType4 kotlinType4Mo1936r = m4910K().mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(56);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: M */
    public PlatformDependentDeclarationFilter mo4912M() {
        PlatformDependentDeclarationFilter.b bVar = PlatformDependentDeclarationFilter.b.f5512a;
        if (bVar == null) {
            m4869a(4);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: O */
    public KotlinType4 m4913O(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m4869a(74);
        }
        KotlinType4 kotlinType4 = this.f4028c.invoke().f4037a.get(primitiveType);
        if (kotlinType4 == null) {
            m4869a(75);
        }
        return kotlinType4;
    }

    /* JADX INFO: renamed from: Q */
    public final ClassDescriptor m4914Q(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m4869a(16);
        }
        return m4933p(primitiveType.getTypeName().m23597e());
    }

    /* JADX INFO: renamed from: R */
    public KotlinType4 m4915R(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m4869a(54);
        }
        KotlinType4 kotlinType4Mo1936r = m4914Q(primitiveType).mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(55);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: T */
    public KotlinType4 m4916T() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.SHORT);
        if (kotlinType4M4915R == null) {
            m4869a(58);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: U */
    public StorageManager m4917U() {
        StorageManager storageManager = this.f4031f;
        if (storageManager == null) {
            m4869a(6);
        }
        return storageManager;
    }

    /* JADX INFO: renamed from: V */
    public ClassDescriptor m4918V() {
        return m4933p("String");
    }

    /* JADX INFO: renamed from: W */
    public KotlinType4 m4919W() {
        KotlinType4 kotlinType4Mo1936r = m4918V().mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(66);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: X */
    public ClassDescriptor m4920X(int i9) {
        ClassDescriptor classDescriptorM4932o = m4932o(StandardNames.f4078q.m23563c(Name2.m23594j(StandardNames.m4961d(i9))));
        if (classDescriptorM4932o == null) {
            m4869a(18);
        }
        return classDescriptorM4932o;
    }

    /* JADX INFO: renamed from: Y */
    public ClassDescriptor m4921Y() {
        return m4933p("Unit");
    }

    /* JADX INFO: renamed from: Z */
    public KotlinType4 m4922Z() {
        KotlinType4 kotlinType4Mo1936r = m4921Y().mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(65);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: f */
    public void m4923f(boolean z9) {
        ModuleDescriptorImpl3 moduleDescriptorImpl3 = new ModuleDescriptorImpl3(f4025g, this.f4031f, this, null);
        this.f4026a = moduleDescriptorImpl3;
        moduleDescriptorImpl3.m6833P0(BuiltInsLoader.f4016a.m4832a().mo1663a(this.f4031f, this.f4026a, mo4939v(), mo4912M(), mo4924g(), z9));
        ModuleDescriptorImpl3 moduleDescriptorImpl4 = this.f4026a;
        moduleDescriptorImpl4.m6838V0(moduleDescriptorImpl4);
    }

    /* JADX INFO: renamed from: g */
    public AdditionalClassPartsProvider mo4924g() {
        AdditionalClassPartsProvider.a aVar = AdditionalClassPartsProvider.a.f5510a;
        if (aVar == null) {
            m4869a(3);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public ClassDescriptor m4925h() {
        return m4933p("Any");
    }

    /* JADX INFO: renamed from: i */
    public KotlinType4 m4926i() {
        KotlinType4 kotlinType4Mo1936r = m4925h().mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(51);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: j */
    public ClassDescriptor m4927j() {
        return m4933p("Array");
    }

    /* JADX INFO: renamed from: k */
    public KotlinType2 m4928k(KotlinType2 kotlinType2) {
        KotlinType2 kotlinType2M4861A;
        if (kotlinType2 == null) {
            m4869a(68);
        }
        if (m4874c0(kotlinType2)) {
            if (kotlinType2.mo2483H0().size() != 1) {
                throw new IllegalStateException();
            }
            KotlinType2 type = kotlinType2.mo2483H0().get(0).getType();
            if (type == null) {
                m4869a(69);
            }
            return type;
        }
        KotlinType2 kotlinType2M2809n = TypeUtils.m2809n(kotlinType2);
        KotlinType4 kotlinType4 = this.f4028c.invoke().f4039c.get(kotlinType2M2809n);
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        ModuleDescriptor moduleDescriptorM25313h = DescriptorUtils.m25313h(kotlinType2M2809n);
        if (moduleDescriptorM25313h != null && (kotlinType2M4861A = m4861A(kotlinType2M2809n, moduleDescriptorM25313h)) != null) {
            return kotlinType2M4861A;
        }
        throw new IllegalStateException("not array: " + kotlinType2);
    }

    /* JADX INFO: renamed from: l */
    public KotlinType4 m4929l(Variance variance, KotlinType2 kotlinType2) {
        if (variance == null) {
            m4869a(83);
        }
        if (kotlinType2 == null) {
            m4869a(84);
        }
        KotlinType4 kotlinType4M4930m = m4930m(variance, kotlinType2, Annotations3.f5341b.m6144b());
        if (kotlinType4M4930m == null) {
            m4869a(85);
        }
        return kotlinType4M4930m;
    }

    /* JADX INFO: renamed from: m */
    public KotlinType4 m4930m(Variance variance, KotlinType2 kotlinType2, Annotations3 annotations3) {
        if (variance == null) {
            m4869a(79);
        }
        if (kotlinType2 == null) {
            m4869a(80);
        }
        if (annotations3 == null) {
            m4869a(81);
        }
        KotlinType4 kotlinType4M2531g = KotlinTypeFactory.m2531g(TypeAttributes3.m2644b(annotations3), m4927j(), Collections.singletonList(new TypeProjectionImpl(variance, kotlinType2)));
        if (kotlinType4M2531g == null) {
            m4869a(82);
        }
        return kotlinType4M2531g;
    }

    /* JADX INFO: renamed from: n */
    public KotlinType4 m4931n() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.BOOLEAN);
        if (kotlinType4M4915R == null) {
            m4869a(64);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: o */
    public ClassDescriptor m4932o(FqName fqName) {
        if (fqName == null) {
            m4869a(12);
        }
        ClassDescriptor classDescriptorM5841d = descriptorUtil.m5841d(m4935r(), fqName, LookupLocation3.FROM_BUILTINS);
        if (classDescriptorM5841d == null) {
            m4869a(13);
        }
        return classDescriptorM5841d;
    }

    /* JADX INFO: renamed from: p */
    public final ClassDescriptor m4933p(String str) {
        if (str == null) {
            m4869a(14);
        }
        ClassDescriptor classDescriptorInvoke = this.f4030e.invoke(Name2.m23594j(str));
        if (classDescriptorInvoke == null) {
            m4869a(15);
        }
        return classDescriptorInvoke;
    }

    /* JADX INFO: renamed from: q */
    public final KotlinType4 m4934q(String str) {
        if (str == null) {
            m4869a(47);
        }
        KotlinType4 kotlinType4Mo1936r = m4933p(str).mo1936r();
        if (kotlinType4Mo1936r == null) {
            m4869a(48);
        }
        return kotlinType4Mo1936r;
    }

    /* JADX INFO: renamed from: r */
    public ModuleDescriptorImpl3 m4935r() {
        if (this.f4026a == null) {
            this.f4026a = this.f4027b.invoke();
        }
        ModuleDescriptorImpl3 moduleDescriptorImpl3 = this.f4026a;
        if (moduleDescriptorImpl3 == null) {
            m4869a(7);
        }
        return moduleDescriptorImpl3;
    }

    /* JADX INFO: renamed from: s */
    public MemberScope3 m4936s() {
        MemberScope3 memberScope3Mo5775o = m4935r().mo3427r0(StandardNames.f4086y).mo5775o();
        if (memberScope3Mo5775o == null) {
            m4869a(11);
        }
        return memberScope3Mo5775o;
    }

    /* JADX INFO: renamed from: t */
    public KotlinType4 m4937t() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.BYTE);
        if (kotlinType4M4915R == null) {
            m4869a(57);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: u */
    public KotlinType4 m4938u() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.CHAR);
        if (kotlinType4M4915R == null) {
            m4869a(63);
        }
        return kotlinType4M4915R;
    }

    /* JADX INFO: renamed from: v */
    public Iterable<ClassDescriptorFactory> mo4939v() {
        List listSingletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.f4031f, m4935r()));
        if (listSingletonList == null) {
            m4869a(5);
        }
        return listSingletonList;
    }

    /* JADX INFO: renamed from: w */
    public ClassDescriptor m4940w() {
        ClassDescriptor classDescriptorM4932o = m4932o(StandardNames.a.f4121V);
        if (classDescriptorM4932o == null) {
            m4869a(35);
        }
        return classDescriptorM4932o;
    }

    /* JADX INFO: renamed from: x */
    public ClassDescriptor m4941x() {
        return m4933p("Comparable");
    }

    /* JADX INFO: renamed from: y */
    public KotlinType4 m4942y() {
        KotlinType4 kotlinType4M4908I = m4908I();
        if (kotlinType4M4908I == null) {
            m4869a(53);
        }
        return kotlinType4M4908I;
    }

    /* JADX INFO: renamed from: z */
    public KotlinType4 m4943z() {
        KotlinType4 kotlinType4M4915R = m4915R(PrimitiveType.DOUBLE);
        if (kotlinType4M4915R == null) {
            m4869a(62);
        }
        return kotlinType4M4915R;
    }
}
