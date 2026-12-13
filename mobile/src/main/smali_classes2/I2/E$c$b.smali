.class public final LI2/E$c$b;
.super LI2/E$c;
.source "FirewallRuleDetailsViewModel.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/E$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "LI2/E$c$b;",
        "LI2/E$c;",
        "",
        "uid",
        "",
        "privacyUrl",
        "<init>",
        "(ILjava/lang/String;)V",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v15, p2

    .line 6
    .line 7
    const-string v2, "privacyUrl"

    .line 8
    .line 9
    move-object/from16 v3, p2

    .line 10
    .line 11
    invoke-static {v3, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v3, LH/B;

    .line 15
    .line 16
    move-object v10, v3

    .line 17
    const/4 v7, 0x0

    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    invoke-direct/range {v3 .. v8}, LH/B;-><init>(ZZZZZ)V

    .line 23
    .line 24
    .line 25
    sget-object v16, LX4/a;->Normal:LX4/a;

    .line 26
    .line 27
    sget-object v21, Li2/j;->Off:Li2/j;

    .line 28
    .line 29
    move-object/from16 v17, v21

    .line 30
    .line 31
    move-object/from16 v18, v21

    .line 32
    .line 33
    move-object/from16 v19, v21

    .line 34
    .line 35
    move-object/from16 v20, v21

    .line 36
    .line 37
    const/16 v22, 0x0

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v9, 0x0

    .line 42
    const/4 v11, 0x0

    .line 43
    const/4 v12, 0x0

    .line 44
    const/4 v13, 0x0

    .line 45
    const/4 v14, 0x0

    .line 46
    invoke-direct/range {v0 .. v22}, LI2/E$c;-><init>(IZLH/u;ZZZZZZLH/B;ZZZZLjava/lang/String;LX4/a;Li2/j;Li2/j;Li2/j;Li2/j;Li2/j;Lkotlin/jvm/internal/h;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
