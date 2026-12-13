package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.protocol.D, reason: use source file name */
/* JADX INFO: compiled from: ViewHierarchyNode.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewHierarchyNode2 implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f15601e;

    /* JADX INFO: renamed from: i */
    public String f15602i;

    /* JADX INFO: renamed from: j */
    public String f15603j;

    /* JADX INFO: renamed from: k */
    public String f15604k;

    /* JADX INFO: renamed from: l */
    public Double f15605l;

    /* JADX INFO: renamed from: m */
    public Double f15606m;

    /* JADX INFO: renamed from: n */
    public Double f15607n;

    /* JADX INFO: renamed from: o */
    public Double f15608o;

    /* JADX INFO: renamed from: p */
    public String f15609p;

    /* JADX INFO: renamed from: q */
    public Double f15610q;

    /* JADX INFO: renamed from: r */
    public List<ViewHierarchyNode2> f15611r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f15612s;

    /* JADX INFO: renamed from: io.sentry.protocol.D$a */
    /* JADX INFO: compiled from: ViewHierarchyNode.java */
    public static final class a implements JsonDeserializer2<ViewHierarchyNode2> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ViewHierarchyNode2 mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            ViewHierarchyNode2 viewHierarchyNode2 = new ViewHierarchyNode2();
            objectReader2.mo16110l();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "rendering_system":
                        viewHierarchyNode2.f15601e = objectReader2.mo16100P();
                        break;
                    case "identifier":
                        viewHierarchyNode2.f15603j = objectReader2.mo16100P();
                        break;
                    case "height":
                        viewHierarchyNode2.f15606m = objectReader2.mo16103Y();
                        break;
                    case "x":
                        viewHierarchyNode2.f15607n = objectReader2.mo16103Y();
                        break;
                    case "y":
                        viewHierarchyNode2.f15608o = objectReader2.mo16103Y();
                        break;
                    case "tag":
                        viewHierarchyNode2.f15604k = objectReader2.mo16100P();
                        break;
                    case "type":
                        viewHierarchyNode2.f15602i = objectReader2.mo16100P();
                        break;
                    case "alpha":
                        viewHierarchyNode2.f15610q = objectReader2.mo16103Y();
                        break;
                    case "width":
                        viewHierarchyNode2.f15605l = objectReader2.mo16103Y();
                        break;
                    case "children":
                        viewHierarchyNode2.f15611r = objectReader2.mo16095C0(iLogger, this);
                        break;
                    case "visibility":
                        viewHierarchyNode2.f15609p = objectReader2.mo16100P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo16102V(iLogger, map, strMo16104Z);
                        break;
                }
            }
            objectReader2.mo16109j();
            viewHierarchyNode2.m17767q(map);
            return viewHierarchyNode2;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m17762l(Double d9) {
        this.f15610q = d9;
    }

    /* JADX INFO: renamed from: m */
    public void m17763m(List<ViewHierarchyNode2> list) {
        this.f15611r = list;
    }

    /* JADX INFO: renamed from: n */
    public void m17764n(Double d9) {
        this.f15606m = d9;
    }

    /* JADX INFO: renamed from: o */
    public void m17765o(String str) {
        this.f15603j = str;
    }

    /* JADX INFO: renamed from: p */
    public void m17766p(String str) {
        this.f15602i = str;
    }

    /* JADX INFO: renamed from: q */
    public void m17767q(Map<String, Object> map) {
        this.f15612s = map;
    }

    /* JADX INFO: renamed from: r */
    public void m17768r(String str) {
        this.f15609p = str;
    }

    /* JADX INFO: renamed from: s */
    public void m17769s(Double d9) {
        this.f15605l = d9;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15601e != null) {
            objectWriter2.mo16133n("rendering_system").mo16122c(this.f15601e);
        }
        if (this.f15602i != null) {
            objectWriter2.mo16133n("type").mo16122c(this.f15602i);
        }
        if (this.f15603j != null) {
            objectWriter2.mo16133n("identifier").mo16122c(this.f15603j);
        }
        if (this.f15604k != null) {
            objectWriter2.mo16133n("tag").mo16122c(this.f15604k);
        }
        if (this.f15605l != null) {
            objectWriter2.mo16133n("width").mo16125f(this.f15605l);
        }
        if (this.f15606m != null) {
            objectWriter2.mo16133n("height").mo16125f(this.f15606m);
        }
        if (this.f15607n != null) {
            objectWriter2.mo16133n("x").mo16125f(this.f15607n);
        }
        if (this.f15608o != null) {
            objectWriter2.mo16133n("y").mo16125f(this.f15608o);
        }
        if (this.f15609p != null) {
            objectWriter2.mo16133n("visibility").mo16122c(this.f15609p);
        }
        if (this.f15610q != null) {
            objectWriter2.mo16133n("alpha").mo16125f(this.f15610q);
        }
        List<ViewHierarchyNode2> list = this.f15611r;
        if (list != null && !list.isEmpty()) {
            objectWriter2.mo16133n("children").mo16126g(iLogger, this.f15611r);
        }
        Map<String, Object> map = this.f15612s;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15612s.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    /* JADX INFO: renamed from: t */
    public void m17770t(Double d9) {
        this.f15607n = d9;
    }

    /* JADX INFO: renamed from: u */
    public void m17771u(Double d9) {
        this.f15608o = d9;
    }
}
