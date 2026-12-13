.class public final Lo2/O$u;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O;->n(Lo2/z0;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/h;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/h;",
        "Le7/E;",
        "b",
        "(LC4/h;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Z

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Landroid/app/Activity;


# direct methods
.method public constructor <init>(ZZLkotlin/jvm/functions/Function1;Lt7/a;Ljava/lang/String;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Boolean;",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;",
            "Le7/E;",
            ">;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/app/Activity;",
            ")V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lo2/O$u;->e:Z

    .line 2
    .line 3
    iput-boolean p2, p0, Lo2/O$u;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$u;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$u;->k:Lt7/a;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/O$u;->l:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lo2/O$u;->m:Landroid/app/Activity;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;ILt7/a;IILy4/p;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p8}, Lo2/O$u;->c(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;ILt7/a;IILy4/p;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;ILt7/a;IILy4/p;)V
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    const-string v1, "$readPermissions"

    .line 3
    .line 4
    invoke-static {p0, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v1, "$hasUsageStatsPermission"

    .line 8
    .line 9
    move-object v3, p1

    .line 10
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "$hasScheduleExactAlarmsPermission"

    .line 14
    .line 15
    move-object v4, p2

    .line 16
    invoke-static {p2, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v1, "$started"

    .line 20
    .line 21
    move-object v5, p3

    .line 22
    invoke-static {p3, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v1, "$enableDetection"

    .line 26
    .line 27
    move-object/from16 v8, p5

    .line 28
    .line 29
    invoke-static {v8, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "it"

    .line 33
    .line 34
    move-object/from16 v6, p8

    .line 35
    .line 36
    invoke-static {v6, v1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Lo2/O$u$a;

    .line 40
    .line 41
    move-object v2, v1

    .line 42
    move v7, p4

    .line 43
    move/from16 v9, p6

    .line 44
    .line 45
    move/from16 v10, p7

    .line 46
    .line 47
    invoke-direct/range {v2 .. v10}, Lo2/O$u$a;-><init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Ly4/p;ILt7/a;II)V

    .line 48
    .line 49
    .line 50
    invoke-interface {p0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    return-void
.end method


# virtual methods
.method public final b(LC4/h;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "$this$sceneDialog"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 15
    .line 16
    .line 17
    move-result v12

    .line 18
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 19
    .line 20
    .line 21
    move-result v13

    .line 22
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 23
    .line 24
    .line 25
    move-result v14

    .line 26
    invoke-virtual/range {p1 .. p1}, LC4/h;->e()I

    .line 27
    .line 28
    .line 29
    move-result v15

    .line 30
    new-instance v16, Lkotlin/jvm/internal/D;

    .line 31
    .line 32
    invoke-direct/range {v16 .. v16}, Lkotlin/jvm/internal/D;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v11, Lkotlin/jvm/internal/D;

    .line 36
    .line 37
    invoke-direct {v11}, Lkotlin/jvm/internal/D;-><init>()V

    .line 38
    .line 39
    .line 40
    iget-boolean v3, v0, Lo2/O$u;->e:Z

    .line 41
    .line 42
    iput-boolean v3, v11, Lkotlin/jvm/internal/D;->e:Z

    .line 43
    .line 44
    new-instance v10, Lkotlin/jvm/internal/D;

    .line 45
    .line 46
    invoke-direct {v10}, Lkotlin/jvm/internal/D;-><init>()V

    .line 47
    .line 48
    .line 49
    iget-boolean v3, v0, Lo2/O$u;->i:Z

    .line 50
    .line 51
    iput-boolean v3, v10, Lkotlin/jvm/internal/D;->e:Z

    .line 52
    .line 53
    iget-object v4, v0, Lo2/O$u;->j:Lkotlin/jvm/functions/Function1;

    .line 54
    .line 55
    iget-object v9, v0, Lo2/O$u;->k:Lt7/a;

    .line 56
    .line 57
    new-instance v8, Lo2/S;

    .line 58
    .line 59
    move-object v3, v8

    .line 60
    move-object v5, v11

    .line 61
    move-object v6, v10

    .line 62
    move-object/from16 v7, v16

    .line 63
    .line 64
    move/from16 v17, v15

    .line 65
    .line 66
    move-object v15, v8

    .line 67
    move v8, v2

    .line 68
    move-object/from16 v18, v10

    .line 69
    .line 70
    move v10, v13

    .line 71
    move-object/from16 v19, v11

    .line 72
    .line 73
    move v11, v12

    .line 74
    invoke-direct/range {v3 .. v11}, Lo2/S;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;ILt7/a;II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v15}, LC4/h;->i(Ly4/d$f;)V

    .line 78
    .line 79
    .line 80
    new-instance v10, Lo2/O$u$b;

    .line 81
    .line 82
    iget-object v4, v0, Lo2/O$u;->l:Ljava/lang/String;

    .line 83
    .line 84
    move-object v3, v10

    .line 85
    move-object/from16 v5, v19

    .line 86
    .line 87
    move-object/from16 v6, v18

    .line 88
    .line 89
    move v8, v13

    .line 90
    move v9, v12

    .line 91
    invoke-direct/range {v3 .. v9}, Lo2/O$u$b;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;II)V

    .line 92
    .line 93
    .line 94
    const-string v3, "Give us permission to detect Samsung Pay"

    .line 95
    .line 96
    invoke-virtual {v1, v2, v3, v10}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 97
    .line 98
    .line 99
    new-instance v2, Lo2/O$u$c;

    .line 100
    .line 101
    iget-object v3, v0, Lo2/O$u;->m:Landroid/app/Activity;

    .line 102
    .line 103
    invoke-direct {v2, v3, v14}, Lo2/O$u$c;-><init>(Landroid/app/Activity;I)V

    .line 104
    .line 105
    .line 106
    const-string v3, "Allow AdGuard access to app usage stats"

    .line 107
    .line 108
    invoke-virtual {v1, v12, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 109
    .line 110
    .line 111
    new-instance v2, Lo2/O$u$d;

    .line 112
    .line 113
    iget-object v3, v0, Lo2/O$u;->m:Landroid/app/Activity;

    .line 114
    .line 115
    move/from16 v4, v17

    .line 116
    .line 117
    invoke-direct {v2, v3, v4}, Lo2/O$u$d;-><init>(Landroid/app/Activity;I)V

    .line 118
    .line 119
    .line 120
    const-string v3, "Allow AdGuard access to set alarms and reminders"

    .line 121
    .line 122
    invoke-virtual {v1, v13, v3, v2}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 123
    .line 124
    .line 125
    const-string v2, "Failed to access app usage settings"

    .line 126
    .line 127
    sget-object v3, Lo2/O$u$e;->e:Lo2/O$u$e;

    .line 128
    .line 129
    invoke-virtual {v1, v14, v2, v3}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 130
    .line 131
    .line 132
    const-string v2, "Failed to access schedule exact alarms settings"

    .line 133
    .line 134
    sget-object v3, Lo2/O$u$f;->e:Lo2/O$u$f;

    .line 135
    .line 136
    invoke-virtual {v1, v4, v2, v3}, LC4/h;->a(ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V

    .line 137
    .line 138
    .line 139
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/O$u;->b(LC4/h;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
