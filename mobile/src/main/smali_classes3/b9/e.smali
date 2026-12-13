.class public Lb9/e;
.super Ljava/lang/Object;
.source "Bracket.java"


# instance fields
.field public final a:Le9/w;

.field public final b:I

.field public final c:Z

.field public final d:Lb9/e;

.field public final e:Lb9/f;

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Le9/w;ILb9/e;Lb9/f;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lb9/e;->f:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lb9/e;->g:Z

    .line 9
    .line 10
    iput-object p1, p0, Lb9/e;->a:Le9/w;

    .line 11
    .line 12
    iput p2, p0, Lb9/e;->b:I

    .line 13
    .line 14
    iput-boolean p5, p0, Lb9/e;->c:Z

    .line 15
    .line 16
    iput-object p3, p0, Lb9/e;->d:Lb9/e;

    .line 17
    .line 18
    iput-object p4, p0, Lb9/e;->e:Lb9/f;

    .line 19
    .line 20
    return-void
.end method

.method public static a(Le9/w;ILb9/e;Lb9/f;)Lb9/e;
    .locals 7

    .line 1
    new-instance v6, Lb9/e;

    .line 2
    .line 3
    const/4 v5, 0x1

    .line 4
    move-object v0, v6

    .line 5
    move-object v1, p0

    .line 6
    move v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lb9/e;-><init>(Le9/w;ILb9/e;Lb9/f;Z)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method

.method public static b(Le9/w;ILb9/e;Lb9/f;)Lb9/e;
    .locals 7

    .line 1
    new-instance v6, Lb9/e;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, v6

    .line 5
    move-object v1, p0

    .line 6
    move v2, p1

    .line 7
    move-object v3, p2

    .line 8
    move-object v4, p3

    .line 9
    invoke-direct/range {v0 .. v5}, Lb9/e;-><init>(Le9/w;ILb9/e;Lb9/f;Z)V

    .line 10
    .line 11
    .line 12
    return-object v6
.end method
