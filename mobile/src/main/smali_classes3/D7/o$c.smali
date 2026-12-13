.class public final LD7/o$c;
.super Lkotlin/jvm/internal/r;
.source "KFunctionImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LD7/o;-><init>(LD7/n;Ljava/lang/String;Ljava/lang/String;LJ7/y;Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LJ7/y;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LJ7/y;",
        "kotlin.jvm.PlatformType",
        "a",
        "()LJ7/y;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LD7/o;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LD7/o;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LD7/o$c;->e:LD7/o;

    .line 2
    .line 3
    iput-object p2, p0, LD7/o$c;->i:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()LJ7/y;
    .locals 3

    .line 1
    iget-object v0, p0, LD7/o$c;->e:LD7/o;

    .line 2
    .line 3
    invoke-virtual {v0}, LD7/o;->D()LD7/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LD7/o$c;->i:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LD7/o$c;->e:LD7/o;

    .line 10
    .line 11
    invoke-static {v2}, LD7/o;->N(LD7/o;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v0, v1, v2}, LD7/n;->z(Ljava/lang/String;Ljava/lang/String;)LJ7/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LD7/o$c;->a()LJ7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
