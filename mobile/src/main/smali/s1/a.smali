.class public final Ls1/a;
.super Ljava/lang/Object;
.source "BrowserSession.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u0008\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Ls1/a;",
        "",
        "",
        "uid",
        "Ls1/b;",
        "configuration",
        "<init>",
        "(Ljava/lang/String;Ls1/b;)V",
        "a",
        "Ljava/lang/String;",
        "getUid",
        "()Ljava/lang/String;",
        "b",
        "Ls1/b;",
        "()Ls1/b;",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ls1/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ls1/b;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "uid"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "configuration"

    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Ls1/a;->a:Ljava/lang/String;

    .line 16
    .line 17
    iput-object p2, p0, Ls1/a;->b:Ls1/b;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()Ls1/b;
    .locals 1

    .line 1
    iget-object v0, p0, Ls1/a;->b:Ls1/b;

    .line 2
    .line 3
    return-object v0
.end method
