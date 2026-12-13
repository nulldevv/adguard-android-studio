package p522w8;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.PackageFragmentDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p128M7.FieldDescriptorImpl;
import p128M7.PropertyGetterDescriptorImpl;
import p128M7.PropertySetterDescriptorImpl;
import p128M7.ValueParameterDescriptorImpl;
import p313d8.C7958b;
import p313d8.C7960d;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7974r;
import p313d8.C7975s;
import p313d8.C7977u;
import p313d8.EnumC7967k;
import p313d8.EnumC7980x;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p335f8.Flags2;
import p335f8.VersionRequirement;
import p335f8.protoTypeTableUtil;
import p368i8.Name2;
import p390k8.MessageLite2;
import p412m8.DescriptorFactory;
import p434o8.AbstractC9874g;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p543y8.DeserializedAnnotations;
import p543y8.DeserializedAnnotations2;
import p543y8.DeserializedClassDescriptor;
import p543y8.DeserializedMemberDescriptor2;
import p543y8.DeserializedMemberDescriptor4;
import p543y8.DeserializedMemberDescriptor5;
import p543y8.DeserializedMemberDescriptor6;
import p553z8.storage6;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w8.x, reason: use source file name */
/* JADX INFO: compiled from: MemberDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class MemberDeserializer {

    /* JADX INFO: renamed from: a */
    public final context6 f41652a;

    /* JADX INFO: renamed from: b */
    public final AnnotationDeserializer f41653b;

    /* JADX INFO: renamed from: w8.x$a */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MessageLite2 f41655i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnnotatedCallableKind f41656j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
            super(0);
            this.f41655i = messageLite2;
            this.f41656j = annotatedCallableKind;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            List<? extends AnnotationDescriptor> listM28194Z0;
            MemberDeserializer memberDeserializer = MemberDeserializer.this;
            ProtoContainer protoContainerM39698c = memberDeserializer.m39698c(memberDeserializer.f41652a.m39679e());
            if (protoContainerM39698c != null) {
                listM28194Z0 = _Collections.m28194Z0(MemberDeserializer.this.f41652a.m39677c().m39649d().mo15742f(protoContainerM39698c, this.f41655i, this.f41656j));
            } else {
                listM28194Z0 = null;
            }
            return listM28194Z0 == null ? Collections4.m28624m() : listM28194Z0;
        }
    }

    /* JADX INFO: renamed from: w8.x$b */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class b extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f41658i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C7970n f41659j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z9, C7970n c7970n) {
            super(0);
            this.f41658i = z9;
            this.f41659j = c7970n;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            List<? extends AnnotationDescriptor> listM28194Z0;
            MemberDeserializer memberDeserializer = MemberDeserializer.this;
            ProtoContainer protoContainerM39698c = memberDeserializer.m39698c(memberDeserializer.f41652a.m39679e());
            if (protoContainerM39698c != null) {
                boolean z9 = this.f41658i;
                MemberDeserializer memberDeserializer2 = MemberDeserializer.this;
                C7970n c7970n = this.f41659j;
                listM28194Z0 = z9 ? _Collections.m28194Z0(memberDeserializer2.f41652a.m39677c().m39649d().mo15744h(protoContainerM39698c, c7970n)) : _Collections.m28194Z0(memberDeserializer2.f41652a.m39677c().m39649d().mo15745i(protoContainerM39698c, c7970n));
            } else {
                listM28194Z0 = null;
            }
            return listM28194Z0 == null ? Collections4.m28624m() : listM28194Z0;
        }
    }

    /* JADX INFO: renamed from: w8.x$c */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class c extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MessageLite2 f41661i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AnnotatedCallableKind f41662j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
            super(0);
            this.f41661i = messageLite2;
            this.f41662j = annotatedCallableKind;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            List<AnnotationDescriptor> listMo15747k;
            MemberDeserializer memberDeserializer = MemberDeserializer.this;
            ProtoContainer protoContainerM39698c = memberDeserializer.m39698c(memberDeserializer.f41652a.m39679e());
            if (protoContainerM39698c != null) {
                listMo15747k = MemberDeserializer.this.f41652a.m39677c().m39649d().mo15747k(protoContainerM39698c, this.f41661i, this.f41662j);
            } else {
                listMo15747k = null;
            }
            return listMo15747k == null ? Collections4.m28624m() : listMo15747k;
        }
    }

    /* JADX INFO: renamed from: w8.x$d */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class d extends Lambda implements InterfaceC10177a<storage6<? extends AbstractC9874g<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7970n f41664i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeserializedMemberDescriptor4 f41665j;

        /* JADX INFO: renamed from: w8.x$d$a */
        /* JADX INFO: compiled from: MemberDeserializer.kt */
        public static final class a extends Lambda implements InterfaceC10177a<AbstractC9874g<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MemberDeserializer f41666e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7970n f41667i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DeserializedMemberDescriptor4 f41668j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MemberDeserializer memberDeserializer, C7970n c7970n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
                super(0);
                this.f41666e = memberDeserializer;
                this.f41667i = c7970n;
                this.f41668j = deserializedMemberDescriptor4;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC9874g<?> invoke() {
                MemberDeserializer memberDeserializer = this.f41666e;
                ProtoContainer protoContainerM39698c = memberDeserializer.m39698c(memberDeserializer.f41652a.m39679e());
                Intrinsics3.m34264d(protoContainerM39698c);
                AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC9874g<?>> annotationAndConstantLoaderM39649d = this.f41666e.f41652a.m39677c().m39649d();
                C7970n c7970n = this.f41667i;
                KotlinType2 returnType = this.f41668j.getReturnType();
                Intrinsics3.m34266f(returnType, "getReturnType(...)");
                return annotationAndConstantLoaderM39649d.mo15726a(protoContainerM39698c, c7970n, returnType);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C7970n c7970n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
            super(0);
            this.f41664i = c7970n;
            this.f41665j = deserializedMemberDescriptor4;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final storage6<AbstractC9874g<?>> invoke() {
            return MemberDeserializer.this.f41652a.m39682h().mo40844a(new a(MemberDeserializer.this, this.f41664i, this.f41665j));
        }
    }

    /* JADX INFO: renamed from: w8.x$e */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class e extends Lambda implements InterfaceC10177a<storage6<? extends AbstractC9874g<?>>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C7970n f41670i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeserializedMemberDescriptor4 f41671j;

        /* JADX INFO: renamed from: w8.x$e$a */
        /* JADX INFO: compiled from: MemberDeserializer.kt */
        public static final class a extends Lambda implements InterfaceC10177a<AbstractC9874g<?>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MemberDeserializer f41672e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C7970n f41673i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ DeserializedMemberDescriptor4 f41674j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MemberDeserializer memberDeserializer, C7970n c7970n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
                super(0);
                this.f41672e = memberDeserializer;
                this.f41673i = c7970n;
                this.f41674j = deserializedMemberDescriptor4;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC9874g<?> invoke() {
                MemberDeserializer memberDeserializer = this.f41672e;
                ProtoContainer protoContainerM39698c = memberDeserializer.m39698c(memberDeserializer.f41652a.m39679e());
                Intrinsics3.m34264d(protoContainerM39698c);
                AnnotationAndConstantLoader<AnnotationDescriptor, AbstractC9874g<?>> annotationAndConstantLoaderM39649d = this.f41672e.f41652a.m39677c().m39649d();
                C7970n c7970n = this.f41673i;
                KotlinType2 returnType = this.f41674j.getReturnType();
                Intrinsics3.m34266f(returnType, "getReturnType(...)");
                return annotationAndConstantLoaderM39649d.mo15727c(protoContainerM39698c, c7970n, returnType);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C7970n c7970n, DeserializedMemberDescriptor4 deserializedMemberDescriptor4) {
            super(0);
            this.f41670i = c7970n;
            this.f41671j = deserializedMemberDescriptor4;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final storage6<AbstractC9874g<?>> invoke() {
            return MemberDeserializer.this.f41652a.m39682h().mo40844a(new a(MemberDeserializer.this, this.f41670i, this.f41671j));
        }
    }

    /* JADX INFO: renamed from: w8.x$f */
    /* JADX INFO: compiled from: MemberDeserializer.kt */
    public static final class f extends Lambda implements InterfaceC10177a<List<? extends AnnotationDescriptor>> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtoContainer f41676i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ MessageLite2 f41677j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnnotatedCallableKind f41678k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ int f41679l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C7977u f41680m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ProtoContainer protoContainer, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind, int i10, C7977u c7977u) {
            super(0);
            this.f41676i = protoContainer;
            this.f41677j = messageLite2;
            this.f41678k = annotatedCallableKind;
            this.f41679l = i10;
            this.f41680m = c7977u;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends AnnotationDescriptor> invoke() {
            return _Collections.m28194Z0(MemberDeserializer.this.f41652a.m39677c().m39649d().mo15741e(this.f41676i, this.f41677j, this.f41678k, this.f41679l, this.f41680m));
        }
    }

    public MemberDeserializer(context6 c10) {
        Intrinsics3.m34267g(c10, "c");
        this.f41652a = c10;
        this.f41653b = new AnnotationDeserializer(c10.m39677c().m39662q(), c10.m39677c().m39663r());
    }

    /* JADX INFO: renamed from: c */
    public final ProtoContainer m39698c(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return new ProtoContainer.b(((PackageFragmentDescriptor) declarationDescriptor).mo6879d(), this.f41652a.m39681g(), this.f41652a.m39684j(), this.f41652a.m39678d());
        }
        if (declarationDescriptor instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) declarationDescriptor).m40478b1();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final Annotations3 m39699d(MessageLite2 messageLite2, int i10, AnnotatedCallableKind annotatedCallableKind) {
        return !Flags2.f31964c.mo28671d(i10).booleanValue() ? Annotations3.f6132a.m7218b() : new DeserializedAnnotations2(this.f41652a.m39682h(), new a(messageLite2, annotatedCallableKind));
    }

    /* JADX INFO: renamed from: e */
    public final ReceiverParameterDescriptor m39700e() {
        DeclarationDescriptor declarationDescriptorM39679e = this.f41652a.m39679e();
        ClassDescriptor classDescriptor = declarationDescriptorM39679e instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM39679e : null;
        if (classDescriptor != null) {
            return classDescriptor.mo6914F0();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final Annotations3 m39701f(C7970n c7970n, boolean z9) {
        return !Flags2.f31964c.mo28671d(c7970n.m27058b0()).booleanValue() ? Annotations3.f6132a.m7218b() : new DeserializedAnnotations2(this.f41652a.m39682h(), new b(z9, c7970n));
    }

    /* JADX INFO: renamed from: g */
    public final Annotations3 m39702g(MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
        return new DeserializedAnnotations(this.f41652a.m39682h(), new c(messageLite2, annotatedCallableKind));
    }

    /* JADX INFO: renamed from: h */
    public final void m39703h(DeserializedMemberDescriptor5 deserializedMemberDescriptor5, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<? extends ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<? extends ValueParameterDescriptor> list3, KotlinType2 kotlinType2, Modality modality, DescriptorVisibility2 descriptorVisibility2, Map<? extends CallableDescriptor.a<?>, ?> map) {
        deserializedMemberDescriptor5.mo7960l1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType2, modality, descriptorVisibility2, map);
    }

    /* JADX INFO: renamed from: i */
    public final ClassConstructorDescriptor m39704i(C7960d proto, boolean z9) {
        Intrinsics3.m34267g(proto, "proto");
        DeclarationDescriptor declarationDescriptorM39679e = this.f41652a.m39679e();
        Intrinsics3.m34265e(declarationDescriptorM39679e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorM39679e;
        int iM26715J = proto.m26715J();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        DeserializedMemberDescriptor2 deserializedMemberDescriptor2 = new DeserializedMemberDescriptor2(classDescriptor, null, m39699d(proto, iM26715J, annotatedCallableKind), z9, CallableMemberDescriptor.a.DECLARATION, proto, this.f41652a.m39681g(), this.f41652a.m39684j(), this.f41652a.m39685k(), this.f41652a.m39678d(), null, 1024, null);
        MemberDeserializer memberDeserializerM39680f = context6.m39675b(this.f41652a, deserializedMemberDescriptor2, Collections4.m28624m(), null, null, null, null, 60, null).m39680f();
        List<C7977u> listM26718M = proto.m26718M();
        Intrinsics3.m34266f(listM26718M, "getValueParameterList(...)");
        deserializedMemberDescriptor2.m8028n1(memberDeserializerM39680f.m39710o(listM26718M, proto, annotatedCallableKind), ProtoEnumFlagsUtils.m39587a(ProtoEnumFlags.f41545a, Flags2.f31965d.mo28671d(proto.m26715J())));
        deserializedMemberDescriptor2.m8077d1(classDescriptor.mo6912r());
        deserializedMemberDescriptor2.m8068T0(classDescriptor.mo1436J());
        deserializedMemberDescriptor2.mo8070V0(!Flags2.f31976o.mo28671d(proto.m26715J()).booleanValue());
        return deserializedMemberDescriptor2;
    }

    /* JADX INFO: renamed from: j */
    public final SimpleFunctionDescriptor m39705j(C7965i proto) {
        KotlinType2 kotlinType2M39606q;
        Intrinsics3.m34267g(proto, "proto");
        int iM26897d0 = proto.m26913t0() ? proto.m26897d0() : m39706k(proto.m26899f0());
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        Annotations3 annotations3M39699d = m39699d(proto, iM26897d0, annotatedCallableKind);
        Annotations3 annotations3M39702g = protoTypeTableUtil.m28693g(proto) ? m39702g(proto, annotatedCallableKind) : Annotations3.f6132a.m7218b();
        DeserializedMemberDescriptor5 deserializedMemberDescriptor5 = new DeserializedMemberDescriptor5(this.f41652a.m39679e(), null, annotations3M39699d, NameResolverUtil.m39716b(this.f41652a.m39681g(), proto.m26898e0()), ProtoEnumFlagsUtils.m39588b(ProtoEnumFlags.f41545a, Flags2.f31977p.mo28671d(iM26897d0)), proto, this.f41652a.m39681g(), this.f41652a.m39684j(), Intrinsics3.m34262b(DescriptorUtils2.m37639l(this.f41652a.m39679e()).m29866c(NameResolverUtil.m39716b(this.f41652a.m39681g(), proto.m26898e0())), suspendFunctionTypeUtil.f41557a) ? VersionRequirement.f31995b.m28710b() : this.f41652a.m39685k(), this.f41652a.m39678d(), null, 1024, null);
        context6 context6Var = this.f41652a;
        List<C7975s> listM26906m0 = proto.m26906m0();
        Intrinsics3.m34266f(listM26906m0, "getTypeParameterList(...)");
        context6 context6VarM39675b = context6.m39675b(context6Var, deserializedMemberDescriptor5, listM26906m0, null, null, null, null, 60, null);
        C7973q c7973qM28697k = protoTypeTableUtil.m28697k(proto, this.f41652a.m39684j());
        ReceiverParameterDescriptor receiverParameterDescriptorM35156i = (c7973qM28697k == null || (kotlinType2M39606q = context6VarM39675b.m39683i().m39606q(c7973qM28697k)) == null) ? null : DescriptorFactory.m35156i(deserializedMemberDescriptor5, kotlinType2M39606q, annotations3M39702g);
        ReceiverParameterDescriptor receiverParameterDescriptorM39700e = m39700e();
        List<C7973q> listM28689c = protoTypeTableUtil.m28689c(proto, this.f41652a.m39684j());
        List<? extends ReceiverParameterDescriptor> arrayList = new ArrayList<>();
        int i10 = 0;
        for (Object obj : listM28689c) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            ReceiverParameterDescriptor receiverParameterDescriptorM39709n = m39709n((C7973q) obj, context6VarM39675b, deserializedMemberDescriptor5, i10);
            if (receiverParameterDescriptorM39709n != null) {
                arrayList.add(receiverParameterDescriptorM39709n);
            }
            i10 = i11;
        }
        List<TypeParameterDescriptor> listM39601j = context6VarM39675b.m39683i().m39601j();
        MemberDeserializer memberDeserializerM39680f = context6VarM39675b.m39680f();
        List<C7977u> listM26910q0 = proto.m26910q0();
        Intrinsics3.m34266f(listM26910q0, "getValueParameterList(...)");
        List<ValueParameterDescriptor> listM39710o = memberDeserializerM39680f.m39710o(listM26910q0, proto, AnnotatedCallableKind.FUNCTION);
        KotlinType2 kotlinType2M39606q2 = context6VarM39675b.m39683i().m39606q(protoTypeTableUtil.m28699m(proto, this.f41652a.m39684j()));
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f41545a;
        m39703h(deserializedMemberDescriptor5, receiverParameterDescriptorM35156i, receiverParameterDescriptorM39700e, arrayList, listM39601j, listM39710o, kotlinType2M39606q2, protoEnumFlags.m39584b(Flags2.f31966e.mo28671d(iM26897d0)), ProtoEnumFlagsUtils.m39587a(protoEnumFlags, Flags2.f31965d.mo28671d(iM26897d0)), Maps2.m28278h());
        Boolean boolMo28671d = Flags2.f31978q.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        deserializedMemberDescriptor5.m8076c1(boolMo28671d.booleanValue());
        Boolean boolMo28671d2 = Flags2.f31979r.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d2, "get(...)");
        deserializedMemberDescriptor5.m8074Z0(boolMo28671d2.booleanValue());
        Boolean boolMo28671d3 = Flags2.f31982u.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d3, "get(...)");
        deserializedMemberDescriptor5.m8069U0(boolMo28671d3.booleanValue());
        Boolean boolMo28671d4 = Flags2.f31980s.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d4, "get(...)");
        deserializedMemberDescriptor5.m8075b1(boolMo28671d4.booleanValue());
        Boolean boolMo28671d5 = Flags2.f31981t.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d5, "get(...)");
        deserializedMemberDescriptor5.m8079f1(boolMo28671d5.booleanValue());
        Boolean boolMo28671d6 = Flags2.f31983v.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d6, "get(...)");
        deserializedMemberDescriptor5.m8078e1(boolMo28671d6.booleanValue());
        Boolean boolMo28671d7 = Flags2.f31984w.mo28671d(iM26897d0);
        Intrinsics3.m34266f(boolMo28671d7, "get(...)");
        deserializedMemberDescriptor5.m8068T0(boolMo28671d7.booleanValue());
        deserializedMemberDescriptor5.mo8070V0(!Flags2.f31985x.mo28671d(iM26897d0).booleanValue());
        Tuples<CallableDescriptor.a<?>, Object> tuplesMo39644a = this.f41652a.m39677c().m39653h().mo39644a(proto, deserializedMemberDescriptor5, this.f41652a.m39684j(), context6VarM39675b.m39683i());
        if (tuplesMo39644a != null) {
            deserializedMemberDescriptor5.m8066R0(tuplesMo39644a.m27666c(), tuplesMo39644a.m27667d());
        }
        return deserializedMemberDescriptor5;
    }

    /* JADX INFO: renamed from: k */
    public final int m39706k(int i10) {
        return (i10 & 63) + ((i10 >> 8) << 6);
    }

    /* JADX INFO: renamed from: l */
    public final PropertyDescriptor2 m39707l(C7970n proto) {
        C7970n c7970n;
        Annotations3 annotations3M7218b;
        DeserializedMemberDescriptor4 deserializedMemberDescriptor4;
        ReceiverParameterDescriptor receiverParameterDescriptorM35156i;
        Flags2.d<EnumC7967k> dVar;
        Flags2.d<EnumC7980x> dVar2;
        DeserializedMemberDescriptor4 deserializedMemberDescriptor5;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM35152e;
        MemberDeserializer memberDeserializer;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2;
        KotlinType2 kotlinType2M39606q;
        Intrinsics3.m34267g(proto, "proto");
        int iM27058b0 = proto.m27072p0() ? proto.m27058b0() : m39706k(proto.m27061e0());
        DeclarationDescriptor declarationDescriptorM39679e = this.f41652a.m39679e();
        Annotations3 annotations3M39699d = m39699d(proto, iM27058b0, AnnotatedCallableKind.PROPERTY);
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f41545a;
        Modality modalityM39584b = protoEnumFlags.m39584b(Flags2.f31966e.mo28671d(iM27058b0));
        DescriptorVisibility2 descriptorVisibility2M39587a = ProtoEnumFlagsUtils.m39587a(protoEnumFlags, Flags2.f31965d.mo28671d(iM27058b0));
        Boolean boolMo28671d = Flags2.f31986y.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d, "get(...)");
        boolean zBooleanValue = boolMo28671d.booleanValue();
        Name2 name2M39716b = NameResolverUtil.m39716b(this.f41652a.m39681g(), proto.m27060d0());
        CallableMemberDescriptor.a aVarM39588b = ProtoEnumFlagsUtils.m39588b(protoEnumFlags, Flags2.f31977p.mo28671d(iM27058b0));
        Boolean boolMo28671d2 = Flags2.f31948C.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d2, "get(...)");
        boolean zBooleanValue2 = boolMo28671d2.booleanValue();
        Boolean boolMo28671d3 = Flags2.f31947B.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d3, "get(...)");
        boolean zBooleanValue3 = boolMo28671d3.booleanValue();
        Boolean boolMo28671d4 = Flags2.f31950E.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d4, "get(...)");
        boolean zBooleanValue4 = boolMo28671d4.booleanValue();
        Boolean boolMo28671d5 = Flags2.f31951F.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d5, "get(...)");
        boolean zBooleanValue5 = boolMo28671d5.booleanValue();
        Boolean boolMo28671d6 = Flags2.f31952G.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d6, "get(...)");
        DeserializedMemberDescriptor4 deserializedMemberDescriptor6 = new DeserializedMemberDescriptor4(declarationDescriptorM39679e, null, annotations3M39699d, modalityM39584b, descriptorVisibility2M39587a, zBooleanValue, name2M39716b, aVarM39588b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolMo28671d6.booleanValue(), proto, this.f41652a.m39681g(), this.f41652a.m39684j(), this.f41652a.m39685k(), this.f41652a.m39678d());
        context6 context6Var = this.f41652a;
        List<C7975s> listM27070n0 = proto.m27070n0();
        Intrinsics3.m34266f(listM27070n0, "getTypeParameterList(...)");
        context6 context6VarM39675b = context6.m39675b(context6Var, deserializedMemberDescriptor6, listM27070n0, null, null, null, null, 60, null);
        Boolean boolMo28671d7 = Flags2.f31987z.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d7, "get(...)");
        boolean zBooleanValue6 = boolMo28671d7.booleanValue();
        if (zBooleanValue6 && protoTypeTableUtil.m28694h(proto)) {
            c7970n = proto;
            annotations3M7218b = m39702g(c7970n, AnnotatedCallableKind.PROPERTY_GETTER);
        } else {
            c7970n = proto;
            annotations3M7218b = Annotations3.f6132a.m7218b();
        }
        KotlinType2 kotlinType2M39606q2 = context6VarM39675b.m39683i().m39606q(protoTypeTableUtil.m28700n(c7970n, this.f41652a.m39684j()));
        List<TypeParameterDescriptor> listM39601j = context6VarM39675b.m39683i().m39601j();
        ReceiverParameterDescriptor receiverParameterDescriptorM39700e = m39700e();
        C7973q c7973qM28698l = protoTypeTableUtil.m28698l(c7970n, this.f41652a.m39684j());
        if (c7973qM28698l == null || (kotlinType2M39606q = context6VarM39675b.m39683i().m39606q(c7973qM28698l)) == null) {
            deserializedMemberDescriptor4 = deserializedMemberDescriptor6;
            receiverParameterDescriptorM35156i = null;
        } else {
            deserializedMemberDescriptor4 = deserializedMemberDescriptor6;
            receiverParameterDescriptorM35156i = DescriptorFactory.m35156i(deserializedMemberDescriptor4, kotlinType2M39606q, annotations3M7218b);
        }
        List<C7973q> listM28690d = protoTypeTableUtil.m28690d(c7970n, this.f41652a.m39684j());
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28690d, 10));
        int i10 = 0;
        for (Object obj : listM28690d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            arrayList.add(m39709n((C7973q) obj, context6VarM39675b, deserializedMemberDescriptor4, i10));
            i10 = i11;
        }
        deserializedMemberDescriptor4.m7922Y0(kotlinType2M39606q2, listM39601j, receiverParameterDescriptorM39700e, receiverParameterDescriptorM35156i, arrayList);
        Boolean boolMo28671d8 = Flags2.f31964c.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d8, "get(...)");
        boolean zBooleanValue7 = boolMo28671d8.booleanValue();
        Flags2.d<EnumC7980x> dVar3 = Flags2.f31965d;
        EnumC7980x enumC7980xMo28671d = dVar3.mo28671d(iM27058b0);
        Flags2.d<EnumC7967k> dVar4 = Flags2.f31966e;
        int iM28670b = Flags2.m28670b(zBooleanValue7, enumC7980xMo28671d, dVar4.mo28671d(iM27058b0), false, false, false);
        if (zBooleanValue6) {
            int iM27059c0 = proto.m27073q0() ? proto.m27059c0() : iM28670b;
            Boolean boolMo28671d9 = Flags2.f31956K.mo28671d(iM27059c0);
            Intrinsics3.m34266f(boolMo28671d9, "get(...)");
            boolean zBooleanValue8 = boolMo28671d9.booleanValue();
            Boolean boolMo28671d10 = Flags2.f31957L.mo28671d(iM27059c0);
            Intrinsics3.m34266f(boolMo28671d10, "get(...)");
            boolean zBooleanValue9 = boolMo28671d10.booleanValue();
            Boolean boolMo28671d11 = Flags2.f31958M.mo28671d(iM27059c0);
            Intrinsics3.m34266f(boolMo28671d11, "get(...)");
            boolean zBooleanValue10 = boolMo28671d11.booleanValue();
            Annotations3 annotations3M39699d2 = m39699d(c7970n, iM27059c0, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue8) {
                ProtoEnumFlags protoEnumFlags2 = ProtoEnumFlags.f41545a;
                dVar = dVar4;
                deserializedMemberDescriptor5 = deserializedMemberDescriptor4;
                dVar2 = dVar3;
                propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(deserializedMemberDescriptor4, annotations3M39699d2, protoEnumFlags2.m39584b(dVar4.mo28671d(iM27059c0)), ProtoEnumFlagsUtils.m39587a(protoEnumFlags2, dVar3.mo28671d(iM27059c0)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, deserializedMemberDescriptor4.mo1446j(), null, SourceElement.f5860a);
            } else {
                dVar = dVar4;
                dVar2 = dVar3;
                deserializedMemberDescriptor5 = deserializedMemberDescriptor4;
                PropertyGetterDescriptorImpl propertyGetterDescriptorImplM35151d = DescriptorFactory.m35151d(deserializedMemberDescriptor5, annotations3M39699d2);
                Intrinsics3.m34264d(propertyGetterDescriptorImplM35151d);
                propertyGetterDescriptorImpl2 = propertyGetterDescriptorImplM35151d;
            }
            propertyGetterDescriptorImpl2.m7949N0(deserializedMemberDescriptor5.getReturnType());
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl2;
        } else {
            context6VarM39675b = context6VarM39675b;
            dVar = dVar4;
            dVar2 = dVar3;
            deserializedMemberDescriptor5 = deserializedMemberDescriptor4;
            c7970n = c7970n;
            propertyGetterDescriptorImpl = null;
        }
        Boolean boolMo28671d12 = Flags2.f31946A.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d12, "get(...)");
        if (boolMo28671d12.booleanValue()) {
            if (proto.m27080x0()) {
                iM28670b = proto.m27066j0();
            }
            int i12 = iM28670b;
            Boolean boolMo28671d13 = Flags2.f31956K.mo28671d(i12);
            Intrinsics3.m34266f(boolMo28671d13, "get(...)");
            boolean zBooleanValue11 = boolMo28671d13.booleanValue();
            Boolean boolMo28671d14 = Flags2.f31957L.mo28671d(i12);
            Intrinsics3.m34266f(boolMo28671d14, "get(...)");
            boolean zBooleanValue12 = boolMo28671d14.booleanValue();
            Boolean boolMo28671d15 = Flags2.f31958M.mo28671d(i12);
            Intrinsics3.m34266f(boolMo28671d15, "get(...)");
            boolean zBooleanValue13 = boolMo28671d15.booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            Annotations3 annotations3M39699d3 = m39699d(c7970n, i12, annotatedCallableKind);
            if (zBooleanValue11) {
                ProtoEnumFlags protoEnumFlags3 = ProtoEnumFlags.f41545a;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(deserializedMemberDescriptor5, annotations3M39699d3, protoEnumFlags3.m39584b(dVar.mo28671d(i12)), ProtoEnumFlagsUtils.m39587a(protoEnumFlags3, dVar2.mo28671d(i12)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, deserializedMemberDescriptor5.mo1446j(), null, SourceElement.f5860a);
                propertySetterDescriptorImpl.m7953O0((ValueParameterDescriptor) _Collections.m28179M0(context6.m39675b(context6VarM39675b, propertySetterDescriptorImpl, Collections4.m28624m(), null, null, null, null, 60, null).m39680f().m39710o(CollectionsJVM.m28616e(proto.m27067k0()), c7970n, annotatedCallableKind)));
                propertySetterDescriptorImplM35152e = propertySetterDescriptorImpl;
            } else {
                propertySetterDescriptorImplM35152e = DescriptorFactory.m35152e(deserializedMemberDescriptor5, annotations3M39699d3, Annotations3.f6132a.m7218b());
                Intrinsics3.m34264d(propertySetterDescriptorImplM35152e);
            }
        } else {
            propertySetterDescriptorImplM35152e = null;
        }
        Boolean boolMo28671d16 = Flags2.f31949D.mo28671d(iM27058b0);
        Intrinsics3.m34266f(boolMo28671d16, "get(...)");
        if (boolMo28671d16.booleanValue()) {
            memberDeserializer = this;
            deserializedMemberDescriptor5.m7996I0(memberDeserializer.new d(c7970n, deserializedMemberDescriptor5));
        } else {
            memberDeserializer = this;
        }
        DeclarationDescriptor declarationDescriptorM39679e2 = memberDeserializer.f41652a.m39679e();
        ClassDescriptor classDescriptor = declarationDescriptorM39679e2 instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM39679e2 : null;
        if ((classDescriptor != null ? classDescriptor.mo4438j() : null) == ClassKind.ANNOTATION_CLASS) {
            deserializedMemberDescriptor5.m7996I0(memberDeserializer.new e(c7970n, deserializedMemberDescriptor5));
        }
        deserializedMemberDescriptor5.m7917S0(propertyGetterDescriptorImpl, propertySetterDescriptorImplM35152e, new FieldDescriptorImpl(memberDeserializer.m39701f(c7970n, false), deserializedMemberDescriptor5), new FieldDescriptorImpl(memberDeserializer.m39701f(c7970n, true), deserializedMemberDescriptor5));
        return deserializedMemberDescriptor5;
    }

    /* JADX INFO: renamed from: m */
    public final TypeAliasDescriptor m39708m(C7974r proto) {
        Intrinsics3.m34267g(proto, "proto");
        Annotations3.a aVar = Annotations3.f6132a;
        List<C7958b> listM27304Q = proto.m27304Q();
        Intrinsics3.m34266f(listM27304Q, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM27304Q, 10));
        for (C7958b c7958b : listM27304Q) {
            AnnotationDeserializer annotationDeserializer = this.f41653b;
            Intrinsics3.m34264d(c7958b);
            arrayList.add(annotationDeserializer.m39624a(c7958b, this.f41652a.m39681g()));
        }
        DeserializedMemberDescriptor6 deserializedMemberDescriptor6 = new DeserializedMemberDescriptor6(this.f41652a.m39682h(), this.f41652a.m39679e(), aVar.m7217a(arrayList), NameResolverUtil.m39716b(this.f41652a.m39681g(), proto.m27309W()), ProtoEnumFlagsUtils.m39587a(ProtoEnumFlags.f41545a, Flags2.f31965d.mo28671d(proto.m27308V())), proto, this.f41652a.m39681g(), this.f41652a.m39684j(), this.f41652a.m39685k(), this.f41652a.m39678d());
        context6 context6Var = this.f41652a;
        List<C7975s> listM27312a0 = proto.m27312a0();
        Intrinsics3.m34266f(listM27312a0, "getTypeParameterList(...)");
        context6 context6VarM39675b = context6.m39675b(context6Var, deserializedMemberDescriptor6, listM27312a0, null, null, null, null, 60, null);
        deserializedMemberDescriptor6.m40583N0(context6VarM39675b.m39683i().m39601j(), context6VarM39675b.m39683i().m39603l(protoTypeTableUtil.m28704r(proto, this.f41652a.m39684j()), false), context6VarM39675b.m39683i().m39603l(protoTypeTableUtil.m28691e(proto, this.f41652a.m39684j()), false));
        return deserializedMemberDescriptor6;
    }

    /* JADX INFO: renamed from: n */
    public final ReceiverParameterDescriptor m39709n(C7973q c7973q, context6 context6Var, CallableDescriptor callableDescriptor, int i10) {
        return DescriptorFactory.m35149b(callableDescriptor, context6Var.m39683i().m39606q(c7973q), null, Annotations3.f6132a.m7218b(), i10);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    /* JADX INFO: renamed from: o */
    public final List<ValueParameterDescriptor> m39710o(List<C7977u> list, MessageLite2 messageLite2, AnnotatedCallableKind annotatedCallableKind) {
        Annotations3 annotations3M7218b;
        DeclarationDescriptor declarationDescriptorM39679e = this.f41652a.m39679e();
        Intrinsics3.m34265e(declarationDescriptorM39679e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptorM39679e;
        DeclarationDescriptor declarationDescriptorMo1427b = callableDescriptor.mo1427b();
        Intrinsics3.m34266f(declarationDescriptorMo1427b, "getContainingDeclaration(...)");
        ProtoContainer protoContainerM39698c = m39698c(declarationDescriptorMo1427b);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            C7977u c7977u = (C7977u) obj;
            int iM27427K = c7977u.m27433Q() ? c7977u.m27427K() : 0;
            if (protoContainerM39698c != null) {
                Boolean boolMo28671d = Flags2.f31964c.mo28671d(iM27427K);
                Intrinsics3.m34266f(boolMo28671d, "get(...)");
                if (boolMo28671d.booleanValue()) {
                    annotations3M7218b = new DeserializedAnnotations2(this.f41652a.m39682h(), new f(protoContainerM39698c, messageLite2, annotatedCallableKind, i10, c7977u));
                } else {
                    annotations3M7218b = Annotations3.f6132a.m7218b();
                }
            } else {
                annotations3M7218b = Annotations3.f6132a.m7218b();
            }
            Name2 name2M39716b = NameResolverUtil.m39716b(this.f41652a.m39681g(), c7977u.m27428L());
            KotlinType2 kotlinType2M39606q = this.f41652a.m39683i().m39606q(protoTypeTableUtil.m28703q(c7977u, this.f41652a.m39684j()));
            Boolean boolMo28671d2 = Flags2.f31953H.mo28671d(iM27427K);
            Intrinsics3.m34266f(boolMo28671d2, "get(...)");
            boolean zBooleanValue = boolMo28671d2.booleanValue();
            Boolean boolMo28671d3 = Flags2.f31954I.mo28671d(iM27427K);
            Intrinsics3.m34266f(boolMo28671d3, "get(...)");
            boolean zBooleanValue2 = boolMo28671d3.booleanValue();
            Boolean boolMo28671d4 = Flags2.f31955J.mo28671d(iM27427K);
            Intrinsics3.m34266f(boolMo28671d4, "get(...)");
            boolean zBooleanValue3 = boolMo28671d4.booleanValue();
            C7973q c7973qM28706t = protoTypeTableUtil.m28706t(c7977u, this.f41652a.m39684j());
            KotlinType2 kotlinType2M39606q2 = c7973qM28706t != null ? this.f41652a.m39683i().m39606q(c7973qM28706t) : null;
            SourceElement NO_SOURCE = SourceElement.f5860a;
            Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(callableDescriptor, null, i10, annotations3M7218b, name2M39716b, kotlinType2M39606q, zBooleanValue, zBooleanValue2, zBooleanValue3, kotlinType2M39606q2, NO_SOURCE));
            arrayList = arrayList2;
            i10 = i11;
        }
        return _Collections.m28194Z0(arrayList);
    }
}
