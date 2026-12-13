package p434o8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p068G7.PrimitiveType;
import p098J7.ModuleDescriptor;
import p334f7._Arrays;
import p334f7._Collections;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o8.h, reason: use source file name */
/* JADX INFO: compiled from: ConstantValueFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ConstantValueFactory {

    /* JADX INFO: renamed from: a */
    public static final ConstantValueFactory f38846a = new ConstantValueFactory();

    /* JADX INFO: renamed from: o8.h$a */
    /* JADX INFO: compiled from: ConstantValueFactory.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveType f38847e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(PrimitiveType primitiveType) {
            super(1);
            this.f38847e = primitiveType;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            KotlinType4 kotlinType4M3972O = it.mo1431o().m3972O(this.f38847e);
            Intrinsics3.m34266f(kotlinType4M3972O, "getPrimitiveArrayKotlinType(...)");
            return kotlinType4M3972O;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ AbstractC9874g m36800d(ConstantValueFactory constantValueFactory, Object obj, ModuleDescriptor moduleDescriptor, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            moduleDescriptor = null;
        }
        return constantValueFactory.m36803c(obj, moduleDescriptor);
    }

    /* JADX INFO: renamed from: a */
    public final C9869b m36801a(List<? extends AbstractC9874g<?>> value, KotlinType2 type) {
        Intrinsics3.m34267g(value, "value");
        Intrinsics3.m34267g(type, "type");
        return new C9890w(value, type);
    }

    /* JADX INFO: renamed from: b */
    public final C9869b m36802b(List<?> list, ModuleDescriptor moduleDescriptor, PrimitiveType primitiveType) {
        List listM28194Z0 = _Collections.m28194Z0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listM28194Z0.iterator();
        while (it.hasNext()) {
            AbstractC9874g abstractC9874gM36800d = m36800d(this, it.next(), null, 2, null);
            if (abstractC9874gM36800d != null) {
                arrayList.add(abstractC9874gM36800d);
            }
        }
        if (moduleDescriptor == null) {
            return new C9869b(arrayList, new a(primitiveType));
        }
        KotlinType4 kotlinType4M3972O = moduleDescriptor.mo1431o().m3972O(primitiveType);
        Intrinsics3.m34266f(kotlinType4M3972O, "getPrimitiveArrayKotlinType(...)");
        return new C9890w(arrayList, kotlinType4M3972O);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC9874g<?> m36803c(Object obj, ModuleDescriptor moduleDescriptor) {
        if (obj instanceof Byte) {
            return new C9871d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new C9888u(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new C9880m(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C9885r(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C9872e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new C9879l(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new C9876i(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C9870c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new C9889v((String) obj);
        }
        if (obj instanceof byte[]) {
            return m36802b(_Arrays.m28511s0((byte[]) obj), moduleDescriptor, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            return m36802b(_Arrays.m28521z0((short[]) obj), moduleDescriptor, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            return m36802b(_Arrays.m28515w0((int[]) obj), moduleDescriptor, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            return m36802b(_Arrays.m28517x0((long[]) obj), moduleDescriptor, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            return m36802b(_Arrays.m28512t0((char[]) obj), moduleDescriptor, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            return m36802b(_Arrays.m28514v0((float[]) obj), moduleDescriptor, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            return m36802b(_Arrays.m28513u0((double[]) obj), moduleDescriptor, PrimitiveType.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return m36802b(_Arrays.m28453A0((boolean[]) obj), moduleDescriptor, PrimitiveType.BOOLEAN);
        }
        if (obj == null) {
            return new C9886s();
        }
        return null;
    }
}
