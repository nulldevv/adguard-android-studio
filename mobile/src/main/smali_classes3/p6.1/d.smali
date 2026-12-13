.class public final Lp6/d;
.super Ljava/lang/Object;
.source "StreamingAeadConfig.java"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Lo6/P;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:Lo6/P;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lp6/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lp6/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lp6/a;->d()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lp6/d;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, Lp6/b;

    .line 13
    .line 14
    invoke-direct {v0}, Lp6/b;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lp6/b;->d()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lp6/d;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {}, Lo6/P;->W()Lo6/P;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lp6/d;->c:Lo6/P;

    .line 28
    .line 29
    invoke-static {}, Lo6/P;->W()Lo6/P;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lp6/d;->d:Lo6/P;

    .line 34
    .line 35
    :try_start_0
    invoke-static {}, Lp6/d;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception v0

    .line 40
    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    .line 41
    .line 42
    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    throw v1
.end method

.method public static a()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {}, Lp6/d;->b()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b()V
    .locals 1

    .line 1
    invoke-static {}, Lp6/g;->d()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lf6/a;->a()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    invoke-static {v0}, Lp6/a;->p(Z)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Lp6/b;->p(Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
