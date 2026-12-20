package com.icq.wd.service;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import com.icq.wd.ui.theme.AppFont;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TextOverlayView.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0,H\u0002J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0014J\u0010\u00102\u001a\u00020.2\u0006\u00103\u001a\u000204H\u0014J\u0010\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020(H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u001b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010$\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u000f\"\u0004\b&\u0010\u0011R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/icq/wd/service/TextOverlayView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "labelPaint", "Landroid/graphics/Paint;", "labelGreenPaint", "labelRedPaint", "labelYellowPaint", "defaultPaint", "appVersion", "", "getAppVersion", "()Ljava/lang/String;", "setAppVersion", "(Ljava/lang/String;)V", "modeName", "getModeName", "setModeName", "value", "", "isDangerMode", "()Z", "setDangerMode", "(Z)V", "Lcom/icq/wd/service/InjectState;", "injectState", "getInjectState", "()Lcom/icq/wd/service/InjectState;", "setInjectState", "(Lcom/icq/wd/service/InjectState;)V", "firewallRunning", "getFirewallRunning", "setFirewallRunning", "serverText", "getServerText", "setServerText", "padding", "", "lineSpacing", "sectionSpacing", "getServerLines", "", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dpToPx", "dp", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TextOverlayView extends View {
    public static final int $stable = 8;
    private String appVersion;
    private final Paint defaultPaint;
    private boolean firewallRunning;
    private InjectState injectState;
    private boolean isDangerMode;
    private final Paint labelGreenPaint;
    private final Paint labelPaint;
    private final Paint labelRedPaint;
    private final Paint labelYellowPaint;
    private final float lineSpacing;
    private String modeName;
    private final float padding;
    private final float sectionSpacing;
    private String serverText;

    /* compiled from: TextOverlayView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InjectState.values().length];
            try {
                iArr[InjectState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InjectState.INJECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InjectState.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextOverlayView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(dpToPx(12.0f));
        Typeface viewTypeface$default = AppFont.viewTypeface$default(AppFont.INSTANCE, context, false, 2, null);
        paint.setTypeface(viewTypeface$default == null ? Typeface.DEFAULT_BOLD : viewTypeface$default);
        this.labelPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#34C759"));
        paint2.setTextSize(dpToPx(12.0f));
        Typeface viewTypeface$default2 = AppFont.viewTypeface$default(AppFont.INSTANCE, context, false, 2, null);
        paint2.setTypeface(viewTypeface$default2 == null ? Typeface.DEFAULT_BOLD : viewTypeface$default2);
        this.labelGreenPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#FF3B30"));
        paint3.setTextSize(dpToPx(12.0f));
        Typeface viewTypeface$default3 = AppFont.viewTypeface$default(AppFont.INSTANCE, context, false, 2, null);
        paint3.setTypeface(viewTypeface$default3 == null ? Typeface.DEFAULT_BOLD : viewTypeface$default3);
        this.labelRedPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Color.parseColor("#FFD60A"));
        paint4.setTextSize(dpToPx(12.0f));
        Typeface viewTypeface$default4 = AppFont.viewTypeface$default(AppFont.INSTANCE, context, false, 2, null);
        paint4.setTypeface(viewTypeface$default4 == null ? Typeface.DEFAULT_BOLD : viewTypeface$default4);
        this.labelYellowPaint = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(-1);
        paint5.setTextSize(dpToPx(12.0f));
        Typeface viewTypeface = AppFont.INSTANCE.viewTypeface(context, false);
        paint5.setTypeface(viewTypeface == null ? Typeface.DEFAULT : viewTypeface);
        this.defaultPaint = paint5;
        this.appVersion = "";
        this.modeName = "稳定模式";
        this.injectState = InjectState.IDLE;
        this.serverText = "";
        this.padding = dpToPx(6.0f);
        this.lineSpacing = dpToPx(2.0f);
        this.sectionSpacing = dpToPx(6.0f);
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final void setAppVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appVersion = str;
    }

    public final String getModeName() {
        return this.modeName;
    }

    public final void setModeName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.modeName = str;
    }

    /* renamed from: isDangerMode, reason: from getter */
    public final boolean getIsDangerMode() {
        return this.isDangerMode;
    }

    public final void setDangerMode(boolean z) {
        this.isDangerMode = z;
        invalidate();
    }

    public final InjectState getInjectState() {
        return this.injectState;
    }

    public final void setInjectState(InjectState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.injectState = value;
        invalidate();
    }

    public final boolean getFirewallRunning() {
        return this.firewallRunning;
    }

    public final void setFirewallRunning(boolean z) {
        this.firewallRunning = z;
        invalidate();
    }

    public final String getServerText() {
        return this.serverText;
    }

    public final void setServerText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.serverText = value;
        invalidate();
    }

    private final List<String> getServerLines() {
        return StringsKt.isBlank(this.serverText) ? CollectionsKt.emptyList() : CollectionsKt.listOf(StringsKt.trim((CharSequence) StringsKt.replace$default(this.serverText, "\n", " ", false, 4, (Object) null)).toString());
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(dpToPx(13.0f));
        AppFont appFont = AppFont.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface viewTypeface$default = AppFont.viewTypeface$default(appFont, context, false, 2, null);
        if (viewTypeface$default == null) {
            viewTypeface$default = Typeface.DEFAULT_BOLD;
        }
        paint.setTypeface(viewTypeface$default);
        Object r0 = null;
        setMeasuredDimension(((int) (Math.max(paint.measureText("ICQ极致子弹" + this.appVersion), this.defaultPaint.measureText(StringsKt.trim((CharSequence) StringsKt.replace$default(this.serverText, "\n", " ", false, 4, (Object) null)).toString())) + (this.padding * 2.0f))) + ((int) dpToPx(8.0f)), (int) ((this.padding * 2.0f) + dpToPx(13.0f) + this.lineSpacing + dpToPx(12.0f) + this.lineSpacing + dpToPx(12.0f) + this.lineSpacing + dpToPx(12.0f) + this.lineSpacing + dpToPx(12.0f) + (!getServerLines().isEmpty() ? r0.size() * (dpToPx(12.0f) + this.lineSpacing) : 0.0f)));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(dpToPx(13.0f));
        AppFont appFont = AppFont.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface viewTypeface$default = AppFont.viewTypeface$default(appFont, context, false, 2, null);
        if (viewTypeface$default == null) {
            viewTypeface$default = Typeface.DEFAULT_BOLD;
        }
        paint.setTypeface(viewTypeface$default);
        float f = this.padding;
        float dpToPx = dpToPx(13.0f) + f;
        canvas.drawText("ICQ极致子弹" + this.appVersion, f, dpToPx, paint);
        float dpToPx2 = dpToPx + dpToPx(13.0f) + this.lineSpacing;
        float measureText = this.labelPaint.measureText("当前模式：");
        canvas.drawText("当前模式：", f, dpToPx2, this.labelPaint);
        canvas.drawText(this.modeName, measureText + f, dpToPx2, this.isDangerMode ? this.labelRedPaint : this.labelGreenPaint);
        float textSize = dpToPx2 + this.labelPaint.getTextSize() + this.lineSpacing;
        int i = WhenMappings.$EnumSwitchMapping$0[this.injectState.ordinal()];
        if (i == 1) {
            canvas.drawText("未注入", f, textSize, this.defaultPaint);
        } else if (i == 2) {
            canvas.drawText("注入中...", f, textSize, this.labelYellowPaint);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            canvas.drawText("注入成功！祝您稳定奔放！", f, textSize, this.labelGreenPaint);
        }
        float textSize2 = textSize + this.labelGreenPaint.getTextSize() + this.lineSpacing;
        canvas.drawText("防封：", f, textSize2, this.labelPaint);
        boolean z = this.firewallRunning;
        canvas.drawText(z ? "已启动" : "已关闭", this.labelPaint.measureText("防封：") + f, textSize2, z ? this.labelGreenPaint : this.labelRedPaint);
        float textSize3 = textSize2 + this.labelGreenPaint.getTextSize() + this.lineSpacing;
        List<String> serverLines = getServerLines();
        if (serverLines.isEmpty()) {
            return;
        }
        for (String str : serverLines) {
            textSize3 += dpToPx(12.0f);
            canvas.drawText(str, f, textSize3, this.defaultPaint);
        }
    }

    private final float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }
}
