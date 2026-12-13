package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: use source file name */
/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CodedInputStreamReader implements Reader {

    /* JADX INFO: renamed from: a */
    public final CodedInputStream f11850a;

    /* JADX INFO: renamed from: b */
    public int f11851b;

    /* JADX INFO: renamed from: c */
    public int f11852c;

    /* JADX INFO: renamed from: d */
    public int f11853d = 0;

    public CodedInputStreamReader(CodedInputStream codedInputStream) {
        CodedInputStream codedInputStream2 = (CodedInputStream) Internal2.m12976b(codedInputStream, "input");
        this.f11850a = codedInputStream2;
        codedInputStream2.f11831d = this;
    }

    /* JADX INFO: renamed from: P */
    public static CodedInputStreamReader m13412P(CodedInputStream codedInputStream) {
        CodedInputStreamReader codedInputStreamReader = codedInputStream.f11831d;
        return codedInputStreamReader != null ? codedInputStreamReader : new CodedInputStreamReader(codedInputStream);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: A */
    public int mo13273A() {
        int i9 = this.f11853d;
        if (i9 != 0) {
            this.f11851b = i9;
            this.f11853d = 0;
        } else {
            this.f11851b = this.f11850a.mo13354B();
        }
        int i10 = this.f11851b;
        if (i10 == 0 || i10 == this.f11852c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.m13884a(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: B */
    public void mo13274B(List<String> list) throws InvalidProtocolBufferException.a {
        m13417U(list, false);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: C */
    public void mo13275C(List<String> list) throws InvalidProtocolBufferException.a {
        m13417U(list, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: D */
    public ByteString mo13276D() throws InvalidProtocolBufferException.a {
        m13419W(2);
        return this.f11850a.mo13364n();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: E */
    public void mo13277E(List<Float> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof FloatArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 2) {
                int iMo13355C = this.f11850a.mo13355C();
                m13420X(iMo13355C);
                int iMo13359d = this.f11850a.mo13359d() + iMo13355C;
                do {
                    list.add(Float.valueOf(this.f11850a.mo13369s()));
                } while (this.f11850a.mo13359d() < iMo13359d);
                return;
            }
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12993e();
            }
            do {
                list.add(Float.valueOf(this.f11850a.mo13369s()));
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B = this.f11850a.mo13354B();
                }
            } while (iMo13354B == this.f11851b);
            this.f11853d = iMo13354B;
            return;
        }
        FloatArrayList floatArrayList = (FloatArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 2) {
            int iMo13355C2 = this.f11850a.mo13355C();
            m13420X(iMo13355C2);
            int iMo13359d2 = this.f11850a.mo13359d() + iMo13355C2;
            do {
                floatArrayList.m13892d(this.f11850a.mo13369s());
            } while (this.f11850a.mo13359d() < iMo13359d2);
            return;
        }
        if (iM13885b2 != 5) {
            throw InvalidProtocolBufferException.m12993e();
        }
        do {
            floatArrayList.m13892d(this.f11850a.mo13369s());
            if (this.f11850a.mo13360e()) {
                return;
            } else {
                iMo13354B2 = this.f11850a.mo13354B();
            }
        } while (iMo13354B2 == this.f11851b);
        this.f11853d = iMo13354B2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: F */
    public int mo13278F() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13370t();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: G */
    public boolean mo13279G() {
        int i9;
        if (this.f11850a.mo13360e() || (i9 = this.f11851b) == this.f11852c) {
            return false;
        }
        return this.f11850a.mo13357E(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: H */
    public int mo13280H() throws InvalidProtocolBufferException.a {
        m13419W(5);
        return this.f11850a.mo13372v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: I */
    public void mo13281I(List<ByteString> list) throws InvalidProtocolBufferException.a {
        int iMo13354B;
        if (WireFormat.m13885b(this.f11851b) != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        do {
            list.add(mo13276D());
            if (this.f11850a.mo13360e()) {
                return;
            } else {
                iMo13354B = this.f11850a.mo13354B();
            }
        } while (iMo13354B == this.f11851b);
        this.f11853d = iMo13354B;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: J */
    public <K, V> void mo13282J(Map<K, V> map, MapEntryLite.a<K, V> aVar, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m13419W(2);
        this.f11850a.mo13362l(this.f11850a.mo13355C());
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: K */
    public void mo13283K(List<Double> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof DoubleArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 1) {
                do {
                    list.add(Double.valueOf(this.f11850a.mo13365o()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13355C = this.f11850a.mo13355C();
            m13421Y(iMo13355C);
            int iMo13359d = this.f11850a.mo13359d() + iMo13355C;
            do {
                list.add(Double.valueOf(this.f11850a.mo13365o()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            return;
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 1) {
            do {
                doubleArrayList.m13656d(this.f11850a.mo13365o());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13355C2 = this.f11850a.mo13355C();
        m13421Y(iMo13355C2);
        int iMo13359d2 = this.f11850a.mo13359d() + iMo13355C2;
        do {
            doubleArrayList.m13656d(this.f11850a.mo13365o());
        } while (this.f11850a.mo13359d() < iMo13359d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    @Deprecated
    /* JADX INFO: renamed from: L */
    public <T> void mo13284L(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        int iMo13354B;
        if (WireFormat.m13885b(this.f11851b) != 3) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int i9 = this.f11851b;
        do {
            list.add(m13415S(schema, extensionRegistryLite));
            if (this.f11850a.mo13360e() || this.f11853d != 0) {
                return;
            } else {
                iMo13354B = this.f11850a.mo13354B();
            }
        } while (iMo13354B == i9);
        this.f11853d = iMo13354B;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: M */
    public long mo13285M() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13371u();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: N */
    public String mo13286N() throws InvalidProtocolBufferException.a {
        m13419W(2);
        return this.f11850a.mo13353A();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: O */
    public void mo13287O(List<Long> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof LongArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 1) {
                do {
                    list.add(Long.valueOf(this.f11850a.mo13368r()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13355C = this.f11850a.mo13355C();
            m13421Y(iMo13355C);
            int iMo13359d = this.f11850a.mo13359d() + iMo13355C;
            do {
                list.add(Long.valueOf(this.f11850a.mo13368r()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 1) {
            do {
                longArrayList.m13034e(this.f11850a.mo13368r());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13355C2 = this.f11850a.mo13355C();
        m13421Y(iMo13355C2);
        int iMo13359d2 = this.f11850a.mo13359d() + iMo13355C2;
        do {
            longArrayList.m13034e(this.f11850a.mo13368r());
        } while (this.f11850a.mo13359d() < iMo13359d2);
    }

    /* JADX INFO: renamed from: Q */
    public final <T> void m13413Q(T t9, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) {
        int i9 = this.f11852c;
        this.f11852c = WireFormat.m13886c(WireFormat.m13884a(this.f11851b), 4);
        try {
            schema.mo13143f(t9, this, extensionRegistryLite);
            if (this.f11851b != this.f11852c) {
                throw InvalidProtocolBufferException.m12996h();
            }
            this.f11852c = i9;
        } catch (Throwable th) {
            this.f11852c = i9;
            throw th;
        }
    }

    /* JADX INFO: renamed from: R */
    public final <T> void m13414R(T t9, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iMo13355C = this.f11850a.mo13355C();
        CodedInputStream codedInputStream = this.f11850a;
        if (codedInputStream.f11828a >= codedInputStream.f11829b) {
            throw InvalidProtocolBufferException.m12997i();
        }
        int iMo13362l = codedInputStream.mo13362l(iMo13355C);
        this.f11850a.f11828a++;
        schema.mo13143f(t9, this, extensionRegistryLite);
        this.f11850a.mo13358a(0);
        CodedInputStream codedInputStream2 = this.f11850a;
        codedInputStream2.f11828a--;
        codedInputStream2.mo13361k(iMo13362l);
    }

    /* JADX INFO: renamed from: S */
    public final <T> T m13415S(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) {
        T tMo13149i = schema.mo13149i();
        m13413Q(tMo13149i, schema, extensionRegistryLite);
        schema.mo13138b(tMo13149i);
        return tMo13149i;
    }

    /* JADX INFO: renamed from: T */
    public final <T> T m13416T(Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        T tMo13149i = schema.mo13149i();
        m13414R(tMo13149i, schema, extensionRegistryLite);
        schema.mo13138b(tMo13149i);
        return tMo13149i;
    }

    /* JADX INFO: renamed from: U */
    public void m13417U(List<String> list, boolean z9) throws InvalidProtocolBufferException.a {
        int iMo13354B;
        int iMo13354B2;
        if (WireFormat.m13885b(this.f11851b) != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        if (!(list instanceof LazyStringList) || z9) {
            do {
                list.add(z9 ? mo13286N() : mo13312y());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B = this.f11850a.mo13354B();
                }
            } while (iMo13354B == this.f11851b);
            this.f11853d = iMo13354B;
            return;
        }
        LazyStringList lazyStringList = (LazyStringList) list;
        do {
            lazyStringList.mo13020v0(mo13276D());
            if (this.f11850a.mo13360e()) {
                return;
            } else {
                iMo13354B2 = this.f11850a.mo13354B();
            }
        } while (iMo13354B2 == this.f11851b);
        this.f11853d = iMo13354B2;
    }

    /* JADX INFO: renamed from: V */
    public final void m13418V(int i9) throws InvalidProtocolBufferException {
        if (this.f11850a.mo13359d() != i9) {
            throw InvalidProtocolBufferException.m12999m();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m13419W(int i9) throws InvalidProtocolBufferException.a {
        if (WireFormat.m13885b(this.f11851b) != i9) {
            throw InvalidProtocolBufferException.m12993e();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m13420X(int i9) throws InvalidProtocolBufferException {
        if ((i9 & 3) != 0) {
            throw InvalidProtocolBufferException.m12996h();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m13421Y(int i9) throws InvalidProtocolBufferException {
        if ((i9 & 7) != 0) {
            throw InvalidProtocolBufferException.m12996h();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: a */
    public void mo13288a(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof IntArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Integer.valueOf(this.f11850a.mo13374x()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Integer.valueOf(this.f11850a.mo13374x()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                intArrayList.m13957d(this.f11850a.mo13374x());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            intArrayList.m13957d(this.f11850a.mo13374x());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: b */
    public <T> void mo13289b(T t9, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        m13419W(2);
        m13414R(t9, schema, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: c */
    public long mo13290c() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13356D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: d */
    public long mo13291d() throws InvalidProtocolBufferException.a {
        m13419W(1);
        return this.f11850a.mo13368r();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: e */
    public void mo13292e(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof IntArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 2) {
                int iMo13355C = this.f11850a.mo13355C();
                m13420X(iMo13355C);
                int iMo13359d = this.f11850a.mo13359d() + iMo13355C;
                do {
                    list.add(Integer.valueOf(this.f11850a.mo13372v()));
                } while (this.f11850a.mo13359d() < iMo13359d);
                return;
            }
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12993e();
            }
            do {
                list.add(Integer.valueOf(this.f11850a.mo13372v()));
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B = this.f11850a.mo13354B();
                }
            } while (iMo13354B == this.f11851b);
            this.f11853d = iMo13354B;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 2) {
            int iMo13355C2 = this.f11850a.mo13355C();
            m13420X(iMo13355C2);
            int iMo13359d2 = this.f11850a.mo13359d() + iMo13355C2;
            do {
                intArrayList.m13957d(this.f11850a.mo13372v());
            } while (this.f11850a.mo13359d() < iMo13359d2);
            return;
        }
        if (iM13885b2 != 5) {
            throw InvalidProtocolBufferException.m12993e();
        }
        do {
            intArrayList.m13957d(this.f11850a.mo13372v());
            if (this.f11850a.mo13360e()) {
                return;
            } else {
                iMo13354B2 = this.f11850a.mo13354B();
            }
        } while (iMo13354B2 == this.f11851b);
        this.f11853d = iMo13354B2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: f */
    public void mo13293f(List<Long> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof LongArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Long.valueOf(this.f11850a.mo13375y()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Long.valueOf(this.f11850a.mo13375y()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                longArrayList.m13034e(this.f11850a.mo13375y());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            longArrayList.m13034e(this.f11850a.mo13375y());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: g */
    public void mo13294g(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof IntArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Integer.valueOf(this.f11850a.mo13355C()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Integer.valueOf(this.f11850a.mo13355C()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                intArrayList.m13957d(this.f11850a.mo13355C());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            intArrayList.m13957d(this.f11850a.mo13355C());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public int getTag() {
        return this.f11851b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: h */
    public <T> void mo13295h(List<T> list, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        int iMo13354B;
        if (WireFormat.m13885b(this.f11851b) != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int i9 = this.f11851b;
        do {
            list.add(m13416T(schema, extensionRegistryLite));
            if (this.f11850a.mo13360e() || this.f11853d != 0) {
                return;
            } else {
                iMo13354B = this.f11850a.mo13354B();
            }
        } while (iMo13354B == i9);
        this.f11853d = iMo13354B;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: i */
    public int mo13296i() throws InvalidProtocolBufferException.a {
        m13419W(5);
        return this.f11850a.mo13367q();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: j */
    public boolean mo13297j() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13363m();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: k */
    public <T> void mo13298k(T t9, Schema<T> schema, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m13419W(3);
        m13413Q(t9, schema, extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: l */
    public long mo13299l() throws InvalidProtocolBufferException.a {
        m13419W(1);
        return this.f11850a.mo13373w();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: m */
    public void mo13300m(List<Long> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof LongArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Long.valueOf(this.f11850a.mo13356D()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Long.valueOf(this.f11850a.mo13356D()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                longArrayList.m13034e(this.f11850a.mo13356D());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            longArrayList.m13034e(this.f11850a.mo13356D());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: n */
    public int mo13301n() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13355C();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: o */
    public void mo13302o(List<Long> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof LongArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Long.valueOf(this.f11850a.mo13371u()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Long.valueOf(this.f11850a.mo13371u()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                longArrayList.m13034e(this.f11850a.mo13371u());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            longArrayList.m13034e(this.f11850a.mo13371u());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: p */
    public void mo13303p(List<Long> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof LongArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 1) {
                do {
                    list.add(Long.valueOf(this.f11850a.mo13373w()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13355C = this.f11850a.mo13355C();
            m13421Y(iMo13355C);
            int iMo13359d = this.f11850a.mo13359d() + iMo13355C;
            do {
                list.add(Long.valueOf(this.f11850a.mo13373w()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            return;
        }
        LongArrayList longArrayList = (LongArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 1) {
            do {
                longArrayList.m13034e(this.f11850a.mo13373w());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13355C2 = this.f11850a.mo13355C();
        m13421Y(iMo13355C2);
        int iMo13359d2 = this.f11850a.mo13359d() + iMo13355C2;
        do {
            longArrayList.m13034e(this.f11850a.mo13373w());
        } while (this.f11850a.mo13359d() < iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: q */
    public void mo13304q(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof IntArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Integer.valueOf(this.f11850a.mo13370t()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Integer.valueOf(this.f11850a.mo13370t()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                intArrayList.m13957d(this.f11850a.mo13370t());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            intArrayList.m13957d(this.f11850a.mo13370t());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: r */
    public void mo13305r(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof IntArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Integer.valueOf(this.f11850a.mo13366p()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Integer.valueOf(this.f11850a.mo13366p()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                intArrayList.m13957d(this.f11850a.mo13366p());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            intArrayList.m13957d(this.f11850a.mo13366p());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public double readDouble() throws InvalidProtocolBufferException.a {
        m13419W(1);
        return this.f11850a.mo13365o();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    public float readFloat() throws InvalidProtocolBufferException.a {
        m13419W(5);
        return this.f11850a.mo13369s();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: s */
    public int mo13306s() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13366p();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: t */
    public void mo13307t(List<Integer> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof IntArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 2) {
                int iMo13355C = this.f11850a.mo13355C();
                m13420X(iMo13355C);
                int iMo13359d = this.f11850a.mo13359d() + iMo13355C;
                do {
                    list.add(Integer.valueOf(this.f11850a.mo13367q()));
                } while (this.f11850a.mo13359d() < iMo13359d);
                return;
            }
            if (iM13885b != 5) {
                throw InvalidProtocolBufferException.m12993e();
            }
            do {
                list.add(Integer.valueOf(this.f11850a.mo13367q()));
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B = this.f11850a.mo13354B();
                }
            } while (iMo13354B == this.f11851b);
            this.f11853d = iMo13354B;
            return;
        }
        IntArrayList intArrayList = (IntArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 2) {
            int iMo13355C2 = this.f11850a.mo13355C();
            m13420X(iMo13355C2);
            int iMo13359d2 = this.f11850a.mo13359d() + iMo13355C2;
            do {
                intArrayList.m13957d(this.f11850a.mo13367q());
            } while (this.f11850a.mo13359d() < iMo13359d2);
            return;
        }
        if (iM13885b2 != 5) {
            throw InvalidProtocolBufferException.m12993e();
        }
        do {
            intArrayList.m13957d(this.f11850a.mo13367q());
            if (this.f11850a.mo13360e()) {
                return;
            } else {
                iMo13354B2 = this.f11850a.mo13354B();
            }
        } while (iMo13354B2 == this.f11851b);
        this.f11853d = iMo13354B2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: u */
    public int mo13308u() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13374x();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: v */
    public long mo13309v() throws InvalidProtocolBufferException.a {
        m13419W(0);
        return this.f11850a.mo13375y();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    @Deprecated
    /* JADX INFO: renamed from: w */
    public <T> T mo13310w(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m13419W(3);
        return (T) m13415S(Protobuf.m13207a().m13209c(cls), extensionRegistryLite);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: x */
    public void mo13311x(List<Boolean> list) throws InvalidProtocolBufferException {
        int iMo13354B;
        int iMo13354B2;
        if (!(list instanceof BooleanArrayList)) {
            int iM13885b = WireFormat.m13885b(this.f11851b);
            if (iM13885b == 0) {
                do {
                    list.add(Boolean.valueOf(this.f11850a.mo13363m()));
                    if (this.f11850a.mo13360e()) {
                        return;
                    } else {
                        iMo13354B = this.f11850a.mo13354B();
                    }
                } while (iMo13354B == this.f11851b);
                this.f11853d = iMo13354B;
                return;
            }
            if (iM13885b != 2) {
                throw InvalidProtocolBufferException.m12993e();
            }
            int iMo13359d = this.f11850a.mo13359d() + this.f11850a.mo13355C();
            do {
                list.add(Boolean.valueOf(this.f11850a.mo13363m()));
            } while (this.f11850a.mo13359d() < iMo13359d);
            m13418V(iMo13359d);
            return;
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) list;
        int iM13885b2 = WireFormat.m13885b(this.f11851b);
        if (iM13885b2 == 0) {
            do {
                booleanArrayList.m13261e(this.f11850a.mo13363m());
                if (this.f11850a.mo13360e()) {
                    return;
                } else {
                    iMo13354B2 = this.f11850a.mo13354B();
                }
            } while (iMo13354B2 == this.f11851b);
            this.f11853d = iMo13354B2;
            return;
        }
        if (iM13885b2 != 2) {
            throw InvalidProtocolBufferException.m12993e();
        }
        int iMo13359d2 = this.f11850a.mo13359d() + this.f11850a.mo13355C();
        do {
            booleanArrayList.m13261e(this.f11850a.mo13363m());
        } while (this.f11850a.mo13359d() < iMo13359d2);
        m13418V(iMo13359d2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: y */
    public String mo13312y() throws InvalidProtocolBufferException.a {
        m13419W(2);
        return this.f11850a.mo13376z();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Reader
    /* JADX INFO: renamed from: z */
    public <T> T mo13313z(Class<T> cls, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.a {
        m13419W(2);
        return (T) m13416T(Protobuf.m13207a().m13209c(cls), extensionRegistryLite);
    }
}
