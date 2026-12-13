.class public final Lq3/i$i;
.super Lkotlin/jvm/internal/r;
.source "MigrationManagerImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq3/i;->q(Lq3/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LX2/e;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LX2/e;",
        "Lm6/E;",
        "a",
        "(LX2/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lq3/n;


# direct methods
.method public constructor <init>(Lq3/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq3/i$i;->e:Lq3/n;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LX2/e;)V
    .locals 2

    .line 1
    const-string v0, "$this$tablePrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "A point to go through"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LX2/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lq3/i$i$a;

    .line 12
    .line 13
    iget-object v1, p0, Lq3/i$i;->e:Lq3/n;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Lq3/i$i$a;-><init>(Lq3/n;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, LX2/e;->i(LB6/a;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lq3/i$i$b;

    .line 22
    .line 23
    iget-object v1, p0, Lq3/i$i;->e:Lq3/n;

    .line 24
    .line 25
    invoke-direct {v0, v1}, Lq3/i$i$b;-><init>(Lq3/n;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, LX2/e;->i(LB6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LX2/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lq3/i$i;->a(LX2/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
