package p198T7;

import java.util.Collection;
import java.util.Map;
import p008A7.KProperty4;
import p009A8.KotlinType4;
import p098J7.SourceElement;
import p108K7.AnnotationDescriptor;
import p208U7.PossiblyExternalAnnotationDescriptor;
import p218V7.context4;
import p258Z7.InterfaceC2675a;
import p258Z7.annotationArguments;
import p334f7.Maps2;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p488t7.InterfaceC10177a;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T7.b, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public class JavaAnnotationMapper implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f10122f = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JavaAnnotationMapper.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* JADX INFO: renamed from: a */
    public final FqName f10123a;

    /* JADX INFO: renamed from: b */
    public final SourceElement f10124b;

    /* JADX INFO: renamed from: c */
    public final storage5 f10125c;

    /* JADX INFO: renamed from: d */
    public final annotationArguments f10126d;

    /* JADX INFO: renamed from: e */
    public final boolean f10127e;

    /* JADX INFO: renamed from: T7.b$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC10177a<KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context4 f10128e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ JavaAnnotationMapper f10129i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(context4 context4Var, JavaAnnotationMapper javaAnnotationMapper) {
            super(0);
            this.f10128e = context4Var;
            this.f10129i = javaAnnotationMapper;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            KotlinType4 kotlinType4Mo6912r = this.f10128e.m12755d().mo1431o().m3991o(this.f10129i.mo7209d()).mo6912r();
            Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
            return kotlinType4Mo6912r;
        }
    }

    public JavaAnnotationMapper(context4 c10, InterfaceC2675a interfaceC2675a, FqName fqName) {
        SourceElement NO_SOURCE;
        Collection<annotationArguments> arguments;
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(fqName, "fqName");
        this.f10123a = fqName;
        if (interfaceC2675a == null || (NO_SOURCE = c10.m12752a().m12735t().mo9324a(interfaceC2675a)) == null) {
            NO_SOURCE = SourceElement.f5860a;
            Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
        }
        this.f10124b = NO_SOURCE;
        this.f10125c = c10.m12756e().mo40849f(new a(c10, this));
        this.f10126d = (interfaceC2675a == null || (arguments = interfaceC2675a.getArguments()) == null) ? null : (annotationArguments) _Collections.m28215m0(arguments);
        boolean z9 = false;
        if (interfaceC2675a != null && interfaceC2675a.mo9743k()) {
            z9 = true;
        }
        this.f10127e = z9;
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        return Maps2.m28278h();
    }

    /* JADX INFO: renamed from: b */
    public final annotationArguments m11638b() {
        return this.f10126d;
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getType() {
        return (KotlinType4) storage7.m40888a(this.f10125c, this, f10122f[0]);
    }

    @Override // p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo7209d() {
        return this.f10123a;
    }

    @Override // p108K7.AnnotationDescriptor
    public SourceElement getSource() {
        return this.f10124b;
    }

    @Override // p208U7.PossiblyExternalAnnotationDescriptor
    /* JADX INFO: renamed from: k */
    public boolean mo11640k() {
        return this.f10127e;
    }
}
