.class public final LA4/D;
.super LA4/F;
.source "ViewInfos.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000c\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LA4/D;",
        "LA4/F;",
        "Li5/d;",
        "textLambda",
        "",
        "styleId",
        "<init>",
        "(Li5/d;I)V",
        "c",
        "Li5/d;",
        "e",
        "()Li5/d;",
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
.field public final c:Li5/d;

.field public final d:I


# direct methods
.method public constructor <init>(Li5/d;I)V
    .locals 4

    .line 1
    const-string v0, "textLambda"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LA4/F$a;->Title:LA4/F$a;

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
    iput-object p1, p0, LA4/D;->c:Li5/d;

    .line 15
    .line 16
    iput p2, p0, LA4/D;->d:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, LA4/D;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public final e()Li5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LA4/D;->c:Li5/d;

    .line 2
    .line 3
    return-object v0
.end method
