.class public final LX2/c$d$a;
.super LX2/c$d;
.source "UserRulesViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX2/c$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001Bo\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u000c\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u000c\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0014\u0010\u0016R\u0017\u0010\r\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0015\u001a\u0004\u0008\u0018\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0015\u001a\u0004\u0008\u0019\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0015\u001a\u0004\u0008\u0017\u0010\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001a\u0010\u001c\u00a8\u0006\u001d"
    }
    d2 = {
        "LX2/c$d$a;",
        "LX2/c$d;",
        "",
        "highLevelFeatureEnabled",
        "LX4/a;",
        "colorStrategy",
        "",
        "",
        "allRules",
        "disabledRules",
        "redirectToKbLink",
        "userFiltersEnabled",
        "dnsFilteringEnabled",
        "manualProxyEnabled",
        "privateDnsEnabled",
        "fakeDnsEnabled",
        "LI0/c;",
        "selectedProxy",
        "<init>",
        "(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZZLI0/c;)V",
        "g",
        "Z",
        "()Z",
        "h",
        "i",
        "j",
        "k",
        "LI0/c;",
        "()LI0/c;",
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
.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public final j:Z

.field public final k:LI0/c;


# direct methods
.method public constructor <init>(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZZZZLI0/c;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            "LX4/a;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "ZZZZZ",
            "LI0/c;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v8, p0

    .line 2
    const-string v0, "colorStrategy"

    .line 3
    .line 4
    move-object v2, p2

    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "allRules"

    .line 9
    .line 10
    move-object v3, p3

    .line 11
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "disabledRules"

    .line 15
    .line 16
    move-object v4, p4

    .line 17
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-string v0, "redirectToKbLink"

    .line 21
    .line 22
    move-object v5, p5

    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v7, 0x0

    .line 27
    move-object v0, p0

    .line 28
    move-object v1, p1

    .line 29
    move v6, p6

    .line 30
    invoke-direct/range {v0 .. v7}, LX2/c$d;-><init>(Ljava/lang/Boolean;LX4/a;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/jvm/internal/h;)V

    .line 31
    .line 32
    .line 33
    move/from16 v0, p7

    .line 34
    .line 35
    iput-boolean v0, v8, LX2/c$d$a;->g:Z

    .line 36
    .line 37
    move/from16 v0, p8

    .line 38
    .line 39
    iput-boolean v0, v8, LX2/c$d$a;->h:Z

    .line 40
    .line 41
    move/from16 v0, p9

    .line 42
    .line 43
    iput-boolean v0, v8, LX2/c$d$a;->i:Z

    .line 44
    .line 45
    move/from16 v0, p10

    .line 46
    .line 47
    iput-boolean v0, v8, LX2/c$d$a;->j:Z

    .line 48
    .line 49
    move-object/from16 v0, p11

    .line 50
    .line 51
    iput-object v0, v8, LX2/c$d$a;->k:LI0/c;

    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX2/c$d$a;->g:Z

    .line 2
    .line 3
    return v0
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX2/c$d$a;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public final i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX2/c$d$a;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LX2/c$d$a;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public final k()LI0/c;
    .locals 1

    .line 1
    iget-object v0, p0, LX2/c$d$a;->k:LI0/c;

    .line 2
    .line 3
    return-object v0
.end method
