package p488x8;

import androidx.core.os.EnvironmentCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: x8.K0, reason: use source file name */
/* JADX INFO: compiled from: SetResponse.java */
/* JADX INFO: loaded from: classes3.dex */
public class SetResponse {

    /* JADX INFO: renamed from: c */
    public static final SetResponse f21456c = new SetResponse(0);

    /* JADX INFO: renamed from: d */
    public static final SetResponse f21457d = new SetResponse(1);

    /* JADX INFO: renamed from: e */
    public static final SetResponse f21458e = new SetResponse(2);

    /* JADX INFO: renamed from: a */
    public int f21459a;

    /* JADX INFO: renamed from: b */
    public Object f21460b;

    public SetResponse() {
    }

    /* JADX INFO: renamed from: k */
    public static SetResponse m25832k(int i9) {
        switch (i9) {
            case 0:
                return f21456c;
            case 1:
                return f21457d;
            case 2:
                return f21458e;
            case 3:
            case 4:
            case 5:
            case 6:
                SetResponse setResponse = new SetResponse();
                setResponse.f21459a = i9;
                setResponse.f21460b = null;
                return setResponse;
            default:
                throw new IllegalArgumentException("invalid type");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25833a(RRset rRset) {
        if (this.f21460b == null) {
            this.f21460b = new ArrayList();
        }
        ((List) this.f21460b).add(rRset);
    }

    /* JADX INFO: renamed from: b */
    public RRset[] m25834b() {
        if (this.f21459a != 6) {
            return null;
        }
        List list = (List) this.f21460b;
        return (RRset[]) list.toArray(new RRset[list.size()]);
    }

    /* JADX INFO: renamed from: c */
    public CNAMERecord m25835c() {
        return (CNAMERecord) ((RRset) this.f21460b).m26042d();
    }

    /* JADX INFO: renamed from: d */
    public DNAMERecord m25836d() {
        return (DNAMERecord) ((RRset) this.f21460b).m26042d();
    }

    /* JADX INFO: renamed from: e */
    public boolean m25837e() {
        return this.f21459a == 4;
    }

    /* JADX INFO: renamed from: f */
    public boolean m25838f() {
        return this.f21459a == 5;
    }

    /* JADX INFO: renamed from: g */
    public boolean m25839g() {
        return this.f21459a == 3;
    }

    /* JADX INFO: renamed from: h */
    public boolean m25840h() {
        return this.f21459a == 1;
    }

    /* JADX INFO: renamed from: i */
    public boolean m25841i() {
        return this.f21459a == 2;
    }

    /* JADX INFO: renamed from: j */
    public boolean m25842j() {
        return this.f21459a == 6;
    }

    public String toString() {
        switch (this.f21459a) {
            case 0:
                return EnvironmentCompat.MEDIA_UNKNOWN;
            case 1:
                return "NXDOMAIN";
            case 2:
                return "NXRRSET";
            case 3:
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("delegation: ");
                stringBuffer.append(this.f21460b);
                return stringBuffer.toString();
            case 4:
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("CNAME: ");
                stringBuffer2.append(this.f21460b);
                return stringBuffer2.toString();
            case 5:
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("DNAME: ");
                stringBuffer3.append(this.f21460b);
                return stringBuffer3.toString();
            case 6:
                return "successful";
            default:
                throw new IllegalStateException();
        }
    }

    public SetResponse(int i9, RRset rRset) {
        if (i9 < 0 || i9 > 6) {
            throw new IllegalArgumentException("invalid type");
        }
        this.f21459a = i9;
        this.f21460b = rRset;
    }

    public SetResponse(int i9) {
        if (i9 >= 0 && i9 <= 6) {
            this.f21459a = i9;
            this.f21460b = null;
            return;
        }
        throw new IllegalArgumentException("invalid type");
    }
}
