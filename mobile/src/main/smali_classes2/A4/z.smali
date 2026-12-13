.class public final LA4/z;
.super LA4/F;
.source "ViewInfos.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LA4/F;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010\u0008\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "LA4/z;",
        "T",
        "LA4/F;",
        "LD4/p;",
        "recyclerConfig",
        "<init>",
        "(LD4/p;)V",
        "c",
        "LD4/p;",
        "d",
        "()LD4/p;",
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
.field public final c:LD4/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD4/p<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD4/p;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/p<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "recyclerConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA4/F$a;->Recycler:LA4/F$a;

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
    iput-object p1, p0, LA4/z;->c:LD4/p;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final d()LD4/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LD4/p<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA4/z;->c:LD4/p;

    .line 2
    .line 3
    return-object v0
.end method
