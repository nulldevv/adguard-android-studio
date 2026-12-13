.class public final Lz4/b;
.super Ljava/lang/Object;
.source "HprofDumpDirectoryPathProviderImpl.kt"

# interfaces
.implements Lz4/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz4/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Lz4/b;",
        "Lz4/a;",
        "Ls3/d;",
        "fsAdapter",
        "<init>",
        "(Ls3/d;)V",
        "Lo3/c;",
        "a",
        "()Lo3/c;",
        "Ls3/d;",
        "b",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final b:Lz4/b$a;


# instance fields
.field public final a:Ls3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz4/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lz4/b$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lz4/b;->b:Lz4/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ls3/d;)V
    .locals 1

    .line 1
    const-string v0, "fsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lz4/b;->a:Ls3/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a()Lo3/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lz4/b;->a:Ls3/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lo3/a;->e()Lo3/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    const-string v1, "dump"

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lo3/c;->b(Ljava/lang/String;)Lo3/c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lz4/b;->a:Ls3/d;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Lo3/a;->r(Lo3/c;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    iget-object v1, p0, Lz4/b;->a:Ls3/d;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lo3/a;->n(Lo3/c;)Lo3/c;

    .line 28
    .line 29
    .line 30
    :cond_1
    return-object v0
.end method
