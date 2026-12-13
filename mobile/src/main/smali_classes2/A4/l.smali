.class public final LA4/l;
.super LA4/F;
.source "ViewInfos.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LA4/l;",
        "LA4/F;",
        "LD4/r;",
        "Ly4/b;",
        "viewConfiguration",
        "<init>",
        "(LD4/r;)V",
        "c",
        "LD4/r;",
        "d",
        "()LD4/r;",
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
.field public final c:LD4/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD4/r<",
            "Ly4/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD4/r;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/r<",
            "Ly4/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "viewConfiguration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA4/F$a;->CustomView:LA4/F$a;

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {p0, v0, v3, v1, v2}, LA4/F;-><init>(LA4/F$a;IILkotlin/jvm/internal/h;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LA4/l;->c:LD4/r;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final d()LD4/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LD4/r<",
            "Ly4/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA4/l;->c:LD4/r;

    .line 2
    .line 3
    return-object v0
.end method
