.class public final Lo3/b;
.super Lo3/g;
.source "FlowMessages.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lo3/b;",
        "Lo3/g;",
        "Lo3/e;",
        "flow",
        "<init>",
        "(Lo3/e;)V",
        "b",
        "Lo3/e;",
        "()Lo3/e;",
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
.field public final b:Lo3/e;


# direct methods
.method public constructor <init>(Lo3/e;)V
    .locals 2

    .line 1
    const-string v0, "flow"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Cancel all and enqueue flow"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {p0, v0, v1}, Lo3/g;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, Lo3/b;->b:Lo3/e;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b()Lo3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lo3/b;->b:Lo3/e;

    .line 2
    .line 3
    return-object v0
.end method
