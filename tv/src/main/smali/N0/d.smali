.class public final synthetic LN0/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/app/AlarmManager$OnAlarmListener;


# instance fields
.field public final synthetic a:LB6/a;


# direct methods
.method public synthetic constructor <init>(LB6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN0/d;->a:LB6/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAlarm()V
    .locals 1

    .line 1
    iget-object v0, p0, LN0/d;->a:LB6/a;

    .line 2
    .line 3
    invoke-static {v0}, LN0/e;->a(LB6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
