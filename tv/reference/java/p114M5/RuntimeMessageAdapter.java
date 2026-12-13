package p114M5;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.squareup.wire.AbstractC5259q;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: M5.k, reason: use source file name */
/* JADX INFO: compiled from: RuntimeMessageAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\u0018\u0000 B*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001%B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001c\u0010)\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R/\u00100\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+0*8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R)\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001e078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e078\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001d\u0010A\u001a\u00020\u001e*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+8F¢\u0006\u0006\u001a\u0004\b%\u0010@¨\u0006C"}, m19802d2 = {"LM5/k;", "", "M", "B", "Lcom/squareup/wire/q;", "LM5/g;", "binding", "<init>", "(LM5/g;)V", "b", "()Ljava/lang/Object;", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "a", "LM5/g;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KClass;", "messageType", "", "LM5/b;", "c", "Ljava/util/Map;", "getFields", "()Ljava/util/Map;", "fields", "", DateTokenConverter.CONVERTER_KEY, "[LM5/b;", "getFieldBindingsArray", "()[LM5/b;", "fieldBindingsArray", "", "e", "Ljava/util/List;", "getJsonNames", "()Ljava/util/List;", "jsonNames", "f", "getJsonAlternateNames", "jsonAlternateNames", "(LM5/b;)Ljava/lang/String;", "jsonName", "g", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class RuntimeMessageAdapter<M, B> extends AbstractC5259q<M> {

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
        String strMo4124g;
        super(FieldEncoding.LENGTH_DELIMITED, binding.mo4169g(), binding.getTypeUrl(), binding.getSyntax());
        Intrinsics.m19859f(binding, "binding");
        this.binding = binding;
        this.messageType = binding.mo4169g();
        Map<Integer, FieldOrOneOfBinding<M, B>> mapMo4164b = binding.mo4164b();
        this.fields = mapMo4164b;
        FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr = (FieldOrOneOfBinding[]) mapMo4164b.values().toArray(new FieldOrOneOfBinding[0]);
        this.fieldBindingsArray = fieldOrOneOfBindingArr;
        ArrayList arrayList = new ArrayList(fieldOrOneOfBindingArr.length);
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : fieldOrOneOfBindingArr) {
            arrayList.add(m4188a(fieldOrOneOfBinding));
        }
        this.jsonNames = arrayList;
        FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr2 = this.fieldBindingsArray;
        ArrayList arrayList2 = new ArrayList(fieldOrOneOfBindingArr2.length);
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding2 : fieldOrOneOfBindingArr2) {
            arrayList2.add(m4188a(fieldOrOneOfBinding2));
        }
        FieldOrOneOfBinding<M, B>[] fieldOrOneOfBindingArr3 = this.fieldBindingsArray;
        ArrayList arrayList3 = new ArrayList(fieldOrOneOfBindingArr3.length);
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding3 : fieldOrOneOfBindingArr3) {
            if (!Intrinsics.m19854a(m4188a(fieldOrOneOfBinding3), fieldOrOneOfBinding3.mo4120c())) {
                strMo4124g = fieldOrOneOfBinding3.mo4120c();
            } else if (Intrinsics.m19854a(m4188a(fieldOrOneOfBinding3), fieldOrOneOfBinding3.mo4124g())) {
                String strM4198b = C0980m.m4198b(fieldOrOneOfBinding3.mo4120c(), false, 2, null);
                strMo4124g = (Intrinsics.m19854a(m4188a(fieldOrOneOfBinding3), strM4198b) || arrayList2.contains(strM4198b)) ? null : strM4198b;
            } else {
                strMo4124g = fieldOrOneOfBinding3.mo4124g();
            }
            arrayList3.add(strMo4124g);
        }
        this.jsonAlternateNames = arrayList3;
    }

    /* JADX INFO: renamed from: a */
    public final String m4188a(FieldOrOneOfBinding<?, ?> fieldOrOneOfBinding) {
        Intrinsics.m19859f(fieldOrOneOfBinding, "<this>");
        return fieldOrOneOfBinding.mo4128k().length() == 0 ? fieldOrOneOfBinding.mo4120c() : fieldOrOneOfBinding.mo4128k();
    }

    /* JADX INFO: renamed from: b */
    public final B m4189b() {
        return this.binding.mo4168f();
    }

    @Override // com.squareup.wire.AbstractC5259q
    public M decode(ProtoReader reader) {
        Intrinsics.m19859f(reader, "reader");
        B bM4189b = m4189b();
        long jM14190e = reader.m14190e();
        while (true) {
            int iM14195j = reader.m14195j();
            if (iM14195j == -1) {
                reader.m14191f(jM14190e);
                return this.binding.mo4174l(bM4189b);
            }
            FieldOrOneOfBinding<M, B> fieldOrOneOfBinding = this.fields.get(Integer.valueOf(iM14195j));
            if (fieldOrOneOfBinding != null) {
                try {
                    Object objDecode = (fieldOrOneOfBinding.mo4129l() ? fieldOrOneOfBinding.m4147b() : fieldOrOneOfBinding.mo4126i()).decode(reader);
                    Intrinsics.m19856c(objDecode);
                    fieldOrOneOfBinding.mo4132o(bM4189b, objDecode);
                } catch (AbstractC5259q.b e9) {
                    this.binding.mo4173k(bM4189b, iM14195j, FieldEncoding.VARINT, Long.valueOf(e9.value));
                }
            } else {
                FieldEncoding fieldEncodingM14196k = reader.getNextFieldEncoding();
                Intrinsics.m19856c(fieldEncodingM14196k);
                this.binding.mo4173k(bM4189b, iM14195j, fieldEncodingM14196k, fieldEncodingM14196k.rawProtoAdapter().decode(reader));
            }
        }
    }

    @Override // com.squareup.wire.AbstractC5259q
    public void encode(ProtoWriter writer, M value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            Object objMo4119a = fieldOrOneOfBinding.mo4119a(value);
            if (objMo4119a != null) {
                fieldOrOneOfBinding.m4147b().encodeWithTag(writer, fieldOrOneOfBinding.mo4127j(), objMo4119a);
            }
        }
        writer.m14206a(this.binding.mo4170h(value));
    }

    @Override // com.squareup.wire.AbstractC5259q
    public int encodedSize(M value) {
        Intrinsics.m19859f(value, "value");
        int iMo4167e = this.binding.mo4167e(value);
        if (iMo4167e != 0) {
            return iMo4167e;
        }
        int iEncodedSizeWithTag = 0;
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            Object objMo4119a = fieldOrOneOfBinding.mo4119a(value);
            if (objMo4119a != null) {
                iEncodedSizeWithTag += fieldOrOneOfBinding.m4147b().encodedSizeWithTag(fieldOrOneOfBinding.mo4127j(), objMo4119a);
            }
        }
        int iM15459u = iEncodedSizeWithTag + this.binding.mo4170h(value).m15459u();
        this.binding.mo4166d(value, iM15459u);
        return iM15459u;
    }

    public boolean equals(Object other) {
        return (other instanceof RuntimeMessageAdapter) && Intrinsics.m19854a(((RuntimeMessageAdapter) other).messageType, this.messageType);
    }

    public int hashCode() {
        return this.messageType.hashCode();
    }

    @Override // com.squareup.wire.AbstractC5259q
    public M redact(M value) {
        Intrinsics.m19859f(value, "value");
        B bMo4168f = this.binding.mo4168f();
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            if (fieldOrOneOfBinding.mo4125h() && fieldOrOneOfBinding.mo4123f() == WireField.a.REQUIRED) {
                throw new UnsupportedOperationException("Field '" + fieldOrOneOfBinding.mo4124g() + "' in " + getType() + " is required and cannot be redacted.");
            }
            boolean zMo4130m = fieldOrOneOfBinding.mo4130m();
            if (fieldOrOneOfBinding.mo4125h() || (zMo4130m && !fieldOrOneOfBinding.mo4123f().isRepeated())) {
                Object objMo4121d = fieldOrOneOfBinding.mo4121d(bMo4168f);
                if (objMo4121d != null) {
                    fieldOrOneOfBinding.mo4131n(bMo4168f, fieldOrOneOfBinding.m4147b().redact(objMo4121d));
                }
            } else if (zMo4130m && fieldOrOneOfBinding.mo4123f().isRepeated()) {
                Object objMo4121d2 = fieldOrOneOfBinding.mo4121d(bMo4168f);
                Intrinsics.m19857d(objMo4121d2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                AbstractC5259q<?> abstractC5259qMo4126i = fieldOrOneOfBinding.mo4126i();
                Intrinsics.m19857d(abstractC5259qMo4126i, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                fieldOrOneOfBinding.mo4131n(bMo4168f, C0971d.m4150a((List) objMo4121d2, abstractC5259qMo4126i));
            }
        }
        this.binding.mo4172j(bMo4168f);
        return this.binding.mo4174l(bMo4168f);
    }

    @Override // com.squareup.wire.AbstractC5259q
    public String toString(M value) {
        Intrinsics.m19859f(value, "value");
        StringBuilder sb = new StringBuilder();
        sb.append(this.messageType.mo3863o());
        sb.append(CoreConstants.CURLY_LEFT);
        boolean z9 = true;
        for (FieldOrOneOfBinding<M, B> fieldOrOneOfBinding : this.fields.values()) {
            Object objMo4119a = fieldOrOneOfBinding.mo4119a(value);
            if (objMo4119a != null) {
                if (!z9) {
                    sb.append(", ");
                }
                sb.append(fieldOrOneOfBinding.mo4124g());
                sb.append('=');
                if (fieldOrOneOfBinding.mo4125h()) {
                    objMo4119a = "██";
                }
                sb.append(objMo4119a);
                z9 = false;
            }
        }
        sb.append(CoreConstants.CURLY_RIGHT);
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    @Override // com.squareup.wire.AbstractC5259q
    public void encode(ReverseProtoWriter writer, M value) {
        Intrinsics.m19859f(writer, "writer");
        Intrinsics.m19859f(value, "value");
        writer.m14237g(this.binding.mo4170h(value));
        int length = this.fieldBindingsArray.length;
        while (true) {
            length--;
            if (-1 >= length) {
                return;
            }
            FieldOrOneOfBinding<M, B> fieldOrOneOfBinding = this.fieldBindingsArray[length];
            Object objMo4119a = fieldOrOneOfBinding.mo4119a(value);
            if (objMo4119a != null) {
                fieldOrOneOfBinding.m4147b().encodeWithTag(writer, fieldOrOneOfBinding.mo4127j(), objMo4119a);
            }
        }
    }
}
