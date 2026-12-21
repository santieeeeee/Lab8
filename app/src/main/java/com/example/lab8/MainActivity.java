package com.example.lab8;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.math.BigInteger;

public class MainActivity extends AppCompatActivity {

    private EditText etNumber;
    private EditText etDivisor;
    private View layoutDivisorContainer;
    private CheckBox cbOnlyPositive;
    private RadioGroup rgMode;
    private Spinner spinnerPresets;
    private Button btnCalculate;
    private Button btnClear;
    private Button btnOpenDetails;
    private TextView tvResult;

    private GestureDetector gestureDetector;

    private static final BigInteger BYTE_MIN = BigInteger.valueOf(Byte.MIN_VALUE);
    private static final BigInteger BYTE_MAX = BigInteger.valueOf(Byte.MAX_VALUE);
    private static final BigInteger SHORT_MIN = BigInteger.valueOf(Short.MIN_VALUE);
    private static final BigInteger SHORT_MAX = BigInteger.valueOf(Short.MAX_VALUE);
    private static final BigInteger INT_MIN = BigInteger.valueOf(Integer.MIN_VALUE);
    private static final BigInteger INT_MAX = BigInteger.valueOf(Integer.MAX_VALUE);
    private static final BigInteger LONG_MIN = BigInteger.valueOf(Long.MIN_VALUE);
    private static final BigInteger LONG_MAX = BigInteger.valueOf(Long.MAX_VALUE);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupListeners();
        setupGestureDetector();
    }

    private void initViews() {
        etNumber = findViewById(R.id.et_number);
        etDivisor = findViewById(R.id.et_divisor);
        layoutDivisorContainer = findViewById(R.id.layout_divisor_container);
        cbOnlyPositive = findViewById(R.id.cb_only_positive);
        rgMode = findViewById(R.id.rg_mode);
        spinnerPresets = findViewById(R.id.spinner_presets);
        btnCalculate = findViewById(R.id.btn_calculate);
        btnClear = findViewById(R.id.btn_clear);
        btnOpenDetails = findViewById(R.id.btn_open_details);
        tvResult = findViewById(R.id.tv_result);
    }

    private void setupListeners() {
        spinnerPresets.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    String selectedPreset = parent.getItemAtPosition(position).toString();
                    etNumber.setText(selectedPreset);
                    etNumber.setSelection(etNumber.getText().length());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        rgMode.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rb_division) {
                layoutDivisorContainer.setVisibility(View.VISIBLE);
            } else {
                layoutDivisorContainer.setVisibility(View.GONE);
            }
        });

        btnCalculate.setOnClickListener(v -> calculateResult());

        btnClear.setOnClickListener(v -> clearAll());

        btnOpenDetails.setOnClickListener(v -> openDetailsActivity());
    }

    private void openDetailsActivity() {
        Intent intent = new Intent(MainActivity.this, DetailsActivity.class);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    private void setupGestureDetector() {
        gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            private static final int SWIPE_THRESHOLD = 100;
            private static final int SWIPE_VELOCITY_THRESHOLD = 100;

            @Override
            public boolean onFling(@Nullable MotionEvent e1, @Nullable MotionEvent e2, float velocityX, float velocityY) {
                if (e1 == null || e2 == null) return false;
                float diffX = e2.getX() - e1.getX();
                float diffY = e2.getY() - e1.getY();

                if (Math.abs(diffX) > Math.abs(diffY)) {
                    if (Math.abs(diffX) > SWIPE_THRESHOLD && Math.abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                        if (diffX < 0) {
                            // Swipe Left -> Open DetailsActivity
                            Toast.makeText(MainActivity.this, R.string.toast_swiped_to_details, Toast.LENGTH_SHORT).show();
                            openDetailsActivity();
                            return true;
                        }
                    }
                } else {
                    if (Math.abs(diffY) > SWIPE_THRESHOLD && Math.abs(velocityY) > SWIPE_VELOCITY_THRESHOLD) {
                        if (diffY > 0) {
                            // Swipe Down -> Clear inputs
                            clearAll();
                            Toast.makeText(MainActivity.this, R.string.toast_cleared_gesture, Toast.LENGTH_SHORT).show();
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override
            public boolean onDoubleTap(MotionEvent e) {
                clearAll();
                Toast.makeText(MainActivity.this, R.string.toast_cleared_gesture, Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (gestureDetector != null && gestureDetector.onTouchEvent(ev)) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    private void calculateResult() {
        String inputStr = etNumber.getText().toString().trim();

        if (TextUtils.isEmpty(inputStr)) {
            showError(getString(R.string.err_invalid_input));
            return;
        }

        BigInteger number;
        try {
            number = new BigInteger(inputStr);
        } catch (NumberFormatException e) {
            showError(getString(R.string.err_invalid_input));
            return;
        }

        if (cbOnlyPositive.isChecked() && number.compareTo(BigInteger.ZERO) <= 0) {
            showError(getString(R.string.err_must_be_positive));
            return;
        }

        DataTypeInfo typeInfo = getDataTypeInfo(number);
        if (typeInfo == null) {
            showError(getString(R.string.err_out_of_long_bounds));
            return;
        }

        int selectedModeId = rgMode.getCheckedRadioButtonId();

        if (selectedModeId == R.id.rb_division) {
            String divisorStr = etDivisor.getText().toString().trim();
            if (TextUtils.isEmpty(divisorStr)) {
                showError(getString(R.string.err_invalid_input));
                return;
            }

            BigInteger divisor;
            try {
                divisor = new BigInteger(divisorStr);
            } catch (NumberFormatException e) {
                showError(getString(R.string.err_invalid_input));
                return;
            }

            if (divisor.equals(BigInteger.ZERO)) {
                showError(getString(R.string.err_division_by_zero));
                return;
            }

            BigInteger quotient = number.divide(divisor);
            BigInteger remainder = number.remainder(divisor);
            double exactResult = number.doubleValue() / divisor.doubleValue();

            StringBuilder sb = new StringBuilder();
            sb.append("Введенное число (делимое): ").append(number).append("\n");
            sb.append("Делитель: ").append(divisor).append("\n\n");
            sb.append("Результат деления (целая часть): ").append(quotient).append("\n");
            sb.append("Остаток от деления: ").append(remainder).append("\n");
            sb.append("Точный результат (double): ").append(exactResult).append("\n\n");
            sb.append("Информация о типе делимого:\n");
            sb.append("• Минимальный тип Java: ").append(typeInfo.name).append("\n");
            sb.append("• Размер: ").append(typeInfo.bytes).append(" байт (").append(typeInfo.bits).append(" бит)");

            showSuccess(sb.toString());
        } else if (selectedModeId == R.id.rb_bit_size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Введенное число: ").append(number).append("\n\n");
            sb.append("• Минимальный тип Java: ").append(typeInfo.name).append("\n");
            sb.append("• Размер в битах: ").append(typeInfo.bits).append(" бит\n");
            sb.append("• Размер в байтах: ").append(typeInfo.bytes).append(" байт\n");
            sb.append("• Диапазон: ").append(typeInfo.range);

            showSuccess(sb.toString());
        } else if (selectedModeId == R.id.rb_byte_size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Введенное число: ").append(number).append("\n\n");
            sb.append("• Минимальный тип Java: ").append(typeInfo.name).append("\n");
            sb.append("• Размер в байтах: ").append(typeInfo.bytes).append(" байт\n");
            sb.append("• Размер в битах: ").append(typeInfo.bits).append(" бит\n");
            sb.append("• Диапазон: ").append(typeInfo.range);

            showSuccess(sb.toString());
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Введенное число: ").append(number).append("\n\n");
            sb.append("• Минимальный подходящий тип Java: ").append(typeInfo.name).append("\n");
            sb.append("• Диапазон допустимых значений: ").append(typeInfo.range).append("\n");
            sb.append("• Размер в памяти: ").append(typeInfo.bytes).append(" байт (").append(typeInfo.bits).append(" бит)");

            showSuccess(sb.toString());
        }
    }

    private DataTypeInfo getDataTypeInfo(BigInteger number) {
        if (number.compareTo(BYTE_MIN) >= 0 && number.compareTo(BYTE_MAX) <= 0) {
            return new DataTypeInfo("byte", 1, 8, "[-128 .. 127]");
        } else if (number.compareTo(SHORT_MIN) >= 0 && number.compareTo(SHORT_MAX) <= 0) {
            return new DataTypeInfo("short", 2, 16, "[-32,768 .. 32,767]");
        } else if (number.compareTo(INT_MIN) >= 0 && number.compareTo(INT_MAX) <= 0) {
            return new DataTypeInfo("int", 4, 32, "[-2,147,483,648 .. 2,147,483,647]");
        } else if (number.compareTo(LONG_MIN) >= 0 && number.compareTo(LONG_MAX) <= 0) {
            return new DataTypeInfo("long", 8, 64, "[-9,223,372,036,854,775,808 .. 9,223,372,036,854,775,807]");
        }
        return null;
    }

    private void showError(String message) {
        tvResult.setText(message);
        tvResult.setTextColor(ContextCompat.getColor(this, R.color.error_red));
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        animateResultView();
    }

    private void showSuccess(String message) {
        tvResult.setText(message);
        tvResult.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
        animateResultView();
    }

    private void animateResultView() {
        Animation anim = AnimationUtils.loadAnimation(this, R.anim.bounce);
        tvResult.startAnimation(anim);
    }

    private void clearAll() {
        etNumber.setText("");
        etDivisor.setText("");
        cbOnlyPositive.setChecked(false);
        rgMode.check(R.id.rb_min_type);
        spinnerPresets.setSelection(0);
        layoutDivisorContainer.setVisibility(View.GONE);
        tvResult.setText(R.string.result_placeholder);
        tvResult.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
    }

    private static class DataTypeInfo {
        final String name;
        final int bytes;
        final int bits;
        final String range;

        DataTypeInfo(String name, int bytes, int bits, String range) {
            this.name = name;
            this.bytes = bytes;
            this.bits = bits;
            this.range = range;
        }
    }
}
