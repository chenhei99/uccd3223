package my.edu.utar.passwordmanager;

import android.content.*;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    my.edu.utar.passwordmanager.DBHelper db;
    ListView listView;
    ArrayList<String> list;
    ArrayList<String> ids;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new my.edu.utar.passwordmanager.DBHelper(this);

        listView = findViewById(R.id.listView);
        Button addBtn = findViewById(R.id.addBtn);

        list = new ArrayList<>();
        ids = new ArrayList<>();

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, list);

        listView.setAdapter(adapter);

        loadData();

        addBtn.setOnClickListener(v ->
                startActivity(new Intent(this, my.edu.utar.passwordmanager.AddEditActivity.class)));

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent i = new Intent(this, my.edu.utar.passwordmanager.AddEditActivity.class);
            i.putExtra("id", ids.get(position));
            startActivity(i);
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            db.delete(ids.get(position));
            loadData();
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void loadData() {
        list.clear();
        ids.clear();

        Cursor c = db.getAll();

        while (c.moveToNext()) {
            ids.add(String.valueOf(c.getInt(0)));

            list.add("Site: " + c.getString(1) +
                    "\nUser: " + c.getString(2));
        }

        c.close();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
        adapter.notifyDataSetChanged();
    }
}