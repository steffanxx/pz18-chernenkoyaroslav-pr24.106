package com.example.pz18_chernenko_yaroslav_pr_24106;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Product> products = new ArrayList<>();
    BoxAdapter boxAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Заполняем список данных
        for (int i = 1; i <= 20; i++) {
            products.add(new Product("Товар " + i, R.mipmap.ic_launcher, false));
        }

        boxAdapter = new BoxAdapter(this, products);
        ListView lvMain = findViewById(R.id.lvSimple);
        lvMain.setAdapter(boxAdapter);
    }

    // Метод для кнопки: показывает, у каких товаров стоят галочки
    public void showResult(View v) {
        String result = "Выбрано: ";
        for (Product p : products) {
            if (p.box) result += p.name + " ";
        }
        Toast.makeText(this, result, Toast.LENGTH_SHORT).show();
    }

    // --- ВНУТРЕННИЕ КЛАССЫ ---

    // 1. Класс данных
    class Product {
        String name;
        int image;
        boolean box;

        Product(String _name, int _image, boolean _box) {
            name = _name;
            image = _image;
            box = _box;
        }
    }

    // 2. Наш кастомный адаптер (Урок 54)
    class BoxAdapter extends BaseAdapter {
        Context ctx;
        LayoutInflater lInflater;
        ArrayList<Product> objects;

        BoxAdapter(Context context, ArrayList<Product> products) {
            ctx = context;
            objects = products;
            lInflater = (LayoutInflater) ctx.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        }

        @Override
        public int getCount() { return objects.size(); }

        @Override
        public Object getItem(int position) { return objects.get(position); }

        @Override
        public long getItemId(int position) { return position; }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View view = convertView;
            if (view == null) {
                view = lInflater.inflate(R.layout.item, parent, false);
            }

            Product p = (Product) getItem(position);

            ((TextView) view.findViewById(R.id.tvText)).setText(p.name);
            ((ImageView) view.findViewById(R.id.ivImg)).setImageResource(p.image);

            CheckBox cbBuy = view.findViewById(R.id.cbChecked);
            // Важно: снимаем старый слушатель перед установкой состояния
            cbBuy.setOnCheckedChangeListener(null);
            cbBuy.setChecked(p.box);

            // Ставим новый слушатель
            cbBuy.setOnCheckedChangeListener((buttonView, isChecked) -> {
                p.box = isChecked; // Сохраняем состояние прямо в объект товара
            });

            return view;
        }
    }
}