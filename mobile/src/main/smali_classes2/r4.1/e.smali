.class public final synthetic Lr4/e;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/D;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lr4/g;

.field public final synthetic d:Ll4/a;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function2;Lr4/g;Ll4/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr4/e;->a:Lkotlin/jvm/internal/D;

    .line 5
    .line 6
    iput-object p2, p0, Lr4/e;->b:Lkotlin/jvm/functions/Function2;

    .line 7
    .line 8
    iput-object p3, p0, Lr4/e;->c:Lr4/g;

    .line 9
    .line 10
    iput-object p4, p0, Lr4/e;->d:Ll4/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onEntry(Ljava/lang/String;JJZ)Z
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lr4/e;->a:Lkotlin/jvm/internal/D;

    .line 3
    .line 4
    iget-object v2, v0, Lr4/e;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    .line 6
    iget-object v3, v0, Lr4/e;->c:Lr4/g;

    .line 7
    .line 8
    iget-object v4, v0, Lr4/e;->d:Ll4/a;

    .line 9
    .line 10
    move-object v5, p1

    .line 11
    move-wide v6, p2

    .line 12
    move-wide v8, p4

    .line 13
    move/from16 v10, p6

    .line 14
    .line 15
    invoke-static/range {v1 .. v10}, Lr4/g;->g(Lkotlin/jvm/internal/D;Lkotlin/jvm/functions/Function2;Lr4/g;Ll4/a;Ljava/lang/String;JJZ)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    return v1
.end method
