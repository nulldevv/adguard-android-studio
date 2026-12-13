.class public final synthetic Lq1/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;


# instance fields
.field public final synthetic a:Lq1/f;

.field public final synthetic b:Ljava/util/Calendar;


# direct methods
.method public synthetic constructor <init>(Lq1/f;Ljava/util/Calendar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq1/b;->a:Lq1/f;

    .line 5
    .line 6
    iput-object p2, p0, Lq1/b;->b:Ljava/util/Calendar;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final execute([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lq1/b;->a:Lq1/f;

    .line 2
    .line 3
    iget-object v1, p0, Lq1/b;->b:Ljava/util/Calendar;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lq1/f;->o(Lq1/f;Ljava/util/Calendar;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
