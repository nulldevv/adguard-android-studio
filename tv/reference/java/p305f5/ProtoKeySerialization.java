package p305f5;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p355k5.KeyData;
import p355k5.OutputPrefixType;
import p385n5.Bytes2;

/* JADX INFO: renamed from: f5.o, reason: use source file name */
/* JADX INFO: compiled from: ProtoKeySerialization.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ProtoKeySerialization implements Serialization2 {

    /* JADX INFO: renamed from: a */
    public final String f13207a;

    /* JADX INFO: renamed from: b */
    public final Bytes2 f13208b;

    /* JADX INFO: renamed from: c */
    public final ByteString f13209c;

    /* JADX INFO: renamed from: d */
    public final KeyData.c f13210d;

    /* JADX INFO: renamed from: e */
    public final OutputPrefixType f13211e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public final Integer f13212f;

    public ProtoKeySerialization(String str, ByteString byteString, KeyData.c cVar, OutputPrefixType outputPrefixType, @Nullable Integer num) {
        this.f13207a = str;
        this.f13208b = Util3.m14923e(str);
        this.f13209c = byteString;
        this.f13210d = cVar;
        this.f13211e = outputPrefixType;
        this.f13212f = num;
    }

    /* JADX INFO: renamed from: b */
    public static ProtoKeySerialization m14897b(String str, ByteString byteString, KeyData.c cVar, OutputPrefixType outputPrefixType, @Nullable Integer num) throws GeneralSecurityException {
        if (outputPrefixType == OutputPrefixType.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new ProtoKeySerialization(str, byteString, cVar, outputPrefixType, num);
    }

    @Override // p305f5.Serialization2
    /* JADX INFO: renamed from: a */
    public Bytes2 mo14898a() {
        return this.f13208b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public Integer m14899c() {
        return this.f13212f;
    }

    /* JADX INFO: renamed from: d */
    public KeyData.c m14900d() {
        return this.f13210d;
    }

    /* JADX INFO: renamed from: e */
    public OutputPrefixType m14901e() {
        return this.f13211e;
    }

    /* JADX INFO: renamed from: f */
    public String m14902f() {
        return this.f13207a;
    }

    /* JADX INFO: renamed from: g */
    public ByteString m14903g() {
        return this.f13209c;
    }
}
