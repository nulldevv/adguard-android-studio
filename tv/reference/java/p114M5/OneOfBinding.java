package p114M5;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.AbstractC5259q;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import com.squareup.wire.OneOf;
import com.squareup.wire.WireField;
import java.lang.reflect.Field;
import p007A6.JvmClassMapping;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: M5.i, reason: use source file name */
/* JADX INFO: compiled from: OneOfBinding.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B3\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00028\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010#R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00105\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00102R\u0014\u00106\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u00102R\u0014\u00108\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010#R\u0014\u0010:\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010#R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00110?8VX\u0096\u0004¢\u0006\f\u0012\u0004\bB\u0010C\u001a\u0004\b@\u0010A¨\u0006E"}, m19802d2 = {"LM5/i;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "LM5/b;", "Ljava/lang/reflect/Field;", "messageField", "Ljava/lang/Class;", "builderType", "Lcom/squareup/wire/o$a;", Action.KEY_ATTRIBUTE, "", "writeIdentityValues", "<init>", "(Ljava/lang/reflect/Field;Ljava/lang/Class;Lcom/squareup/wire/o$a;Z)V", "builder", "", "value", "Lm6/E;", "t", "(Lcom/squareup/wire/m$a;Ljava/lang/Object;)V", "s", "message", "p", "(Lcom/squareup/wire/m;)Ljava/lang/Object;", "q", "(Lcom/squareup/wire/m$a;)Ljava/lang/Object;", "b", "Ljava/lang/reflect/Field;", "c", "Lcom/squareup/wire/o$a;", DateTokenConverter.CONVERTER_KEY, "Z", "getWriteIdentityValues", "()Z", "e", "builderField", "", "j", "()I", "tag", "Lcom/squareup/wire/A$a;", "f", "()Lcom/squareup/wire/A$a;", "label", "h", "redacted", "", "k", "()Ljava/lang/String;", "wireFieldJsonName", "g", Action.NAME_ATTRIBUTE, "declaredName", "l", "isMap", "m", "isMessage", "", "r", "()Ljava/lang/Void;", "keyAdapter", "Lcom/squareup/wire/q;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/squareup/wire/q;", "getSingleAdapter$annotations", "()V", "singleAdapter", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        Intrinsics.m19859f(messageField, "messageField");
        Intrinsics.m19859f(builderType, "builderType");
        Intrinsics.m19859f(key, "key");
        this.messageField = messageField;
        this.key = key;
        this.writeIdentityValues = z9;
        Field declaredField = builderType.getDeclaredField(messageField.getName());
        Intrinsics.m19858e(declaredField, "getDeclaredField(...)");
        this.builderField = declaredField;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: c */
    public String mo4120c() {
        return this.key.getDeclaredName();
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ AbstractC5259q mo4122e() {
        return (AbstractC5259q) m4180r();
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: f */
    public WireField.a mo4123f() {
        return WireField.a.OPTIONAL;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: g */
    public String mo4124g() {
        return this.key.getDeclaredName();
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: h */
    public boolean mo4125h() {
        return this.key.getRedacted();
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: i */
    public AbstractC5259q<Object> mo4126i() {
        AbstractC5259q<?> abstractC5259qM14044a = this.key.m14044a();
        Intrinsics.m19857d(abstractC5259qM14044a, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
        return abstractC5259qM14044a;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: j */
    public int mo4127j() {
        return this.key.getTag();
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: k */
    public String mo4128k() {
        return this.key.getJsonName();
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: l */
    public boolean mo4129l() {
        return false;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: m */
    public boolean mo4130m() {
        KClass<?> type = mo4126i().getType();
        return Message2.class.isAssignableFrom(type != null ? JvmClassMapping.m220c(type) : null);
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Object mo4119a(M message) {
        Intrinsics.m19859f(message, "message");
        OneOf oneOf = (OneOf) this.messageField.get(message);
        if (oneOf != null) {
            return oneOf.m14043a(this.key);
        }
        return null;
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Object mo4121d(B builder) {
        Intrinsics.m19859f(builder, "builder");
        OneOf oneOf = (OneOf) this.builderField.get(builder);
        if (oneOf != null) {
            return oneOf.m14043a(this.key);
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public Void m4180r() {
        throw new IllegalStateException("not a map".toString());
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo4131n(B builder, Object value) throws IllegalAccessException {
        Intrinsics.m19859f(builder, "builder");
        Field field = this.builderField;
        OneOf.a<?> aVar = this.key;
        Intrinsics.m19857d(aVar, "null cannot be cast to non-null type com.squareup.wire.OneOf.Key<kotlin.Any>");
        Intrinsics.m19856c(value);
        field.set(builder, new OneOf(aVar, value));
    }

    @Override // p114M5.FieldOrOneOfBinding
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo4132o(B builder, Object value) throws IllegalAccessException {
        Intrinsics.m19859f(builder, "builder");
        Intrinsics.m19859f(value, "value");
        mo4131n(builder, value);
    }
}
