package X0;

/** IndexAssistant.kt */
public final class g {
    public final k3.a a;

    public g(k3.a dbAdapter) {
        kotlin.jvm.internal.p.f((Object) dbAdapter, "dbAdapter");
        this.a = dbAdapter;
    }

    public final void a() {
        k3.a item = this.a;
        r1.c item2 = r1.c.c;
        h3.e item3 = item.t((k3.d) item2);
        Object object = item3.a();
        Boolean item4 = Boolean.TRUE;
        boolean flag = kotlin.jvm.internal.p.a(object, (Object) item4);
        if (flag) {
            k3.a item5 = this.a;
            X0.g$a item6 = X0.g$a.IdxAverageTime;
            String text = item6.getKey();
            r1.b item7 = r1.b.TableName;
            String text2 = item7.getKey();
            r1.b item8 = r1.b.ColumnAverageTime;
            String text3 = item8.getKey();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CREATE INDEX IF NOT EXISTS ");
            stringBuilder.append(text);
            stringBuilder.append(" ON ");
            stringBuilder.append(text2);
            stringBuilder.append("(");
            stringBuilder.append(text3);
            stringBuilder.append(")");
            String text4 = stringBuilder.toString();
            item5.F0(text4);
            k3.a item9 = this.a;
            X0.g$a item10 = X0.g$a.IdxCompanyId;
            String text5 = item10.getKey();
            String text6 = item7.getKey();
            r1.b item11 = r1.b.ColumnServerAddress;
            String text7 = item11.getKey();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CREATE INDEX IF NOT EXISTS ");
            stringBuilder2.append(text5);
            stringBuilder2.append(" ON ");
            stringBuilder2.append(text6);
            stringBuilder2.append("(GET_COMPANY_ID(");
            stringBuilder2.append(text7);
            stringBuilder2.append("))");
            String text8 = stringBuilder2.toString();
            item9.F0(text8);
            k3.a item12 = this.a;
            X0.g$a item13 = X0.g$a.IdxCompanyDomain;
            String text9 = item13.getKey();
            String text10 = item7.getKey();
            String text11 = item11.getKey();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("CREATE INDEX IF NOT EXISTS ");
            stringBuilder3.append(text9);
            stringBuilder3.append(" ON ");
            stringBuilder3.append(text10);
            stringBuilder3.append("(GET_COMPANY_DOMAIN(");
            stringBuilder3.append(text11);
            stringBuilder3.append("))");
            String text12 = stringBuilder3.toString();
            item12.F0(text12);
            k3.a item14 = this.a;
            X0.g$a item15 = X0.g$a.IdxPackageName;
            String text13 = item15.getKey();
            String text14 = item7.getKey();
            r1.b item16 = r1.b.ColumnPackageName;
            String text15 = item16.getKey();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("CREATE INDEX IF NOT EXISTS ");
            stringBuilder4.append(text13);
            stringBuilder4.append(" ON ");
            stringBuilder4.append(text14);
            stringBuilder4.append("(");
            stringBuilder4.append(text15);
            stringBuilder4.append(")");
            String text16 = stringBuilder4.toString();
            item14.F0(text16);
            return;
        }
    }

    public final void b() {
        k3.a item = this.a;
        r1.c item2 = r1.c.c;
        h3.e item3 = item.t((k3.d) item2);
        Object object = item3.a();
        Boolean item4 = Boolean.TRUE;
        boolean flag = kotlin.jvm.internal.p.a(object, (Object) item4);
        if (flag) {
            k3.a item5 = this.a;
            X0.g$a item6 = X0.g$a.IdxCompanyId;
            String text = item6.getKey();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DROP INDEX IF EXISTS ");
            stringBuilder.append(text);
            String text2 = stringBuilder.toString();
            item5.F0(text2);
            k3.a item7 = this.a;
            X0.g$a item8 = X0.g$a.IdxAverageTime;
            String text3 = item8.getKey();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DROP INDEX IF EXISTS ");
            stringBuilder2.append(text3);
            String text4 = stringBuilder2.toString();
            item7.F0(text4);
            k3.a item9 = this.a;
            X0.g$a item10 = X0.g$a.IdxCompanyDomain;
            String text5 = item10.getKey();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("DROP INDEX IF EXISTS ");
            stringBuilder3.append(text5);
            String text6 = stringBuilder3.toString();
            item9.F0(text6);
            k3.a item11 = this.a;
            X0.g$a item12 = X0.g$a.IdxPackageName;
            String text7 = item12.getKey();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("DROP INDEX IF EXISTS ");
            stringBuilder4.append(text7);
            String text8 = stringBuilder4.toString();
            item11.F0(text8);
            return;
        }
    }
}
