.class public final LT2/g$b$b$g;
.super LT2/g$b$b;
.source "RequestDetailsViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LT2/g$b$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LT2/g$b$b<",
        "LG/h$o;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u000e\u0010\u0010R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "LT2/g$b$b$g;",
        "LT2/g$b$b;",
        "LG/h$o;",
        "event",
        "",
        "uid",
        "",
        "label",
        "LH0/a;",
        "originalCertificateInfo",
        "LG/r;",
        "tlsConnectionDetails",
        "<init>",
        "(LG/h$o;Ljava/lang/Integer;Ljava/lang/String;LH0/a;LG/r;)V",
        "d",
        "LH0/a;",
        "()LH0/a;",
        "e",
        "LG/r;",
        "()LG/r;",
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
.field public final d:LH0/a;

.field public final e:LG/r;


# direct methods
.method public constructor <init>(LG/h$o;Ljava/lang/Integer;Ljava/lang/String;LH0/a;LG/r;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "label"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, -0x1

    .line 19
    :goto_0
    invoke-direct {p0, p1, p2, p3}, LT2/g$b$b;-><init>(LG/h;ILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p4, p0, LT2/g$b$b$g;->d:LH0/a;

    .line 23
    .line 24
    iput-object p5, p0, LT2/g$b$b$g;->e:LG/r;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final d()LH0/a;
    .locals 1

    .line 1
    iget-object v0, p0, LT2/g$b$b$g;->d:LH0/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()LG/r;
    .locals 1

    .line 1
    iget-object v0, p0, LT2/g$b$b$g;->e:LG/r;

    .line 2
    .line 3
    return-object v0
.end method
