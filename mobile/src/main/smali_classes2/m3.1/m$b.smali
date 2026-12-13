.class public final Lm3/m$b;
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
        "Lm3/D;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm3/D;",
        "a",
        "()Lm3/D;"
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
    iput-object p1, p0, Lm3/m$b;->e:Lm3/m;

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
.method public final a()Lm3/D;
    .locals 8

    .line 1
    new-instance v7, Lm3/D;

    .line 2
    .line 3
    iget-object v0, p0, Lm3/m$b;->e:Lm3/m;

    .line 4
    .line 5
    invoke-static {v0}, Lm3/m;->d(Lm3/m;)J

    .line 6
    .line 7
    .line 8
    move-result-wide v3

    .line 9
    iget-object v0, p0, Lm3/m$b;->e:Lm3/m;

    .line 10
    .line 11
    invoke-static {v0}, Lm3/m;->e(Lm3/m;)Lkotlin/jvm/functions/Function2;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    new-instance v6, Lm3/m$b$a;

    .line 16
    .line 17
    iget-object v0, p0, Lm3/m$b;->e:Lm3/m;

    .line 18
    .line 19
    invoke-static {v0}, Lm3/m;->f(Lm3/m;)Le7/g;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {v6, v0}, Lm3/m$b$a;-><init>(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const-string v1, "background"

    .line 27
    .line 28
    const/16 v2, 0xa

    .line 29
    .line 30
    move-object v0, v7

    .line 31
    invoke-direct/range {v0 .. v6}, Lm3/D;-><init>(Ljava/lang/String;IJLkotlin/jvm/functions/Function2;Lt7/a;)V

    .line 32
    .line 33
    .line 34
    return-object v7
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm3/m$b;->a()Lm3/D;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
