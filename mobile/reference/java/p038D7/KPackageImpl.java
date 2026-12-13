package p038D7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.List;
import p008A7.KCallable;
import p008A7.KDeclarationContainer;
import p008A7.KProperty4;
import p098J7.ConstructorDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p139N8.StringsJVM;
import p148O7.ReflectKotlinClass2;
import p158P7.reflectClassUtil;
import p178R7.LookupLocation3;
import p295c8.KotlinClassHeader;
import p313d8.C7968l;
import p313d8.C7970n;
import p313d8.C7976t;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples2;
import p334f7.Collections4;
import p335f8.ProtoBufUtil;
import p335f8.TypeTable;
import p346g8.JvmProtoBuf;
import p357h8.JvmMetadataVersion;
import p357h8.JvmNameResolver;
import p357h8.JvmProtoBufUtil;
import p368i8.Name2;
import p390k8.GeneratedMessageLite2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p522w8.MemberDeserializer;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReference;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D7.t, reason: use source file name */
/* JADX INFO: compiled from: KPackageImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001'B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001e\u0010#\u001a\f\u0012\b\u0012\u00060 R\u00020\u00000\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0006\u0012\u0002\b\u00030\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u001e\u0010)\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030&0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010(R\u0014\u00100\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m34209d2 = {"LD7/t;", "LD7/n;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Li8/f;", Action.NAME_ATTRIBUTE, "", "LJ7/V;", "I", "(Li8/f;)Ljava/util/Collection;", "LJ7/y;", "E", "", "index", "F", "(I)LJ7/V;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "k", "Ljava/lang/Class;", "()Ljava/lang/Class;", "Le7/g;", "LD7/t$a;", "l", "Le7/g;", "data", "H", "methodOwner", "LA7/c;", "a", "()Ljava/util/Collection;", "members", "LJ7/l;", "D", "constructorDescriptors", "Lt8/h;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", Action.SCOPE_ATTRIBUTE, "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class KPackageImpl extends KDeclarationContainerImpl {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Class<?> jClass;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5<a> data;

    /* JADX INFO: renamed from: D7.t$a */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001d\u0010\n\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000eR!\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R/\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\f\u0010\u001aR%\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u0006\u0010\u001f¨\u0006!"}, m34209d2 = {"LD7/t$a;", "LD7/n$b;", "LD7/n;", "<init>", "(LD7/t;)V", "LO7/f;", DateTokenConverter.CONVERTER_KEY, "LD7/H$a;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "kotlinClass", "Lt8/h;", "e", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", Action.SCOPE_ATTRIBUTE, "Ljava/lang/Class;", "f", "Le7/g;", "()Ljava/lang/Class;", "multifileFacade", "Le7/s;", "Lh8/f;", "Ld8/l;", "Lh8/e;", "g", "()Le7/s;", "metadata", "", "LD7/j;", "h", "()Ljava/util/Collection;", "members", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class a extends KDeclarationContainerImpl.b {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ KProperty4<Object>[] f1330j = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), Action.SCOPE_ATTRIBUTE, "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(a.class), "members", "getMembers()Ljava/util/Collection;"))};

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final ReflectProperties.a kotlinClass;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final ReflectProperties.a scope;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Lazy5 multifileFacade;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Lazy5 metadata;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ReflectProperties.a members;

        /* JADX INFO: renamed from: D7.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LO7/f;", "a", "()LO7/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10853a extends Lambda implements InterfaceC10177a<ReflectKotlinClass2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KPackageImpl f1337e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10853a(KPackageImpl kPackageImpl) {
                super(0);
                this.f1337e = kPackageImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ReflectKotlinClass2 invoke() {
                return ReflectKotlinClass2.f7965c.m9310a(this.f1337e.mo1960k());
            }
        }

        /* JADX INFO: renamed from: D7.t$a$b */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001 \u0002*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LD7/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KPackageImpl f1338e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f1339i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(KPackageImpl kPackageImpl, a aVar) {
                super(0);
                this.f1338e = kPackageImpl;
                this.f1339i = aVar;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                return this.f1338e.m2057G(this.f1339i.m2111g(), KDeclarationContainerImpl.c.DECLARED);
            }
        }

        /* JADX INFO: renamed from: D7.t$a$c */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Le7/s;", "Lh8/f;", "Ld8/l;", "Lh8/e;", "a", "()Le7/s;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Tuples2<? extends JvmNameResolver, ? extends C7968l, ? extends JvmMetadataVersion>> {
            public c() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Tuples2<JvmNameResolver, C7968l, JvmMetadataVersion> invoke() {
                KotlinClassHeader kotlinClassHeaderMo9306b;
                ReflectKotlinClass2 reflectKotlinClass2M2107c = a.this.m2107c();
                if (reflectKotlinClass2M2107c == null || (kotlinClassHeaderMo9306b = reflectKotlinClass2M2107c.mo9306b()) == null) {
                    return null;
                }
                String[] strArrM16391a = kotlinClassHeaderMo9306b.m16391a();
                String[] strArrM16397g = kotlinClassHeaderMo9306b.m16397g();
                if (strArrM16391a == null || strArrM16397g == null) {
                    return null;
                }
                Tuples<JvmNameResolver, C7968l> tuplesM29627m = JvmProtoBufUtil.m29627m(strArrM16391a, strArrM16397g);
                return new Tuples2<>(tuplesM29627m.m27664a(), tuplesM29627m.m27665b(), kotlinClassHeaderMo9306b.m16394d());
            }
        }

        /* JADX INFO: renamed from: D7.t$a$d */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Class<?>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KPackageImpl f1342i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(KPackageImpl kPackageImpl) {
                super(0);
                this.f1342i = kPackageImpl;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Class<?> invoke() {
                KotlinClassHeader kotlinClassHeaderMo9306b;
                ReflectKotlinClass2 reflectKotlinClass2M2107c = a.this.m2107c();
                String strM16395e = (reflectKotlinClass2M2107c == null || (kotlinClassHeaderMo9306b = reflectKotlinClass2M2107c.mo9306b()) == null) ? null : kotlinClassHeaderMo9306b.m16395e();
                if (strM16395e == null || strM16395e.length() <= 0) {
                    return null;
                }
                return this.f1342i.mo1960k().getClassLoader().loadClass(StringsJVM.m8981D(strM16395e, JsonPointer.SEPARATOR, CoreConstants.DOT, false, 4, null));
            }
        }

        /* JADX INFO: renamed from: D7.t$a$e */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lt8/h;", "kotlin.jvm.PlatformType", "a", "()Lt8/h;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<MemberScope3> {
            public e() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MemberScope3 invoke() {
                ReflectKotlinClass2 reflectKotlinClass2M2107c = a.this.m2107c();
                return reflectKotlinClass2M2107c != null ? a.this.m2071a().m9322c().m9290a(reflectKotlinClass2M2107c) : MemberScope3.b.f40053b;
            }
        }

        public a() {
            super();
            this.kotlinClass = ReflectProperties.m1883c(new C10853a(KPackageImpl.this));
            this.scope = ReflectProperties.m1883c(new e());
            Lazy7 lazy7 = Lazy7.PUBLICATION;
            this.multifileFacade = LazyJVM.m27661a(lazy7, new d(KPackageImpl.this));
            this.metadata = LazyJVM.m27661a(lazy7, new c());
            this.members = ReflectProperties.m1883c(new b(KPackageImpl.this, this));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public final ReflectKotlinClass2 m2107c() {
            return (ReflectKotlinClass2) this.kotlinClass.m1886b(this, f1330j[0]);
        }

        /* JADX INFO: renamed from: d */
        public final Collection<KCallableImpl<?>> m2108d() {
            T tM1886b = this.members.m1886b(this, f1330j[2]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (Collection) tM1886b;
        }

        /* JADX INFO: renamed from: e */
        public final Tuples2<JvmNameResolver, C7968l, JvmMetadataVersion> m2109e() {
            return (Tuples2) this.metadata.getValue();
        }

        /* JADX INFO: renamed from: f */
        public final Class<?> m2110f() {
            return (Class) this.multifileFacade.getValue();
        }

        /* JADX INFO: renamed from: g */
        public final MemberScope3 m2111g() {
            T tM1886b = this.scope.m1886b(this, f1330j[1]);
            Intrinsics3.m34266f(tM1886b, "getValue(...)");
            return (MemberScope3) tM1886b;
        }
    }

    /* JADX INFO: renamed from: D7.t$b */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD7/t$a;", "LD7/t;", "a", "()LD7/t$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<a> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return KPackageImpl.this.new a();
        }
    }

    /* JADX INFO: renamed from: D7.t$c */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReference implements Function2<MemberDeserializer, C7970n, PropertyDescriptor2> {

        /* JADX INFO: renamed from: e */
        public static final c f1345e = new c();

        public c() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 mo40893invoke(MemberDeserializer p10, C7970n p11) {
            Intrinsics3.m34267g(p10, "p0");
            Intrinsics3.m34267g(p11, "p1");
            return p10.m39707l(p11);
        }

        @Override // p568kotlin.jvm.internal.CallableReference, p008A7.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadProperty";
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m34216b(MemberDeserializer.class);
        }

        @Override // p568kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }
    }

    public KPackageImpl(Class<?> jClass) {
        Intrinsics3.m34267g(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyJVM.m27661a(Lazy7.PUBLICATION, new b());
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: D */
    public Collection<ConstructorDescriptor> mo1955D() {
        return Collections4.m28624m();
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: E */
    public Collection<FunctionDescriptor> mo1956E(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return m2105P().mo1454c(name, LookupLocation3.FROM_REFLECTION);
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: F */
    public PropertyDescriptor2 mo1957F(int index) {
        Tuples2<JvmNameResolver, C7968l, JvmMetadataVersion> tuples2M2109e = this.data.getValue().m2109e();
        if (tuples2M2109e == null) {
            return null;
        }
        JvmNameResolver jvmNameResolverM27674a = tuples2M2109e.m27674a();
        C7968l c7968lM27675b = tuples2M2109e.m27675b();
        JvmMetadataVersion jvmMetadataVersionM27676c = tuples2M2109e.m27676c();
        GeneratedMessageLite2.f<C7968l, List<C7970n>> packageLocalVariable = JvmProtoBuf.f32445n;
        Intrinsics3.m34266f(packageLocalVariable, "packageLocalVariable");
        C7970n c7970n = (C7970n) ProtoBufUtil.m28686b(c7968lM27675b, packageLocalVariable, index);
        if (c7970n == null) {
            return null;
        }
        Class<?> clsMo1960k = mo1960k();
        C7976t c7976tM26970V = c7968lM27675b.m26970V();
        Intrinsics3.m34266f(c7976tM26970V, "getTypeTable(...)");
        return (PropertyDescriptor2) C11746N.m1926h(clsMo1960k, c7970n, jvmNameResolverM27674a, new TypeTable(c7976tM26970V), jvmMetadataVersionM27676c, c.f1345e);
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: H */
    public Class<?> mo2058H() {
        Class<?> clsM2110f = this.data.getValue().m2110f();
        return clsM2110f == null ? mo1960k() : clsM2110f;
    }

    @Override // p038D7.KDeclarationContainerImpl
    /* JADX INFO: renamed from: I */
    public Collection<PropertyDescriptor2> mo1958I(Name2 name) {
        Intrinsics3.m34267g(name, "name");
        return m2105P().mo1452a(name, LookupLocation3.FROM_REFLECTION);
    }

    /* JADX INFO: renamed from: P */
    public final MemberScope3 m2105P() {
        return this.data.getValue().m2111g();
    }

    @Override // p008A7.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo222a() {
        return this.data.getValue().m2108d();
    }

    public boolean equals(Object other) {
        return (other instanceof KPackageImpl) && Intrinsics3.m34262b(mo1960k(), ((KPackageImpl) other).mo1960k());
    }

    public int hashCode() {
        return mo1960k().hashCode();
    }

    @Override // p568kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: k */
    public Class<?> mo1960k() {
        return this.jClass;
    }

    public String toString() {
        return "file class " + reflectClassUtil.m9730a(mo1960k()).m29854b();
    }
}
