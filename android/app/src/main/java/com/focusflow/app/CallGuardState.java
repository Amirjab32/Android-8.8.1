package com.focusflow.app;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

public final class CallGuardState {

    private static final String PREFS_NAME = "focusflow_call_guard_prefs";

    private static final String KEY_IS_CALL_LOCKED = "isCallLocked";
    private static final String KEY_LOCK_GENERATION = "lockGeneration";
    private static final String KEY_ACTIVE_CALL_ID = "activeCallId";
    private static final String KEY_ACTIVE_TITLE = "activeTitle";
    private static final String KEY_ACTIVE_BODY = "activeBody";
    private static final String KEY_ACTIVE_STEP_STATUS = "activeStepStatus";
    private static final String KEY_CURRENT_STEP_INDEX = "currentStepIndex";
    private static final String KEY_TOTAL_STEPS = "totalSteps";
    private static final String KEY_STEP_TEXT = "stepText";
    private static final String KEY_STEP_TYPE = "stepType";
    private static final String KEY_DURATION_MINUTES = "durationMinutes";
    private static final String KEY_TIMER_TARGET_SEC = "timerTargetSec";
    private static final String KEY_TIMER_STARTED_AT = "timerStartedAt";
    private static final String KEY_TIMER_ELAPSED_RT_AT_START = "timerElapsedRealtimeAtStart";
    private static final String KEY_TIMER_BASELINE_ELAPSED_SEC = "timerBaselineElapsedSec";
    private static final String KEY_TIMER_ELAPSED_SEC = "timerElapsedSec";
    private static final String KEY_ALLOW_SNOOZE = "allowSnooze";
    private static final String KEY_SNOOZE_MINUTES = "snoozeMinutes";
    private static final String KEY_HAS_NEXT_STEP = "hasNextStep";
    private static final String KEY_DATE_STR = "dateStr";
    private static final String KEY_IS_PREVIEW = "isPreview";
    private static final String KEY_STEPS_JSON = "stepsJson";
    private static final String KEY_HAS_STEP_AUDIO = "hasStepAudio";
    private static final String KEY_RINGTONE_MODE = "ringtoneMode";
    private static final String KEY_RINGTONE_LOCAL_PATH = "ringtoneLocalPath";
    private static final String KEY_PENDING_NATIVE_TRIGGER_JSON = "pendingNativeTriggeredCallJson";
    private static final String KEY_PENDING_ACTIONS_JSON = "pendingActionsJson";

    public static final String DEFAULT_TITLE = "تماس صوتی فعال FocusFlow";
    public static final String DEFAULT_BODY = "برای ادامه و تکمیل مراحل تماس به برنامه بازگردید.";

    public static volatile boolean isCallLocked = false;
    public static volatile boolean isMainUiResumed = false;
    public static volatile boolean hasMainWindowFocus = false;
    public static volatile boolean isMainUiVisible = false;
    public static volatile boolean isIncomingCallActivityVisible = false;
    public static volatile long guidedViewsTransitionUntilMs = 0L;
    public static volatile long lockGeneration = 0L;
    public static volatile String activeCallId = "";
    public static volatile String activeTitle = DEFAULT_TITLE;
    public static volatile String activeBody = DEFAULT_BODY;
    public static volatile String activeStepStatus = "";
    public static volatile int currentStepIndex = 0;
    public static volatile int totalSteps = 0;
    public static volatile String stepText = "";
    public static volatile String stepType = "confirm";
    public static volatile int durationMinutes = 5;
    public static volatile int timerTargetSec = 0;
    public static volatile long timerStartedAt = 0L;
    public static volatile long timerElapsedRealtimeAtStart = 0L;
    public static volatile int timerBaselineElapsedSec = 0;
    public static volatile int timerElapsedSec = 0;
    public static volatile boolean allowSnooze = false;
    public static volatile int snoozeMinutes = 10;
    public static volatile boolean hasNextStep = false;
    public static volatile String dateStr = "";
    public static volatile boolean isPreview = false;
    public static volatile String stepsJson = "";
    public static volatile boolean hasStepAudio = false;
    public static volatile String ringtoneMode = "system";
    public static volatile String ringtoneLocalPath = "";
    public static volatile String pendingNativeTriggeredCallJson = "";
    public static volatile String pendingActionsJson = "";

    private CallGuardState() {}

    public static void updateMainUiVisibility() {
        isMainUiVisible = isMainUiResumed;
    }

