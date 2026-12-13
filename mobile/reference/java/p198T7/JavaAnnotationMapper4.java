package p198T7;

import java.util.Map;
import p008A7.KProperty4;
import p068G7.StandardNames;
import p218V7.context4;
import p258Z7.InterfaceC2675a;
import p323e7.Tuples3;
import p334f7.MapsJVM;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p434o8.C9889v;
import p488t7.InterfaceC10177a;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T7.e, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper4 extends JavaAnnotationMapper {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty4<Object>[] f10139h = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JavaAnnotationMapper4.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g */
    public final storage5 f10140g;

    /* JADX INFO: renamed from: T7.e$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Map<Name2, ? extends C9889v>> {

        /* JADX INFO: renamed from: e */
        public static final a f10141e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Name2, ? extends C9889v> invoke() {
            return MapsJVM.m28275e(Tuples3.m27680a(JavaAnnotationMapper2.f10130a.m11644b(), new C9889v("Deprecated in Java")));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaAnnotationMapper4(InterfaceC2675a interfaceC2675a, context4 c10) {
        super(c10, interfaceC2675a, StandardNames.a.f2840y);
        Intrinsics3.m34267g(c10, "c");
        this.f10140g = c10.m12756e().mo40849f(a.f10141e);
    }

    @Override // p198T7.JavaAnnotationMapper, p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        return (Map) storage7.m40888a(this.f10140g, this, f10139h[0]);
    }
}
