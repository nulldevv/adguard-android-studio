.class public final Lb1/a;
.super Ljava/lang/Object;
.source "WebmasterIdSupporter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/a$a;,
        Lb1/a$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0018\u0000 \u00182\u00020\u0001:\u0002\u0008\u000bB\u0019\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u000b\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0013\u001a\u0004\u0008\u000e\u0010\u0014\u00a8\u0006\u0019"
    }
    d2 = {
        "Lb1/a;",
        "",
        "",
        "webmasterId",
        "Lx5/c;",
        "buildAuthenticity",
        "<init>",
        "(Ljava/lang/String;Lx5/c;)V",
        "a",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
        "b",
        "Lx5/c;",
        "Lb1/a$b;",
        "c",
        "Lb1/a$b;",
        "knownWebmaster",
        "",
        "d",
        "Z",
        "()Z",
        "adGuardVpnPromotionAllowed",
        "e",
        "cryptoPaymentAllowed",
        "f",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final f:Lb1/a$a;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lx5/c;

.field public final c:Lb1/a$b;

.field public final d:Z

.field public final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lb1/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lb1/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lb1/a;->f:Lb1/a$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lx5/c;)V
    .locals 1

    .line 1
    const-string v0, "buildAuthenticity"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb1/a;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lb1/a;->b:Lx5/c;

    .line 12
    .line 13
    sget-object p2, Lb1/a$b;->Companion:Lb1/a$b$a;

    .line 14
    .line 15
    invoke-virtual {p2, p1}, Lb1/a$b$a;->a(Ljava/lang/String;)Lb1/a$b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lb1/a;->c:Lb1/a$b;

    .line 20
    .line 21
    const/4 p2, 0x1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Lb1/a$b;->getAdGuardVpnPromotionAllowed()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, p2

    .line 30
    :goto_0
    iput-boolean v0, p0, Lb1/a;->d:Z

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1}, Lb1/a$b;->getCryptoPaymentAllowed()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    :cond_1
    iput-boolean p2, p0, Lb1/a;->e:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lb1/a;->b:Lx5/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lx5/c;->a()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lb1/a;->a:Ljava/lang/String;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string v0, "24059"

    .line 19
    .line 20
    :goto_0
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->d:Z

    .line 2
    .line 3
    return v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->e:Z

    .line 2
    .line 3
    return v0
.end method
