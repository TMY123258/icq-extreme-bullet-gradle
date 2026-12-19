package com.icq.wd.ui.theme;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppFont.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cJ \u0010\u001f\u001a\n !*\u0004\u0018\u00010 0 2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0005H\u0002J\u0010\u0010#\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010&\u001a\u00020'R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR'\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f0\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/icq/wd/ui/theme/AppFont;", "", "<init>", "()V", "<set-?>", "", "styleId", "getStyleId", "()Ljava/lang/String;", "setStyleId", "(Ljava/lang/String;)V", "styleId$delegate", "Landroidx/compose/runtime/MutableState;", "families", "", "Landroidx/compose/ui/text/font/FontFamily;", "getFamilies", "()Ljava/util/Map;", "families$delegate", "Lkotlin/Lazy;", "current", "getCurrent", "()Landroidx/compose/ui/text/font/FontFamily;", "familyFor", TtmlNode.ATTR_ID, "loadFromPrefs", "", "context", "Landroid/content/Context;", "persist", "currentId", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", HintConstants.AUTOFILL_HINT_NAME, "readPref", "viewTypeface", "Landroid/graphics/Typeface;", TtmlNode.BOLD, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AppFont {
    public static final AppFont INSTANCE = new AppFont();

    /* renamed from: styleId$delegate, reason: from kotlin metadata */
    private static final MutableState styleId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("system", null, 2, null);

    /* renamed from: families$delegate, reason: from kotlin metadata */
    private static final Lazy families = LazyKt.lazy(new Function0() { // from class: com.icq.wd.ui.theme.AppFont$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Map mapOf;
            mapOf = MapsKt.mapOf(TuplesKt.to(AppFontStyle.PIXEL.getId(), FontFamilyKt.FontFamily(FontKt.m7063FontYpTlLL0$default(R.font.font_pixel, null, 0, 0, 14, null))), TuplesKt.to(AppFontStyle.ROUND.getId(), FontFamilyKt.FontFamily(FontKt.m7063FontYpTlLL0$default(R.font.font_round, null, 0, 0, 14, null))), TuplesKt.to(AppFontStyle.HAND.getId(), FontFamilyKt.FontFamily(FontKt.m7063FontYpTlLL0$default(R.font.font_hand, null, 0, 0, 14, null))));
            return mapOf;
        }
    });
    public static final int $stable = 8;

    private AppFont() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getStyleId() {
        return (String) styleId.getValue();
    }

    public final void setStyleId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        styleId.setValue(str);
    }

    private final Map<String, FontFamily> getFamilies() {
        return (Map) families.getValue();
    }

    public final FontFamily getCurrent() {
        return familyFor(getStyleId());
    }

    public final FontFamily familyFor(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return getFamilies().get(id);
    }

    public final void loadFromPrefs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setStyleId(AppFontStyle.INSTANCE.fromId(readPref(context)).getId());
    }

    public final void persist(Context context, String id) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        setStyleId(AppFontStyle.INSTANCE.fromId(id).getId());
        prefs(context, "quanjianq_autopak").edit().putString("app_font", getStyleId()).apply();
        prefs(context, "float_prefs").edit().putString("app_font", getStyleId()).apply();
    }

    public final String currentId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return readPref(context);
    }

    private final SharedPreferences prefs(Context context, String name) {
        return context.getSharedPreferences(name, 0);
    }

    private final String readPref(Context context) {
        SharedPreferences prefs = prefs(context, "quanjianq_autopak");
        String string = prefs.contains("app_font") ? prefs.getString("app_font", "system") : prefs(context, "float_prefs").getString("app_font", "system");
        return string == null ? "system" : string;
    }

    public static /* synthetic */ Typeface viewTypeface$default(AppFont appFont, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return appFont.viewTypeface(context, z);
    }

    public final Typeface viewTypeface(Context context, boolean bold) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        String readPref = readPref(context);
        if (Intrinsics.areEqual(readPref, AppFontStyle.PIXEL.getId())) {
            i = R.font.font_pixel;
        } else if (Intrinsics.areEqual(readPref, AppFontStyle.ROUND.getId())) {
            i = R.font.font_round;
        } else {
            if (!Intrinsics.areEqual(readPref, AppFontStyle.HAND.getId())) {
                return null;
            }
            i = R.font.font_hand;
        }
        Typeface font = ResourcesCompat.getFont(context, i);
        if (font == null) {
            return null;
        }
        return bold ? Typeface.create(font, 1) : font;
    }
}
