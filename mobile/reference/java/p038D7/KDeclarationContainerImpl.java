package p038D7;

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
import p008A7.KProperty4;
import p048E7.ValueClassAwareCaller2;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassifierDescriptorWithTypeParameters;
import p098J7.ConstructorDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p139N8.MatchResult2;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p148O7.ReflectJavaClassFinder2;
import p148O7.RuntimeModuleData;
import p158P7.reflectClassUtil;
import p323e7.Unit;
import p334f7.MapsJVM;
import p334f7._Collections;
import p368i8.Name2;
import p401l8.DescriptorRenderer2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p412m8.inlineClassesUtils;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p489t8.ResolutionScope;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.ClassBasedDeclarationContainer;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D7.n, reason: use source file name */
/* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u0000 J2\u00020\u0001:\u0003KLMB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b(\u0010'JG\u0010.\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u0005\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010-\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010/J?\u00100\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u0005\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)H\u0002¢\u0006\u0004\b0\u00101J/\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u0006\u0012\u0002\b\u00030)2\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)02H\u0002¢\u0006\u0004\b3\u00104J1\u00109\u001a\u0002082\u0010\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)052\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u00107\u001a\u00020!H\u0002¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)022\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b;\u0010<J+\u0010?\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\f2\u0006\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@J\u001b\u0010A\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\bA\u0010BR\u0018\u0010E\u001a\u0006\u0012\u0002\b\u00030)8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006N"}, m34209d2 = {"LD7/n;", "Lkotlin/jvm/internal/e;", "<init>", "()V", "Li8/f;", Action.NAME_ATTRIBUTE, "", "LJ7/V;", "I", "(Li8/f;)Ljava/util/Collection;", "LJ7/y;", "E", "", "index", "F", "(I)LJ7/V;", "Lt8/h;", Action.SCOPE_ATTRIBUTE, "LD7/n$c;", "belonginess", "LD7/j;", "G", "(Lt8/h;LD7/n$c;)Ljava/util/Collection;", "", "signature", "B", "(Ljava/lang/String;Ljava/lang/String;)LJ7/V;", "z", "(Ljava/lang/String;Ljava/lang/String;)LJ7/y;", "desc", "Ljava/lang/reflect/Method;", "A", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "", "isMember", "y", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Constructor;", "w", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "x", "Ljava/lang/Class;", "", "parameterTypes", "returnType", "isStaticDefault", "L", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "O", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "N", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", "isConstructor", "Le7/E;", "v", "(Ljava/util/List;Ljava/lang/String;Z)V", "J", "(Ljava/lang/String;)Ljava/util/List;", "begin", "end", "M", "(Ljava/lang/String;II)Ljava/lang/Class;", "K", "(Ljava/lang/String;)Ljava/lang/Class;", "H", "()Ljava/lang/Class;", "methodOwner", "LJ7/l;", "D", "()Ljava/util/Collection;", "constructorDescriptors", "e", "a", "b", "c", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Class<?> f1299i = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: j */
    public static final Regex4 f1300j = new Regex4("<v#(\\d+)>");

    /* JADX INFO: renamed from: D7.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LD7/n$a;", "", "<init>", "()V", "LN8/k;", "LOCAL_PROPERTY_SIGNATURE", "LN8/k;", "a", "()LN8/k;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Regex4 m2070a() {
            return KDeclarationContainerImpl.f1300j;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: D7.n$b */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LD7/n$b;", "", "<init>", "(LD7/n;)V", "LO7/k;", "a", "LD7/H$a;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public abstract class b {

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ KProperty4<Object>[] f1301c = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(b.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ReflectProperties.a moduleData;

        /* JADX INFO: renamed from: D7.n$b$a */
        /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO7/k;", "kotlin.jvm.PlatformType", "a", "()LO7/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<RuntimeModuleData> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KDeclarationContainerImpl f1304e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(KDeclarationContainerImpl kDeclarationContainerImpl) {
                super(0);
                this.f1304e = kDeclarationContainerImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RuntimeModuleData invoke() {
                return moduleByClassLoader.m1880a(this.f1304e.mo1960k());
            }
        }

        public b() {
            this.moduleData = ReflectProperties.m1883c(new a(KDeclarationContainerImpl.this));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final RuntimeModuleData m2071a() {
            T tM1886b = this.moduleData.m1886b(this, f1301c[0]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (RuntimeModuleData) tM1886b;
        }
    }

    /* JADX INFO: renamed from: D7.n$c */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"LD7/n$c;", "", "<init>", "(Ljava/lang/String;I)V", "LJ7/b;", "member", "", "accept", "(LJ7/b;)Z", "DECLARED", ActionConst.INHERITED, "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum c {
        DECLARED,
        INHERITED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public final boolean accept(CallableMemberDescriptor member) {
            Intrinsics3.m34267g(member, "member");
            return member.mo1446j().isReal() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: D7.n$d */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ7/y;", "descriptor", "", "a", "(LJ7/y;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<FunctionDescriptor, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final d f1305e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(FunctionDescriptor descriptor) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            return DescriptorRenderer2.f37029j.mo34403q(descriptor) + " | " + RuntimeTypeMapper.f1186a.m1914g(descriptor).get_signature();
        }
    }

    /* JADX INFO: renamed from: D7.n$e */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LJ7/V;", "descriptor", "", "a", "(LJ7/V;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<PropertyDescriptor2, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final e f1306e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(PropertyDescriptor2 descriptor) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            return DescriptorRenderer2.f37029j.mo34403q(descriptor) + " | " + RuntimeTypeMapper.f1186a.m1913f(descriptor).getString();
        }
    }

    /* JADX INFO: renamed from: D7.n$f */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LJ7/u;", "kotlin.jvm.PlatformType", "first", "second", "", "invoke", "(Lorg/jetbrains/kotlin/descriptors/DescriptorVisibility;Lorg/jetbrains/kotlin/descriptors/DescriptorVisibility;)Ljava/lang/Integer;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<DescriptorVisibility2, DescriptorVisibility2, Integer> {

        /* JADX INFO: renamed from: e */
        public static final f f1307e = new f();

        public f() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer mo40893invoke(DescriptorVisibility2 descriptorVisibility2, DescriptorVisibility2 descriptorVisibility3) {
            Integer numM6966d = DescriptorVisibilities.m6966d(descriptorVisibility2, descriptorVisibility3);
            return Integer.valueOf(numM6966d == null ? 0 : numM6966d.intValue());
        }
    }

    /* JADX INFO: renamed from: D7.n$g */
    /* JADX INFO: compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"D7/n$g", "LD7/e;", "LJ7/l;", "descriptor", "Le7/E;", "data", "LD7/j;", "visitConstructorDescriptor", "(Lorg/jetbrains/kotlin/descriptors/ConstructorDescriptor;Le7/E;)LD7/j;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends util2 {
        public g(KDeclarationContainerImpl kDeclarationContainerImpl) {
            super(kDeclarationContainerImpl);
        }

        @Override // p128M7.DeclarationDescriptorVisitorEmptyBodies, p098J7.DeclarationDescriptorVisitor
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public KCallableImpl<?> mo2076c(ConstructorDescriptor descriptor, Unit data) {
            Intrinsics3.m34267g(descriptor, "descriptor");
            Intrinsics3.m34267g(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }
    }

    /* JADX INFO: renamed from: C */
    public static final int m2052C(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        return ((Number) tmp0.mo40893invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: renamed from: A */
    public final Method m2055A(String name, String desc) {
        Method methodM2061L;
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(desc, "desc");
        if (Intrinsics3.m34262b(name, "<init>")) {
            return null;
        }
        Class<?>[] clsArr = (Class[]) m2059J(desc).toArray(new Class[0]);
        Class<?> clsM2060K = m2060K(desc);
        Method methodM2061L2 = m2061L(mo2058H(), name, clsArr, clsM2060K, false);
        if (methodM2061L2 != null) {
            return methodM2061L2;
        }
        if (!mo2058H().isInterface() || (methodM2061L = m2061L(Object.class, name, clsArr, clsM2060K, false)) == null) {
            return null;
        }
        return methodM2061L;
    }

    /* JADX INFO: renamed from: B */
    public final PropertyDescriptor2 m2056B(String name, String signature) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
        MatchResult2 matchResult2M8870d = f1300j.m8870d(signature);
        if (matchResult2M8870d != null) {
            String str = matchResult2M8870d.mo8854a().getMatch().mo8855b().get(1);
            PropertyDescriptor2 propertyDescriptor2Mo1957F = mo1957F(Integer.parseInt(str));
            if (propertyDescriptor2Mo1957F != null) {
                return propertyDescriptor2Mo1957F;
            }
            throw new KotlinReflectionInternalError("Local property #" + str + " not found in " + mo1960k());
        }
        Name2 name2M29897j = Name2.m29897j(name);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        Collection<PropertyDescriptor2> collectionMo1958I = mo1958I(name2M29897j);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo1958I) {
            if (Intrinsics3.m34262b(RuntimeTypeMapper.f1186a.m1913f((PropertyDescriptor2) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new KotlinReflectionInternalError("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (PropertyDescriptor2) _Collections.m28179M0(arrayList);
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
        Collection collectionValues = MapsJVM.m28277g(linkedHashMap, new C0388m(f.f1307e)).values();
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        List list = (List) _Collections.m28224v0(collectionValues);
        if (list.size() == 1) {
            Intrinsics3.m34264d(list);
            return (PropertyDescriptor2) _Collections.m28214l0(list);
        }
        Name2 name2M29897j2 = Name2.m29897j(name);
        Intrinsics3.m34266f(name2M29897j2, "identifier(...)");
        String strM28223u0 = _Collections.m28223u0(mo1958I(name2M29897j2), "\n", null, null, 0, null, e.f1306e, 30, null);
        StringBuilder sb = new StringBuilder();
        sb.append("Property '");
        sb.append(name);
        sb.append("' (JVM signature: ");
        sb.append(signature);
        sb.append(") not resolved in ");
        sb.append(this);
        sb.append(CoreConstants.COLON_CHAR);
        sb.append(strM28223u0.length() == 0 ? " no members found" : '\n' + strM28223u0);
        throw new KotlinReflectionInternalError(sb.toString());
    }

    /* JADX INFO: renamed from: D */
    public abstract Collection<ConstructorDescriptor> mo1955D();

    /* JADX INFO: renamed from: E */
    public abstract Collection<FunctionDescriptor> mo1956E(Name2 name);

    /* JADX INFO: renamed from: F */
    public abstract PropertyDescriptor2 mo1957F(int index);

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    /* JADX INFO: renamed from: G */
    public final Collection<KCallableImpl<?>> m2057G(MemberScope3 scope, c belonginess) {
        KCallableImpl kCallableImpl;
        Intrinsics3.m34267g(scope, "scope");
        Intrinsics3.m34267g(belonginess, "belonginess");
        g gVar = new g(this);
        Collection<DeclarationDescriptor> collectionM38221a = ResolutionScope.a.m38221a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (DeclarationDescriptor declarationDescriptor : collectionM38221a) {
            if (declarationDescriptor instanceof CallableMemberDescriptor) {
                CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) declarationDescriptor;
                if (Intrinsics3.m34262b(callableMemberDescriptor.getVisibility(), DescriptorVisibilities.f5892h) || !belonginess.accept(callableMemberDescriptor)) {
                    kCallableImpl = null;
                } else {
                    kCallableImpl = (KCallableImpl) declarationDescriptor.mo1432p0(gVar, Unit.f31232a);
                }
            } else {
                kCallableImpl = null;
            }
            if (kCallableImpl != null) {
                arrayList.add(kCallableImpl);
            }
        }
        return _Collections.m28194Z0(arrayList);
    }

    /* JADX INFO: renamed from: H */
    public Class<?> mo2058H() {
        Class<?> clsM9735f = reflectClassUtil.m9735f(mo1960k());
        return clsM9735f == null ? mo1960k() : clsM9735f;
    }

    /* JADX INFO: renamed from: I */
    public abstract Collection<PropertyDescriptor2> mo1958I(Name2 name);

    /* JADX INFO: renamed from: J */
    public final List<Class<?>> m2059J(String desc) {
        int iM9042b0;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (desc.charAt(i10) != ')') {
            int i11 = i10;
            while (desc.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = desc.charAt(i11);
            if (Strings2.m9016O("VZCBSIFJD", cCharAt, false, 2, null)) {
                iM9042b0 = i11 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                iM9042b0 = Strings2.m9042b0(desc, ';', i10, false, 4, null) + 1;
            }
            arrayList.add(m2062M(desc, i10, iM9042b0));
            i10 = iM9042b0;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: K */
    public final Class<?> m2060K(String desc) {
        return m2062M(desc, Strings2.m9042b0(desc, CoreConstants.RIGHT_PARENTHESIS_CHAR, 0, false, 6, null) + 1, desc.length());
    }

    /* JADX INFO: renamed from: L */
    public final Method m2061L(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z9) {
        Method methodM2061L;
        if (z9) {
            clsArr[0] = cls;
        }
        Method methodM2064O = m2064O(cls, str, clsArr, cls2);
        if (methodM2064O != null) {
            return methodM2064O;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && (methodM2061L = m2061L(superclass, str, clsArr, cls2, z9)) != null) {
            return methodM2061L;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics3.m34266f(interfaces, "getInterfaces(...)");
        for (Class<?> cls3 : interfaces) {
            Intrinsics3.m34264d(cls3);
            Method methodM2061L2 = m2061L(cls3, str, clsArr, cls2, z9);
            if (methodM2061L2 != null) {
                return methodM2061L2;
            }
            if (z9) {
                Class<?> clsM9304a = ReflectJavaClassFinder2.m9304a(reflectClassUtil.m9734e(cls3), cls3.getName() + "$DefaultImpls");
                if (clsM9304a != null) {
                    clsArr[0] = cls3;
                    Method methodM2064O2 = m2064O(clsM9304a, str, clsArr, cls2);
                    if (methodM2064O2 != null) {
                        return methodM2064O2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public final Class<?> m2062M(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'L') {
            ClassLoader classLoaderM9734e = reflectClassUtil.m9734e(mo1960k());
            String strSubstring = desc.substring(begin + 1, end - 1);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderM9734e.loadClass(StringsJVM.m8981D(strSubstring, JsonPointer.SEPARATOR, CoreConstants.DOT, false, 4, null));
            Intrinsics3.m34266f(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == '[') {
            return C11746N.m1924f(m2062M(desc, begin + 1, end));
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            Intrinsics3.m34266f(TYPE, "TYPE");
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
    public final Constructor<?> m2063N(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: O */
    public final Method m2064O(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics3.m34262b(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics3.m34266f(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (Intrinsics3.m34262b(method.getName(), str) && Intrinsics3.m34262b(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m2065v(List<Class<?>> result, String desc, boolean isConstructor) {
        List<Class<?>> listM2059J = m2059J(desc);
        result.addAll(listM2059J);
        int size = (listM2059J.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class<?> TYPE = Integer.TYPE;
            Intrinsics3.m34266f(TYPE, "TYPE");
            result.add(TYPE);
        }
        if (!isConstructor) {
            result.add(Object.class);
            return;
        }
        Class<?> DEFAULT_CONSTRUCTOR_MARKER = f1299i;
        result.remove(DEFAULT_CONSTRUCTOR_MARKER);
        Intrinsics3.m34266f(DEFAULT_CONSTRUCTOR_MARKER, "DEFAULT_CONSTRUCTOR_MARKER");
        result.add(DEFAULT_CONSTRUCTOR_MARKER);
    }

    /* JADX INFO: renamed from: w */
    public final Constructor<?> m2066w(String desc) {
        Intrinsics3.m34267g(desc, "desc");
        return m2063N(mo1960k(), m2059J(desc));
    }

    /* JADX INFO: renamed from: x */
    public final Constructor<?> m2067x(String desc) {
        Intrinsics3.m34267g(desc, "desc");
        Class<?> clsMo1960k = mo1960k();
        ArrayList arrayList = new ArrayList();
        m2065v(arrayList, desc, true);
        Unit unit = Unit.f31232a;
        return m2063N(clsMo1960k, arrayList);
    }

    /* JADX INFO: renamed from: y */
    public final Method m2068y(String name, String desc, boolean isMember) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(desc, "desc");
        if (Intrinsics3.m34262b(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(mo1960k());
        }
        m2065v(arrayList, desc, false);
        return m2061L(mo2058H(), name + "$default", (Class[]) arrayList.toArray(new Class[0]), m2060K(desc), isMember);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ac  */
    /* JADX INFO: renamed from: z */
    public final FunctionDescriptor m2069z(String name, String signature) {
        Collection<FunctionDescriptor> collectionMo1956E;
        ArrayList arrayList;
        String strMo1967a;
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
        if (Intrinsics3.m34262b(name, "<init>")) {
            collectionMo1956E = _Collections.m28194Z0(mo1955D());
            arrayList = new ArrayList();
            for (Object obj : collectionMo1956E) {
                ConstructorDescriptor constructorDescriptor = (ConstructorDescriptor) obj;
                if (constructorDescriptor.mo6938y()) {
                    ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1427b = constructorDescriptor.mo1427b();
                    Intrinsics3.m34266f(classifierDescriptorWithTypeParametersMo1427b, "getContainingDeclaration(...)");
                    if (inlineClassesUtils.m35208d(classifierDescriptorWithTypeParametersMo1427b)) {
                        String strMo1967a2 = RuntimeTypeMapper.f1186a.m1914g(constructorDescriptor).get_signature();
                        if (!StringsJVM.m8988K(strMo1967a2, "constructor-impl", false, 2, null) || !StringsJVM.m8995w(strMo1967a2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + constructorDescriptor + ": " + strMo1967a2).toString());
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(Strings2.m9067u0(strMo1967a2, "V"));
                        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersMo1427b2 = constructorDescriptor.mo1427b();
                        Intrinsics3.m34266f(classifierDescriptorWithTypeParametersMo1427b2, "getContainingDeclaration(...)");
                        sb.append(ValueClassAwareCaller2.m3054t(classifierDescriptorWithTypeParametersMo1427b2));
                        strMo1967a = sb.toString();
                    } else {
                        strMo1967a = RuntimeTypeMapper.f1186a.m1914g(constructorDescriptor).get_signature();
                    }
                } else {
                    strMo1967a = RuntimeTypeMapper.f1186a.m1914g(constructorDescriptor).get_signature();
                }
                if (Intrinsics3.m34262b(strMo1967a, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            Name2 name2M29897j = Name2.m29897j(name);
            Intrinsics3.m34266f(name2M29897j, "identifier(...)");
            collectionMo1956E = mo1956E(name2M29897j);
            arrayList = new ArrayList();
            for (Object obj2 : collectionMo1956E) {
                if (Intrinsics3.m34262b(RuntimeTypeMapper.f1186a.m1914g((FunctionDescriptor) obj2).get_signature(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        Collection<FunctionDescriptor> collection = collectionMo1956E;
        if (arrayList.size() == 1) {
            return (FunctionDescriptor) _Collections.m28179M0(arrayList);
        }
        String strM28223u0 = _Collections.m28223u0(collection, "\n", null, null, 0, null, d.f1305e, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Function '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(CoreConstants.COLON_CHAR);
        sb2.append(strM28223u0.length() == 0 ? " no members found" : '\n' + strM28223u0);
        throw new KotlinReflectionInternalError(sb2.toString());
    }
}
