package p106L6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.joran.action.ActionConst;
import com.fasterxml.jackson.core.JsonPointer;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p017B7.ResolutionScope;
import p079I6.KProperty4;
import p115M6.ValueClassAwareCaller2;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassifierDescriptorWithTypeParameters;
import p160R6.ConstructorDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p197V7.MatchResult2;
import p197V7.Regex4;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p205W6.ReflectJavaClassFinder2;
import p205W6.RuntimeModuleData;
import p214X6.reflectClassUtil;
import p376m6.Unit;
import p386n6.MapsJVM;
import p386n6._Collections;
import p417q7.Name2;
import p447t7.DescriptorRenderer2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p457u7.inlineClassesUtils;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.ClassBasedDeclarationContainer;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L6.n, reason: use source file name */
/* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000 J2\u00020\u0001:\u0003KLMB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b(\u0010'JG\u0010.\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u0005\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010-\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010/J?\u00100\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u0005\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)H\u0002¢\u0006\u0004\b0\u00101J/\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u0006\u0012\u0002\b\u00030)2\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)02H\u0002¢\u0006\u0004\b3\u00104J1\u00109\u001a\u0002082\u0010\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)052\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u00107\u001a\u00020!H\u0002¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)022\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b;\u0010<J+\u0010?\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@J\u001b\u0010A\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BR\u0018\u0010E\u001a\u0006\u0012\u0002\b\u00030)8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006N"}, m19802d2 = {"LL6/n;", "Lkotlin/jvm/internal/e;", "<init>", "()V", "Lq7/f;", Action.NAME_ATTRIBUTE, "", "LR6/V;", "I", "(Lq7/f;)Ljava/util/Collection;", "LR6/y;", "E", "", "index", "F", "(I)LR6/V;", "LB7/h;", Action.SCOPE_ATTRIBUTE, "LL6/n$c;", "belonginess", "LL6/j;", "G", "(LB7/h;LL6/n$c;)Ljava/util/Collection;", "", "signature", "B", "(Ljava/lang/String;Ljava/lang/String;)LR6/V;", "z", "(Ljava/lang/String;Ljava/lang/String;)LR6/y;", "desc", "Ljava/lang/reflect/Method;", "A", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "", "isMember", "y", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Constructor;", "w", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "x", "Ljava/lang/Class;", "", "parameterTypes", "returnType", "isStaticDefault", "L", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "O", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "N", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", "isConstructor", "Lm6/E;", "v", "(Ljava/util/List;Ljava/lang/String;Z)V", "J", "(Ljava/lang/String;)Ljava/util/List;", "begin", "end", "M", "(Ljava/lang/String;II)Ljava/lang/Class;", "K", "(Ljava/lang/String;)Ljava/lang/Class;", "H", "()Ljava/lang/Class;", "methodOwner", "LR6/l;", "D", "()Ljava/util/Collection;", "constructorDescriptors", "e", "a", "b", "c", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Class<?> f3187i = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: j */
    public static final Regex4 f3188j = new Regex4("<v#(\\d+)>");

    /* JADX INFO: renamed from: L6.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LL6/n$a;", "", "<init>", "()V", "LV7/k;", "LOCAL_PROPERTY_SIGNATURE", "LV7/k;", "a", "()LV7/k;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Regex4 m3913a() {
            return KDeclarationContainerImpl.f3188j;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: L6.n$b */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"LL6/n$b;", "", "<init>", "(LL6/n;)V", "LW6/k;", "a", "LL6/H$a;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public abstract class b {

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ KProperty4<Object>[] f3189c = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(b.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ReflectProperties.a moduleData;

        /* JADX INFO: renamed from: L6.n$b$a */
        /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LW6/k;", "kotlin.jvm.PlatformType", "a", "()LW6/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<RuntimeModuleData> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KDeclarationContainerImpl f3192e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(KDeclarationContainerImpl kDeclarationContainerImpl) {
                super(0);
                this.f3192e = kDeclarationContainerImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RuntimeModuleData invoke() {
                return moduleByClassLoader.m3724a(this.f3192e.mo3804i());
            }
        }

        public b() {
            this.moduleData = ReflectProperties.m3726b(new a(KDeclarationContainerImpl.this));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final RuntimeModuleData m3914a() {
            T tM3730b = this.moduleData.m3730b(this, f3189c[0]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (RuntimeModuleData) tM3730b;
        }
    }

    /* JADX INFO: renamed from: L6.n$c */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m19802d2 = {"LL6/n$c;", "", "<init>", "(Ljava/lang/String;I)V", "LR6/b;", "member", "", "accept", "(LR6/b;)Z", "DECLARED", ActionConst.INHERITED, "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum c {
        DECLARED,
        INHERITED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public final boolean accept(CallableMemberDescriptor member) {
            Intrinsics.m19859f(member, "member");
            return member.mo3439j().isReal() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: L6.n$d */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LR6/y;", "descriptor", "", "a", "(LR6/y;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<FunctionDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final d f3193e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(FunctionDescriptor descriptor) {
            Intrinsics.m19859f(descriptor, "descriptor");
            return DescriptorRenderer2.f20823j.mo24802q(descriptor) + " | " + RuntimeTypeMapper.f3074a.m3758g(descriptor).get_signature();
        }
    }

    /* JADX INFO: renamed from: L6.n$e */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LR6/V;", "descriptor", "", "a", "(LR6/V;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<PropertyDescriptor2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final e f3194e = new e();

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(PropertyDescriptor2 descriptor) {
            Intrinsics.m19859f(descriptor, "descriptor");
            return DescriptorRenderer2.f20823j.mo24802q(descriptor) + " | " + RuntimeTypeMapper.f3074a.m3757f(descriptor).getString();
        }
    }

    /* JADX INFO: renamed from: L6.n$f */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"LR6/u;", "kotlin.jvm.PlatformType", "first", "second", "", "invoke", "(Lorg/jetbrains/kotlin/descriptors/DescriptorVisibility;Lorg/jetbrains/kotlin/descriptors/DescriptorVisibility;)Ljava/lang/Integer;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<DescriptorVisibility2, DescriptorVisibility2, Integer> {

        /* JADX INFO: renamed from: e */
        public static final f f3195e = new f();

        public f() {
            super(2);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer mo26418invoke(DescriptorVisibility2 descriptorVisibility2, DescriptorVisibility2 descriptorVisibility3) {
            Integer numM5845d = DescriptorVisibilities.m5845d(descriptorVisibility2, descriptorVisibility3);
            return Integer.valueOf(numM5845d == null ? 0 : numM5845d.intValue());
        }
    }

    /* JADX INFO: renamed from: L6.n$g */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"L6/n$g", "LL6/e;", "LR6/l;", "descriptor", "Lm6/E;", "data", "LL6/j;", "visitConstructorDescriptor", "(Lorg/jetbrains/kotlin/descriptors/ConstructorDescriptor;Lm6/E;)LL6/j;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class g extends util2 {
        public g(KDeclarationContainerImpl kDeclarationContainerImpl) {
            super(kDeclarationContainerImpl);
        }

        @Override // p187U6.DeclarationDescriptorVisitorEmptyBodies, p160R6.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public KCallableImpl<?> mo3919i(ConstructorDescriptor descriptor, Unit data) {
            Intrinsics.m19859f(descriptor, "descriptor");
            Intrinsics.m19859f(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }
    }

    /* JADX INFO: renamed from: C */
    public static final int m3895C(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.m19859f(tmp0, "$tmp0");
        return ((Number) tmp0.mo26418invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: renamed from: A */
    public final Method m3898A(String name, String desc) {
        Method methodM3904L;
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(desc, "desc");
        if (Intrinsics.m19854a(name, "<init>")) {
            return null;
        }
        Class<?>[] clsArr = (Class[]) m3902J(desc).toArray(new Class[0]);
        Class<?> clsM3903K = m3903K(desc);
        Method methodM3904L2 = m3904L(mo3901H(), name, clsArr, clsM3903K, false);
        if (methodM3904L2 != null) {
            return methodM3904L2;
        }
        if (!mo3901H().isInterface() || (methodM3904L = m3904L(Object.class, name, clsArr, clsM3903K, false)) == null) {
            return null;
        }
        return methodM3904L;
    }

    /* JADX INFO: renamed from: B */
    public final PropertyDescriptor2 m3899B(String name, String signature) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
        MatchResult2 matchResult2M7020d = f3188j.m7020d(signature);
        if (matchResult2M7020d != null) {
            String str = matchResult2M7020d.mo7004a().getMatch().mo7005b().get(1);
            PropertyDescriptor2 propertyDescriptor2Mo3801F = mo3801F(Integer.parseInt(str));
            if (propertyDescriptor2Mo3801F != null) {
                return propertyDescriptor2Mo3801F;
            }
            throw new KotlinReflectionInternalError("Local property #" + str + " not found in " + mo3804i());
        }
        Name2 name2M23594j = Name2.m23594j(name);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        Collection<PropertyDescriptor2> collectionMo3802I = mo3802I(name2M23594j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo3802I) {
            if (Intrinsics.m19854a(RuntimeTypeMapper.f3074a.m3757f((PropertyDescriptor2) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new KotlinReflectionInternalError("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (PropertyDescriptor2) _Collections.m21887M0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            DescriptorVisibility2 visibility = ((PropertyDescriptor2) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = MapsJVM.m21985g(linkedHashMap, new C0906m(f.f3195e)).values();
        Intrinsics.m19858e(collectionValues, "<get-values>(...)");
        List list = (List) _Collections.m21933w0(collectionValues);
        if (list.size() == 1) {
            Intrinsics.m19856c(list);
            return (PropertyDescriptor2) _Collections.m21923m0(list);
        }
        Name2 name2M23594j2 = Name2.m23594j(name);
        Intrinsics.m19858e(name2M23594j2, "identifier(...)");
        String strM21932v0 = _Collections.m21932v0(mo3802I(name2M23594j2), "\n", null, null, 0, null, e.f3194e, 30, null);
        StringBuilder sb = new StringBuilder();
        sb.append("Property '");
        sb.append(name);
        sb.append("' (JVM signature: ");
        sb.append(signature);
        sb.append(") not resolved in ");
        sb.append(this);
        sb.append(CoreConstants.COLON_CHAR);
        sb.append(strM21932v0.length() == 0 ? " no members found" : '\n' + strM21932v0);
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX INFO: renamed from: D */
    public abstract Collection<ConstructorDescriptor> mo3799D();

    /* JADX INFO: renamed from: E */
    public abstract Collection<FunctionDescriptor> mo3800E(Name2 name);

    /* JADX INFO: renamed from: F */
    public abstract PropertyDescriptor2 mo3801F(int index);

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    /* JADX INFO: renamed from: G */
    public final Collection<KCallableImpl<?>> m3900G(MemberScope3 scope, c belonginess) {
        KCallableImpl kCallableImpl;
        Intrinsics.m19859f(scope, "scope");
        Intrinsics.m19859f(belonginess, "belonginess");
        g gVar = new g(this);
        Collection<DeclarationDescriptor> collectionM433a = ResolutionScope.a.m433a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (DeclarationDescriptor declarationDescriptor : collectionM433a) {
            if (declarationDescriptor instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) declarationDescriptor;
                if (Intrinsics.m19854a(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f5129h) || !belonginess.accept(callableMemberDescriptor)) {
                    kCallableImpl = null;
                } else {
                    kCallableImpl = (KCallableImpl) declarationDescriptor.mo3422N(gVar, Unit.f18551a);
                }
            } else {
                kCallableImpl = null;
            }
            if (kCallableImpl != null) {
                arrayList.add(kCallableImpl);
            }
        }
        return _Collections.m21902Z0(arrayList);
    }

    /* JADX INFO: renamed from: H */
    public Class<?> mo3901H() {
        Class<?> clsM7724f = reflectClassUtil.m7724f(mo3804i());
        return clsM7724f == null ? mo3804i() : clsM7724f;
    }

    /* JADX INFO: renamed from: I */
    public abstract Collection<PropertyDescriptor2> mo3802I(Name2 name);

    /* JADX INFO: renamed from: J */
    public final List<Class<?>> m3902J(String desc) {
        int iM7188b0;
        ArrayList arrayList = new ArrayList();
        int i9 = 1;
        while (desc.charAt(i9) != ')') {
            int i10 = i9;
            while (desc.charAt(i10) == '[') {
                i10++;
            }
            char cCharAt = desc.charAt(i10);
            if (Strings2.m7162O("VZCBSIFJD", cCharAt, false, 2, null)) {
                iM7188b0 = i10 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                iM7188b0 = Strings2.m7188b0(desc, ';', i9, false, 4, null) + 1;
            }
            arrayList.add(m3905M(desc, i9, iM7188b0));
            i9 = iM7188b0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public final Class<?> m3903K(String desc) {
        return m3905M(desc, Strings2.m7188b0(desc, CoreConstants.RIGHT_PARENTHESIS_CHAR, 0, false, 6, null) + 1, desc.length());
    }

    /* JADX INFO: renamed from: L */
    public final Method m3904L(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z9) {
        Method methodM3904L;
        if (z9) {
            clsArr[0] = cls;
        }
        Method methodM3907O = m3907O(cls, str, clsArr, cls2);
        if (methodM3907O != null) {
            return methodM3907O;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && (methodM3904L = m3904L(superclass, str, clsArr, cls2, z9)) != null) {
            return methodM3904L;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.m19858e(interfaces, "getInterfaces(...)");
        for (Class<?> cls3 : interfaces) {
            Intrinsics.m19856c(cls3);
            Method methodM3904L2 = m3904L(cls3, str, clsArr, cls2, z9);
            if (methodM3904L2 != null) {
                return methodM3904L2;
            }
            if (z9) {
                Class<?> clsM7373a = ReflectJavaClassFinder2.m7373a(reflectClassUtil.m7723e(cls3), cls3.getName() + "$DefaultImpls");
                if (clsM7373a != null) {
                    clsArr[0] = cls3;
                    Method methodM3907O2 = m3907O(clsM7373a, str, clsArr, cls2);
                    if (methodM3907O2 != null) {
                        return methodM3907O2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public final Class<?> m3905M(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'L') {
            ClassLoader classLoaderM7723e = reflectClassUtil.m7723e(mo3804i());
            String strSubstring = desc.substring(begin + 1, end - 1);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderM7723e.loadClass(StringsJVM.m7127D(strSubstring, JsonPointer.SEPARATOR, CoreConstants.DOT, false, 4, null));
            Intrinsics.m19858e(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            return C7932N.m3768f(m3905M(desc, begin + 1, end));
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            Intrinsics.m19858e(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == 'C') {
            return Character.TYPE;
        }
        if (cCharAt == 'B') {
            return Byte.TYPE;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'D') {
            return Double.TYPE;
        }
        throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
    }

    /* JADX INFO: renamed from: N */
    public final Constructor<?> m3906N(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O */
    public final Method m3907O(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.m19854a(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.m19858e(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (Intrinsics.m19854a(method.getName(), str) && Intrinsics.m19854a(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m3908v(List<Class<?>> result, String desc, boolean isConstructor) {
        List<Class<?>> listM3902J = m3902J(desc);
        result.addAll(listM3902J);
        int size = (listM3902J.size() + 31) / 32;
        for (int i9 = 0; i9 < size; i9++) {
            Class<?> TYPE = Integer.TYPE;
            Intrinsics.m19858e(TYPE, "TYPE");
            result.add(TYPE);
        }
        if (!isConstructor) {
            result.add(Object.class);
            return;
        }
        Class<?> DEFAULT_CONSTRUCTOR_MARKER = f3187i;
        result.remove(DEFAULT_CONSTRUCTOR_MARKER);
        Intrinsics.m19858e(DEFAULT_CONSTRUCTOR_MARKER, "DEFAULT_CONSTRUCTOR_MARKER");
        result.add(DEFAULT_CONSTRUCTOR_MARKER);
    }

    /* JADX INFO: renamed from: w */
    public final Constructor<?> m3909w(String desc) {
        Intrinsics.m19859f(desc, "desc");
        return m3906N(mo3804i(), m3902J(desc));
    }

    /* JADX INFO: renamed from: x */
    public final Constructor<?> m3910x(String desc) {
        Intrinsics.m19859f(desc, "desc");
        Class<?> clsMo3804i = mo3804i();
        ArrayList arrayList = new ArrayList();
        m3908v(arrayList, desc, true);
        Unit unit = Unit.f18551a;
        return m3906N(clsMo3804i, arrayList);
    }

    /* JADX INFO: renamed from: y */
    public final Method m3911y(String name, String desc, boolean isMember) {
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(desc, "desc");
        if (Intrinsics.m19854a(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(mo3804i());
        }
        m3908v(arrayList, desc, false);
        return m3904L(mo3901H(), name + "$default", (Class[]) arrayList.toArray(new Class[0]), m3903K(desc), isMember);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ac  */
    /* JADX INFO: renamed from: z */
    public final FunctionDescriptor m3912z(String name, String signature) {
        Collection<FunctionDescriptor> collectionMo3800E;
        ArrayList arrayList;
        String strMo3811a;
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
        if (Intrinsics.m19854a(name, "<init>")) {
            collectionMo3800E = _Collections.m21902Z0(mo3799D());
            arrayList = new ArrayList();
            for (Object obj : collectionMo3800E) {
                ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) obj;
                if (constructorDescriptor.mo5817x()) {
                    ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1806b = constructorDescriptor.mo1806b();
                    Intrinsics.m19858e(classifierDescriptorWithTypeParametersMo1806b, "getContainingDeclaration(...)");
                    if (inlineClassesUtils.m25335d(classifierDescriptorWithTypeParametersMo1806b)) {
                        String strMo3811a2 = RuntimeTypeMapper.f3074a.m3758g(constructorDescriptor).get_signature();
                        if (!StringsJVM.m7134K(strMo3811a2, "constructor-impl", false, 2, null) || !StringsJVM.m7141w(strMo3811a2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + constructorDescriptor + ": " + strMo3811a2).toString());
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(Strings2.m7213u0(strMo3811a2, "V"));
                        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1806b2 = constructorDescriptor.mo1806b();
                        Intrinsics.m19858e(classifierDescriptorWithTypeParametersMo1806b2, "getContainingDeclaration(...)");
                        sb.append(ValueClassAwareCaller2.m4255t(classifierDescriptorWithTypeParametersMo1806b2));
                        strMo3811a = sb.toString();
                    } else {
                        strMo3811a = RuntimeTypeMapper.f3074a.m3758g(constructorDescriptor).get_signature();
                    }
                } else {
                    strMo3811a = RuntimeTypeMapper.f3074a.m3758g(constructorDescriptor).get_signature();
                }
                if (Intrinsics.m19854a(strMo3811a, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            Name2 name2M23594j = Name2.m23594j(name);
            Intrinsics.m19858e(name2M23594j, "identifier(...)");
            collectionMo3800E = mo3800E(name2M23594j);
            arrayList = new ArrayList();
            for (Object obj2 : collectionMo3800E) {
                if (Intrinsics.m19854a(RuntimeTypeMapper.f3074a.m3758g((FunctionDescriptor) obj2).get_signature(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        Collection<FunctionDescriptor> collection = collectionMo3800E;
        if (arrayList.size() == 1) {
            return (FunctionDescriptor) _Collections.m21887M0(arrayList);
        }
        String strM21932v0 = _Collections.m21932v0(collection, "\n", null, null, 0, null, d.f3193e, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Function '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(CoreConstants.COLON_CHAR);
        sb2.append(strM21932v0.length() == 0 ? " no members found" : '\n' + strM21932v0);
        throw new KotlinReflectionInternalError(sb2.toString());
    }
}
