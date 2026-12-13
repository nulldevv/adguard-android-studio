package p047E6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message2;
import com.squareup.wire.Message2.a;
import com.squareup.wire.Syntax;
import java.util.Map;
import p259Z8.ByteString;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: E6.l, reason: use source file name */
/* JADX INFO: compiled from: reflection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0002\u0018\u0000*\u0014\b\u0000\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001*\u0014\b\u0001\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005Bc\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\u0012\u001e\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00028\u0001H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u0001H\u0016¢\u0006\u0004\b#\u0010$J1\u0010*\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00028\u00012\u0006\u0010%\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00028\u0001H\u0016¢\u0006\u0004\b,\u0010-R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R2\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\r\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b1\u00107R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b3\u0010>¨\u0006?"}, m34209d2 = {"LE6/l;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "LE6/g;", "Lkotlin/reflect/KClass;", "messageType", "Ljava/lang/Class;", "builderType", "Lkotlin/Function0;", "createBuilder", "", "", "LE6/b;", "fields", "", "typeUrl", "Lcom/squareup/wire/y;", "syntax", "<init>", "(Lkotlin/reflect/KClass;Ljava/lang/Class;Lt7/a;Ljava/util/Map;Ljava/lang/String;Lcom/squareup/wire/y;)V", "message", "LZ8/e;", "r", "(Lcom/squareup/wire/m;)LZ8/e;", "o", "(Lcom/squareup/wire/m;)I", "size", "Le7/E;", "q", "(Lcom/squareup/wire/m;I)V", "p", "()Lcom/squareup/wire/m$a;", "builder", "m", "(Lcom/squareup/wire/m$a;)Lcom/squareup/wire/m;", "tag", "Lcom/squareup/wire/d;", "fieldEncoding", "", "value", "a", "(Lcom/squareup/wire/m$a;ILcom/squareup/wire/d;Ljava/lang/Object;)V", "n", "(Lcom/squareup/wire/m$a;)V", "Lkotlin/reflect/KClass;", "g", "()Lkotlin/reflect/KClass;", "b", "Ljava/lang/Class;", "c", "Lt7/a;", DateTokenConverter.CONVERTER_KEY, "Ljava/util/Map;", "()Ljava/util/Map;", "e", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "f", "Lcom/squareup/wire/y;", "()Lcom/squareup/wire/y;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class reflection2<M extends Message2<M, B>, B extends Message2.a<M, B>> implements MessageBinding<M, B> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final KClass<M> messageType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Class<B> builderType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<B> createBuilder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map<Integer, FieldOrOneOfBinding<M, B>> fields;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String typeUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Syntax syntax;

    /* JADX WARN: Multi-variable type inference failed */
    public reflection2(KClass<M> messageType, Class<B> builderType, InterfaceC10177a<? extends B> createBuilder, Map<Integer, ? extends FieldOrOneOfBinding<M, B>> fields, String str, Syntax syntax) {
        Intrinsics3.m34267g(messageType, "messageType");
        Intrinsics3.m34267g(builderType, "builderType");
        Intrinsics3.m34267g(createBuilder, "createBuilder");
        Intrinsics3.m34267g(fields, "fields");
        Intrinsics3.m34267g(syntax, "syntax");
        this.messageType = messageType;
        this.builderType = builderType;
        this.createBuilder = createBuilder;
        this.fields = fields;
        this.typeUrl = str;
        this.syntax = syntax;
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo2972k(B builder, int tag, FieldEncoding fieldEncoding, Object value) {
        Intrinsics3.m34267g(builder, "builder");
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        builder.m26114a(tag, fieldEncoding, value);
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: b */
    public Map<Integer, FieldOrOneOfBinding<M, B>> mo2963b() {
        return this.fields;
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: c, reason: from getter */
    public Syntax getSyntax() {
        return this.syntax;
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: g */
    public KClass<M> mo2968g() {
        return this.messageType;
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTypeUrl() {
        return this.typeUrl;
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public M mo2973l(B builder) {
        Intrinsics3.m34267g(builder, "builder");
        return (M) builder.mo26082b();
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void mo2971j(B builder) {
        Intrinsics3.m34267g(builder, "builder");
        builder.m26116d();
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public int mo2966e(M message) {
        Intrinsics3.m34267g(message, "message");
        return message.getCachedSerializedSize();
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public B mo2967f() {
        return this.createBuilder.invoke();
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo2965d(M message, int size) {
        Intrinsics3.m34267g(message, "message");
        message.setCachedSerializedSize$wire_runtime(size);
    }

    @Override // p047E6.MessageBinding
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ByteString mo2969h(M message) {
        Intrinsics3.m34267g(message, "message");
        return message.unknownFields();
    }
}
