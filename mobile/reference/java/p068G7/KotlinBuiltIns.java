package p068G7;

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
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes3;
import p009A8.TypeConstructor;
import p009A8.TypeProjectionImpl;
import p009A8.TypeUtils;
import p009A8.Variance;
import p078H7.BuiltInFictitiousFunctionClassFactory;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentDescriptor;
import p098J7.PackageViewDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.descriptorUtil;
import p098J7.findClassInModule;
import p108K7.Annotations3;
import p118L7.AdditionalClassPartsProvider;
import p118L7.ClassDescriptorFactory;
import p118L7.PlatformDependentDeclarationFilter;
import p128M7.ModuleDescriptorImpl3;
import p178R7.LookupLocation3;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p553z8.StorageManager;
import p553z8.storage3;
import p553z8.storage5;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: G7.h, reason: use source file name */
/* JADX INFO: compiled from: KotlinBuiltIns.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class KotlinBuiltIns {

    /* JADX INFO: renamed from: g */
    public static final Name2 f2691g = Name2.m29899m("<built-ins module>");

    /* JADX INFO: renamed from: a */
    public ModuleDescriptorImpl3 f2692a;

    /* JADX INFO: renamed from: b */
    public storage5<ModuleDescriptorImpl3> f2693b;

    /* JADX INFO: renamed from: c */
    public final storage5<e> f2694c;

    /* JADX INFO: renamed from: d */
    public final storage5<Collection<PackageViewDescriptor>> f2695d;

    /* JADX INFO: renamed from: e */
    public final storage3<Name2, ClassDescriptor> f2696e;

    /* JADX INFO: renamed from: f */
    public final StorageManager f2697f;

    /* JADX INFO: renamed from: G7.h$a */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class a implements InterfaceC10177a<Collection<PackageViewDescriptor>> {
        public a() {
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<PackageViewDescriptor> invoke() {
            return Arrays.asList(KotlinBuiltIns.this.m3994r().mo1430n0(StandardNames.f2752y), KotlinBuiltIns.this.m3994r().mo1430n0(StandardNames.f2722A), KotlinBuiltIns.this.m3994r().mo1430n0(StandardNames.f2723B), KotlinBuiltIns.this.m3994r().mo1430n0(StandardNames.f2753z));
        }
    }

    /* JADX INFO: renamed from: G7.h$b */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class b implements InterfaceC10177a<e> {
        public b() {
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e invoke() {
            EnumMap enumMap = new EnumMap(PrimitiveType.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (PrimitiveType primitiveType : PrimitiveType.values()) {
                KotlinType4 kotlinType4M3993q = KotlinBuiltIns.this.m3993q(primitiveType.getTypeName().m29900d());
                KotlinType4 kotlinType4M3993q2 = KotlinBuiltIns.this.m3993q(primitiveType.getArrayTypeName().m29900d());
                enumMap.put(primitiveType, kotlinType4M3993q2);
                map.put(kotlinType4M3993q, kotlinType4M3993q2);
                map2.put(kotlinType4M3993q2, kotlinType4M3993q);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* JADX INFO: renamed from: G7.h$c */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class c implements Function1<Name2, ClassDescriptor> {
        public c() {
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClassDescriptor invoke(Name2 name2) {
            ClassifierDescriptor classifierDescriptorMo1456e = KotlinBuiltIns.this.m3995s().mo1456e(name2, LookupLocation3.FROM_BUILTINS);
            if (classifierDescriptorMo1456e == null) {
                throw new AssertionError("Built-in class " + StandardNames.f2752y.m29866c(name2) + " is not found");
            }
            if (classifierDescriptorMo1456e instanceof ClassDescriptor) {
                return (ClassDescriptor) classifierDescriptorMo1456e;
            }
            throw new AssertionError("Must be a class descriptor " + name2 + ", but was " + classifierDescriptorMo1456e);
        }
    }

    /* JADX INFO: renamed from: G7.h$d */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public class d implements InterfaceC10177a<Void> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ModuleDescriptorImpl3 f2701e;

        public d(ModuleDescriptorImpl3 moduleDescriptorImpl3) {
            this.f2701e = moduleDescriptorImpl3;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void invoke() {
            if (KotlinBuiltIns.this.f2692a == null) {
                KotlinBuiltIns.this.f2692a = this.f2701e;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + KotlinBuiltIns.this.f2692a + " (attempting to reset to " + this.f2701e + ")");
        }
    }

    /* JADX INFO: renamed from: G7.h$e */
    /* JADX INFO: compiled from: KotlinBuiltIns.java */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final Map<PrimitiveType, KotlinType4> f2703a;

        /* JADX INFO: renamed from: b */
        public final Map<KotlinType2, KotlinType4> f2704b;

        /* JADX INFO: renamed from: c */
        public final Map<KotlinType4, KotlinType4> f2705c;

        public /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m4007a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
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
                m4007a(0);
            }
            if (map2 == null) {
                m4007a(1);
            }
            if (map3 == null) {
                m4007a(2);
            }
            this.f2703a = map;
            this.f2704b = map2;
            this.f2705c = map3;
        }
    }

    public KotlinBuiltIns(StorageManager storageManager) {
        if (storageManager == null) {
            m3928a(0);
        }
        this.f2697f = storageManager;
        this.f2695d = storageManager.mo40849f(new a());
        this.f2694c = storageManager.mo40849f(new b());
        this.f2696e = storageManager.mo40851h(new c());
    }

    /* JADX INFO: renamed from: A */
    public static KotlinType2 m3920A(KotlinType2 kotlinType2, ModuleDescriptor moduleDescriptor) {
        ClassId classIdM37638k;
        ClassId classIdM4031a;
        ClassDescriptor classDescriptorM6987a;
        if (kotlinType2 == null) {
            m3928a(72);
        }
        if (moduleDescriptor == null) {
            m3928a(73);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r == null) {
            return null;
        }
        UnsignedType3 unsignedType3 = UnsignedType3.f2845a;
        if (!unsignedType3.m4032b(classifierDescriptorMo290r.getName()) || (classIdM37638k = DescriptorUtils2.m37638k(classifierDescriptorMo290r)) == null || (classIdM4031a = unsignedType3.m4031a(classIdM37638k)) == null || (classDescriptorM6987a = findClassInModule.m6987a(moduleDescriptor, classIdM4031a)) == null) {
            return null;
        }
        return classDescriptorM6987a.mo6912r();
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m3921A0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(130);
        }
        return m3941i0(kotlinType2, StandardNames.a.f2765F0.m29873j());
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m3922B0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m3928a(10);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor) declarationDescriptor).mo6879d().m29872i(StandardNames.f2751x);
            }
            declarationDescriptor = declarationDescriptor.mo1427b();
        }
        return false;
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m3923C0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(143);
        }
        return m3945m0(kotlinType2, StandardNames.a.f2802f);
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m3924D0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(133);
        }
        return m3956x0(kotlinType2) || m3921A0(kotlinType2) || m3957y0(kotlinType2) || m3958z0(kotlinType2);
    }

    /* JADX INFO: renamed from: N */
    public static PrimitiveType m3925N(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(93);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r == null) {
            return null;
        }
        return m3926P(classifierDescriptorMo290r);
    }

    /* JADX INFO: renamed from: P */
    public static PrimitiveType m3926P(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m3928a(78);
        }
        if (StandardNames.a.f2773J0.contains(declarationDescriptor.getName())) {
            return StandardNames.a.f2777L0.get(DescriptorUtils.m35191m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    public static PrimitiveType m3927S(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m3928a(77);
        }
        if (StandardNames.a.f2771I0.contains(declarationDescriptor.getName())) {
            return StandardNames.a.f2775K0.get(DescriptorUtils.m35191m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3928a(int i10) {
        String str;
        int i11;
        switch (i10) {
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
        switch (i10) {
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
                i11 = 2;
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
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
        switch (i10) {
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
    public static boolean m3929a0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m3928a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY);
        }
        return m3936e(classDescriptor, StandardNames.a.f2794b);
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m3931b0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(140);
        }
        return m3940h0(kotlinType2, StandardNames.a.f2794b);
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m3933c0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(89);
        }
        return m3940h0(kotlinType2, StandardNames.a.f2808i);
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m3935d0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(91);
        }
        return m3933c0(kotlinType2) || m3949q0(kotlinType2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m3936e(ClassifierDescriptor classifierDescriptor, FqNameUnsafe fqNameUnsafe) {
        if (classifierDescriptor == null) {
            m3928a(104);
        }
        if (fqNameUnsafe == null) {
            m3928a(105);
        }
        return classifierDescriptor.getName().equals(fqNameUnsafe.m29883i()) && fqNameUnsafe.equals(DescriptorUtils.m35191m(classifierDescriptor));
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m3937e0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m3928a(90);
        }
        return m3936e(classDescriptor, StandardNames.a.f2808i) || m3926P(classDescriptor) != null;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m3938f0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(111);
        }
        return m3941i0(kotlinType2, StandardNames.a.f2810j);
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m3939g0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m3928a(9);
        }
        return DescriptorUtils.m35196r(declarationDescriptor, BuiltInsPackageFragment.class, false) != null;
    }

    /* JADX INFO: renamed from: h0 */
    public static boolean m3940h0(KotlinType2 kotlinType2, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType2 == null) {
            m3928a(98);
        }
        if (fqNameUnsafe == null) {
            m3928a(99);
        }
        return m3955w0(kotlinType2.mo253J0(), fqNameUnsafe);
    }

    /* JADX INFO: renamed from: i0 */
    public static boolean m3941i0(KotlinType2 kotlinType2, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType2 == null) {
            m3928a(135);
        }
        if (fqNameUnsafe == null) {
            m3928a(SyslogConstants.LOG_LOCAL1);
        }
        return m3940h0(kotlinType2, fqNameUnsafe) && !kotlinType2.mo254K0();
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m3942j0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(142);
        }
        return m3948p0(kotlinType2);
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m3943k0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m3928a(162);
        }
        if (declarationDescriptor.mo1426a().getAnnotations().mo7215E0(StandardNames.a.f2840y)) {
            return true;
        }
        if (!(declarationDescriptor instanceof PropertyDescriptor2)) {
            return false;
        }
        PropertyDescriptor2 propertyDescriptor2 = (PropertyDescriptor2) declarationDescriptor;
        boolean zMo1440c0 = propertyDescriptor2.mo1440c0();
        PropertyGetterDescriptor getter = propertyDescriptor2.getGetter();
        PropertySetterDescriptor setter = propertyDescriptor2.getSetter();
        if (getter != null && m3943k0(getter)) {
            if (!zMo1440c0) {
                return true;
            }
            if (setter != null && m3943k0(setter)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m3944l0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m3928a(159);
        }
        return m3936e(classDescriptor, StandardNames.a.f2811j0);
    }

    /* JADX INFO: renamed from: m0 */
    public static boolean m3945m0(KotlinType2 kotlinType2, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType2 == null) {
            m3928a(106);
        }
        if (fqNameUnsafe == null) {
            m3928a(107);
        }
        return !kotlinType2.mo254K0() && m3940h0(kotlinType2, fqNameUnsafe);
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m3946n0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(137);
        }
        return m3947o0(kotlinType2) && !TypeUtils.m580l(kotlinType2);
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m3947o0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(139);
        }
        return m3940h0(kotlinType2, StandardNames.a.f2796c);
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m3948p0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(141);
        }
        return m3931b0(kotlinType2) && kotlinType2.mo254K0();
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m3949q0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(92);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        return (classifierDescriptorMo290r == null || m3926P(classifierDescriptorMo290r) == null) ? false : true;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m3950r0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m3928a(97);
        }
        return m3927S(classDescriptor) != null;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m3951s0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(95);
        }
        return !kotlinType2.mo254K0() && m3952t0(kotlinType2);
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m3952t0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(96);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        return (classifierDescriptorMo290r instanceof ClassDescriptor) && m3950r0((ClassDescriptor) classifierDescriptorMo290r);
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m3953u0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m3928a(AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
        }
        return m3936e(classDescriptor, StandardNames.a.f2794b) || m3936e(classDescriptor, StandardNames.a.f2796c);
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m3954v0(KotlinType2 kotlinType2) {
        return kotlinType2 != null && m3945m0(kotlinType2, StandardNames.a.f2806h);
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m3955w0(TypeConstructor typeConstructor, FqNameUnsafe fqNameUnsafe) {
        if (typeConstructor == null) {
            m3928a(LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY);
        }
        if (fqNameUnsafe == null) {
            m3928a(103);
        }
        ClassifierDescriptor classifierDescriptorMo290r = typeConstructor.mo290r();
        return (classifierDescriptorMo290r instanceof ClassDescriptor) && m3936e(classifierDescriptorMo290r, fqNameUnsafe);
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m3956x0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(129);
        }
        return m3941i0(kotlinType2, StandardNames.a.f2763E0.m29873j());
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m3957y0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(131);
        }
        return m3941i0(kotlinType2, StandardNames.a.f2767G0.m29873j());
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m3958z0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m3928a(132);
        }
        return m3941i0(kotlinType2, StandardNames.a.f2769H0.m29873j());
    }

    /* JADX INFO: renamed from: B */
    public KotlinType4 m3959B() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.FLOAT);
        if (kotlinType4M3974R == null) {
            m3928a(61);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: C */
    public ClassDescriptor m3960C(int i10) {
        return m3992p(StandardNames.m4018b(i10));
    }

    /* JADX INFO: renamed from: D */
    public KotlinType4 m3961D() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.INT);
        if (kotlinType4M3974R == null) {
            m3928a(59);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: E */
    public ClassDescriptor m3962E() {
        ClassDescriptor classDescriptorM3991o = m3991o(StandardNames.a.f2811j0.m29886l());
        if (classDescriptorM3991o == null) {
            m3928a(21);
        }
        return classDescriptorM3991o;
    }

    /* JADX INFO: renamed from: E0 */
    public void m3963E0(ModuleDescriptorImpl3 moduleDescriptorImpl3) {
        if (moduleDescriptorImpl3 == null) {
            m3928a(1);
        }
        this.f2697f.mo40848e(new d(moduleDescriptorImpl3));
    }

    /* JADX INFO: renamed from: F */
    public KotlinType4 m3964F() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.LONG);
        if (kotlinType4M3974R == null) {
            m3928a(60);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: G */
    public ClassDescriptor m3965G() {
        return m3992p("Nothing");
    }

    /* JADX INFO: renamed from: H */
    public KotlinType4 m3966H() {
        KotlinType4 kotlinType4Mo6912r = m3965G().mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(49);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: I */
    public KotlinType4 m3967I() {
        KotlinType4 kotlinType4Mo324Q0 = m3985i().mo262N0(true);
        if (kotlinType4Mo324Q0 == null) {
            m3928a(52);
        }
        return kotlinType4Mo324Q0;
    }

    /* JADX INFO: renamed from: J */
    public KotlinType4 m3968J() {
        KotlinType4 kotlinType4Mo324Q0 = m3966H().mo262N0(true);
        if (kotlinType4Mo324Q0 == null) {
            m3928a(50);
        }
        return kotlinType4Mo324Q0;
    }

    /* JADX INFO: renamed from: K */
    public ClassDescriptor m3969K() {
        return m3992p("Number");
    }

    /* JADX INFO: renamed from: L */
    public KotlinType4 m3970L() {
        KotlinType4 kotlinType4Mo6912r = m3969K().mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(56);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: M */
    public PlatformDependentDeclarationFilter mo3971M() {
        PlatformDependentDeclarationFilter.b bVar = PlatformDependentDeclarationFilter.b.f6687a;
        if (bVar == null) {
            m3928a(4);
        }
        return bVar;
    }

    /* JADX INFO: renamed from: O */
    public KotlinType4 m3972O(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m3928a(74);
        }
        KotlinType4 kotlinType4 = this.f2694c.invoke().f2703a.get(primitiveType);
        if (kotlinType4 == null) {
            m3928a(75);
        }
        return kotlinType4;
    }

    /* JADX INFO: renamed from: Q */
    public final ClassDescriptor m3973Q(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m3928a(16);
        }
        return m3992p(primitiveType.getTypeName().m29900d());
    }

    /* JADX INFO: renamed from: R */
    public KotlinType4 m3974R(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m3928a(54);
        }
        KotlinType4 kotlinType4Mo6912r = m3973Q(primitiveType).mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(55);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: T */
    public KotlinType4 m3975T() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.SHORT);
        if (kotlinType4M3974R == null) {
            m3928a(58);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: U */
    public StorageManager m3976U() {
        StorageManager storageManager = this.f2697f;
        if (storageManager == null) {
            m3928a(6);
        }
        return storageManager;
    }

    /* JADX INFO: renamed from: V */
    public ClassDescriptor m3977V() {
        return m3992p("String");
    }

    /* JADX INFO: renamed from: W */
    public KotlinType4 m3978W() {
        KotlinType4 kotlinType4Mo6912r = m3977V().mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(66);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: X */
    public ClassDescriptor m3979X(int i10) {
        ClassDescriptor classDescriptorM3991o = m3991o(StandardNames.f2744q.m29866c(Name2.m29897j(StandardNames.m4020d(i10))));
        if (classDescriptorM3991o == null) {
            m3928a(18);
        }
        return classDescriptorM3991o;
    }

    /* JADX INFO: renamed from: Y */
    public ClassDescriptor m3980Y() {
        return m3992p("Unit");
    }

    /* JADX INFO: renamed from: Z */
    public KotlinType4 m3981Z() {
        KotlinType4 kotlinType4Mo6912r = m3980Y().mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(65);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: f */
    public void m3982f(boolean z9) {
        ModuleDescriptorImpl3 moduleDescriptorImpl3 = new ModuleDescriptorImpl3(f2691g, this.f2697f, this, null);
        this.f2692a = moduleDescriptorImpl3;
        moduleDescriptorImpl3.m8141P0(BuiltInsLoader.f2682a.m3891a().mo3890a(this.f2697f, this.f2692a, mo3998v(), mo3971M(), mo3983g(), z9));
        ModuleDescriptorImpl3 moduleDescriptorImpl4 = this.f2692a;
        moduleDescriptorImpl4.m8146V0(moduleDescriptorImpl4);
    }

    /* JADX INFO: renamed from: g */
    public AdditionalClassPartsProvider mo3983g() {
        AdditionalClassPartsProvider.a aVar = AdditionalClassPartsProvider.a.f6685a;
        if (aVar == null) {
            m3928a(3);
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public ClassDescriptor m3984h() {
        return m3992p("Any");
    }

    /* JADX INFO: renamed from: i */
    public KotlinType4 m3985i() {
        KotlinType4 kotlinType4Mo6912r = m3984h().mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(51);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: j */
    public ClassDescriptor m3986j() {
        return m3992p("Array");
    }

    /* JADX INFO: renamed from: k */
    public KotlinType2 m3987k(KotlinType2 kotlinType2) {
        KotlinType2 kotlinType2M3920A;
        if (kotlinType2 == null) {
            m3928a(68);
        }
        if (m3933c0(kotlinType2)) {
            if (kotlinType2.mo251H0().size() != 1) {
                throw new IllegalStateException();
            }
            KotlinType2 type = kotlinType2.mo251H0().get(0).getType();
            if (type == null) {
                m3928a(69);
            }
            return type;
        }
        KotlinType2 kotlinType2M582n = TypeUtils.m582n(kotlinType2);
        KotlinType4 kotlinType4 = this.f2694c.invoke().f2705c.get(kotlinType2M582n);
        if (kotlinType4 != null) {
            return kotlinType4;
        }
        ModuleDescriptor moduleDescriptorM35186h = DescriptorUtils.m35186h(kotlinType2M582n);
        if (moduleDescriptorM35186h != null && (kotlinType2M3920A = m3920A(kotlinType2M582n, moduleDescriptorM35186h)) != null) {
            return kotlinType2M3920A;
        }
        throw new IllegalStateException("not array: " + kotlinType2);
    }

    /* JADX INFO: renamed from: l */
    public KotlinType4 m3988l(Variance variance, KotlinType2 kotlinType2) {
        if (variance == null) {
            m3928a(83);
        }
        if (kotlinType2 == null) {
            m3928a(84);
        }
        KotlinType4 kotlinType4M3989m = m3989m(variance, kotlinType2, Annotations3.f6132a.m7218b());
        if (kotlinType4M3989m == null) {
            m3928a(85);
        }
        return kotlinType4M3989m;
    }

    /* JADX INFO: renamed from: m */
    public KotlinType4 m3989m(Variance variance, KotlinType2 kotlinType2, Annotations3 annotations3) {
        if (variance == null) {
            m3928a(79);
        }
        if (kotlinType2 == null) {
            m3928a(80);
        }
        if (annotations3 == null) {
            m3928a(81);
        }
        KotlinType4 kotlinType4M301g = KotlinTypeFactory.m301g(TypeAttributes3.m415b(annotations3), m3986j(), Collections.singletonList(new TypeProjectionImpl(variance, kotlinType2)));
        if (kotlinType4M301g == null) {
            m3928a(82);
        }
        return kotlinType4M301g;
    }

    /* JADX INFO: renamed from: n */
    public KotlinType4 m3990n() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.BOOLEAN);
        if (kotlinType4M3974R == null) {
            m3928a(64);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: o */
    public ClassDescriptor m3991o(FqName fqName) {
        if (fqName == null) {
            m3928a(12);
        }
        ClassDescriptor classDescriptorM6962d = descriptorUtil.m6962d(m3994r(), fqName, LookupLocation3.FROM_BUILTINS);
        if (classDescriptorM6962d == null) {
            m3928a(13);
        }
        return classDescriptorM6962d;
    }

    /* JADX INFO: renamed from: p */
    public final ClassDescriptor m3992p(String str) {
        if (str == null) {
            m3928a(14);
        }
        ClassDescriptor classDescriptorInvoke = this.f2696e.invoke(Name2.m29897j(str));
        if (classDescriptorInvoke == null) {
            m3928a(15);
        }
        return classDescriptorInvoke;
    }

    /* JADX INFO: renamed from: q */
    public final KotlinType4 m3993q(String str) {
        if (str == null) {
            m3928a(47);
        }
        KotlinType4 kotlinType4Mo6912r = m3992p(str).mo6912r();
        if (kotlinType4Mo6912r == null) {
            m3928a(48);
        }
        return kotlinType4Mo6912r;
    }

    /* JADX INFO: renamed from: r */
    public ModuleDescriptorImpl3 m3994r() {
        if (this.f2692a == null) {
            this.f2692a = this.f2693b.invoke();
        }
        ModuleDescriptorImpl3 moduleDescriptorImpl3 = this.f2692a;
        if (moduleDescriptorImpl3 == null) {
            m3928a(7);
        }
        return moduleDescriptorImpl3;
    }

    /* JADX INFO: renamed from: s */
    public MemberScope3 m3995s() {
        MemberScope3 memberScope3Mo6892p = m3994r().mo1430n0(StandardNames.f2752y).mo6892p();
        if (memberScope3Mo6892p == null) {
            m3928a(11);
        }
        return memberScope3Mo6892p;
    }

    /* JADX INFO: renamed from: t */
    public KotlinType4 m3996t() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.BYTE);
        if (kotlinType4M3974R == null) {
            m3928a(57);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: u */
    public KotlinType4 m3997u() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.CHAR);
        if (kotlinType4M3974R == null) {
            m3928a(63);
        }
        return kotlinType4M3974R;
    }

    /* JADX INFO: renamed from: v */
    public Iterable<ClassDescriptorFactory> mo3998v() {
        List listSingletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.f2697f, m3994r()));
        if (listSingletonList == null) {
            m3928a(5);
        }
        return listSingletonList;
    }

    /* JADX INFO: renamed from: w */
    public ClassDescriptor m3999w() {
        ClassDescriptor classDescriptorM3991o = m3991o(StandardNames.a.f2787V);
        if (classDescriptorM3991o == null) {
            m3928a(35);
        }
        return classDescriptorM3991o;
    }

    /* JADX INFO: renamed from: x */
    public ClassDescriptor m4000x() {
        return m3992p("Comparable");
    }

    /* JADX INFO: renamed from: y */
    public KotlinType4 m4001y() {
        KotlinType4 kotlinType4M3967I = m3967I();
        if (kotlinType4M3967I == null) {
            m3928a(53);
        }
        return kotlinType4M3967I;
    }

    /* JADX INFO: renamed from: z */
    public KotlinType4 m4002z() {
        KotlinType4 kotlinType4M3974R = m3974R(PrimitiveType.DOUBLE);
        if (kotlinType4M3974R == null) {
            m3928a(62);
        }
        return kotlinType4M3974R;
    }
}
