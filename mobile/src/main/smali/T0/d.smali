.class public final synthetic LT0/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/app/AlarmManager$OnAlarmListener;


# instance fields
.field public final synthetic a:Lt7/a;


# direct methods
.method public synthetic constructor <init>(Lt7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT0/d;->a:Lt7/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAlarm()V
    .locals 1

    .line 1
    iget-object v0, p0, LT0/d;->a:Lt7/a;

    .line 2
    .line 3
    invoke-static {v0}, LT0/e;->a(Lt7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
