.class public final Lh/e$g;
.super Lkotlin/jvm/internal/r;
.source "CRLiteManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh/e;->O0()Ljava/util/List;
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
.field public final synthetic e:Lh/e;


# direct methods
.method public constructor <init>(Lh/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh/e$g;->e:Lh/e;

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
    invoke-virtual {p0}, Lh/e$g;->invoke()Lm6/n;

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

    iget-object v1, p0, Lh/e$g;->e:Lh/e;

    invoke-static {v1}, Lh/e;->W1(Lh/e;)LT2/a;

    move-result-object v1

    invoke-direct {v0, v1}, Ld2/e;-><init>(LT2/a;)V

    .line 3
    iget-object v1, p0, Lh/e$g;->e:Lh/e;

    .line 4
    invoke-static {v0}, Lcom/adguard/corelibs/CoreLibs;->performCRLiteDBUpdate(Lcom/adguard/corelibs/HttpRequestHelper;)Lcom/adguard/corelibs/CoreLibs$UpdateResult;

    move-result-object v2

    .line 5
    invoke-virtual {v0}, Ld2/e;->b()Ljava/lang/Exception;

    move-result-object v0

    invoke-static {v1, v2, v0}, Lh/e;->Y1(Lh/e;Lcom/adguard/corelibs/CoreLibs$UpdateResult;Ljava/lang/Exception;)Lh/e$b;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lh/e$g;->e:Lh/e;

    .line 7
    invoke-static {}, Lh/e;->S1()LF2/n;

    move-result-object v2

    invoke-static {v1, v0}, Lh/e;->X1(Lh/e;Lh/e$b;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, LF2/n;->debug(Ljava/lang/String;)V

    .line 8
    instance-of v2, v0, Lh/e$b$b;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Lh/e$b$b;

    invoke-virtual {v2}, Lh/e$b$b;->a()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    :goto_0
    add-long/2addr v2, v4

    goto :goto_1

    .line 9
    :cond_0
    instance-of v2, v0, Lh/e$b$c;

    if-eqz v2, :cond_1

    move-object v2, v0

    check-cast v2, Lh/e$b$c;

    invoke-virtual {v2}, Lh/e$b$c;->a()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    goto :goto_0

    .line 10
    :cond_1
    instance-of v2, v0, Lh/e$b$a;

    if-eqz v2, :cond_2

    invoke-static {v1}, Lh/e;->V1(Lh/e;)J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    goto :goto_0

    .line 11
    :goto_1
    invoke-virtual {v1, v2, v3}, Lh/e;->c2(J)V

    .line 12
    new-instance v1, Lh/e$c$a;

    invoke-direct {v1, v0}, Lh/e$c$a;-><init>(Lh/e$b;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lm6/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Lm6/n;

    move-result-object v0

    return-object v0

    .line 13
    :cond_2
    new-instance v0, Lm6/l;

    invoke-direct {v0}, Lm6/l;-><init>()V

    throw v0
.end method
