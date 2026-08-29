package com.termux.app.api;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.SpeechRecognizer;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.inputmethod.InputConnectionCompat$$ExternalSyntheticLambda0;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentActivity$HostCallbacks;
import androidx.fragment.app.FragmentManagerImpl;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.termux.R;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.api.DialogAPI$DialogActivity;
import com.termux.app.api.SAFAPI;
import com.termux.widget.TermuxCreateShortcutActivity$$ExternalSyntheticLambda3;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public class DialogAPI$DialogActivity extends AppCompatActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public InputMethod mInputMethod;
    public volatile boolean resultReturned = false;

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public static class BottomSheetInputMethod extends BottomSheetDialogFragment implements InputMethod {
        public InputConnectionCompat$$ExternalSyntheticLambda0 resultListener;

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputMethod
        public final void create(DialogAPI$DialogActivity dialogAPI$DialogActivity, InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0) {
            this.resultListener = inputConnectionCompat$$ExternalSyntheticLambda0;
            FragmentManagerImpl fragmentManagerImpl = ((FragmentActivity$HostCallbacks) dialogAPI$DialogActivity.mFragments.this$0).mFragmentManager;
            this.mDismissed = false;
            this.mShownByMe = true;
            fragmentManagerImpl.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(fragmentManagerImpl);
            backStackRecord.mReorderingAllowed = true;
            backStackRecord.doAddOp(0, this, "BOTTOM_SHEET");
            backStackRecord.commitInternal(false);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
        public final Dialog onCreateDialog() {
            return new BottomSheetDialog(requireActivity(), this.mTheme) { // from class: com.termux.app.api.DialogAPI.DialogActivity.BottomSheetInputMethod.1
                @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.content.DialogInterface
                public final void cancel() {
                    super.cancel();
                    BottomSheetInputMethod bottomSheetInputMethod = BottomSheetInputMethod.this;
                    ActivityManager activityManager = (ActivityManager) bottomSheetInputMethod.requireContext().getSystemService("activity");
                    Objects.requireNonNull(activityManager);
                    loop0: for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                        if (runningAppProcessInfo.importance == 100) {
                            for (String str : runningAppProcessInfo.pkgList) {
                                if (str.equals("com.termux")) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    bottomSheetInputMethod.requireActivity().onBackPressed();
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = new TermuxTerminalSessionActivityClient();
                    termuxTerminalSessionActivityClient.mBellSoundId = -2;
                    bottomSheetInputMethod.resultListener.onResult(termuxTerminalSessionActivityClient);
                }
            };
        }

        @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
        public final void setupDialog(final Dialog dialog, int i) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setMinimumHeight(100);
            linearLayout.setPadding(16, 16, 16, 16);
            linearLayout.setOrientation(1);
            NestedScrollView nestedScrollView = new NestedScrollView(requireContext());
            final String[] inputValues = DialogAPI$DialogActivity.getInputValues(requireActivity().getIntent());
            for (final int i2 = 0; i2 < inputValues.length; i2++) {
                TextView textView = new TextView(getContext());
                textView.setText(inputValues[i2]);
                textView.setTextSize(20.0f);
                textView.setPadding(56, 56, 56, 56);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.termux.app.api.DialogAPI$DialogActivity$BottomSheetInputMethod$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = new TermuxTerminalSessionActivityClient();
                        String[] strArr = inputValues;
                        int i3 = i2;
                        termuxTerminalSessionActivityClient.mActivity = strArr[i3];
                        TermuxTerminalSessionActivityClient.index = i3;
                        DialogAPI$DialogActivity.dismissDialog(dialog);
                        this.f$0.resultListener.onResult(termuxTerminalSessionActivityClient);
                    }
                });
                linearLayout.addView(textView);
            }
            nestedScrollView.addView(linearLayout);
            dialog.setContentView(nestedScrollView);
            FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = this.mHost;
            AppCompatActivity appCompatActivity = fragmentActivity$HostCallbacks == null ? null : fragmentActivity$HostCallbacks.mActivity;
            if (appCompatActivity == null || appCompatActivity.getWindow() == null) {
                return;
            }
            appCompatActivity.getWindow().setSoftInputMode(3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class CounterInputMethod extends InputDialog {
        public int counter;
        public TextView counterLabel;
        public int max;
        public int min;

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public final View createWidgetView(AppCompatActivity appCompatActivity) {
            View viewInflate = View.inflate(appCompatActivity, R.layout.dialog_counter, null);
            this.counterLabel = (TextView) viewInflate.findViewById(R.id.counterTextView);
            final int i = 0;
            ((Button) viewInflate.findViewById(R.id.incrementButton)).setOnClickListener(new View.OnClickListener(this) { // from class: com.termux.app.api.DialogAPI$DialogActivity$CounterInputMethod$$ExternalSyntheticLambda0
                public final /* synthetic */ DialogAPI$DialogActivity.CounterInputMethod f$0;

                {
                    this.f$0 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = i;
                    DialogAPI$DialogActivity.CounterInputMethod counterInputMethod = this.f$0;
                    switch (i2) {
                        case 0:
                            int i3 = counterInputMethod.counter + 1;
                            if (i3 <= counterInputMethod.max) {
                                counterInputMethod.counter = i3;
                                counterInputMethod.counterLabel.setText(String.valueOf(i3));
                            }
                            break;
                        default:
                            int i4 = counterInputMethod.counter - 1;
                            if (i4 >= counterInputMethod.min) {
                                counterInputMethod.counter = i4;
                                counterInputMethod.counterLabel.setText(String.valueOf(i4));
                            }
                            break;
                    }
                }
            });
            final int i2 = 1;
            ((Button) viewInflate.findViewById(R.id.decrementButton)).setOnClickListener(new View.OnClickListener(this) { // from class: com.termux.app.api.DialogAPI$DialogActivity$CounterInputMethod$$ExternalSyntheticLambda0
                public final /* synthetic */ DialogAPI$DialogActivity.CounterInputMethod f$0;

                {
                    this.f$0 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i22 = i2;
                    DialogAPI$DialogActivity.CounterInputMethod counterInputMethod = this.f$0;
                    switch (i22) {
                        case 0:
                            int i3 = counterInputMethod.counter + 1;
                            if (i3 <= counterInputMethod.max) {
                                counterInputMethod.counter = i3;
                                counterInputMethod.counterLabel.setText(String.valueOf(i3));
                            }
                            break;
                        default:
                            int i4 = counterInputMethod.counter - 1;
                            if (i4 >= counterInputMethod.min) {
                                counterInputMethod.counter = i4;
                                counterInputMethod.counterLabel.setText(String.valueOf(i4));
                            }
                            break;
                    }
                }
            });
            Intent intent = this.activity.getIntent();
            if (intent.hasExtra("input_range")) {
                int[] intArrayExtra = intent.getIntArrayExtra("input_range");
                if (intArrayExtra.length != 3) {
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.inputResult;
                    termuxTerminalSessionActivityClient.mBellHandler = "Invalid range! Must be 3 int values!";
                    termuxTerminalSessionActivityClient.mBellSoundId = -2;
                    this.resultListener.onResult(termuxTerminalSessionActivityClient);
                    DialogAPI$DialogActivity.dismissDialog(this.dialog);
                } else {
                    this.min = Math.min(intArrayExtra[0], intArrayExtra[1]);
                    this.max = Math.max(intArrayExtra[0], intArrayExtra[1]);
                    this.counter = intArrayExtra[2];
                }
            } else {
                this.min = 0;
                this.max = 100;
                this.counter = 50;
            }
            this.counterLabel.setText(String.valueOf(this.counter));
            return viewInflate;
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public final String getResult() {
            return this.counterLabel.getText().toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class DateInputMethod extends InputDialog {
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ DateInputMethod(AppCompatActivity appCompatActivity, int i) {
            super(appCompatActivity);
            this.$r8$classId = i;
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog, com.termux.app.api.DialogAPI$DialogActivity.InputMethod
        public void create(DialogAPI$DialogActivity dialogAPI$DialogActivity, final InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0) {
            switch (this.$r8$classId) {
                case 3:
                    if (!TermuxApiHandler.checkAndRequestPermission(dialogAPI$DialogActivity, dialogAPI$DialogActivity.getIntent(), "android.permission.RECORD_AUDIO")) {
                        dialogAPI$DialogActivity.finish();
                    }
                    if (dialogAPI$DialogActivity.getPackageManager().queryIntentActivities(new Intent("android.speech.action.RECOGNIZE_SPEECH"), 0).isEmpty()) {
                        Toast.makeText(dialogAPI$DialogActivity, "No voice recognition found!", 0).show();
                        dialogAPI$DialogActivity.finish();
                    }
                    Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
                    intent.putExtra("android.speech.extra.MAX_RESULTS", 1);
                    intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                    SpeechRecognizer speechRecognizerCreateSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(dialogAPI$DialogActivity);
                    speechRecognizerCreateSpeechRecognizer.setRecognitionListener(new RecognitionListener(this) { // from class: com.termux.app.api.DialogAPI$DialogActivity$SpeechInputMethod$1
                        public final /* synthetic */ DialogAPI$DialogActivity.DateInputMethod this$0;

                        {
                            this.this$0 = this;
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onError(int i) {
                            TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.this$0.inputResult;
                            termuxTerminalSessionActivityClient.mBellHandler = SAFAPI.errorToString(i);
                            inputConnectionCompat$$ExternalSyntheticLambda0.onResult(termuxTerminalSessionActivityClient);
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onResults(Bundle bundle) {
                            TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.this$0.inputResult;
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
                            if (stringArrayList != null && !stringArrayList.isEmpty()) {
                                termuxTerminalSessionActivityClient.mActivity = stringArrayList.get(0);
                            }
                            inputConnectionCompat$$ExternalSyntheticLambda0.onResult(termuxTerminalSessionActivityClient);
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onBufferReceived(byte[] bArr) {
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onPartialResults(Bundle bundle) {
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onReadyForSpeech(Bundle bundle) {
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onRmsChanged(float f) {
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onBeginningOfSpeech() {
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onEndOfSpeech() {
                        }

                        @Override // android.speech.RecognitionListener
                        public final void onEvent(int i, Bundle bundle) {
                        }
                    });
                    AlertDialog alertDialogCreate = getDialogBuilder(dialogAPI$DialogActivity, new DialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1(this, new SAFAPI$$ExternalSyntheticLambda1(speechRecognizerCreateSpeechRecognizer, 2, inputConnectionCompat$$ExternalSyntheticLambda0))).setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null).setOnDismissListener(null).create();
                    alertDialogCreate.setCanceledOnTouchOutside(false);
                    alertDialogCreate.show();
                    speechRecognizerCreateSpeechRecognizer.startListening(intent);
                    break;
                default:
                    super.create(dialogAPI$DialogActivity, inputConnectionCompat$$ExternalSyntheticLambda0);
                    break;
            }
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public final View createWidgetView(AppCompatActivity appCompatActivity) {
            switch (this.$r8$classId) {
                case 0:
                    return new DatePicker(appCompatActivity);
                case 1:
                    LinearLayout linearLayout = new LinearLayout(appCompatActivity);
                    linearLayout.setOrientation(1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.topMargin = 32;
                    layoutParams.bottomMargin = 32;
                    String[] inputValues = DialogAPI$DialogActivity.getInputValues(appCompatActivity.getIntent());
                    for (int i = 0; i < inputValues.length; i++) {
                        String str = inputValues[i];
                        CheckBox checkBox = new CheckBox(appCompatActivity);
                        checkBox.setText(str);
                        checkBox.setId(i);
                        checkBox.setTextSize(18.0f);
                        checkBox.setPadding(16, 16, 16, 16);
                        checkBox.setLayoutParams(layoutParams);
                        linearLayout.addView(checkBox);
                    }
                    return linearLayout;
                case 2:
                    TextView textView = new TextView(appCompatActivity);
                    Intent intent = appCompatActivity.getIntent();
                    textView.setText(intent.hasExtra("input_hint") ? intent.getStringExtra("input_hint") : "Confirm");
                    return textView;
                case 3:
                    TextView textView2 = new TextView(appCompatActivity);
                    Intent intent2 = appCompatActivity.getIntent();
                    textView2.setText(intent2.hasExtra("input_hint") ? intent2.getStringExtra("input_hint") : "Listening for speech...");
                    textView2.setTextSize(20.0f);
                    return textView2;
                case 4:
                    Spinner spinner = new Spinner(appCompatActivity);
                    spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(appCompatActivity, R.layout.spinner_item, DialogAPI$DialogActivity.getInputValues(appCompatActivity.getIntent())));
                    return spinner;
                case 5:
                    Intent intent3 = appCompatActivity.getIntent();
                    EditText editText = new EditText(appCompatActivity);
                    if (intent3.hasExtra("input_hint")) {
                        editText.setHint(intent3.getStringExtra("input_hint"));
                    }
                    boolean booleanExtra = intent3.getBooleanExtra("multiple_lines", false);
                    boolean booleanExtra2 = intent3.getBooleanExtra("numeric", false);
                    int i2 = intent3.getBooleanExtra("password", false) ? booleanExtra2 ? 17 : 129 : 1;
                    if (booleanExtra) {
                        i2 |= 131072;
                        editText.setLines(4);
                    }
                    if (booleanExtra2) {
                        i2 = (i2 & (-2)) | 12290;
                    }
                    editText.setInputType(i2);
                    return editText;
                default:
                    return new TimePicker(appCompatActivity);
            }
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public String getNegativeButtonText() {
            switch (this.$r8$classId) {
                case 2:
                    return "No";
                default:
                    return super.getNegativeButtonText();
            }
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public String getPositiveButtonText() {
            switch (this.$r8$classId) {
                case 2:
                    return "Yes";
                default:
                    return super.getPositiveButtonText();
            }
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public String getResult() {
            int i = this.$r8$classId;
            TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.inputResult;
            View view = this.widgetView;
            switch (i) {
                case 0:
                    DatePicker datePicker = (DatePicker) view;
                    int month = datePicker.getMonth();
                    int dayOfMonth = datePicker.getDayOfMonth();
                    int year = datePicker.getYear();
                    Calendar calendar = Calendar.getInstance();
                    calendar.set(year, month, dayOfMonth, 0, 0, 0);
                    Intent intent = this.activity.getIntent();
                    if (intent.hasExtra("date_format")) {
                        try {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(intent.getStringExtra("date_format"));
                            simpleDateFormat.setTimeZone(calendar.getTimeZone());
                            return simpleDateFormat.format(calendar.getTime());
                        } catch (Exception e) {
                            termuxTerminalSessionActivityClient.mBellHandler = e.toString();
                            termuxTerminalSessionActivityClient.mBellSoundId = -2;
                            this.resultListener.onResult(termuxTerminalSessionActivityClient);
                        }
                    }
                    return calendar.getTime().toString();
                case 1:
                    LinearLayout linearLayout = (LinearLayout) view;
                    int childCount = linearLayout.getChildCount();
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb = new StringBuilder("[");
                    for (int i2 = 0; i2 < childCount; i2++) {
                        CheckBox checkBox = (CheckBox) linearLayout.findViewById(i2);
                        if (checkBox.isChecked()) {
                            Value value = new Value();
                            value.text = "";
                            value.index = i2;
                            value.text = checkBox.getText().toString();
                            arrayList.add(value);
                            sb.append(checkBox.getText().toString());
                            sb.append(", ");
                        }
                    }
                    termuxTerminalSessionActivityClient.mBellSoundPool = arrayList;
                    return sb.toString().replaceAll(", $", "") + "]";
                case 2:
                case 3:
                default:
                    return super.getResult();
                case 4:
                    TermuxTerminalSessionActivityClient.index = ((Spinner) view).getSelectedItemPosition();
                    return ((Spinner) view).getSelectedItem().toString();
                case 5:
                    return ((EditText) view).getText().toString();
                case 6:
                    return String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf(((TimePicker) view).getHour()), Integer.valueOf(((TimePicker) view).getMinute()));
            }
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public TermuxTerminalSessionActivityClient onDialogClick(int i) {
            switch (this.$r8$classId) {
                case 2:
                    String str = i == -1 ? "yes" : "no";
                    TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.inputResult;
                    termuxTerminalSessionActivityClient.mActivity = str;
                    return termuxTerminalSessionActivityClient;
                default:
                    return super.onDialogClick(i);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public abstract class InputDialog implements InputMethod {
        public final AppCompatActivity activity;
        public AlertDialog dialog;
        public final TermuxTerminalSessionActivityClient inputResult = new TermuxTerminalSessionActivityClient();
        public InputConnectionCompat$$ExternalSyntheticLambda0 resultListener;
        public final View widgetView;

        public InputDialog(AppCompatActivity appCompatActivity) {
            this.activity = appCompatActivity;
            this.widgetView = createWidgetView(appCompatActivity);
            appCompatActivity.setFinishOnTouchOutside(false);
            appCompatActivity.requestWindowFeature(1);
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputMethod
        public void create(DialogAPI$DialogActivity dialogAPI$DialogActivity, InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0) {
            this.resultListener = inputConnectionCompat$$ExternalSyntheticLambda0;
            AlertDialog alertDialogCreate = getDialogBuilder(dialogAPI$DialogActivity, new DialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1(this, inputConnectionCompat$$ExternalSyntheticLambda0)).create();
            this.dialog = alertDialogCreate;
            alertDialogCreate.show();
        }

        public abstract View createWidgetView(AppCompatActivity appCompatActivity);

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputMethod
        public final Dialog getDialog() {
            return this.dialog;
        }

        public final AlertDialog.Builder getDialogBuilder(DialogAPI$DialogActivity dialogAPI$DialogActivity, DialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1 dialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1) {
            Intent intent = dialogAPI$DialogActivity.getIntent();
            FrameLayout frameLayout = new FrameLayout(dialogAPI$DialogActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(56, 56, 56, 56);
            layoutParams.setMargins(56, 56, 56, 56);
            frameLayout.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            View view = this.widgetView;
            view.setLayoutParams(layoutParams2);
            frameLayout.addView(view);
            frameLayout.setScrollbarFadingEnabled(false);
            ScrollView scrollView = new ScrollView(dialogAPI$DialogActivity);
            scrollView.addView(frameLayout);
            return new AlertDialog.Builder(dialogAPI$DialogActivity).setTitle(intent.hasExtra("input_title") ? intent.getStringExtra("input_title") : "").setNegativeButton(getNegativeButtonText(), dialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1).setPositiveButton(getPositiveButtonText(), dialogAPI$DialogActivity$InputDialog$$ExternalSyntheticLambda1).setOnDismissListener(new TermuxCreateShortcutActivity$$ExternalSyntheticLambda3(1, this)).setView(scrollView);
        }

        public String getNegativeButtonText() {
            return "Cancel";
        }

        public String getPositiveButtonText() {
            return "OK";
        }

        public String getResult() {
            return null;
        }

        public TermuxTerminalSessionActivityClient onDialogClick(int i) {
            TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = this.inputResult;
            termuxTerminalSessionActivityClient.mBellSoundId = i;
            if (i == -1) {
                termuxTerminalSessionActivityClient.mActivity = getResult();
            }
            return termuxTerminalSessionActivityClient;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public interface InputMethod {
        void create(DialogAPI$DialogActivity dialogAPI$DialogActivity, InputConnectionCompat$$ExternalSyntheticLambda0 inputConnectionCompat$$ExternalSyntheticLambda0);

        Dialog getDialog();
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public interface InputResultListener {
        void onResult(TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient);
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class RadioInputMethod extends InputDialog {
        public RadioGroup radioGroup;

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public final View createWidgetView(AppCompatActivity appCompatActivity) {
            RadioGroup radioGroup = new RadioGroup(appCompatActivity);
            this.radioGroup = radioGroup;
            radioGroup.setPadding(16, 16, 16, 16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = 32;
            layoutParams.bottomMargin = 32;
            String[] inputValues = DialogAPI$DialogActivity.getInputValues(appCompatActivity.getIntent());
            for (int i = 0; i < inputValues.length; i++) {
                String str = inputValues[i];
                RadioButton radioButton = new RadioButton(appCompatActivity);
                radioButton.setText(str);
                radioButton.setId(i);
                radioButton.setTextSize(18.0f);
                radioButton.setPadding(16, 16, 16, 16);
                radioButton.setLayoutParams(layoutParams);
                this.radioGroup.addView(radioButton);
            }
            return this.radioGroup;
        }

        @Override // com.termux.app.api.DialogAPI$DialogActivity.InputDialog
        public final String getResult() {
            RadioGroup radioGroup = this.radioGroup;
            int iIndexOfChild = radioGroup.indexOfChild(((RadioGroup) this.widgetView).findViewById(radioGroup.getCheckedRadioButtonId()));
            RadioButton radioButton = (RadioButton) this.radioGroup.getChildAt(iIndexOfChild);
            TermuxTerminalSessionActivityClient.index = iIndexOfChild;
            return radioButton != null ? radioButton.getText().toString() : "";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class Value {
        public int index;
        public String text;
    }

    public static void dismissDialog(Dialog dialog) {
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception e) {
                Log.e("DialogActivity", "Failed tp dismiss dialog", e);
            }
        }
    }

    public static String[] getInputValues(Intent intent) {
        String[] strArr = new String[0];
        if (intent != null && intent.hasExtra("input_values")) {
            String[] strArrSplit = intent.getStringExtra("input_values").split("(?<!\\\\),");
            strArr = new String[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                strArr[i] = strArrSplit[i].trim().replace("\\,", ",");
            }
        }
        return strArr;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        InputMethod dateInputMethod;
        super.onCreate(bundle);
        Intent intent = getIntent();
        String stringExtra = intent.hasExtra("input_method") ? intent.getStringExtra("input_method") : "";
        i = 6;
        i2 = 5;
        i3 = 4;
        i4 = 3;
        i5 = 2;
        i6 = 1;
        i7 = 0;
        switch (stringExtra != null ? stringExtra : "") {
            case "spinner":
                dateInputMethod = new DateInputMethod(this, i3);
                break;
            case "speech":
                dateInputMethod = new DateInputMethod(this, i4);
                break;
            case "date":
                dateInputMethod = new DateInputMethod(this, i7);
                break;
            case "text":
                dateInputMethod = new DateInputMethod(this, i2);
                break;
            case "time":
                dateInputMethod = new DateInputMethod(this, i);
                break;
            case "radio":
                dateInputMethod = new RadioInputMethod(this);
                break;
            case "sheet":
                dateInputMethod = new BottomSheetInputMethod();
                break;
            case "confirm":
                dateInputMethod = new DateInputMethod(this, i5);
                break;
            case "counter":
                dateInputMethod = new CounterInputMethod(this);
                break;
            case "checkbox":
                dateInputMethod = new DateInputMethod(this, i6);
                break;
            default:
                dateInputMethod = null;
                break;
        }
        this.mInputMethod = dateInputMethod;
        if (dateInputMethod != null) {
            dateInputMethod.create(this, new InputConnectionCompat$$ExternalSyntheticLambda0(this, this));
            return;
        }
        TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient = new TermuxTerminalSessionActivityClient();
        termuxTerminalSessionActivityClient.mBellHandler = "Unknown Input Method: " + stringExtra;
        postResult(termuxTerminalSessionActivityClient);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        postResult(null);
        InputMethod inputMethod = this.mInputMethod;
        if (inputMethod != null) {
            dismissDialog(inputMethod.getDialog());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    public final synchronized void postResult(TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
        if (this.resultReturned) {
            Log.d("DialogActivity", "Ignoring call to postResult");
        } else {
            Log.d("DialogActivity", "postResult");
            SAFAPI.returnData(getIntent(), new SAFAPI.AnonymousClass3(this, termuxTerminalSessionActivityClient));
        }
    }
}
