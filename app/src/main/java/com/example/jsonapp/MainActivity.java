package com.example.jsonapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    TextView tvData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvData = findViewById(R.id.tvData);

        // JSON Data
        String jsonData =
                "{ \"employees\": [" +
                        "{ \"id\":101, \"name\":\"John\", \"department\":\"IT\" }," +
                        "{ \"id\":102, \"name\":\"David\", \"department\":\"HR\" }," +
                        "{ \"id\":103, \"name\":\"Smith\", \"department\":\"Finance\" }" +
                        "]}";

        try {

            JSONObject jsonObject = new JSONObject(jsonData);

            JSONArray jsonArray =
                    jsonObject.getJSONArray("employees");

            StringBuilder builder =
                    new StringBuilder();

            for(int i = 0; i < jsonArray.length(); i++) {

                JSONObject employee =
                        jsonArray.getJSONObject(i);

                int id = employee.getInt("id");
                String name = employee.getString("name");
                String dept = employee.getString("department");

                builder.append("Employee ID : ")
                        .append(id)
                        .append("\n");

                builder.append("Employee Name : ")
                        .append(name)
                        .append("\n");

                builder.append("Department : ")
                        .append(dept)
                        .append("\n\n");
            }

            tvData.setText(builder.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}