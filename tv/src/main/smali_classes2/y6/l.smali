.class public Ly6/l;
.super Ly6/k;
.source "FileTreeWalk.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Ljava/io/File;",
        "Ly6/h;",
        "direction",
        "Ly6/g;",
        "j",
        "(Ljava/io/File;Ly6/h;)Ly6/g;",
        "k",
        "(Ljava/io/File;)Ly6/g;",
        "kotlin-stdlib"
    }
    k = 0x5
    mv = {
        0x1,
        0x9,
        0x0
    }
    xs = "kotlin/io/FilesKt"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly6/k;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final j(Ljava/io/File;Ly6/h;)Ly6/g;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "direction"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ly6/g;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Ly6/g;-><init>(Ljava/io/File;Ly6/h;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public static final k(Ljava/io/File;)Ly6/g;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ly6/h;->BOTTOM_UP:Ly6/h;

    .line 7
    .line 8
    invoke-static {p0, v0}, Ly6/l;->j(Ljava/io/File;Ly6/h;)Ly6/g;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
