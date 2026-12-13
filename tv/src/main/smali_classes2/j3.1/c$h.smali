.class public final Lj3/c$h;
.super Lkotlin/jvm/internal/r;
.source "UserFileSystemAdapterBootstrapDecoratorCommonImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj3/c;->j(Ljava/lang/String;)Lo3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lo3/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lo3/c;",
        "a",
        "()Lo3/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lj3/c;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lj3/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj3/c$h;->e:Lj3/c;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/c$h;->i:Ljava/lang/String;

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
.method public final a()Lo3/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lj3/c$h;->e:Lj3/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/c;->x()Lt3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lj3/c$h;->i:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v0, v1}, Lo3/a;->j(Ljava/lang/String;)Lo3/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lj3/c$h;->a()Lo3/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
