.class public final LM2/n;
.super Ljava/lang/Object;
.source "EventUserAgent.kt"

# interfaces
.implements La3/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM2/n$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0019\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "LM2/n;",
        "La3/b;",
        "LM2/o;",
        "device",
        "LM2/p;",
        "os",
        "<init>",
        "(LM2/o;LM2/p;)V",
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "serialize",
        "(Lf3/b;)V",
        "e",
        "LM2/o;",
        "a",
        "()LM2/o;",
        "i",
        "LM2/p;",
        "b",
        "()LM2/p;",
        "j",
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
.field public static final j:LM2/n$a;


# instance fields
.field public final e:LM2/o;

.field public final i:LM2/p;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LM2/n$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LM2/n$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LM2/n;->j:LM2/n$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LM2/o;LM2/p;)V
    .locals 1

    .line 1
    const-string v0, "os"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LM2/n;->e:LM2/o;

    .line 10
    .line 11
    iput-object p2, p0, LM2/n;->i:LM2/p;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()LM2/o;
    .locals 1

    .line 1
    iget-object v0, p0, LM2/n;->e:LM2/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()LM2/p;
    .locals 1

    .line 1
    iget-object v0, p0, LM2/n;->i:LM2/p;

    .line 2
    .line 3
    return-object v0
.end method

.method public serialize(Lf3/b;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LM2/n;->e:LM2/o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const-string v1, "device"

    .line 11
    .line 12
    invoke-interface {p1, v1, v0}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const-string v0, "os"

    .line 16
    .line 17
    iget-object v1, p0, LM2/n;->i:LM2/p;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1}, Lf3/b;->n(Ljava/lang/String;La3/b;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