    public static synchronized void persist(Context context) {
        if (context == null) return;
        try {
            SharedPreferences prefs = context
                .getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            prefs.edit()
                .putBoolean(KEY_IS_CALL_LOCKED, isCallLocked)
                .putLong(KEY_LOCK_GENERATION, lockGeneration)
                .putString(KEY_ACTIVE_CALL_ID, nonNull(activeCallId, ""))
                .putString(KEY_ACTIVE_TITLE, nonNull(activeTitle, DEFAULT_TITLE))
                .putString(KEY_ACTIVE_BODY, nonNull(activeBody, DEFAULT_BODY))
                .putString(KEY_ACTIVE_STEP_STATUS, nonNull(activeStepStatus, ""))
                .putInt(KEY_CURRENT_STEP_INDEX, Math.max(0, currentStepIndex))
                .putInt(KEY_TOTAL_STEPS, Math.max(0, totalSteps))
                .putString(KEY_STEP_TEXT, nonNull(stepText, ""))
                .putString(KEY_STEP_TYPE, nonNull(stepType, "confirm"))
                .putInt(KEY_DURATION_MINUTES, Math.max(1, durationMinutes))
                .putInt(KEY_TIMER_TARGET_SEC, Math.max(0, timerTargetSec))
                .putLong(KEY_TIMER_STARTED_AT, Math.max(0L, timerStartedAt))
                .putLong(KEY_TIMER_ELAPSED_RT_AT_START, Math.max(0L, timerElapsedRealtimeAtStart))
                .putInt(KEY_TIMER_BASELINE_ELAPSED_SEC, Math.max(0, timerBaselineElapsedSec))
                .putInt(KEY_TIMER_ELAPSED_SEC, Math.max(0, timerElapsedSec))
                .putBoolean(KEY_ALLOW_SNOOZE, allowSnooze)
                .putInt(KEY_SNOOZE_MINUTES, Math.max(1, snoozeMinutes))
                .putBoolean(KEY_HAS_NEXT_STEP, hasNextStep)
                .putString(KEY_DATE_STR, nonNull(dateStr, ""))
                .putBoolean(KEY_IS_PREVIEW, isPreview)
                .putString(KEY_STEPS_JSON, nonNull(stepsJson, ""))
                .putBoolean(KEY_HAS_STEP_AUDIO, hasStepAudio)
                .putString(KEY_RINGTONE_MODE, nonNull(ringtoneMode, "system"))
                .putString(KEY_RINGTONE_LOCAL_PATH, nonNull(ringtoneLocalPath, ""))
                .putString(KEY_PENDING_NATIVE_TRIGGER_JSON, nonNull(pendingNativeTriggeredCallJson, ""))
                .putString(KEY_PENDING_ACTIONS_JSON, nonNull(pendingActionsJson, ""))
                .commit();
        } catch (Throwable ignored) {}
    }

    public static synchronized void restore(Context context) {
        if (context == null) return;
        try {
            SharedPreferences prefs = context
                .getApplicationContext()
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            if (!prefs.contains(KEY_IS_CALL_LOCKED)
                && !prefs.contains(KEY_PENDING_NATIVE_TRIGGER_JSON)
                && !prefs.contains(KEY_PENDING_ACTIONS_JSON)) {
                return;
            }
            isCallLocked = prefs.getBoolean(KEY_IS_CALL_LOCKED, false);
            lockGeneration = prefs.getLong(KEY_LOCK_GENERATION, lockGeneration);
            activeCallId = nonNull(prefs.getString(KEY_ACTIVE_CALL_ID, ""), "");
            activeTitle = nonNull(prefs.getString(KEY_ACTIVE_TITLE, DEFAULT_TITLE), DEFAULT_TITLE);
            activeBody = nonNull(prefs.getString(KEY_ACTIVE_BODY, DEFAULT_BODY), DEFAULT_BODY);
            activeStepStatus = nonNull(prefs.getString(KEY_ACTIVE_STEP_STATUS, ""), "");
            currentStepIndex = Math.max(0, prefs.getInt(KEY_CURRENT_STEP_INDEX, 0));
            totalSteps = Math.max(0, prefs.getInt(KEY_TOTAL_STEPS, 0));
            stepText = nonNull(prefs.getString(KEY_STEP_TEXT, ""), "");
            stepType = nonNull(prefs.getString(KEY_STEP_TYPE, "confirm"), "confirm");
            durationMinutes = Math.max(1, prefs.getInt(KEY_DURATION_MINUTES, 5));
            timerTargetSec = Math.max(0, prefs.getInt(KEY_TIMER_TARGET_SEC, 0));
            timerStartedAt = Math.max(0L, prefs.getLong(KEY_TIMER_STARTED_AT, 0L));
            timerElapsedRealtimeAtStart = Math.max(0L, prefs.getLong(KEY_TIMER_ELAPSED_RT_AT_START, 0L));
            timerBaselineElapsedSec = Math.max(0, prefs.getInt(KEY_TIMER_BASELINE_ELAPSED_SEC, 0));
            timerElapsedSec = Math.max(0, prefs.getInt(KEY_TIMER_ELAPSED_SEC, 0));
            allowSnooze = prefs.getBoolean(KEY_ALLOW_SNOOZE, false);
            snoozeMinutes = Math.max(1, prefs.getInt(KEY_SNOOZE_MINUTES, 10));
            hasNextStep = prefs.getBoolean(KEY_HAS_NEXT_STEP, false);
            dateStr = nonNull(prefs.getString(KEY_DATE_STR, ""), "");
            isPreview = prefs.getBoolean(KEY_IS_PREVIEW, false);
            stepsJson = nonNull(prefs.getString(KEY_STEPS_JSON, ""), "");
            hasStepAudio = prefs.getBoolean(KEY_HAS_STEP_AUDIO, false);
            ringtoneMode = nonNull(prefs.getString(KEY_RINGTONE_MODE, "system"), "system");
            ringtoneLocalPath = nonNull(prefs.getString(KEY_RINGTONE_LOCAL_PATH, ""), "");
            pendingNativeTriggeredCallJson = nonNull(
                prefs.getString(KEY_PENDING_NATIVE_TRIGGER_JSON, ""),
                ""
            );
            pendingActionsJson = nonNull(prefs.getString(KEY_PENDING_ACTIONS_JSON, ""), "");
        } catch (Throwable ignored) {}
    }

