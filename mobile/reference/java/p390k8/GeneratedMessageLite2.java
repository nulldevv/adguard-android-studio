package p390k8;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: k8.i, reason: use source file name */
/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GeneratedMessageLite2 extends AbstractMessageLite2 implements Serializable {

    /* JADX INFO: renamed from: k8.i$a */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36612a;

        static {
            int[] iArr = new int[WireFormat2.c.values().length];
            f36612a = iArr;
            try {
                iArr[WireFormat2.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36612a[WireFormat2.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: k8.i$b */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class b<MessageType extends GeneratedMessageLite2, BuilderType extends b> extends AbstractMessageLite2.a<BuilderType> {

        /* JADX INFO: renamed from: e */
        public ByteString4 f36613e = ByteString4.f36577e;

        @Override // p390k8.AbstractMessageLite2.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType mo26478g() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: k */
        public final ByteString4 m34066k() {
            return this.f36613e;
        }

        /* JADX INFO: renamed from: l */
        public abstract BuilderType mo26481l(MessageType messagetype);

        /* JADX INFO: renamed from: m */
        public final BuilderType m34067m(ByteString4 byteString4) {
            this.f36613e = byteString4;
            return this;
        }
    }

    /* JADX INFO: renamed from: k8.i$c */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends d<MessageType>, BuilderType extends c<MessageType, BuilderType>> extends b<MessageType, BuilderType> implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public FieldSet2<e> f36614i = FieldSet2.m34032g();

        /* JADX INFO: renamed from: j */
        public boolean f36615j;

        /* JADX INFO: renamed from: o */
        public final FieldSet2<e> m34069o() {
            this.f36614i.m34051q();
            this.f36615j = false;
            return this.f36614i;
        }

        @Override // p390k8.GeneratedMessageLite2.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public BuilderType mo26478g() {
            throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
        }

        /* JADX INFO: renamed from: q */
        public final void m34070q() {
            if (this.f36615j) {
                return;
            }
            this.f36614i = this.f36614i.clone();
            this.f36615j = true;
        }

        /* JADX INFO: renamed from: r */
        public final void m34071r(MessageType messagetype) {
            m34070q();
            this.f36614i.m34052r(messagetype.f36616i);
        }
    }

    /* JADX INFO: renamed from: k8.i$e */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static final class e implements FieldSet2.b<e> {

        /* JADX INFO: renamed from: e */
        public final Internal3.b<?> f36621e;

        /* JADX INFO: renamed from: i */
        public final int f36622i;

        /* JADX INFO: renamed from: j */
        public final WireFormat2.b f36623j;

        /* JADX INFO: renamed from: k */
        public final boolean f36624k;

        /* JADX INFO: renamed from: l */
        public final boolean f36625l;

        public e(Internal3.b<?> bVar, int i10, WireFormat2.b bVar2, boolean z9, boolean z10) {
            this.f36621e = bVar;
            this.f36622i = i10;
            this.f36623j = bVar2;
            this.f36624k = z9;
            this.f36625l = z10;
        }

        @Override // p390k8.FieldSet2.b
        /* JADX INFO: renamed from: a */
        public WireFormat2.b mo34055a() {
            return this.f36623j;
        }

        @Override // p390k8.FieldSet2.b
        /* JADX INFO: renamed from: b */
        public WireFormat2.c mo34056b() {
            return this.f36623j.getJavaType();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f36622i - eVar.f36622i;
        }

        /* JADX INFO: renamed from: d */
        public Internal3.b<?> m34083d() {
            return this.f36621e;
        }

        @Override // p390k8.FieldSet2.b
        /* JADX INFO: renamed from: g */
        public MessageLite2.a mo34057g(MessageLite2.a aVar, MessageLite2 messageLite2) {
            return ((b) aVar).mo26481l((GeneratedMessageLite2) messageLite2);
        }

        @Override // p390k8.FieldSet2.b
        public int getNumber() {
            return this.f36622i;
        }

        @Override // p390k8.FieldSet2.b
        public boolean isPacked() {
            return this.f36625l;
        }

        @Override // p390k8.FieldSet2.b
        public boolean isRepeated() {
            return this.f36624k;
        }
    }

    /* JADX INFO: renamed from: k8.i$f */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class f<ContainingType extends MessageLite2, Type> {

        /* JADX INFO: renamed from: a */
        public final ContainingType f36626a;

        /* JADX INFO: renamed from: b */
        public final Type f36627b;

        /* JADX INFO: renamed from: c */
        public final MessageLite2 f36628c;

        /* JADX INFO: renamed from: d */
        public final e f36629d;

        /* JADX INFO: renamed from: e */
        public final Class f36630e;

        /* JADX INFO: renamed from: f */
        public final Method f36631f;

        public f(ContainingType containingtype, Type type, MessageLite2 messageLite2, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.mo34055a() == WireFormat2.b.MESSAGE && messageLite2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f36626a = containingtype;
            this.f36627b = type;
            this.f36628c = messageLite2;
            this.f36629d = eVar;
            this.f36630e = cls;
            if (Internal3.a.class.isAssignableFrom(cls)) {
                this.f36631f = GeneratedMessageLite2.m34059j(cls, CoreConstants.VALUE_OF, Integer.TYPE);
            } else {
                this.f36631f = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public Object m34084a(Object obj) {
            if (!this.f36629d.isRepeated()) {
                return m34088e(obj);
            }
            if (this.f36629d.mo34056b() != WireFormat2.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(m34088e(it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public ContainingType m34085b() {
            return this.f36626a;
        }

        /* JADX INFO: renamed from: c */
        public MessageLite2 m34086c() {
            return this.f36628c;
        }

        /* JADX INFO: renamed from: d */
        public int m34087d() {
            return this.f36629d.getNumber();
        }

        /* JADX INFO: renamed from: e */
        public Object m34088e(Object obj) {
            return this.f36629d.mo34056b() == WireFormat2.c.ENUM ? GeneratedMessageLite2.m34060k(this.f36631f, null, (Integer) obj) : obj;
        }

        /* JADX INFO: renamed from: f */
        public Object m34089f(Object obj) {
            return this.f36629d.mo34056b() == WireFormat2.c.ENUM ? Integer.valueOf(((Internal3.a) obj).getNumber()) : obj;
        }
    }

    public GeneratedMessageLite2() {
    }

    /* JADX INFO: renamed from: j */
    public static Method m34059j(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb.append("Generated message class \"");
            sb.append(name);
            sb.append("\" missing method \"");
            sb.append(strValueOf);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static Object m34060k(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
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
    public static <ContainingType extends MessageLite2, Type> f<ContainingType, Type> m34061m(ContainingType containingtype, MessageLite2 messageLite2, Internal3.b<?> bVar, int i10, WireFormat2.b bVar2, boolean z9, Class cls) {
        return new f<>(containingtype, Collections.emptyList(), messageLite2, new e(bVar, i10, bVar2, true, z9), cls);
    }

    /* JADX INFO: renamed from: n */
    public static <ContainingType extends MessageLite2, Type> f<ContainingType, Type> m34062n(ContainingType containingtype, Type type, MessageLite2 messageLite2, Internal3.b<?> bVar, int i10, WireFormat2.b bVar2, Class cls) {
        return new f<>(containingtype, type, messageLite2, new e(bVar, i10, bVar2, false, false), cls);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    /* JADX INFO: renamed from: p */
    public static <MessageType extends MessageLite2> boolean m34063p(FieldSet2<e> fieldSet2, MessageType messagetype, CodedInputStream2 codedInputStream2, CodedOutputStream2 codedOutputStream2, ExtensionRegistryLite2 extensionRegistryLite2, int i10) throws InvalidProtocolBufferException2 {
        boolean z9;
        boolean z10;
        Object objBuild;
        MessageLite2 messageLite2;
        int iM34182b = WireFormat2.m34182b(i10);
        f fVarM34028b = extensionRegistryLite2.m34028b(messagetype, WireFormat2.m34181a(i10));
        if (fVarM34028b == null) {
            z10 = true;
            z9 = false;
        } else if (iM34182b == FieldSet2.m34033l(fVarM34028b.f36629d.mo34055a(), false)) {
            z10 = false;
            z9 = false;
        } else {
            e eVar = fVarM34028b.f36629d;
            if (eVar.f36624k && eVar.f36623j.isPackable() && iM34182b == FieldSet2.m34033l(fVarM34028b.f36629d.mo34055a(), true)) {
                z9 = true;
                z10 = false;
            } else {
                z10 = true;
                z9 = false;
            }
        }
        if (z10) {
            return codedInputStream2.m33920P(i10, codedOutputStream2);
        }
        if (z9) {
            int iM33930j = codedInputStream2.m33930j(codedInputStream2.m33906A());
            if (fVarM34028b.f36629d.mo34055a() == WireFormat2.b.ENUM) {
                while (codedInputStream2.m33927e() > 0) {
                    Internal3.a aVarMo26553a = fVarM34028b.f36629d.m34083d().mo26553a(codedInputStream2.m33934n());
                    if (aVarMo26553a == null) {
                        return true;
                    }
                    fieldSet2.m34040a(fVarM34028b.f36629d, fVarM34028b.m34089f(aVarMo26553a));
                }
            } else {
                while (codedInputStream2.m33927e() > 0) {
                    fieldSet2.m34040a(fVarM34028b.f36629d, FieldSet2.m34035u(codedInputStream2, fVarM34028b.f36629d.mo34055a(), false));
                }
            }
            codedInputStream2.m33929i(iM33930j);
        } else {
            int i11 = a.f36612a[fVarM34028b.f36629d.mo34056b().ordinal()];
            if (i11 == 1) {
                MessageLite2.a aVarMo26450b = (fVarM34028b.f36629d.isRepeated() || (messageLite2 = (MessageLite2) fieldSet2.m34043h(fVarM34028b.f36629d)) == null) ? null : messageLite2.mo26450b();
                if (aVarMo26450b == null) {
                    aVarMo26450b = fVarM34028b.m34086c().mo26452d();
                }
                if (fVarM34028b.f36629d.mo34055a() == WireFormat2.b.GROUP) {
                    codedInputStream2.m33938r(fVarM34028b.m34087d(), aVarMo26450b, extensionRegistryLite2);
                } else {
                    codedInputStream2.m33942v(aVarMo26450b, extensionRegistryLite2);
                }
                objBuild = aVarMo26450b.build();
            } else if (i11 != 2) {
                objBuild = FieldSet2.m34035u(codedInputStream2, fVarM34028b.f36629d.mo34055a(), false);
            } else {
                int iM33934n = codedInputStream2.m33934n();
                Internal3.a aVarMo26553a2 = fVarM34028b.f36629d.m34083d().mo26553a(iM33934n);
                if (aVarMo26553a2 == null) {
                    codedOutputStream2.m34013o0(i10);
                    codedOutputStream2.m34023y0(iM33934n);
                    return true;
                }
                objBuild = aVarMo26553a2;
            }
            if (fVarM34028b.f36629d.isRepeated()) {
                fieldSet2.m34040a(fVarM34028b.f36629d, fVarM34028b.m34089f(objBuild));
            } else {
                fieldSet2.m34054v(fVarM34028b.f36629d, fVarM34028b.m34089f(objBuild));
            }
        }
        return true;
    }

    @Override // p390k8.MessageLite2
    /* JADX INFO: renamed from: e */
    public InterfaceC9292s<? extends MessageLite2> mo26453e() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    /* JADX INFO: renamed from: o */
    public boolean mo34065o(CodedInputStream2 codedInputStream2, CodedOutputStream2 codedOutputStream2, ExtensionRegistryLite2 extensionRegistryLite2, int i10) {
        return codedInputStream2.m33920P(i10, codedOutputStream2);
    }

    /* JADX INFO: renamed from: k8.i$d */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class d<MessageType extends d<MessageType>> extends GeneratedMessageLite2 implements MessageLiteOrBuilder2 {

        /* JADX INFO: renamed from: i */
        public final FieldSet2<e> f36616i;

        /* JADX INFO: renamed from: k8.i$d$a */
        /* JADX INFO: compiled from: GeneratedMessageLite.java */
        public class a {

            /* JADX INFO: renamed from: a */
            public final Iterator<Map.Entry<e, Object>> f36617a;

            /* JADX INFO: renamed from: b */
            public Map.Entry<e, Object> f36618b;

            /* JADX INFO: renamed from: c */
            public final boolean f36619c;

            public /* synthetic */ a(d dVar, boolean z9, a aVar) {
                this(z9);
            }

            /* JADX INFO: renamed from: a */
            public void m34081a(int i10, CodedOutputStream2 codedOutputStream2) {
                while (true) {
                    Map.Entry<e, Object> entry = this.f36618b;
                    if (entry == null || entry.getKey().getNumber() >= i10) {
                        return;
                    }
                    e key = this.f36618b.getKey();
                    if (this.f36619c && key.mo34056b() == WireFormat2.c.MESSAGE && !key.isRepeated()) {
                        codedOutputStream2.m34004f0(key.getNumber(), (MessageLite2) this.f36618b.getValue());
                    } else {
                        FieldSet2.m34039z(key, this.f36618b.getValue(), codedOutputStream2);
                    }
                    if (this.f36617a.hasNext()) {
                        this.f36618b = this.f36617a.next();
                    } else {
                        this.f36618b = null;
                    }
                }
            }

            public a(boolean z9) {
                Iterator<Map.Entry<e, Object>> itM34050p = d.this.f36616i.m34050p();
                this.f36617a = itM34050p;
                if (itM34050p.hasNext()) {
                    this.f36618b = itM34050p.next();
                }
                this.f36619c = z9;
            }
        }

        public d() {
            this.f36616i = FieldSet2.m34034t();
        }

        @Override // p390k8.GeneratedMessageLite2
        /* JADX INFO: renamed from: l */
        public void mo34064l() {
            this.f36616i.m34051q();
        }

        @Override // p390k8.GeneratedMessageLite2
        /* JADX INFO: renamed from: o */
        public boolean mo34065o(CodedInputStream2 codedInputStream2, CodedOutputStream2 codedOutputStream2, ExtensionRegistryLite2 extensionRegistryLite2, int i10) {
            return GeneratedMessageLite2.m34063p(this.f36616i, mo26638a(), codedInputStream2, codedOutputStream2, extensionRegistryLite2, i10);
        }

        /* JADX INFO: renamed from: r */
        public boolean m34073r() {
            return this.f36616i.m34048n();
        }

        /* JADX INFO: renamed from: t */
        public int m34074t() {
            return this.f36616i.m34046k();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: u */
        public final <Type> Type m34075u(f<MessageType, Type> fVar) {
            m34080z(fVar);
            Object objM34043h = this.f36616i.m34043h(fVar.f36629d);
            return objM34043h == null ? fVar.f36627b : (Type) fVar.m34084a(objM34043h);
        }

        /* JADX INFO: renamed from: v */
        public final <Type> Type m34076v(f<MessageType, List<Type>> fVar, int i10) {
            m34080z(fVar);
            return (Type) fVar.m34088e(this.f36616i.m34044i(fVar.f36629d, i10));
        }

        /* JADX INFO: renamed from: w */
        public final <Type> int m34077w(f<MessageType, List<Type>> fVar) {
            m34080z(fVar);
            return this.f36616i.m34045j(fVar.f36629d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: x */
        public final <Type> boolean m34078x(f<MessageType, Type> fVar) {
            m34080z(fVar);
            return this.f36616i.m34047m(fVar.f36629d);
        }

        /* JADX INFO: renamed from: y */
        public d<MessageType>.a m34079y() {
            return new a(this, false, null);
        }

        /* JADX INFO: renamed from: z */
        public final void m34080z(f<MessageType, ?> fVar) {
            if (fVar.m34085b() != mo26638a()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        public d(c<MessageType, ?> cVar) {
            this.f36616i = cVar.m34069o();
        }
    }

    public GeneratedMessageLite2(b bVar) {
    }

    /* JADX INFO: renamed from: l */
    public void mo34064l() {
    }
}
