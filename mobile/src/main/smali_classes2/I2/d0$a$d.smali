.class public final LI2/d0$a$d;
.super LI2/d0$a;
.source "UpdatesViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/d0$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "LI2/d0$a$d;",
        "LI2/d0$a;",
        "Li/c;",
        "applicationUpdateResponse",
        "<init>",
        "(Li/c;)V",
        "a",
        "Li/c;",
        "()Li/c;",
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
.field public final a:Li/c;


# direct methods
.method public constructor <init>(Li/c;)V
    .locals 1

    .line 1
    const-string v0, "applicationUpdateResponse"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, LI2/d0$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LI2/d0$a$d;->a:Li/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Li/c;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/d0$a$d;->a:Li/c;

    .line 2
    .line 3
    return-object v0
.end method
