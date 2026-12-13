package p377j6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p432o6.KeyData;
import p432o6.OutputPrefixType;
import p465r6.Bytes2;

/* JADX INFO: renamed from: j6.o, reason: use source file name */
/* JADX INFO: compiled from: ProtoKeySerialization.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoKeySerialization implements Serialization2 {

    /* JADX INFO: renamed from: a */
    public final String f36079a;

    /* JADX INFO: renamed from: b */
    public final Bytes2 f36080b;

    /* JADX INFO: renamed from: c */
    public final ByteString3 f36081c;

    /* JADX INFO: renamed from: d */
    public final KeyData.c f36082d;

    /* JADX INFO: renamed from: e */
    public final OutputPrefixType f36083e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Integer f36084f;

    public ProtoKeySerialization(String str, ByteString3 byteString3, KeyData.c cVar, OutputPrefixType outputPrefixType, @Nullable Integer num) {
        this.f36079a = str;
        this.f36080b = Util4.m33153e(str);
        this.f36081c = byteString3;
        this.f36082d = cVar;
        this.f36083e = outputPrefixType;
        this.f36084f = num;
    }

    /* JADX INFO: renamed from: b */
    public static ProtoKeySerialization m33127b(String str, ByteString3 byteString3, KeyData.c cVar, OutputPrefixType outputPrefixType, @Nullable Integer num) throws GeneralSecurityException {
        if (outputPrefixType == OutputPrefixType.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new ProtoKeySerialization(str, byteString3, cVar, outputPrefixType, num);
    }

    @Override // p377j6.Serialization2
    /* JADX INFO: renamed from: a */
    public Bytes2 mo33128a() {
        return this.f36080b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public Integer m33129c() {
        return this.f36084f;
    }

    /* JADX INFO: renamed from: d */
    public KeyData.c m33130d() {
        return this.f36082d;
    }

    /* JADX INFO: renamed from: e */
    public OutputPrefixType m33131e() {
        return this.f36083e;
    }

    /* JADX INFO: renamed from: f */
    public String m33132f() {
        return this.f36079a;
    }

    /* JADX INFO: renamed from: g */
    public ByteString3 m33133g() {
        return this.f36081c;
    }
}
