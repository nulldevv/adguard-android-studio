.class public final synthetic LP2/c$c;
.super Lkotlin/jvm/internal/n;
.source "UpdateManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/c;->b(Ljava/lang/String;LP2/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlin/jvm/functions/Function1<",
        "-",
        "LP2/d;",
        "+",
        "Lm6/E;",
        ">;",
        "LB6/a<",
        "+",
        "Lm6/E;",
        ">;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    .line 1
    const-string v5, "update(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V"

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    const-class v3, LP2/b;

    .line 6
    .line 7
    const-string v4, "update"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    move-object v2, p1

    .line 11
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/n;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    check-cast p2, LB6/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LP2/c$c;->t(Lkotlin/jvm/functions/Function1;LB6/a;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 9
    .line 10
    return-object p1
.end method

.method public final t(Lkotlin/jvm/functions/Function1;LB6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "LP2/d;",
            "Lm6/E;",
            ">;",
            "LB6/a<",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "p0"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "p1"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lkotlin/jvm/internal/d;->receiver:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, LP2/b;

    .line 14
    .line 15
    invoke-interface {v0, p1, p2}, LP2/b;->z0(Lkotlin/jvm/functions/Function1;LB6/a;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
