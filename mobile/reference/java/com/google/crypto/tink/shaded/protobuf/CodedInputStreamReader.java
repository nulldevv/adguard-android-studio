package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: use source file name */
/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CodedInputStreamReader implements Reader {

    /* JADX INFO: renamed from: a */
    public final CodedInputStream f26237a;

    /* JADX INFO: renamed from: b */
    public int f26238b;

    /* JADX INFO: renamed from: c */
    public int f26239c;

    /* JADX INFO: renamed from: d */
    public int f26240d = 0;

    public CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal2.m24955b(codedInputStream, "input");
        this.f26237a = codedInputStream2;
        codedInputStream2.f26218d = this;
    }

    /* JADX INFO: renamed from: P */
    public static CodedInputStreamReader m25391P(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.f26218d;
        return codedInputStreamReader != null ? codedInputStreamReader : new CodedInputStreamReader(codedInputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: A */
    public int mo25252A() {
        int i10 = this.f26240d;
        if (i10 != 0) {
            this.f26238b = i10;
            this.f26240d = 0;
        } else {
            this.f26238b = this.f26237a.mo25333B();
        }
        int i11 = this.f26238b;
        if (i11 == 0 || i11 == this.f26239c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.m25863a(i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: B */
    public void mo25253B(List<String> list) throws InvalidProtocolBufferException.a {
        m25396U(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: C */
    public void mo25254C(List<String> list) throws InvalidProtocolBufferException.a {
        m25396U(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: D */
    public ByteString3 mo25255D() throws InvalidProtocolBufferException.a {
        m25398W(2);
        return this.f26237a.mo25343n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: E */
    public void mo25256E(List<Float> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof FloatArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 2) {
                int iMo25334C = this.f26237a.mo25334C();
                m25399X(iMo25334C);
                int iMo25338d = this.f26237a.mo25338d() + iMo25334C;
                do {
                    list.add(Float.valueOf(this.f26237a.mo25348s()));
                } while (this.f26237a.mo25338d() < iMo25338d);
                return;
            }
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24972e();
            }
            do {
                list.add(Float.valueOf(this.f26237a.mo25348s()));
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B = this.f26237a.mo25333B();
                }
            } while (iMo25333B == this.f26238b);
            this.f26240d = iMo25333B;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 2) {
            int iMo25334C2 = this.f26237a.mo25334C();
            m25399X(iMo25334C2);
            int iMo25338d2 = this.f26237a.mo25338d() + iMo25334C2;
            do {
                floatArrayList.m25871d(this.f26237a.mo25348s());
            } while (this.f26237a.mo25338d() < iMo25338d2);
            return;
        }
        if (iM25864b2 != 5) {
            throw InvalidProtocolBufferException.m24972e();
        }
        do {
            floatArrayList.m25871d(this.f26237a.mo25348s());
            if (this.f26237a.mo25339e()) {
                return;
            } else {
                iMo25333B2 = this.f26237a.mo25333B();
            }
        } while (iMo25333B2 == this.f26238b);
        this.f26240d = iMo25333B2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: F */
    public int mo25257F() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25349t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: G */
    public boolean mo25258G() {
        int i10;
        if (this.f26237a.mo25339e() || (i10 = this.f26238b) == this.f26239c) {
            return false;
        }
        return this.f26237a.mo25336E(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: H */
    public int mo25259H() throws InvalidProtocolBufferException.a {
        m25398W(5);
        return this.f26237a.mo25351v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: I */
    public void mo25260I(List<ByteString3> list) throws InvalidProtocolBufferException.a {
        int iMo25333B;
        if (WireFormat.m25864b(this.f26238b) != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        do {
            list.add(mo25255D());
            if (this.f26237a.mo25339e()) {
                return;
            } else {
                iMo25333B = this.f26237a.mo25333B();
            }
        } while (iMo25333B == this.f26238b);
        this.f26240d = iMo25333B;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: J */
    public <K, V> void mo25261J(Map<K, V> map, MapEntryLite.a<K, V> aVar, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m25398W(2);
        this.f26237a.mo25341l(this.f26237a.mo25334C());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: K */
    public void mo25262K(List<Double> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof DoubleArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 1) {
                do {
                    list.add(Double.valueOf(this.f26237a.mo25344o()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25334C = this.f26237a.mo25334C();
            m25400Y(iMo25334C);
            int iMo25338d = this.f26237a.mo25338d() + iMo25334C;
            do {
                list.add(Double.valueOf(this.f26237a.mo25344o()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 1) {
            do {
                doubleArrayList.m25635d(this.f26237a.mo25344o());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25334C2 = this.f26237a.mo25334C();
        m25400Y(iMo25334C2);
        int iMo25338d2 = this.f26237a.mo25338d() + iMo25334C2;
        do {
            doubleArrayList.m25635d(this.f26237a.mo25344o());
        } while (this.f26237a.mo25338d() < iMo25338d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    @Deprecated
    /* JADX INFO: renamed from: L */
    public <T> void mo25263L(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        int iMo25333B;
        if (WireFormat.m25864b(this.f26238b) != 3) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int i10 = this.f26238b;
        do {
            list.add(m25394S(schema, extensionRegistryLite));
            if (this.f26237a.mo25339e() || this.f26240d != 0) {
                return;
            } else {
                iMo25333B = this.f26237a.mo25333B();
            }
        } while (iMo25333B == i10);
        this.f26240d = iMo25333B;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: M */
    public long mo25264M() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25350u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: N */
    public String mo25265N() throws InvalidProtocolBufferException.a {
        m25398W(2);
        return this.f26237a.mo25332A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: O */
    public void mo25266O(List<Long> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof LongArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 1) {
                do {
                    list.add(Long.valueOf(this.f26237a.mo25347r()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25334C = this.f26237a.mo25334C();
            m25400Y(iMo25334C);
            int iMo25338d = this.f26237a.mo25338d() + iMo25334C;
            do {
                list.add(Long.valueOf(this.f26237a.mo25347r()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 1) {
            do {
                longArrayList.m25013e(this.f26237a.mo25347r());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25334C2 = this.f26237a.mo25334C();
        m25400Y(iMo25334C2);
        int iMo25338d2 = this.f26237a.mo25338d() + iMo25334C2;
        do {
            longArrayList.m25013e(this.f26237a.mo25347r());
        } while (this.f26237a.mo25338d() < iMo25338d2);
    }

    /* JADX INFO: renamed from: Q */
    public final <T> void m25392Q(T t10, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) {
        int i10 = this.f26239c;
        this.f26239c = WireFormat.m25865c(WireFormat.m25863a(this.f26238b), 4);
        try {
            schema.mo25122f(t10, this, extensionRegistryLite);
            if (this.f26238b != this.f26239c) {
                throw InvalidProtocolBufferException.m24975h();
            }
            this.f26239c = i10;
        } catch (Throwable th) {
            this.f26239c = i10;
            throw th;
        }
    }

    /* JADX INFO: renamed from: R */
    public final <T> void m25393R(T t10, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iMo25334C = this.f26237a.mo25334C();
        CodedInputStream codedInputStream = this.f26237a;
        if (codedInputStream.f26215a >= codedInputStream.f26216b) {
            throw InvalidProtocolBufferException.m24976i();
        }
        int iMo25341l = codedInputStream.mo25341l(iMo25334C);
        this.f26237a.f26215a++;
        schema.mo25122f(t10, this, extensionRegistryLite);
        this.f26237a.mo25337a(0);
        CodedInputStream codedInputStream2 = this.f26237a;
        codedInputStream2.f26215a--;
        codedInputStream2.mo25340k(iMo25341l);
    }

    /* JADX INFO: renamed from: S */
    public final <T> T m25394S(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) {
        T tMo25128i = schema.mo25128i();
        m25392Q(tMo25128i, schema, extensionRegistryLite);
        schema.mo25117b(tMo25128i);
        return tMo25128i;
    }

    /* JADX INFO: renamed from: T */
    public final <T> T m25395T(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T tMo25128i = schema.mo25128i();
        m25393R(tMo25128i, schema, extensionRegistryLite);
        schema.mo25117b(tMo25128i);
        return tMo25128i;
    }

    /* JADX INFO: renamed from: U */
    public void m25396U(List<String> list, boolean z9) throws InvalidProtocolBufferException.a {
        int iMo25333B;
        int iMo25333B2;
        if (WireFormat.m25864b(this.f26238b) != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        if (!(list instanceof LazyStringList) || z9) {
            do {
                list.add(z9 ? mo25265N() : mo25291y());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B = this.f26237a.mo25333B();
                }
            } while (iMo25333B == this.f26238b);
            this.f26240d = iMo25333B;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.mo24999x0(mo25255D());
            if (this.f26237a.mo25339e()) {
                return;
            } else {
                iMo25333B2 = this.f26237a.mo25333B();
            }
        } while (iMo25333B2 == this.f26238b);
        this.f26240d = iMo25333B2;
    }

    /* JADX INFO: renamed from: V */
    public final void m25397V(int i10) throws InvalidProtocolBufferException {
        if (this.f26237a.mo25338d() != i10) {
            throw InvalidProtocolBufferException.m24978m();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m25398W(int i10) throws InvalidProtocolBufferException.a {
        if (WireFormat.m25864b(this.f26238b) != i10) {
            throw InvalidProtocolBufferException.m24972e();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m25399X(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 3) != 0) {
            throw InvalidProtocolBufferException.m24975h();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m25400Y(int i10) throws InvalidProtocolBufferException {
        if ((i10 & 7) != 0) {
            throw InvalidProtocolBufferException.m24975h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: a */
    public void mo25267a(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof IntArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Integer.valueOf(this.f26237a.mo25353x()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Integer.valueOf(this.f26237a.mo25353x()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                intArrayList.m25936d(this.f26237a.mo25353x());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            intArrayList.m25936d(this.f26237a.mo25353x());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: b */
    public <T> void mo25268b(T t10, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        m25398W(2);
        m25393R(t10, schema, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: c */
    public long mo25269c() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25335D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: d */
    public long mo25270d() throws InvalidProtocolBufferException.a {
        m25398W(1);
        return this.f26237a.mo25347r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: e */
    public void mo25271e(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof IntArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 2) {
                int iMo25334C = this.f26237a.mo25334C();
                m25399X(iMo25334C);
                int iMo25338d = this.f26237a.mo25338d() + iMo25334C;
                do {
                    list.add(Integer.valueOf(this.f26237a.mo25351v()));
                } while (this.f26237a.mo25338d() < iMo25338d);
                return;
            }
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24972e();
            }
            do {
                list.add(Integer.valueOf(this.f26237a.mo25351v()));
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B = this.f26237a.mo25333B();
                }
            } while (iMo25333B == this.f26238b);
            this.f26240d = iMo25333B;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 2) {
            int iMo25334C2 = this.f26237a.mo25334C();
            m25399X(iMo25334C2);
            int iMo25338d2 = this.f26237a.mo25338d() + iMo25334C2;
            do {
                intArrayList.m25936d(this.f26237a.mo25351v());
            } while (this.f26237a.mo25338d() < iMo25338d2);
            return;
        }
        if (iM25864b2 != 5) {
            throw InvalidProtocolBufferException.m24972e();
        }
        do {
            intArrayList.m25936d(this.f26237a.mo25351v());
            if (this.f26237a.mo25339e()) {
                return;
            } else {
                iMo25333B2 = this.f26237a.mo25333B();
            }
        } while (iMo25333B2 == this.f26238b);
        this.f26240d = iMo25333B2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: f */
    public void mo25272f(List<Long> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof LongArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Long.valueOf(this.f26237a.mo25354y()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Long.valueOf(this.f26237a.mo25354y()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                longArrayList.m25013e(this.f26237a.mo25354y());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            longArrayList.m25013e(this.f26237a.mo25354y());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: g */
    public void mo25273g(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof IntArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Integer.valueOf(this.f26237a.mo25334C()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Integer.valueOf(this.f26237a.mo25334C()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                intArrayList.m25936d(this.f26237a.mo25334C());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            intArrayList.m25936d(this.f26237a.mo25334C());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int getTag() {
        return this.f26238b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: h */
    public <T> void mo25274h(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        int iMo25333B;
        if (WireFormat.m25864b(this.f26238b) != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int i10 = this.f26238b;
        do {
            list.add(m25395T(schema, extensionRegistryLite));
            if (this.f26237a.mo25339e() || this.f26240d != 0) {
                return;
            } else {
                iMo25333B = this.f26237a.mo25333B();
            }
        } while (iMo25333B == i10);
        this.f26240d = iMo25333B;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: i */
    public int mo25275i() throws InvalidProtocolBufferException.a {
        m25398W(5);
        return this.f26237a.mo25346q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: j */
    public boolean mo25276j() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25342m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: k */
    public <T> void mo25277k(T t10, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m25398W(3);
        m25392Q(t10, schema, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: l */
    public long mo25278l() throws InvalidProtocolBufferException.a {
        m25398W(1);
        return this.f26237a.mo25352w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: m */
    public void mo25279m(List<Long> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof LongArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Long.valueOf(this.f26237a.mo25335D()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Long.valueOf(this.f26237a.mo25335D()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                longArrayList.m25013e(this.f26237a.mo25335D());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            longArrayList.m25013e(this.f26237a.mo25335D());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: n */
    public int mo25280n() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25334C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: o */
    public void mo25281o(List<Long> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof LongArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Long.valueOf(this.f26237a.mo25350u()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Long.valueOf(this.f26237a.mo25350u()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                longArrayList.m25013e(this.f26237a.mo25350u());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            longArrayList.m25013e(this.f26237a.mo25350u());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: p */
    public void mo25282p(List<Long> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof LongArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 1) {
                do {
                    list.add(Long.valueOf(this.f26237a.mo25352w()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25334C = this.f26237a.mo25334C();
            m25400Y(iMo25334C);
            int iMo25338d = this.f26237a.mo25338d() + iMo25334C;
            do {
                list.add(Long.valueOf(this.f26237a.mo25352w()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 1) {
            do {
                longArrayList.m25013e(this.f26237a.mo25352w());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25334C2 = this.f26237a.mo25334C();
        m25400Y(iMo25334C2);
        int iMo25338d2 = this.f26237a.mo25338d() + iMo25334C2;
        do {
            longArrayList.m25013e(this.f26237a.mo25352w());
        } while (this.f26237a.mo25338d() < iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: q */
    public void mo25283q(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof IntArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Integer.valueOf(this.f26237a.mo25349t()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Integer.valueOf(this.f26237a.mo25349t()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                intArrayList.m25936d(this.f26237a.mo25349t());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            intArrayList.m25936d(this.f26237a.mo25349t());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: r */
    public void mo25284r(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof IntArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Integer.valueOf(this.f26237a.mo25345p()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Integer.valueOf(this.f26237a.mo25345p()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                intArrayList.m25936d(this.f26237a.mo25345p());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            intArrayList.m25936d(this.f26237a.mo25345p());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public double readDouble() throws InvalidProtocolBufferException.a {
        m25398W(1);
        return this.f26237a.mo25344o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public float readFloat() throws InvalidProtocolBufferException.a {
        m25398W(5);
        return this.f26237a.mo25348s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: s */
    public int mo25285s() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25345p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: t */
    public void mo25286t(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof IntArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 2) {
                int iMo25334C = this.f26237a.mo25334C();
                m25399X(iMo25334C);
                int iMo25338d = this.f26237a.mo25338d() + iMo25334C;
                do {
                    list.add(Integer.valueOf(this.f26237a.mo25346q()));
                } while (this.f26237a.mo25338d() < iMo25338d);
                return;
            }
            if (iM25864b != 5) {
                throw InvalidProtocolBufferException.m24972e();
            }
            do {
                list.add(Integer.valueOf(this.f26237a.mo25346q()));
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B = this.f26237a.mo25333B();
                }
            } while (iMo25333B == this.f26238b);
            this.f26240d = iMo25333B;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 2) {
            int iMo25334C2 = this.f26237a.mo25334C();
            m25399X(iMo25334C2);
            int iMo25338d2 = this.f26237a.mo25338d() + iMo25334C2;
            do {
                intArrayList.m25936d(this.f26237a.mo25346q());
            } while (this.f26237a.mo25338d() < iMo25338d2);
            return;
        }
        if (iM25864b2 != 5) {
            throw InvalidProtocolBufferException.m24972e();
        }
        do {
            intArrayList.m25936d(this.f26237a.mo25346q());
            if (this.f26237a.mo25339e()) {
                return;
            } else {
                iMo25333B2 = this.f26237a.mo25333B();
            }
        } while (iMo25333B2 == this.f26238b);
        this.f26240d = iMo25333B2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: u */
    public int mo25287u() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25353x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: v */
    public long mo25288v() throws InvalidProtocolBufferException.a {
        m25398W(0);
        return this.f26237a.mo25354y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    @Deprecated
    /* JADX INFO: renamed from: w */
    public <T> T mo25289w(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m25398W(3);
        return (T) m25394S(Protobuf.m25186a().m25188c(cls), extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: x */
    public void mo25290x(List<Boolean> list) throws InvalidProtocolBufferException {
        int iMo25333B;
        int iMo25333B2;
        if (!(list instanceof BooleanArrayList)) {
            int iM25864b = WireFormat.m25864b(this.f26238b);
            if (iM25864b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f26237a.mo25342m()));
                    if (this.f26237a.mo25339e()) {
                        return;
                    } else {
                        iMo25333B = this.f26237a.mo25333B();
                    }
                } while (iMo25333B == this.f26238b);
                this.f26240d = iMo25333B;
                return;
            }
            if (iM25864b != 2) {
                throw InvalidProtocolBufferException.m24972e();
            }
            int iMo25338d = this.f26237a.mo25338d() + this.f26237a.mo25334C();
            do {
                list.add(Boolean.valueOf(this.f26237a.mo25342m()));
            } while (this.f26237a.mo25338d() < iMo25338d);
            m25397V(iMo25338d);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int iM25864b2 = WireFormat.m25864b(this.f26238b);
        if (iM25864b2 == 0) {
            do {
                booleanArrayList.m25240e(this.f26237a.mo25342m());
                if (this.f26237a.mo25339e()) {
                    return;
                } else {
                    iMo25333B2 = this.f26237a.mo25333B();
                }
            } while (iMo25333B2 == this.f26238b);
            this.f26240d = iMo25333B2;
            return;
        }
        if (iM25864b2 != 2) {
            throw InvalidProtocolBufferException.m24972e();
        }
        int iMo25338d2 = this.f26237a.mo25338d() + this.f26237a.mo25334C();
        do {
            booleanArrayList.m25240e(this.f26237a.mo25342m());
        } while (this.f26237a.mo25338d() < iMo25338d2);
        m25397V(iMo25338d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: y */
    public String mo25291y() throws InvalidProtocolBufferException.a {
        m25398W(2);
        return this.f26237a.mo25355z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: z */
    public <T> T mo25292z(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m25398W(2);
        return (T) m25395T(Protobuf.m25186a().m25188c(cls), extensionRegistryLite);
    }
}
