package p198T7;

import java.util.Map;
import p008A7.KProperty4;
import p068G7.StandardNames;
import p218V7.context4;
import p258Z7.InterfaceC2675a;
import p258Z7.annotationArguments;
import p258Z7.annotationArguments3;
import p258Z7.annotationArguments5;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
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

/* JADX INFO: renamed from: T7.i, reason: use source file name */
/* JADX INFO: compiled from: JavaAnnotationMapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaAnnotationMapper6 extends JavaAnnotationMapper {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ KProperty4<Object>[] f10147h = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JavaAnnotationMapper6.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};

    /* JADX INFO: renamed from: g */
    public final storage5 f10148g;

    /* JADX INFO: renamed from: T7.i$a */
    /* JADX INFO: compiled from: JavaAnnotationMapper.kt */
    public static final class a extends Lambda implements InterfaceC10177a<Map<Name2, ? extends AbstractC9874g<? extends Object>>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<Name2, ? extends AbstractC9874g<? extends Object>> invoke() {
            AbstractC9874g<?> abstractC9874gM11650c;
            annotationArguments annotationargumentsM11638b = JavaAnnotationMapper6.this.m11638b();
            if (annotationargumentsM11638b instanceof annotationArguments3) {
                abstractC9874gM11650c = JavaAnnotationMapper3.f10135a.m11650c(((annotationArguments3) JavaAnnotationMapper6.this.m11638b()).mo9749e());
            } else {
                abstractC9874gM11650c = annotationargumentsM11638b instanceof annotationArguments5 ? JavaAnnotationMapper3.f10135a.m11650c(CollectionsJVM.m28616e(JavaAnnotationMapper6.this.m11638b())) : null;
            }
            Map<Name2, ? extends AbstractC9874g<? extends Object>> mapM28275e = abstractC9874gM11650c != null ? MapsJVM.m28275e(Tuples3.m27680a(JavaAnnotationMapper2.f10130a.m11646d(), abstractC9874gM11650c)) : null;
            return mapM28275e == null ? Maps2.m28278h() : mapM28275e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaAnnotationMapper6(InterfaceC2675a annotation, context4 c10) {
        super(c10, annotation, StandardNames.a.f2768H);
        Intrinsics3.m34267g(annotation, "annotation");
        Intrinsics3.m34267g(c10, "c");
        this.f10148g = c10.m12756e().mo40849f(new a());
    }

    @Override // p198T7.JavaAnnotationMapper, p108K7.AnnotationDescriptor
    /* JADX INFO: renamed from: a */
    public Map<Name2, AbstractC9874g<Object>> mo7208a() {
        return (Map) storage7.m40888a(this.f10148g, this, f10147h[0]);
    }
}
