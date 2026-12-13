package p254Z3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import java.util.ArrayList;
import java.util.List;
import p139N8.StringNumberConversions;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z3.c, reason: use source file name */
/* JADX INFO: compiled from: PreparsedArrayView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001\u0018B'\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010 \u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0016¢\u0006\u0004\b \u0010!J3\u0010$\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b$\u0010%J3\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0016¢\u0006\u0004\b&\u0010'J9\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0016¢\u0006\u0004\b/\u00100J+\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001d2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b1\u00102J1\u00103\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001d2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b5\u00106J\u0011\u00107\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b7\u0010,J1\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u001d2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\"H\u0016¢\u0006\u0004\b8\u00104J\u0017\u00109\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010;R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010<R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010=R\u0016\u0010?\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010>¨\u0006@"}, m34209d2 = {"LZ3/c;", "Lc4/a;", "", "packed", "", "LZ3/b;", "elements", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V", "entry", "t", "(LZ3/b;)Ljava/lang/String;", "s", "(LZ3/b;)Lc4/a;", "r", Action.KEY_ATTRIBUTE, "p", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "LX3/a;", "deserializable", "q", "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "f", "(Ljava/lang/String;LX3/a;)Ljava/util/List;", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "o", "(LX3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "l", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "n", "()Z", "c", "h", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "Ljava/lang/String;", "Ljava/util/List;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "I", "cursor", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreparsedArrayView implements DeserializedJsonView {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String packed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<PreparsedObjectView> elements;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final JsonerDriver jsonerDriver;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int cursor;

    /* JADX INFO: renamed from: Z3.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreparsedArrayView.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LZ3/c$a;", "", "<init>", "()V", "", "packed", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "LZ3/c;", "b", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;", "", "typeSecond", "packedValue", "a", "(CLjava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;", "", "LZ3/b;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/util/List;", "elemType", "c", "(Ljava/lang/String;C)Ljava/util/List;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PreparsedArrayView m13983a(char typeSecond, String packedValue, JsonerDriver jsonerDriver) {
            Intrinsics3.m34267g(packedValue, "packedValue");
            Intrinsics3.m34267g(jsonerDriver, "jsonerDriver");
            return new PreparsedArrayView(packedValue, m13985c(packedValue, typeSecond), jsonerDriver, null);
        }

        /* JADX INFO: renamed from: b */
        public final PreparsedArrayView m13984b(String packed, JsonerDriver jsonerDriver) {
            Intrinsics3.m34267g(packed, "packed");
            Intrinsics3.m34267g(jsonerDriver, "jsonerDriver");
            return new PreparsedArrayView(packed, m13986d(packed), jsonerDriver, null);
        }

        /* JADX INFO: renamed from: c */
        public final List<PreparsedObjectView> m13985c(String packed, char elemType) {
            int i10;
            int i11;
            int i12 = 0;
            int iCharAt = 0;
            while (i12 < packed.length() && packed.charAt(i12) != ':') {
                iCharAt = (iCharAt * 10) + (packed.charAt(i12) - '0');
                i12++;
            }
            if (i12 >= packed.length()) {
                return Collections4.m28624m();
            }
            int i13 = i12 + 1;
            ArrayList arrayList = new ArrayList(iCharAt);
            while (iCharAt > 0 && i13 < packed.length()) {
                int iCharAt2 = 0;
                while (i13 < packed.length() && packed.charAt(i13) != ':') {
                    iCharAt2 = (iCharAt2 * 10) + (packed.charAt(i13) - '0');
                    i13++;
                }
                if (i13 >= packed.length() || (i11 = iCharAt2 + (i10 = i13 + 1)) > packed.length()) {
                    break;
                }
                arrayList.add(new PreparsedObjectView(elemType, (char) 0, i10, i11));
                iCharAt--;
                i13 = i11;
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: d */
        public final List<PreparsedObjectView> m13986d(String packed) {
            int i10;
            int i11;
            ArrayList arrayList = new ArrayList();
            int i12 = 0;
            while (i12 < packed.length()) {
                int iCharAt = 0;
                while (i12 < packed.length() && packed.charAt(i12) != ':') {
                    iCharAt = (iCharAt * 10) + (packed.charAt(i12) - '0');
                    i12++;
                }
                if (i12 >= packed.length()) {
                    break;
                }
                int i13 = i12 + 1;
                char cCharAt = packed.charAt(i13);
                char cCharAt2 = iCharAt > 1 ? packed.charAt(i12 + 2) : (char) 0;
                int i14 = i13 + iCharAt;
                int iCharAt2 = 0;
                while (i14 < packed.length() && packed.charAt(i14) != ':') {
                    iCharAt2 = (iCharAt2 * 10) + (packed.charAt(i14) - '0');
                    i14++;
                }
                if (i14 >= packed.length() || (i11 = iCharAt2 + (i10 = i14 + 1)) > packed.length()) {
                    break;
                }
                arrayList.add(new PreparsedObjectView(cCharAt, cCharAt2, i10, i11));
                i12 = i11;
            }
            return arrayList;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ PreparsedArrayView(String str, List list, JsonerDriver jsonerDriver, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, jsonerDriver);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: a */
    public Long mo13963a(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: b */
    public Integer mo13964b(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: c */
    public String mo13965c() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: d */
    public Integer mo13966d() {
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i10 = this.cursor;
        this.cursor = i10 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i10);
        if (preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return StringNumberConversions.m8974m(m13982t(preparsedObjectView));
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: e */
    public String mo13967e() {
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i10 = this.cursor;
        this.cursor = i10 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i10);
        if (preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return m13982t(preparsedObjectView);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: f */
    public <T> List<T> mo13968f(String key, JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: g */
    public Boolean mo13969g(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> List<T> mo13970h(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(iterator, "iterator");
        ArrayList arrayList = new ArrayList();
        while (mo13976n()) {
            arrayList.add(iterator.invoke(this));
        }
        return arrayList;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: i */
    public List<String> mo13971i() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: j */
    public <T> T mo13972j(Function1<? super DeserializedJsonView, ? extends T> block) {
        DeserializedJsonView deserializedJsonViewM13981s;
        Intrinsics3.m34267g(block, "block");
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i10 = this.cursor;
        this.cursor = i10 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i10);
        if (preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM13981s = m13981s(preparsedObjectView)) == null) {
            return null;
        }
        return block.invoke(deserializedJsonViewM13981s);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: k */
    public <T> T mo13973k(String key, Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(block, "block");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: l */
    public <T> List<T> mo13974l(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        DeserializedJsonView deserializedJsonViewM13980r;
        Intrinsics3.m34267g(iterator, "iterator");
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i10 = this.cursor;
        this.cursor = i10 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i10);
        if (preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM13980r = m13980r(preparsedObjectView)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (deserializedJsonViewM13980r.mo13976n()) {
            arrayList.add(iterator.invoke(deserializedJsonViewM13980r));
        }
        return arrayList;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: m */
    public <T> List<T> mo13975m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(iterator, "iterator");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: n */
    public boolean mo13976n() {
        return this.cursor < this.elements.size();
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: o */
    public <T> T mo13977o(JsonDeserializable<T> deserializable) {
        DeserializedJsonView deserializedJsonViewM13981s;
        Intrinsics3.m34267g(deserializable, "deserializable");
        if (this.cursor >= this.elements.size()) {
            return null;
        }
        List<PreparsedObjectView> list = this.elements;
        int i10 = this.cursor;
        this.cursor = i10 + 1;
        PreparsedObjectView preparsedObjectView = list.get(i10);
        if (preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM13981s = m13981s(preparsedObjectView)) == null) {
            return null;
        }
        return deserializable.mo0a(deserializedJsonViewM13981s);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: p */
    public String mo13978p(String key) {
        Intrinsics3.m34267g(key, "key");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: q */
    public <T> T mo13979q(String key, JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final DeserializedJsonView m13980r(PreparsedObjectView entry) {
        String strM13982t = m13982t(entry);
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            if (entry.getTypeSecond() == 'A') {
                return INSTANCE.m13984b(strM13982t, this.jsonerDriver);
            }
            return null;
        }
        if (typeFirst != 'A') {
            return null;
        }
        if (entry.getTypeSecond() != 0) {
            return INSTANCE.m13983a(entry.getTypeSecond(), strM13982t, this.jsonerDriver);
        }
        DeserializedJsonViewDriver deserializedJsonViewDriverM23746b = this.jsonerDriver.m23746b(strM13982t);
        if (deserializedJsonViewDriverM23746b == null) {
            return null;
        }
        try {
            String strM23743c = deserializedJsonViewDriverM23746b.m23743c();
            if (strM23743c == null) {
                strM23743c = "";
            }
            return INSTANCE.m13984b(strM23743c, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM23746b.m23741a();
        }
    }

    /* JADX INFO: renamed from: s */
    public final DeserializedJsonView m13981s(PreparsedObjectView entry) {
        String strM13982t = m13982t(entry);
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            char typeSecond = entry.getTypeSecond();
            if (typeSecond == 'O') {
                return new PreparsedObjectView2(strM13982t, this.jsonerDriver);
            }
            if (typeSecond == 'A') {
                return INSTANCE.m13984b(strM13982t, this.jsonerDriver);
            }
            return null;
        }
        if (typeFirst != 'O') {
            if (typeFirst == 'N') {
                return null;
            }
            return new PreparsedPrimitiveView(entry.getTypeFirst(), strM13982t);
        }
        DeserializedJsonViewDriver deserializedJsonViewDriverM23746b = this.jsonerDriver.m23746b(strM13982t);
        if (deserializedJsonViewDriverM23746b == null) {
            return null;
        }
        try {
            String strM23744d = deserializedJsonViewDriverM23746b.m23744d();
            if (strM23744d == null) {
                strM23744d = "";
            }
            return new PreparsedObjectView2(strM23744d, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM23746b.m23741a();
        }
    }

    /* JADX INFO: renamed from: t */
    public final String m13982t(PreparsedObjectView entry) {
        String strSubstring = this.packed.substring(entry.getValueStart(), entry.getValueEnd());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public PreparsedArrayView(String str, List<PreparsedObjectView> list, JsonerDriver jsonerDriver) {
        this.packed = str;
        this.elements = list;
        this.jsonerDriver = jsonerDriver;
    }
}
