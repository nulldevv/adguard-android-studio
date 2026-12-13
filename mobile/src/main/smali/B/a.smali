.class public final LB/a;
.super Ljava/lang/Object;
.source "HomeBasicLevelExperiment.kt"

# interfaces
.implements LK3/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 \u00072\u00020\u0001:\u0001\u0005B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R \u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\n8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000b8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0011\u001a\u0004\u0008\u0005\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "LB/a;",
        "LK3/g;",
        "<init>",
        "()V",
        "",
        "a",
        "Ljava/lang/String;",
        "d",
        "()Ljava/lang/String;",
        "experimentName",
        "",
        "LK3/h;",
        "b",
        "Ljava/util/Set;",
        "c",
        "()Ljava/util/Set;",
        "variants",
        "LK3/h;",
        "()LK3/h;",
        "defaultVariant",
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
.field public static final d:LB/a$a;

.field public static final e:LK3/h;

.field public static final f:LK3/h;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LK3/h;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LK3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LB/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LB/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LB/a;->d:LB/a$a;

    .line 8
    .line 9
    new-instance v0, LK3/h;

    .line 10
    .line 11
    const-string v1, "a_def"

    .line 12
    .line 13
    invoke-direct {v0, v1}, LK3/h;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LB/a;->e:LK3/h;

    .line 17
    .line 18
    new-instance v0, LK3/h;

    .line 19
    .line 20
    const-string v1, "b"

    .line 21
    .line 22
    invoke-direct {v0, v1}, LK3/h;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LB/a;->f:LK3/h;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "AG-57632-home-screen-protection-level"

    .line 5
    .line 6
    iput-object v0, p0, LB/a;->a:Ljava/lang/String;

    .line 7
    .line 8
    sget-object v0, LB/a;->e:LK3/h;

    .line 9
    .line 10
    sget-object v1, LB/a;->f:LK3/h;

    .line 11
    .line 12
    filled-new-array {v0, v1}, [LK3/h;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Lf7/V;->i([Ljava/lang/Object;)Ljava/util/Set;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iput-object v1, p0, LB/a;->b:Ljava/util/Set;

    .line 21
    .line 22
    iput-object v0, p0, LB/a;->c:LK3/h;

    .line 23
    .line 24
    return-void
.end method

.method public static final synthetic e()LK3/h;
    .locals 1

    .line 1
    sget-object v0, LB/a;->f:LK3/h;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()LK3/h;
    .locals 1

    .line 1
    iget-object v0, p0, LB/a;->c:LK3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ljava/lang/String;)LK3/h;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LK3/g$a;->a(LK3/g;Ljava/lang/String;)LK3/h;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "LK3/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LB/a;->b:Ljava/util/Set;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LB/a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
