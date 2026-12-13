.class public final LA4/x;
.super LA4/F;
.source "ViewInfos.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\u001d\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\r\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "LA4/x;",
        "LA4/F;",
        "LC4/e;",
        "Ly4/b;",
        "viewPackager",
        "",
        "styleId",
        "<init>",
        "(LC4/e;I)V",
        "c",
        "LC4/e;",
        "e",
        "()LC4/e;",
        "d",
        "I",
        "()I",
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
.field public final c:LC4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC4/e<",
            "Ly4/b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:I


# direct methods
.method public constructor <init>(LC4/e;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/e<",
            "Ly4/b;",
            ">;I)V"
        }
    .end annotation

    .line 1
    const-string v0, "viewPackager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA4/F$a;->Message:LA4/F$a;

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
    iput-object p1, p0, LA4/x;->c:LC4/e;

    .line 15
    .line 16
    iput p2, p0, LA4/x;->d:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, LA4/x;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()LC4/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LC4/e<",
            "Ly4/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA4/x;->c:LC4/e;

    .line 2
    .line 3
    return-object v0
.end method
