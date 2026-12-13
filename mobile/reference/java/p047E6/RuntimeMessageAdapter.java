package p047E6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: E6.k, reason: use source file name */
/* JADX INFO: compiled from: RuntimeMessageAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\u0018\u0000 B*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001%B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010)\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R/\u00100\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R)\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001e078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e078\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001d\u0010A\u001a\u00020\u001e*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+8F¢\u0006\u0006\u001a\u0004\b%\u0010@¨\u0006C"}, m34209d2 = {"LE6/k;", "", "M", "B", "Lcom/squareup/wire/q;", "LE6/g;", "binding", "<init>", "(LE6/g;)V", "b", "()Ljava/lang/Object;", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "a", "LE6/g;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KClass;", "messageType", "", "LE6/b;", "c", "Ljava/util/Map;", "getFields", "()Ljava/util/Map;", "fields", "", DateTokenConverter.CONVERTER_KEY, "[LE6/b;", "getFieldBindingsArray", "()[LE6/b;", "fieldBindingsArray", "", "e", "Ljava/util/List;", "getJsonNames", "()Ljava/util/List;", "jsonNames", "f", "getJsonAlternateNames", "jsonAlternateNames", "(LE6/b;)Ljava/lang/String;", "jsonName", "g", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RuntimeMessageAdapter<M, B> extends AbstractC7871q<M> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MessageBinding<M, B> binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final KClass<? super M> messageType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map<Integer, FieldOrOneOfBinding<M, B>> fields;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final FieldOrOneOfBinding<M, B>[] fieldBindingsArray;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<String> jsonNames;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<String> jsonAlternateNames;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RuntimeMessageAdapter(MessageBinding<M, B> binding) {
        String strMo2923g;
        super(FieldEncoding.LENGTH_DELIMITED, binding.mo2968g(), binding.getTypeUrl(), binding.getSyntax());
        Intrinsics3.m34267g(binding, "binding");
        this.binding = binding;
        this.messageType = binding.mo2968g();
        Map<Integer, FieldOrOneOfBinding<M, B>> mapMo2963b = binding.mo2963b();
        this.fields = mapMo2963b;
        FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr = (FieldOrOneOfBinding[]) mapMo2963b.values().toArray(new FieldOrOneOfBinding[0]);
        this.fieldBindingsArray = fieldOrOneOfBindingArr;
        ArrayList arrayList = new ArrayList(fieldOrOneOfBindingArr.length);
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : fieldOrOneOfBindingArr) {
            arrayList.add(m2987a(fieldOrOneOfBinding));
        }
        this.jsonNames = arrayList;
        FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr2 = this.fieldBindingsArray;
        ArrayList arrayList2 = new ArrayList(fieldOrOneOfBindingArr2.length);
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding2 : fieldOrOneOfBindingArr2) {
            arrayList2.add(m2987a(fieldOrOneOfBinding2));
        }
        FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr3 = this.fieldBindingsArray;
        ArrayList arrayList3 = new ArrayList(fieldOrOneOfBindingArr3.length);
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding3 : fieldOrOneOfBindingArr3) {
            if (!Intrinsics3.m34262b(m2987a(fieldOrOneOfBinding3), fieldOrOneOfBinding3.mo2919c())) {
                strMo2923g = fieldOrOneOfBinding3.mo2919c();
            } else if (Intrinsics3.m34262b(m2987a(fieldOrOneOfBinding3), fieldOrOneOfBinding3.mo2923g())) {
                String strM2997b = C0491m.m2997b(fieldOrOneOfBinding3.mo2919c(), false, 2, null);
                strMo2923g = (Intrinsics3.m34262b(m2987a(fieldOrOneOfBinding3), strM2997b) || arrayList2.contains(strM2997b)) ? null : strM2997b;
            } else {
                strMo2923g = fieldOrOneOfBinding3.mo2923g();
            }
            arrayList3.add(strMo2923g);
        }
        this.jsonAlternateNames = arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public final String m2987a(FieldOrOneOfBinding<?, ?> fieldOrOneOfBinding) {
        Intrinsics3.m34267g(fieldOrOneOfBinding, "<this>");
        return fieldOrOneOfBinding.mo2927k().length() == 0 ? fieldOrOneOfBinding.mo2919c() : fieldOrOneOfBinding.mo2927k();
    }

    /* JADX INFO: renamed from: b */
    public final B m2988b() {
        return this.binding.mo2967f();
    }

    @Override // com.squareup.wire.AbstractC7871q
    public M decode(ProtoReader reader) {
        Intrinsics3.m34267g(reader, "reader");
        B bM2988b = m2988b();
        long jM26265e = reader.m26265e();
        while (true) {
            int iM26270j = reader.m26270j();
            if (iM26270j == -1) {
                reader.m26266f(jM26265e);
                return this.binding.mo2973l(bM2988b);
            }
            FieldOrOneOfBinding<M, B> fieldOrOneOfBinding = this.fields.get(Integer.valueOf(iM26270j));
            if (fieldOrOneOfBinding != null) {
                try {
                    Object objDecode = (fieldOrOneOfBinding.mo2928l() ? fieldOrOneOfBinding.m2946b() : fieldOrOneOfBinding.mo2925i()).decode(reader);
                    Intrinsics3.m34264d(objDecode);
                    fieldOrOneOfBinding.mo2931o(bM2988b, objDecode);
                } catch (AbstractC7871q.b e10) {
                    this.binding.mo2972k(bM2988b, iM26270j, FieldEncoding.VARINT, Long.valueOf(e10.value));
                }
            } else {
                FieldEncoding fieldEncodingM26271k = reader.getNextFieldEncoding();
                Intrinsics3.m34264d(fieldEncodingM26271k);
                this.binding.mo2972k(bM2988b, iM26270j, fieldEncodingM26271k, fieldEncodingM26271k.rawProtoAdapter().decode(reader));
            }
        }
    }

    @Override // com.squareup.wire.AbstractC7871q
    public void encode(ProtoWriter writer, M value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            Object objMo2918a = fieldOrOneOfBinding.mo2918a(value);
            if (objMo2918a != null) {
                fieldOrOneOfBinding.m2946b().encodeWithTag(writer, fieldOrOneOfBinding.mo2926j(), objMo2918a);
            }
        }
        writer.m26281a(this.binding.mo2969h(value));
    }

    @Override // com.squareup.wire.AbstractC7871q
    public int encodedSize(M value) {
        Intrinsics3.m34267g(value, "value");
        int iMo2966e = this.binding.mo2966e(value);
        if (iMo2966e != 0) {
            return iMo2966e;
        }
        int iEncodedSizeWithTag = 0;
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            Object objMo2918a = fieldOrOneOfBinding.mo2918a(value);
            if (objMo2918a != null) {
                iEncodedSizeWithTag += fieldOrOneOfBinding.m2946b().encodedSizeWithTag(fieldOrOneOfBinding.mo2926j(), objMo2918a);
            }
        }
        int iM14179u = iEncodedSizeWithTag + this.binding.mo2969h(value).m14179u();
        this.binding.mo2965d(value, iM14179u);
        return iM14179u;
    }

    public boolean equals(Object other) {
        return (other instanceof RuntimeMessageAdapter) && Intrinsics3.m34262b(((RuntimeMessageAdapter) other).messageType, this.messageType);
    }

    public int hashCode() {
        return this.messageType.hashCode();
    }

    @Override // com.squareup.wire.AbstractC7871q
    public M redact(M value) {
        Intrinsics3.m34267g(value, "value");
        B bMo2967f = this.binding.mo2967f();
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            if (fieldOrOneOfBinding.mo2924h() && fieldOrOneOfBinding.mo2922f() == WireField.a.REQUIRED) {
                throw new UnsupportedOperationException("Field '" + fieldOrOneOfBinding.mo2923g() + "' in " + getType() + " is required and cannot be redacted.");
            }
            boolean zMo2929m = fieldOrOneOfBinding.mo2929m();
            if (fieldOrOneOfBinding.mo2924h() || (zMo2929m && !fieldOrOneOfBinding.mo2922f().isRepeated())) {
                Object objMo2920d = fieldOrOneOfBinding.mo2920d(bMo2967f);
                if (objMo2920d != null) {
                    fieldOrOneOfBinding.mo2930n(bMo2967f, fieldOrOneOfBinding.m2946b().redact(objMo2920d));
                }
            } else if (zMo2929m && fieldOrOneOfBinding.mo2922f().isRepeated()) {
                Object objMo2920d2 = fieldOrOneOfBinding.mo2920d(bMo2967f);
                Intrinsics3.m34265e(objMo2920d2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                AbstractC7871q<?> abstractC7871qMo2925i = fieldOrOneOfBinding.mo2925i();
                Intrinsics3.m34265e(abstractC7871qMo2925i, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                fieldOrOneOfBinding.mo2930n(bMo2967f, C0482d.m2949a((List) objMo2920d2, abstractC7871qMo2925i));
            }
        }
        this.binding.mo2971j(bMo2967f);
        return this.binding.mo2973l(bMo2967f);
    }

    @Override // com.squareup.wire.AbstractC7871q
    public String toString(M value) {
        Intrinsics3.m34267g(value, "value");
        StringBuilder sb = new StringBuilder();
        sb.append(this.messageType.mo2019o());
        sb.append(CoreConstants.CURLY_LEFT);
        boolean z9 = true;
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            Object objMo2918a = fieldOrOneOfBinding.mo2918a(value);
            if (objMo2918a != null) {
                if (!z9) {
                    sb.append(", ");
                }
                sb.append(fieldOrOneOfBinding.mo2923g());
                sb.append('=');
                if (fieldOrOneOfBinding.mo2924h()) {
                    objMo2918a = "██";
                }
                sb.append(objMo2918a);
                z9 = false;
            }
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.wire.AbstractC7871q
    public void encode(ReverseProtoWriter writer, M value) {
        Intrinsics3.m34267g(writer, "writer");
        Intrinsics3.m34267g(value, "value");
        writer.m26312g(this.binding.mo2969h(value));
        int length = this.fieldBindingsArray.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            }
            FieldOrOneOfBinding<M, B> fieldOrOneOfBinding = this.fieldBindingsArray[length];
            Object objMo2918a = fieldOrOneOfBinding.mo2918a(value);
            if (objMo2918a != null) {
                fieldOrOneOfBinding.m2946b().encodeWithTag(writer, fieldOrOneOfBinding.mo2926j(), objMo2918a);
            }
        }
    }
}
