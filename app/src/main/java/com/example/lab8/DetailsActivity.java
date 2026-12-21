package com.example.lab8;

import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class DetailsActivity extends AppCompatActivity {

    private Spinner spinnerFilter;
    private ListView lvDataTypes;
    private Button btnBack;

    private DataTypeAdapter adapter;
    private List<JavaDataType> allDataTypes;
    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.details_title);
        }

        initViews();
        initData();
        setupSpinner();
        setupListView();
        setupGestureDetector();
        setupBackCallback();

        btnBack.setOnClickListener(v -> finishWithAnimation());
    }

    private void initViews() {
        ImageView ivHeaderGraphic = findViewById(R.id.iv_header_graphic);
        spinnerFilter = findViewById(R.id.spinner_type_filter);
        lvDataTypes = findViewById(R.id.lv_data_types);
        btnBack = findViewById(R.id.btn_back);
    }

    private void initData() {
        allDataTypes = new ArrayList<>();
        allDataTypes.add(new JavaDataType("byte", 1, 8, "-128", "127",
                "Самый маленький целочисленный тип со знаком (2's complement).", "#B85450"));
        allDataTypes.add(new JavaDataType("short", 2, 16, "-32,768", "32,767",
                "16-разрядное целое число со знаком.", "#5E9C6B"));
        allDataTypes.add(new JavaDataType("int", 4, 32, "-2,147,483,648", "2,147,483,647",
                "Стандартный целочисленный тип по умолчанию в языке Java.", "#4A86C5"));
        allDataTypes.add(new JavaDataType("long", 8, 64, "-9,223,372,036,854,775,808", "9,223,372,036,854,775,807",
                "64-разрядное целое число для работы с очень большими значениями.", "#8F6BB3"));
    }

    private void setupSpinner() {
        List<String> filterOptions = new ArrayList<>();
        filterOptions.add(getString(R.string.filter_all));
        filterOptions.add("byte");
        filterOptions.add("short");
        filterOptions.add("int");
        filterOptions.add("long");

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, filterOptions);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilter.setAdapter(spinnerAdapter);

        spinnerFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterList(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void setupListView() {
        adapter = new DataTypeAdapter(this, new ArrayList<>(allDataTypes));
        lvDataTypes.setAdapter(adapter);

        lvDataTypes.setOnItemClickListener((parent, view, position, id) -> {
            JavaDataType selected = adapter.getItem(position);
            if (selected != null) {
                Toast.makeText(DetailsActivity.this,
                        selected.getName() + ": " + selected.getBytes() + " байт (" + selected.getBits() + " бит)",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void filterList(int position) {
        adapter.clear();
        if (position == 0) {
            adapter.addAll(allDataTypes);
        } else {
            String selectedName = spinnerFilter.getItemAtPosition(position).toString();
            for (JavaDataType type : allDataTypes) {
                if (type.getName().equalsIgnoreCase(selectedName)) {
                    adapter.add(type);
                }
            }
        }
        adapter.notifyDataSetChanged();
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
                        if (diffX > 0) {
                            // Swipe Right -> Return to MainActivity
                            Toast.makeText(DetailsActivity.this, R.string.toast_swiped_to_main, Toast.LENGTH_SHORT).show();
                            finishWithAnimation();
                            return true;
                        }
                    }
                }
                return false;
            }
        });
    }

    private void setupBackCallback() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finishWithAnimation();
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

    @Override
    public boolean onSupportNavigateUp() {
        finishWithAnimation();
        return true;
    }

    private void finishWithAnimation() {
        finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}
