.class public final synthetic Lq1/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;


# instance fields
.field public final synthetic a:Lq1/f;


# direct methods
.method public synthetic constructor <init>(Lq1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq1/c;->a:Lq1/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final execute([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lq1/c;->a:Lq1/f;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lq1/f;->m(Lq1/f;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