    public static synchronized void clearLock(Context context) {
        lockGeneration++;
        isCallLocked = false;
        activeCallId = "";
        activeTitle = DEFAULT_TITLE;
        activeBody = DEFAULT_BODY;
        activeStepStatus = "";
        currentStepIndex = 0;
        totalSteps = 0;
        stepText = "";
        stepType = "confirm";
        durationMinutes = 5;
        timerTargetSec = 0;
        timerStartedAt = 0L;
        timerElapsedRealtimeAtStart = 0L;
        timerBaselineElapsedSec = 0;
        timerElapsedSec = 0;
        allowSnooze = false;
        snoozeMinutes = 10;
        hasNextStep = false;
        dateStr = "";
        isPreview = false;
        stepsJson = "";
        hasStepAudio = false;
        ringtoneLocalPath = "";
        persist(context);
    }

    public static synchronized void setPendingNativeTriggeredCallJson(Context context, String json) {
        pendingNativeTriggeredCallJson = json != null ? json : "";
        persist(context);
    }

    public static synchronized String consumePendingNativeTriggeredCallJson(Context context) {
        restore(context);
        String out = pendingNativeTriggeredCallJson != null ? pendingNativeTriggeredCallJson : "";
        if (!out.isEmpty()) {
            pendingNativeTriggeredCallJson = "";
            persist(context);
        }
        return out;
    }

    public static synchronized void appendPendingAction(Context context, JSONObject actionObj) {
        if (context == null || actionObj == null) return;
        restore(context);
        JSONArray arr;
        try {
            arr = (pendingActionsJson != null && !pendingActionsJson.trim().isEmpty())
                ? new JSONArray(pendingActionsJson)
                : new JSONArray();
        } catch (Throwable ignored) {
            arr = new JSONArray();
        }
        arr.put(actionObj);
        pendingActionsJson = arr.toString();
        persist(context);
    }

    public static synchronized String consumePendingActionsJson(Context context) {
        restore(context);
        String out = pendingActionsJson != null ? pendingActionsJson : "";
        if (!out.isEmpty()) {
            pendingActionsJson = "";
            persist(context);
        }
        return out;
    }

    public static synchronized boolean advanceToNextStepFromStepsJson(Context context) {
        if (stepsJson == null || stepsJson.trim().isEmpty()) {
            return false;
        }
        try {
            JSONArray arr = new JSONArray(stepsJson);
            int nextPos = -1;
            JSONObject nextObj = null;
            for (int i = 0; i < arr.length(); i++) {
                JSONObject item = arr.optJSONObject(i);
                if (item == null) continue;
                int idx = item.optInt("stepIndex", i);
                boolean skipped = item.optBoolean("skipped", false);
                if (idx > currentStepIndex && !skipped) {
                    nextPos = i;
                    nextObj = item;
                    break;
                }
            }
            if (nextObj == null) {
                return false;
            }

            int nextStepIdx = nextObj.optInt("stepIndex", nextPos);
            boolean anotherAfter = false;
            for (int j = nextPos + 1; j < arr.length(); j++) {
                JSONObject after = arr.optJSONObject(j);
                if (after != null && !after.optBoolean("skipped", false)) {
                    anotherAfter = true;
                    break;
                }
            }

            currentStepIndex = Math.max(0, nextStepIdx);
            stepText = nonNull(nextObj.optString("text", ""), "");
            stepType = nonNull(nextObj.optString("stepType", "confirm"), "confirm");
            durationMinutes = Math.max(1, nextObj.optInt("durationMinutes", 5));
            hasStepAudio = nextObj.optBoolean("hasStepAudio", false);
            hasNextStep = anotherAfter;
            activeStepStatus = "active_step";
            timerTargetSec = 0;
            timerStartedAt = 0L;
            timerElapsedRealtimeAtStart = 0L;
            timerBaselineElapsedSec = 0;
            timerElapsedSec = 0;
            persist(context);
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static String nonNull(String value, String fallback) {
        return value != null ? value : fallback;
    }
}
