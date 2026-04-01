package com.bvd.sqlitesinhvien;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

public class MyAdapter extends BaseAdapter {
    LayoutInflater inflater;
    TextView textView;
    Context context;
    public MyAdapter(Context context) {
        inflater = LayoutInflater.from(context);
        this.context = context;
    }

    @Override
    public int getCount() {
        return MainActivity.sinhViens.size();
    }

    @Override
    public Object getItem(int position) {
        return MainActivity.sinhViens.get(position);
    }

    @Override
    public long getItemId(int position) {
        return MainActivity.sinhViens.get(position).get_id();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Lấy layout từ thư mục res
        View view = inflater.inflate(R.layout.design_item_list_view, null);

        // thiết lập thông tin hiển thị
        textView = (TextView) view.findViewById(R.id.tvName);
        textView.setText(MainActivity.sinhViens.get(position).get_name());
        textView = (TextView) view.findViewById(R.id.tvClass);
        textView.setText(MainActivity.sinhViens.get(position).get_class());

        // Bắt sự kiện click lên imageview
        ((ImageView) view.findViewById(R.id.imgDelete)).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MainActivity.database.deleteSinhVien(MainActivity.sinhViens.get(position));
                MainActivity.sinhViens.remove(position);
                //MainActivity.listView.invalidateViews();
                notifyDataSetChanged();
            }
        });
        return view;
    }

}
