.class public final Lp2/l$d;
.super Lkotlin/jvm/internal/r;
.source "DefaultThreading.android.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp2/l;-><init>(Lkotlin/jvm/functions/Function2;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lp2/y;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lp2/y;",
        "a",
        "()Lp2/y;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lp2/l;


# direct methods
.method public constructor <init>(Lp2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp2/l$d;->e:Lp2/l;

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
.method public final a()Lp2/y;
    .locals 4

    .line 1
    new-instance v0, Lp2/y;

    .line 2
    .line 3
    iget-object v1, p0, Lp2/l$d;->e:Lp2/l;

    .line 4
    .line 5
    invoke-static {v1}, Lp2/l;->e(Lp2/l;)Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lp2/l$d$a;

    .line 10
    .line 11
    iget-object v3, p0, Lp2/l$d;->e:Lp2/l;

    .line 12
    .line 13
    invoke-static {v3}, Lp2/l;->f(Lp2/l;)Lm6/g;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v2, v3}, Lp2/l$d$a;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Lp2/y;-><init>(Lkotlin/jvm/functions/Function2;LB6/a;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp2/l$d;->a()Lp2/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
