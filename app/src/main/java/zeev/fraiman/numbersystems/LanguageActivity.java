package zeev.fraiman.numbersystems;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import zeev.fraiman.numbersystems.databinding.ActivityLanguageBinding;

public class LanguageActivity extends AppCompatActivity {

    private static final int TIMER_SECONDS = 6;

    private ActivityLanguageBinding binding;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable timerRunnable;
    private int secondsLeft = TIMER_SECONDS;
    private String selectedLanguage = "en";

    @Override
    protected void attachBaseContext(Context newBase) {
        super.attachBaseContext(LocaleHelper.applyLocale(newBase));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        binding = ActivityLanguageBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.languageContainer, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        selectedLanguage = LocaleHelper.getLanguage(this);
        initRadioGroup();

        binding.rgLanguages.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbRussian) {
                selectedLanguage = "ru";
            } else if (checkedId == R.id.rbUkrainian) {
                selectedLanguage = "uk";
            } else if (checkedId == R.id.rbPolish) {
                selectedLanguage = "pl";
            } else if (checkedId == R.id.rbCzech) {
                selectedLanguage = "cs";
            } else {
                selectedLanguage = "en";
            }
        });

        binding.btnContinue.setOnClickListener(v -> proceedToMain());

        startCountdown();
    }

    private void initRadioGroup() {
        if ("ru".equalsIgnoreCase(selectedLanguage)) {
            binding.rbRussian.setChecked(true);
        } else if ("uk".equalsIgnoreCase(selectedLanguage)) {
            binding.rbUkrainian.setChecked(true);
        } else if ("pl".equalsIgnoreCase(selectedLanguage)) {
            binding.rbPolish.setChecked(true);
        } else if ("cs".equalsIgnoreCase(selectedLanguage)) {
            binding.rbCzech.setChecked(true);
        } else {
            binding.rbEnglish.setChecked(true);
        }
    }

    private void startCountdown() {
        updateTimerText();
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                secondsLeft--;
                if (secondsLeft > 0) {
                    updateTimerText();
                    handler.postDelayed(this, 1000);
                } else {
                    proceedToMain();
                }
            }
        };
        handler.postDelayed(timerRunnable, 1000);
    }

    private void updateTimerText() {
        if (binding != null) {
            String text = getString(R.string.auto_continue_timer, secondsLeft);
            binding.tvTimer.setText(text);
        }
    }

    private void proceedToMain() {
        if (timerRunnable != null) {
            handler.removeCallbacks(timerRunnable);
        }
        LocaleHelper.setLocale(this, selectedLanguage);

        Intent intent = new Intent(LanguageActivity.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timerRunnable != null) {
            handler.removeCallbacks(timerRunnable);
        }
        binding = null;
    }
}
