.class public final LP2/c$a;
.super Lkotlin/jvm/internal/r;
.source "UpdateManager.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/c;-><init>(Lp2/M;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lq2/c<",
        "Lm6/E;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lq2/c;",
        "Lm6/E;",
        "a",
        "()Lq2/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lp2/M;


# direct methods
.method public constructor <init>(Lp2/M;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/c$a;->e:Lp2/M;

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
.method public final a()Lq2/c;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lq2/c<",
            "Lm6/E;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lq2/c;

    .line 2
    .line 3
    iget-object v1, p0, LP2/c$a;->e:Lp2/M;

    .line 4
    .line 5
    sget-object v2, Lm2/b$c;->b:Lm2/b$c;

    .line 6
    .line 7
    sget-object v3, Lq2/a;->Default:Lq2/a;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, Lq2/c;-><init>(Lp2/M;Lm2/b;Lq2/a;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP2/c$a;->a()Lq2/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
