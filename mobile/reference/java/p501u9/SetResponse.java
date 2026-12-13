package p501u9;

import androidx.core.os.EnvironmentCompat;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: u9.K0, reason: use source file name */
/* JADX INFO: compiled from: SetResponse.java */
/* JADX INFO: loaded from: classes3.dex */
public class SetResponse {

    /* JADX INFO: renamed from: c */
    public static final SetResponse f40364c = new SetResponse(0);

    /* JADX INFO: renamed from: d */
    public static final SetResponse f40365d = new SetResponse(1);

    /* JADX INFO: renamed from: e */
    public static final SetResponse f40366e = new SetResponse(2);

    /* JADX INFO: renamed from: a */
    public int f40367a;

    /* JADX INFO: renamed from: b */
    public Object f40368b;

    public SetResponse() {
    }

    /* JADX INFO: renamed from: k */
    public static SetResponse m38520k(int i10) {
        switch (i10) {
            case 0:
                return f40364c;
            case 1:
                return f40365d;
            case 2:
                return f40366e;
            case 3:
            case 4:
            case 5:
            case 6:
                SetResponse setResponse = new SetResponse();
                setResponse.f40367a = i10;
                setResponse.f40368b = null;
                return setResponse;
            default:
                throw new IllegalArgumentException("invalid type");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38521a(RRset rRset) {
        if (this.f40368b == null) {
            this.f40368b = new ArrayList();
        }
        ((List) this.f40368b).add(rRset);
    }

    /* JADX INFO: renamed from: b */
    public RRset[] m38522b() {
        if (this.f40367a != 6) {
            return null;
        }
        List list = (List) this.f40368b;
        return (RRset[]) list.toArray(new RRset[list.size()]);
    }

    /* JADX INFO: renamed from: c */
    public CNAMERecord m38523c() {
        return (CNAMERecord) ((RRset) this.f40368b).m38730d();
    }

    /* JADX INFO: renamed from: d */
    public DNAMERecord m38524d() {
        return (DNAMERecord) ((RRset) this.f40368b).m38730d();
    }

    /* JADX INFO: renamed from: e */
    public boolean m38525e() {
        return this.f40367a == 4;
    }

    /* JADX INFO: renamed from: f */
    public boolean m38526f() {
        return this.f40367a == 5;
    }

    /* JADX INFO: renamed from: g */
    public boolean m38527g() {
        return this.f40367a == 3;
    }

    /* JADX INFO: renamed from: h */
    public boolean m38528h() {
        return this.f40367a == 1;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38529i() {
        return this.f40367a == 2;
    }

    /* JADX INFO: renamed from: j */
    public boolean m38530j() {
        return this.f40367a == 6;
    }

    public String toString() {
        switch (this.f40367a) {
            case 0:
                return EnvironmentCompat.MEDIA_UNKNOWN;
            case 1:
                return "NXDOMAIN";
            case 2:
                return "NXRRSET";
            case 3:
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("delegation: ");
                stringBuffer.append(this.f40368b);
                return stringBuffer.toString();
            case 4:
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("CNAME: ");
                stringBuffer2.append(this.f40368b);
                return stringBuffer2.toString();
            case 5:
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("DNAME: ");
                stringBuffer3.append(this.f40368b);
                return stringBuffer3.toString();
            case 6:
                return "successful";
            default:
                throw new IllegalStateException();
        }
    }

    public SetResponse(int i10, RRset rRset) {
        if (i10 < 0 || i10 > 6) {
            throw new IllegalArgumentException("invalid type");
        }
        this.f40367a = i10;
        this.f40368b = rRset;
    }

    public SetResponse(int i10) {
        if (i10 >= 0 && i10 <= 6) {
            this.f40367a = i10;
            this.f40368b = null;
            return;
        }
        throw new IllegalArgumentException("invalid type");
    }
}
