.class public Lo9/e;
.super Ljava/lang/Object;
.source "MDC.java"


# static fields
.field public static a:Ls9/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    :try_start_0
    invoke-static {}, Lo9/e;->a()Ls9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lo9/e;->a:Ls9/a;
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :catch_0
    move-exception v0

    .line 9
    goto :goto_0

    .line 10
    :catch_1
    move-exception v0

    .line 11
    goto :goto_1

    .line 12
    :goto_0
    const-string v1, "MDC binding unsuccessful."

    .line 13
    .line 14
    invoke-static {v1, v0}, Lq9/l;->d(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    goto :goto_2

    .line 18
    :goto_1
    new-instance v1, Lq9/h;

    .line 19
    .line 20
    invoke-direct {v1}, Lq9/h;-><init>()V

    .line 21
    .line 22
    .line 23
    sput-object v1, Lo9/e;->a:Ls9/a;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    const-string v2, "StaticMDCBinder"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    const-string v0, "Failed to load class \"org.slf4j.impl.StaticMDCBinder\"."

    .line 40
    .line 41
    invoke-static {v0}, Lq9/l;->c(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const-string v0, "Defaulting to no-operation MDCAdapter implementation."

    .line 45
    .line 46
    invoke-static {v0}, Lq9/l;->c(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    const-string v0, "See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details."

    .line 50
    .line 51
    invoke-static {v0}, Lq9/l;->c(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_2
    return-void

    .line 55
    :cond_0
    throw v0
.end method

.method public static a()Ls9/a;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lr9/b;->b()Lr9/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lr9/b;->a()Ls9/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-object v0

    .line 10
    :catch_0
    sget-object v0, Lr9/b;->a:Lr9/b;

    .line 11
    .line 12
    invoke-virtual {v0}, Lr9/b;->a()Ls9/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    sget-object v0, Lo9/e;->a:Ls9/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p0}, Ls9/a;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA"

    .line 15
    .line 16
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v0, "key parameter cannot be null"

    .line 23
    .line 24
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0
.end method

.method public static c()Ls9/a;
    .locals 1

    .line 1
    sget-object v0, Lo9/e;->a:Ls9/a;

    .line 2
    .line 3
    return-object v0
.end method
