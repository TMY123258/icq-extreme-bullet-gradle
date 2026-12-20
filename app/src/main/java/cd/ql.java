package cd;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ql {
    public static String[] a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return new String[0];
        }
        try {
            return f(new JSONObject(str).optJSONArray(str2));
        } catch (Throwable unused) {
            return new String[0];
        }
    }

    public static String[] b(String str) {
        return a(str, "cfHost");
    }

    public static String[] c(String str) {
        return a(str, "cfIps");
    }

    public static String[] d(String str) {
        return a(str, "directHost");
    }

    public static String[] e(String str) {
        return a(str, "dnsHost");
    }

    public static String[] f(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new String[0];
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            strArr[i] = jSONArray.optString(i);
        }
        return strArr;
    }

    public static Set<String> g(Set<String> set, long j) {
        return h(set, j, "");
    }

    public static Set<String> h(Set<String> set, long j, String str) {
        int i;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (next != null) {
                String lowerCase = next.trim().toLowerCase(Locale.US);
                if (lowerCase.endsWith(".")) {
                    lowerCase = lowerCase.substring(0, lowerCase.length() - 1);
                }
                if (lowerCase.matches("[a-z0-9_-]+(?:\\.[a-z0-9-]+){2,}") && !lowerCase.matches("[0-9.]+")) {
                    linkedHashSet.add(lowerCase.substring(lowerCase.indexOf(46) + 1));
                }
            }
        }
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Locale locale = Locale.US;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, locale);
        gregorianCalendar.setTimeInMillis(j);
        gregorianCalendar.set(5, 1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMyy", locale);
        simpleDateFormat.setTimeZone(gregorianCalendar.getTimeZone());
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int[] iArr = {0, -1, 1};
        for (i = 0; i < 3; i++) {
            int i2 = iArr[i];
            Calendar calendar = (Calendar) gregorianCalendar.clone();
            calendar.add(2, i2);
            String lowerCase2 = simpleDateFormat.format(calendar.getTime()).toLowerCase(Locale.US);
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                linkedHashSet2.add(str + lowerCase2 + "." + ((String) it2.next()));
            }
        }
        linkedHashSet2.addAll(set);
        return linkedHashSet2;
    }

    public static <T> List<T> i(List<T> list) {
        ArrayList arrayList;
        synchronized (list) {
            arrayList = new ArrayList(list);
        }
        return arrayList;
    }
}
