package p256b7;

import java.util.Collection;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p080I7.KotlinType4;
import p160R6.SourceElement;
import p169S6.AnnotationDescriptor;
import p266c7.PossiblyExternalAnnotationDescriptor;
import p287d7.context6;
import p327h7.InterfaceC5524a;
import p327h7.annotationArguments;
import p386n6.Maps2;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b7.b, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public class JavaAnnotationMapper implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ KProperty4<Object>[] f8311f = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JavaAnnotationMapper.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* JADX INFO: renamed from: a */
    public final FqName f8312a;

    /* JADX INFO: renamed from: b */
    public final SourceElement f8313b;

    /* JADX INFO: renamed from: c */
    public final storage5 f8314c;

    /* JADX INFO: renamed from: d */
    public final annotationArguments f8315d;

    /* JADX INFO: renamed from: e */
    public final boolean f8316e;

    /* JADX INFO: renamed from: b7.b$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC0107a<KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ context6 f8317e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ JavaAnnotationMapper f8318i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(context6 context6Var, JavaAnnotationMapper javaAnnotationMapper) {
            super(0);
            this.f8317e = context6Var;
            this.f8318i = javaAnnotationMapper;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke() {
            KotlinType4 kotlinType4Mo1936r = this.f8317e.m14415d().mo3424n().m4932o(this.f8318i.mo6137d()).mo1936r();
            Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
            return kotlinType4Mo1936r;
        }
    }

    public JavaAnnotationMapper(context6 c9, InterfaceC5524a interfaceC5524a, FqName fqName) {
        SourceElement NO_SOURCE;
        Collection<annotationArguments> arguments;
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(fqName, "fqName");
        this.f8312a = fqName;
        if (interfaceC5524a == null || (NO_SOURCE = c9.m14412a().m14395t().mo7390a(interfaceC5524a)) == null) {
            NO_SOURCE = SourceElement.f5097a;
            Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
        }
        this.f8313b = NO_SOURCE;
        this.f8314c = c9.m14416e().mo2302a(new a(c9, this));
        this.f8315d = (interfaceC5524a == null || (arguments = interfaceC5524a.getArguments()) == null) ? null : (annotationArguments) _Collections.m21924n0(arguments);
        boolean z9 = false;
        if (interfaceC5524a != null && interfaceC5524a.mo7732k()) {
            z9 = true;
        }
        this.f8316e = z9;
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC7384g<?>> mo6136a() {
        return Maps2.m21986h();
    }

    /* JADX INFO: renamed from: b */
    public final annotationArguments m10037b() {
        return this.f8315d;
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public KotlinType4 getType() {
        return (KotlinType4) storage7.m2346a(this.f8314c, this, f8311f[0]);
    }

    @Override // p169S6.AnnotationDescriptor
    /* JADX INFO: renamed from: d */
    public FqName mo6137d() {
        return this.f8312a;
    }

    @Override // p169S6.AnnotationDescriptor
    public SourceElement getSource() {
        return this.f8313b;
    }

    @Override // p266c7.PossiblyExternalAnnotationDescriptor
    /* JADX INFO: renamed from: k */
    public boolean mo10039k() {
        return this.f8316e;
    }
}
