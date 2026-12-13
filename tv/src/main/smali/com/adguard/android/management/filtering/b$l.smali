.class public final Lcom/adguard/android/management/filtering/b$l;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->O0()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/n<",
        "+",
        "Ljava/lang/Object;",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lm6/n;",
        "",
        "",
        "invoke",
        "()Lm6/n;",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/management/filtering/b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$l;->e:Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$l;->invoke()Lm6/n;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Lm6/n;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lm6/n<",
            "Ljava/lang/Object;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 2
    new-instance v0, Ld2/e;

    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$l;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v1}, Lcom/adguard/android/management/filtering/b;->b2(Lcom/adguard/android/management/filtering/b;)LT2/a;

    move-result-object v1

    invoke-direct {v0, v1}, Ld2/e;-><init>(LT2/a;)V

    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$l;->e:Lcom/adguard/android/management/filtering/b;

    .line 4
    invoke-static {v0}, Lcom/adguard/corelibs/CoreLibs;->performSafeBrowsingUpdate(Lcom/adguard/corelibs/HttpRequestHelper;)Lcom/adguard/corelibs/CoreLibs$UpdateResult;

    move-result-object v2

    .line 5
    invoke-virtual {v0}, Ld2/e;->b()Ljava/lang/Exception;

    move-result-object v0

    invoke-static {v1, v2, v0}, Lcom/adguard/android/management/filtering/b;->h2(Lcom/adguard/android/management/filtering/b;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lcom/adguard/android/management/filtering/a$e;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$l;->e:Lcom/adguard/android/management/filtering/b;

    .line 7
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->X1()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adguard/android/management/filtering/b$d;->a()LF2/n;

    move-result-object v2

    invoke-static {v1, v0}, Lcom/adguard/android/management/filtering/b;->d2(Lcom/adguard/android/management/filtering/b;Lcom/adguard/android/management/filtering/a$e;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 8
    instance-of v2, v0, Lcom/adguard/android/management/filtering/a$e$b;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/adguard/android/management/filtering/a$e$b;

    invoke-virtual {v2}, Lcom/adguard/android/management/filtering/a$e$b;->a()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    add-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Lcom/adguard/android/management/filtering/b;->g3(J)V

    goto :goto_0

    .line 9
    :cond_0
    instance-of v2, v0, Lcom/adguard/android/management/filtering/a$e$c;

    if-eqz v2, :cond_1

    move-object v2, v0

    check-cast v2, Lcom/adguard/android/management/filtering/a$e$c;

    invoke-virtual {v2}, Lcom/adguard/android/management/filtering/a$e$c;->a()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    add-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Lcom/adguard/android/management/filtering/b;->g3(J)V

    goto :goto_0

    .line 10
    :cond_1
    instance-of v2, v0, Lcom/adguard/android/management/filtering/a$e$a;

    if-eqz v2, :cond_2

    const-wide/32 v2, 0x36ee80

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v1, v4, v5}, Lcom/adguard/android/management/filtering/b;->g3(J)V

    .line 11
    :cond_2
    :goto_0
    new-instance v1, Lcom/adguard/android/management/filtering/a$f$a;

    invoke-direct {v1, v0}, Lcom/adguard/android/management/filtering/a$f$a;-><init>(Lcom/adguard/android/management/filtering/a$e;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    return-object v0
.end method
