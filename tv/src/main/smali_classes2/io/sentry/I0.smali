.class public final Lio/sentry/I0;
.super Ljava/lang/Object;
.source "NoOpTransaction.java"

# interfaces
.implements Lio/sentry/b0;


# static fields
.field public static final a:Lio/sentry/I0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/I0;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/I0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/I0;->a:Lio/sentry/I0;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static y()Lio/sentry/I0;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/I0;->a:Lio/sentry/I0;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Lio/sentry/P2;)V
    .locals 0

    .line 1
    return-void
.end method

.method public b()Lio/sentry/V2;
    .locals 3

    .line 1
    new-instance v0, Lio/sentry/V2;

    .line 2
    .line 3
    sget-object v1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lio/sentry/V2;-><init>(Lio/sentry/protocol/r;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public c(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public d()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public e(Lio/sentry/P2;ZLio/sentry/C;)V
    .locals 0

    .line 1
    return-void
.end method

.method public f(Lio/sentry/z1;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public g(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Lio/sentry/P2;)V
    .locals 0

    .line 1
    return-void
.end method

.method public i(Ljava/lang/String;Ljava/lang/String;Lio/sentry/z1;Lio/sentry/e0;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public j()V
    .locals 0

    .line 1
    return-void
.end method

.method public k(Ljava/lang/String;Ljava/lang/Number;Lio/sentry/u0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public l()Lio/sentry/K2;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public m(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public n()Lio/sentry/protocol/r;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 2
    .line 3
    return-object v0
.end method

.method public o(Ljava/lang/String;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public p()V
    .locals 0

    .line 1
    return-void
.end method

.method public q()Lio/sentry/L2;
    .locals 7

    .line 1
    new-instance v6, Lio/sentry/L2;

    .line 2
    .line 3
    sget-object v1, Lio/sentry/protocol/r;->i:Lio/sentry/protocol/r;

    .line 4
    .line 5
    sget-object v2, Lio/sentry/N2;->i:Lio/sentry/N2;

    .line 6
    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const-string v3, "op"

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    invoke-direct/range {v0 .. v5}, Lio/sentry/L2;-><init>(Lio/sentry/protocol/r;Lio/sentry/N2;Ljava/lang/String;Lio/sentry/N2;Lio/sentry/X2;)V

    .line 13
    .line 14
    .line 15
    return-object v6
.end method

.method public r()Lio/sentry/P2;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public s()Lio/sentry/z1;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/k2;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/k2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public t(Ljava/lang/String;Ljava/lang/Number;)V
    .locals 0

    .line 1
    return-void
.end method

.method public u(Lio/sentry/P2;Lio/sentry/z1;)V
    .locals 0

    .line 1
    return-void
.end method

.method public v(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/a0;
    .locals 0

    .line 1
    invoke-static {}, Lio/sentry/H0;->y()Lio/sentry/H0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public w()Lio/sentry/protocol/A;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/protocol/A;->CUSTOM:Lio/sentry/protocol/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Lio/sentry/z1;
    .locals 1

    .line 1
    new-instance v0, Lio/sentry/k2;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/k2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
