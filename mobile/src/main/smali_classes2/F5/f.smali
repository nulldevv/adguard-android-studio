.class public final LF5/f;
.super Ljava/lang/Object;
.source "Localization.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LF5/f;",
        "",
        "LF5/d;",
        "connector",
        "<init>",
        "(LF5/d;)V",
        "LF5/e;",
        "a",
        "()LF5/e;",
        "b",
        "LF5/d;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LF5/d;


# direct methods
.method public constructor <init>(LF5/d;)V
    .locals 1

    .line 1
    const-string v0, "connector"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LF5/f;->a:LF5/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()LF5/e;
    .locals 1

    .line 1
    iget-object v0, p0, LF5/f;->a:LF5/d;

    .line 2
    .line 3
    invoke-interface {v0}, LF5/d;->a()LF5/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final b()LF5/e;
    .locals 1

    .line 1
    iget-object v0, p0, LF5/f;->a:LF5/d;

    .line 2
    .line 3
    invoke-interface {v0}, LF5/d;->b()LF5/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
