.class public final LL6/A$e;
.super Lkotlin/jvm/internal/r;
.source "KPropertyImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL6/A;-><init>(LL6/n;Ljava/lang/String;Ljava/lang/String;LR6/V;Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LR6/V;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001\"\u0006\u0008\u0000\u0010\u0000 \u0001H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "V",
        "LR6/V;",
        "kotlin.jvm.PlatformType",
        "a",
        "()LR6/V;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LL6/A;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LL6/A<",
            "TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LL6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/A<",
            "+TV;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LL6/A$e;->e:LL6/A;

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
.method public final a()LR6/V;
    .locals 3

    .line 1
    iget-object v0, p0, LL6/A$e;->e:LL6/A;

    .line 2
    .line 3
    invoke-virtual {v0}, LL6/A;->D()LL6/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LL6/A$e;->e:LL6/A;

    .line 8
    .line 9
    invoke-virtual {v1}, LL6/A;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, LL6/A$e;->e:LL6/A;

    .line 14
    .line 15
    invoke-virtual {v2}, LL6/A;->P()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v0, v1, v2}, LL6/n;->B(Ljava/lang/String;Ljava/lang/String;)LR6/V;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL6/A$e;->a()LR6/V;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
