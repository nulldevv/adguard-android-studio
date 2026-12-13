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
/* JADX INFO: loaded from: classes3.dex */
public final class ViewHierarchyNode2 implements JsonSerializable3 {

    /* JADX INFO: renamed from: e */
    public String f35453e;

    /* JADX INFO: renamed from: i */
    public String f35454i;

    /* JADX INFO: renamed from: j */
    public String f35455j;

    /* JADX INFO: renamed from: k */
    public String f35456k;

    /* JADX INFO: renamed from: l */
    public Double f35457l;

    /* JADX INFO: renamed from: m */
    public Double f35458m;

    /* JADX INFO: renamed from: n */
    public Double f35459n;

    /* JADX INFO: renamed from: o */
    public Double f35460o;

    /* JADX INFO: renamed from: p */
    public String f35461p;

    /* JADX INFO: renamed from: q */
    public Double f35462q;

    /* JADX INFO: renamed from: r */
    public List<ViewHierarchyNode2> f35463r;

    /* JADX INFO: renamed from: s */
    public Map<String, Object> f35464s;

    /* JADX INFO: renamed from: io.sentry.protocol.D$a */
    /* JADX INFO: compiled from: ViewHierarchyNode.java */
    public static final class a implements JsonDeserializer2<ViewHierarchyNode2> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ViewHierarchyNode2 mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            ViewHierarchyNode2 viewHierarchyNode2 = new ViewHierarchyNode2();
            objectReader2.mo30292m();
            HashMap map = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "rendering_system":
                        viewHierarchyNode2.f35453e = objectReader2.mo30282P();
                        break;
                    case "identifier":
                        viewHierarchyNode2.f35455j = objectReader2.mo30282P();
                        break;
                    case "height":
                        viewHierarchyNode2.f35458m = objectReader2.mo30285Y();
                        break;
                    case "x":
                        viewHierarchyNode2.f35459n = objectReader2.mo30285Y();
                        break;
                    case "y":
                        viewHierarchyNode2.f35460o = objectReader2.mo30285Y();
                        break;
                    case "tag":
                        viewHierarchyNode2.f35456k = objectReader2.mo30282P();
                        break;
                    case "type":
                        viewHierarchyNode2.f35454i = objectReader2.mo30282P();
                        break;
                    case "alpha":
                        viewHierarchyNode2.f35462q = objectReader2.mo30285Y();
                        break;
                    case "width":
                        viewHierarchyNode2.f35457l = objectReader2.mo30285Y();
                        break;
                    case "children":
                        viewHierarchyNode2.f35463r = objectReader2.mo30278H0(iLogger, this);
                        break;
                    case "visibility":
                        viewHierarchyNode2.f35461p = objectReader2.mo30282P();
                        break;
                    default:
                        if (map == null) {
                            map = new HashMap();
                        }
                        objectReader2.mo30284T(iLogger, map, strMo30286a0);
                        break;
                }
            }
            objectReader2.mo30291k();
            viewHierarchyNode2.m31947q(map);
            return viewHierarchyNode2;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m31942l(Double d10) {
        this.f35462q = d10;
    }

    /* JADX INFO: renamed from: m */
    public void m31943m(List<ViewHierarchyNode2> list) {
        this.f35463r = list;
    }

    /* JADX INFO: renamed from: n */
    public void m31944n(Double d10) {
        this.f35458m = d10;
    }

    /* JADX INFO: renamed from: o */
    public void m31945o(String str) {
        this.f35455j = str;
    }

    /* JADX INFO: renamed from: p */
    public void m31946p(String str) {
        this.f35454i = str;
    }

    /* JADX INFO: renamed from: q */
    public void m31947q(Map<String, Object> map) {
        this.f35464s = map;
    }

    /* JADX INFO: renamed from: r */
    public void m31948r(String str) {
        this.f35461p = str;
    }

    /* JADX INFO: renamed from: s */
    public void m31949s(Double d10) {
        this.f35457l = d10;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35453e != null) {
            objectWriter2.mo30313n("rendering_system").mo30302c(this.f35453e);
        }
        if (this.f35454i != null) {
            objectWriter2.mo30313n("type").mo30302c(this.f35454i);
        }
        if (this.f35455j != null) {
            objectWriter2.mo30313n("identifier").mo30302c(this.f35455j);
        }
        if (this.f35456k != null) {
            objectWriter2.mo30313n("tag").mo30302c(this.f35456k);
        }
        if (this.f35457l != null) {
            objectWriter2.mo30313n("width").mo30305f(this.f35457l);
        }
        if (this.f35458m != null) {
            objectWriter2.mo30313n("height").mo30305f(this.f35458m);
        }
        if (this.f35459n != null) {
            objectWriter2.mo30313n("x").mo30305f(this.f35459n);
        }
        if (this.f35460o != null) {
            objectWriter2.mo30313n("y").mo30305f(this.f35460o);
        }
        if (this.f35461p != null) {
            objectWriter2.mo30313n("visibility").mo30302c(this.f35461p);
        }
        if (this.f35462q != null) {
            objectWriter2.mo30313n("alpha").mo30305f(this.f35462q);
        }
        List<ViewHierarchyNode2> list = this.f35463r;
        if (list != null && !list.isEmpty()) {
            objectWriter2.mo30313n("children").mo30306g(iLogger, this.f35463r);
        }
        Map<String, Object> map = this.f35464s;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35464s.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    /* JADX INFO: renamed from: t */
    public void m31950t(Double d10) {
        this.f35459n = d10;
    }

    /* JADX INFO: renamed from: u */
    public void m31951u(Double d10) {
        this.f35460o = d10;
    }
}
