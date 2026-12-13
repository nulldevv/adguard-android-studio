package p114M5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Syntax;
import java.util.Map;
import p328h8.ByteString2;
import p522kotlin.Metadata;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: M5.g, reason: use source file name */
/* JADX INFO: compiled from: MessageBinding.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00028\u0000H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0001H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H&¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00028\u00012\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00028\u0001H&¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001f\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR,\u0010$\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010!0 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u0004\u0018\u00010%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006-À\u0006\u0001"}, m19802d2 = {"LM5/g;", "", "M", "B", "message", "Lh8/e;", "h", "(Ljava/lang/Object;)Lh8/e;", "", "e", "(Ljava/lang/Object;)I", "size", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;I)V", "f", "()Ljava/lang/Object;", "builder", "l", "(Ljava/lang/Object;)Ljava/lang/Object;", "tag", "Lcom/squareup/wire/d;", "fieldEncoding", "value", "k", "(Ljava/lang/Object;ILcom/squareup/wire/d;Ljava/lang/Object;)V", "j", "(Ljava/lang/Object;)V", "Lkotlin/reflect/KClass;", "g", "()Lkotlin/reflect/KClass;", "messageType", "", "LM5/b;", "b", "()Ljava/util/Map;", "fields", "", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "typeUrl", "Lcom/squareup/wire/y;", "c", "()Lcom/squareup/wire/y;", "syntax", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface MessageBinding<M, B> {
    /* JADX INFO: renamed from: b */
    Map<Integer, FieldOrOneOfBinding<M, B>> mo4164b();

    /* JADX INFO: renamed from: c */
    Syntax mo4165c();

    /* JADX INFO: renamed from: d */
    void mo4166d(M message, int size);

    /* JADX INFO: renamed from: e */
    int mo4167e(M message);

    /* JADX INFO: renamed from: f */
    B mo4168f();

    /* JADX INFO: renamed from: g */
    KClass<? super M> mo4169g();

    /* JADX INFO: renamed from: h */
    ByteString2 mo4170h(M message);

    /* JADX INFO: renamed from: i */
    String mo4171i();

    /* JADX INFO: renamed from: j */
    void mo4172j(B builder);

    /* JADX INFO: renamed from: k */
    void mo4173k(B builder, int tag, FieldEncoding fieldEncoding, Object value);

    /* JADX INFO: renamed from: l */
    M mo4174l(B builder);
}
