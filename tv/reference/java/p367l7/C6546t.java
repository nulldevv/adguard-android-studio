package p367l7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p437s7.AbstractMessageLite2;
import p437s7.AbstractParser2;
import p437s7.ByteString4;
import p437s7.CodedInputStream2;
import p437s7.CodedOutputStream2;
import p437s7.ExtensionRegistryLite2;
import p437s7.GeneratedMessageLite2;
import p437s7.InvalidProtocolBufferException2;
import p437s7.MessageLiteOrBuilder2;
import p437s7.Parser9;

/* JADX INFO: renamed from: l7.t */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C6546t extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

    /* JADX INFO: renamed from: o */
    public static final C6546t f17987o;

    /* JADX INFO: renamed from: p */
    public static Parser9<C6546t> f17988p = new a();

    /* JADX INFO: renamed from: i */
    public final ByteString4 f17989i;

    /* JADX INFO: renamed from: j */
    public int f17990j;

    /* JADX INFO: renamed from: k */
    public List<C6543q> f17991k;

    /* JADX INFO: renamed from: l */
    public int f17992l;

    /* JADX INFO: renamed from: m */
    public byte f17993m;

    /* JADX INFO: renamed from: n */
    public int f17994n;

    /* JADX INFO: renamed from: l7.t$a */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static class a extends AbstractParser2<C6546t> {
        @Override // p437s7.Parser9
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public C6546t mo20071b(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
            return new C6546t(codedInputStream2, extensionRegistryLite2);
        }
    }

    static {
        C6546t c6546t = new C6546t(true);
        f17987o = c6546t;
        c6546t.m21000C();
    }

    /* JADX INFO: renamed from: C */
    private void m21000C() {
        this.f17991k = Collections.emptyList();
        this.f17992l = -1;
    }

    /* JADX INFO: renamed from: D */
    public static b m21001D() {
        return b.m21018r();
    }

    /* JADX INFO: renamed from: E */
    public static b m21002E(C6546t c6546t) {
        return m21001D().mo20094l(c6546t);
    }

    /* JADX INFO: renamed from: w */
    public static C6546t m21008w() {
        return f17987o;
    }

    /* JADX INFO: renamed from: A */
    public List<C6543q> m21009A() {
        return this.f17991k;
    }

    /* JADX INFO: renamed from: B */
    public boolean m21010B() {
        return (this.f17990j & 1) == 1;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo20065d() {
        return m21001D();
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b mo20063b() {
        return m21002E(this);
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: c */
    public int mo20064c() {
        int i9 = this.f17994n;
        if (i9 != -1) {
            return i9;
        }
        int iM24030o = 0;
        for (int i10 = 0; i10 < this.f17991k.size(); i10++) {
            iM24030o += CodedOutputStream2.m24034s(1, this.f17991k.get(i10));
        }
        if ((this.f17990j & 1) == 1) {
            iM24030o += CodedOutputStream2.m24030o(2, this.f17992l);
        }
        int size = iM24030o + this.f17989i.size();
        this.f17994n = size;
        return size;
    }

    @Override // p437s7.GeneratedMessageLite2, p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<C6546t> mo20066e() {
        return f17988p;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: f */
    public void mo20067f(CodedOutputStream2 codedOutputStream2) throws IOException {
        mo20064c();
        for (int i9 = 0; i9 < this.f17991k.size(); i9++) {
            codedOutputStream2.m24062d0(1, this.f17991k.get(i9));
        }
        if ((this.f17990j & 1) == 1) {
            codedOutputStream2.m24059a0(2, this.f17992l);
        }
        codedOutputStream2.m24067i0(this.f17989i);
    }

    @Override // p437s7.MessageLiteOrBuilder2
    public final boolean isInitialized() {
        byte b9 = this.f17993m;
        if (b9 == 1) {
            return true;
        }
        if (b9 == 0) {
            return false;
        }
        for (int i9 = 0; i9 < m21015z(); i9++) {
            if (!m21014y(i9).isInitialized()) {
                this.f17993m = (byte) 0;
                return false;
            }
        }
        this.f17993m = (byte) 1;
        return true;
    }

    /* JADX INFO: renamed from: x */
    public int m21013x() {
        return this.f17992l;
    }

    /* JADX INFO: renamed from: y */
    public C6543q m21014y(int i9) {
        return this.f17991k.get(i9);
    }

    /* JADX INFO: renamed from: z */
    public int m21015z() {
        return this.f17991k.size();
    }

    public C6546t(GeneratedMessageLite2.b bVar) {
        super(bVar);
        this.f17993m = (byte) -1;
        this.f17994n = -1;
        this.f17989i = bVar.m24126k();
    }

    public C6546t(boolean z9) {
        this.f17993m = (byte) -1;
        this.f17994n = -1;
        this.f17989i = ByteString4.f20256e;
    }

    public C6546t(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) {
        this.f17993m = (byte) -1;
        this.f17994n = -1;
        m21000C();
        ByteString4.b bVarM23941r = ByteString4.m23941r();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(bVarM23941r, 1);
        boolean z9 = false;
        boolean z10 = false;
        while (!z9) {
            try {
                try {
                    int iM23975K = codedInputStream2.m23975K();
                    if (iM23975K != 0) {
                        if (iM23975K == 10) {
                            if (!(z10 & true)) {
                                this.f17991k = new ArrayList();
                                z10 = true;
                            }
                            this.f17991k.add((C6543q) codedInputStream2.m24001u(C6543q.f17893C, extensionRegistryLite2));
                        } else if (iM23975K != 16) {
                            if (!mo24125p(codedInputStream2, codedOutputStream2M24015J, extensionRegistryLite2, iM23975K)) {
                            }
                        } else {
                            this.f17990j |= 1;
                            this.f17992l = codedInputStream2.m23999s();
                        }
                    }
                    z9 = true;
                } catch (Throwable th) {
                    if (z10 & true) {
                        this.f17991k = Collections.unmodifiableList(this.f17991k);
                    }
                    try {
                        codedOutputStream2M24015J.m24042I();
                    } catch (IOException unused) {
                    } finally {
                        this.f17989i = bVarM23941r.m23960u();
                    }
                    mo24124l();
                    throw th;
                }
            } catch (InvalidProtocolBufferException2 e9) {
                throw e9.m24162i(this);
            } catch (IOException e10) {
                throw new InvalidProtocolBufferException2(e10.getMessage()).m24162i(this);
            }
        }
        if (z10 & true) {
            this.f17991k = Collections.unmodifiableList(this.f17991k);
        }
        try {
            codedOutputStream2M24015J.m24042I();
        } catch (IOException unused2) {
        } finally {
            this.f17989i = bVarM23941r.m23960u();
        }
        mo24124l();
    }

    /* JADX INFO: renamed from: l7.t$b */
    /* JADX INFO: compiled from: ProtoBuf.java */
    public static final class b extends GeneratedMessageLite2.b<C6546t, b> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public int f17995i;

        /* JADX INFO: renamed from: j */
        public List<C6543q> f17996j = Collections.emptyList();

        /* JADX INFO: renamed from: k */
        public int f17997k = -1;

        public b() {
            m21019t();
        }

        /* JADX INFO: renamed from: r */
        public static b m21018r() {
            return new b();
        }

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public C6546t build() {
            C6546t c6546tM21021p = m21021p();
            if (c6546tM21021p.isInitialized()) {
                return c6546tM21021p;
            }
            throw AbstractMessageLite2.a.m23919i(c6546tM21021p);
        }

        /* JADX INFO: renamed from: p */
        public C6546t m21021p() {
            C6546t c6546t = new C6546t(this);
            int i9 = this.f17995i;
            if ((i9 & 1) == 1) {
                this.f17996j = Collections.unmodifiableList(this.f17996j);
                this.f17995i &= -2;
            }
            c6546t.f17991k = this.f17996j;
            int i10 = (i9 & 2) != 2 ? 0 : 1;
            c6546t.f17992l = this.f17997k;
            c6546t.f17990j = i10;
            return c6546t;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public b mo20091g() {
            return m21018r().mo20094l(m21021p());
        }

        /* JADX INFO: renamed from: s */
        public final void m21023s() {
            if ((this.f17995i & 1) != 1) {
                this.f17996j = new ArrayList(this.f17996j);
                this.f17995i |= 1;
            }
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo20094l(C6546t c6546t) {
            if (c6546t == C6546t.m21008w()) {
                return this;
            }
            if (!c6546t.f17991k.isEmpty()) {
                if (this.f17996j.isEmpty()) {
                    this.f17996j = c6546t.f17991k;
                    this.f17995i &= -2;
                } else {
                    m21023s();
                    this.f17996j.addAll(c6546t.f17991k);
                }
            }
            if (c6546t.m21010B()) {
                m21026w(c6546t.m21013x());
            }
            m24127m(m24126k().m23943b(c6546t.f17989i));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2) throws Throwable {
            C6546t c6546t = null;
            try {
                try {
                    C6546t c6546tMo20071b = C6546t.f17988p.mo20071b(codedInputStream2, extensionRegistryLite2);
                    if (c6546tMo20071b != null) {
                        mo20094l(c6546tMo20071b);
                    }
                    return this;
                } catch (InvalidProtocolBufferException2 e9) {
                    C6546t c6546t2 = (C6546t) e9.m24161a();
                    try {
                        throw e9;
                    } catch (Throwable th) {
                        th = th;
                        c6546t = c6546t2;
                        if (c6546t != null) {
                            mo20094l(c6546t);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6546t != null) {
                    mo20094l(c6546t);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: w */
        public b m21026w(int i9) {
            this.f17995i |= 2;
            this.f17997k = i9;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m21019t() {
        }
    }
}
