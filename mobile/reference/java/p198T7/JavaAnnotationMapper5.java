package p198T7;

import java.util.Map;
import p008A7.KProperty4;
import p068G7.StandardNames;
import p218V7.context4;
import p258Z7.InterfaceC2675a;
import p323e7.Tuples3;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p488t7.InterfaceC10177a;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T7.h, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper5 extends JavaAnnotationMapper {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty4<Object>[] f10144h = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JavaAnnotationMapper5.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g */
    public final storage5 f10145g;

    /* JADX INFO: renamed from: T7.h$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Map<Name2, ? extends AbstractC9874g<?>>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Name2, ? extends AbstractC9874g<?>> invoke() {
            AbstractC9874g<?> abstractC9874gM11648a = JavaAnnotationMapper3.f10135a.m11648a(JavaAnnotationMapper5.this.m11638b());
            Map<Name2, ? extends AbstractC9874g<?>> mapM28275e = abstractC9874gM11648a != null ? MapsJVM.m28275e(Tuples3.m27680a(JavaAnnotationMapper2.f10130a.m11645c(), abstractC9874gM11648a)) : null;
            return mapM28275e == null ? Maps2.m28278h() : mapM28275e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaAnnotationMapper5(InterfaceC2675a annotation, context4 c10) {
        super(c10, annotation, StandardNames.a.f2776L);
        Intrinsics3.m34267g(annotation, "annotation");
        Intrinsics3.m34267g(c10, "c");
        this.f10145g = c10.m12756e().mo40849f(new a());
    }

    @Override // p198T7.JavaAnnotationMapper, p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<?>> mo7208a() {
        return (Map) storage7.m40888a(this.f10145g, this, f10144h[0]);
    }
}
