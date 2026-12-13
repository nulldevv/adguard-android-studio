.class public final Lm5/f;
.super Ljava/lang/Object;
.source "GridLine.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\"\u0004\u0008\u000b\u0010\u000cR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u0008\u001a\u0004\u0008\u0007\u0010\n\"\u0004\u0008\r\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lm5/f;",
        "",
        "Lm5/e;",
        "startPoint",
        "endPoint",
        "<init>",
        "(Lm5/e;Lm5/e;)V",
        "a",
        "Lm5/e;",
        "b",
        "()Lm5/e;",
        "setStartPoint",
        "(Lm5/e;)V",
        "setEndPoint",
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
.field public a:Lm5/e;

.field public b:Lm5/e;


# direct methods
.method public constructor <init>(Lm5/e;Lm5/e;)V
    .locals 1

    .line 1
    const-string v0, "startPoint"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "endPoint"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lm5/f;->a:Lm5/e;

    .line 15
    .line 16
    iput-object p2, p0, Lm5/f;->b:Lm5/e;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a()Lm5/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lm5/f;->b:Lm5/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Lm5/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lm5/f;->a:Lm5/e;

    .line 2
    .line 3
    return-object v0
.end method
