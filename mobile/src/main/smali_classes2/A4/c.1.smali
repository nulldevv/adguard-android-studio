.class public final LA4/c;
.super LA4/i;
.source "ViewInfos.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "LA4/c;",
        "LA4/i;",
        "LE4/d;",
        "viewConfiguration",
        "<init>",
        "(LE4/d;)V",
        "c",
        "LE4/d;",
        "d",
        "()LE4/d;",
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
.field public final c:LE4/d;


# direct methods
.method public constructor <init>(LE4/d;)V
    .locals 1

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
    invoke-direct {p0, v0}, LA4/i;-><init>(LA4/F$a;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LA4/c;->c:LE4/d;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final d()LE4/d;
    .locals 1

    .line 1
    iget-object v0, p0, LA4/c;->c:LE4/d;

    .line 2
    .line 3
    return-object v0
.end method
