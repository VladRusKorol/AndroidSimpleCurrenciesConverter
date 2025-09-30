package com.example.currenciesconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    String[] currenciesValues = new String[] {"Рубль", "Доллар", "Евро", };
    TextView resultView;
    Spinner fromSpinner, toSpinner;
    Button convertButton;
    EditText input;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        /*Создаем связи*/
        fromSpinner = findViewById(R.id.fromSpinner);
        toSpinner = findViewById(R.id.toSpinner);
        setSpinnerCurrenciesValues(fromSpinner);
        setSpinnerCurrenciesValues(toSpinner);

        input = findViewById(R.id.inputValue);
        convertButton = findViewById(R.id.convertButton);
        resultView = findViewById(R.id.resultTextView);

        /*привязываем обработчик событий нажатия кнопки*/
        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertClick();
            }
        });


    }

    void setSpinnerCurrenciesValues(Spinner spinner){
        ArrayAdapter<String> adapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, this.currenciesValues);
        // Определяем разметку для использования при выборе элемента
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Применяем адаптер к элементу spinner
        spinner.setAdapter(adapter);
    }

    void convertClick(){
        Double value = Double.parseDouble(input.getText().toString());
        Double result = CurrencyConverter.convert(value,fromSpinner.getSelectedItem().toString(), toSpinner.getSelectedItem().toString());
        resultView.setText(String.format("%.2f %s",result,toSpinner.getSelectedItem().toString()));
    }


}