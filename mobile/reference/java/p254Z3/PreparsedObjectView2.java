package p254Z3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.serialization.json.driver.DeserializedJsonViewDriver;
import com.adguard.mobile.multikit.common.serialization.json.driver.JsonerDriver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p234X3.JsonDeserializable;
import p291c4.DeserializedJsonView;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Z3.d, reason: use source file name */
/* JADX INFO: compiled from: PreparsedObjectView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001e\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010\"\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b\"\u0010#J5\u0010%\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b%\u0010&J3\u0010'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b'\u0010&J9\u0010)\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u000f\u001a\u00020\u00022\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016¢\u0006\u0004\b/\u00100J+\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u001b2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b1\u00102J1\u00103\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0018H\u0016¢\u0006\u0004\b5\u00106J\u0011\u00107\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b7\u0010,J1\u00108\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$\"\u0004\b\u0000\u0010\u001b2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000 H\u0016¢\u0006\u0004\b8\u00104J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020$H\u0016¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010<R0\u0010@\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0=j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b`>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010?¨\u0006A"}, m34209d2 = {"LZ3/d;", "Lc4/a;", "", "packed", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "jsonerDriver", "<init>", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V", "LZ3/b;", "entry", "t", "(LZ3/b;)Ljava/lang/String;", "s", "(LZ3/b;)Lc4/a;", "r", Action.KEY_ATTRIBUTE, "p", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "a", "(Ljava/lang/String;)Ljava/lang/Long;", "", "g", "(Ljava/lang/String;)Ljava/lang/Boolean;", "T", "LX3/a;", "deserializable", "q", "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;", "Lkotlin/Function1;", "block", "k", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "u", "(Ljava/lang/String;LX3/a;)Ljava/util/List;", "f", "iterator", "m", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "e", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Integer;", "o", "(LX3/a;)Ljava/lang/Object;", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "l", "(Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "n", "()Z", "c", "h", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "Ljava/lang/String;", "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "fields", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreparsedObjectView2 implements DeserializedJsonView {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String packed;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonerDriver jsonerDriver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<String, PreparsedObjectView> fields;

    /* JADX INFO: renamed from: Z3.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PreparsedObjectView.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LZ3/d$a;", "", "<init>", "()V", "", "packed", "Ljava/util/HashMap;", "LZ3/b;", "Lkotlin/collections/HashMap;", "a", "(Ljava/lang/String;)Ljava/util/HashMap;", "jsoner_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final HashMap<String, PreparsedObjectView> m13991a(String packed) {
            int i10;
            int i11;
            Intrinsics3.m34267g(packed, "packed");
            HashMap<String, PreparsedObjectView> map = new HashMap<>(((((packed.length() / 17) + 1) * 4) / 3) + 1);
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
                int i14 = iCharAt + i13;
                String strSubstring = packed.substring(i13, i14);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                int iCharAt2 = 0;
                while (i14 < packed.length() && packed.charAt(i14) != ':') {
                    iCharAt2 = (iCharAt2 * 10) + (packed.charAt(i14) - '0');
                    i14++;
                }
                if (i14 >= packed.length()) {
                    break;
                }
                int i15 = i14 + 1;
                char cCharAt = packed.charAt(i15);
                char cCharAt2 = iCharAt2 > 1 ? packed.charAt(i14 + 2) : (char) 0;
                int i16 = i15 + iCharAt2;
                int iCharAt3 = 0;
                while (i16 < packed.length() && packed.charAt(i16) != ':') {
                    iCharAt3 = (iCharAt3 * 10) + (packed.charAt(i16) - '0');
                    i16++;
                }
                if (i16 >= packed.length() || (i11 = iCharAt3 + (i10 = i16 + 1)) > packed.length()) {
                    break;
                }
                map.put(strSubstring, new PreparsedObjectView(cCharAt, cCharAt2, i10, i11));
                i12 = i11;
            }
            return map;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: Z3.d$b */
    /* JADX INFO: compiled from: PreparsedObjectView.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"T", "Lc4/a;", "it", "a", "(Lc4/a;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<DeserializedJsonView, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ JsonDeserializable<T> f12647e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(JsonDeserializable<T> jsonDeserializable) {
            super(1);
            this.f12647e = jsonDeserializable;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final T invoke(DeserializedJsonView it) {
            Intrinsics3.m34267g(it, "it");
            return (T) it.mo13977o(this.f12647e);
        }
    }

    public PreparsedObjectView2(String packed, JsonerDriver jsonerDriver) {
        Intrinsics3.m34267g(packed, "packed");
        Intrinsics3.m34267g(jsonerDriver, "jsonerDriver");
        this.packed = packed;
        this.jsonerDriver = jsonerDriver;
        this.fields = INSTANCE.m13991a(packed);
    }

    /* JADX INFO: renamed from: r */
    private final DeserializedJsonView m13987r(PreparsedObjectView entry) {
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            if (entry.getTypeSecond() == 'A') {
                return PreparsedArrayView.INSTANCE.m13984b(m13989t(entry), this.jsonerDriver);
            }
            return null;
        }
        if (typeFirst != 'A') {
            return null;
        }
        if (entry.getTypeSecond() != 0) {
            return PreparsedArrayView.INSTANCE.m13983a(entry.getTypeSecond(), m13989t(entry), this.jsonerDriver);
        }
        DeserializedJsonViewDriver deserializedJsonViewDriverM23746b = this.jsonerDriver.m23746b(m13989t(entry));
        if (deserializedJsonViewDriverM23746b == null) {
            return null;
        }
        try {
            String strM23743c = deserializedJsonViewDriverM23746b.m23743c();
            if (strM23743c == null) {
                strM23743c = "";
            }
            return PreparsedArrayView.INSTANCE.m13984b(strM23743c, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM23746b.m23741a();
        }
    }

    /* JADX INFO: renamed from: s */
    private final DeserializedJsonView m13988s(PreparsedObjectView entry) {
        DeserializedJsonViewDriver deserializedJsonViewDriverM23746b;
        char typeFirst = entry.getTypeFirst();
        if (typeFirst == 'P') {
            char typeSecond = entry.getTypeSecond();
            if (typeSecond == 'O') {
                return new PreparsedObjectView2(m13989t(entry), this.jsonerDriver);
            }
            if (typeSecond == 'A') {
                return PreparsedArrayView.INSTANCE.m13984b(m13989t(entry), this.jsonerDriver);
            }
            return null;
        }
        String str = "";
        if (typeFirst == 'O') {
            DeserializedJsonViewDriver deserializedJsonViewDriverM23746b2 = this.jsonerDriver.m23746b(m13989t(entry));
            if (deserializedJsonViewDriverM23746b2 == null) {
                return null;
            }
            try {
                String strM23744d = deserializedJsonViewDriverM23746b2.m23744d();
                if (strM23744d != null) {
                    str = strM23744d;
                }
                return new PreparsedObjectView2(str, this.jsonerDriver);
            } finally {
                deserializedJsonViewDriverM23746b2.m23741a();
            }
        }
        if (typeFirst != 'A') {
            if (typeFirst == 'N') {
                return null;
            }
            return new PreparsedPrimitiveView(entry, this.packed);
        }
        if (entry.getTypeSecond() != 0 || (deserializedJsonViewDriverM23746b = this.jsonerDriver.m23746b(m13989t(entry))) == null) {
            return null;
        }
        try {
            String strM23743c = deserializedJsonViewDriverM23746b.m23743c();
            if (strM23743c != null) {
                str = strM23743c;
            }
            return PreparsedArrayView.INSTANCE.m13984b(str, this.jsonerDriver);
        } finally {
            deserializedJsonViewDriverM23746b.m23741a();
        }
    }

    /* JADX INFO: renamed from: t */
    private final String m13989t(PreparsedObjectView entry) {
        String strSubstring = this.packed.substring(entry.getValueStart(), entry.getValueEnd());
        Intrinsics3.m34266f(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: a */
    public Long mo13963a(String key) {
        Intrinsics3.m34267g(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return StringNumberConversions.m8976o(m13989t(preparsedObjectView));
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: b */
    public Integer mo13964b(String key) {
        Intrinsics3.m34267g(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return StringNumberConversions.m8974m(m13989t(preparsedObjectView));
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: c */
    public String mo13965c() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: d */
    public Integer mo13966d() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: e */
    public String mo13967e() {
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: f */
    public <T> List<T> mo13968f(String key, JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        List<T> listM13990u = m13990u(key, deserializable);
        if (listM13990u != null) {
            return _Collections.m28211i0(listM13990u);
        }
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: g */
    public Boolean mo13969g(String key) {
        Intrinsics3.m34267g(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return Strings2.m9043b1(m13989t(preparsedObjectView));
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: h */
    public <T> List<T> mo13970h(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(iterator, "iterator");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: i */
    public List<String> mo13971i() {
        Set<String> setKeySet = this.fields.keySet();
        Intrinsics3.m34266f(setKeySet, "<get-keys>(...)");
        return _Collections.m28194Z0(setKeySet);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: j */
    public <T> T mo13972j(Function1<? super DeserializedJsonView, ? extends T> block) {
        Intrinsics3.m34267g(block, "block");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: k */
    public <T> T mo13973k(String key, Function1<? super DeserializedJsonView, ? extends T> block) {
        DeserializedJsonView deserializedJsonViewM13988s;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(block, "block");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM13988s = m13988s(preparsedObjectView)) == null) {
            return null;
        }
        return block.invoke(deserializedJsonViewM13988s);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: l */
    public <T> List<T> mo13974l(Function1<? super DeserializedJsonView, ? extends T> iterator) {
        Intrinsics3.m34267g(iterator, "iterator");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: m */
    public <T> List<T> mo13975m(String key, Function1<? super DeserializedJsonView, ? extends T> iterator) {
        DeserializedJsonView deserializedJsonViewM13987r;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(iterator, "iterator");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM13987r = m13987r(preparsedObjectView)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (deserializedJsonViewM13987r.mo13976n()) {
            arrayList.add(iterator.invoke(deserializedJsonViewM13987r));
        }
        return arrayList;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: n */
    public boolean mo13976n() {
        return false;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: o */
    public <T> T mo13977o(JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(deserializable, "deserializable");
        return null;
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: p */
    public String mo13978p(String key) {
        Intrinsics3.m34267g(key, "key");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N') {
            return null;
        }
        return m13989t(preparsedObjectView);
    }

    @Override // p291c4.DeserializedJsonView
    /* JADX INFO: renamed from: q */
    public <T> T mo13979q(String key, JsonDeserializable<T> deserializable) {
        DeserializedJsonView deserializedJsonViewM13988s;
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        PreparsedObjectView preparsedObjectView = this.fields.get(key);
        if (preparsedObjectView == null || preparsedObjectView.getTypeFirst() == 'N' || (deserializedJsonViewM13988s = m13988s(preparsedObjectView)) == null) {
            return null;
        }
        return deserializable.mo0a(deserializedJsonViewM13988s);
    }

    /* JADX INFO: renamed from: u */
    public <T> List<T> m13990u(String key, JsonDeserializable<T> deserializable) {
        Intrinsics3.m34267g(key, "key");
        Intrinsics3.m34267g(deserializable, "deserializable");
        return mo13975m(key, new b(deserializable));
    }
}
