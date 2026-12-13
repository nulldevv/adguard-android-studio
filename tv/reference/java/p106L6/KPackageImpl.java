package p106L6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.List;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p044E7.MemberDeserializer;
import p079I6.KCallable;
import p079I6.KDeclarationContainer;
import p079I6.KProperty4;
import p160R6.ConstructorDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p197V7.StringsJVM;
import p205W6.ReflectKotlinClass2;
import p214X6.reflectClassUtil;
import p232Z6.LookupLocation3;
import p357k7.KotlinClassHeader;
import p367l7.C6538l;
import p367l7.C6540n;
import p367l7.C6546t;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples2;
import p386n6.Collections5;
import p387n7.ProtoBufUtil;
import p387n7.TypeTable;
import p397o7.JvmProtoBuf;
import p407p7.JvmMetadataVersion;
import p407p7.JvmNameResolver;
import p407p7.JvmProtoBufUtil;
import p417q7.Name2;
import p437s7.GeneratedMessageLite2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReference;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L6.t, reason: use source file name */
/* JADX INFO: compiled from: KPackageImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001(B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001e\u0010$\u001a\f\u0012\b\u0012\u00060!R\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010&\u001a\u0006\u0012\u0002\b\u00030\u00028TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR\u001e\u0010*\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010)R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m19802d2 = {"LL6/t;", "LL6/n;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lq7/f;", Action.NAME_ATTRIBUTE, "", "LR6/V;", "I", "(Lq7/f;)Ljava/util/Collection;", "LR6/y;", "E", "", "index", "F", "(I)LR6/V;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "k", "Ljava/lang/Class;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "Lm6/g;", "LL6/t$a;", "l", "Lm6/g;", "data", "H", "methodOwner", "LI6/c;", "a", "()Ljava/util/Collection;", "members", "LR6/l;", "D", "constructorDescriptors", "LB7/h;", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", Action.SCOPE_ATTRIBUTE, "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KPackageImpl extends KDeclarationContainerImpl {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Class<?> jClass;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5<a> data;

    /* JADX INFO: renamed from: L6.t$a */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001d\u0010\n\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\u000b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000eR!\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R/\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\f\u0010\u001aR%\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d0\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u0006\u0010\u001f¨\u0006!"}, m19802d2 = {"LL6/t$a;", "LL6/n$b;", "LL6/n;", "<init>", "(LL6/t;)V", "LW6/f;", DateTokenConverter.CONVERTER_KEY, "LL6/H$a;", "getKotlinClass", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", "kotlinClass", "LB7/h;", "e", "getScope", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", Action.SCOPE_ATTRIBUTE, "Ljava/lang/Class;", "f", "Lm6/g;", "()Ljava/lang/Class;", "multifileFacade", "Lm6/s;", "Lp7/f;", "Ll7/l;", "Lp7/e;", "g", "()Lm6/s;", "metadata", "", "LL6/j;", "h", "()Ljava/util/Collection;", "members", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class a extends KDeclarationContainerImpl.b {

        /* JADX INFO: renamed from: j */
        public static final /* synthetic */ KProperty4<Object>[] f3218j = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), Action.SCOPE_ATTRIBUTE, "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(a.class), "members", "getMembers()Ljava/util/Collection;"))};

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

        /* JADX INFO: renamed from: L6.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LW6/f;", "a", "()LW6/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7698a extends Lambda implements InterfaceC0107a<ReflectKotlinClass2> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KPackageImpl f3225e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7698a(KPackageImpl kPackageImpl) {
                super(0);
                this.f3225e = kPackageImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ReflectKotlinClass2 invoke() {
                return ReflectKotlinClass2.f6135c.m7379a(this.f3225e.mo3804i());
            }
        }

        /* JADX INFO: renamed from: L6.t$a$b */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001 \u0002*\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "LL6/j;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/Collection;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Collection<? extends KCallableImpl<?>>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ KPackageImpl f3226e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f3227i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(KPackageImpl kPackageImpl, a aVar) {
                super(0);
                this.f3226e = kPackageImpl;
                this.f3227i = aVar;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Collection<KCallableImpl<?>> invoke() {
                return this.f3226e.m3900G(this.f3227i.m3954g(), KDeclarationContainerImpl.c.DECLARED);
            }
        }

        /* JADX INFO: renamed from: L6.t$a$c */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lm6/s;", "Lp7/f;", "Ll7/l;", "Lp7/e;", "a", "()Lm6/s;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC0107a<Tuples2<? extends JvmNameResolver, ? extends C6538l, ? extends JvmMetadataVersion>> {
            public c() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Tuples2<JvmNameResolver, C6538l, JvmMetadataVersion> invoke() {
                KotlinClassHeader kotlinClassHeaderMo7375b;
                ReflectKotlinClass2 reflectKotlinClass2M3950c = a.this.m3950c();
                if (reflectKotlinClass2M3950c == null || (kotlinClassHeaderMo7375b = reflectKotlinClass2M3950c.mo7375b()) == null) {
                    return null;
                }
                String[] strArrM19761a = kotlinClassHeaderMo7375b.m19761a();
                String[] strArrM19767g = kotlinClassHeaderMo7375b.m19767g();
                if (strArrM19761a == null || strArrM19767g == null) {
                    return null;
                }
                Tuples<JvmNameResolver, C6538l> tuplesM23227m = JvmProtoBufUtil.m23227m(strArrM19761a, strArrM19767g);
                return new Tuples2<>(tuplesM23227m.m21608a(), tuplesM23227m.m21609b(), kotlinClassHeaderMo7375b.m19764d());
            }
        }

        /* JADX INFO: renamed from: L6.t$a$d */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC0107a<Class<?>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ KPackageImpl f3230i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(KPackageImpl kPackageImpl) {
                super(0);
                this.f3230i = kPackageImpl;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Class<?> invoke() {
                KotlinClassHeader kotlinClassHeaderMo7375b;
                ReflectKotlinClass2 reflectKotlinClass2M3950c = a.this.m3950c();
                String strM19765e = (reflectKotlinClass2M3950c == null || (kotlinClassHeaderMo7375b = reflectKotlinClass2M3950c.mo7375b()) == null) ? null : kotlinClassHeaderMo7375b.m19765e();
                if (strM19765e == null || strM19765e.length() <= 0) {
                    return null;
                }
                return this.f3230i.mo3804i().getClassLoader().loadClass(StringsJVM.m7127D(strM19765e, JsonPointer.SEPARATOR, CoreConstants.DOT, false, 4, null));
            }
        }

        /* JADX INFO: renamed from: L6.t$a$e */
        /* JADX INFO: compiled from: KPackageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LB7/h;", "kotlin.jvm.PlatformType", "a", "()LB7/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC0107a<MemberScope3> {
            public e() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final MemberScope3 invoke() {
                ReflectKotlinClass2 reflectKotlinClass2M3950c = a.this.m3950c();
                return reflectKotlinClass2M3950c != null ? a.this.m3914a().m7388c().m7359a(reflectKotlinClass2M3950c) : MemberScope3.b.f336b;
            }
        }

        public a() {
            super();
            this.kotlinClass = ReflectProperties.m3726b(new C7698a(KPackageImpl.this));
            this.scope = ReflectProperties.m3726b(new e());
            Lazy7 lazy7 = Lazy7.PUBLICATION;
            this.multifileFacade = LazyJVM.m21606b(lazy7, new d(KPackageImpl.this));
            this.metadata = LazyJVM.m21606b(lazy7, new c());
            this.members = ReflectProperties.m3726b(new b(KPackageImpl.this, this));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        public final ReflectKotlinClass2 m3950c() {
            return (ReflectKotlinClass2) this.kotlinClass.m3730b(this, f3218j[0]);
        }

        /* JADX INFO: renamed from: d */
        public final Collection<KCallableImpl<?>> m3951d() {
            T tM3730b = this.members.m3730b(this, f3218j[2]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (Collection) tM3730b;
        }

        /* JADX INFO: renamed from: e */
        public final Tuples2<JvmNameResolver, C6538l, JvmMetadataVersion> m3952e() {
            return (Tuples2) this.metadata.getValue();
        }

        /* JADX INFO: renamed from: f */
        public final Class<?> m3953f() {
            return (Class) this.multifileFacade.getValue();
        }

        /* JADX INFO: renamed from: g */
        public final MemberScope3 m3954g() {
            T tM3730b = this.scope.m3730b(this, f3218j[1]);
            Intrinsics.m19858e(tM3730b, "getValue(...)");
            return (MemberScope3) tM3730b;
        }
    }

    /* JADX INFO: renamed from: L6.t$b */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LL6/t$a;", "LL6/t;", "a", "()LL6/t$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<a> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return KPackageImpl.this.new a();
        }
    }

    /* JADX INFO: renamed from: L6.t$c */
    /* JADX INFO: compiled from: KPackageImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c extends FunctionReference implements Function2<MemberDeserializer, C6540n, PropertyDescriptor2> {

        /* JADX INFO: renamed from: e */
        public static final c f3233e = new c();

        public c() {
            super(2);
        }

        @Override // p522kotlin.jvm.internal.CallableReference, p079I6.KCallable
        /* JADX INFO: renamed from: getName */
        public final String getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() {
            return "loadProperty";
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m19809b(MemberDeserializer.class);
        }

        @Override // p522kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor2 mo26418invoke(MemberDeserializer p9, C6540n p10) {
            Intrinsics.m19859f(p9, "p0");
            Intrinsics.m19859f(p10, "p1");
            return p9.m1348l(p10);
        }
    }

    public KPackageImpl(Class<?> jClass) {
        Intrinsics.m19859f(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyJVM.m21606b(Lazy7.PUBLICATION, new b());
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: D */
    public Collection<ConstructorDescriptor> mo3799D() {
        return Collections5.m22325m();
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: E */
    public Collection<FunctionDescriptor> mo3800E(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return m3948P().mo382a(name, LookupLocation3.FROM_REFLECTION);
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: F */
    public PropertyDescriptor2 mo3801F(int index) {
        Tuples2<JvmNameResolver, C6538l, JvmMetadataVersion> tuples2M3952e = this.data.getValue().m3952e();
        if (tuples2M3952e == null) {
            return null;
        }
        JvmNameResolver jvmNameResolverM21618a = tuples2M3952e.m21618a();
        C6538l c6538lM21619b = tuples2M3952e.m21619b();
        JvmMetadataVersion jvmMetadataVersionM21620c = tuples2M3952e.m21620c();
        GeneratedMessageLite2.f<C6538l, List<C6540n>> packageLocalVariable = JvmProtoBuf.f19187n;
        Intrinsics.m19858e(packageLocalVariable, "packageLocalVariable");
        C6540n c6540n = (C6540n) ProtoBufUtil.m22387b(c6538lM21619b, packageLocalVariable, index);
        if (c6540n == null) {
            return null;
        }
        Class<?> clsMo3804i = mo3804i();
        C6546t c6546tM20583V = c6538lM21619b.m20583V();
        Intrinsics.m19858e(c6546tM20583V, "getTypeTable(...)");
        return (PropertyDescriptor2) C7932N.m3770h(clsMo3804i, c6540n, jvmNameResolverM21618a, new TypeTable(c6546tM20583V), jvmMetadataVersionM21620c, c.f3233e);
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: H */
    public Class<?> mo3901H() {
        Class<?> clsM3953f = this.data.getValue().m3953f();
        return clsM3953f == null ? mo3804i() : clsM3953f;
    }

    @Override // p106L6.KDeclarationContainerImpl
    /* JADX INFO: renamed from: I */
    public Collection<PropertyDescriptor2> mo3802I(Name2 name) {
        Intrinsics.m19859f(name, "name");
        return m3948P().mo384c(name, LookupLocation3.FROM_REFLECTION);
    }

    /* JADX INFO: renamed from: P */
    public final MemberScope3 m3948P() {
        return this.data.getValue().m3954g();
    }

    @Override // p079I6.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo2454a() {
        return this.data.getValue().m3951d();
    }

    public boolean equals(Object other) {
        return (other instanceof KPackageImpl) && Intrinsics.m19854a(mo3804i(), ((KPackageImpl) other).mo3804i());
    }

    public int hashCode() {
        return mo3804i().hashCode();
    }

    @Override // p522kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: i */
    public Class<?> mo3804i() {
        return this.jClass;
    }

    public String toString() {
        return "file class " + reflectClassUtil.m7719a(mo3804i()).m23551b();
    }
}
