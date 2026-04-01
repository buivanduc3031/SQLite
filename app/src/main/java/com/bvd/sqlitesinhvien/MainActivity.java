package com.bvd.sqlitesinhvien;

import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public static ListView listView;
    public static ArrayList<SinhVien> sinhViens;
    public static MyDatabase database;
    private EditText edtName, edtClass;
    private Button btnAdd, btnUpdate;
    private String _name, _class;
    private static long id = -1;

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

        listView = findViewById(R.id.listView);
        edtName = findViewById(R.id.edtName);
        edtClass = findViewById(R.id.edtClass);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);

        database = new MyDatabase(this);
        updateData();

        listView.setAdapter(new MyAdapter(this));

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                edtName.setText(sinhViens.get(position).get_name());
                edtClass.setText(sinhViens.get(position).get_class());
                MainActivity.id = sinhViens.get(position).get_id();
            }
        });

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                add(v);
            }
        });

        btnUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                update(v);
            }
        });
    }

    public SinhVien getDataUser() {
        _name = edtName.getText().toString();
        _class = edtClass.getText().toString();
        if (_name.trim().length() == 0 || _class.trim().length() == 0) {
            return null;
        }
        SinhVien sinhVien = new SinhVien();
        sinhVien.set_id(id);
        sinhVien.set_name(_name);
        sinhVien.set_class(_class);
        return sinhVien;
    }

    public void add(View view) {
        SinhVien sinhvien1 = getDataUser();
        if (sinhvien1 != null) {
            if (database.addSinhVien(sinhvien1) != -1) {
                updateData();
                listView.invalidateViews();
                edtName.setText(null);
                edtClass.setText(null);
                id = -1;
            }
        }
    }

    public void update(View view) {
        SinhVien sinhVien1 = getDataUser();
        if (sinhVien1 != null && id != -1) {
            database.updateSinhVien(sinhVien1);
            updateData();
            listView.invalidateViews();
            edtName.setText(null);
            edtClass.setText(null);
            id = -1;
        }
    }

    public void updateData() {
        if (sinhViens == null) {
            sinhViens = new ArrayList<SinhVien>();
        } else {
            sinhViens.clear();
        }
        Cursor cursor = database.getAllSinhVien();

        if (cursor != null) {
            while (cursor.moveToNext()) {
                SinhVien sinhVien = new SinhVien();
                int idIndex = cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID);
                int nameIndex = cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NAME);
                int classIndex = cursor.getColumnIndexOrThrow(DBHelper.COlUMN_CLASS);

                sinhVien.set_id(cursor.getLong(idIndex));
                sinhVien.set_name(cursor.getString(nameIndex));
                sinhVien.set_class(cursor.getString(classIndex));
                sinhViens.add(sinhVien);
            }
            cursor.close();
        }
    }
}
