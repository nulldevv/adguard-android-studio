package p047E6;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import com.squareup.wire.OneOf;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: E6.i, reason: use source file name */
/* JADX INFO: compiled from: OneOfBinding.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B3\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010#R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00102R\u0014\u00106\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00102R\u0014\u00108\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010#R\u0014\u0010:\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010#R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110?8VX\u0096\u0004¢\u0006\f\u0012\u0004\bB\u0010C\u001a\u0004\b@\u0010A¨\u0006E"}, m34209d2 = {"LE6/i;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "LE6/b;", "Ljava/lang/reflect/Field;", "messageField", "Ljava/lang/Class;", "builderType", "Lcom/squareup/wire/o$a;", Action.KEY_ATTRIBUTE, "", "writeIdentityValues", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/Class;Lcom/squareup/wire/o$a;Z)V", "builder", "", "value", "Le7/E;", "t", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V", "s", "message", "p", "(Lcom/squareup/wire/m;)Ljava/lang/Object;", "q", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;", "b", "Ljava/lang/reflect/Field;", "c", "Lcom/squareup/wire/o$a;", DateTokenConverter.CONVERTER_KEY, "Z", "getWriteIdentityValues", "()Z", "e", "builderField", "", "j", "()I", "tag", "Lcom/squareup/wire/A$a;", "f", "()Lcom/squareup/wire/A$a;", "label", "h", "redacted", "", "k", "()Ljava/lang/String;", "wireFieldJsonName", "g", Action.NAME_ATTRIBUTE, "declaredName", "l", "isMap", "m", "isMessage", "", "r", "()Ljava/lang/Void;", "keyAdapter", "Lcom/squareup/wire/q;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/squareup/wire/q;", "getSingleAdapter$annotations", "()V", "singleAdapter", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OneOfBinding<M extends Message2<M, B>, B extends Message2.a<M, B>> extends FieldOrOneOfBinding<M, B> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field messageField;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OneOf.a<?> key;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean writeIdentityValues;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field builderField;

    public OneOfBinding(Field messageField, Class<B> builderType, OneOf.a<?> key, boolean z9) throws NoSuchFieldException {
        Intrinsics3.m34267g(messageField, "messageField");
        Intrinsics3.m34267g(builderType, "builderType");
        Intrinsics3.m34267g(key, "key");
        this.messageField = messageField;
        this.key = key;
        this.writeIdentityValues = z9;
        Field declaredField = builderType.getDeclaredField(messageField.getName());
        Intrinsics3.m34266f(declaredField, "getDeclaredField(...)");
        this.builderField = declaredField;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: c */
    public String mo2919c() {
        return this.key.getDeclaredName();
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ AbstractC7871q mo2921e() {
        return (AbstractC7871q) m2979r();
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: f */
    public WireField.a mo2922f() {
        return WireField.a.OPTIONAL;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: g */
    public String mo2923g() {
        return this.key.getDeclaredName();
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: h */
    public boolean mo2924h() {
        return this.key.getRedacted();
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: i */
    public AbstractC7871q<Object> mo2925i() {
        AbstractC7871q<?> abstractC7871qM26119a = this.key.m26119a();
        Intrinsics3.m34265e(abstractC7871qM26119a, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        return abstractC7871qM26119a;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: j */
    public int mo2926j() {
        return this.key.getTag();
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: k */
    public String mo2927k() {
        return this.key.getJsonName();
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: l */
    public boolean mo2928l() {
        return false;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: m */
    public boolean mo2929m() {
        KClass<?> type = mo2925i().getType();
        return Message2.class.isAssignableFrom(type != null ? JvmClassMapping.m37984c(type) : null);
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object mo2918a(M message) {
        Intrinsics3.m34267g(message, "message");
        OneOf oneOf = (OneOf) this.messageField.get(message);
        if (oneOf != null) {
            return oneOf.m26118a(this.key);
        }
        return null;
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object mo2920d(B builder) {
        Intrinsics3.m34267g(builder, "builder");
        OneOf oneOf = (OneOf) this.builderField.get(builder);
        if (oneOf != null) {
            return oneOf.m26118a(this.key);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public Void m2979r() {
        throw new IllegalStateException("not a map".toString());
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo2930n(B builder, Object value) throws IllegalAccessException {
        Intrinsics3.m34267g(builder, "builder");
        Field field = this.builderField;
        OneOf.a<?> aVar = this.key;
        Intrinsics3.m34265e(aVar, "null cannot be cast to non-null type com.squareup.wire.OneOf.Key<kotlin.Any>");
        Intrinsics3.m34264d(value);
        field.set(builder, new OneOf(aVar, value));
    }

    @Override // p047E6.FieldOrOneOfBinding
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo2931o(B builder, Object value) throws IllegalAccessException {
        Intrinsics3.m34267g(builder, "builder");
        Intrinsics3.m34267g(value, "value");
        mo2930n(builder, value);
    }
}
