package p437s7;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: s7.i, reason: use source file name */
/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GeneratedMessageLite2 extends AbstractMessageLite2 implements Serializable {

    /* JADX INFO: renamed from: s7.i$a */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20291a;

        static {
            int[] iArr = new int[WireFormat2.c.values().length];
            f20291a = iArr;
            try {
                iArr[WireFormat2.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20291a[WireFormat2.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: s7.i$b */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends GeneratedMessageLite2, BuilderType extends b> extends AbstractMessageLite2.a<BuilderType> {

        /* JADX INFO: renamed from: e */
        public ByteString4 f20292e = ByteString4.f20256e;

        @Override // p437s7.AbstractMessageLite2.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType mo20091g() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: k */
        public final ByteString4 m24126k() {
            return this.f20292e;
        }

        /* JADX INFO: renamed from: l */
        public abstract BuilderType mo20094l(MessageType messagetype);

        /* JADX INFO: renamed from: m */
        public final BuilderType m24127m(ByteString4 byteString4) {
            this.f20292e = byteString4;
            return this;
        }
    }

    /* JADX INFO: renamed from: s7.i$c */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public FieldSet2<e> f20293i = FieldSet2.m24092g();

        /* JADX INFO: renamed from: j */
        public boolean f20294j;

        /* JADX INFO: renamed from: o */
        public final FieldSet2<e> m24129o() {
            this.f20293i.m24111q();
            this.f20294j = false;
            return this.f20293i;
        }

        @Override // p437s7.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public BuilderType mo20091g() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: q */
        public final void m24130q() {
            if (this.f20294j) {
                return;
            }
            this.f20293i = this.f20293i.clone();
            this.f20294j = true;
        }

        /* JADX INFO: renamed from: r */
        public final void m24131r(MessageType messagetype) {
            m24130q();
            this.f20293i.m24112r(messagetype.f20295i);
        }
    }

    /* JADX INFO: renamed from: s7.i$e */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static final class e implements FieldSet2.b<e> {

        /* JADX INFO: renamed from: e */
        public final Internal3.b<?> f20300e;

        /* JADX INFO: renamed from: i */
        public final int f20301i;

        /* JADX INFO: renamed from: j */
        public final WireFormat2.b f20302j;

        /* JADX INFO: renamed from: k */
        public final boolean f20303k;

        /* JADX INFO: renamed from: l */
        public final boolean f20304l;

        public e(Internal3.b<?> bVar, int i9, WireFormat2.b bVar2, boolean z9, boolean z10) {
            this.f20300e = bVar;
            this.f20301i = i9;
            this.f20302j = bVar2;
            this.f20303k = z9;
            this.f20304l = z10;
        }

        @Override // p437s7.FieldSet2.b
        /* JADX INFO: renamed from: a */
        public WireFormat2.b mo24115a() {
            return this.f20302j;
        }

        @Override // p437s7.FieldSet2.b
        /* JADX INFO: renamed from: b */
        public WireFormat2.c mo24116b() {
            return this.f20302j.getJavaType();
        }

        @Override // p437s7.FieldSet2.b
        /* JADX INFO: renamed from: c */
        public MessageLite2.a mo24117c(MessageLite2.a aVar, MessageLite2 messageLite2) {
            return ((b) aVar).mo20094l((GeneratedMessageLite2) messageLite2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f20301i - eVar.f20301i;
        }

        /* JADX INFO: renamed from: e */
        public Internal3.b<?> m24143e() {
            return this.f20300e;
        }

        @Override // p437s7.FieldSet2.b
        public int getNumber() {
            return this.f20301i;
        }

        @Override // p437s7.FieldSet2.b
        public boolean isPacked() {
            return this.f20304l;
        }

        @Override // p437s7.FieldSet2.b
        public boolean isRepeated() {
            return this.f20303k;
        }
    }

    /* JADX INFO: renamed from: s7.i$f */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class f<ContainingType extends MessageLite2, Type> {

        /* JADX INFO: renamed from: a */
        public final ContainingType f20305a;

        /* JADX INFO: renamed from: b */
        public final Type f20306b;

        /* JADX INFO: renamed from: c */
        public final MessageLite2 f20307c;

        /* JADX INFO: renamed from: d */
        public final e f20308d;

        /* JADX INFO: renamed from: e */
        public final Class f20309e;

        /* JADX INFO: renamed from: f */
        public final Method f20310f;

        public f(ContainingType containingtype, Type type, MessageLite2 messageLite2, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.mo24115a() == WireFormat2.b.MESSAGE && messageLite2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f20305a = containingtype;
            this.f20306b = type;
            this.f20307c = messageLite2;
            this.f20308d = eVar;
            this.f20309e = cls;
            if (Internal3.a.class.isAssignableFrom(cls)) {
                this.f20310f = GeneratedMessageLite2.m24119j(cls, CoreConstants.VALUE_OF, Integer.TYPE);
            } else {
                this.f20310f = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public Object m24144a(Object obj) {
            if (!this.f20308d.isRepeated()) {
                return m24148e(obj);
            }
            if (this.f20308d.mo24116b() != WireFormat2.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(m24148e(it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public ContainingType m24145b() {
            return this.f20305a;
        }

        /* JADX INFO: renamed from: c */
        public MessageLite2 m24146c() {
            return this.f20307c;
        }

        /* JADX INFO: renamed from: d */
        public int m24147d() {
            return this.f20308d.getNumber();
        }

        /* JADX INFO: renamed from: e */
        public Object m24148e(Object obj) {
            return this.f20308d.mo24116b() == WireFormat2.c.ENUM ? GeneratedMessageLite2.m24120k(this.f20310f, null, (Integer) obj) : obj;
        }

        /* JADX INFO: renamed from: f */
        public Object m24149f(Object obj) {
            return this.f20308d.mo24116b() == WireFormat2.c.ENUM ? Integer.valueOf(((Internal3.a) obj).getNumber()) : obj;
        }
    }

    public GeneratedMessageLite2() {
    }

    /* JADX INFO: renamed from: j */
    public static Method m24119j(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e9) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb.append("Generated message class \"");
            sb.append(name);
            sb.append("\" missing method \"");
            sb.append(strValueOf);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e9);
        }
    }

    /* JADX INFO: renamed from: k */
    public static Object m24120k(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: m */
    public static <ContainingType extends MessageLite2, Type> f<ContainingType, Type> m24121m(ContainingType containingtype, MessageLite2 messageLite2, Internal3.b<?> bVar, int i9, WireFormat2.b bVar2, boolean z9, Class cls) {
        return new f<>(containingtype, Collections.emptyList(), messageLite2, new e(bVar, i9, bVar2, true, z9), cls);
    }

    /* JADX INFO: renamed from: o */
    public static <ContainingType extends MessageLite2, Type> f<ContainingType, Type> m24122o(ContainingType containingtype, Type type, MessageLite2 messageLite2, Internal3.b<?> bVar, int i9, WireFormat2.b bVar2, Class cls) {
        return new f<>(containingtype, type, messageLite2, new e(bVar, i9, bVar2, false, false), cls);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    /* JADX INFO: renamed from: q */
    public static <MessageType extends MessageLite2> boolean m24123q(FieldSet2<e> fieldSet2, MessageType messagetype, CodedInputStream2 codedInputStream2, CodedOutputStream2 codedOutputStream2, ExtensionRegistryLite2 extensionRegistryLite2, int i9) throws InvalidProtocolBufferException2 {
        boolean z9;
        boolean z10;
        Object objBuild;
        MessageLite2 messageLite2;
        int iM24242b = WireFormat2.m24242b(i9);
        f fVarM24088b = extensionRegistryLite2.m24088b(messagetype, WireFormat2.m24241a(i9));
        if (fVarM24088b == null) {
            z10 = true;
            z9 = false;
        } else if (iM24242b == FieldSet2.m24093l(fVarM24088b.f20308d.mo24115a(), false)) {
            z10 = false;
            z9 = false;
        } else {
            e eVar = fVarM24088b.f20308d;
            if (eVar.f20303k && eVar.f20302j.isPackable() && iM24242b == FieldSet2.m24093l(fVarM24088b.f20308d.mo24115a(), true)) {
                z9 = true;
                z10 = false;
            } else {
                z10 = true;
                z9 = false;
            }
        }
        if (z10) {
            return codedInputStream2.m23980P(i9, codedOutputStream2);
        }
        if (z9) {
            int iM23990j = codedInputStream2.m23990j(codedInputStream2.m23966A());
            if (fVarM24088b.f20308d.mo24115a() == WireFormat2.b.ENUM) {
                while (codedInputStream2.m23987e() > 0) {
                    Internal3.a aVarMo20166a = fVarM24088b.f20308d.m24143e().mo20166a(codedInputStream2.m23994n());
                    if (aVarMo20166a == null) {
                        return true;
                    }
                    fieldSet2.m24100a(fVarM24088b.f20308d, fVarM24088b.m24149f(aVarMo20166a));
                }
            } else {
                while (codedInputStream2.m23987e() > 0) {
                    fieldSet2.m24100a(fVarM24088b.f20308d, FieldSet2.m24095u(codedInputStream2, fVarM24088b.f20308d.mo24115a(), false));
                }
            }
            codedInputStream2.m23989i(iM23990j);
        } else {
            int i10 = a.f20291a[fVarM24088b.f20308d.mo24116b().ordinal()];
            if (i10 == 1) {
                MessageLite2.a aVarMo20063b = (fVarM24088b.f20308d.isRepeated() || (messageLite2 = (MessageLite2) fieldSet2.m24103h(fVarM24088b.f20308d)) == null) ? null : messageLite2.mo20063b();
                if (aVarMo20063b == null) {
                    aVarMo20063b = fVarM24088b.m24146c().mo20065d();
                }
                if (fVarM24088b.f20308d.mo24115a() == WireFormat2.b.GROUP) {
                    codedInputStream2.m23998r(fVarM24088b.m24147d(), aVarMo20063b, extensionRegistryLite2);
                } else {
                    codedInputStream2.m24002v(aVarMo20063b, extensionRegistryLite2);
                }
                objBuild = aVarMo20063b.build();
            } else if (i10 != 2) {
                objBuild = FieldSet2.m24095u(codedInputStream2, fVarM24088b.f20308d.mo24115a(), false);
            } else {
                int iM23994n = codedInputStream2.m23994n();
                Internal3.a aVarMo20166a2 = fVarM24088b.f20308d.m24143e().mo20166a(iM23994n);
                if (aVarMo20166a2 == null) {
                    codedOutputStream2.m24073o0(i9);
                    codedOutputStream2.m24083y0(iM23994n);
                    return true;
                }
                objBuild = aVarMo20166a2;
            }
            if (fVarM24088b.f20308d.isRepeated()) {
                fieldSet2.m24100a(fVarM24088b.f20308d, fVarM24088b.m24149f(objBuild));
            } else {
                fieldSet2.m24114v(fVarM24088b.f20308d, fVarM24088b.m24149f(objBuild));
            }
        }
        return true;
    }

    @Override // p437s7.MessageLite2
    /* JADX INFO: renamed from: e */
    public Parser9<? extends MessageLite2> mo20066e() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    /* JADX INFO: renamed from: p */
    public boolean mo24125p(CodedInputStream2 codedInputStream2, CodedOutputStream2 codedOutputStream2, ExtensionRegistryLite2 extensionRegistryLite2, int i9) {
        return codedInputStream2.m23980P(i9, codedOutputStream2);
    }

    /* JADX INFO: renamed from: s7.i$d */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends d<MessageType>> extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public final FieldSet2<e> f20295i;

        /* JADX INFO: renamed from: s7.i$d$a */
        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        public class a {

            /* JADX INFO: renamed from: a */
            public final Iterator<Map.Entry<e, Object>> f20296a;

            /* JADX INFO: renamed from: b */
            public Map.Entry<e, Object> f20297b;

            /* JADX INFO: renamed from: c */
            public final boolean f20298c;

            public /* synthetic */ a(d dVar, boolean z9, a aVar) {
                this(z9);
            }

            /* JADX INFO: renamed from: a */
            public void m24141a(int i9, CodedOutputStream2 codedOutputStream2) {
                while (true) {
                    Map.Entry<e, Object> entry = this.f20297b;
                    if (entry == null || entry.getKey().getNumber() >= i9) {
                        return;
                    }
                    e key = this.f20297b.getKey();
                    if (this.f20298c && key.mo24116b() == WireFormat2.c.MESSAGE && !key.isRepeated()) {
                        codedOutputStream2.m24064f0(key.getNumber(), (MessageLite2) this.f20297b.getValue());
                    } else {
                        FieldSet2.m24099z(key, this.f20297b.getValue(), codedOutputStream2);
                    }
                    if (this.f20296a.hasNext()) {
                        this.f20297b = this.f20296a.next();
                    } else {
                        this.f20297b = null;
                    }
                }
            }

            public a(boolean z9) {
                Iterator<Map.Entry<e, Object>> itM24110p = d.this.f20295i.m24110p();
                this.f20296a = itM24110p;
                if (itM24110p.hasNext()) {
                    this.f20297b = itM24110p.next();
                }
                this.f20298c = z9;
            }
        }

        public d() {
            this.f20295i = FieldSet2.m24094t();
        }

        @Override // p437s7.GeneratedMessageLite2
        /* JADX INFO: renamed from: l */
        public void mo24124l() {
            this.f20295i.m24111q();
        }

        @Override // p437s7.GeneratedMessageLite2
        /* JADX INFO: renamed from: p */
        public boolean mo24125p(CodedInputStream2 codedInputStream2, CodedOutputStream2 codedOutputStream2, ExtensionRegistryLite2 extensionRegistryLite2, int i9) {
            return GeneratedMessageLite2.m24123q(this.f20295i, mo20251a(), codedInputStream2, codedOutputStream2, extensionRegistryLite2, i9);
        }

        /* JADX INFO: renamed from: s */
        public boolean m24133s() {
            return this.f20295i.m24108n();
        }

        /* JADX INFO: renamed from: t */
        public int m24134t() {
            return this.f20295i.m24106k();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: u */
        public final <Type> Type m24135u(f<MessageType, Type> fVar) {
            m24140z(fVar);
            Object objM24103h = this.f20295i.m24103h(fVar.f20308d);
            return objM24103h == null ? fVar.f20306b : (Type) fVar.m24144a(objM24103h);
        }

        /* JADX INFO: renamed from: v */
        public final <Type> Type m24136v(f<MessageType, List<Type>> fVar, int i9) {
            m24140z(fVar);
            return (Type) fVar.m24148e(this.f20295i.m24104i(fVar.f20308d, i9));
        }

        /* JADX INFO: renamed from: w */
        public final <Type> int m24137w(f<MessageType, List<Type>> fVar) {
            m24140z(fVar);
            return this.f20295i.m24105j(fVar.f20308d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: x */
        public final <Type> boolean m24138x(f<MessageType, Type> fVar) {
            m24140z(fVar);
            return this.f20295i.m24107m(fVar.f20308d);
        }

        /* JADX INFO: renamed from: y */
        public d<MessageType>.a m24139y() {
            return new a(this, false, null);
        }

        /* JADX INFO: renamed from: z */
        public final void m24140z(f<MessageType, ?> fVar) {
            if (fVar.m24145b() != mo20251a()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public d(c<MessageType, ?> cVar) {
            this.f20295i = cVar.m24129o();
        }
    }

    public GeneratedMessageLite2(b bVar) {
    }

    /* JADX INFO: renamed from: l */
    public void mo24124l() {
    }
}
