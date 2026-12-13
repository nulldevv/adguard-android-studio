.class public final Lm3/m$d;
.super Lkotlin/jvm/internal/r;
.source "DefaultThreading.android.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm3/m;-><init>(Lkotlin/jvm/functions/Function2;J)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Lm3/z;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm3/z;",
        "a",
        "()Lm3/z;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lm3/m;


# direct methods
.method public constructor <init>(Lm3/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm3/m$d;->e:Lm3/m;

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
.method public final a()Lm3/z;
    .locals 4

    .line 1
    new-instance v0, Lm3/z;

    .line 2
    .line 3
    iget-object v1, p0, Lm3/m$d;->e:Lm3/m;

    .line 4
    .line 5
    invoke-static {v1}, Lm3/m;->e(Lm3/m;)Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lm3/m$d$a;

    .line 10
    .line 11
    iget-object v3, p0, Lm3/m$d;->e:Lm3/m;

    .line 12
    .line 13
    invoke-static {v3}, Lm3/m;->f(Lm3/m;)Le7/g;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-direct {v2, v3}, Lm3/m$d$a;-><init>(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v0, v1, v2}, Lm3/z;-><init>(Lkotlin/jvm/functions/Function2;Lt7/a;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm3/m$d;->a()Lm3/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
